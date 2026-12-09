package com.otaliastudios.cameraview.internal;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.otaliastudios.cameraview.CameraLogger;
import com.otaliastudios.cameraview.size.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceEncoders {
    public static final int MODE_PREFER_HARDWARE = 1;
    public static final int MODE_RESPECT_ORDER = 0;
    private final MediaCodecInfo.AudioCapabilities mAudioCapabilities;
    private final MediaCodecInfo mAudioEncoder;
    private final MediaCodecInfo.VideoCapabilities mVideoCapabilities;
    private final MediaCodecInfo mVideoEncoder;
    private static final String TAG = "DeviceEncoders";
    private static final CameraLogger LOG = CameraLogger.create(TAG);
    static boolean ENABLED = true;

    public class VideoException extends RuntimeException {
        private VideoException(String str) {
            super(str);
        }
    }

    public class AudioException extends RuntimeException {
        private AudioException(String str) {
            super(str);
        }
    }

    public DeviceEncoders(int i, String str, String str2, int i2, int i3) {
        if (ENABLED) {
            List<MediaCodecInfo> deviceEncoders = getDeviceEncoders();
            MediaCodecInfo mediaCodecInfoFindDeviceEncoder = findDeviceEncoder(deviceEncoders, str, i, i2);
            this.mVideoEncoder = mediaCodecInfoFindDeviceEncoder;
            CameraLogger cameraLogger = LOG;
            cameraLogger.i("Enabled. Found video encoder:", mediaCodecInfoFindDeviceEncoder.getName());
            MediaCodecInfo mediaCodecInfoFindDeviceEncoder2 = findDeviceEncoder(deviceEncoders, str2, i, i3);
            this.mAudioEncoder = mediaCodecInfoFindDeviceEncoder2;
            cameraLogger.i("Enabled. Found audio encoder:", mediaCodecInfoFindDeviceEncoder2.getName());
            this.mVideoCapabilities = mediaCodecInfoFindDeviceEncoder.getCapabilitiesForType(str).getVideoCapabilities();
            this.mAudioCapabilities = mediaCodecInfoFindDeviceEncoder2.getCapabilitiesForType(str2).getAudioCapabilities();
            return;
        }
        this.mVideoEncoder = null;
        this.mAudioEncoder = null;
        this.mVideoCapabilities = null;
        this.mAudioCapabilities = null;
        LOG.i("Disabled.");
    }

    List<MediaCodecInfo> getDeviceEncoders() {
        ArrayList arrayList = new ArrayList();
        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
            if (mediaCodecInfo.isEncoder()) {
                arrayList.add(mediaCodecInfo);
            }
        }
        return arrayList;
    }

    boolean isHardwareEncoder(String str) {
        String lowerCase = str.toLowerCase();
        return !(lowerCase.startsWith("omx.google.") || lowerCase.startsWith("c2.android.") || !(lowerCase.startsWith("omx.") || lowerCase.startsWith("c2.")));
    }

    MediaCodecInfo findDeviceEncoder(List<MediaCodecInfo> list, String str, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        for (MediaCodecInfo mediaCodecInfo : list) {
            for (String str2 : mediaCodecInfo.getSupportedTypes()) {
                if (str2.equalsIgnoreCase(str)) {
                    arrayList.add(mediaCodecInfo);
                    break;
                }
            }
        }
        LOG.i("findDeviceEncoder -", "type:", str, "encoders:", Integer.valueOf(arrayList.size()));
        if (i == 1) {
            Collections.sort(arrayList, new Comparator<MediaCodecInfo>() { // from class: com.otaliastudios.cameraview.internal.DeviceEncoders.1
                @Override // java.util.Comparator
                public int compare(MediaCodecInfo mediaCodecInfo2, MediaCodecInfo mediaCodecInfo3) {
                    return Boolean.compare(DeviceEncoders.this.isHardwareEncoder(mediaCodecInfo3.getName()), DeviceEncoders.this.isHardwareEncoder(mediaCodecInfo2.getName()));
                }
            });
        }
        if (arrayList.size() < i2 + 1) {
            throw new RuntimeException("No encoders for type:" + str);
        }
        return (MediaCodecInfo) arrayList.get(i2);
    }

    public Size getSupportedVideoSize(Size size) {
        if (!ENABLED) {
            return size;
        }
        int width = size.getWidth();
        int height = size.getHeight();
        double d = ((double) width) / ((double) height);
        CameraLogger cameraLogger = LOG;
        cameraLogger.i("getSupportedVideoSize - started. width:", Integer.valueOf(width), "height:", Integer.valueOf(height));
        if (((Integer) this.mVideoCapabilities.getSupportedWidths().getUpper()).intValue() < width) {
            Integer num = (Integer) this.mVideoCapabilities.getSupportedWidths().getUpper();
            width = num.intValue();
            int iRound = (int) Math.round(((double) width) / d);
            cameraLogger.i("getSupportedVideoSize - exceeds maxWidth! width:", num, "height:", Integer.valueOf(iRound));
            height = iRound;
        }
        if (((Integer) this.mVideoCapabilities.getSupportedHeights().getUpper()).intValue() < height) {
            Integer num2 = (Integer) this.mVideoCapabilities.getSupportedHeights().getUpper();
            int iIntValue = num2.intValue();
            int iRound2 = (int) Math.round(((double) iIntValue) * d);
            cameraLogger.i("getSupportedVideoSize - exceeds maxHeight! width:", Integer.valueOf(iRound2), "height:", num2);
            height = iIntValue;
            width = iRound2;
        }
        while (width % this.mVideoCapabilities.getWidthAlignment() != 0) {
            width--;
        }
        while (height % this.mVideoCapabilities.getHeightAlignment() != 0) {
            height--;
        }
        LOG.i("getSupportedVideoSize - aligned. width:", Integer.valueOf(width), "height:", Integer.valueOf(height));
        if (!this.mVideoCapabilities.getSupportedWidths().contains(Integer.valueOf(width))) {
            throw new VideoException("Width not supported after adjustment. Desired:" + width + " Range:" + this.mVideoCapabilities.getSupportedWidths());
        }
        if (!this.mVideoCapabilities.getSupportedHeights().contains(Integer.valueOf(height))) {
            throw new VideoException("Height not supported after adjustment. Desired:" + height + " Range:" + this.mVideoCapabilities.getSupportedHeights());
        }
        try {
            if (!this.mVideoCapabilities.getSupportedHeightsFor(width).contains(Integer.valueOf(height))) {
                int iIntValue2 = ((Integer) this.mVideoCapabilities.getSupportedWidths().getLower()).intValue();
                int widthAlignment = this.mVideoCapabilities.getWidthAlignment();
                int i = width;
                while (i >= iIntValue2) {
                    i -= 32;
                    while (i % widthAlignment != 0) {
                        i--;
                    }
                    int iRound3 = (int) Math.round(((double) i) / d);
                    if (this.mVideoCapabilities.getSupportedHeightsFor(i).contains(Integer.valueOf(iRound3))) {
                        LOG.w("getSupportedVideoSize - restarting with smaller size.");
                        return getSupportedVideoSize(new Size(i, iRound3));
                    }
                }
            }
        } catch (IllegalArgumentException unused) {
        }
        if (!this.mVideoCapabilities.isSizeSupported(width, height)) {
            throw new VideoException("Size not supported for unknown reason. Might be an aspect ratio issue. Desired size:" + new Size(width, height));
        }
        return new Size(width, height);
    }

    public int getSupportedVideoBitRate(int i) {
        if (!ENABLED) {
            return i;
        }
        Integer num = (Integer) this.mVideoCapabilities.getBitrateRange().clamp(Integer.valueOf(i));
        int iIntValue = num.intValue();
        LOG.i("getSupportedVideoBitRate -", "inputRate:", Integer.valueOf(i), "adjustedRate:", num);
        return iIntValue;
    }

    public int getSupportedVideoFrameRate(Size size, int i) {
        if (!ENABLED) {
            return i;
        }
        int iDoubleValue = (int) ((Double) this.mVideoCapabilities.getSupportedFrameRatesFor(size.getWidth(), size.getHeight()).clamp(Double.valueOf(i))).doubleValue();
        LOG.i("getSupportedVideoFrameRate -", "inputRate:", Integer.valueOf(i), "adjustedRate:", Integer.valueOf(iDoubleValue));
        return iDoubleValue;
    }

    public int getSupportedAudioBitRate(int i) {
        if (!ENABLED) {
            return i;
        }
        Integer num = (Integer) this.mAudioCapabilities.getBitrateRange().clamp(Integer.valueOf(i));
        int iIntValue = num.intValue();
        LOG.i("getSupportedAudioBitRate -", "inputRate:", Integer.valueOf(i), "adjustedRate:", num);
        return iIntValue;
    }

    public String getVideoEncoder() {
        MediaCodecInfo mediaCodecInfo = this.mVideoEncoder;
        if (mediaCodecInfo != null) {
            return mediaCodecInfo.getName();
        }
        return null;
    }

    public String getAudioEncoder() {
        MediaCodecInfo mediaCodecInfo = this.mAudioEncoder;
        if (mediaCodecInfo != null) {
            return mediaCodecInfo.getName();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public void tryConfigureVideo(String str, Size size, int i, int i2) throws Throwable {
        MediaCodec mediaCodecCreateByCodecName;
        if (this.mVideoEncoder == null) {
            return;
        }
        MediaCodec mediaCodec = null;
        Object[] objArr = 0;
        try {
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, size.getWidth(), size.getHeight());
            mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
            mediaFormatCreateVideoFormat.setInteger("bitrate", i2);
            mediaFormatCreateVideoFormat.setInteger("frame-rate", i);
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(this.mVideoEncoder.getName());
            try {
                try {
                    mediaCodecCreateByCodecName.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                    if (mediaCodecCreateByCodecName != null) {
                        try {
                            mediaCodecCreateByCodecName.release();
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    throw new VideoException("Failed to configure video codec: " + e.getMessage());
                }
            } catch (Throwable th) {
                th = th;
                mediaCodec = mediaCodecCreateByCodecName;
                if (mediaCodec != null) {
                    try {
                        mediaCodec.release();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodecCreateByCodecName = null;
        } catch (Throwable th2) {
            th = th2;
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public void tryConfigureAudio(String str, int i, int i2, int i3) throws Throwable {
        if (this.mAudioEncoder == null) {
            return;
        }
        MediaCodec mediaCodec = 0;
        Object[] objArr = 0;
        try {
            try {
                MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(str, i2, i3);
                mediaFormatCreateAudioFormat.setInteger("channel-mask", i3 == 2 ? 12 : 16);
                mediaFormatCreateAudioFormat.setInteger("bitrate", i);
                MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(this.mAudioEncoder.getName());
                try {
                    mediaCodecCreateByCodecName.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
                    if (mediaCodecCreateByCodecName != null) {
                        try {
                            mediaCodecCreateByCodecName.release();
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    throw new AudioException("Failed to configure video audio: " + e.getMessage());
                }
            } catch (Throwable th) {
                th = th;
                mediaCodec = i;
                if (mediaCodec != 0) {
                    try {
                        mediaCodec.release();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
            if (mediaCodec != 0) {
                mediaCodec.release();
            }
            throw th;
        }
    }
}
