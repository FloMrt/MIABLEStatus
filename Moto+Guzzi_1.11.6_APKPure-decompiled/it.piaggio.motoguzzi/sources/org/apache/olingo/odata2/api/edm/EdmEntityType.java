package org.apache.olingo.odata2.api.edm;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface EdmEntityType extends EdmStructuralType {
    @Override // org.apache.olingo.odata2.api.edm.EdmStructuralType
    EdmEntityType getBaseType() throws EdmException;

    EdmCustomizableFeedMappings getCustomizableFeedMappings() throws EdmException;

    List<EdmProperty> getKeyProperties() throws EdmException;

    List<String> getKeyPropertyNames() throws EdmException;

    List<String> getNavigationPropertyNames() throws EdmException;

    boolean hasStream() throws EdmException;
}
