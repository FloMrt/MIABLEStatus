package org.apache.olingo.odata2.api.uri.expression;

/* JADX INFO: loaded from: classes5.dex */
public interface UnaryExpression extends CommonExpression {
    CommonExpression getOperand();

    UnaryOperator getOperator();
}
