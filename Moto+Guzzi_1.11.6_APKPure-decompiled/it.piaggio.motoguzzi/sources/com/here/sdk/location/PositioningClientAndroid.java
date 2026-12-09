package com.here.sdk.location;

import android.content.Context;
import androidx.car.app.hardware.CarHardwareManager;
import com.here.NativeBase;
import com.here.sdk.core.engine.SDKNativeEngine;

/* JADX INFO: loaded from: classes4.dex */
interface PositioningClientAndroid {

    @FunctionalInterface
    public interface PositionClientFactory {
        PositioningClientAndroid apply(Context context, FeatureChecker featureChecker, NetworkHolder networkHolder, String str);
    }

    void disableVehicleSensors();

    void enableVehicleSensors(CarHardwareManager carHardwareManager);

    FeatureChecker getFeatureChecker();

    LocationAccuracy getLocationAccuracy();

    LocationOptions getLocationOptions();

    boolean isReady();

    void setCallListenerFromMainThreadEnabled(boolean z);

    void setHerePrivacyNoticeConfirmed(boolean z);

    void setOfflineMode(boolean z);

    public static class PositionClientFactoryImpl extends NativeBase implements PositionClientFactory {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        @Override // com.here.sdk.location.PositioningClientAndroid.PositionClientFactory
        public native PositioningClientAndroid apply(Context context, FeatureChecker featureChecker, NetworkHolder networkHolder, String str);

        protected PositionClientFactoryImpl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.location.PositioningClientAndroid.PositionClientFactoryImpl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    PositionClientFactoryImpl.disposeNativeHandle(j2);
                }
            });
        }
    }

    static PositioningClientAndroid fromSdkNativeEngine(SDKNativeEngine sDKNativeEngine, PositionClientFactory positionClientFactory) {
        return PositioningClientAndroidImpl.fromSdkNativeEngine(sDKNativeEngine, positionClientFactory);
    }
}
