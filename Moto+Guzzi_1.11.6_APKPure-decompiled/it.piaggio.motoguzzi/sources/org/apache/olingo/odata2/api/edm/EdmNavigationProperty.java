package org.apache.olingo.odata2.api.edm;

/* JADX INFO: loaded from: classes5.dex */
public interface EdmNavigationProperty extends EdmTyped, EdmMappable, EdmAnnotatable {
    String getFromRole() throws EdmException;

    EdmAssociation getRelationship() throws EdmException;

    String getToRole() throws EdmException;
}
