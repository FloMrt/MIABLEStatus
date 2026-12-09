package com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.piaggio.bike.base.BaseBottomSheetDialogFragment;
import com.piaggio.bike.core.extension.ViewExt__ViewExtKt;
import com.piaggio.bike.databinding.BottomSheetDialogCircuitHistoryOptionsBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CircuitHistoryOptionsDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\f\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\bH\u0014R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitHistoryOptionsDialog;", "Lcom/piaggio/bike/base/BaseBottomSheetDialogFragment;", "Lcom/piaggio/bike/databinding/BottomSheetDialogCircuitHistoryOptionsBinding;", "<init>", "()V", "callback", "Lkotlin/Function1;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitHistoryOptionsDialog$Option;", "", "setDesiredHeight", "", "bindView", "Companion", "Option", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CircuitHistoryOptionsDialog extends BaseBottomSheetDialogFragment<BottomSheetDialogCircuitHistoryOptionsBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Function1<? super Option, Unit> callback;

    @JvmStatic
    public static final CircuitHistoryOptionsDialog newInstance(Function1<? super Option, Unit> function1) {
        return INSTANCE.newInstance(function1);
    }

    @Override // com.piaggio.bike.base.BaseBottomSheetDialogFragment
    protected boolean setDesiredHeight() {
        return true;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitHistoryOptionsDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitHistoryOptionsDialog.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, BottomSheetDialogCircuitHistoryOptionsBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, BottomSheetDialogCircuitHistoryOptionsBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/BottomSheetDialogCircuitHistoryOptionsBinding;", 0);
        }

        public final BottomSheetDialogCircuitHistoryOptionsBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return BottomSheetDialogCircuitHistoryOptionsBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ BottomSheetDialogCircuitHistoryOptionsBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public CircuitHistoryOptionsDialog() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: CircuitHistoryOptionsDialog.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitHistoryOptionsDialog$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitHistoryOptionsDialog;", "callback", "Lkotlin/Function1;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitHistoryOptionsDialog$Option;", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final CircuitHistoryOptionsDialog newInstance(Function1<? super Option, Unit> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            CircuitHistoryOptionsDialog circuitHistoryOptionsDialog = new CircuitHistoryOptionsDialog();
            circuitHistoryOptionsDialog.callback = callback;
            return circuitHistoryOptionsDialog;
        }
    }

    @Override // com.piaggio.bike.base.BaseBottomSheetDialogFragment
    protected void bindView() {
        super.bindView();
        TextView tvSortDate = getViewBinding().tvSortDate;
        Intrinsics.checkNotNullExpressionValue(tvSortDate, "tvSortDate");
        ViewExt__ViewExtKt.singleClick$default(tvSortDate, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitHistoryOptionsDialog$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitHistoryOptionsDialog.bindView$lambda$0(this.f$0, (View) obj);
            }
        }, 1, null);
        TextView tvSortLapTime = getViewBinding().tvSortLapTime;
        Intrinsics.checkNotNullExpressionValue(tvSortLapTime, "tvSortLapTime");
        ViewExt__ViewExtKt.singleClick$default(tvSortLapTime, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitHistoryOptionsDialog$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitHistoryOptionsDialog.bindView$lambda$1(this.f$0, (View) obj);
            }
        }, 1, null);
        TextView tvCancel = getViewBinding().tvCancel;
        Intrinsics.checkNotNullExpressionValue(tvCancel, "tvCancel");
        ViewExt__ViewExtKt.singleClick$default(tvCancel, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail.CircuitHistoryOptionsDialog$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitHistoryOptionsDialog.bindView$lambda$2(this.f$0, (View) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$0(CircuitHistoryOptionsDialog circuitHistoryOptionsDialog, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Function1<? super Option, Unit> function1 = circuitHistoryOptionsDialog.callback;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            function1 = null;
        }
        function1.invoke(Option.SortByDate.INSTANCE);
        circuitHistoryOptionsDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$1(CircuitHistoryOptionsDialog circuitHistoryOptionsDialog, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Function1<? super Option, Unit> function1 = circuitHistoryOptionsDialog.callback;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            function1 = null;
        }
        function1.invoke(Option.SortByBestTime.INSTANCE);
        circuitHistoryOptionsDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$2(CircuitHistoryOptionsDialog circuitHistoryOptionsDialog, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        Function1<? super Option, Unit> function1 = circuitHistoryOptionsDialog.callback;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            function1 = null;
        }
        function1.invoke(Option.Cancel.INSTANCE);
        circuitHistoryOptionsDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: CircuitHistoryOptionsDialog.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitHistoryOptionsDialog$Option;", "", "SortByDate", "SortByBestTime", "Cancel", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitHistoryOptionsDialog$Option$Cancel;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitHistoryOptionsDialog$Option$SortByBestTime;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitHistoryOptionsDialog$Option$SortByDate;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Option {

        /* JADX INFO: compiled from: CircuitHistoryOptionsDialog.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitHistoryOptionsDialog$Option$SortByDate;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitHistoryOptionsDialog$Option;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class SortByDate implements Option {
            public static final SortByDate INSTANCE = new SortByDate();

            private SortByDate() {
            }
        }

        /* JADX INFO: compiled from: CircuitHistoryOptionsDialog.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitHistoryOptionsDialog$Option$SortByBestTime;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitHistoryOptionsDialog$Option;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class SortByBestTime implements Option {
            public static final SortByBestTime INSTANCE = new SortByBestTime();

            private SortByBestTime() {
            }
        }

        /* JADX INFO: compiled from: CircuitHistoryOptionsDialog.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitHistoryOptionsDialog$Option$Cancel;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitHistoryOptionsDialog$Option;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Cancel implements Option {
            public static final Cancel INSTANCE = new Cancel();

            private Cancel() {
            }
        }
    }
}
