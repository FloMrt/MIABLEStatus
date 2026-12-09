package com.piaggio.bike.ui.sos.contact;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseBottomSheetDialogFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.databinding.BottomSheetDialogSosContactOptionBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SosContactOptionDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0010\u0011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u0006H\u0014J\b\u0010\u000f\u001a\u00020\u000bH\u0014R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/sos/contact/SosContactOptionDialog;", "Lcom/piaggio/bike/base/BaseBottomSheetDialogFragment;", "Lcom/piaggio/bike/databinding/BottomSheetDialogSosContactOptionBinding;", "<init>", "()V", "isPrimaryContact", "", "Ljava/lang/Boolean;", "callback", "Lkotlin/Function1;", "Lcom/piaggio/bike/ui/sos/contact/SosContactOptionDialog$Option;", "", "getTheme", "", "setDesiredHeight", "bindView", "Companion", "Option", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosContactOptionDialog extends BaseBottomSheetDialogFragment<BottomSheetDialogSosContactOptionBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Function1<? super Option, Unit> callback;
    private Boolean isPrimaryContact;

    @JvmStatic
    public static final SosContactOptionDialog newInstance(Boolean bool, Function1<? super Option, Unit> function1) {
        return INSTANCE.newInstance(bool, function1);
    }

    @Override // com.piaggio.bike.base.BaseBottomSheetDialogFragment
    protected boolean setDesiredHeight() {
        return true;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.contact.SosContactOptionDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosContactOptionDialog.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, BottomSheetDialogSosContactOptionBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, BottomSheetDialogSosContactOptionBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/BottomSheetDialogSosContactOptionBinding;", 0);
        }

        public final BottomSheetDialogSosContactOptionBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return BottomSheetDialogSosContactOptionBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ BottomSheetDialogSosContactOptionBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public SosContactOptionDialog() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: SosContactOptionDialog.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/ui/sos/contact/SosContactOptionDialog$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/sos/contact/SosContactOptionDialog;", "isPrimaryContact", "", "callback", "Lkotlin/Function1;", "Lcom/piaggio/bike/ui/sos/contact/SosContactOptionDialog$Option;", "", "(Ljava/lang/Boolean;Lkotlin/jvm/functions/Function1;)Lcom/piaggio/bike/ui/sos/contact/SosContactOptionDialog;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final SosContactOptionDialog newInstance(Boolean isPrimaryContact, Function1<? super Option, Unit> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            SosContactOptionDialog sosContactOptionDialog = new SosContactOptionDialog();
            sosContactOptionDialog.isPrimaryContact = isPrimaryContact;
            sosContactOptionDialog.callback = callback;
            return sosContactOptionDialog;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.AppTheme_ModalBottomSheetDialog;
    }

    @Override // com.piaggio.bike.base.BaseBottomSheetDialogFragment
    protected void bindView() {
        super.bindView();
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        if ((associatedVehicleModel != null ? Intrinsics.areEqual((Object) associatedVehicleModel.getHasPrimaryContact(), (Object) true) : false) && this.isPrimaryContact != null) {
            TextView tvSetAsPrimary = getViewBinding().tvSetAsPrimary;
            Intrinsics.checkNotNullExpressionValue(tvSetAsPrimary, "tvSetAsPrimary");
            tvSetAsPrimary.setVisibility(Intrinsics.areEqual((Object) this.isPrimaryContact, (Object) false) ? 0 : 8);
            TextView tvRemoveAsPrimary = getViewBinding().tvRemoveAsPrimary;
            Intrinsics.checkNotNullExpressionValue(tvRemoveAsPrimary, "tvRemoveAsPrimary");
            tvRemoveAsPrimary.setVisibility(Intrinsics.areEqual((Object) this.isPrimaryContact, (Object) true) ? 0 : 8);
            getViewBinding().tvSetAsPrimary.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.contact.SosContactOptionDialog$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SosContactOptionDialog.bindView$lambda$0(this.f$0, view);
                }
            });
            getViewBinding().tvRemoveAsPrimary.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.contact.SosContactOptionDialog$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SosContactOptionDialog.bindView$lambda$1(this.f$0, view);
                }
            });
        }
        getViewBinding().tvDeleteContact.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.contact.SosContactOptionDialog$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SosContactOptionDialog.bindView$lambda$2(this.f$0, view);
            }
        });
        getViewBinding().tvCancel.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.contact.SosContactOptionDialog$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$0(SosContactOptionDialog sosContactOptionDialog, View view) {
        Function1<? super Option, Unit> function1 = sosContactOptionDialog.callback;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            function1 = null;
        }
        function1.invoke(Option.SetAsPrimary.INSTANCE);
        sosContactOptionDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$1(SosContactOptionDialog sosContactOptionDialog, View view) {
        Function1<? super Option, Unit> function1 = sosContactOptionDialog.callback;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            function1 = null;
        }
        function1.invoke(Option.RemoveAsPrimary.INSTANCE);
        sosContactOptionDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$2(SosContactOptionDialog sosContactOptionDialog, View view) {
        Function1<? super Option, Unit> function1 = sosContactOptionDialog.callback;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            function1 = null;
        }
        function1.invoke(Option.DeleteContact.INSTANCE);
        sosContactOptionDialog.dismiss();
    }

    /* JADX INFO: compiled from: SosContactOptionDialog.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/sos/contact/SosContactOptionDialog$Option;", "", "<init>", "()V", "SetAsPrimary", "RemoveAsPrimary", "DeleteContact", "Lcom/piaggio/bike/ui/sos/contact/SosContactOptionDialog$Option$DeleteContact;", "Lcom/piaggio/bike/ui/sos/contact/SosContactOptionDialog$Option$RemoveAsPrimary;", "Lcom/piaggio/bike/ui/sos/contact/SosContactOptionDialog$Option$SetAsPrimary;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Option {
        public /* synthetic */ Option(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: SosContactOptionDialog.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/sos/contact/SosContactOptionDialog$Option$SetAsPrimary;", "Lcom/piaggio/bike/ui/sos/contact/SosContactOptionDialog$Option;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class SetAsPrimary extends Option {
            public static final SetAsPrimary INSTANCE = new SetAsPrimary();

            private SetAsPrimary() {
                super(null);
            }
        }

        private Option() {
        }

        /* JADX INFO: compiled from: SosContactOptionDialog.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/sos/contact/SosContactOptionDialog$Option$RemoveAsPrimary;", "Lcom/piaggio/bike/ui/sos/contact/SosContactOptionDialog$Option;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class RemoveAsPrimary extends Option {
            public static final RemoveAsPrimary INSTANCE = new RemoveAsPrimary();

            private RemoveAsPrimary() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: SosContactOptionDialog.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/sos/contact/SosContactOptionDialog$Option$DeleteContact;", "Lcom/piaggio/bike/ui/sos/contact/SosContactOptionDialog$Option;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class DeleteContact extends Option {
            public static final DeleteContact INSTANCE = new DeleteContact();

            private DeleteContact() {
                super(null);
            }
        }
    }
}
