package com.here.sdk.location;

import com.here.sdk.core.engine.SDKLogger;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;

/* JADX INFO: loaded from: classes4.dex */
class LocationInitializer {
    private static final String LOG_TAG = "LocationEngine";

    LocationInitializer() {
    }

    public static void initialize(SDKNativeEngine sDKNativeEngine) throws InstantiationErrorException {
        HerePositioningClient.fromSdkNativeEngine(sDKNativeEngine);
        LocationEngineFactory.setup(new LocationEngineFactory.Factory() { // from class: com.here.sdk.location.LocationInitializer$$ExternalSyntheticLambda0
            @Override // com.here.sdk.location.LocationEngineFactory.Factory
            public final LocationEngineBase apply(SDKNativeEngine sDKNativeEngine2) {
                return LocationInitializer.lambda$initialize$0(sDKNativeEngine2);
            }
        });
    }

    static /* synthetic */ LocationEngineBase lambda$initialize$0(SDKNativeEngine sDKNativeEngine) {
        try {
            return new LocationEngine(sDKNativeEngine);
        } catch (InstantiationErrorException e) {
            SDKLogger.error(LOG_TAG, "Failed to create LocationEngine: " + e.getMessage());
            return null;
        }
    }
}
