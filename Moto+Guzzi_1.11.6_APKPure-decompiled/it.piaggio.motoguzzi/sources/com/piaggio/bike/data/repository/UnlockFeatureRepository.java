package com.piaggio.bike.data.repository;

import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.piaggio.bike.data.model.response.CheckDashboardStatusResponse;
import com.piaggio.bike.data.model.response.RequestKeyResponse;
import com.piaggio.bike.data.model.response.ValidateReceiptResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: UnlockFeatureRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J_\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\u0010JS\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\u0015J[\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0002\u0010\u001b¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/repository/UnlockFeatureRepository;", "", "checkDashboardStatus", "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Result;", "Lcom/piaggio/bike/data/model/response/CheckDashboardStatusResponse;", "userId", "", "vin", DeviceRequestsHelper.DEVICE_INFO_MODEL, "submodelId", "", "status", "installedHardware", "", "idmodelv", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILjava/util/List;Ljava/lang/Integer;)Lkotlinx/coroutines/flow/Flow;", "requestKey", "Lcom/piaggio/bike/data/model/response/RequestKeyResponse;", "brand", "seed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)Lkotlinx/coroutines/flow/Flow;", "validateReceipt", "Lcom/piaggio/bike/data/model/response/ValidateReceiptResponse;", "packageName", "productId", SDKConstants.PARAM_PURCHASE_TOKEN, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lkotlinx/coroutines/flow/Flow;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UnlockFeatureRepository {
    Flow<Result<CheckDashboardStatusResponse>> checkDashboardStatus(String userId, String vin, String model, Integer submodelId, int status, List<String> installedHardware, Integer idmodelv);

    Flow<Result<RequestKeyResponse>> requestKey(String userId, String brand, String vin, String model, int status, String seed, Integer idmodelv);

    Flow<Result<ValidateReceiptResponse>> validateReceipt(String userId, String brand, String vin, String model, String packageName, String productId, String purchaseToken, Integer idmodelv);

    /* JADX INFO: compiled from: UnlockFeatureRepository.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Flow checkDashboardStatus$default(UnlockFeatureRepository unlockFeatureRepository, String str, String str2, String str3, Integer num, int i, List list, Integer num2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkDashboardStatus");
        }
        if ((i2 & 32) != 0) {
            list = null;
        }
        return unlockFeatureRepository.checkDashboardStatus(str, str2, str3, num, i, list, num2);
    }
}
