package com.here.sdk.core.engine;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class SDKVersion {
    public String backendConfig;
    public String productVariant;
    public int versionBuild;
    public int versionGeneration;
    public int versionMajor;
    public int versionMinor;
    public String versionName;
    public int versionPatch;
    public String versionTag;

    public SDKVersion(String str, String str2, int i, int i2, int i3, int i4, int i5, String str3, String str4) {
        this.productVariant = str;
        this.versionName = str2;
        this.versionGeneration = i;
        this.versionMajor = i2;
        this.versionMinor = i3;
        this.versionPatch = i4;
        this.versionBuild = i5;
        this.versionTag = str3;
        this.backendConfig = str4;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SDKVersion)) {
            return false;
        }
        SDKVersion sDKVersion = (SDKVersion) obj;
        return Objects.equals(this.productVariant, sDKVersion.productVariant) && Objects.equals(this.versionName, sDKVersion.versionName) && this.versionGeneration == sDKVersion.versionGeneration && this.versionMajor == sDKVersion.versionMajor && this.versionMinor == sDKVersion.versionMinor && this.versionPatch == sDKVersion.versionPatch && this.versionBuild == sDKVersion.versionBuild && Objects.equals(this.versionTag, sDKVersion.versionTag) && Objects.equals(this.backendConfig, sDKVersion.backendConfig);
    }

    public int hashCode() {
        String str = this.productVariant;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.versionName;
        int iHashCode2 = (((((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.versionGeneration) * 31) + this.versionMajor) * 31) + this.versionMinor) * 31) + this.versionPatch) * 31) + this.versionBuild) * 31;
        String str3 = this.versionTag;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.backendConfig;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }
}
