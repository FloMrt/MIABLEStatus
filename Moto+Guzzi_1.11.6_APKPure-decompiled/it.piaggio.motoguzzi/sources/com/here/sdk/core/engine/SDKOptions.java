package com.here.sdk.core.engine;

import com.here.sdk.core.SDKLibraryLoader;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class SDKOptions {
    static final SDKLibraryLoader LIBRARY_LOADER = new SDKLibraryLoader("SDK");
    public ActionOnCacheLock actionOnCacheLock;
    public AuthenticationMode authenticationMode;
    public boolean autoUpdateOfOnlineCache;
    public String billingTag;
    public String cachePath;
    public long cacheSizeInBytes;
    public List<CatalogConfiguration> catalogConfigurations;
    public Map<EngineBaseURL, EngineOptions> customEngineOptions;
    public String dataPath;
    public LayerConfiguration layerConfiguration;
    public boolean lowMemoryMode;
    public NetworkSettings networkSettings;
    public boolean offlineMode;
    public String persistentMapStoragePath;
    public String politicalView;
    public String scope;

    private static native SDKOptions make(AuthenticationMode authenticationMode);

    public enum ActionOnCacheLock {
        NO_ACTION(0),
        WAIT_LOCKING_APP_FINISH(1),
        KILL_LOCKING_APP(2);

        public final int value;

        ActionOnCacheLock(int i) {
            this.value = i;
        }
    }

    public SDKOptions(AuthenticationMode authenticationMode) {
        SDKOptions sDKOptionsMake = make(authenticationMode);
        this.scope = sDKOptionsMake.scope;
        this.cachePath = sDKOptionsMake.cachePath;
        this.cacheSizeInBytes = sDKOptionsMake.cacheSizeInBytes;
        this.dataPath = sDKOptionsMake.dataPath;
        this.persistentMapStoragePath = sDKOptionsMake.persistentMapStoragePath;
        this.politicalView = sDKOptionsMake.politicalView;
        this.offlineMode = sDKOptionsMake.offlineMode;
        this.layerConfiguration = sDKOptionsMake.layerConfiguration;
        this.catalogConfigurations = sDKOptionsMake.catalogConfigurations;
        this.autoUpdateOfOnlineCache = sDKOptionsMake.autoUpdateOfOnlineCache;
        this.customEngineOptions = sDKOptionsMake.customEngineOptions;
        this.actionOnCacheLock = sDKOptionsMake.actionOnCacheLock;
        this.authenticationMode = sDKOptionsMake.authenticationMode;
        this.networkSettings = sDKOptionsMake.networkSettings;
        this.lowMemoryMode = sDKOptionsMake.lowMemoryMode;
        this.billingTag = sDKOptionsMake.billingTag;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SDKOptions)) {
            return false;
        }
        SDKOptions sDKOptions = (SDKOptions) obj;
        return Objects.equals(this.scope, sDKOptions.scope) && Objects.equals(this.cachePath, sDKOptions.cachePath) && this.cacheSizeInBytes == sDKOptions.cacheSizeInBytes && Objects.equals(this.dataPath, sDKOptions.dataPath) && Objects.equals(this.persistentMapStoragePath, sDKOptions.persistentMapStoragePath) && Objects.equals(this.politicalView, sDKOptions.politicalView) && this.offlineMode == sDKOptions.offlineMode && Objects.equals(this.layerConfiguration, sDKOptions.layerConfiguration) && Objects.equals(this.catalogConfigurations, sDKOptions.catalogConfigurations) && this.autoUpdateOfOnlineCache == sDKOptions.autoUpdateOfOnlineCache && Objects.equals(this.customEngineOptions, sDKOptions.customEngineOptions) && Objects.equals(this.actionOnCacheLock, sDKOptions.actionOnCacheLock) && Objects.equals(this.authenticationMode, sDKOptions.authenticationMode) && Objects.equals(this.networkSettings, sDKOptions.networkSettings) && this.lowMemoryMode == sDKOptions.lowMemoryMode && Objects.equals(this.billingTag, sDKOptions.billingTag);
    }

    public int hashCode() {
        String str = this.scope;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.cachePath;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        long j = this.cacheSizeInBytes;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.dataPath;
        int iHashCode3 = (i + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.persistentMapStoragePath;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.politicalView;
        int iHashCode5 = (((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + (this.offlineMode ? 79 : 97)) * 31;
        LayerConfiguration layerConfiguration = this.layerConfiguration;
        int iHashCode6 = (iHashCode5 + (layerConfiguration != null ? layerConfiguration.hashCode() : 0)) * 31;
        List<CatalogConfiguration> list = this.catalogConfigurations;
        int iHashCode7 = (((iHashCode6 + (list != null ? list.hashCode() : 0)) * 31) + (this.autoUpdateOfOnlineCache ? 79 : 97)) * 31;
        Map<EngineBaseURL, EngineOptions> map = this.customEngineOptions;
        int iHashCode8 = (iHashCode7 + (map != null ? map.hashCode() : 0)) * 31;
        ActionOnCacheLock actionOnCacheLock = this.actionOnCacheLock;
        int iHashCode9 = (iHashCode8 + (actionOnCacheLock != null ? actionOnCacheLock.hashCode() : 0)) * 31;
        AuthenticationMode authenticationMode = this.authenticationMode;
        int iHashCode10 = (iHashCode9 + (authenticationMode != null ? authenticationMode.hashCode() : 0)) * 31;
        NetworkSettings networkSettings = this.networkSettings;
        int iHashCode11 = (((iHashCode10 + (networkSettings != null ? networkSettings.hashCode() : 0)) * 31) + (this.lowMemoryMode ? 79 : 97)) * 31;
        String str6 = this.billingTag;
        return iHashCode11 + (str6 != null ? str6.hashCode() : 0);
    }
}
