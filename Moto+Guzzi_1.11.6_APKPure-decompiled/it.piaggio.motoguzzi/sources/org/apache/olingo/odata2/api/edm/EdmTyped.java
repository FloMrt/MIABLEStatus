package org.apache.olingo.odata2.api.edm;

/* JADX INFO: loaded from: classes5.dex */
public interface EdmTyped extends EdmNamed {
    EdmMultiplicity getMultiplicity() throws EdmException;

    EdmType getType() throws EdmException;
}
