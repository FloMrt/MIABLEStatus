package com.piaggio.bike.ui.community;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.facebook.internal.security.CertificateUtil;
import com.facebook.share.internal.ShareInternalUtility;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: PhotoUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011J\u0019\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0005J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0006\u001a\u00020\u0007J\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/piaggio/bike/ui/community/PhotoUtils;", "", "<init>", "()V", "getMainDir", "Ljava/io/File;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "vespaPublicFile", "getVespaPublicFile", "()Ljava/io/File;", "publicFolder", "getPublicFolder", "getPhotoTempFile", "getEditorTempFile", "getNewImageFile", "name", "", "getFeedImages", "", "(Landroid/content/Context;)[Ljava/io/File;", "scanFile", "", ShareInternalUtility.STAGING_PARAM, "getStickers", "", "Landroid/graphics/drawable/Drawable;", "getFrames", "getFeedImagesDir", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoUtils {
    public static final PhotoUtils INSTANCE = new PhotoUtils();

    private PhotoUtils() {
    }

    public final File getMainDir(Context context) {
        File externalFilesDir;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 33 || (externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)) == null) {
            externalFilesDir = context.getFilesDir();
        }
        externalFilesDir.mkdirs();
        Intrinsics.checkNotNull(externalFilesDir);
        return externalFilesDir;
    }

    public final File getVespaPublicFile() {
        return new File(getPublicFolder(), "Vespa_" + System.currentTimeMillis() + ".jpg");
    }

    public final File getVespaPublicFile(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(getMainDir(context), "Vespa_" + System.currentTimeMillis() + ".jpg");
    }

    private final File getPublicFolder() {
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Vespa");
        file.mkdirs();
        return file;
    }

    public final File getPhotoTempFile(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(getMainDir(context), "temp");
        file.mkdirs();
        return new File(file, "temp.jpg");
    }

    public final File getEditorTempFile(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = new File(getMainDir(context), "temp");
        file.mkdirs();
        return new File(file, "temp_edited.jpg");
    }

    public final File getNewImageFile(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        File feedImagesDir = getFeedImagesDir(context);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("img_%s.png", Arrays.copyOf(new Object[]{name}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return new File(feedImagesDir, str);
    }

    public final File[] getFeedImages(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File[] fileArrListFiles = getFeedImagesDir(context).listFiles();
        Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles(...)");
        return fileArrListFiles;
    }

    public final void scanFile(Context context, File file) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        MediaScannerConnection.scanFile(context, new String[]{file.toString()}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: com.piaggio.bike.ui.community.PhotoUtils$$ExternalSyntheticLambda0
            @Override // android.media.MediaScannerConnection.OnScanCompletedListener
            public final void onScanCompleted(String str, Uri uri) {
                PhotoUtils.scanFile$lambda$0(str, uri);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scanFile$lambda$0(String str, Uri uri) {
        Log.i("ExternalStorage", "Scanned " + str + CertificateUtil.DELIMITER);
        StringBuilder sb = new StringBuilder("-> uri=");
        sb.append(uri);
        Log.i("ExternalStorage", sb.toString());
    }

    public final List<Drawable> getStickers(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        int i = 1;
        do {
            int identifier = context.getResources().getIdentifier("sticker_" + i, "drawable", context.getPackageName());
            if (identifier != 0) {
                Drawable drawable = ContextCompat.getDrawable(context, identifier);
                if (drawable != null) {
                    arrayList.add(drawable);
                }
                i++;
            } else {
                i = -1;
            }
        } while (i != -1);
        return arrayList;
    }

    public final List<Drawable> getFrames(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        int i = 1;
        do {
            int identifier = context.getResources().getIdentifier("frame" + i, "drawable", context.getPackageName());
            if (identifier != 0) {
                Drawable drawable = ContextCompat.getDrawable(context, identifier);
                if (drawable != null) {
                    arrayList.add(drawable);
                }
                i++;
            } else {
                i = -1;
            }
        } while (i != -1);
        return arrayList;
    }

    private final File getFeedImagesDir(Context context) {
        File file = new File(getMainDir(context), "feedImages");
        file.mkdirs();
        return file;
    }
}
