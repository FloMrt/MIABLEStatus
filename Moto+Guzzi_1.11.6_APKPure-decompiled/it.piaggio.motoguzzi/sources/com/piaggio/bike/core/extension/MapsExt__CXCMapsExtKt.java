package com.piaggio.bike.core.extension;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import com.piaggio.bike.R;
import com.piaggio.bike.databinding.ItemCxcDebugWpSectionBinding;
import com.piaggio.bike.databinding.ItemCxcWpSectionBinding;
import com.piaggio.bike.databinding.ItemCxcWpStartBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: CXCMapsExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u001a3\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0002\u0010\f\u001a\n\u0010\r\u001a\u00020\u0001*\u00020\u0002¨\u0006\u000e"}, d2 = {"createCXCTextMarkerIcon", "Landroid/graphics/Bitmap;", "Landroid/content/Context;", "text", "", "selected", "", "createCXCDebugMarkerIcon", "heading", "", "headingToNorth", "isIntermediate", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Double;DZ)Landroid/graphics/Bitmap;", "createCXCFlagMarkerIcon", "app_motoguzziRelease"}, k = 5, mv = {2, 3, 0}, xi = 48, xs = "com/piaggio/bike/core/extension/MapsExt")
public final /* synthetic */ class MapsExt__CXCMapsExtKt {
    public static /* synthetic */ Bitmap createCXCTextMarkerIcon$default(Context context, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return MapsExt.createCXCTextMarkerIcon(context, str, z);
    }

    public static final Bitmap createCXCTextMarkerIcon(Context context, String text, boolean z) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        ItemCxcWpSectionBinding itemCxcWpSectionBindingInflate = ItemCxcWpSectionBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(itemCxcWpSectionBindingInflate, "inflate(...)");
        itemCxcWpSectionBindingInflate.tvName.setText(text);
        if (z) {
            itemCxcWpSectionBindingInflate.getRoot().setBackgroundResource(R.drawable.view_cxc_wp_selected);
        } else {
            itemCxcWpSectionBindingInflate.getRoot().setBackgroundResource(R.drawable.view_cxc_wp);
        }
        itemCxcWpSectionBindingInflate.getRoot().measure(0, 0);
        itemCxcWpSectionBindingInflate.getRoot().layout(0, 0, itemCxcWpSectionBindingInflate.getRoot().getMeasuredWidth(), itemCxcWpSectionBindingInflate.getRoot().getMeasuredHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(itemCxcWpSectionBindingInflate.getRoot().getMeasuredWidth(), itemCxcWpSectionBindingInflate.getRoot().getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        itemCxcWpSectionBindingInflate.getRoot().draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public static /* synthetic */ Bitmap createCXCDebugMarkerIcon$default(Context context, String str, Double d, double d2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return MapsExt.createCXCDebugMarkerIcon(context, str, d, d2, z);
    }

    public static final Bitmap createCXCDebugMarkerIcon(Context context, String text, Double d, double d2, boolean z) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        ItemCxcDebugWpSectionBinding itemCxcDebugWpSectionBindingInflate = ItemCxcDebugWpSectionBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(itemCxcDebugWpSectionBindingInflate, "inflate(...)");
        itemCxcDebugWpSectionBindingInflate.tvName.setText(text);
        if (d != null) {
            itemCxcDebugWpSectionBindingInflate.ivArrow.setRotation((float) ((d.doubleValue() - d2) - ((double) 90)));
        }
        if (z) {
            itemCxcDebugWpSectionBindingInflate.getRoot().setBackgroundResource(R.drawable.view_cxc_debug_intermediate_wp);
        } else {
            itemCxcDebugWpSectionBindingInflate.getRoot().setBackgroundResource(R.drawable.view_cxc_debug_wp);
        }
        itemCxcDebugWpSectionBindingInflate.getRoot().measure(0, 0);
        itemCxcDebugWpSectionBindingInflate.getRoot().layout(0, 0, itemCxcDebugWpSectionBindingInflate.getRoot().getMeasuredWidth(), itemCxcDebugWpSectionBindingInflate.getRoot().getMeasuredHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(itemCxcDebugWpSectionBindingInflate.getRoot().getMeasuredWidth(), itemCxcDebugWpSectionBindingInflate.getRoot().getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        itemCxcDebugWpSectionBindingInflate.getRoot().draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public static final Bitmap createCXCFlagMarkerIcon(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        ItemCxcWpStartBinding itemCxcWpStartBindingInflate = ItemCxcWpStartBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(itemCxcWpStartBindingInflate, "inflate(...)");
        itemCxcWpStartBindingInflate.getRoot().measure(0, 0);
        itemCxcWpStartBindingInflate.getRoot().layout(0, 0, itemCxcWpStartBindingInflate.getRoot().getMeasuredWidth(), itemCxcWpStartBindingInflate.getRoot().getMeasuredHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(itemCxcWpStartBindingInflate.getRoot().getMeasuredWidth(), itemCxcWpStartBindingInflate.getRoot().getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        itemCxcWpStartBindingInflate.getRoot().draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }
}
