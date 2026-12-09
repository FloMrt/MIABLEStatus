package org.apache.commons.jexl2;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes5.dex */
public class Main {
    public static void main(String[] strArr) throws Exception {
        JexlEngine jexlEngine = new JexlEngine();
        MapContext mapContext = new MapContext();
        mapContext.set("args", strArr);
        if (strArr.length == 1) {
            Object objExecute = jexlEngine.createScript(new File(strArr[0])).execute(mapContext);
            System.out.println("Return value: " + objExecute);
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
                Object objEvaluate = jexlEngine.createExpression(line).evaluate(mapContext);
                System.out.println("Return value: " + objEvaluate);
            } catch (JexlException e) {
                System.out.println(e.getLocalizedMessage());
            }
            System.out.print("> ");
        }
    }
}
