package com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.commons.DialogsKt;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¨\u0006\u0004"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "it", "com/piaggio/bike/core/extension/FlowExt__FlowExtKt$collectIn$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$bindState$$inlined$collectInFragment$default$1", f = "CircuitDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class CircuitDetailFragment$bindState$$inlined$collectInFragment$default$1 extends SuspendLambda implements Function2<CircuitDetailContract.SideEffect, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CircuitDetailFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircuitDetailFragment$bindState$$inlined$collectInFragment$default$1(Continuation continuation, CircuitDetailFragment circuitDetailFragment) {
        super(2, continuation);
        this.this$0 = circuitDetailFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CircuitDetailFragment$bindState$$inlined$collectInFragment$default$1 circuitDetailFragment$bindState$$inlined$collectInFragment$default$1 = new CircuitDetailFragment$bindState$$inlined$collectInFragment$default$1(continuation, this.this$0);
        circuitDetailFragment$bindState$$inlined$collectInFragment$default$1.L$0 = obj;
        return circuitDetailFragment$bindState$$inlined$collectInFragment$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CircuitDetailContract.SideEffect sideEffect, Continuation<? super Unit> continuation) {
        return ((CircuitDetailFragment$bindState$$inlined$collectInFragment$default$1) create(sideEffect, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        Object obj2 = this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CircuitDetailContract.SideEffect sideEffect = (CircuitDetailContract.SideEffect) obj2;
            if (sideEffect instanceof CircuitDetailContract.SideEffect.DefaultCircuitSettingGenerated) {
                FragmentActivity activity = this.this$0.getActivity();
                AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
                if (appCompatActivity != null) {
                    ActivityExtensionKt.replaceFragmentWithAnimation$default(appCompatActivity, R.id.container, CircuitSettingFragment.INSTANCE.newInstance(this.this$0.getCircuit(), 0, ((CircuitDetailContract.SideEffect.DefaultCircuitSettingGenerated) sideEffect).getSetting()), null, true, 4, null);
                }
            } else if (sideEffect instanceof CircuitDetailContract.SideEffect.ErrorToast) {
                Context context = this.this$0.getContext();
                if (context != null) {
                    DialogsKt.showToast$default(context, this.this$0.getString(R.string.dialog_title_error), 0, 2, (Object) null);
                }
            } else {
                if (!(sideEffect instanceof CircuitDetailContract.SideEffect.PushedDefaultSettings)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (((CircuitDetailContract.SideEffect.PushedDefaultSettings) sideEffect).isSuccess()) {
                    if (DataManager.INSTANCE.checkCornerByCornerUIState().isCornerFeatureEnabled()) {
                        string = this.this$0.getString(R.string.cxc_settings_successfully_pushed);
                    } else {
                        string = this.this$0.getString(R.string.cxc_push_default_settings_success);
                    }
                    Intrinsics.checkNotNull(string);
                    CircuitDetailFragment circuitDetailFragment = this.this$0;
                    DialogSettings dialogSettings = new DialogSettings();
                    dialogSettings.setType(DialogSettings.Type.INFO);
                    String string2 = this.this$0.getString(R.string.dialog_title_success);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    dialogSettings.setTitle(string2);
                    dialogSettings.setMessage(string);
                    String string3 = this.this$0.getString(R.string.common_ok);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    dialogSettings.setPositiveButtonLabel(string3);
                    dialogSettings.setPositiveButtonCallback(new Function0<Unit>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$bindState$6$1$1
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }
                    });
                    circuitDetailFragment.showCustomDialog(dialogSettings);
                } else {
                    CircuitDetailFragment circuitDetailFragment2 = this.this$0;
                    circuitDetailFragment2.showErrorDialog(circuitDetailFragment2.getString(R.string.dialog_title_error), this.this$0.getString(R.string.cxc_settings_failed_push), new Function0<Unit>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitDetailFragment$bindState$6$2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
