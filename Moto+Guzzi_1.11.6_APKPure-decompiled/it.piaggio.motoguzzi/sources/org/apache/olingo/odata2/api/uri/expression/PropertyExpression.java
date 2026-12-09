package org.apache.olingo.odata2.api.uri.expression;

import org.apache.olingo.odata2.api.edm.EdmTyped;

/* JADX INFO: loaded from: classes5.dex */
public interface PropertyExpression extends CommonExpression {
    EdmTyped getEdmProperty();

    String getPropertyName();
}
