package com.piaggio.bike.ui.community.photo.editor;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.share.internal.ShareInternalUtility;
import com.piaggio.bike.ui.community.PhotoUtils;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoEditorPresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\nJ\u0006\u0010\u0012\u001a\u00020\fJ\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/piaggio/bike/ui/community/photo/editor/PhotoEditorPresenter;", "", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/community/photo/editor/PhotoEditorFragment;", "<init>", "(Lcom/piaggio/bike/ui/community/photo/editor/PhotoEditorFragment;)V", ShareInternalUtility.STAGING_PARAM, "Ljava/io/File;", "editedFile", "selectionMode", "Lcom/piaggio/bike/ui/community/photo/editor/PhotoEditorPresenter$PhotoEditorSelectionMode;", "start", "", "onDrawableSelected", "d", "Landroid/graphics/drawable/Drawable;", "setSelectionMode", "mode", "onForward", "onImageSaved", "imagePath", "", "PhotoEditorSelectionMode", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoEditorPresenter {
    private final File editedFile;
    private final File file;
    private PhotoEditorSelectionMode selectionMode;
    private final PhotoEditorFragment view;

    /* JADX INFO: compiled from: PhotoEditorPresenter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/community/photo/editor/PhotoEditorPresenter$PhotoEditorSelectionMode;", "", "<init>", "(Ljava/lang/String;I)V", "MODE_STICKER", "MODE_FRAME", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum PhotoEditorSelectionMode {
        MODE_STICKER,
        MODE_FRAME;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<PhotoEditorSelectionMode> getEntries() {
            return $ENTRIES;
        }
    }

    public PhotoEditorPresenter(PhotoEditorFragment view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        PhotoUtils photoUtils = PhotoUtils.INSTANCE;
        Context contextRequireContext = view.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.file = photoUtils.getPhotoTempFile(contextRequireContext);
        PhotoUtils photoUtils2 = PhotoUtils.INSTANCE;
        Context contextRequireContext2 = view.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        this.editedFile = photoUtils2.getEditorTempFile(contextRequireContext2);
        this.selectionMode = PhotoEditorSelectionMode.MODE_STICKER;
    }

    public final void start() {
        this.view.setupViews$app_motoguzziRelease(this.file);
        setSelectionMode(this.selectionMode);
    }

    public final void onDrawableSelected(Drawable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        if (this.selectionMode == PhotoEditorSelectionMode.MODE_STICKER) {
            this.view.addSticker$app_motoguzziRelease(d);
        } else {
            this.view.changeFrame$app_motoguzziRelease(d, this.file);
        }
    }

    public final void setSelectionMode(PhotoEditorSelectionMode mode) {
        List<Drawable> frames;
        this.selectionMode = mode;
        PhotoEditorFragment photoEditorFragment = this.view;
        if (mode == PhotoEditorSelectionMode.MODE_STICKER) {
            PhotoUtils photoUtils = PhotoUtils.INSTANCE;
            Context contextRequireContext = this.view.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            frames = photoUtils.getStickers(contextRequireContext);
        } else {
            PhotoUtils photoUtils2 = PhotoUtils.INSTANCE;
            Context contextRequireContext2 = this.view.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            frames = photoUtils2.getFrames(contextRequireContext2);
        }
        photoEditorFragment.setList$app_motoguzziRelease(frames);
    }

    public final void onForward() {
        PhotoEditorFragment photoEditorFragment = this.view;
        String absolutePath = this.editedFile.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        photoEditorFragment.savePhoto(absolutePath);
    }

    public final void onImageSaved(String imagePath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        this.view.openImageViewer();
    }
}
