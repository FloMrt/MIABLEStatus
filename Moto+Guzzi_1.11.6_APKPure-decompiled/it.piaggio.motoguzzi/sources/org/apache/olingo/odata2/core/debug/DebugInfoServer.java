package org.apache.olingo.odata2.core.debug;

import java.io.IOException;
import java.io.Writer;
import java.util.Map;
import java.util.TreeMap;
import javax.servlet.http.HttpServletRequest;
import org.apache.olingo.odata2.core.ep.util.JsonStreamWriter;

/* JADX INFO: loaded from: classes5.dex */
public class DebugInfoServer implements DebugInfo {
    private final Map<String, String> environment;

    public DebugInfoServer(HttpServletRequest httpServletRequest) {
        TreeMap treeMap = new TreeMap();
        this.environment = treeMap;
        treeMap.put("authType", httpServletRequest.getAuthType());
        treeMap.put("localAddr", httpServletRequest.getLocalAddr());
        treeMap.put("localName", httpServletRequest.getLocalName());
        addInt("localPort", httpServletRequest.getLocalPort());
        treeMap.put("pathInfo", httpServletRequest.getPathInfo());
        treeMap.put("pathTranslated", httpServletRequest.getPathTranslated());
        treeMap.put("remoteAddr", httpServletRequest.getRemoteAddr());
        treeMap.put("remoteHost", httpServletRequest.getRemoteHost());
        addInt("remotePort", httpServletRequest.getRemotePort());
        treeMap.put("remoteUser", httpServletRequest.getRemoteUser());
        treeMap.put("scheme", httpServletRequest.getScheme());
        treeMap.put("serverName", httpServletRequest.getServerName());
        addInt("serverPort", httpServletRequest.getServerPort());
        treeMap.put("servletPath", httpServletRequest.getServletPath());
    }

    @Override // org.apache.olingo.odata2.core.debug.DebugInfo
    public String getName() {
        return "Environment";
    }

    @Override // org.apache.olingo.odata2.core.debug.DebugInfo
    public void appendJson(JsonStreamWriter jsonStreamWriter) throws IOException {
        ODataDebugResponseWrapper.appendJsonTable(jsonStreamWriter, this.environment);
    }

    @Override // org.apache.olingo.odata2.core.debug.DebugInfo
    public void appendHtml(Writer writer) throws IOException {
        Package r0 = ODataDebugResponseWrapper.class.getPackage();
        writer.append("<h2>Library Version</h2>\n").append("<p>").append((CharSequence) r0.getImplementationTitle()).append(" Version ").append((CharSequence) r0.getImplementationVersion()).append("</p>\n").append("<h2>Server Environment</h2>\n");
        ODataDebugResponseWrapper.appendHtmlTable(writer, this.environment);
    }

    private void addInt(String str, int i) {
        this.environment.put(str, i == 0 ? null : Integer.toString(i));
    }
}
