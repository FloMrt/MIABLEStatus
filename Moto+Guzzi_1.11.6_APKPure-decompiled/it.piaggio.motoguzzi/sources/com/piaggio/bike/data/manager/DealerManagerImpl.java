package com.piaggio.bike.data.manager;

import com.facebook.appevents.UserDataStore;
import com.piaggio.bike.data.model.Dealer;
import com.piaggio.bike.data.remote.DealerRemoteDataSource;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DealerManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/data/manager/DealerManagerImpl;", "Lcom/piaggio/bike/data/manager/DealerManager;", "dealerRemoteDataSource", "Lcom/piaggio/bike/data/remote/DealerRemoteDataSource;", "<init>", "(Lcom/piaggio/bike/data/remote/DealerRemoteDataSource;)V", "getDealers", "", "Lcom/piaggio/bike/data/model/Dealer;", UserDataStore.COUNTRY, "", "brand", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DealerManagerImpl implements DealerManager {
    private final DealerRemoteDataSource dealerRemoteDataSource;

    @Inject
    public DealerManagerImpl(DealerRemoteDataSource dealerRemoteDataSource) {
        Intrinsics.checkNotNullParameter(dealerRemoteDataSource, "dealerRemoteDataSource");
        this.dealerRemoteDataSource = dealerRemoteDataSource;
    }

    @Override // com.piaggio.bike.data.manager.DealerManager
    public Object getDealers(String str, String str2, Continuation<? super List<Dealer>> continuation) {
        return this.dealerRemoteDataSource.getDealer(str, str2, continuation);
    }
}
