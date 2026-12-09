package org.apache.commons.jexl2;

/* JADX INFO: loaded from: classes5.dex */
public interface Expression {
    String dump();

    Object evaluate(JexlContext jexlContext);

    String getExpression();
}
