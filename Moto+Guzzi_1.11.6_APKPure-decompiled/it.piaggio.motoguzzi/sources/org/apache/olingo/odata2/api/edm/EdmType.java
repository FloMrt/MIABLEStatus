package org.apache.olingo.odata2.api.edm;

/* JADX INFO: loaded from: classes5.dex */
public interface EdmType extends EdmNamed {
    EdmTypeKind getKind();

    String getNamespace() throws EdmException;
}
