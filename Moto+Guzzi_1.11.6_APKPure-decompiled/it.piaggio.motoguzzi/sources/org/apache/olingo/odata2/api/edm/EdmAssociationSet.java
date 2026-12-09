package org.apache.olingo.odata2.api.edm;

/* JADX INFO: loaded from: classes5.dex */
public interface EdmAssociationSet extends EdmNamed, EdmAnnotatable {
    EdmAssociation getAssociation() throws EdmException;

    EdmAssociationSetEnd getEnd(String str) throws EdmException;

    EdmEntityContainer getEntityContainer() throws EdmException;
}
