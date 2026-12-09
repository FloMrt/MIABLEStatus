package com.otaliastudios.cameraview.video.encoding;

import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.otaliastudios.cameraview.CameraLogger;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public class AudioMediaEncoder extends MediaEncoder {
    private static final boolean PERFORMANCE_DEBUG = false;
    private static final boolean PERFORMANCE_FILL_GAPS = true;
    private static final int PERFORMANCE_MAX_GAPS = 8;
    private AudioNoise mAudioNoise;
    private ByteBufferPool mByteBufferPool;
    private AudioConfig mConfig;
    private long mDebugExecuteAvgDelay;
    private int mDebugExecuteCount;
    private long mDebugSendAvgDelay;
    private int mDebugSendCount;
    private Map<Long, Long> mDebugSendStartMap;
    private AudioEncodingThread mEncoder;
    private InputBufferPool mInputBufferPool;
    private final LinkedBlockingQueue<InputBuffer> mInputBufferQueue;
    private AudioRecordingThread mRecorder;
    private boolean mRequestStop;
    private final AudioTimestamp mTimestamp;
    private static final String TAG = "AudioMediaEncoder";
    private static final CameraLogger LOG = CameraLogger.create(TAG);

    public AudioMediaEncoder(AudioConfig audioConfig) {
        super("AudioEncoder");
        this.mRequestStop = false;
        this.mInputBufferPool = new InputBufferPool();
        this.mInputBufferQueue = new LinkedBlockingQueue<>();
        this.mDebugSendCount = 0;
        this.mDebugExecuteCount = 0;
        this.mDebugSendAvgDelay = 0L;
        this.mDebugExecuteAvgDelay = 0L;
        this.mDebugSendStartMap = new HashMap();
        this.mConfig = audioConfig.copy();
        this.mTimestamp = new AudioTimestamp(this.mConfig.byteRate());
        this.mEncoder = new AudioEncodingThread();
        this.mRecorder = new AudioRecordingThread();
    }

    @Override // com.otaliastudios.cameraview.video.encoding.MediaEncoder
    protected void onPrepare(MediaEncoderEngine.Controller controller, long j) {
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(this.mConfig.mimeType, this.mConfig.samplingFrequency, this.mConfig.channels);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        mediaFormatCreateAudioFormat.setInteger("channel-mask", this.mConfig.audioFormatChannels());
        mediaFormatCreateAudioFormat.setInteger("bitrate", this.mConfig.bitRate);
        try {
            if (this.mConfig.encoder != null) {
                this.mMediaCodec = MediaCodec.createByCodecName(this.mConfig.encoder);
            } else {
                this.mMediaCodec = MediaCodec.createEncoderByType(this.mConfig.mimeType);
            }
            this.mMediaCodec.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            this.mMediaCodec.start();
            this.mByteBufferPool = new ByteBufferPool(this.mConfig.frameSize(), this.mConfig.bufferPoolMaxSize());
            this.mAudioNoise = new AudioNoise(this.mConfig);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.otaliastudios.cameraview.video.encoding.MediaEncoder
    protected void onStart() {
        this.mRequestStop = false;
        this.mRecorder.start();
        this.mEncoder.start();
    }

    @Override // com.otaliastudios.cameraview.video.encoding.MediaEncoder
    protected void onStop() {
        this.mRequestStop = true;
    }

    @Override // com.otaliastudios.cameraview.video.encoding.MediaEncoder
    protected void onStopped() {
        super.onStopped();
        this.mRequestStop = false;
        this.mEncoder = null;
        this.mRecorder = null;
        ByteBufferPool byteBufferPool = this.mByteBufferPool;
        if (byteBufferPool != null) {
            byteBufferPool.clear();
            this.mByteBufferPool = null;
        }
    }

    @Override // com.otaliastudios.cameraview.video.encoding.MediaEncoder
    protected int getEncodedBitRate() {
        return this.mConfig.bitRate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void skipFrames(int i) {
        try {
            Thread.sleep(AudioTimestamp.bytesToMillis(this.mConfig.frameSize() * i, this.mConfig.byteRate()));
        } catch (InterruptedException unused) {
        }
    }

    private class AudioRecordingThread extends Thread {
        private AudioRecord mAudioRecord;
        private ByteBuffer mCurrentBuffer;
        private int mCurrentReadBytes;
        private long mFirstTimeUs;
        private long mLastTimeUs;

        private AudioRecordingThread() {
            this.mFirstTimeUs = Long.MIN_VALUE;
            setPriority(10);
            int i = AudioMediaEncoder.this.mConfig.samplingFrequency;
            int iAudioFormatChannels = AudioMediaEncoder.this.mConfig.audioFormatChannels();
            Objects.requireNonNull(AudioMediaEncoder.this.mConfig);
            int minBufferSize = AudioRecord.getMinBufferSize(i, iAudioFormatChannels, 2);
            int iFrameSize = AudioMediaEncoder.this.mConfig.frameSize() * AudioMediaEncoder.this.mConfig.audioRecordBufferFrames();
            while (iFrameSize < minBufferSize) {
                iFrameSize += AudioMediaEncoder.this.mConfig.frameSize();
            }
            int i2 = AudioMediaEncoder.this.mConfig.samplingFrequency;
            int iAudioFormatChannels2 = AudioMediaEncoder.this.mConfig.audioFormatChannels();
            Objects.requireNonNull(AudioMediaEncoder.this.mConfig);
            this.mAudioRecord = new AudioRecord(5, i2, iAudioFormatChannels2, 2, iFrameSize);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            boolean z;
            this.mAudioRecord.startRecording();
            while (true) {
                z = false;
                if (AudioMediaEncoder.this.mRequestStop) {
                    break;
                } else if (!AudioMediaEncoder.this.hasReachedMaxLength()) {
                    read(false);
                }
            }
            AudioMediaEncoder.LOG.w("Stop was requested. We're out of the loop. Will post an endOfStream.");
            while (!z) {
                z = read(true);
            }
            this.mAudioRecord.stop();
            this.mAudioRecord.release();
            this.mAudioRecord = null;
        }

        private boolean read(boolean z) {
            ByteBuffer byteBuffer = AudioMediaEncoder.this.mByteBufferPool.get();
            this.mCurrentBuffer = byteBuffer;
            if (byteBuffer == null) {
                if (z) {
                    AudioMediaEncoder.LOG.v("read thread - eos: true - No buffer, retrying.");
                    return false;
                }
                AudioMediaEncoder.LOG.w("read thread - eos: false - Skipping audio frame,", "encoding is too slow.");
                AudioMediaEncoder.this.skipFrames(6);
                return false;
            }
            byteBuffer.clear();
            this.mCurrentReadBytes = this.mAudioRecord.read(this.mCurrentBuffer, AudioMediaEncoder.this.mConfig.frameSize());
            AudioMediaEncoder.LOG.v("read thread - eos:", Boolean.valueOf(z), "- Read new audio frame. Bytes:", Integer.valueOf(this.mCurrentReadBytes));
            int i = this.mCurrentReadBytes;
            if (i > 0) {
                increaseTime(i, z);
                AudioMediaEncoder.LOG.v("read thread - eos:", Boolean.valueOf(z), "- mLastTimeUs:", Long.valueOf(this.mLastTimeUs));
                this.mCurrentBuffer.limit(this.mCurrentReadBytes);
                enqueue(this.mCurrentBuffer, this.mLastTimeUs, z);
                return true;
            }
            if (i == -3) {
                AudioMediaEncoder.LOG.e("read thread - eos:", Boolean.valueOf(z), "- Got AudioRecord.ERROR_INVALID_OPERATION");
                return true;
            }
            if (i != -2) {
                return true;
            }
            AudioMediaEncoder.LOG.e("read thread - eos:", Boolean.valueOf(z), "- Got AudioRecord.ERROR_BAD_VALUE");
            return true;
        }

        private void increaseTime(int i, boolean z) {
            long jIncreaseUs = AudioMediaEncoder.this.mTimestamp.increaseUs(i);
            this.mLastTimeUs = jIncreaseUs;
            if (this.mFirstTimeUs == Long.MIN_VALUE) {
                this.mFirstTimeUs = jIncreaseUs;
                AudioMediaEncoder.this.notifyFirstFrameMillis(System.currentTimeMillis() - AudioTimestamp.bytesToMillis(i, AudioMediaEncoder.this.mConfig.byteRate()));
            }
            if (!AudioMediaEncoder.this.hasReachedMaxLength() && this.mLastTimeUs - this.mFirstTimeUs > AudioMediaEncoder.this.getMaxLengthUs() && !z) {
                AudioMediaEncoder.LOG.w("read thread - this frame reached the maxLength! deltaUs:", Long.valueOf(this.mLastTimeUs - this.mFirstTimeUs));
                AudioMediaEncoder.this.notifyMaxLengthReached();
            }
            maybeAddNoise();
        }

        private void enqueue(ByteBuffer byteBuffer, long j, boolean z) {
            int iRemaining = byteBuffer.remaining();
            InputBuffer inputBuffer = AudioMediaEncoder.this.mInputBufferPool.get();
            inputBuffer.source = byteBuffer;
            inputBuffer.timestamp = j;
            inputBuffer.length = iRemaining;
            inputBuffer.isEndOfStream = z;
            AudioMediaEncoder.this.mInputBufferQueue.add(inputBuffer);
        }

        private void maybeAddNoise() {
            int gapCount = AudioMediaEncoder.this.mTimestamp.getGapCount(AudioMediaEncoder.this.mConfig.frameSize());
            if (gapCount <= 0) {
                return;
            }
            long gapStartUs = AudioMediaEncoder.this.mTimestamp.getGapStartUs(this.mLastTimeUs);
            long jBytesToUs = AudioTimestamp.bytesToUs(AudioMediaEncoder.this.mConfig.frameSize(), AudioMediaEncoder.this.mConfig.byteRate());
            AudioMediaEncoder.LOG.w("read thread - GAPS: trying to add", Integer.valueOf(gapCount), "noise buffers. PERFORMANCE_MAX_GAPS:", 8);
            for (int i = 0; i < Math.min(gapCount, 8); i++) {
                ByteBuffer byteBuffer = AudioMediaEncoder.this.mByteBufferPool.get();
                if (byteBuffer == null) {
                    AudioMediaEncoder.LOG.e("read thread - GAPS: aborting because we have no free buffer.");
                    return;
                }
                byteBuffer.clear();
                AudioMediaEncoder.this.mAudioNoise.fill(byteBuffer);
                byteBuffer.rewind();
                enqueue(byteBuffer, gapStartUs, false);
                gapStartUs += jBytesToUs;
            }
        }
    }

    private class AudioEncodingThread extends Thread {
        private AudioEncodingThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                if (AudioMediaEncoder.this.mInputBufferQueue.isEmpty()) {
                    AudioMediaEncoder.this.skipFrames(3);
                } else {
                    AudioMediaEncoder.LOG.v("encoding thread - performing", Integer.valueOf(AudioMediaEncoder.this.mInputBufferQueue.size()), "pending operations.");
                    while (true) {
                        InputBuffer inputBuffer = (InputBuffer) AudioMediaEncoder.this.mInputBufferQueue.peek();
                        if (inputBuffer == null) {
                            break;
                        }
                        if (inputBuffer.isEndOfStream) {
                            AudioMediaEncoder.this.acquireInputBuffer(inputBuffer);
                            encode(inputBuffer);
                            AudioMediaEncoder.this.mInputBufferPool.clear();
                            return;
                        } else if (!AudioMediaEncoder.this.tryAcquireInputBuffer(inputBuffer)) {
                            AudioMediaEncoder.this.skipFrames(3);
                        } else {
                            encode(inputBuffer);
                        }
                    }
                }
            }
        }

        private void encode(InputBuffer inputBuffer) {
            long jNanoTime = System.nanoTime() / 1000000;
            AudioMediaEncoder.LOG.v("encoding thread - performing pending operation for timestamp:", Long.valueOf(inputBuffer.timestamp), "- encoding.");
            inputBuffer.data.put(inputBuffer.source);
            AudioMediaEncoder.this.mByteBufferPool.recycle(inputBuffer.source);
            AudioMediaEncoder.this.mInputBufferQueue.remove(inputBuffer);
            AudioMediaEncoder.this.encodeInputBuffer(inputBuffer);
            boolean z = inputBuffer.isEndOfStream;
            AudioMediaEncoder.this.mInputBufferPool.recycle(inputBuffer);
            AudioMediaEncoder.LOG.v("encoding thread - performing pending operation for timestamp:", Long.valueOf(inputBuffer.timestamp), "- draining.");
            AudioMediaEncoder.this.drainOutput(z);
        }
    }
}
