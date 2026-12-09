package com.piaggio.bike.data.repository;

import com.piaggio.bike.data.model.LapTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CircuitLapTimesRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ*\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\fH¦@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000f¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/repository/CircuitLapTimesRepository;", "", "saveLapTimes", "", "lapTimes", "", "Lcom/piaggio/bike/data/model/LapTime;", "([Lcom/piaggio/bike/data/model/LapTime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveLapTime", "lapTime", "(Lcom/piaggio/bike/data/model/LapTime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllLapTimes", "", "vin", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLapTimes", "circuitName", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAlreadySaved", "", "name", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CircuitLapTimesRepository {
    Object getAllLapTimes(String str, Continuation<? super List<LapTime>> continuation);

    Object getLapTimes(String str, List<String> list, Continuation<? super List<LapTime>> continuation);

    Object isAlreadySaved(String str, Continuation<? super Boolean> continuation);

    Object saveLapTime(LapTime lapTime, Continuation<? super Unit> continuation);

    Object saveLapTimes(LapTime[] lapTimeArr, Continuation<? super Unit> continuation);
}
