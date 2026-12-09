package com.piaggio.bike.data.remote;

import com.facebook.appevents.UserDataStore;
import com.piaggio.bike.data.model.Dealer;
import com.piaggio.bike.data.remote.api.DealerApi;
import com.piaggio.bike.data.remote.entity.response.GetDealerResponse;
import com.piaggio.bike.data.remote.entity.response.GetDealerResponseKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DealerRemoteDataSource.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/data/remote/DealerRemoteDataSource;", "Lcom/piaggio/bike/data/remote/BaseRemoteDataSource;", "dealerApi", "Lcom/piaggio/bike/data/remote/api/DealerApi;", "<init>", "(Lcom/piaggio/bike/data/remote/api/DealerApi;)V", "getDealer", "", "Lcom/piaggio/bike/data/model/Dealer;", UserDataStore.COUNTRY, "", "brand", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DealerRemoteDataSource extends BaseRemoteDataSource {
    private final DealerApi dealerApi;

    /* JADX INFO: renamed from: com.piaggio.bike.data.remote.DealerRemoteDataSource$getDealer$1, reason: invalid class name */
    /* JADX INFO: compiled from: DealerRemoteDataSource.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.remote.DealerRemoteDataSource", f = "DealerRemoteDataSource.kt", i = {0, 0}, l = {13}, m = "getDealer", n = {UserDataStore.COUNTRY, "brand"}, nl = {14}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DealerRemoteDataSource.this.getDealer(null, null, this);
        }
    }

    @Inject
    public DealerRemoteDataSource(DealerApi dealerApi) {
        Intrinsics.checkNotNullParameter(dealerApi, "dealerApi");
        this.dealerApi = dealerApi;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getDealer(String str, String str2, Continuation<? super List<Dealer>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object dealer = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(dealer);
            DealerApi dealerApi = this.dealerApi;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.label = 1;
            dealer = dealerApi.getDealer(str, str2, anonymousClass1);
            if (dealer == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(dealer);
        }
        return GetDealerResponseKt.toDomain((GetDealerResponse) dealer);
    }
}
