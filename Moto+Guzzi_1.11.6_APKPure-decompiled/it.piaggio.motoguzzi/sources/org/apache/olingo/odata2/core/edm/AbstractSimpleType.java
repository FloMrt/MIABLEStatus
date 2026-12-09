package org.apache.olingo.odata2.core.edm;

import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmFacets;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmSimpleType;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeException;
import org.apache.olingo.odata2.api.edm.EdmTypeKind;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractSimpleType implements EdmSimpleType {
    protected abstract <T> T internalValueOfString(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets, Class<T> cls) throws EdmSimpleTypeException;

    protected abstract <T> String internalValueToString(T t, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) throws EdmSimpleTypeException;

    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleType
    public String toUriLiteral(String str) throws EdmSimpleTypeException {
        return str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return obj != null && getClass() == obj.getClass();
        }
        return true;
    }

    public int hashCode() {
        return getClass().hashCode();
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmType
    public String getNamespace() throws EdmException {
        return EdmSimpleType.EDM_NAMESPACE;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmType
    public EdmTypeKind getKind() {
        return EdmTypeKind.SIMPLE;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmNamed
    public String getName() throws EdmException {
        String simpleName = getClass().getSimpleName();
        return simpleName.startsWith(EdmSimpleType.EDM_NAMESPACE) ? simpleName.substring(3) : simpleName;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleType
    public boolean isCompatible(EdmSimpleType edmSimpleType) {
        return equals(edmSimpleType);
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleType
    public boolean validate(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) {
        try {
            valueOfString(str, edmLiteralKind, edmFacets, getDefaultType());
            return true;
        } catch (EdmSimpleTypeException unused) {
            return false;
        }
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleType
    public final <T> T valueOfString(String str, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets, Class<T> cls) throws EdmSimpleTypeException {
        if (str != null) {
            if (edmLiteralKind == null) {
                throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_KIND_MISSING);
            }
            return (T) internalValueOfString(str, edmLiteralKind, edmFacets, cls);
        }
        if (edmFacets == null || edmFacets.isNullable() == null || edmFacets.isNullable().booleanValue()) {
            return null;
        }
        throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_NULL_NOT_ALLOWED);
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmSimpleType
    public final String valueToString(Object obj, EdmLiteralKind edmLiteralKind, EdmFacets edmFacets) throws EdmSimpleTypeException {
        if (obj != null) {
            if (edmLiteralKind == null) {
                throw new EdmSimpleTypeException(EdmSimpleTypeException.LITERAL_KIND_MISSING);
            }
            String strInternalValueToString = internalValueToString(obj, edmLiteralKind, edmFacets);
            return edmLiteralKind == EdmLiteralKind.URI ? toUriLiteral(strInternalValueToString) : strInternalValueToString;
        }
        if (edmFacets == null || edmFacets.isNullable() == null || edmFacets.isNullable().booleanValue()) {
            return null;
        }
        throw new EdmSimpleTypeException(EdmSimpleTypeException.VALUE_NULL_NOT_ALLOWED);
    }

    public String toString() {
        try {
            return getNamespace() + Edm.DELIMITER + getName();
        } catch (EdmException unused) {
            return super.toString();
        }
    }
}
