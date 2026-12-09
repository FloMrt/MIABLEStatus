package com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits;

import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import com.piaggio.bike.R;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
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
@DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsFragment$bindState$$inlined$collectInFragment$default$2", f = "CircuitsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class CircuitsFragment$bindState$$inlined$collectInFragment$default$2 extends SuspendLambda implements Function2<CircuitsContract.SideEffect, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CircuitsFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircuitsFragment$bindState$$inlined$collectInFragment$default$2(Continuation continuation, CircuitsFragment circuitsFragment) {
        super(2, continuation);
        this.this$0 = circuitsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CircuitsFragment$bindState$$inlined$collectInFragment$default$2 circuitsFragment$bindState$$inlined$collectInFragment$default$2 = new CircuitsFragment$bindState$$inlined$collectInFragment$default$2(continuation, this.this$0);
        circuitsFragment$bindState$$inlined$collectInFragment$default$2.L$0 = obj;
        return circuitsFragment$bindState$$inlined$collectInFragment$default$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CircuitsContract.SideEffect sideEffect, Continuation<? super Unit> continuation) {
        return ((CircuitsFragment$bindState$$inlined$collectInFragment$default$2) create(sideEffect, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2 = this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CircuitsContract.SideEffect sideEffect = (CircuitsContract.SideEffect) obj2;
            if (!(sideEffect instanceof CircuitsContract.SideEffect.OpenCircuitDetail)) {
                throw new NoWhenBranchMatchedException();
            }
            FragmentActivity activity = this.this$0.getActivity();
            AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
            if (appCompatActivity != null) {
                ActivityExtensionKt.replaceFragment$default(appCompatActivity, R.id.container, CircuitDetailFragment.INSTANCE.newInstance(((CircuitsContract.SideEffect.OpenCircuitDetail) sideEffect).getData()), null, 0, 0, 0, 0, true, 124, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
