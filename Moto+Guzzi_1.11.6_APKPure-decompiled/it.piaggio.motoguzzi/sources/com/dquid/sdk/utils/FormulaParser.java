package com.dquid.sdk.utils;

import com.facebook.AuthenticationTokenClaims;
import java.util.HashMap;
import org.apache.commons.jexl2.JexlContext;
import org.apache.commons.jexl2.JexlEngine;
import org.apache.commons.jexl2.JexlException;
import org.apache.commons.jexl2.MapContext;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;

/* JADX INFO: loaded from: classes.dex */
public class FormulaParser {
    static HashMap<String, String> dquidSymbolsAndroidCorrespondance = new HashMap<>();
    static JexlEngine jexl = new JexlEngine();
    static JexlContext context = new MapContext();

    static {
        HashMap map = new HashMap();
        map.put("math", Math.class);
        map.put("dquidOperations", ByteUtils.class);
        jexl.setFunctions(map);
        dquidSymbolsAndroidCorrespondance.put("abs", "math:abs");
        dquidSymbolsAndroidCorrespondance.put("asin", "math:asin");
        dquidSymbolsAndroidCorrespondance.put("acos", "math:acos");
        dquidSymbolsAndroidCorrespondance.put("atan", "math:atan");
        dquidSymbolsAndroidCorrespondance.put("cbrt", "math:cbrt");
        dquidSymbolsAndroidCorrespondance.put("ceil", "math:ceil");
        dquidSymbolsAndroidCorrespondance.put("cos", "math:cos");
        dquidSymbolsAndroidCorrespondance.put("cosh", "math:cosh");
        dquidSymbolsAndroidCorrespondance.put(AuthenticationTokenClaims.JSON_KEY_EXP, "math:exp");
        dquidSymbolsAndroidCorrespondance.put("floor", "math:floor");
        dquidSymbolsAndroidCorrespondance.put("log", "math:log");
        dquidSymbolsAndroidCorrespondance.put("log10", "math:log10");
        dquidSymbolsAndroidCorrespondance.put(XmlMetadataConstants.EDM_PROPERTY_MAX_LENGTH_MAX_VALUE_LOWERCASE, "math:max");
        dquidSymbolsAndroidCorrespondance.put("min", "math:min");
        dquidSymbolsAndroidCorrespondance.put("pow", "math:pow");
        dquidSymbolsAndroidCorrespondance.put("sin", "math:sin");
        dquidSymbolsAndroidCorrespondance.put("sinh", "math:sinh");
        dquidSymbolsAndroidCorrespondance.put("sqrt", "math:sqrt");
        dquidSymbolsAndroidCorrespondance.put("tan", "math:tan");
        dquidSymbolsAndroidCorrespondance.put("tanh", "math:tanh");
        dquidSymbolsAndroidCorrespondance.put("toDegrees", "math:toDegrees");
        dquidSymbolsAndroidCorrespondance.put("toRadians", "math:toRadians");
        dquidSymbolsAndroidCorrespondance.put("reverse", "dquidOperations:reverseBits");
    }

    public static Number compute(String str, double d) {
        String jEXLReadyFormula = getJEXLReadyFormula(str);
        if (jEXLReadyFormula == null) {
            return Double.valueOf(d);
        }
        context.set("in", Double.valueOf(d));
        try {
            return (Number) jexl.createExpression(jEXLReadyFormula).evaluate(context);
        } catch (JexlException unused) {
            return null;
        }
    }

    static String getJEXLReadyFormula(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : dquidSymbolsAndroidCorrespondance.keySet()) {
            str = str.replace(str2, dquidSymbolsAndroidCorrespondance.get(str2));
        }
        return str;
    }
}
