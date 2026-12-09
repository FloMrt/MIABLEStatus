package com.here.sdk.core.engine;

import android.content.Context;
import com.here.NativeBase;
import com.here.sdk.core.ParameterConfiguration;
import com.here.sdk.core.SDKLibraryLoader;
import com.here.sdk.core.errors.InstantiationErrorException;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class SDKNativeEngine extends NativeBase {
    static final SDKLibraryLoader LIBRARY_LOADER = new SDKLibraryLoader("SDK");

    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native ParameterConfiguration getParameterConfig();

    public static native SDKNativeEngine getSharedInstance();

    static native void initOptionalModules(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException;

    private static native long make(Context context, SDKOptions sDKOptions) throws InstantiationErrorException;

    public static native void makeSharedInstance(Context context, SDKOptions sDKOptions) throws InstantiationErrorException;

    public static native void setParameterConfig(ParameterConfiguration parameterConfiguration);

    public static native void setSharedInstance(SDKNativeEngine sDKNativeEngine);

    public native void clearPersistentUsageStats();

    public native void clearUsageStatsCache();

    public native void dispose();

    public native void enableUsageStats(boolean z);

    public native void getDeviceId(DeviceIdCallback deviceIdCallback);

    public native SDKOptions getOptions();

    public native Set<PassThroughFeature> getPassThroughFeatures();

    public native ProxySettings getProxySettings();

    public native List<UsageStats> getSdkUsageStats();

    public native boolean isOfflineMode();

    public native void purgeMemoryCaches(PurgeMemoryStrategy purgeMemoryStrategy);

    public native void setAccessKeySecret(String str);

    public native void setAccessScope(String str);

    native void setAndroidContext(Context context);

    public native void setOfflineMode(boolean z);

    public native void setPassThroughFeatures(Set<PassThroughFeature> set);

    public native void setProxySettings(ProxySettings proxySettings);

    public enum PurgeMemoryStrategy {
        FULL(0);

        public final int value;

        PurgeMemoryStrategy(int i) {
            this.value = i;
        }
    }

    public SDKNativeEngine(Context context, SDKOptions sDKOptions) throws InstantiationErrorException {
        this(make(context, sDKOptions), (Object) null);
        cacheThisInstance();
        initOptionalModules(this);
    }

    protected SDKNativeEngine(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.SDKNativeEngine.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SDKNativeEngine.disposeNativeHandle(j2);
            }
        });
    }
}
