package org.apache.commons.jexl2.scripting;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineFactory;
import org.apache.commons.jexl2.JexlEngine;
import org.apache.commons.jexl2.parser.StringParser;
import org.apache.olingo.odata2.api.ODataServiceVersion;

/* JADX INFO: loaded from: classes5.dex */
public class JexlScriptEngineFactory implements ScriptEngineFactory {
    public String getEngineName() {
        return "JEXL Engine";
    }

    public String getEngineVersion() {
        return ODataServiceVersion.V20;
    }

    public String getLanguageName() {
        return JexlScriptEngine.JEXL_OBJECT_KEY;
    }

    public String getLanguageVersion() {
        return ODataServiceVersion.V20;
    }

    public String getMethodCallSyntax(String str, String str2, String[] strArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append('.');
        sb.append(str2);
        sb.append('(');
        int length = strArr.length;
        int i = 0;
        boolean z = false;
        while (i < length) {
            String str3 = strArr[i];
            if (z) {
                sb.append(',');
            }
            sb.append(str3);
            i++;
            z = true;
        }
        sb.append(')');
        return sb.toString();
    }

    public List<String> getExtensions() {
        return Collections.unmodifiableList(Arrays.asList("jexl", "jexl2"));
    }

    public List<String> getMimeTypes() {
        return Collections.unmodifiableList(Arrays.asList("application/x-jexl", "application/x-jexl2"));
    }

    public List<String> getNames() {
        return Collections.unmodifiableList(Arrays.asList(JexlScriptEngine.JEXL_OBJECT_KEY, "Jexl", "jexl", "JEXL2", "Jexl2", "jexl2"));
    }

    public String getOutputStatement(String str) {
        if (str == null) {
            return "JEXL.out.print(null)";
        }
        return "JEXL.out.print(" + StringParser.escapeString(str, '\'') + Constants.CLOSER;
    }

    public Object getParameter(String str) {
        if (str.equals("javax.script.engine")) {
            return getEngineName();
        }
        if (str.equals("javax.script.engine_version")) {
            return getEngineVersion();
        }
        if (str.equals("javax.script.name")) {
            return getNames();
        }
        if (str.equals("javax.script.language")) {
            return getLanguageName();
        }
        if (str.equals("javax.script.language_version")) {
            return getLanguageVersion();
        }
        str.equals("THREADING");
        return null;
    }

    public String getProgram(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            sb.append(JexlEngine.cleanExpression(str));
            if (!str.endsWith(";")) {
                sb.append(';');
            }
        }
        return sb.toString();
    }

    public ScriptEngine getScriptEngine() {
        return new JexlScriptEngine(this);
    }
}
