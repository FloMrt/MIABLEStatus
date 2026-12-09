package com.piaggio.bike.data.repository;

import com.piaggio.bike.data.model.CornerByCornerSetting;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CircuitSettingsRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ$\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\f¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/repository/CircuitSettingsRepository;", "", "saveCornerByCornerSettings", "", "data", "", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "([Lcom/piaggio/bike/data/model/CornerByCornerSetting;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllCornerByCornerSettings", "", "userId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCornerByCornerSettings", "circuitId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCornerByCornerSetting", "id", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CircuitSettingsRepository {
    Object deleteCornerByCornerSetting(String str, Continuation<? super Unit> continuation);

    Object getAllCornerByCornerSettings(String str, Continuation<? super List<CornerByCornerSetting>> continuation);

    Object getCornerByCornerSettings(String str, String str2, Continuation<? super List<CornerByCornerSetting>> continuation);

    Object saveCornerByCornerSettings(CornerByCornerSetting[] cornerByCornerSettingArr, Continuation<? super Unit> continuation);
}
