package com.piaggio.bike.ui.community.photo.viewer;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.core.view.KeyEventDispatcher;
import com.appdoit.utils.intent.IntentUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.piaggio.bike.BuildConfig;
import com.piaggio.bike.R;
import com.piaggio.bike.databinding.FragmentCommunityImageViewerBinding;
import com.piaggio.bike.ui.community.MainInterface;
import com.piaggio.bike.utils.ImageUtils;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.File;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoViewerFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u001a\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0002J\b\u0010\u000f\u001a\u00020\bH\u0002J-\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0017¢\u0006\u0002\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001cJ\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001fJ\r\u0010 \u001a\u00020\bH\u0000¢\u0006\u0002\b!J\r\u0010\"\u001a\u00020\bH\u0000¢\u0006\u0002\b#J\r\u0010$\u001a\u00020\bH\u0000¢\u0006\u0002\b%J\b\u0010&\u001a\u00020\bH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/piaggio/bike/ui/community/photo/viewer/PhotoViewerFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentCommunityImageViewerBinding;", "<init>", "()V", "presenter", "Lcom/piaggio/bike/ui/community/photo/viewer/PhotoViewerPresenter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "onSave", "onSaveToGallery", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "showImage", "edited", "Ljava/io/File;", "showImage$app_motoguzziRelease", "sharePhoto", "imageFile", "sharePhoto$app_motoguzziRelease", "close", "close$app_motoguzziRelease", "showSaveSuccess", "showSaveSuccess$app_motoguzziRelease", "showImageSaveError", "showImageSaveError$app_motoguzziRelease", "showPermissionNotGranted", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class PhotoViewerFragment extends Hilt_PhotoViewerFragment<FragmentCommunityImageViewerBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int REQUEST_PERMISSION = 847;
    private PhotoViewerPresenter presenter;

    @JvmStatic
    public static final PhotoViewerFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.community.photo.viewer.PhotoViewerFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhotoViewerFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentCommunityImageViewerBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentCommunityImageViewerBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentCommunityImageViewerBinding;", 0);
        }

        public final FragmentCommunityImageViewerBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentCommunityImageViewerBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentCommunityImageViewerBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public PhotoViewerFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: PhotoViewerFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/community/photo/viewer/PhotoViewerFragment$Companion;", "", "<init>", "()V", "REQUEST_PERMISSION", "", "newInstance", "Lcom/piaggio/bike/ui/community/photo/viewer/PhotoViewerFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final PhotoViewerFragment newInstance() {
            return new PhotoViewerFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.presenter = new PhotoViewerPresenter(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        PhotoViewerPresenter photoViewerPresenter = this.presenter;
        if (photoViewerPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            photoViewerPresenter = null;
        }
        photoViewerPresenter.start();
        ((FragmentCommunityImageViewerBinding) getViewBinding()).imageViewerSave.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.community.photo.viewer.PhotoViewerFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.onSave();
            }
        });
        ((FragmentCommunityImageViewerBinding) getViewBinding()).imageViewerSaveToGallery.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.community.photo.viewer.PhotoViewerFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.onSaveToGallery();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSave() {
        PhotoViewerPresenter photoViewerPresenter = this.presenter;
        if (photoViewerPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            photoViewerPresenter = null;
        }
        photoViewerPresenter.onSave();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSaveToGallery() {
        PhotoViewerPresenter photoViewerPresenter = this.presenter;
        if (photoViewerPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            photoViewerPresenter = null;
        }
        photoViewerPresenter.onSaveToGallery();
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_PERMISSION) {
            if (!(grantResults.length == 0) && grantResults[0] == 0) {
                PhotoViewerPresenter photoViewerPresenter = this.presenter;
                if (photoViewerPresenter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                    photoViewerPresenter = null;
                }
                photoViewerPresenter.onSaveToGallery();
                return;
            }
            showPermissionNotGranted();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showImage$app_motoguzziRelease(File edited) {
        Intrinsics.checkNotNullParameter(edited, "edited");
        ImageUtils imageUtils = ImageUtils.INSTANCE;
        ImageView imageViewerImage = ((FragmentCommunityImageViewerBinding) getViewBinding()).imageViewerImage;
        Intrinsics.checkNotNullExpressionValue(imageViewerImage, "imageViewerImage");
        imageUtils.setImageFromFile(imageViewerImage, edited, String.valueOf(System.currentTimeMillis()));
    }

    public final void sharePhoto$app_motoguzziRelease(File imageFile) {
        Intrinsics.checkNotNullParameter(imageFile, "imageFile");
        IntentUtils intentUtils = IntentUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        intentUtils.sharePhoto(contextRequireContext, BuildConfig.APPLICATION_ID, imageFile);
    }

    public final void close$app_motoguzziRelease() {
        KeyEventDispatcher.Component activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.piaggio.bike.ui.community.MainInterface");
        ((MainInterface) activity).close();
    }

    public final void showSaveSuccess$app_motoguzziRelease() {
        Toast.makeText(getActivity(), getString(R.string.fun_photo_viewer_save_success), 0).show();
    }

    public final void showImageSaveError$app_motoguzziRelease() {
        Toast.makeText(getActivity(), getString(R.string.fun_photo_viewer_save_error), 1).show();
    }

    private final void showPermissionNotGranted() {
        Toast.makeText(getActivity(), "Permission is not granted", 1).show();
    }
}
