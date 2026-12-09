package com.here.sdk.mapview;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
final class IconProviderInternal extends NativeBase {

    @FunctionalInterface
    public interface CreateIconCallback {
        void onCreateIconReply(byte[] bArr, String str, IconProviderError iconProviderError);
    }

    private native void cacheThisInstance();

    private static native long create(MapContext mapContext);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void createRoadShieldIcon(RoadShieldIconProperties roadShieldIconProperties, MapScheme mapScheme, IconProviderAssetType iconProviderAssetType, long j, long j2, CreateIconCallback createIconCallback);

    public native void createVehicleRestrictionIcon(VehicleRestrictionIconAttributes vehicleRestrictionIconAttributes, MapScheme mapScheme, IconProviderAssetType iconProviderAssetType, long j, long j2, CreateIconCallback createIconCallback);

    public static final class VehicleRestrictionIconAttributes {
        public String countryCode;
        public boolean isActive;
        public boolean isTimeDependant;
        public String localizedText;
        public String restrictionCategory;
        public String restrictionType;

        public VehicleRestrictionIconAttributes(String str, String str2, String str3, String str4, boolean z, boolean z2) {
            this.restrictionCategory = str;
            this.restrictionType = str2;
            this.countryCode = str3;
            this.localizedText = str4;
            this.isTimeDependant = z;
            this.isActive = z2;
        }
    }

    static class CreateIconCallbackImpl extends NativeBase implements CreateIconCallback {
        /* JADX INFO: Access modifiers changed from: private */
        public static native void disposeNativeHandle(long j);

        @Override // com.here.sdk.mapview.IconProviderInternal.CreateIconCallback
        public native void onCreateIconReply(byte[] bArr, String str, IconProviderError iconProviderError);

        protected CreateIconCallbackImpl(long j, Object obj) {
            super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.IconProviderInternal.CreateIconCallbackImpl.1
                @Override // com.here.NativeBase.Disposer
                public void disposeNative(long j2) {
                    CreateIconCallbackImpl.disposeNativeHandle(j2);
                }
            });
        }
    }

    public IconProviderInternal(MapContext mapContext) {
        this(create(mapContext), null);
        cacheThisInstance();
    }

    protected IconProviderInternal(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.IconProviderInternal.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                IconProviderInternal.disposeNativeHandle(j2);
            }
        });
    }
}
