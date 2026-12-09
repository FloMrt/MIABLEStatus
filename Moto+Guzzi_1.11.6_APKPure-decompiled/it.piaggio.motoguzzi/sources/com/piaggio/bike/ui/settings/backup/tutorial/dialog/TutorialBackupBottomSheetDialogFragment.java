package com.piaggio.bike.ui.settings.backup.tutorial.dialog;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.databinding.BottomSheetDialogTutorialBackupBinding;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TutorialBackupBottomSheetDialogFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\u0007H\u0014J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/tutorial/dialog/TutorialBackupBottomSheetDialogFragment;", "Lcom/piaggio/bike/base/BaseBottomSheetDialogFragment;", "Lcom/piaggio/bike/databinding/BottomSheetDialogTutorialBackupBinding;", "<init>", "()V", "openBackUpSettings", "Lkotlin/Function0;", "", "setDesiredHeight", "", "bindView", "show", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class TutorialBackupBottomSheetDialogFragment extends Hilt_TutorialBackupBottomSheetDialogFragment<BottomSheetDialogTutorialBackupBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "TutorialBackupFragment";
    private Function0<Unit> openBackUpSettings;

    @JvmStatic
    public static final TutorialBackupBottomSheetDialogFragment newInstance(Function0<Unit> function0) {
        return INSTANCE.newInstance(function0);
    }

    @Override // com.piaggio.bike.base.BaseBottomSheetDialogFragment
    protected boolean setDesiredHeight() {
        return true;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.tutorial.dialog.TutorialBackupBottomSheetDialogFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: TutorialBackupBottomSheetDialogFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, BottomSheetDialogTutorialBackupBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, BottomSheetDialogTutorialBackupBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/BottomSheetDialogTutorialBackupBinding;", 0);
        }

        public final BottomSheetDialogTutorialBackupBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return BottomSheetDialogTutorialBackupBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ BottomSheetDialogTutorialBackupBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public TutorialBackupBottomSheetDialogFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: TutorialBackupBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/tutorial/dialog/TutorialBackupBottomSheetDialogFragment$Companion;", "", "<init>", "()V", "TAG", "", "newInstance", "Lcom/piaggio/bike/ui/settings/backup/tutorial/dialog/TutorialBackupBottomSheetDialogFragment;", "openBackUpSettings", "Lkotlin/Function0;", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final TutorialBackupBottomSheetDialogFragment newInstance(Function0<Unit> openBackUpSettings) {
            Intrinsics.checkNotNullParameter(openBackUpSettings, "openBackUpSettings");
            TutorialBackupBottomSheetDialogFragment tutorialBackupBottomSheetDialogFragment = new TutorialBackupBottomSheetDialogFragment();
            tutorialBackupBottomSheetDialogFragment.openBackUpSettings = openBackUpSettings;
            return tutorialBackupBottomSheetDialogFragment;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseBottomSheetDialogFragment
    protected void bindView() {
        super.bindView();
        PersistentPreferences.INSTANCE.setBackupTutorialScreenShown(true);
        ((BottomSheetDialogTutorialBackupBinding) getViewBinding()).tvGotoSettings.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.settings.backup.tutorial.dialog.TutorialBackupBottomSheetDialogFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TutorialBackupBottomSheetDialogFragment.bindView$lambda$0(this.f$0, view);
            }
        });
        ((BottomSheetDialogTutorialBackupBinding) getViewBinding()).btnOk.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.settings.backup.tutorial.dialog.TutorialBackupBottomSheetDialogFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TutorialBackupBottomSheetDialogFragment.bindView$lambda$1(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$0(TutorialBackupBottomSheetDialogFragment tutorialBackupBottomSheetDialogFragment, View view) {
        Function0<Unit> function0 = tutorialBackupBottomSheetDialogFragment.openBackUpSettings;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("openBackUpSettings");
            function0 = null;
        }
        function0.invoke();
        Dialog dialog = tutorialBackupBottomSheetDialogFragment.getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$1(TutorialBackupBottomSheetDialogFragment tutorialBackupBottomSheetDialogFragment, View view) {
        Dialog dialog = tutorialBackupBottomSheetDialogFragment.getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public final void show(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        show(fragmentManager, TAG);
    }
}
