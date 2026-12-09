package com.piaggio.bike.ui.sos.setasprimary;

import androidx.exifinterface.media.ExifInterface;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.data.entities.ServiceProgram;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", ServiceProgram.Intervention.REPLACING, ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.ui.sos.setasprimary.SosSetAsPrimaryContactViewModel$handleSetAsPrimaryContact$$inlined$flatMapLatest$1", f = "SosSetAsPrimaryContactViewModel.kt", i = {0, 0}, l = {189}, m = "invokeSuspend", n = {"$this$transformLatest", "it"}, nl = {-1}, s = {"L$0", "L$1"}, v = 2)
public final class SosSetAsPrimaryContactViewModel$handleSetAsPrimaryContact$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super Unit>, String, Continuation<? super Unit>, Object> {
    final /* synthetic */ SosSetAsPrimaryContactViewModel.UiAction.SetAsPrimaryContact $action$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ SosSetAsPrimaryContactViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SosSetAsPrimaryContactViewModel$handleSetAsPrimaryContact$$inlined$flatMapLatest$1(Continuation continuation, SosSetAsPrimaryContactViewModel sosSetAsPrimaryContactViewModel, SosSetAsPrimaryContactViewModel.UiAction.SetAsPrimaryContact setAsPrimaryContact) {
        super(3, continuation);
        this.this$0 = sosSetAsPrimaryContactViewModel;
        this.$action$inlined = setAsPrimaryContact;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Unit> flowCollector, String str, Continuation<? super Unit> continuation) {
        SosSetAsPrimaryContactViewModel$handleSetAsPrimaryContact$$inlined$flatMapLatest$1 sosSetAsPrimaryContactViewModel$handleSetAsPrimaryContact$$inlined$flatMapLatest$1 = new SosSetAsPrimaryContactViewModel$handleSetAsPrimaryContact$$inlined$flatMapLatest$1(continuation, this.this$0, this.$action$inlined);
        sosSetAsPrimaryContactViewModel$handleSetAsPrimaryContact$$inlined$flatMapLatest$1.L$0 = flowCollector;
        sosSetAsPrimaryContactViewModel$handleSetAsPrimaryContact$$inlined$flatMapLatest$1.L$1 = str;
        return sosSetAsPrimaryContactViewModel$handleSetAsPrimaryContact$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object obj2 = this.L$1;
            SosSetAsPrimaryContactViewModel sosSetAsPrimaryContactViewModel = this.this$0;
            Flow flowTransformLoading$default = BaseViewModel.transformLoading$default(sosSetAsPrimaryContactViewModel, FlowKt.flowOn(sosSetAsPrimaryContactViewModel.sosManager.togglePrimaryConnection((String) obj2, true, this.$action$inlined.getPhoneNumber()), Dispatchers.getIO()), null, 1, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowTransformLoading$default, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
