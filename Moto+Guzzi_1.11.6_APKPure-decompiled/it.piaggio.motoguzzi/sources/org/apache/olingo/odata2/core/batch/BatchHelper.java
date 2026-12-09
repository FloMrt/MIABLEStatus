package org.apache.olingo.odata2.core.batch;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.UUID;
import org.apache.olingo.odata2.api.client.batch.BatchChangeSetPart;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.core.commons.ContentType;
import org.apache.olingo.odata2.core.exception.ODataRuntimeException;

/* JADX INFO: loaded from: classes5.dex */
public class BatchHelper {
    public static final String BINARY_ENCODING = "binary";
    public static Charset DEFAULT_CHARSET = Charset.forName("UTF-8");
    public static String DEFAULT_ENCODING = "UTF-8";
    public static final String HTTP_CONTENT_ID = "Content-Id";
    public static final String HTTP_CONTENT_TRANSFER_ENCODING = "Content-Transfer-Encoding";
    public static final String ISO_ENCODING = "ISO-8859-1";
    public static final String MIME_HEADER_CONTENT_ID = "MimeHeader-ContentId";
    public static final String REQUEST_HEADER_CONTENT_ID = "RequestHeader-ContentId";
    public static final String UTF8_ENCODING = "UTF-8";

    protected static String generateBoundary(String str) {
        return str + "_" + UUID.randomUUID().toString();
    }

    protected static byte[] getBytes(String str) {
        try {
            return str.getBytes(DEFAULT_ENCODING);
        } catch (UnsupportedEncodingException e) {
            throw new ODataRuntimeException(e);
        }
    }

    public static Charset extractCharset(Map<String, String> map) {
        String value;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey().equalsIgnoreCase("Content-Type")) {
                value = entry.getValue();
                return getCharset(value);
            }
        }
        value = null;
        return getCharset(value);
    }

    public static Charset extractCharset(ContentType contentType) {
        if (contentType != null) {
            String str = contentType.getParameters().get("charset");
            if (str == null) {
                if (contentType.isCompatible(ContentType.APPLICATION_JSON) || contentType.getSubtype().contains(Edm.PREFIX_XML)) {
                    setDefaultValues("UTF-8");
                    return Charset.forName("UTF-8");
                }
            } else {
                setDefaultValues(str);
                return Charset.forName(str);
            }
        }
        setDefaultValues("ISO-8859-1");
        return Charset.forName("ISO-8859-1");
    }

    private static Charset getCharset(String str) {
        ContentType contentType = ContentType.parse(str);
        if (contentType != null) {
            String str2 = contentType.getParameters().get("charset");
            if (str2 != null && Charset.isSupported(str2)) {
                setDefaultValues(str2);
                return Charset.forName(str2);
            }
            if (contentType.isCompatible(ContentType.APPLICATION_JSON) || contentType.getSubtype().contains(Edm.PREFIX_XML)) {
                setDefaultValues("UTF-8");
                return Charset.forName("UTF-8");
            }
        }
        setDefaultValues("ISO-8859-1");
        return Charset.forName("ISO-8859-1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setDefaultValues(String str) {
        DEFAULT_CHARSET = Charset.forName(str);
        DEFAULT_ENCODING = str;
    }

    static class BodyBuilder {
        public static final int DEFAULT_SIZE = 8192;
        private final Charset CHARSET_ISO_8859_1 = Charset.forName("iso-8859-1");
        private ByteBuffer buffer = ByteBuffer.allocate(8192);
        private boolean isClosed = false;

        BodyBuilder() {
        }

        public byte[] getContent() {
            this.isClosed = true;
            byte[] bArr = new byte[this.buffer.position()];
            this.buffer.flip();
            ByteBuffer byteBuffer = this.buffer;
            byteBuffer.get(bArr, 0, byteBuffer.limit());
            return bArr;
        }

        public InputStream getContentAsStream() {
            return new ByteArrayInputStream(getContent());
        }

        public String getContentAsString(Charset charset) {
            return new String(getContent(), charset);
        }

        public int getLength() {
            int iLimit = this.buffer.limit();
            int iPosition = this.buffer.position();
            ByteBuffer byteBuffer = this.buffer;
            return iLimit > iPosition ? byteBuffer.limit() : byteBuffer.position();
        }

        public BodyBuilder append(String str) {
            put(str.getBytes(this.CHARSET_ISO_8859_1));
            return this;
        }

        private void put(byte[] bArr) {
            if (this.isClosed) {
                throw new RuntimeException("BodyBuilder is closed.");
            }
            if (this.buffer.remaining() < bArr.length) {
                this.buffer.flip();
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate((this.buffer.limit() * 2) + bArr.length);
                byteBufferAllocate.put(this.buffer);
                this.buffer = byteBufferAllocate;
            }
            this.buffer.put(bArr);
        }

        public BodyBuilder append(int i) {
            return append(String.valueOf(i));
        }

        public BodyBuilder append(Body body) {
            put(body.getContent());
            return this;
        }

        public String toString() {
            return new String(this.buffer.array(), 0, this.buffer.position());
        }

        public int calculateLength(Object obj) {
            if (obj != null) {
                if (obj instanceof String) {
                    if (BatchHelper.DEFAULT_ENCODING.equalsIgnoreCase("ISO-8859-1")) {
                        try {
                            return ((String) obj).getBytes("UTF-8").length;
                        } catch (UnsupportedEncodingException e) {
                            throw new ODataRuntimeException(e);
                        }
                    }
                    return getLength();
                }
                return getLength();
            }
            return getLength();
        }
    }

    static class Body {
        private static final int BUFFER_SIZE = 8192;
        public static final byte[] EMPTY_BYTES = new byte[0];
        private final byte[] content;

        public Body(BatchChangeSetPart batchChangeSetPart) {
            this.content = getBody(batchChangeSetPart);
        }

        public Body(ODataResponse oDataResponse) {
            this.content = getBody(oDataResponse);
        }

        public Body() {
            this.content = EMPTY_BYTES;
        }

        public int getLength() {
            return this.content.length;
        }

        public byte[] getContent() {
            return this.content;
        }

        public boolean isEmpty() {
            return this.content.length == 0;
        }

        private byte[] getBody(BatchChangeSetPart batchChangeSetPart) {
            if (batchChangeSetPart == null || batchChangeSetPart.getBodyAsBytes() == null) {
                return EMPTY_BYTES;
            }
            return batchChangeSetPart.getBodyAsBytes();
        }

        /* JADX WARN: Code duplicated, block: B:54:0x009a  */
        /* JADX WARN: Code duplicated, block: B:65:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:67:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        private byte[] getBody(ODataResponse oDataResponse) throws Throwable {
            WritableByteChannel writableByteChannel;
            WritableByteChannel writableByteChannel2;
            if (oDataResponse == null) {
                return EMPTY_BYTES;
            }
            Object entity = oDataResponse.getEntity();
            if (entity == null) {
                return EMPTY_BYTES;
            }
            if (entity instanceof InputStream) {
                ReadableByteChannel readableByteChannel = null;
                writableByteChannelNewChannel = null;
                WritableByteChannel writableByteChannelNewChannel = null;
                readableByteChannel = null;
                try {
                    BatchHelper.extractCharset(ContentType.parse(oDataResponse.getHeader("Content-Type")));
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8192);
                    ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel((InputStream) entity);
                    try {
                        writableByteChannelNewChannel = Channels.newChannel(byteArrayOutputStream);
                        while (readableByteChannelNewChannel.read(byteBufferAllocate) > 0) {
                            byteBufferAllocate.flip();
                            writableByteChannelNewChannel.write(byteBufferAllocate);
                            byteBufferAllocate.rewind();
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        if (readableByteChannelNewChannel != null) {
                            try {
                                readableByteChannelNewChannel.close();
                            } catch (IOException e) {
                                throw new ODataRuntimeException("Error closing the Readable Byte Channel", e);
                            }
                        }
                        if (writableByteChannelNewChannel == null) {
                            return byteArray;
                        }
                        try {
                            writableByteChannelNewChannel.close();
                            return byteArray;
                        } catch (IOException e2) {
                            throw new ODataRuntimeException("Error closing the Writable Byte Channel", e2);
                        }
                    } catch (IOException unused) {
                        writableByteChannel2 = writableByteChannelNewChannel;
                        readableByteChannel = readableByteChannelNewChannel;
                        try {
                            throw new ODataRuntimeException("Error on reading request content");
                        } catch (Throwable th) {
                            writableByteChannel = writableByteChannel2;
                            th = th;
                            if (readableByteChannel != null) {
                                try {
                                    readableByteChannel.close();
                                } catch (IOException e3) {
                                    throw new ODataRuntimeException("Error closing the Readable Byte Channel", e3);
                                }
                            }
                            if (writableByteChannel != null) {
                                throw th;
                            }
                            try {
                                writableByteChannel.close();
                                throw th;
                            } catch (IOException e4) {
                                throw new ODataRuntimeException("Error closing the Writable Byte Channel", e4);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        WritableByteChannel writableByteChannel3 = writableByteChannelNewChannel;
                        readableByteChannel = readableByteChannelNewChannel;
                        writableByteChannel = writableByteChannel3;
                        if (readableByteChannel != null) {
                            readableByteChannel.close();
                        }
                        if (writableByteChannel != null) {
                            throw th;
                        }
                        writableByteChannel.close();
                        throw th;
                    }
                } catch (IOException unused2) {
                    writableByteChannel2 = null;
                } catch (Throwable th3) {
                    th = th3;
                    writableByteChannel = null;
                }
            } else {
                if (entity instanceof byte[]) {
                    BatchHelper.setDefaultValues("ISO-8859-1");
                    return (byte[]) entity;
                }
                if (entity instanceof String) {
                    BatchHelper.setDefaultValues("UTF-8");
                    return ((String) entity).getBytes(BatchHelper.DEFAULT_CHARSET);
                }
                throw new ODataRuntimeException("Error on reading request content for entity type:" + entity.getClass());
            }
        }
    }
}
