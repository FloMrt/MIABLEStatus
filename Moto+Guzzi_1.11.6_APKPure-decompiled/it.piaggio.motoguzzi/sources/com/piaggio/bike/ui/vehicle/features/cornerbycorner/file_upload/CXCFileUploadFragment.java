package com.piaggio.bike.ui.vehicle.features.cornerbycorner.file_upload;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcherKt;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.core.content.FileProvider;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentKt;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.connection.pmp4.PMP4Error;
import com.piaggio.bike.connection.pmp4.PMP4Manager;
import com.piaggio.bike.core.extension.ViewExt__ViewExtKt;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.model.TelemetryFile;
import com.piaggio.bike.databinding.FragmentCxcFileUploadProcessBinding;
import com.piaggio.bike.ui.settings.backup.backup.BackupOptionDialog;
import com.piaggio.bike.ui.settings.backup.backup.contracts.SaveDataFile;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import timber.log.Timber;

/* JADX INFO: compiled from: CXCFileUploadFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0012\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0015H\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00130\u00130\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/file_upload/CXCFileUploadFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentCxcFileUploadProcessBinding;", "files", "", "Lcom/piaggio/bike/data/model/TelemetryFile;", "<init>", "(Ljava/util/List;)V", "getFiles", "()Ljava/util/List;", "rotateAnim", "Landroid/view/animation/Animation;", "isUploading", "", "sharingTelemetryDataLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/file_upload/ShareTelemetryDataFile$Input;", "kotlin.jvm.PlatformType", "saveLocallyTelemetryDataLauncher", "Ljava/io/File;", "bindView", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class CXCFileUploadFragment extends Hilt_CXCFileUploadFragment<FragmentCxcFileUploadProcessBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String POPBACK_ARG_CANCEL_UPLOAD = "popback_arg_cancel_upload";
    public static final String POPBACK_FILE_UPLOAD = "popback_file_upload";
    public static final String UPLOAD_FAIL = "upload_fail";
    public static final String UPLOAD_SUCCESS = "upload_success";
    private final List<TelemetryFile> files;
    private boolean isUploading;
    private Animation rotateAnim;
    private final ActivityResultLauncher<File> saveLocallyTelemetryDataLauncher;
    private final ActivityResultLauncher<ShareTelemetryDataFile.Input> sharingTelemetryDataLauncher;

    @JvmStatic
    public static final CXCFileUploadFragment newInstance(List<TelemetryFile> list) {
        return INSTANCE.newInstance(list);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.file_upload.CXCFileUploadFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: CXCFileUploadFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentCxcFileUploadProcessBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentCxcFileUploadProcessBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentCxcFileUploadProcessBinding;", 0);
        }

        public final FragmentCxcFileUploadProcessBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentCxcFileUploadProcessBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentCxcFileUploadProcessBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public final List<TelemetryFile> getFiles() {
        return this.files;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CXCFileUploadFragment(List<TelemetryFile> files) {
        super(AnonymousClass1.INSTANCE);
        Intrinsics.checkNotNullParameter(files, "files");
        this.files = files;
        ActivityResultLauncher<ShareTelemetryDataFile.Input> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ShareTelemetryDataFile(), new ActivityResultCallback() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.file_upload.CXCFileUploadFragment$$ExternalSyntheticLambda1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                CXCFileUploadFragment.sharingTelemetryDataLauncher$lambda$0(this.f$0, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.sharingTelemetryDataLauncher = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher<File> activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new SaveDataFile("text/x-unknown"), new ActivityResultCallback() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.file_upload.CXCFileUploadFragment$$ExternalSyntheticLambda2
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                CXCFileUploadFragment.saveLocallyTelemetryDataLauncher$lambda$0(this.f$0, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.saveLocallyTelemetryDataLauncher = activityResultLauncherRegisterForActivityResult2;
    }

    /* JADX INFO: compiled from: CXCFileUploadFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/file_upload/CXCFileUploadFragment$Companion;", "", "<init>", "()V", "POPBACK_FILE_UPLOAD", "", "POPBACK_ARG_CANCEL_UPLOAD", "UPLOAD_SUCCESS", "UPLOAD_FAIL", "newInstance", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/file_upload/CXCFileUploadFragment;", "files", "", "Lcom/piaggio/bike/data/model/TelemetryFile;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final CXCFileUploadFragment newInstance(List<TelemetryFile> files) {
            Intrinsics.checkNotNullParameter(files, "files");
            return new CXCFileUploadFragment(files);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sharingTelemetryDataLauncher$lambda$0(CXCFileUploadFragment cXCFileUploadFragment, Boolean isSuccess) {
        Intrinsics.checkNotNullParameter(isSuccess, "isSuccess");
        FragmentKt.setFragmentResult(cXCFileUploadFragment, POPBACK_FILE_UPLOAD, BundleKt.bundleOf(TuplesKt.to(POPBACK_ARG_CANCEL_UPLOAD, false), TuplesKt.to(UPLOAD_SUCCESS, true)));
        cXCFileUploadFragment.getParentFragmentManager().popBackStack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveLocallyTelemetryDataLauncher$lambda$0(CXCFileUploadFragment cXCFileUploadFragment, Boolean isSuccess) {
        Intrinsics.checkNotNullParameter(isSuccess, "isSuccess");
        FragmentKt.setFragmentResult(cXCFileUploadFragment, POPBACK_FILE_UPLOAD, BundleKt.bundleOf(TuplesKt.to(POPBACK_ARG_CANCEL_UPLOAD, false), TuplesKt.to(UPLOAD_SUCCESS, true)));
        cXCFileUploadFragment.getParentFragmentManager().popBackStack();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity");
        ((CornerByCornerActivity) fragmentActivityRequireActivity).showFullScreen(false);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(requireContext(), R.anim.rotate);
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
        animationLoadAnimation.setRepeatCount(-1);
        animationLoadAnimation.setDuration(1400L);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "apply(...)");
        this.rotateAnim = animationLoadAnimation;
        ImageView imageView = ((FragmentCxcFileUploadProcessBinding) getViewBinding()).ivIcon;
        Animation animation = this.rotateAnim;
        if (animation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rotateAnim");
            animation = null;
        }
        imageView.startAnimation(animation);
        PMP4Manager pMP4Manager = DataManager.INSTANCE.getPMP4Manager();
        if (pMP4Manager != null) {
            List<TelemetryFile> list = this.files;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((TelemetryFile) it2.next()).getId());
            }
            pMP4Manager.retrieveAndConvertMultipleFiles(arrayList, new Function3() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.file_upload.CXCFileUploadFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CXCFileUploadFragment.bindView$lambda$2(this.f$0, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (String) obj3);
                }
            }, new Function2() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.file_upload.CXCFileUploadFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CXCFileUploadFragment.bindView$lambda$3(this.f$0, (PMP4Error) obj, (List) obj2);
                }
            });
        }
        TextView btnCancel = ((FragmentCxcFileUploadProcessBinding) getViewBinding()).btnCancel;
        Intrinsics.checkNotNullExpressionValue(btnCancel, "btnCancel");
        ViewExt__ViewExtKt.singleClick$default(btnCancel, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.file_upload.CXCFileUploadFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CXCFileUploadFragment.bindView$lambda$4(this.f$0, (View) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$2(CXCFileUploadFragment cXCFileUploadFragment, int i, int i2, String str) {
        cXCFileUploadFragment.isUploading = true;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$3(final CXCFileUploadFragment cXCFileUploadFragment, PMP4Error pMP4Error, List list) {
        cXCFileUploadFragment.isUploading = false;
        Timber.Companion companion = Timber.INSTANCE;
        String strName = pMP4Error != null ? pMP4Error.name() : null;
        List list2 = list;
        companion.d("[FTP] Complete grabbing files to temp dir error " + strName + " path not empty " + (true ^ (list2 == null || list2.isEmpty())), new Object[0]);
        if (pMP4Error == null && list2 != null && !list2.isEmpty()) {
            Timber.INSTANCE.d("[FTP] No errors and not empty", new Object[0]);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                final String str = (String) it2.next();
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.file_upload.CXCFileUploadFragment$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        CXCFileUploadFragment.bindView$lambda$3$0(this.f$0, str);
                    }
                });
            }
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.file_upload.CXCFileUploadFragment$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    CXCFileUploadFragment.bindView$lambda$3$1(this.f$0);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$3$0(final CXCFileUploadFragment cXCFileUploadFragment, final String str) {
        Timber.INSTANCE.d("[FTP] Launch save sheet", new Object[0]);
        BackupOptionDialog backupOptionDialogNewInstance = BackupOptionDialog.INSTANCE.newInstance(new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.file_upload.CXCFileUploadFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CXCFileUploadFragment.bindView$lambda$3$0$0(str, cXCFileUploadFragment, (BackupOptionDialog.Option) obj);
            }
        });
        backupOptionDialogNewInstance.show(cXCFileUploadFragment.getChildFragmentManager(), backupOptionDialogNewInstance.getTag());
        Timber.INSTANCE.d("[FTP] After launch save sheet", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$3$0$0(String str, CXCFileUploadFragment cXCFileUploadFragment, BackupOptionDialog.Option option) {
        Intrinsics.checkNotNullParameter(option, "option");
        if (Intrinsics.areEqual(option, BackupOptionDialog.Option.SaveLocal.INSTANCE)) {
            Timber.INSTANCE.d("[FTP] Launch save locally sheet", new Object[0]);
            File file = new File(str);
            long length = file.length();
            Context contextRequireContext = cXCFileUploadFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            if (length >= ContextExtensionKt.getAvailableBytes(contextRequireContext)) {
                String string = cXCFileUploadFragment.getString(R.string.settings_backup_error_storage_full_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = cXCFileUploadFragment.getString(R.string.cxc_storage_full);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                BaseViewBindingFragment.showErrorDialog$default(cXCFileUploadFragment, string, string2, null, 4, null);
            }
            cXCFileUploadFragment.saveLocallyTelemetryDataLauncher.launch(file);
        } else {
            if (!Intrinsics.areEqual(option, BackupOptionDialog.Option.Share.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            Timber.INSTANCE.d("[FTP] Launch share sheet", new Object[0]);
            Uri uriForFile = FileProvider.getUriForFile(cXCFileUploadFragment.requireContext(), "it.piaggio.motoguzzi.backupfileprovider", new File(str));
            Intrinsics.checkNotNull(uriForFile);
            cXCFileUploadFragment.sharingTelemetryDataLauncher.launch(new ShareTelemetryDataFile.Input(str, uriForFile));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$3$1(CXCFileUploadFragment cXCFileUploadFragment) {
        Toast.makeText(cXCFileUploadFragment.requireContext(), "Error", 0).show();
        FragmentKt.setFragmentResult(cXCFileUploadFragment, POPBACK_FILE_UPLOAD, BundleKt.bundleOf(TuplesKt.to(UPLOAD_FAIL, true)));
        cXCFileUploadFragment.getParentFragmentManager().popBackStack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$4(CXCFileUploadFragment cXCFileUploadFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        FragmentKt.setFragmentResult(cXCFileUploadFragment, POPBACK_FILE_UPLOAD, BundleKt.bundleOf(TuplesKt.to(POPBACK_ARG_CANCEL_UPLOAD, true)));
        cXCFileUploadFragment.getParentFragmentManager().popBackStack();
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OnBackPressedDispatcherKt.addCallback$default(requireActivity().getOnBackPressedDispatcher(), this, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.file_upload.CXCFileUploadFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CXCFileUploadFragment.onCreate$lambda$0(this.f$0, (OnBackPressedCallback) obj);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(CXCFileUploadFragment cXCFileUploadFragment, OnBackPressedCallback addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        if (cXCFileUploadFragment.isUploading) {
            Toast.makeText(cXCFileUploadFragment.requireContext(), "Upload in progress. Please wait.", 0).show();
        } else {
            addCallback.setEnabled(false);
            cXCFileUploadFragment.getParentFragmentManager().popBackStack();
        }
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity");
        ((CornerByCornerActivity) fragmentActivityRequireActivity).showFullScreen(true);
        super.onDestroyView();
    }
}
