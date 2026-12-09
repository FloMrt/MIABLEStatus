package org.apache.olingo.odata2.api.edm.provider;

import org.apache.olingo.odata2.api.edm.EdmContentKind;
import org.apache.olingo.odata2.api.edm.EdmCustomizableFeedMappings;

/* JADX INFO: loaded from: classes5.dex */
public class CustomizableFeedMappings implements EdmCustomizableFeedMappings {
    private EdmContentKind fcContentKind;
    private Boolean fcKeepInContent;
    private String fcNsPrefix;
    private String fcNsUri;
    private String fcSourcePath;
    private String fcTargetPath;

    @Override // org.apache.olingo.odata2.api.edm.EdmCustomizableFeedMappings
    public Boolean isFcKeepInContent() {
        return this.fcKeepInContent;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmCustomizableFeedMappings
    public EdmContentKind getFcContentKind() {
        return this.fcContentKind;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmCustomizableFeedMappings
    public String getFcNsPrefix() {
        return this.fcNsPrefix;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmCustomizableFeedMappings
    public String getFcNsUri() {
        return this.fcNsUri;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmCustomizableFeedMappings
    public String getFcSourcePath() {
        return this.fcSourcePath;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmCustomizableFeedMappings
    public String getFcTargetPath() {
        return this.fcTargetPath;
    }

    public Boolean getFcKeepInContent() {
        return this.fcKeepInContent;
    }

    public CustomizableFeedMappings setFcKeepInContent(Boolean bool) {
        this.fcKeepInContent = bool;
        return this;
    }

    public CustomizableFeedMappings setFcContentKind(EdmContentKind edmContentKind) {
        this.fcContentKind = edmContentKind;
        return this;
    }

    public CustomizableFeedMappings setFcNsPrefix(String str) {
        this.fcNsPrefix = str;
        return this;
    }

    public CustomizableFeedMappings setFcNsUri(String str) {
        this.fcNsUri = str;
        return this;
    }

    public CustomizableFeedMappings setFcSourcePath(String str) {
        this.fcSourcePath = str;
        return this;
    }

    public CustomizableFeedMappings setFcTargetPath(String str) {
        this.fcTargetPath = str;
        return this;
    }
}
