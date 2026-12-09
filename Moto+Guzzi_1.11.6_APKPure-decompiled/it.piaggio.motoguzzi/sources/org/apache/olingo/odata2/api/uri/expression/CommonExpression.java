package org.apache.olingo.odata2.api.uri.expression;

import org.apache.olingo.odata2.api.edm.EdmType;

/* JADX INFO: loaded from: classes5.dex */
public interface CommonExpression extends Visitable {
    EdmType getEdmType();

    ExpressionKind getKind();

    String getUriLiteral();

    CommonExpression setEdmType(EdmType edmType);
}
