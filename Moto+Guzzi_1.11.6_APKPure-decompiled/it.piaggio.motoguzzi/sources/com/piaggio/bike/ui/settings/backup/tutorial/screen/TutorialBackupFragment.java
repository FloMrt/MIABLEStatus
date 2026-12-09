package com.piaggio.bike.ui.settings.backup.tutorial.screen;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.databinding.FragmentTutorialBackupBinding;
import com.piaggio.bike.ui.settings.backup.restore.RestoreDataActivity;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TutorialBackupFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/tutorial/screen/TutorialBackupFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentTutorialBackupBinding;", "<init>", "()V", "bindView", "", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class TutorialBackupFragment extends Hilt_TutorialBackupFragment<FragmentTutorialBackupBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final TutorialBackupFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.tutorial.screen.TutorialBackupFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: TutorialBackupFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentTutorialBackupBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentTutorialBackupBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentTutorialBackupBinding;", 0);
        }

        public final FragmentTutorialBackupBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentTutorialBackupBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentTutorialBackupBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public TutorialBackupFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: TutorialBackupFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/tutorial/screen/TutorialBackupFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/settings/backup/tutorial/screen/TutorialBackupFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final TutorialBackupFragment newInstance() {
            return new TutorialBackupFragment();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        MaterialButton btnOk = ((FragmentTutorialBackupBinding) getViewBinding()).btnOk;
        Intrinsics.checkNotNullExpressionValue(btnOk, "btnOk");
        spacingWithNavigationBar(btnOk, true);
        ((FragmentTutorialBackupBinding) getViewBinding()).btnOk.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.settings.backup.tutorial.screen.TutorialBackupFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TutorialBackupFragment.bindView$lambda$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$0(TutorialBackupFragment tutorialBackupFragment, View view) {
        RestoreDataActivity.INSTANCE.start(tutorialBackupFragment.requireContext());
        FragmentActivity activity = tutorialBackupFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
