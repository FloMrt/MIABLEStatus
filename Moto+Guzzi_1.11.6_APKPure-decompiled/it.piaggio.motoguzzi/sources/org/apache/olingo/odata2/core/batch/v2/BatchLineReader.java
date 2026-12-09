package org.apache.olingo.odata2.core.batch.v2;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.apache.olingo.odata2.core.commons.ContentType;

/* JADX INFO: loaded from: classes5.dex */
public class BatchLineReader {
    public static final String BOUNDARY = "boundary";
    private static final int BUFFER_SIZE = 8192;
    private static final String CONTENT_TYPE = "content-type";
    private static final byte CR = 13;
    public static final String CRLF = "\r\n";
    private static final Charset DEFAULT_CHARSET = Charset.forName("ISO-8859-1");
    public static final String DOUBLE_DASH = "--";
    private static final int EOF = -1;
    private static final byte LF = 10;
    private static final String UTF8_CHARSET = "UTF-8";
    private static final String XML_SUBTYPE = "xml";
    private byte[] buffer;
    private String currentBoundary;
    private Charset currentCharset;
    private int limit;
    private int offset;
    private ReadState readState;
    private InputStream reader;

    public BatchLineReader(InputStream inputStream) {
        this(inputStream, 8192);
    }

    public BatchLineReader(InputStream inputStream, int i) {
        this.currentCharset = DEFAULT_CHARSET;
        this.currentBoundary = null;
        this.readState = new ReadState();
        this.offset = 0;
        this.limit = 0;
        if (i <= 0) {
            throw new IllegalArgumentException("Buffer size must be greater than zero.");
        }
        this.reader = inputStream;
        this.buffer = new byte[i];
    }

    public void close() throws IOException {
        this.reader.close();
    }

    public List<String> toList() throws IOException {
        ArrayList arrayList = new ArrayList();
        String line = readLine();
        if (line != null) {
            this.currentBoundary = line.trim();
            arrayList.add(line);
            while (true) {
                String line2 = readLine();
                if (line2 == null) {
                    break;
                }
                arrayList.add(line2);
            }
        }
        return arrayList;
    }

    public List<Line> toLineList() throws IOException {
        ArrayList arrayList = new ArrayList();
        String line = readLine();
        if (line != null) {
            this.currentBoundary = line.trim();
            arrayList.add(new Line(line, 1));
            int i = 2;
            while (true) {
                String line2 = readLine();
                if (line2 == null) {
                    break;
                }
                arrayList.add(new Line(line2, i));
                i++;
            }
        }
        return arrayList;
    }

    private void updateCurrentCharset(String str) {
        if (str != null) {
            if (isContentTypeHeaderLine(str)) {
                ContentType contentType = ContentType.parse(str.substring(13, str.length() - 2).trim());
                if (contentType != null) {
                    String str2 = contentType.getParameters().get("charset");
                    if (str2 != null) {
                        this.currentCharset = Charset.forName(str2);
                    } else if (contentType.isCompatible(ContentType.APPLICATION_JSON) || contentType.getSubtype().contains("xml")) {
                        this.currentCharset = Charset.forName("UTF-8");
                    } else {
                        this.currentCharset = DEFAULT_CHARSET;
                    }
                    String str3 = contentType.getParameters().get(BOUNDARY);
                    if (str3 != null) {
                        this.currentBoundary = DOUBLE_DASH + str3;
                        return;
                    }
                    return;
                }
                return;
            }
            if ("\r\n".equals(str)) {
                this.readState.foundLinebreak();
            } else if (isBoundary(str)) {
                this.readState.foundBoundary();
            }
        }
    }

    private boolean isContentTypeHeaderLine(String str) {
        return str.toLowerCase(Locale.ENGLISH).startsWith(CONTENT_TYPE);
    }

    private boolean isBoundary(String str) {
        if ((this.currentBoundary + "\r\n").equals(str)) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.currentBoundary);
        sb.append("--\r\n");
        return sb.toString().equals(str);
    }

    String readLine() throws IOException {
        String str;
        if (this.limit == -1) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8192);
        boolean z = false;
        while (!z) {
            if (this.limit == this.offset && fillBuffer() == -1) {
                z = true;
            }
            if (!z) {
                byte[] bArr = this.buffer;
                int i = this.offset;
                this.offset = i + 1;
                byte b = bArr[i];
                byteBufferAllocate = grantBuffer(byteBufferAllocate);
                byteBufferAllocate.put(b);
                if (b != 10) {
                    if (b == 13) {
                        if (this.limit == this.offset) {
                            fillBuffer();
                        }
                        if (this.limit != -1 && this.buffer[this.offset] == 10) {
                            byteBufferAllocate = grantBuffer(byteBufferAllocate);
                            byteBufferAllocate.put((byte) 10);
                            this.offset++;
                        }
                    }
                }
                z = true;
            }
        }
        if (byteBufferAllocate.position() == 0) {
            return null;
        }
        if (this.readState.isReadBody()) {
            str = new String(byteBufferAllocate.array(), 0, byteBufferAllocate.position(), getCurrentCharset());
        } else {
            str = new String(byteBufferAllocate.array(), 0, byteBufferAllocate.position(), DEFAULT_CHARSET);
        }
        updateCurrentCharset(str);
        return str;
    }

    private ByteBuffer grantBuffer(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        byteBuffer.flip();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.limit() * 2);
        byteBufferAllocate.put(byteBuffer);
        return byteBufferAllocate;
    }

    private int fillBuffer() throws IOException {
        InputStream inputStream = this.reader;
        byte[] bArr = this.buffer;
        int i = inputStream.read(bArr, 0, bArr.length);
        this.limit = i;
        this.offset = 0;
        return i;
    }

    private Charset getCurrentCharset() {
        return this.currentCharset;
    }

    private class ReadState {
        private int state;

        private ReadState() {
            this.state = 0;
        }

        public void foundLinebreak() {
            this.state++;
        }

        public void foundBoundary() {
            this.state = 0;
        }

        public boolean isReadBody() {
            return this.state >= 2;
        }

        public String toString() {
            return String.valueOf(this.state);
        }
    }
}
