package org.apache.olingo.odata2.api.uri.expression;

/* JADX INFO: loaded from: classes5.dex */
public interface BinaryExpression extends CommonExpression {
    CommonExpression getLeftOperand();

    BinaryOperator getOperator();

    CommonExpression getRightOperand();
}
