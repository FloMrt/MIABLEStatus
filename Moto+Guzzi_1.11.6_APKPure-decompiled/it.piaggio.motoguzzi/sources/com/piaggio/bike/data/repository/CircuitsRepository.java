package com.piaggio.bike.data.repository;

import com.facebook.appevents.UserDataStore;
import com.piaggio.bike.data.model.Circuit;
import com.piaggio.bike.data.model.CircuitDetail;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CircuitsRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J>\u0010\u0002\u001a\u00020\u00032.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00060\u0005\"\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H¦@¢\u0006\u0002\u0010\tJ\"\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00060\u000bH¦@¢\u0006\u0002\u0010\fJ*\u0010\r\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00060\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010J&\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH¦@¢\u0006\u0002\u0010\u0010J\"\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0015\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u0016¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/repository/CircuitsRepository;", "", "saveCircuits", "", "data", "", "Lkotlin/Pair;", "Lcom/piaggio/bike/data/model/Circuit;", "Lcom/piaggio/bike/data/model/CircuitDetail;", "([Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllLocalCircuits", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalCircuitsByCountry", UserDataStore.COUNTRY, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLocalCircuitById", "id", "fetchCircuitsByCountry", "fetchCircuitDetail", "circuit", "(Lcom/piaggio/bike/data/model/Circuit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CircuitsRepository {
    Object fetchCircuitDetail(Circuit circuit, Continuation<? super Pair<Circuit, CircuitDetail>> continuation);

    Object fetchCircuitsByCountry(String str, Continuation<? super List<Circuit>> continuation);

    Object getAllLocalCircuits(Continuation<? super List<Pair<Circuit, CircuitDetail>>> continuation);

    Object getLocalCircuitById(String str, Continuation<? super Pair<Circuit, CircuitDetail>> continuation);

    Object getLocalCircuitsByCountry(String str, Continuation<? super List<Pair<Circuit, CircuitDetail>>> continuation);

    Object saveCircuits(Pair<Circuit, CircuitDetail>[] pairArr, Continuation<? super Unit> continuation);
}
