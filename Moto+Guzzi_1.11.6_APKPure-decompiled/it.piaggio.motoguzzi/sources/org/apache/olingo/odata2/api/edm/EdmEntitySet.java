package org.apache.olingo.odata2.api.edm;

/* JADX INFO: loaded from: classes5.dex */
public interface EdmEntitySet extends EdmMappable, EdmNamed, EdmAnnotatable {
    EdmEntityContainer getEntityContainer() throws EdmException;

    EdmEntityType getEntityType() throws EdmException;

    EdmEntitySet getRelatedEntitySet(EdmNavigationProperty edmNavigationProperty) throws EdmException;
}
