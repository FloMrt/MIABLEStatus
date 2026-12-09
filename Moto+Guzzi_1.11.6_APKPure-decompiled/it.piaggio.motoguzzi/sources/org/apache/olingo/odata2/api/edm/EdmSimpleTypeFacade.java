package org.apache.olingo.odata2.api.edm;

/* JADX INFO: loaded from: classes5.dex */
public interface EdmSimpleTypeFacade {
    EdmSimpleType getEdmSimpleTypeInstance(EdmSimpleTypeKind edmSimpleTypeKind);

    EdmLiteral parseUriLiteral(String str) throws EdmLiteralException;
}
