package com.piaggio.bike.ui.community.photo.viewer;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.piaggio.bike.ui.community.PhotoUtils;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import timber.log.Timber;

/* JADX INFO: compiled from: PhotoViewerPresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\tJ\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/community/photo/viewer/PhotoViewerPresenter;", "", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/community/photo/viewer/PhotoViewerFragment;", "<init>", "(Lcom/piaggio/bike/ui/community/photo/viewer/PhotoViewerFragment;)V", "edited", "Ljava/io/File;", "start", "", "onSave", "onSaveToGallery", "saveToGallery", "photoFile", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoViewerPresenter {
    private final File edited;
    private final PhotoViewerFragment view;

    public PhotoViewerPresenter(PhotoViewerFragment view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        PhotoUtils photoUtils = PhotoUtils.INSTANCE;
        Context contextRequireContext = view.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.edited = photoUtils.getEditorTempFile(contextRequireContext);
    }

    public final void start() {
        this.view.showImage$app_motoguzziRelease(this.edited);
    }

    public final void onSave() {
        PhotoUtils photoUtils = PhotoUtils.INSTANCE;
        Context contextRequireContext = this.view.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        try {
            FilesKt.copyTo$default(this.edited, photoUtils.getNewImageFile(contextRequireContext, String.valueOf(System.currentTimeMillis())), true, 0, 4, null);
            this.view.showSaveSuccess$app_motoguzziRelease();
            this.view.close$app_motoguzziRelease();
        } catch (IOException unused) {
            this.view.showImageSaveError$app_motoguzziRelease();
        }
    }

    public final void onSaveToGallery() {
        try {
            PhotoUtils photoUtils = PhotoUtils.INSTANCE;
            Context contextRequireContext = this.view.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            File newImageFile = photoUtils.getNewImageFile(contextRequireContext, String.valueOf(System.currentTimeMillis()));
            FilesKt.copyTo$default(this.edited, newImageFile, true, 0, 4, null);
            saveToGallery(newImageFile);
            PhotoUtils photoUtils2 = PhotoUtils.INSTANCE;
            Context contextRequireContext2 = this.view.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            photoUtils2.scanFile(contextRequireContext2, newImageFile);
            newImageFile.deleteOnExit();
            this.view.showSaveSuccess$app_motoguzziRelease();
            this.view.close$app_motoguzziRelease();
        } catch (IOException e) {
            e.printStackTrace();
            this.view.showImageSaveError$app_motoguzziRelease();
        }
    }

    private final void saveToGallery(File photoFile) {
        Uri uri;
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", photoFile.getName());
        contentValues.put("mime_type", "image/*");
        if (Intrinsics.areEqual(Environment.getExternalStorageState(), "mounted")) {
            uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            Intrinsics.checkNotNull(uri);
        } else {
            uri = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
            Intrinsics.checkNotNull(uri);
        }
        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES);
        contentValues.put("is_pending", (Integer) 1);
        Uri uriInsert = this.view.requireContext().getContentResolver().insert(uri, contentValues);
        if (uriInsert != null) {
            try {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(photoFile.getAbsolutePath());
                OutputStream outputStreamOpenOutputStream = this.view.requireContext().getContentResolver().openOutputStream(uriInsert);
                if (outputStreamOpenOutputStream != null) {
                    OutputStream outputStream = outputStreamOpenOutputStream;
                    try {
                        bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 100, outputStream);
                        contentValues.clear();
                        contentValues.put("is_pending", (Integer) 0);
                        Integer.valueOf(this.view.requireContext().getContentResolver().update(uriInsert, contentValues, null, null));
                        CloseableKt.closeFinally(outputStream, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(outputStream, th);
                            throw th2;
                        }
                    }
                }
            } catch (Exception e) {
                this.view.requireContext().getContentResolver().delete(uriInsert, null, null);
                Timber.INSTANCE.e(e);
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
