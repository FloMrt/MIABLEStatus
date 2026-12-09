package com.piaggio.bike.ui.vehicle.features.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.piaggio.bike.databinding.FragmentLockUnlockWidgetBinding;
import com.piaggio.bike.ui.vehicle.features.VehicleFeaturesActivity;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockUnlockWidgetFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0014\u0010\t\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/widget/LockUnlockWidgetFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentLockUnlockWidgetBinding;", "<init>", "()V", "onDismissClickListener", "Lkotlin/Function0;", "", "bindView", "setOnDismissListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class LockUnlockWidgetFragment extends Hilt_LockUnlockWidgetFragment<FragmentLockUnlockWidgetBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Function0<Unit> onDismissClickListener;

    @JvmStatic
    public static final LockUnlockWidgetFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.widget.LockUnlockWidgetFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: LockUnlockWidgetFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentLockUnlockWidgetBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentLockUnlockWidgetBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentLockUnlockWidgetBinding;", 0);
        }

        public final FragmentLockUnlockWidgetBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentLockUnlockWidgetBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentLockUnlockWidgetBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public LockUnlockWidgetFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: LockUnlockWidgetFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/widget/LockUnlockWidgetFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/vehicle/features/widget/LockUnlockWidgetFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final LockUnlockWidgetFragment newInstance() {
            return new LockUnlockWidgetFragment();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        ((FragmentLockUnlockWidgetBinding) getViewBinding()).getRoot().setVisibility(0);
        ((FragmentLockUnlockWidgetBinding) getViewBinding()).btnDismiss.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.features.widget.LockUnlockWidgetFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LockUnlockWidgetFragment.bindView$lambda$0(this.f$0, view);
            }
        });
        ((FragmentLockUnlockWidgetBinding) getViewBinding()).btnLetsGo.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.features.widget.LockUnlockWidgetFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LockUnlockWidgetFragment.bindView$lambda$1(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$0(LockUnlockWidgetFragment lockUnlockWidgetFragment, View view) {
        Function0<Unit> function0 = lockUnlockWidgetFragment.onDismissClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$1(LockUnlockWidgetFragment lockUnlockWidgetFragment, View view) {
        VehicleFeaturesActivity.INSTANCE.start(lockUnlockWidgetFragment.requireContext());
    }

    public final void setOnDismissListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onDismissClickListener = listener;
    }
}
