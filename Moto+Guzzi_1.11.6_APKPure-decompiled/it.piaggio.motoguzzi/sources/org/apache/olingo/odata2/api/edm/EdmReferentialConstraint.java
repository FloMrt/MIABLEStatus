package org.apache.olingo.odata2.api.edm;

/* JADX INFO: loaded from: classes5.dex */
public interface EdmReferentialConstraint extends EdmAnnotatable {
    EdmReferentialConstraintRole getDependent() throws EdmException;

    EdmReferentialConstraintRole getPrincipal() throws EdmException;
}
