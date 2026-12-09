package org.apache.olingo.odata2.core.debug;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.olingo.odata2.api.processor.ODataContext;
import org.apache.olingo.odata2.core.ep.util.JsonStreamWriter;

/* JADX INFO: loaded from: classes5.dex */
public class DebugInfoRuntime implements DebugInfo {
    private final RuntimeNode rootNode = new RuntimeNode();

    private class RuntimeNode {
        protected List<RuntimeNode> children;
        protected String className;
        public long memoryStarted;
        public long memoryStopped;
        protected String methodName;
        protected long timeStarted;
        protected long timeStopped;

        protected RuntimeNode() {
            this.children = new ArrayList();
            this.timeStarted = 0L;
            this.timeStopped = Long.MAX_VALUE;
            this.memoryStarted = 0L;
            this.memoryStopped = 0L;
        }

        private RuntimeNode(ODataContext.RuntimeMeasurement runtimeMeasurement) {
            this.children = new ArrayList();
            this.className = runtimeMeasurement.getClassName();
            this.methodName = runtimeMeasurement.getMethodName();
            this.timeStarted = runtimeMeasurement.getTimeStarted();
            this.timeStopped = runtimeMeasurement.getTimeStopped();
            this.memoryStarted = runtimeMeasurement.getMemoryStarted();
            this.memoryStopped = runtimeMeasurement.getMemoryStopped();
        }

        protected boolean add(ODataContext.RuntimeMeasurement runtimeMeasurement) {
            if (this.timeStarted > runtimeMeasurement.getTimeStarted()) {
                return false;
            }
            long j = this.timeStopped;
            if (j == 0 || j < runtimeMeasurement.getTimeStopped()) {
                return false;
            }
            Iterator<RuntimeNode> it2 = this.children.iterator();
            while (it2.hasNext()) {
                if (it2.next().add(runtimeMeasurement)) {
                    return true;
                }
            }
            this.children.add(DebugInfoRuntime.this.new RuntimeNode(runtimeMeasurement));
            return true;
        }

        protected void combineRuntimeMeasurements() {
            Iterator<RuntimeNode> it2 = this.children.iterator();
            RuntimeNode runtimeNode = null;
            while (it2.hasNext()) {
                RuntimeNode next = it2.next();
                if (runtimeNode != null) {
                    long j = runtimeNode.timeStopped;
                    if (j != 0 && next.timeStopped != 0 && j <= next.timeStarted && runtimeNode.children.isEmpty() && next.children.isEmpty() && runtimeNode.methodName.equals(next.methodName) && runtimeNode.className.equals(next.className)) {
                        runtimeNode.timeStarted = next.timeStarted - (runtimeNode.timeStopped - runtimeNode.timeStarted);
                        runtimeNode.timeStopped = next.timeStopped;
                        runtimeNode.memoryStarted = next.memoryStarted - (runtimeNode.memoryStopped - runtimeNode.memoryStarted);
                        runtimeNode.memoryStopped = next.memoryStopped;
                        it2.remove();
                    }
                }
                next.combineRuntimeMeasurements();
                runtimeNode = next;
            }
        }
    }

    public DebugInfoRuntime(List<ODataContext.RuntimeMeasurement> list) {
        Iterator<ODataContext.RuntimeMeasurement> it2 = list.iterator();
        while (it2.hasNext()) {
            this.rootNode.add(it2.next());
        }
        this.rootNode.combineRuntimeMeasurements();
    }

    @Override // org.apache.olingo.odata2.core.debug.DebugInfo
    public String getName() {
        return "Runtime";
    }

    @Override // org.apache.olingo.odata2.core.debug.DebugInfo
    public void appendJson(JsonStreamWriter jsonStreamWriter) throws IOException {
        appendJsonChildren(jsonStreamWriter, this.rootNode);
    }

    private static void appendJsonNode(JsonStreamWriter jsonStreamWriter, RuntimeNode runtimeNode) throws IOException {
        jsonStreamWriter.beginObject().namedStringValueRaw("class", runtimeNode.className).separator().namedStringValueRaw(FirebaseAnalytics.Param.METHOD, runtimeNode.methodName).separator().name(TypedValues.TransitionType.S_DURATION);
        if (runtimeNode.timeStopped == 0) {
            jsonStreamWriter.unquotedValue(null);
        } else {
            jsonStreamWriter.beginObject().name("value").unquotedValue(Long.toString((runtimeNode.timeStopped - runtimeNode.timeStarted) / 1000)).separator().namedStringValueRaw("unit", "µs").endObject();
        }
        if (!runtimeNode.children.isEmpty()) {
            jsonStreamWriter.separator().name("children");
            appendJsonChildren(jsonStreamWriter, runtimeNode);
        }
        jsonStreamWriter.endObject();
    }

    private static void appendJsonChildren(JsonStreamWriter jsonStreamWriter, RuntimeNode runtimeNode) throws IOException {
        jsonStreamWriter.beginArray();
        boolean z = true;
        for (RuntimeNode runtimeNode2 : runtimeNode.children) {
            if (!z) {
                jsonStreamWriter.separator();
            }
            appendJsonNode(jsonStreamWriter, runtimeNode2);
            z = false;
        }
        jsonStreamWriter.endArray();
    }

    @Override // org.apache.olingo.odata2.core.debug.DebugInfo
    public void appendHtml(Writer writer) throws IOException {
        appendRuntimeNode(this.rootNode, "", true, writer);
    }

    private void appendRuntimeNode(RuntimeNode runtimeNode, String str, boolean z, Writer writer) throws IOException {
        String string;
        if (runtimeNode.className != null) {
            writer.append("<li>").append("<span class=\"code\">").append("<span class=\"draw\">").append((CharSequence) str).append((CharSequence) (z ? "&#x2514;" : "&#x251C;")).append("&#x2500;&nbsp;</span>").append("<span class=\"class\">").append((CharSequence) runtimeNode.className).append("</span>.").append("<span class=\"method\">").append((CharSequence) runtimeNode.methodName).append("(&hellip;)").append("</span></span>");
            long j = runtimeNode.timeStopped == 0 ? 0L : (runtimeNode.timeStopped - runtimeNode.timeStarted) / 1000;
            writer.append("<span class=\"").append((CharSequence) (j == 0 ? "null" : "numeric")).append("\" title=\"").append((CharSequence) (j == 0 ? "Stop time missing" : "Gross duration")).append("\">").append((CharSequence) (j == 0 ? "unfinished" : Long.toString(j) + "&nbsp;&micro;s")).append("</span>\n");
        }
        if (!runtimeNode.children.isEmpty()) {
            writer.append("<ol class=\"tree\">\n");
            for (RuntimeNode runtimeNode2 : runtimeNode.children) {
                if (runtimeNode.className == null) {
                    string = str;
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(z ? "&nbsp;" : "&#x2502;");
                    sb.append("&nbsp;&nbsp;");
                    string = sb.toString();
                }
                boolean z2 = true;
                if (runtimeNode.children.indexOf(runtimeNode2) != runtimeNode.children.size() - 1) {
                    z2 = false;
                }
                appendRuntimeNode(runtimeNode2, string, z2, writer);
            }
            writer.append("</ol>\n");
        }
        if (runtimeNode.className != null) {
            writer.append("</li>\n");
        }
    }
}
