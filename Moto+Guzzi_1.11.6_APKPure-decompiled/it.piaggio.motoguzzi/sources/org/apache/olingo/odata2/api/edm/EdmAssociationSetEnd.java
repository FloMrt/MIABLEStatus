package org.apache.olingo.odata2.api.edm;

/* JADX INFO: loaded from: classes5.dex */
public interface EdmAssociationSetEnd extends EdmAnnotatable {
    EdmEntitySet getEntitySet() throws EdmException;

    String getRole();
}
