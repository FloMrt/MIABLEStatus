package org.apache.olingo.odata2.core.ep.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes5.dex */
public class CircleStreamBuffer {
    private static final int DEFAULT_CAPACITY = 8192;
    private static final int MAX_CAPACITY = 262144;
    private static final int NEW_BUFFER_RESIZE_FACTOR = 2;
    private static final int READ_EOF = -1;
    private Queue<ByteBuffer> bufferQueue;
    private int currentAllocateCapacity;
    private ByteBuffer currentWriteBuffer;
    private InternalInputStream inStream;
    private InternalOutputStream outStream;
    private boolean readClosed;
    private boolean writeClosed;
    private boolean writeMode;

    public CircleStreamBuffer() {
        this(8192);
    }

    public CircleStreamBuffer(int i) {
        this.currentAllocateCapacity = 8192;
        this.writeMode = true;
        this.writeClosed = false;
        this.readClosed = false;
        this.bufferQueue = new LinkedBlockingQueue();
        this.currentAllocateCapacity = i;
        createNewWriteBuffer();
        this.inStream = new InternalInputStream(this);
        this.outStream = new InternalOutputStream(this);
    }

    public InputStream getInputStream() {
        return this.inStream;
    }

    public OutputStream getOutputStream() {
        return this.outStream;
    }

    public void closeWrite() {
        this.writeClosed = true;
    }

    public void closeRead() {
        this.readClosed = true;
        ByteBuffer byteBufferPoll = this.bufferQueue.poll();
        while (byteBufferPoll != null) {
            byteBufferPoll.clear();
            byteBufferPoll = this.bufferQueue.poll();
        }
    }

    public void close() {
        closeWrite();
        closeRead();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int remaining() throws IOException {
        if (this.writeMode) {
            return this.currentWriteBuffer.remaining();
        }
        ByteBuffer readBuffer = getReadBuffer();
        if (readBuffer == null) {
            return 0;
        }
        return readBuffer.remaining();
    }

    private ByteBuffer getReadBuffer() throws IOException {
        ByteBuffer byteBufferPeek;
        if (this.readClosed) {
            throw new IOException("Tried to read from closed stream.");
        }
        boolean z = true;
        if (this.writeMode) {
            this.writeMode = false;
            byteBufferPeek = null;
        } else {
            byteBufferPeek = this.bufferQueue.peek();
            if (byteBufferPeek == null || byteBufferPeek.hasRemaining()) {
                z = false;
            } else {
                byteBufferPeek = this.bufferQueue.poll();
            }
        }
        if (!z) {
            return byteBufferPeek;
        }
        ByteBuffer byteBufferPeek2 = this.bufferQueue.peek();
        if (byteBufferPeek2 != null) {
            byteBufferPeek2.flip();
        }
        return getReadBuffer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int read(byte[] bArr, int i, int i2) throws IOException {
        ByteBuffer readBuffer = getReadBuffer();
        if (readBuffer == null) {
            return -1;
        }
        int iRemaining = readBuffer.remaining();
        if (i2 >= iRemaining) {
            i2 = iRemaining;
        }
        readBuffer.get(bArr, i, i2);
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int read() throws IOException {
        ByteBuffer readBuffer = getReadBuffer();
        if (readBuffer == null) {
            return -1;
        }
        return readBuffer.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void write(byte[] bArr, int i, int i2) throws IOException {
        getWriteBuffer(i2).put(bArr, i, i2);
    }

    private ByteBuffer getWriteBuffer(int i) throws IOException {
        if (this.writeClosed) {
            throw new IOException("Tried to write into closed stream.");
        }
        if (this.writeMode) {
            if (remaining() < i) {
                createNewWriteBuffer(i);
            }
        } else {
            this.writeMode = true;
            createNewWriteBuffer();
        }
        return this.currentWriteBuffer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void write(int i) throws IOException {
        getWriteBuffer(1).put((byte) i);
    }

    private void createNewWriteBuffer() {
        createNewWriteBuffer(this.currentAllocateCapacity);
    }

    private void createNewWriteBuffer(int i) {
        ByteBuffer byteBufferAllocateBuffer = allocateBuffer(i);
        this.bufferQueue.add(byteBufferAllocateBuffer);
        this.currentWriteBuffer = byteBufferAllocateBuffer;
    }

    private ByteBuffer allocateBuffer(int i) {
        if (i > 262144) {
            this.currentAllocateCapacity = 262144;
            return ByteBuffer.allocate(i);
        }
        int i2 = this.currentAllocateCapacity;
        if (i <= i2) {
            int i3 = i2 * 2;
            this.currentAllocateCapacity = i3;
            if (i3 > 262144) {
                this.currentAllocateCapacity = 262144;
            }
        } else {
            this.currentAllocateCapacity = i;
        }
        return ByteBuffer.allocate(this.currentAllocateCapacity);
    }

    private static class InternalInputStream extends InputStream {
        private final CircleStreamBuffer inBuffer;

        public InternalInputStream(CircleStreamBuffer circleStreamBuffer) {
            this.inBuffer = circleStreamBuffer;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.inBuffer.remaining();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            return this.inBuffer.read();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            return this.inBuffer.read(bArr, i, i2);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.inBuffer.closeRead();
        }
    }

    private static class InternalOutputStream extends OutputStream {
        private final CircleStreamBuffer outBuffer;

        public InternalOutputStream(CircleStreamBuffer circleStreamBuffer) {
            this.outBuffer = circleStreamBuffer;
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            this.outBuffer.write(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.outBuffer.write(bArr, i, i2);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.outBuffer.closeWrite();
        }
    }
}
