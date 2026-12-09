package com.piaggio.bike.ui.sos.sentevent;

import com.piaggio.bike.data.model.NavigatorLicense;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SosSentEventViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.ui.sos.sentevent.SosSentEventViewModel$5$1", f = "SosSentEventViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class SosSentEventViewModel$5$1 extends SuspendLambda implements Function2<NavigatorLicense, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SosSentEventViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SosSentEventViewModel$5$1(SosSentEventViewModel sosSentEventViewModel, Continuation<? super SosSentEventViewModel$5$1> continuation) {
        super(2, continuation);
        this.this$0 = sosSentEventViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SosSentEventViewModel$5$1 sosSentEventViewModel$5$1 = new SosSentEventViewModel$5$1(this.this$0, continuation);
        sosSentEventViewModel$5$1.L$0 = obj;
        return sosSentEventViewModel$5$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(NavigatorLicense navigatorLicense, Continuation<? super Unit> continuation) {
        return ((SosSentEventViewModel$5$1) create(navigatorLicense, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NavigatorLicense navigatorLicense = (NavigatorLicense) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0._uiState.setValue(SosSentEventViewModel.UiState.copy$default((SosSentEventViewModel.UiState) this.this$0._uiState.getValue(), null, null, navigatorLicense, false, 11, null));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
