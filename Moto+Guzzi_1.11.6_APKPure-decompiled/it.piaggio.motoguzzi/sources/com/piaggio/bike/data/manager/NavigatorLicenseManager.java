package com.piaggio.bike.data.manager;

import com.piaggio.bike.data.model.NavigatorLicense;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: NavigatorLicenseManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\bJ&\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H&J6\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H&JF\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H&J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/manager/NavigatorLicenseManager;", "", "hasPendingNavigatorLicense", "Lkotlinx/coroutines/flow/Flow;", "", "originalVID", "", "userId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNavigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "brandId", "createNavigatorLicense", "", "ts", "", "modelId", "renewNavigatorLicense", "licenseId", "packageName", "productId", "purchasedToken", "getNavigatorLicenseObserver", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NavigatorLicenseManager {
    Flow<Unit> createNavigatorLicense(String userId, String brandId, String originalVID, long ts, String modelId);

    Flow<NavigatorLicense> getNavigatorLicense(String originalVID, String userId, String brandId);

    Flow<NavigatorLicense> getNavigatorLicenseObserver(String originalVID);

    Object hasPendingNavigatorLicense(String str, String str2, Continuation<? super Flow<Boolean>> continuation);

    Flow<Unit> renewNavigatorLicense(String userId, String licenseId, String brandId, String originalVID, String packageName, String productId, String purchasedToken);
}
