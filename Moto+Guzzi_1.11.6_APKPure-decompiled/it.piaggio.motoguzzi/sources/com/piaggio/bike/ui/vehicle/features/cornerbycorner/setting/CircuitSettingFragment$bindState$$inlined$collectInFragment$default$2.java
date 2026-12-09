package com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting;

import androidx.activity.OnBackPressedCallback;
import androidx.exifinterface.media.ExifInterface;
import com.piaggio.bike.R;
import com.piaggio.bike.ui.commons.DialogSettings;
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
@DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$bindState$$inlined$collectInFragment$default$2", f = "CircuitSettingFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class CircuitSettingFragment$bindState$$inlined$collectInFragment$default$2 extends SuspendLambda implements Function2<CircuitSettingContract.SideEffect, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CircuitSettingFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircuitSettingFragment$bindState$$inlined$collectInFragment$default$2(Continuation continuation, CircuitSettingFragment circuitSettingFragment) {
        super(2, continuation);
        this.this$0 = circuitSettingFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CircuitSettingFragment$bindState$$inlined$collectInFragment$default$2 circuitSettingFragment$bindState$$inlined$collectInFragment$default$2 = new CircuitSettingFragment$bindState$$inlined$collectInFragment$default$2(continuation, this.this$0);
        circuitSettingFragment$bindState$$inlined$collectInFragment$default$2.L$0 = obj;
        return circuitSettingFragment$bindState$$inlined$collectInFragment$default$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CircuitSettingContract.SideEffect sideEffect, Continuation<? super Unit> continuation) {
        return ((CircuitSettingFragment$bindState$$inlined$collectInFragment$default$2) create(sideEffect, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2 = this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CircuitSettingContract.SideEffect sideEffect = (CircuitSettingContract.SideEffect) obj2;
            if (!(sideEffect instanceof CircuitSettingContract.SideEffect.SaveChangesSuccess)) {
                if (sideEffect instanceof CircuitSettingContract.SideEffect.SaveAndPushSuccess) {
                    this.this$0.shouldFetchChanges = true;
                    CircuitSettingFragment circuitSettingFragment = this.this$0;
                    DialogSettings dialogSettings = new DialogSettings();
                    dialogSettings.setType(DialogSettings.Type.INFO);
                    String string = this.this$0.getString(R.string.dialog_title_success);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    dialogSettings.setTitle(string);
                    String string2 = this.this$0.getString(R.string.cxc_settings_successfully_pushed);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    dialogSettings.setMessage(string2);
                    String string3 = this.this$0.getString(R.string.common_ok);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    dialogSettings.setPositiveButtonLabel(string3);
                    final CircuitSettingFragment circuitSettingFragment2 = this.this$0;
                    dialogSettings.setPositiveButtonCallback(new Function0<Unit>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$bindState$3$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            OnBackPressedCallback onBackPressedCallback = circuitSettingFragment2.onBackPressedCallback;
                            if (onBackPressedCallback != null) {
                                onBackPressedCallback.setEnabled(false);
                            }
                            circuitSettingFragment2.requireActivity().getOnBackPressedDispatcher().onBackPressed();
                        }
                    });
                    circuitSettingFragment.showCustomDialog(dialogSettings);
                } else if (sideEffect instanceof CircuitSettingContract.SideEffect.SaveAndPushFail) {
                    this.this$0.shouldFetchChanges = true;
                    CircuitSettingFragment circuitSettingFragment3 = this.this$0;
                    String string4 = circuitSettingFragment3.getString(R.string.dialog_title_error);
                    String string5 = this.this$0.getString(R.string.cxc_settings_failed_push);
                    final CircuitSettingFragment circuitSettingFragment4 = this.this$0;
                    circuitSettingFragment3.showErrorDialog(string4, string5, new Function0<Unit>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.CircuitSettingFragment$bindState$3$2
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            OnBackPressedCallback onBackPressedCallback = circuitSettingFragment4.onBackPressedCallback;
                            if (onBackPressedCallback != null) {
                                onBackPressedCallback.setEnabled(false);
                            }
                            circuitSettingFragment4.requireActivity().getOnBackPressedDispatcher().onBackPressed();
                        }
                    });
                } else if (sideEffect instanceof CircuitSettingContract.SideEffect.NameNotChangeError) {
                    this.this$0.showNameNotChangeErrorPopup();
                } else {
                    if (!(sideEffect instanceof CircuitSettingContract.SideEffect.SettingsSaved)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (((CircuitSettingContract.SideEffect.SettingsSaved) sideEffect).isSaved()) {
                        this.this$0.shouldFetchChanges = true;
                        OnBackPressedCallback onBackPressedCallback = this.this$0.onBackPressedCallback;
                        if (onBackPressedCallback != null) {
                            onBackPressedCallback.setEnabled(false);
                        }
                        this.this$0.requireActivity().getOnBackPressedDispatcher().onBackPressed();
                    } else {
                        this.this$0.showConfirmExitPopup();
                    }
                }
            } else {
                this.this$0.shouldFetchChanges = true;
                OnBackPressedCallback onBackPressedCallback2 = this.this$0.onBackPressedCallback;
                if (onBackPressedCallback2 != null) {
                    onBackPressedCallback2.setEnabled(false);
                }
                this.this$0.requireActivity().getOnBackPressedDispatcher().onBackPressed();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
