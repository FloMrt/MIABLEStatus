package com.appdoit.utils.imagepicker;

import android.content.Intent;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: compiled from: ImagePickerContract.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u001a\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\"\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/appdoit/utils/imagepicker/ImagePickerContract;", "", "imageFile", "Ljava/io/File;", "getImageFile", "()Ljava/io/File;", "choosePicture", "", "includeCamera", "", "handlePermission", "requestCode", "", "grantResults", "", "handleActivityResult", "resultCode", "data", "Landroid/content/Intent;", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ImagePickerContract {
    void choosePicture(boolean includeCamera);

    File getImageFile();

    void handleActivityResult(int resultCode, int requestCode, Intent data);

    void handlePermission(int requestCode, int[] grantResults);
}
