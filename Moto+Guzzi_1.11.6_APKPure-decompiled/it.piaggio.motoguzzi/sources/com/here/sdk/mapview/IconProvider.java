package com.here.sdk.mapview;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.here.sdk.core.Size2D;

/* JADX INFO: loaded from: classes4.dex */
public class IconProvider {
    private IconProviderInternal mIconProviderInternal;

    @FunctionalInterface
    public interface IconCallback {
        void onCreateIconReply(Bitmap bitmap, String str, IconProviderError iconProviderError);
    }

    public IconProvider(MapContext mapContext) {
        this.mIconProviderInternal = new IconProviderInternal(mapContext);
    }

    public void createRoadShieldIcon(RoadShieldIconProperties roadShieldIconProperties, MapScheme mapScheme, IconProviderAssetType iconProviderAssetType, long j, long j2, final IconCallback iconCallback) {
        this.mIconProviderInternal.createRoadShieldIcon(roadShieldIconProperties, mapScheme, iconProviderAssetType, j, j2, new IconProviderInternal.CreateIconCallback() { // from class: com.here.sdk.mapview.IconProvider$$ExternalSyntheticLambda0
            @Override // com.here.sdk.mapview.IconProviderInternal.CreateIconCallback
            public final void onCreateIconReply(byte[] bArr, String str, IconProviderError iconProviderError) {
                IconProvider.lambda$createRoadShieldIcon$0(iconCallback, bArr, str, iconProviderError);
            }
        });
    }

    static /* synthetic */ void lambda$createRoadShieldIcon$0(IconCallback iconCallback, byte[] bArr, String str, IconProviderError iconProviderError) {
        if (bArr != null && bArr.length != 0) {
            iconCallback.onCreateIconReply(BitmapFactory.decodeByteArray(bArr, 0, bArr.length), str, null);
        } else {
            iconCallback.onCreateIconReply(null, null, iconProviderError);
        }
    }

    public void createVehicleRestrictionIcon(PickMapContentResult.VehicleRestrictionResult vehicleRestrictionResult, MapScheme mapScheme, IconProviderAssetType iconProviderAssetType, Size2D size2D, IconCallback iconCallback) {
        createVehicleRestrictionIcon(VehicleRestrictionIconAttributesFactory.createVehicleRestrictionIconAttributes(vehicleRestrictionResult.vehicleRestriction, vehicleRestrictionResult.countryCode), mapScheme, iconProviderAssetType, (long) size2D.width, (long) size2D.height, iconCallback);
    }

    private void createVehicleRestrictionIcon(IconProviderInternal.VehicleRestrictionIconAttributes vehicleRestrictionIconAttributes, MapScheme mapScheme, IconProviderAssetType iconProviderAssetType, long j, long j2, final IconCallback iconCallback) {
        this.mIconProviderInternal.createVehicleRestrictionIcon(vehicleRestrictionIconAttributes, mapScheme, iconProviderAssetType, j, j2, new IconProviderInternal.CreateIconCallback() { // from class: com.here.sdk.mapview.IconProvider$$ExternalSyntheticLambda2
            @Override // com.here.sdk.mapview.IconProviderInternal.CreateIconCallback
            public final void onCreateIconReply(byte[] bArr, String str, IconProviderError iconProviderError) {
                IconProvider.lambda$createVehicleRestrictionIcon$1(iconCallback, bArr, str, iconProviderError);
            }
        });
    }

    static /* synthetic */ void lambda$createVehicleRestrictionIcon$1(IconCallback iconCallback, byte[] bArr, String str, IconProviderError iconProviderError) {
        if (bArr != null && bArr.length != 0) {
            iconCallback.onCreateIconReply(BitmapFactory.decodeByteArray(bArr, 0, bArr.length), str, null);
        } else {
            iconCallback.onCreateIconReply(null, null, iconProviderError);
        }
    }

    public void createVehicleRestrictionIcon(VehicleRestrictionIconProperties vehicleRestrictionIconProperties, MapScheme mapScheme, IconProviderAssetType iconProviderAssetType, Size2D size2D, final IconCallback iconCallback) {
        this.mIconProviderInternal.createVehicleRestrictionIcon(VehicleRestrictionIconAttributesFactory.createVehicleRestrictionIconAttributes(vehicleRestrictionIconProperties.restriction, vehicleRestrictionIconProperties.countryCode), mapScheme, iconProviderAssetType, (long) size2D.width, (long) size2D.height, new IconProviderInternal.CreateIconCallback() { // from class: com.here.sdk.mapview.IconProvider$$ExternalSyntheticLambda1
            @Override // com.here.sdk.mapview.IconProviderInternal.CreateIconCallback
            public final void onCreateIconReply(byte[] bArr, String str, IconProviderError iconProviderError) {
                IconProvider.lambda$createVehicleRestrictionIcon$2(iconCallback, bArr, str, iconProviderError);
            }
        });
    }

    static /* synthetic */ void lambda$createVehicleRestrictionIcon$2(IconCallback iconCallback, byte[] bArr, String str, IconProviderError iconProviderError) {
        if (bArr != null && bArr.length != 0) {
            iconCallback.onCreateIconReply(BitmapFactory.decodeByteArray(bArr, 0, bArr.length), str, null);
        } else {
            iconCallback.onCreateIconReply(null, null, iconProviderError);
        }
    }
}
