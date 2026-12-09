package org.apache.olingo.odata2.api.edm;

import org.apache.olingo.odata2.api.rt.RuntimeDelegate;

/* JADX INFO: loaded from: classes5.dex */
public enum EdmSimpleTypeKind {
    Binary,
    Boolean,
    Byte,
    DateTime,
    DateTimeOffset,
    Decimal,
    Double,
    Guid,
    Int16,
    Int32,
    Int64,
    SByte,
    Single,
    String,
    Time,
    Null;

    public FullQualifiedName getFullQualifiedName() {
        return new FullQualifiedName(EdmSimpleType.EDM_NAMESPACE, toString());
    }

    public EdmSimpleType getEdmSimpleTypeInstance() {
        return SimpleTypeFacadeHolder.instance.getEdmSimpleTypeInstance(this);
    }

    public static EdmLiteral parseUriLiteral(String str) throws EdmLiteralException {
        return SimpleTypeFacadeHolder.instance.parseUriLiteral(str);
    }

    private static class SimpleTypeFacadeHolder {
        static final EdmSimpleTypeFacade instance = RuntimeDelegate.getSimpleTypeFacade();

        private SimpleTypeFacadeHolder() {
        }
    }
}
