package com.piaggio.bike.ui.settings.backup.backup;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.piaggio.bike.base.BaseBottomSheetDialogFragment;
import com.piaggio.bike.databinding.BottomSheetDialogBackupOptionsBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackupOptionDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\f\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\bH\u0014R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/backup/BackupOptionDialog;", "Lcom/piaggio/bike/base/BaseBottomSheetDialogFragment;", "Lcom/piaggio/bike/databinding/BottomSheetDialogBackupOptionsBinding;", "<init>", "()V", "callback", "Lkotlin/Function1;", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupOptionDialog$Option;", "", "setDesiredHeight", "", "bindView", "Companion", "Option", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BackupOptionDialog extends BaseBottomSheetDialogFragment<BottomSheetDialogBackupOptionsBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Function1<? super Option, Unit> callback;

    @JvmStatic
    public static final BackupOptionDialog newInstance(Function1<? super Option, Unit> function1) {
        return INSTANCE.newInstance(function1);
    }

    @Override // com.piaggio.bike.base.BaseBottomSheetDialogFragment
    protected boolean setDesiredHeight() {
        return true;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.backup.BackupOptionDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: BackupOptionDialog.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, BottomSheetDialogBackupOptionsBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, BottomSheetDialogBackupOptionsBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/BottomSheetDialogBackupOptionsBinding;", 0);
        }

        public final BottomSheetDialogBackupOptionsBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return BottomSheetDialogBackupOptionsBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ BottomSheetDialogBackupOptionsBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public BackupOptionDialog() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: BackupOptionDialog.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/backup/BackupOptionDialog$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupOptionDialog;", "callback", "Lkotlin/Function1;", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupOptionDialog$Option;", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final BackupOptionDialog newInstance(Function1<? super Option, Unit> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            BackupOptionDialog backupOptionDialog = new BackupOptionDialog();
            backupOptionDialog.callback = callback;
            return backupOptionDialog;
        }
    }

    @Override // com.piaggio.bike.base.BaseBottomSheetDialogFragment
    protected void bindView() {
        super.bindView();
        getViewBinding().tvSaveLocal.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupOptionDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BackupOptionDialog.bindView$lambda$0(this.f$0, view);
            }
        });
        getViewBinding().tvShare.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupOptionDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BackupOptionDialog.bindView$lambda$1(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$0(BackupOptionDialog backupOptionDialog, View view) {
        Function1<? super Option, Unit> function1 = backupOptionDialog.callback;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            function1 = null;
        }
        function1.invoke(Option.SaveLocal.INSTANCE);
        backupOptionDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$1(BackupOptionDialog backupOptionDialog, View view) {
        Function1<? super Option, Unit> function1 = backupOptionDialog.callback;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            function1 = null;
        }
        function1.invoke(Option.Share.INSTANCE);
        backupOptionDialog.dismiss();
    }

    /* JADX INFO: compiled from: BackupOptionDialog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/backup/BackupOptionDialog$Option;", "", "<init>", "()V", "SaveLocal", "Share", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupOptionDialog$Option$SaveLocal;", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupOptionDialog$Option$Share;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Option {
        public /* synthetic */ Option(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: BackupOptionDialog.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/backup/BackupOptionDialog$Option$SaveLocal;", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupOptionDialog$Option;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class SaveLocal extends Option {
            public static final SaveLocal INSTANCE = new SaveLocal();

            private SaveLocal() {
                super(null);
            }
        }

        private Option() {
        }

        /* JADX INFO: compiled from: BackupOptionDialog.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/backup/BackupOptionDialog$Option$Share;", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupOptionDialog$Option;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Share extends Option {
            public static final Share INSTANCE = new Share();

            private Share() {
                super(null);
            }
        }
    }
}
