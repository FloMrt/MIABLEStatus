package com.here.sdk.mapview;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.here.sdk.core.errors.InstantiationErrorException;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class MapImageFactory {
    static MapImage makeMapImage(String str) throws MapImage.InstantiationException {
        return null;
    }

    private MapImageFactory() {
        throw new IllegalStateException("Utility class");
    }

    static MapImage makeMapImage(byte[] bArr) throws MapImage.InstantiationException {
        return new MapImage(bArr);
    }

    static MapImage makeMapImage(byte[] bArr, int i, int i2) throws MapImage.InstantiationException {
        return new MapImage(bArr, i, i2);
    }

    static MapImage makeMapImage(Resources resources, int i) throws MapImage.InstantiationException {
        return fromBitmap(BitmapFactory.decodeResource(resources, i));
    }

    static MapImage makeMapImage(Bitmap bitmap) {
        return fromBitmap(bitmap);
    }

    public static MapImage fromResource(Resources resources, int i) {
        return fromBitmap(BitmapFactory.decodeResource(resources, i));
    }

    public static MapImage fromFile(String str, int i, int i2) throws InstantiationErrorException {
        return new MapImage(str, i, i2);
    }

    public static MapImage fromBitmap(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream)) {
            try {
                return new MapImage(byteArrayOutputStream.toByteArray());
            } catch (MapImage.InstantiationException unused) {
            }
        }
        return null;
    }
}
