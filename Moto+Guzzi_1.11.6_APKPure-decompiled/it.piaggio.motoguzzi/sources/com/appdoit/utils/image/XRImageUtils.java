package com.appdoit.utils.image;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.share.internal.ShareInternalUtility;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: XRImageUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J \u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0002J&\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tJ(\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0002J\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\tJ\u0018\u0010 \u001a\u0004\u0018\u00010\u000f2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\tJ&\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\tJ3\u0010)\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010+J\u0010\u0010,\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010\u000fJ\u0012\u0010-\u001a\u0004\u0018\u00010\u000f2\b\u0010.\u001a\u0004\u0018\u00010\u0005J\u0016\u0010/\u001a\u0002002\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000fJ&\u00101\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u00065"}, d2 = {"Lcom/appdoit/utils/image/XRImageUtils;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "getImageOrientation", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "rotateImage", "Landroid/graphics/Bitmap;", "sourceBitmap", "angle", "", "calculateInSampleSize", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Landroid/graphics/BitmapFactory$Options;", "reqWidth", "reqHeight", "decodeSampledBitmapFromResource", "res", "Landroid/content/res/Resources;", "resId", "decodeSampledBitmapFromUri", "decodeSampledBitmapFromFile", ShareInternalUtility.STAGING_PARAM, "Ljava/io/File;", "decodeSampledBitmapFromPath", "filePath", "saveBitmapToFile", "", "bitmap", "outFile", "format", "Landroid/graphics/Bitmap$CompressFormat;", "quality", "createBitmapFromUri", "imageUri", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/Integer;Ljava/lang/Integer;)Landroid/graphics/Bitmap;", "encodeBitmapToBase64", "decodeBase64ToBitmap", "data", "createRoundedDrawable", "Landroid/graphics/drawable/Drawable;", "blur", "image", "bitmapScale", "blurRadius", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class XRImageUtils {
    public static final XRImageUtils INSTANCE = new XRImageUtils();
    private static final String TAG;

    private XRImageUtils() {
    }

    static {
        Intrinsics.checkNotNullExpressionValue("XRImageUtils", "getSimpleName(...)");
        TAG = "XRImageUtils";
    }

    public final String getTAG() {
        return TAG;
    }

    public final int getImageOrientation(Context context, Uri uri) throws IOException {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        InputStream inputStreamOpenInputStream = null;
        try {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                inputStreamOpenInputStream = contentResolver != null ? contentResolver.openInputStream(uri) : null;
                Intrinsics.checkNotNull(inputStreamOpenInputStream);
                int attributeInt = new ExifInterface(inputStreamOpenInputStream).getAttributeInt(ExifInterface.TAG_ORIENTATION, 0);
                if (attributeInt == 3) {
                    i = 180;
                } else if (attributeInt != 6) {
                    i = attributeInt != 8 ? 0 : 270;
                } else {
                    i = 90;
                }
                Log.d(TAG, "Image orientation angle: " + i);
                inputStreamOpenInputStream.close();
                return i;
            } catch (Exception e) {
                e.printStackTrace();
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                return 0;
            }
        } catch (Throwable th) {
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
            throw th;
        }
    }

    public final Bitmap rotateImage(Bitmap sourceBitmap, float angle) {
        Intrinsics.checkNotNullParameter(sourceBitmap, "sourceBitmap");
        if (angle == 0.0f) {
            return sourceBitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(sourceBitmap, 0, 0, sourceBitmap.getWidth(), sourceBitmap.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        sourceBitmap.recycle();
        return bitmapCreateBitmap;
    }

    private final int calculateInSampleSize(BitmapFactory.Options options, int reqWidth, int reqHeight) {
        int i = options.outHeight;
        int i2 = options.outWidth;
        int i3 = 1;
        if (i > reqHeight || i2 > reqWidth) {
            int i4 = i / 2;
            int i5 = i2 / 2;
            while (i4 / i3 >= reqHeight && i5 / i3 >= reqWidth) {
                i3 *= 2;
            }
        }
        return i3 * 2;
    }

    public final Bitmap decodeSampledBitmapFromResource(Resources res, int resId, int reqWidth, int reqHeight) {
        Intrinsics.checkNotNullParameter(res, "res");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(res, resId, options);
        options.inSampleSize = calculateInSampleSize(options, reqWidth, reqHeight);
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(res, resId, options);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
        return bitmapDecodeResource;
    }

    private final Bitmap decodeSampledBitmapFromUri(Context context, Uri uri, int reqWidth, int reqHeight) throws FileNotFoundException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        Intrinsics.checkNotNull(parcelFileDescriptorOpenFileDescriptor);
        BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), new Rect(-1, -1, -1, -1), options);
        options.inSampleSize = calculateInSampleSize(options, reqWidth, reqHeight);
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), new Rect(-1, -1, -1, -1), options);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeFileDescriptor, "decodeFileDescriptor(...)");
        return bitmapDecodeFileDescriptor;
    }

    public final Bitmap decodeSampledBitmapFromFile(File file, int reqWidth) {
        Intrinsics.checkNotNullParameter(file, "file");
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return decodeSampledBitmapFromPath(absolutePath, reqWidth);
    }

    public final Bitmap decodeSampledBitmapFromPath(String filePath, int reqWidth) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (!new File(filePath).exists()) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(filePath, options);
        String str = TAG;
        Log.d(str, "image in: width: " + options.outWidth + ", height: " + options.outHeight);
        int iRoundToInt = MathKt.roundToInt(((float) options.outHeight) / (((float) options.outWidth) / ((float) reqWidth)));
        Log.d(str, "image req: reqWidth: " + reqWidth + ", reqHeight: " + iRoundToInt);
        options.inSampleSize = calculateInSampleSize(options, reqWidth, iRoundToInt);
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(filePath, options);
        Log.d(str, "image out: width: " + bitmapDecodeFile.getWidth() + ", height: " + bitmapDecodeFile.getHeight());
        return bitmapDecodeFile;
    }

    public final void saveBitmapToFile(Bitmap bitmap, File outFile, Bitmap.CompressFormat format, int quality) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(outFile, "outFile");
        Intrinsics.checkNotNullParameter(format, "format");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(outFile);
            try {
                bitmap.compress(format, quality, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Save bitmap to file fail!", e);
        }
    }

    public static /* synthetic */ Bitmap createBitmapFromUri$default(XRImageUtils xRImageUtils, Context context, Uri uri, Integer num, Integer num2, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            num2 = null;
        }
        return xRImageUtils.createBitmapFromUri(context, uri, num, num2);
    }

    public final Bitmap createBitmapFromUri(Context context, Uri imageUri, Integer reqWidth, Integer reqHeight) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        int imageOrientation = getImageOrientation(context, imageUri);
        if (reqWidth != null && reqHeight != null) {
            bitmap = decodeSampledBitmapFromUri(context, imageUri, reqWidth.intValue(), reqHeight.intValue());
            Log.d(TAG, "decoded bitmap: width " + bitmap.getWidth() + ", height: " + bitmap.getHeight());
        } else {
            bitmap = MediaStore.Images.Media.getBitmap(context.getContentResolver(), imageUri);
            Intrinsics.checkNotNullExpressionValue(bitmap, "getBitmap(...)");
        }
        return rotateImage(bitmap, imageOrientation);
    }

    public final String encodeBitmapToBase64(Bitmap bitmap) {
        if (bitmap == null) {
            return "";
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            Intrinsics.checkNotNull(strEncodeToString);
            return strEncodeToString;
        } catch (Exception e) {
            Log.e(TAG, "Encode Bitmap to Base64 fail!", e);
            return "";
        }
    }

    public final Bitmap decodeBase64ToBitmap(String data) {
        if (TextUtils.isEmpty(data)) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(data, 2);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception e) {
            Log.e(TAG, "Decode Base64 to Bitmap fail!", e);
            return null;
        }
    }

    public final Drawable createRoundedDrawable(Context context, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(context.getResources(), bitmap);
        Intrinsics.checkNotNullExpressionValue(roundedBitmapDrawableCreate, "create(...)");
        roundedBitmapDrawableCreate.setCircular(true);
        return roundedBitmapDrawableCreate;
    }

    public final Bitmap blur(Context context, Bitmap image, float bitmapScale, float blurRadius) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(image, "image");
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(image, MathKt.roundToInt(image.getWidth() * bitmapScale), MathKt.roundToInt(image.getHeight() * bitmapScale), false);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        RenderScript renderScriptCreate = RenderScript.create(context);
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateScaledBitmap);
        Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
        scriptIntrinsicBlurCreate.setRadius(blurRadius);
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
        allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }
}
