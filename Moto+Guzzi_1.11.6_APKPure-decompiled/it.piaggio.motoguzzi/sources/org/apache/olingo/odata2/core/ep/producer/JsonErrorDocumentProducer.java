package org.apache.olingo.odata2.core.ep.producer;

import java.io.IOException;
import java.io.Writer;
import java.util.Locale;
import org.apache.olingo.odata2.core.ep.util.JsonStreamWriter;

/* JADX INFO: loaded from: classes5.dex */
public class JsonErrorDocumentProducer {
    public void writeErrorDocument(Writer writer, String str, String str2, Locale locale, String str3) throws IOException {
        String string;
        String str4;
        JsonStreamWriter jsonStreamWriter = new JsonStreamWriter(writer);
        JsonStreamWriter jsonStreamWriterBeginObject = jsonStreamWriter.beginObject().name("error").beginObject().namedStringValue("code", str).separator().name("message").beginObject();
        if (locale == null || locale.getLanguage() == null) {
            string = null;
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(locale.getLanguage());
            if (locale.getCountry() == null || locale.getCountry().isEmpty()) {
                str4 = "";
            } else {
                str4 = "-" + locale.getCountry();
            }
            sb.append(str4);
            string = sb.toString();
        }
        jsonStreamWriterBeginObject.namedStringValueRaw("lang", string).separator().namedStringValue("value", str2).endObject();
        if (str3 != null) {
            jsonStreamWriter.separator().namedStringValue("innererror", str3);
        }
        jsonStreamWriter.endObject().endObject();
    }
}
