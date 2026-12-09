package com.piaggio.bike.ui.community.photo.camera;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.appdoit.utils.file.XRFileUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.share.internal.ShareInternalUtility;
import com.piaggio.bike.ui.community.PhotoUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraPresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/community/photo/camera/CameraPresenter;", "", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/community/photo/camera/CameraFragment;", "<init>", "(Lcom/piaggio/bike/ui/community/photo/camera/CameraFragment;)V", ShareInternalUtility.STAGING_PARAM, "Ljava/io/File;", "onPhotoTaken", "", "jpeg", "", "onPhotoSelected", "uri", "Landroid/net/Uri;", "onPhotoCropped", "hasError", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CameraPresenter {
    private final File file;
    private final CameraFragment view;

    public CameraPresenter(CameraFragment view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        PhotoUtils photoUtils = PhotoUtils.INSTANCE;
        Context contextRequireContext = view.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.file = photoUtils.getPhotoTempFile(contextRequireContext);
    }

    public final void onPhotoTaken(byte[] jpeg) {
        Intrinsics.checkNotNullParameter(jpeg, "jpeg");
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(BitmapFactory.decodeByteArray(jpeg, 0, jpeg.length), 1600, 1600, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 90, byteArrayOutputStream);
        try {
            XRFileUtils.INSTANCE.writeOutputStreamToFile(byteArrayOutputStream, this.file);
            this.view.openEditor$app_motoguzziRelease();
        } catch (IOException e) {
            e.printStackTrace();
            this.view.showSaveError$app_motoguzziRelease();
        }
    }

    public final void onPhotoSelected(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        CameraFragment cameraFragment = this.view;
        Uri uriFromFile = Uri.fromFile(this.file);
        Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
        cameraFragment.openCrop$app_motoguzziRelease(uri, uriFromFile);
    }

    public final void onPhotoCropped(boolean hasError) {
        if (!hasError) {
            this.view.openEditor$app_motoguzziRelease();
        } else {
            this.view.showSaveError$app_motoguzziRelease();
        }
    }
}
