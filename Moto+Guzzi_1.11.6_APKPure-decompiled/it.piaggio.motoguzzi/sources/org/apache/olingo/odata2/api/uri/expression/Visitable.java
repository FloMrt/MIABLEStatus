package org.apache.olingo.odata2.api.uri.expression;

import org.apache.olingo.odata2.api.exception.ODataApplicationException;

/* JADX INFO: loaded from: classes5.dex */
public interface Visitable {
    Object accept(ExpressionVisitor expressionVisitor) throws ODataApplicationException, ExceptionVisitExpression;
}
