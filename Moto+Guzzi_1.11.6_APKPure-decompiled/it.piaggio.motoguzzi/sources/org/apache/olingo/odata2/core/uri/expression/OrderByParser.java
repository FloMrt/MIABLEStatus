package org.apache.olingo.odata2.core.uri.expression;

import org.apache.olingo.odata2.api.exception.ODataMessageException;
import org.apache.olingo.odata2.api.uri.expression.OrderByExpression;

/* JADX INFO: loaded from: classes5.dex */
public interface OrderByParser {
    OrderByExpression parseOrderByString(String str) throws ODataMessageException;
}
