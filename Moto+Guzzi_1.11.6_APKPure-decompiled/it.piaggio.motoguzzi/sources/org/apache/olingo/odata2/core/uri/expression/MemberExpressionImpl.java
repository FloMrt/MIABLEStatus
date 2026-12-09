package org.apache.olingo.odata2.core.uri.expression;

import org.apache.olingo.odata2.api.edm.EdmType;
import org.apache.olingo.odata2.api.exception.ODataApplicationException;
import org.apache.olingo.odata2.api.uri.expression.BinaryExpression;
import org.apache.olingo.odata2.api.uri.expression.BinaryOperator;
import org.apache.olingo.odata2.api.uri.expression.CommonExpression;
import org.apache.olingo.odata2.api.uri.expression.ExceptionVisitExpression;
import org.apache.olingo.odata2.api.uri.expression.ExpressionKind;
import org.apache.olingo.odata2.api.uri.expression.ExpressionVisitor;
import org.apache.olingo.odata2.api.uri.expression.MemberExpression;

/* JADX INFO: loaded from: classes5.dex */
public class MemberExpressionImpl implements BinaryExpression, MemberExpression {
    EdmType edmType;
    CommonExpression path;
    CommonExpression property;

    public MemberExpressionImpl(CommonExpression commonExpression, CommonExpression commonExpression2) {
        this.path = commonExpression;
        this.property = commonExpression2;
        this.edmType = commonExpression2.getEdmType();
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.MemberExpression
    public CommonExpression getPath() {
        return this.path;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.MemberExpression
    public CommonExpression getProperty() {
        return this.property;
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

    @Override // org.apache.olingo.odata2.api.uri.expression.BinaryExpression
    public BinaryOperator getOperator() {
        return BinaryOperator.PROPERTY_ACCESS;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.CommonExpression
    public ExpressionKind getKind() {
        return ExpressionKind.MEMBER;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.CommonExpression
    public String getUriLiteral() {
        return BinaryOperator.PROPERTY_ACCESS.toUriLiteral();
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.Visitable
    public Object accept(ExpressionVisitor expressionVisitor) throws ODataApplicationException, ExceptionVisitExpression {
        return expressionVisitor.visitMember(this, this.path.accept(expressionVisitor), this.property.accept(expressionVisitor));
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.BinaryExpression
    public CommonExpression getLeftOperand() {
        return this.path;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.BinaryExpression
    public CommonExpression getRightOperand() {
        return this.property;
    }
}
