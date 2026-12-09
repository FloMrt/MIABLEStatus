package org.apache.olingo.odata2.core.debug;

import com.gigya.android.sdk.GigyaDefinitions;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;
import java.io.Writer;
import java.util.Locale;
import org.apache.olingo.odata2.api.exception.ODataMessageException;
import org.apache.olingo.odata2.core.ep.util.JsonStreamWriter;
import org.apache.olingo.odata2.core.exception.MessageService;

/* JADX INFO: loaded from: classes5.dex */
public class DebugInfoException implements DebugInfo {
    private final Exception exception;
    private final Locale locale;

    public DebugInfoException(Exception exc, Locale locale) {
        this.exception = exc;
        this.locale = locale;
    }

    @Override // org.apache.olingo.odata2.core.debug.DebugInfo
    public String getName() {
        return "Stacktrace";
    }

    @Override // org.apache.olingo.odata2.core.debug.DebugInfo
    public void appendJson(JsonStreamWriter jsonStreamWriter) throws IOException {
        jsonStreamWriter.beginObject().name("exceptions").beginArray();
        Throwable cause = this.exception;
        while (cause != null) {
            jsonStreamWriter.beginObject().namedStringValueRaw("class", cause.getClass().getCanonicalName()).separator().namedStringValue("message", getMessageText(cause)).separator();
            jsonStreamWriter.name("invocation");
            appendJsonStackTraceElement(jsonStreamWriter, cause.getStackTrace()[0]);
            jsonStreamWriter.endObject();
            cause = cause.getCause();
            if (cause != null) {
                jsonStreamWriter.separator();
            }
        }
        jsonStreamWriter.endArray();
        jsonStreamWriter.separator();
        jsonStreamWriter.name("stacktrace").beginArray();
        Exception exc = this.exception;
        StackTraceElement[] stackTrace = exc != null ? exc.getStackTrace() : null;
        int length = stackTrace.length;
        boolean z = true;
        int i = 0;
        while (i < length) {
            StackTraceElement stackTraceElement = stackTrace[i];
            if (!z) {
                jsonStreamWriter.separator();
            }
            appendJsonStackTraceElement(jsonStreamWriter, stackTraceElement);
            i++;
            z = false;
        }
        jsonStreamWriter.endArray();
        jsonStreamWriter.endObject();
    }

    private static void appendJsonStackTraceElement(JsonStreamWriter jsonStreamWriter, StackTraceElement stackTraceElement) throws IOException {
        jsonStreamWriter.beginObject().namedStringValueRaw("class", stackTraceElement.getClassName()).separator().namedStringValueRaw(FirebaseAnalytics.Param.METHOD, stackTraceElement.getMethodName()).separator().name(GigyaDefinitions.Providers.LINE).unquotedValue(Integer.toString(stackTraceElement.getLineNumber())).endObject();
    }

    @Override // org.apache.olingo.odata2.core.debug.DebugInfo
    public void appendHtml(Writer writer) throws IOException {
        appendException(this.exception, writer);
        writer.append("<h2>Stacktrace</h2>\n");
        int i = 0;
        for (StackTraceElement stackTraceElement : this.exception.getStackTrace()) {
            boolean z = true;
            i++;
            boolean z2 = i == 1;
            if (i != this.exception.getStackTrace().length) {
                z = false;
            }
            appendStackTraceElement(stackTraceElement, z2, z, writer);
        }
    }

    private void appendException(Throwable th, Writer writer) throws IOException {
        if (th.getCause() != null) {
            appendException(th.getCause(), writer);
        }
        StackTraceElement stackTraceElement = th.getStackTrace()[0];
        writer.append("<h2>").append((CharSequence) th.getClass().getCanonicalName()).append("</h2>\n").append("<p>").append((CharSequence) ODataDebugResponseWrapper.escapeHtml(getMessageText(th))).append("</p>\n");
        appendStackTraceElement(stackTraceElement, true, true, writer);
    }

    private void appendStackTraceElement(StackTraceElement stackTraceElement, boolean z, boolean z2, Writer writer) throws IOException {
        if (z) {
            writer.append("<table>\n<thead>\n").append("<tr>\n<th class=\"name\">Class</th>\n").append("<th class=\"name\">Method</th>\n").append("<th class=\"value\">Line number in class</th>\n</tr>\n").append("</thead>\n<tbody>\n");
        }
        writer.append("<tr>\n<td class=\"name\">").append((CharSequence) stackTraceElement.getClassName()).append("</td>\n").append("<td class=\"name\">").append((CharSequence) stackTraceElement.getMethodName()).append("</td>\n").append("<td class=\"value\">").append((CharSequence) Integer.toString(stackTraceElement.getLineNumber())).append("</td>\n</tr>\n");
        if (z2) {
            writer.append("</tbody>\n</table>\n");
        }
    }

    private String getMessageText(Throwable th) {
        if (th instanceof ODataMessageException) {
            return MessageService.getMessage(this.locale, ((ODataMessageException) th).getMessageReference()).getText();
        }
        return th.getLocalizedMessage() == null ? "Exception text missing" : th.getLocalizedMessage();
    }
}
