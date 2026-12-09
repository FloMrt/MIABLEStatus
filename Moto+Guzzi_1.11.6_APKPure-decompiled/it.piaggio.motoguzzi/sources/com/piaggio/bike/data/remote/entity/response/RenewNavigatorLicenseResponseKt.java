package com.piaggio.bike.data.remote.entity.response;

import com.piaggio.bike.data.model.NavigatorLicense;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RenewNavigatorLicenseResponse.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toDomain", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "Lcom/piaggio/bike/data/remote/entity/response/RenewNavigatorLicenseResponse;", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RenewNavigatorLicenseResponseKt {
    public static final NavigatorLicense toDomain(RenewNavigatorLicenseResponse renewNavigatorLicenseResponse) {
        Intrinsics.checkNotNullParameter(renewNavigatorLicenseResponse, "<this>");
        return new NavigatorLicense(null, renewNavigatorLicenseResponse.getVid(), renewNavigatorLicenseResponse.getTs() != null ? Long.valueOf(renewNavigatorLicenseResponse.getTs().longValue() * 1000) : null, renewNavigatorLicenseResponse.getExp() != null ? Long.valueOf(renewNavigatorLicenseResponse.getExp().longValue() * 1000) : null, renewNavigatorLicenseResponse.getBrand(), renewNavigatorLicenseResponse.getModel(), NavigatorLicense.Status.INSTANCE.convertFromValue(renewNavigatorLicenseResponse.getStatus()));
    }
}
