package com.piaggio.bike.data.remote.entity.response;

import com.piaggio.bike.data.model.NavigatorLicense;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreateNavigatorLicenseResponse.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toDomain", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "Lcom/piaggio/bike/data/remote/entity/response/CreateNavigatorLicenseResponse;", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CreateNavigatorLicenseResponseKt {
    public static final NavigatorLicense toDomain(CreateNavigatorLicenseResponse createNavigatorLicenseResponse) {
        Intrinsics.checkNotNullParameter(createNavigatorLicenseResponse, "<this>");
        return new NavigatorLicense(null, createNavigatorLicenseResponse.getVid(), createNavigatorLicenseResponse.getTs() != null ? Long.valueOf(createNavigatorLicenseResponse.getTs().longValue() * 1000) : null, createNavigatorLicenseResponse.getExp() != null ? Long.valueOf(createNavigatorLicenseResponse.getExp().longValue() * 1000) : null, createNavigatorLicenseResponse.getBrand(), createNavigatorLicenseResponse.getModel(), NavigatorLicense.Status.INSTANCE.convertFromValue(createNavigatorLicenseResponse.getStatus()));
    }
}
