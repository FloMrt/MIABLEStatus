package org.apache.commons.jexl2.scripting;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;
import javax.script.ScriptEngine;
import javax.script.ScriptException;

/* JADX INFO: loaded from: classes5.dex */
public class Main {
    public static void main(String[] strArr) throws Exception {
        ScriptEngine scriptEngine = new JexlScriptEngineFactory().getScriptEngine();
        scriptEngine.put("args", strArr);
        if (strArr.length == 1) {
            Object objEval = scriptEngine.eval(new FileReader(strArr[0]));
            System.out.println("Return value: " + objEval);
            return;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("> ");
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return;
            }
            try {
                Object objEval2 = scriptEngine.eval(line);
                System.out.println("Return value: " + objEval2);
            } catch (ScriptException e) {
                System.out.println(e.getLocalizedMessage());
            }
            System.out.print("> ");
        }
    }
}
