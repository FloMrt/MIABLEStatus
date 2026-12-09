package org.apache.olingo.odata2.api.processor;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.olingo.odata2.api.commons.HttpStatusCodes;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.rt.RuntimeDelegate;
import org.apache.olingo.odata2.core.commons.ContentType;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ODataResponse {
    private static final Charset DEFAULT_CHARSET = Charset.forName(ContentType.CHARSET_UTF_8);
    public static final Pattern CHARSET_MATCHER_PATTERN = Pattern.compile("(charset=[\\w-]*)", 2);

    public abstract void close() throws IOException;

    public abstract boolean containsHeader(String str);

    public abstract String getContentHeader();

    public abstract String getETag();

    public abstract Object getEntity();

    public abstract String getHeader(String str);

    public abstract Set<String> getHeaderNames();

    public abstract String getIdLiteral();

    public abstract HttpStatusCodes getStatus();

    protected ODataResponse() {
    }

    public InputStream getEntityAsStream() throws ODataException {
        Object entity = getEntity();
        if (entity instanceof InputStream) {
            return (InputStream) entity;
        }
        if (entity instanceof byte[]) {
            return new ByteArrayInputStream((byte[]) entity);
        }
        if (entity instanceof String) {
            return getInputStream((String) entity);
        }
        StringBuilder sb = new StringBuilder("Entity is not an instance of an InputStream (entity class: ");
        sb.append(entity == null ? "NULL" : entity.getClass());
        sb.append(Constants.CLOSER);
        throw new ODataException(sb.toString());
    }

    private InputStream getInputStream(String str) throws ODataException {
        try {
            String contentHeader = getContentHeader();
            Charset charsetForName = DEFAULT_CHARSET;
            if (contentHeader != null) {
                Matcher matcher = CHARSET_MATCHER_PATTERN.matcher(contentHeader);
                if (matcher.find()) {
                    charsetForName = Charset.forName(matcher.group(0).split(Constants.compare)[1]);
                }
            }
            return new ByteArrayInputStream(str.getBytes(charsetForName));
        } catch (Exception unused) {
            throw new ODataException("Unexpected exception for wrapping of String entity into InputStream.");
        }
    }

    public static ODataResponseBuilder status(HttpStatusCodes httpStatusCodes) {
        return newBuilder().status(httpStatusCodes);
    }

    public static ODataResponseBuilder fromResponse(ODataResponse oDataResponse) {
        return newBuilder().fromResponse(oDataResponse);
    }

    public static ODataResponseBuilder entity(Object obj) {
        return newBuilder().entity(obj);
    }

    public static ODataResponseBuilder header(String str, String str2) {
        return newBuilder().header(str, str2);
    }

    public static ODataResponseBuilder contentHeader(String str) {
        return newBuilder().contentHeader(str);
    }

    public static ODataResponseBuilder newBuilder() {
        return ODataResponseBuilder.newInstance();
    }

    public static abstract class ODataResponseBuilder {
        public abstract ODataResponse build();

        public abstract ODataResponseBuilder contentHeader(String str);

        public abstract ODataResponseBuilder eTag(String str);

        public abstract ODataResponseBuilder entity(Object obj);

        protected abstract ODataResponseBuilder fromResponse(ODataResponse oDataResponse);

        public abstract ODataResponseBuilder header(String str, String str2);

        public abstract ODataResponseBuilder idLiteral(String str);

        public abstract ODataResponseBuilder status(HttpStatusCodes httpStatusCodes);

        protected ODataResponseBuilder() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static ODataResponseBuilder newInstance() {
            return RuntimeDelegate.createODataResponseBuilder();
        }
    }
}
