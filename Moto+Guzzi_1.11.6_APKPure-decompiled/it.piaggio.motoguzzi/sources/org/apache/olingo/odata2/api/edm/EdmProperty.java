package org.apache.olingo.odata2.api.edm;

/* JADX INFO: loaded from: classes5.dex */
public interface EdmProperty extends EdmElement, EdmAnnotatable {
    EdmCustomizableFeedMappings getCustomizableFeedMappings() throws EdmException;

    String getMimeType() throws EdmException;

    boolean isSimple();
}
