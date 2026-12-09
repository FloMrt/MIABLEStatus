package com.piaggio.bike.ui.vehicle.features.cornerbycorner;

import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.maps.GoogleMap;
import com.piaggio.bike.data.model.LapTime;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¨\u0006\u0004"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "it", "com/piaggio/bike/core/extension/FlowExt__FlowExtKt$collectIn$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity$bindState$$inlined$collectIn$default$1", f = "CornerByCornerActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class CornerByCornerActivity$bindState$$inlined$collectIn$default$1 extends SuspendLambda implements Function2<CornerByCornerContract.State, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CornerByCornerActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CornerByCornerActivity$bindState$$inlined$collectIn$default$1(Continuation continuation, CornerByCornerActivity cornerByCornerActivity) {
        super(2, continuation);
        this.this$0 = cornerByCornerActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CornerByCornerActivity$bindState$$inlined$collectIn$default$1 cornerByCornerActivity$bindState$$inlined$collectIn$default$1 = new CornerByCornerActivity$bindState$$inlined$collectIn$default$1(continuation, this.this$0);
        cornerByCornerActivity$bindState$$inlined$collectIn$default$1.L$0 = obj;
        return cornerByCornerActivity$bindState$$inlined$collectIn$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CornerByCornerContract.State state, Continuation<? super Unit> continuation) {
        return ((CornerByCornerActivity$bindState$$inlined$collectIn$default$1) create(state, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2 = this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CornerByCornerContract.State state = (CornerByCornerContract.State) obj2;
            FrameLayout tabInfoContainer = CornerByCornerActivity.access$getViewBinding(this.this$0).tabInfoContainer;
            Intrinsics.checkNotNullExpressionValue(tabInfoContainer, "tabInfoContainer");
            tabInfoContainer.setVisibility(state.getTabIndex() != -1 ? 0 : 8);
            if (state.getTabIndex() != -1) {
                this.this$0.showTabInfo(state.getTabIndex());
                if (!this.this$0.isDrawnCircuit && state.getCircuitDetail() != null) {
                    this.this$0.drawCircuit(state.getCircuitDetail());
                }
                LapTime bestLap = state.getBestLap();
                if (bestLap != null) {
                    CornerByCornerActivity.access$getViewBinding(this.this$0).tvBestTime.setText(this.this$0.formatLapTime(bestLap.getLapTime()));
                    CornerByCornerActivity.access$getViewBinding(this.this$0).tvTime.setText(this.this$0.dateFormatter.format(Boxing.boxLong(bestLap.getDate())));
                }
            } else {
                this.this$0.isDrawnCircuit = false;
                this.this$0.selectedIndex = 0;
                GoogleMap googleMap = this.this$0.googleMap;
                if (googleMap != null) {
                    googleMap.clear();
                }
                this.this$0.sectionMarkers.clear();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
