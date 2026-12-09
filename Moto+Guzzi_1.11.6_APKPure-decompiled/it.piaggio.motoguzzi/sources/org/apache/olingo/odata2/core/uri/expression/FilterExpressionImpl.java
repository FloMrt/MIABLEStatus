package org.apache.olingo.odata2.core.uri.expression;

import org.apache.olingo.odata2.api.edm.EdmType;
import org.apache.olingo.odata2.api.exception.ODataApplicationException;
import org.apache.olingo.odata2.api.uri.expression.CommonExpression;
import org.apache.olingo.odata2.api.uri.expression.ExceptionVisitExpression;
import org.apache.olingo.odata2.api.uri.expression.ExpressionKind;
import org.apache.olingo.odata2.api.uri.expression.ExpressionVisitor;
import org.apache.olingo.odata2.api.uri.expression.FilterExpression;

/* JADX INFO: loaded from: classes5.dex */
public class FilterExpressionImpl implements FilterExpression {
    private CommonExpression commonExpression;
    private EdmType edmType;
    private final String filterString;

    public FilterExpressionImpl(String str) {
        this.filterString = str;
    }

    public FilterExpressionImpl(String str, CommonExpression commonExpression) {
        this.filterString = str;
        this.commonExpression = commonExpression;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.FilterExpression
    public String getExpressionString() {
        return this.filterString;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.FilterExpression
    public CommonExpression getExpression() {
        return this.commonExpression;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.Visitable
    public Object accept(ExpressionVisitor expressionVisitor) throws ODataApplicationException, ExceptionVisitExpression {
        return expressionVisitor.visitFilterExpression(this, this.filterString, this.commonExpression.accept(expressionVisitor));
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.CommonExpression
    public CommonExpression setEdmType(EdmType edmType) {
        this.edmType = edmType;
        return this;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.CommonExpression
    public EdmType getEdmType() {
        return this.edmType;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.CommonExpression
    public ExpressionKind getKind() {
        return ExpressionKind.FILTER;
    }

    @Override // org.apache.olingo.odata2.api.uri.expression.CommonExpression
    public String getUriLiteral() {
        return getExpressionString();
    }
}
