package com.here.sdk.core.engine;

/* JADX INFO: loaded from: classes4.dex */
final class AndroidOptionalModulesInitializer implements OptionalModulesInitializer {
    private static final String TAG = "AndroidOptionalModulesInitializer";

    AndroidOptionalModulesInitializer() {
    }

    @Override // com.here.sdk.core.engine.OptionalModulesInitializer
    public boolean initOptionalModules(SDKNativeEngine sDKNativeEngine) {
        try {
            tryInitModule(sDKNativeEngine, "com.here.sdk.location.LocationInitializer", "location");
            return true;
        } catch (Exception e) {
            SDKLogger.error(TAG, "SDK is failed due to initialisation issue with one of components, check in log for more information Error:" + e.toString());
            return false;
        }
    }

    private void tryInitModule(SDKNativeEngine sDKNativeEngine, String str, String str2) throws Exception {
        try {
            Class.forName(str).getMethod("initialize", SDKNativeEngine.class).invoke(null, sDKNativeEngine);
            SDKLogger.info(TAG, "Module \"" + str2 + "\" is initialized.");
        } catch (ClassNotFoundException unused) {
            SDKLogger.info(TAG, "Module \"" + str2 + "\" is not included.");
        }
    }
}
