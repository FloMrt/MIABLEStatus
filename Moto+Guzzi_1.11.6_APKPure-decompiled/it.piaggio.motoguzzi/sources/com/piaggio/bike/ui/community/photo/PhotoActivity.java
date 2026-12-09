package com.piaggio.bike.ui.community.photo;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.databinding.ActivityPhotoBinding;
import com.piaggio.bike.ui.community.MainInterface;
import com.piaggio.bike.ui.community.photo.camera.CameraFragment;
import com.piaggio.bike.ui.community.photo.editor.PhotoEditorFragment;
import com.piaggio.bike.ui.community.photo.viewer.PhotoViewerFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: PhotoActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u000eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016¨\u0006\u000f"}, d2 = {"Lcom/piaggio/bike/ui/community/photo/PhotoActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityPhotoBinding;", "Lcom/piaggio/bike/ui/community/MainInterface;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "openCamera", "openPhotoEditor", "openImageViewer", "close", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class PhotoActivity extends Hilt_PhotoActivity<ActivityPhotoBinding> implements MainInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final void start(Context context) {
        INSTANCE.start(context);
    }

    @Override // com.piaggio.bike.ui.community.MainInterface
    public void openCamera() {
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.community.photo.PhotoActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhotoActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityPhotoBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityPhotoBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityPhotoBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityPhotoBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityPhotoBinding.inflate(p0);
        }
    }

    public PhotoActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: PhotoActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/community/photo/PhotoActivity$Companion;", "", "<init>", "()V", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void start(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) PhotoActivity.class));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.community.photo.Hilt_PhotoActivity, com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setSupportActionBar(((ActivityPhotoBinding) getViewBinding()).toolbarLayout.toolbar);
        enableHomeAsUpNavigation(true);
        PhotoActivity photoActivity = this;
        AppBarLayout root = ((ActivityPhotoBinding) getViewBinding()).toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseActivity.spacingWithStatusBar$default(photoActivity, root, false, 2, null);
        FrameLayout mainContainer = ((ActivityPhotoBinding) getViewBinding()).mainContainer;
        Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
        BaseActivity.spacingWithNavigationBar$default(photoActivity, mainContainer, false, 2, null);
        if (savedInstanceState == null) {
            ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, CameraFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, false, 252, null);
        }
    }

    @Override // com.piaggio.bike.ui.community.MainInterface
    public void openPhotoEditor() {
        ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, PhotoEditorFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, true, 124, null);
    }

    @Override // com.piaggio.bike.ui.community.MainInterface
    public void openImageViewer() {
        ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, PhotoViewerFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, true, 124, null);
    }

    @Override // com.piaggio.bike.ui.community.MainInterface
    public void close() {
        finish();
    }
}
