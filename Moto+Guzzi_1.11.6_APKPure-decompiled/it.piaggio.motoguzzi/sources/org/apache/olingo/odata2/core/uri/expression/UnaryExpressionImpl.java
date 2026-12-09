package org.apache.olingo.odata2.core.uri.expression;

import org.apache.olingo.odata2.api.edm.EdmType;
import org.apache.olingo.odata2.api.exception.ODataApplicationException;
import org.apache.olingo.odata2.api.uri.expression.CommonExpression;
import org.apache.olingo.odata2.api.uri.expression.ExceptionVisitExpression;
import org.apache.olingo.odata2.api.uri.expression.ExpressionKind;
import org.apache.olingo.odata2.api.uri.expression.ExpressionVisitor;
import org.apache.olingo.odata2.api.uri.expression.UnaryExpression;
import org.apache.olingo.odata2.api.uri.expression.UnaryOperator;

/* JADX INFO: loaded from: classes5.dex */
public class UnaryExpressionImpl implements UnaryExpression {
    private EdmType edmType = null;
    private CommonExpression operand;
    private InfoUnaryOperator operatorInfo;

    public UnaryExpressionImpl(InfoUnaryOperator infoUnaryOperator, CommonExpression commonExpression) {
        this.operatorInfo = infoUnaryOperator;
        this.operand = commonExpression;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.CommonExpression
    public ExpressionKind getKind() {
        return ExpressionKind.UNARY;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.UnaryExpression
    public UnaryOperator getOperator() {
        return this.operatorInfo.operator;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.UnaryExpression
    public CommonExpression getOperand() {
        return this.operand;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.CommonExpression
    public EdmType getEdmType() {
        return this.edmType;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.CommonExpression
    public CommonExpression setEdmType(EdmType edmType) {
        this.edmType = edmType;
        return this;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.CommonExpression
    public String getUriLiteral() {
        return this.operatorInfo.getSyntax();
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.Visitable
    public Object accept(ExpressionVisitor expressionVisitor) throws ODataApplicationException, ExceptionVisitExpression {
        return expressionVisitor.visitUnary(this, this.operatorInfo.getOperator(), this.operand.accept(expressionVisitor));
    }
}
