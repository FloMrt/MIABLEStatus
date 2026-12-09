package org.apache.olingo.odata2.core.uri.expression;

import org.apache.olingo.odata2.api.edm.EdmType;
import org.apache.olingo.odata2.api.exception.ODataApplicationException;
import org.apache.olingo.odata2.api.uri.expression.BinaryExpression;
import org.apache.olingo.odata2.api.uri.expression.BinaryOperator;
import org.apache.olingo.odata2.api.uri.expression.CommonExpression;
import org.apache.olingo.odata2.api.uri.expression.ExceptionVisitExpression;
import org.apache.olingo.odata2.api.uri.expression.ExpressionKind;
import org.apache.olingo.odata2.api.uri.expression.ExpressionVisitor;

/* JADX INFO: loaded from: classes5.dex */
public class BinaryExpressionImpl implements BinaryExpression {
    protected EdmType edmType = null;
    protected final CommonExpression leftSide;
    protected final InfoBinaryOperator operatorInfo;
    protected final CommonExpression rightSide;
    protected final Token token;

    public BinaryExpressionImpl(InfoBinaryOperator infoBinaryOperator, CommonExpression commonExpression, CommonExpression commonExpression2, Token token) {
        this.operatorInfo = infoBinaryOperator;
        this.leftSide = commonExpression;
        this.rightSide = commonExpression2;
        this.token = token;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.BinaryExpression
    public BinaryOperator getOperator() {
        return this.operatorInfo.getOperator();
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.BinaryExpression
    public CommonExpression getLeftOperand() {
        return this.leftSide;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.BinaryExpression
    public CommonExpression getRightOperand() {
        return this.rightSide;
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
    public ExpressionKind getKind() {
        return ExpressionKind.BINARY;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.CommonExpression
    public String getUriLiteral() {
        return this.operatorInfo.getSyntax();
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.Visitable
    public Object accept(ExpressionVisitor expressionVisitor) throws ODataApplicationException, ExceptionVisitExpression {
        return expressionVisitor.visitBinary(this, this.operatorInfo.getOperator(), this.leftSide.accept(expressionVisitor), this.rightSide.accept(expressionVisitor));
    }

    public Token getToken() {
        return this.token;
    }
}
