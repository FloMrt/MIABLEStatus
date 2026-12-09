package org.apache.olingo.odata2.core.debug;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;
import java.io.Writer;
import java.net.URI;
import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.core.ep.util.JsonStreamWriter;

/* JADX INFO: loaded from: classes5.dex */
public class DebugInfoRequest implements DebugInfo {
    private final Map<String, List<String>> headers;
    private final String method;
    private final String protocol;
    private final URI uri;

    public DebugInfoRequest(String str, URI uri, String str2, Map<String, List<String>> map) {
        this.method = str;
        this.uri = uri;
        this.protocol = str2;
        this.headers = map;
    }

    @Override // org.apache.olingo.odata2.core.debug.DebugInfo
    public String getName() {
        return "Request";
    }

    @Override // org.apache.olingo.odata2.core.debug.DebugInfo
    public void appendJson(JsonStreamWriter jsonStreamWriter) throws IOException {
        jsonStreamWriter.beginObject().namedStringValueRaw(FirebaseAnalytics.Param.METHOD, this.method.toString()).separator().namedStringValue("uri", this.uri.toString()).separator().namedStringValue("protocol", this.protocol);
        if (!this.headers.isEmpty()) {
            jsonStreamWriter.separator().name("headers").beginObject();
            boolean z = true;
            for (Map.Entry<String, List<String>> entry : this.headers.entrySet()) {
                for (String str : entry.getValue()) {
                    if (str != null) {
                        if (!z) {
                            jsonStreamWriter.separator();
                        }
                        jsonStreamWriter.namedStringValue(entry.getKey(), str);
                        z = false;
                    }
                }
            }
            jsonStreamWriter.endObject();
        }
        jsonStreamWriter.endObject();
    }

    @Override // org.apache.olingo.odata2.core.debug.DebugInfo
    public void appendHtml(Writer writer) throws IOException {
        writer.append("<h2>Request Method</h2>\n").append("<p>").append((CharSequence) this.method).append("</p>\n").append("<h2>Request URI</h2>\n").append("<p>").append((CharSequence) ODataDebugResponseWrapper.escapeHtml(this.uri.toString())).append("</p>\n").append("<h2>Request Protocol</h2>\n").append("<p>").append((CharSequence) this.protocol).append("</p>\n");
        writer.append("<h2>Request Headers</h2>\n").append("<table>\n<thead>\n").append("<tr><th class=\"name\">Name</th><th class=\"value\">Value</th></tr>\n").append("</thead>\n<tbody>\n");
        for (Map.Entry<String, List<String>> entry : this.headers.entrySet()) {
            for (String str : entry.getValue()) {
                if (str != null) {
                    writer.append("<tr><td class=\"name\">").append((CharSequence) entry.getKey()).append("</td>").append("<td class=\"value\">").append((CharSequence) ODataDebugResponseWrapper.escapeHtml(str)).append("</td></tr>\n");
                }
            }
        }
        writer.append("</tbody>\n</table>\n");
    }
}
