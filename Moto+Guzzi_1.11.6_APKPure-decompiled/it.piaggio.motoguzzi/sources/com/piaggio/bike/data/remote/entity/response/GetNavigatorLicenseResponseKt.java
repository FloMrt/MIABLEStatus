package com.piaggio.bike.data.remote.entity.response;

import com.piaggio.bike.data.model.NavigatorLicense;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetNavigatorLicenseResponse.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toDomain", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "Lcom/piaggio/bike/data/remote/entity/response/GetNavigatorLicenseResponse;", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class GetNavigatorLicenseResponseKt {
    public static final NavigatorLicense toDomain(GetNavigatorLicenseResponse getNavigatorLicenseResponse) {
        Intrinsics.checkNotNullParameter(getNavigatorLicenseResponse, "<this>");
        return new NavigatorLicense(getNavigatorLicenseResponse.get_id(), getNavigatorLicenseResponse.getVid(), getNavigatorLicenseResponse.getTs() != null ? Long.valueOf(getNavigatorLicenseResponse.getTs().longValue() * 1000) : null, getNavigatorLicenseResponse.getExp() != null ? Long.valueOf(getNavigatorLicenseResponse.getExp().longValue() * 1000) : null, getNavigatorLicenseResponse.getBrand(), getNavigatorLicenseResponse.getModel(), NavigatorLicense.Status.INSTANCE.convertFromValue(getNavigatorLicenseResponse.getStatus()));
    }
}
