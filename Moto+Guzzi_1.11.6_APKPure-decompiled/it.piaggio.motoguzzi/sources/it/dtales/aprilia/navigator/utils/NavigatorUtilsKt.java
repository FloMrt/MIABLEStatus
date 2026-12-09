package it.dtales.aprilia.navigator.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.timepicker.TimeModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.here.sdk.core.Anchor2D;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.LocalizedText;
import com.here.sdk.core.Location;
import com.here.sdk.mapview.MapImageFactory;
import com.here.sdk.mapview.MapMarker;
import com.here.sdk.routing.Maneuver;
import com.here.sdk.routing.Waypoint;
import it.dtales.aprilia.navigator.R;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: NavigatorUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0003\u001a\u00020\u0004*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0005\u001a\u00020\u0006*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0007\u001a\u00020\u0004*\u0004\u0018\u00010\u0002\u001a\n\u0010\b\u001a\u00020\t*\u00020\n\u001a(\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012\u001a\u001c\u0010\u000b\u001a\u0004\u0018\u00010\f*\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010\u001a\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002¨\u0006\u0019"}, d2 = {"getLatinAddress", "", "Lcom/here/sdk/routing/Maneuver;", "hasNames", "", "getLatinLocale", "Ljava/util/Locale;", "isLatinRoadName", "toWaypoint", "Lcom/here/sdk/routing/Waypoint;", "Lcom/here/sdk/core/Location;", "generateMarker", "Lcom/here/sdk/mapview/MapMarker;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", FirebaseAnalytics.Param.INDEX, "", "lat", "", "lng", "Lcom/here/sdk/core/GeoCoordinates;", "getBitmapFromView", "Landroid/graphics/Bitmap;", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "navigator_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class NavigatorUtilsKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final String getLatinAddress(Maneuver maneuver) {
        T t;
        String str;
        Locale locale;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (maneuver != null) {
            List<LocalizedText> items = maneuver.getRoadTexts().names.items;
            Intrinsics.checkNotNullExpressionValue(items, "items");
            LocalizedText localizedText = (LocalizedText) CollectionsKt.firstOrNull((List) items);
            Object obj = null;
            if (!Intrinsics.areEqual((localizedText == null || (locale = localizedText.locale) == null) ? null : locale.getScript(), "Latn")) {
                List<LocalizedText> items2 = maneuver.getRoadTexts().names.items;
                Intrinsics.checkNotNullExpressionValue(items2, "items");
                for (Object obj2 : items2) {
                    Locale locale2 = ((LocalizedText) obj2).locale;
                    if (Intrinsics.areEqual(locale2 != null ? locale2.getScript() : null, "Latn")) {
                        obj = obj2;
                        break;
                    }
                }
                LocalizedText localizedText2 = (LocalizedText) obj;
                if (localizedText2 == null || (str = localizedText2.text) == null) {
                    t = str;
                    t = (String) objectRef.element;
                }
                t = str;
                objectRef.element = t;
            }
            String str2 = (String) objectRef.element;
            if (str2 != null) {
                return str2;
            }
        }
        return "";
    }

    public static final boolean hasNames(Maneuver maneuver) {
        if (maneuver == null) {
            return false;
        }
        List<LocalizedText> list = maneuver.getRoadTexts().names.items;
        return !(list == null || list.isEmpty());
    }

    public static final Locale getLatinLocale(Maneuver maneuver) {
        Object obj;
        Locale locale;
        Locale locale2;
        String languageTag;
        if (maneuver != null) {
            List<LocalizedText> items = maneuver.getRoadTexts().names.items;
            Intrinsics.checkNotNullExpressionValue(items, "items");
            Iterator<T> it2 = items.iterator();
            while (true) {
                obj = null;
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                LocalizedText localizedText = (LocalizedText) next;
                Locale locale3 = localizedText.locale;
                if (Intrinsics.areEqual(locale3 != null ? locale3.getScript() : null, "Latn") || ((locale2 = localizedText.locale) != null && (languageTag = locale2.toLanguageTag()) != null && StringsKt.contains$default((CharSequence) languageTag, (CharSequence) "-Latn", false, 2, (Object) null))) {
                    obj = next;
                    break;
                }
            }
            LocalizedText localizedText2 = (LocalizedText) obj;
            return (localizedText2 == null || (locale = localizedText2.locale) == null) ? new Locale("en", "US") : locale;
        }
        return new Locale("en", "US");
    }

    public static final boolean isLatinRoadName(Maneuver maneuver) {
        Locale locale;
        String languageTag;
        if (maneuver != null) {
            List<LocalizedText> items = maneuver.getRoadTexts().names.items;
            Intrinsics.checkNotNullExpressionValue(items, "items");
            LocalizedText localizedText = (LocalizedText) CollectionsKt.firstOrNull((List) items);
            if (localizedText != null) {
                Locale locale2 = localizedText.locale;
                return Intrinsics.areEqual(locale2 != null ? locale2.getScript() : null, "Latn") || !((locale = localizedText.locale) == null || (languageTag = locale.toLanguageTag()) == null || !StringsKt.contains$default((CharSequence) languageTag, (CharSequence) "-Latn", false, 2, (Object) null));
            }
        }
        return false;
    }

    public static final Waypoint toWaypoint(Location location) {
        Intrinsics.checkNotNullParameter(location, "<this>");
        Waypoint waypoint = new Waypoint(location.coordinates);
        waypoint.headingInDegrees = location.bearingAccuracyInDegrees;
        return waypoint;
    }

    public static final MapMarker generateMarker(Context context, int i, double d, double d2) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_marker_waypoint, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_order);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i + 1)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        Intrinsics.checkNotNull(viewInflate);
        Bitmap bitmapFromView = getBitmapFromView(viewInflate);
        if (bitmapFromView == null) {
            return null;
        }
        return new MapMarker(new GeoCoordinates(d, d2), MapImageFactory.fromBitmap(bitmapFromView), new Anchor2D(0.5d, 1.0d));
    }

    public static final MapMarker generateMarker(GeoCoordinates geoCoordinates, Context context, int i) {
        Intrinsics.checkNotNullParameter(geoCoordinates, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return generateMarker(context, i, geoCoordinates.latitude, geoCoordinates.longitude);
    }

    private static final Bitmap getBitmapFromView(View view) {
        view.measure(0, 0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        view.layout(0, 0, view.getWidth(), view.getHeight());
        view.draw(canvas);
        return bitmapCreateBitmap;
    }
}
