package org.apache.olingo.odata2.api.edm;

/* JADX INFO: loaded from: classes5.dex */
public interface EdmAssociation extends EdmType, EdmAnnotatable {
    EdmAssociationEnd getEnd(String str) throws EdmException;

    EdmAssociationEnd getEnd1() throws EdmException;

    EdmAssociationEnd getEnd2() throws EdmException;

    EdmReferentialConstraint getReferentialConstraint() throws EdmException;
}
