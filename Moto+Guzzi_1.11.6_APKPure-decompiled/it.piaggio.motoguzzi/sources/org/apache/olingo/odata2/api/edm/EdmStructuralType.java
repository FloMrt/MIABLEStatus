package org.apache.olingo.odata2.api.edm;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface EdmStructuralType extends EdmMappable, EdmType, EdmAnnotatable {
    EdmStructuralType getBaseType() throws EdmException;

    EdmTyped getProperty(String str) throws EdmException;

    List<String> getPropertyNames() throws EdmException;
}
