package com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.piaggio.bike.base.BaseBottomSheetDialogFragment;
import com.piaggio.bike.core.extension.ViewExt__ViewExtKt;
import com.piaggio.bike.databinding.BottomSheetDialogCircuitSettingsOptionsBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CircuitSettingsOptionsDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\f\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\bH\u0014R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitSettingsOptionsDialog;", "Lcom/piaggio/bike/base/BaseBottomSheetDialogFragment;", "Lcom/piaggio/bike/databinding/BottomSheetDialogCircuitSettingsOptionsBinding;", "<init>", "()V", "callback", "Lkotlin/Function1;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitSettingsOptionsDialog$Option;", "", "setDesiredHeight", "", "bindView", "Companion", "Option", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CircuitSettingsOptionsDialog extends BaseBottomSheetDialogFragment<BottomSheetDialogCircuitSettingsOptionsBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Function1<? super Option, Unit> callback;

    @JvmStatic
    public static final CircuitSettingsOptionsDialog newInstance(Function1<? super Option, Unit> function1) {
        return INSTANCE.newInstance(function1);
    }

    @Override // com.piaggio.bike.base.BaseBottomSheetDialogFragment
    protected boolean setDesiredHeight() {
        return true;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitSettingsOptionsDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitSettingsOptionsDialog.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, BottomSheetDialogCircuitSettingsOptionsBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, BottomSheetDialogCircuitSettingsOptionsBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/BottomSheetDialogCircuitSettingsOptionsBinding;", 0);
        }

        public final BottomSheetDialogCircuitSettingsOptionsBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return BottomSheetDialogCircuitSettingsOptionsBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ BottomSheetDialogCircuitSettingsOptionsBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public CircuitSettingsOptionsDialog() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: CircuitSettingsOptionsDialog.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitSettingsOptionsDialog$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitSettingsOptionsDialog;", "callback", "Lkotlin/Function1;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitSettingsOptionsDialog$Option;", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final CircuitSettingsOptionsDialog newInstance(Function1<? super Option, Unit> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            CircuitSettingsOptionsDialog circuitSettingsOptionsDialog = new CircuitSettingsOptionsDialog();
            circuitSettingsOptionsDialog.callback = callback;
            return circuitSettingsOptionsDialog;
        }
    }

    @Override // com.piaggio.bike.base.BaseBottomSheetDialogFragment
    protected void bindView() {
        super.bindView();
        TextView tvEdit = getViewBinding().tvEdit;
        Intrinsics.checkNotNullExpressionValue(tvEdit, "tvEdit");
        ViewExt__ViewExtKt.singleClick$default(tvEdit, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitSettingsOptionsDialog$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitSettingsOptionsDialog.bindView$lambda$0(this.f$0, (View) obj);
            }
        }, 1, null);
        TextView tvDuplicate = getViewBinding().tvDuplicate;
        Intrinsics.checkNotNullExpressionValue(tvDuplicate, "tvDuplicate");
        ViewExt__ViewExtKt.singleClick$default(tvDuplicate, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitSettingsOptionsDialog$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitSettingsOptionsDialog.bindView$lambda$1(this.f$0, (View) obj);
            }
        }, 1, null);
        TextView tvDelete = getViewBinding().tvDelete;
        Intrinsics.checkNotNullExpressionValue(tvDelete, "tvDelete");
        ViewExt__ViewExtKt.singleClick$default(tvDelete, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitSettingsOptionsDialog$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitSettingsOptionsDialog.bindView$lambda$2(this.f$0, (View) obj);
            }
        }, 1, null);
        TextView tvCancel = getViewBinding().tvCancel;
        Intrinsics.checkNotNullExpressionValue(tvCancel, "tvCancel");
        ViewExt__ViewExtKt.singleClick$default(tvCancel, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitSettingsOptionsDialog$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitSettingsOptionsDialog.bindView$lambda$3(this.f$0, (View) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$0(CircuitSettingsOptionsDialog circuitSettingsOptionsDialog, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Function1<? super Option, Unit> function1 = circuitSettingsOptionsDialog.callback;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            function1 = null;
        }
        function1.invoke(Option.Edit.INSTANCE);
        circuitSettingsOptionsDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$1(CircuitSettingsOptionsDialog circuitSettingsOptionsDialog, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Function1<? super Option, Unit> function1 = circuitSettingsOptionsDialog.callback;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            function1 = null;
        }
        function1.invoke(Option.Duplicate.INSTANCE);
        circuitSettingsOptionsDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$2(CircuitSettingsOptionsDialog circuitSettingsOptionsDialog, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Function1<? super Option, Unit> function1 = circuitSettingsOptionsDialog.callback;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            function1 = null;
        }
        function1.invoke(Option.Delete.INSTANCE);
        circuitSettingsOptionsDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$3(CircuitSettingsOptionsDialog circuitSettingsOptionsDialog, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Function1<? super Option, Unit> function1 = circuitSettingsOptionsDialog.callback;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            function1 = null;
        }
        function1.invoke(Option.Cancel.INSTANCE);
        circuitSettingsOptionsDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: CircuitSettingsOptionsDialog.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitSettingsOptionsDialog$Option;", "", "Edit", "Duplicate", "Delete", "Cancel", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitSettingsOptionsDialog$Option$Cancel;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitSettingsOptionsDialog$Option$Delete;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitSettingsOptionsDialog$Option$Duplicate;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitSettingsOptionsDialog$Option$Edit;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Option {

        /* JADX INFO: compiled from: CircuitSettingsOptionsDialog.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitSettingsOptionsDialog$Option$Edit;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitSettingsOptionsDialog$Option;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Edit implements Option {
            public static final Edit INSTANCE = new Edit();

            private Edit() {
            }
        }

        /* JADX INFO: compiled from: CircuitSettingsOptionsDialog.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitSettingsOptionsDialog$Option$Duplicate;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitSettingsOptionsDialog$Option;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Duplicate implements Option {
            public static final Duplicate INSTANCE = new Duplicate();

            private Duplicate() {
            }
        }

        /* JADX INFO: compiled from: CircuitSettingsOptionsDialog.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitSettingsOptionsDialog$Option$Delete;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitSettingsOptionsDialog$Option;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Delete implements Option {
            public static final Delete INSTANCE = new Delete();

            private Delete() {
            }
        }

        /* JADX INFO: compiled from: CircuitSettingsOptionsDialog.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitSettingsOptionsDialog$Option$Cancel;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitSettingsOptionsDialog$Option;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Cancel implements Option {
            public static final Cancel INSTANCE = new Cancel();

            private Cancel() {
            }
        }
    }
}
