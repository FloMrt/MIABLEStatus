package it.dtales.aprilia.navigator.constant;

import com.here.sdk.core.Color;
import com.here.sdk.core.LanguageCode;
import it.dtales.aprilia.navigator.LanguageCodeConverter;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapConstant.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0016"}, d2 = {"Lit/dtales/aprilia/navigator/constant/MapConstant;", "", "<init>", "()V", "CAMERA_DISTANCE_IN_METERS", "", "ROUTE_WIDTH_IN_PIXELS", "MAX_ALTERNATIVE_ROUTE_NUMBER", "", "ROUTE_PICKING_RADIUS_IN_PIXEL", "POLYLINE_METADATA_INTEGER_KEY", "", "POLYLINE_METADATA_STRING_KEY", "PRIMARY_ROUTE_NAME", "primaryRouteColor", "Lcom/here/sdk/core/Color;", "getPrimaryRouteColor", "()Lcom/here/sdk/core/Color;", "secondaryRouteColor", "getSecondaryRouteColor", "getMapLanguageCode", "Lcom/here/sdk/core/LanguageCode;", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapConstant {
    public static final double CAMERA_DISTANCE_IN_METERS = 10000.0d;
    public static final MapConstant INSTANCE = new MapConstant();
    public static final int MAX_ALTERNATIVE_ROUTE_NUMBER = 3;
    public static final String POLYLINE_METADATA_INTEGER_KEY = "line_metadata_integer_key";
    public static final String POLYLINE_METADATA_STRING_KEY = "line_metadata_string_key";
    public static final String PRIMARY_ROUTE_NAME = "primary";
    public static final double ROUTE_PICKING_RADIUS_IN_PIXEL = 30.0d;
    public static final double ROUTE_WIDTH_IN_PIXELS = 10.0d;
    private static final Color primaryRouteColor;
    private static final Color secondaryRouteColor;

    private MapConstant() {
    }

    static {
        Color colorValueOf = Color.valueOf(-16776961);
        Intrinsics.checkNotNullExpressionValue(colorValueOf, "valueOf(...)");
        primaryRouteColor = colorValueOf;
        Color colorValueOf2 = Color.valueOf(0.3f, 0.784f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(colorValueOf2, "valueOf(...)");
        secondaryRouteColor = colorValueOf2;
    }

    public final Color getPrimaryRouteColor() {
        return primaryRouteColor;
    }

    public final Color getSecondaryRouteColor() {
        return secondaryRouteColor;
    }

    public final LanguageCode getMapLanguageCode() {
        LanguageCodeConverter languageCodeConverter = LanguageCodeConverter.INSTANCE;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        return languageCodeConverter.getLanguageCode(locale);
    }
}
