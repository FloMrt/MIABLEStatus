package com.piaggio.bike.ui.community.photo.camera;

import android.graphics.Bitmap;
import com.otaliastudios.cameraview.BitmapCallback;
import com.otaliastudios.cameraview.CameraListener;
import com.otaliastudios.cameraview.PictureResult;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/piaggio/bike/ui/community/photo/camera/CameraFragment$capturePhotoListener$1", "Lcom/otaliastudios/cameraview/CameraListener;", "onPictureTaken", "", "result", "Lcom/otaliastudios/cameraview/PictureResult;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CameraFragment$capturePhotoListener$1 extends CameraListener {
    final /* synthetic */ CameraFragment this$0;

    CameraFragment$capturePhotoListener$1(CameraFragment cameraFragment) {
        this.this$0 = cameraFragment;
    }

    @Override // com.otaliastudios.cameraview.CameraListener
    public void onPictureTaken(PictureResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        super.onPictureTaken(result);
        final CameraFragment cameraFragment = this.this$0;
        result.toBitmap(new BitmapCallback() { // from class: com.piaggio.bike.ui.community.photo.camera.CameraFragment$capturePhotoListener$1$$ExternalSyntheticLambda0
            @Override // com.otaliastudios.cameraview.BitmapCallback
            public final void onBitmapReady(Bitmap bitmap) {
                CameraFragment$capturePhotoListener$1.onPictureTaken$lambda$0(cameraFragment, bitmap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPictureTaken$lambda$0(CameraFragment cameraFragment, Bitmap bitmap) {
        if (bitmap != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            CameraPresenter cameraPresenter = cameraFragment.presenter;
            if (cameraPresenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                cameraPresenter = null;
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            cameraPresenter.onPhotoTaken(byteArray);
        }
    }
}
