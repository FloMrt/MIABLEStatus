package com.piaggio.bike.ui.community.photo.camera;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import com.otaliastudios.cameraview.controls.Facing;
import com.otaliastudios.cameraview.controls.Flash;
import com.piaggio.bike.R;
import com.piaggio.bike.data.permissions.AppPermissionManager;
import com.piaggio.bike.data.permissions.PermissionType;
import com.piaggio.bike.databinding.FragmentCommunityCameraBinding;
import com.piaggio.bike.ui.community.MainInterface;
import com.yalantis.ucrop.UCrop;
import dagger.hilt.android.AndroidEntryPoint;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import timber.log.Timber;

/* JADX INFO: compiled from: CameraFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0018\b\u0007\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001d\u001a\u00020\u001bH\u0016J\b\u0010\u001e\u001a\u00020\u001bH\u0002J\b\u0010\u001f\u001a\u00020\u001bH\u0016J\b\u0010 \u001a\u00020\u001bH\u0002J\b\u0010!\u001a\u00020\u001bH\u0002J\b\u0010\"\u001a\u00020\u001bH\u0002J\"\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010(H\u0017J\r\u0010)\u001a\u00020\u001bH\u0000¢\u0006\u0002\b*J\r\u0010+\u001a\u00020\u001bH\u0000¢\u0006\u0002\b,J\u001d\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/H\u0000¢\u0006\u0002\b1R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00130\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00160\u00160\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019¨\u00063"}, d2 = {"Lcom/piaggio/bike/ui/community/photo/camera/CameraFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentCommunityCameraBinding;", "<init>", "()V", "presenter", "Lcom/piaggio/bike/ui/community/photo/camera/CameraPresenter;", "flashMode", "Lcom/otaliastudios/cameraview/controls/Flash;", "cameraMode", "Lcom/otaliastudios/cameraview/controls/Facing;", "appPermissionManager", "Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "getAppPermissionManager", "()Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "setAppPermissionManager", "(Lcom/piaggio/bike/data/permissions/AppPermissionManager;)V", "requestPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "pickMedia", "Landroidx/activity/result/PickVisualMediaRequest;", "capturePhotoListener", "com/piaggio/bike/ui/community/photo/camera/CameraFragment$capturePhotoListener$1", "Lcom/piaggio/bike/ui/community/photo/camera/CameraFragment$capturePhotoListener$1;", "bindView", "", "onStart", "onResume", "checkCameraPermission", "onStop", "onChangeOrientationClick", "onFlashClick", "onGalleryClick", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "openEditor", "openEditor$app_motoguzziRelease", "showSaveError", "showSaveError$app_motoguzziRelease", "openCrop", "from", "Landroid/net/Uri;", "to", "openCrop$app_motoguzziRelease", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class CameraFragment extends Hilt_CameraFragment<FragmentCommunityCameraBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public AppPermissionManager appPermissionManager;
    private Facing cameraMode;
    private final CameraFragment$capturePhotoListener$1 capturePhotoListener;
    private Flash flashMode;
    private final ActivityResultLauncher<PickVisualMediaRequest> pickMedia;
    private CameraPresenter presenter;
    private final ActivityResultLauncher<String> requestPermissionLauncher;

    @JvmStatic
    public static final CameraFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.community.photo.camera.CameraFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: CameraFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentCommunityCameraBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentCommunityCameraBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentCommunityCameraBinding;", 0);
        }

        public final FragmentCommunityCameraBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentCommunityCameraBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentCommunityCameraBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public CameraFragment() {
        super(AnonymousClass1.INSTANCE);
        this.flashMode = Flash.ON;
        this.cameraMode = Facing.BACK;
        ActivityResultLauncher<String> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.piaggio.bike.ui.community.photo.camera.CameraFragment$$ExternalSyntheticLambda0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                Intrinsics.checkNotNullParameter((Boolean) obj, "it");
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.requestPermissionLauncher = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher<PickVisualMediaRequest> activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), new ActivityResultCallback() { // from class: com.piaggio.bike.ui.community.photo.camera.CameraFragment$$ExternalSyntheticLambda1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                CameraFragment.pickMedia$lambda$0(this.f$0, (Uri) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.pickMedia = activityResultLauncherRegisterForActivityResult2;
        this.capturePhotoListener = new CameraFragment$capturePhotoListener$1(this);
    }

    public final AppPermissionManager getAppPermissionManager() {
        AppPermissionManager appPermissionManager = this.appPermissionManager;
        if (appPermissionManager != null) {
            return appPermissionManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appPermissionManager");
        return null;
    }

    public final void setAppPermissionManager(AppPermissionManager appPermissionManager) {
        Intrinsics.checkNotNullParameter(appPermissionManager, "<set-?>");
        this.appPermissionManager = appPermissionManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pickMedia$lambda$0(CameraFragment cameraFragment, Uri uri) {
        if (uri != null) {
            CameraPresenter cameraPresenter = cameraFragment.presenter;
            if (cameraPresenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                cameraPresenter = null;
            }
            cameraPresenter.onPhotoSelected(uri);
        }
    }

    /* JADX INFO: compiled from: CameraFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/community/photo/camera/CameraFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/community/photo/camera/CameraFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final CameraFragment newInstance() {
            return new CameraFragment();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        this.presenter = new CameraPresenter(this);
        ((FragmentCommunityCameraBinding) getViewBinding()).camera.setLifecycleOwner(getViewLifecycleOwner());
        ((FragmentCommunityCameraBinding) getViewBinding()).cameraTakePhoto.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.community.photo.camera.CameraFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CameraFragment.bindView$lambda$0(this.f$0, view);
            }
        });
        ((FragmentCommunityCameraBinding) getViewBinding()).cameraTypeButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.community.photo.camera.CameraFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onChangeOrientationClick();
            }
        });
        ((FragmentCommunityCameraBinding) getViewBinding()).cameraFlashButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.community.photo.camera.CameraFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onFlashClick();
            }
        });
        ((FragmentCommunityCameraBinding) getViewBinding()).cameraImportFromGallery.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.community.photo.camera.CameraFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onGalleryClick();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void bindView$lambda$0(CameraFragment cameraFragment, View view) {
        ((FragmentCommunityCameraBinding) cameraFragment.getViewBinding()).camera.takePicture();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        checkCameraPermission();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((FragmentCommunityCameraBinding) getViewBinding()).cameraTypeButton.setChecked(this.cameraMode == Facing.FRONT);
        ((FragmentCommunityCameraBinding) getViewBinding()).cameraFlashButton.setChecked(this.flashMode == Flash.OFF);
        ((FragmentCommunityCameraBinding) getViewBinding()).camera.addCameraListener(this.capturePhotoListener);
    }

    private final void checkCameraPermission() {
        AppPermissionManager appPermissionManager = getAppPermissionManager();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        appPermissionManager.requestPermission(fragmentActivityRequireActivity, this.requestPermissionLauncher, PermissionType.CAMERA, new Function0() { // from class: com.piaggio.bike.ui.community.photo.camera.CameraFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        ((FragmentCommunityCameraBinding) getViewBinding()).camera.removeCameraListener(this.capturePhotoListener);
        super.onStop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onChangeOrientationClick() {
        this.cameraMode = this.cameraMode == Facing.BACK ? Facing.FRONT : Facing.BACK;
        ((FragmentCommunityCameraBinding) getViewBinding()).camera.setFacing(this.cameraMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onFlashClick() {
        this.flashMode = this.flashMode == Flash.OFF ? Flash.ON : Flash.OFF;
        ((FragmentCommunityCameraBinding) getViewBinding()).camera.setFlash(this.flashMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onGalleryClick() {
        this.pickMedia.launch(PickVisualMediaRequestKt.PickVisualMediaRequest$default(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE, 0, false, null, 14, null));
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        CameraPresenter cameraPresenter = null;
        if (resultCode == -1 && requestCode == 69) {
            Intrinsics.checkNotNull(data);
            UCrop.getOutput(data);
            CameraPresenter cameraPresenter2 = this.presenter;
            if (cameraPresenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                cameraPresenter = cameraPresenter2;
            }
            cameraPresenter.onPhotoCropped(false);
            return;
        }
        if (resultCode == 96) {
            Intrinsics.checkNotNull(data);
            Timber.INSTANCE.d(String.valueOf(UCrop.getError(data)), new Object[0]);
            CameraPresenter cameraPresenter3 = this.presenter;
            if (cameraPresenter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                cameraPresenter = cameraPresenter3;
            }
            cameraPresenter.onPhotoCropped(true);
        }
    }

    public final void openEditor$app_motoguzziRelease() {
        KeyEventDispatcher.Component activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.piaggio.bike.ui.community.MainInterface");
        ((MainInterface) activity).openPhotoEditor();
    }

    public final void showSaveError$app_motoguzziRelease() {
        Toast.makeText(requireContext(), getString(R.string.fun_photo_sticker_save_error), 1).show();
    }

    public final void openCrop$app_motoguzziRelease(Uri from, Uri to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        UCrop.Options options = new UCrop.Options();
        options.setHideBottomControls(true);
        options.setCompressionFormat(Bitmap.CompressFormat.JPEG);
        options.setCompressionQuality(90);
        options.setToolbarWidgetColor(ContextCompat.getColor(requireContext(), R.color.white));
        options.setToolbarColor(ContextCompat.getColor(requireContext(), R.color.appColorPrimary));
        UCrop.of(from, to).withAspectRatio(1.0f, 1.0f).withMaxResultSize(1500, 1500).withOptions(options).start(requireContext(), this);
    }
}
