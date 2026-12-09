package org.apache.olingo.odata2.api.edm;

/* JADX INFO: loaded from: classes5.dex */
public interface EdmCustomizableFeedMappings {
    EdmContentKind getFcContentKind();

    String getFcNsPrefix();

    String getFcNsUri();

    String getFcSourcePath();

    String getFcTargetPath();

    Boolean isFcKeepInContent();
}
