package com.piaggio.bike.utils;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: NetworkObserver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a2\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u0005*\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004¨\u0006\t"}, d2 = {"isNetworkAvailable", "", "Lcom/piaggio/bike/utils/NetworkObserver$Status;", "flatmapNetwork", "Lkotlinx/coroutines/flow/Flow;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/piaggio/bike/utils/NetworkObserver;", "onConnected", "onDisconnected", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class NetworkObserverKt {
    public static final boolean isNetworkAvailable(NetworkObserver.Status status) {
        Intrinsics.checkNotNullParameter(status, "<this>");
        return status == NetworkObserver.Status.Available;
    }

    public static final <T> Flow<T> flatmapNetwork(NetworkObserver networkObserver, Flow<? extends T> onConnected, Flow<? extends T> onDisconnected) {
        Intrinsics.checkNotNullParameter(networkObserver, "<this>");
        Intrinsics.checkNotNullParameter(onConnected, "onConnected");
        Intrinsics.checkNotNullParameter(onDisconnected, "onDisconnected");
        return FlowKt.transformLatest(networkObserver.observe(), new NetworkObserverKt$flatmapNetwork$$inlined$flatMapLatest$1(null, onConnected, onDisconnected));
    }
}
