package org.apache.olingo.odata2.api.edm;

/* JADX INFO: loaded from: classes5.dex */
public interface EdmAssociationEnd extends EdmAnnotatable {
    EdmEntityType getEntityType() throws EdmException;

    EdmMultiplicity getMultiplicity();

    String getRole();
}
