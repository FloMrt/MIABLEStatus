package org.apache.olingo.odata2.core.debug;

import java.io.IOException;
import java.io.Writer;
import org.apache.olingo.odata2.core.ep.util.JsonStreamWriter;

/* JADX INFO: loaded from: classes5.dex */
public interface DebugInfo {
    void appendHtml(Writer writer) throws IOException;

    void appendJson(JsonStreamWriter jsonStreamWriter) throws IOException;

    String getName();
}
