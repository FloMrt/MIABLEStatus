package org.apache.olingo.odata2.core.ep.consumer;

import com.facebook.internal.security.CertificateUtil;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.processor.ODataErrorContext;
import org.apache.olingo.odata2.core.commons.ContentType;

/* JADX INFO: loaded from: classes5.dex */
public class JsonErrorDocumentConsumer {
    private static final Map<String, Locale> AVAILABLE_LOCALES = new HashMap();
    private static final String DEFAULT_CHARSET = "UTF-8";

    static {
        for (Locale locale : Locale.getAvailableLocales()) {
            AVAILABLE_LOCALES.put(locale.getLanguage() + "-" + locale.getCountry(), locale);
        }
    }

    public ODataErrorContext readError(InputStream inputStream) throws EntityProviderException {
        try {
            return parseJson(createJsonReader(inputStream));
        } catch (IOException e) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getMessage()), e);
        }
    }

    private ODataErrorContext parseJson(JsonReader jsonReader) throws IOException, EntityProviderException {
        if (jsonReader.hasNext()) {
            jsonReader.beginObject();
            String strNextName = jsonReader.nextName();
            if ("error".equals(strNextName)) {
                ODataErrorContext error = parseError(jsonReader);
                error.setContentType(ContentType.APPLICATION_JSON.toContentTypeString());
                return error;
            }
            throw new EntityProviderException(EntityProviderException.INVALID_STATE.addContent("Invalid object with name '" + strNextName + "' found."));
        }
        throw new EntityProviderException(EntityProviderException.INVALID_STATE.addContent("No content to parse found."));
    }

    private ODataErrorContext parseError(JsonReader jsonReader) throws IOException, EntityProviderException {
        ODataErrorContext oDataErrorContext = new ODataErrorContext();
        jsonReader.beginObject();
        boolean z = false;
        boolean z2 = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("code".equals(strNextName)) {
                oDataErrorContext.setErrorCode(getValue(jsonReader));
                z = true;
            } else if ("message".equals(strNextName)) {
                parseMessage(jsonReader, oDataErrorContext);
                z2 = true;
            } else if ("innererror".equals(strNextName)) {
                parseInnerError(jsonReader, oDataErrorContext);
            } else {
                throw new EntityProviderException(EntityProviderException.INVALID_STATE.addContent("Invalid name '" + strNextName + "' found."));
            }
        }
        if (!z) {
            throw new EntityProviderException(EntityProviderException.MISSING_PROPERTY.addContent("Mandatory 'code' property not found.'"));
        }
        if (!z2) {
            throw new EntityProviderException(EntityProviderException.MISSING_PROPERTY.addContent("Mandatory 'message' property not found.'"));
        }
        jsonReader.endObject();
        return oDataErrorContext;
    }

    private void parseInnerError(JsonReader jsonReader, ODataErrorContext oDataErrorContext) throws IOException {
        JsonToken jsonTokenPeek = jsonReader.peek();
        if (jsonTokenPeek == JsonToken.STRING) {
            oDataErrorContext.setInnerError(jsonReader.nextString());
        } else if (jsonTokenPeek == JsonToken.BEGIN_OBJECT) {
            oDataErrorContext.setInnerError(readJson(jsonReader));
        }
    }

    private String readJson(JsonReader jsonReader) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (jsonReader.hasNext()) {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek == JsonToken.NAME) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                String strNextName = jsonReader.nextName();
                sb.append("\"");
                sb.append(strNextName);
                sb.append("\"");
                sb.append(CertificateUtil.DELIMITER);
            } else if (jsonTokenPeek == JsonToken.BEGIN_OBJECT) {
                jsonReader.beginObject();
                sb.append("{");
                sb.append(readJson(jsonReader));
                sb.append("}");
                jsonReader.endObject();
            } else if (jsonTokenPeek == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                sb.append("[");
                sb.append(readJson(jsonReader));
                sb.append("]");
                jsonReader.endArray();
            } else {
                sb.append("\"");
                sb.append(jsonReader.nextString());
                sb.append("\"");
            }
        }
        return sb.toString();
    }

    private void parseMessage(JsonReader jsonReader, ODataErrorContext oDataErrorContext) throws IOException, EntityProviderException {
        jsonReader.beginObject();
        boolean z = false;
        boolean z2 = false;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("lang".equals(strNextName)) {
                String value = getValue(jsonReader);
                if (value != null) {
                    oDataErrorContext.setLocale(getLocale(value));
                }
                z = true;
            } else if ("value".equals(strNextName)) {
                oDataErrorContext.setMessage(getValue(jsonReader));
                z2 = true;
            } else {
                throw new EntityProviderException(EntityProviderException.INVALID_STATE.addContent("Invalid name '" + strNextName + "' found."));
            }
        }
        if (!z) {
            throw new EntityProviderException(EntityProviderException.MISSING_PROPERTY.addContent("Mandatory 'lang' property not found.'"));
        }
        if (!z2) {
            throw new EntityProviderException(EntityProviderException.MISSING_PROPERTY.addContent("Mandatory 'value' property not found.'"));
        }
        jsonReader.endObject();
    }

    private Locale getLocale(String str) {
        return AVAILABLE_LOCALES.get(str);
    }

    private String getValue(JsonReader jsonReader) throws IOException {
        if (JsonToken.NULL == jsonReader.peek()) {
            jsonReader.skipValue();
            return null;
        }
        return jsonReader.nextString();
    }

    private JsonReader createJsonReader(InputStream inputStream) throws EntityProviderException {
        if (inputStream == null) {
            throw new EntityProviderException(EntityProviderException.INVALID_STATE.addContent("Got not supported NULL object as content to de-serialize."));
        }
        try {
            return new JsonReader(new InputStreamReader(inputStream, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
        }
    }
}
