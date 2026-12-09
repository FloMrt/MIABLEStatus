package org.apache.olingo.odata2.core.uri.expression;

import org.apache.olingo.odata2.api.exception.ODataMessageException;
import org.apache.olingo.odata2.api.uri.expression.FilterExpression;

/* JADX INFO: loaded from: classes5.dex */
public interface FilterParser {
    FilterExpression parseFilterString(String str) throws ODataMessageException;
}
