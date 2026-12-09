package org.apache.olingo.odata2.api.edm;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface EdmEntityContainer extends EdmNamed, EdmAnnotatable {
    EdmAssociationSet getAssociationSet(EdmEntitySet edmEntitySet, EdmNavigationProperty edmNavigationProperty) throws EdmException;

    List<EdmAssociationSet> getAssociationSets() throws EdmException;

    EdmEntitySet getEntitySet(String str) throws EdmException;

    List<EdmEntitySet> getEntitySets() throws EdmException;

    EdmFunctionImport getFunctionImport(String str) throws EdmException;

    boolean isDefaultEntityContainer();
}
