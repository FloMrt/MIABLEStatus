package com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.piaggio.bike.R;
import com.piaggio.bike.ui.commons.DialogsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¨\u0006\u0004"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "it", "com/piaggio/bike/core/extension/FlowExt__FlowExtKt$collectIn$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment$bindState$$inlined$collectInFragment$default$2", f = "CircuitAllRideDataFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class CircuitAllRideDataFragment$bindState$$inlined$collectInFragment$default$2 extends SuspendLambda implements Function2<CircuitAllRideDataContract.SideEffect, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CircuitAllRideDataFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircuitAllRideDataFragment$bindState$$inlined$collectInFragment$default$2(Continuation continuation, CircuitAllRideDataFragment circuitAllRideDataFragment) {
        super(2, continuation);
        this.this$0 = circuitAllRideDataFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CircuitAllRideDataFragment$bindState$$inlined$collectInFragment$default$2 circuitAllRideDataFragment$bindState$$inlined$collectInFragment$default$2 = new CircuitAllRideDataFragment$bindState$$inlined$collectInFragment$default$2(continuation, this.this$0);
        circuitAllRideDataFragment$bindState$$inlined$collectInFragment$default$2.L$0 = obj;
        return circuitAllRideDataFragment$bindState$$inlined$collectInFragment$default$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CircuitAllRideDataContract.SideEffect sideEffect, Continuation<? super Unit> continuation) {
        return ((CircuitAllRideDataFragment$bindState$$inlined$collectInFragment$default$2) create(sideEffect, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2 = this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!(((CircuitAllRideDataContract.SideEffect) obj2) instanceof CircuitAllRideDataContract.SideEffect.ErrorToast)) {
                throw new NoWhenBranchMatchedException();
            }
            Context context = this.this$0.getContext();
            if (context != null) {
                DialogsKt.showToast$default(context, this.this$0.getString(R.string.dialog_title_error), 0, 2, (Object) null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
