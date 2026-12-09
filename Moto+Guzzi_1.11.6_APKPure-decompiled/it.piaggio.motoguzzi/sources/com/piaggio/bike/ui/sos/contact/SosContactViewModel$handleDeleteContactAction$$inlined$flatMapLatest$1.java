package com.piaggio.bike.ui.sos.contact;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.piaggio.bike.R;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", ServiceProgram.Intervention.REPLACING, ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.ui.sos.contact.SosContactViewModel$handleDeleteContactAction$$inlined$flatMapLatest$1", f = "SosContactViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1}, l = {FacebookRequestErrorClassification.EC_INVALID_TOKEN, 189}, m = "invokeSuspend", n = {"$this$transformLatest", "it", "$completion", "connectionId", "$i$a$-flatMapLatest-SosContactViewModel$handleDeleteContactAction$3", "$this$transformLatest", "it"}, nl = {191, -1}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "L$0", "L$1"}, v = 2)
public final class SosContactViewModel$handleDeleteContactAction$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, String, Continuation<? super Unit>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ SosContactViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SosContactViewModel$handleDeleteContactAction$$inlined$flatMapLatest$1(Continuation continuation, SosContactViewModel sosContactViewModel) {
        super(3, continuation);
        this.this$0 = sosContactViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Boolean> flowCollector, String str, Continuation<? super Unit> continuation) {
        SosContactViewModel$handleDeleteContactAction$$inlined$flatMapLatest$1 sosContactViewModel$handleDeleteContactAction$$inlined$flatMapLatest$1 = new SosContactViewModel$handleDeleteContactAction$$inlined$flatMapLatest$1(continuation, this.this$0);
        sosContactViewModel$handleDeleteContactAction$$inlined$flatMapLatest$1.L$0 = flowCollector;
        sosContactViewModel$handleDeleteContactAction$$inlined$flatMapLatest$1.L$1 = str;
        return sosContactViewModel$handleDeleteContactAction$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a9, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.emitAll(r3, kotlinx.coroutines.flow.FlowKt.flowOf(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)), r8) == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2;
        FlowCollector flowCollector;
        String str;
        FlowCollector flowCollector2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                str = (String) this.L$4;
                flowCollector = (FlowCollector) this.L$2;
                obj2 = this.L$1;
                flowCollector2 = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        FlowCollector flowCollector3 = (FlowCollector) this.L$0;
        obj2 = this.L$1;
        String str2 = (String) obj2;
        Flow<Boolean> flowDeleteConnection = this.this$0.sosManager.deleteConnection(str2);
        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector3);
        this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
        this.L$2 = flowCollector3;
        this.L$3 = SpillingKt.nullOutSpilledVariable(this);
        this.L$4 = str2;
        this.I$0 = 0;
        this.label = 1;
        Object objFirst = FlowKt.first(flowDeleteConnection, this);
        if (objFirst != coroutine_suspended) {
            flowCollector = flowCollector3;
            obj = objFirst;
            str = str2;
            flowCollector2 = flowCollector;
        }
        return coroutine_suspended;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            this.this$0.sosManager.deleteConnectionLocal(str);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.label = 2;
        } else {
            throw new Throwable(this.this$0.context.getString(R.string.error_generic_network));
        }
    }
}
