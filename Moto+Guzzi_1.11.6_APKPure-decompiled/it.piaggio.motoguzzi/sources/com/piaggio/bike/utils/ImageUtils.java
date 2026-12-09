package com.piaggio.bike.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.signature.ObjectKey;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.AnalyticsEvents;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: ImageUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tJ \u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tJ*\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J*\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\"\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\n\u001a\u0004\u0018\u00010\tJ\"\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00152\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u001a\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011J\u000e\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0011J\u000e\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000eJ$\u0010\u001b\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0001\u0010\u001e\u001a\u00020\u001f2\b\b\u0001\u0010 \u001a\u00020\u001fJ \u0010!\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020$H\u0002J \u0010!\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$H\u0002¨\u0006%"}, d2 = {"Lcom/piaggio/bike/utils/ImageUtils;", "", "<init>", "()V", "setImageWithCrop", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "path", "", "signature", "setImageOriginal", "setAvatar", "errorDrawable", "Landroid/graphics/drawable/Drawable;", "Landroid/net/Uri;", "setImageFromFile", "Landroid/widget/ImageView;", AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, "Ljava/io/File;", "setImageFromBitmap", "Landroid/graphics/Bitmap;", "setImageFromDrawable", "drawable", "imageView", "getBitmapFromImageview", "drawableToBitmap", "getBitmapFromVector", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "vectorResourceId", "", "tintColor", "applyGlide", "source", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lcom/bumptech/glide/request/RequestOptions;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ImageUtils {
    public static final ImageUtils INSTANCE = new ImageUtils();

    private ImageUtils() {
    }

    public final void setImageWithCrop(View view, String path, String signature) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(path, "path");
        RequestOptions requestOptionsCenterCrop = new RequestOptions().centerCrop();
        Intrinsics.checkNotNullExpressionValue(requestOptionsCenterCrop, "centerCrop(...)");
        RequestOptions requestOptions = requestOptionsCenterCrop;
        if (signature != null) {
            requestOptions.signature(new ObjectKey(signature));
        }
        applyGlide(view, path, requestOptions);
    }

    public final void setImageOriginal(View view, String path, String signature) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(path, "path");
        RequestOptions requestOptions = new RequestOptions();
        if (signature != null) {
            requestOptions.signature(new ObjectKey(signature));
        }
        applyGlide(view, path, requestOptions);
    }

    private final void setAvatar(View view, String path, String signature, Drawable errorDrawable) {
        RequestOptions requestOptionsCircleCrop = new RequestOptions().placeholder(errorDrawable).error(errorDrawable).circleCrop();
        Intrinsics.checkNotNullExpressionValue(requestOptionsCircleCrop, "circleCrop(...)");
        RequestOptions requestOptions = requestOptionsCircleCrop;
        if (signature != null) {
            requestOptions.signature(new ObjectKey(signature));
        }
        applyGlide(view, path, requestOptions);
    }

    public final void setAvatar(View view, Uri path, String signature, Drawable errorDrawable) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(path, "path");
        RequestOptions requestOptionsCircleCrop = new RequestOptions().placeholder(errorDrawable).error(errorDrawable).circleCrop();
        Intrinsics.checkNotNullExpressionValue(requestOptionsCircleCrop, "circleCrop(...)");
        RequestOptions requestOptions = requestOptionsCircleCrop;
        if (signature != null) {
            requestOptions.signature(new ObjectKey(signature));
        }
        applyGlide(view, path, requestOptions);
    }

    public final void setImageFromFile(ImageView view, File photo, String signature) {
        Intrinsics.checkNotNullParameter(view, "view");
        RequestBuilder<Drawable> requestBuilderLoad = Glide.with(view.getContext()).load(photo);
        RequestOptions requestOptions = new RequestOptions();
        Intrinsics.checkNotNull(signature);
        requestBuilderLoad.apply((BaseRequestOptions<?>) requestOptions.signature(new ObjectKey(signature))).into(view);
    }

    public final void setImageFromBitmap(ImageView view, Bitmap photo, String signature) {
        Intrinsics.checkNotNullParameter(view, "view");
        RequestBuilder<Drawable> requestBuilderLoad = Glide.with(view.getContext()).load(photo);
        RequestOptions requestOptions = new RequestOptions();
        Intrinsics.checkNotNull(signature);
        requestBuilderLoad.apply((BaseRequestOptions<?>) requestOptions.signature(new ObjectKey(signature))).into(view);
    }

    public final void setImageFromDrawable(Drawable drawable, ImageView imageView) {
        Intrinsics.checkNotNull(imageView);
        Glide.with(imageView).load(drawable).apply((BaseRequestOptions<?>) new RequestOptions().centerInside().override(200, 200)).into(imageView);
    }

    public final Bitmap getBitmapFromImageview(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Drawable drawable = imageView.getDrawable();
        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        Intrinsics.checkNotNullExpressionValue(bitmap, "getBitmap(...)");
        return bitmap;
    }

    public final Bitmap drawableToBitmap(Drawable drawable) {
        Bitmap bitmapCreateBitmap;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                Bitmap bitmap = bitmapDrawable.getBitmap();
                Intrinsics.checkNotNullExpressionValue(bitmap, "getBitmap(...)");
                return bitmap;
            }
        }
        if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNull(bitmapCreateBitmap);
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNull(bitmapCreateBitmap);
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final Bitmap getBitmapFromVector(Context context, int vectorResourceId, int tintColor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), vectorResourceId, null);
        if (drawable == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        if (tintColor != -1) {
            DrawableCompat.setTint(drawable, tintColor);
        }
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private final void applyGlide(final View view, String source, RequestOptions options) {
        if (view instanceof ImageView) {
            Intrinsics.checkNotNull(Glide.with(view.getContext()).load(source).apply((BaseRequestOptions<?>) options).into((ImageView) view));
        } else {
            Intrinsics.checkNotNull(Glide.with(view.getContext()).load(source).apply((BaseRequestOptions<?>) options).into(new CustomTarget<Drawable>() { // from class: com.piaggio.bike.utils.ImageUtils.applyGlide.1
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(Drawable placeholder) {
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
                }

                public void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    view.setBackground(resource);
                }
            }));
        }
    }

    private final void applyGlide(final View view, Uri source, RequestOptions options) {
        if (view instanceof ImageView) {
            Intrinsics.checkNotNull(Glide.with(view.getContext()).load(source).apply((BaseRequestOptions<?>) options).into((ImageView) view));
        } else {
            Intrinsics.checkNotNull(Glide.with(view.getContext()).load(source).apply((BaseRequestOptions<?>) options).into(new CustomTarget<Drawable>() { // from class: com.piaggio.bike.utils.ImageUtils.applyGlide.2
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(Drawable placeholder) {
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
                }

                public void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    view.setBackground(resource);
                }
            }));
        }
    }
}
