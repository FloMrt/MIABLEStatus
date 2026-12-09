package org.apache.commons.jexl2;

import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public interface Script {
    Callable<Object> callable(JexlContext jexlContext);

    Callable<Object> callable(JexlContext jexlContext, Object... objArr);

    Object execute(JexlContext jexlContext);

    Object execute(JexlContext jexlContext, Object... objArr);

    String[] getLocalVariables();

    String[] getParameters();

    String getText();

    Set<List<String>> getVariables();
}
