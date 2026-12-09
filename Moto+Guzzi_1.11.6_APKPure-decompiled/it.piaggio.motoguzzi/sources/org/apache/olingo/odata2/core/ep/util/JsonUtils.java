package org.apache.olingo.odata2.core.ep.util;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import org.apache.olingo.odata2.api.ep.EntityProviderException;

/* JADX INFO: loaded from: classes5.dex */
public class JsonUtils {
    public static String createODataContextValueForTombstone(String str) {
        return FormatJson.DELTA_CONTEXT_PREFIX + str + FormatJson.DELTA_CONTEXT_POSTFIX;
    }

    public static int startJson(JsonReader jsonReader) throws EntityProviderException {
        try {
            if (JsonToken.BEGIN_OBJECT != jsonReader.peek()) {
                return 0;
            }
            jsonReader.beginObject();
            if (JsonToken.NAME == jsonReader.peek()) {
                String strNextName = jsonReader.nextName();
                if (!("d".equals(strNextName) ^ FormatJson.RESULTS.equals(strNextName))) {
                    throw new EntityProviderException(EntityProviderException.COMMON, strNextName + " not expected, only d or results");
                }
            }
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (JsonToken.BEGIN_OBJECT == jsonTokenPeek) {
                jsonReader.beginObject();
                return 2;
            }
            if (JsonToken.BEGIN_ARRAY != jsonTokenPeek) {
                return 1;
            }
            throw new EntityProviderException(EntityProviderException.COMMON, "Array not expected");
        } catch (IOException e) {
            throw new EntityProviderException(EntityProviderException.COMMON, e);
        }
    }

    public static boolean endJson(JsonReader jsonReader, int i) throws IOException, EntityProviderException {
        for (int i2 = 0; i2 < i; i2++) {
            jsonReader.endObject();
        }
        return jsonReader.peek() == JsonToken.END_DOCUMENT;
    }
}
