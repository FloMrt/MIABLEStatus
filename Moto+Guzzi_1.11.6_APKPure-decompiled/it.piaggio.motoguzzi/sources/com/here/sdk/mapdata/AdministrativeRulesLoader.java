package com.here.sdk.mapdata;

import com.here.NativeBase;
import com.here.sdk.core.CountryCode;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class AdministrativeRulesLoader extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make() throws InstantiationErrorException;

    private static native long make(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException;

    public native AdministrativeRules getAdministrativeRules(CountryCode countryCode, String str) throws MapDataLoaderException;

    public native List<String> getStateCodes(CountryCode countryCode) throws MapDataLoaderException;

    public AdministrativeRulesLoader() throws InstantiationErrorException {
        this(make(), null);
        cacheThisInstance();
    }

    public AdministrativeRulesLoader(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException {
        this(make(sDKNativeEngine), null);
        cacheThisInstance();
    }

    protected AdministrativeRulesLoader(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapdata.AdministrativeRulesLoader.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                AdministrativeRulesLoader.disposeNativeHandle(j2);
            }
        });
    }
}
