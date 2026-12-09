package it.dtales.aprilia.navigator;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.Key;
import com.facebook.internal.ServerProtocol;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.here.sdk.animation.Easing;
import com.here.sdk.animation.EasingFunction;
import com.here.sdk.core.Angle;
import com.here.sdk.core.GeoBox;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.GeoCoordinatesUpdate;
import com.here.sdk.core.GeoOrientationUpdate;
import com.here.sdk.core.GeoPolyline;
import com.here.sdk.core.LanguageCode;
import com.here.sdk.core.Location;
import com.here.sdk.core.LocationListener;
import com.here.sdk.core.Point2D;
import com.here.sdk.core.Rectangle2D;
import com.here.sdk.core.Size2D;
import com.here.sdk.core.UnitSystem;
import com.here.sdk.core.engine.UsageStats;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.gestures.DoubleTapListener;
import com.here.sdk.gestures.GestureState;
import com.here.sdk.gestures.GestureType;
import com.here.sdk.gestures.PanListener;
import com.here.sdk.gestures.PinchRotateListener;
import com.here.sdk.gestures.TapListener;
import com.here.sdk.gestures.TwoFingerPanListener;
import com.here.sdk.gestures.TwoFingerTapListener;
import com.here.sdk.location.LocationAccuracy;
import com.here.sdk.location.LocationEngine;
import com.here.sdk.location.LocationEngineStatus;
import com.here.sdk.location.LocationFeature;
import com.here.sdk.location.LocationStatusListener;
import com.here.sdk.mapview.LineCap;
import com.here.sdk.mapview.LocationIndicator;
import com.here.sdk.mapview.MapCameraAnimation;
import com.here.sdk.mapview.MapCameraAnimationFactory;
import com.here.sdk.mapview.MapCameraUpdate;
import com.here.sdk.mapview.MapCameraUpdateFactory;
import com.here.sdk.mapview.MapError;
import com.here.sdk.mapview.MapFeatures;
import com.here.sdk.mapview.MapMarker;
import com.here.sdk.mapview.MapMeasure;
import com.here.sdk.mapview.MapMeasureDependentRenderSize;
import com.here.sdk.mapview.MapPickResult;
import com.here.sdk.mapview.MapPolyline;
import com.here.sdk.mapview.MapScene;
import com.here.sdk.mapview.MapScheme;
import com.here.sdk.mapview.MapView;
import com.here.sdk.mapview.MapViewBase;
import com.here.sdk.mapview.PickMapItemsResult;
import com.here.sdk.mapview.RenderSize;
import com.here.sdk.navigation.NavigableLocation;
import com.here.sdk.routing.CalculateRouteCallback;
import com.here.sdk.routing.CarOptions;
import com.here.sdk.routing.Maneuver;
import com.here.sdk.routing.ManeuverAction;
import com.here.sdk.routing.Route;
import com.here.sdk.routing.RoutePlace;
import com.here.sdk.routing.RoutingError;
import com.here.sdk.routing.Section;
import com.here.sdk.routing.Span;
import com.here.sdk.routing.Waypoint;
import com.here.sdk.search.Place;
import com.here.time.Duration;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import it.dtales.aprilia.navigator.constant.MapConstant;
import it.dtales.aprilia.navigator.navigation.HEREPositioningSimulator;
import it.dtales.aprilia.navigator.navigation.TurnByTurnManager;
import it.dtales.aprilia.navigator.places.SearchPlaceManager;
import it.dtales.aprilia.navigator.places.model.SavedRoute;
import it.dtales.aprilia.navigator.places.model.SearchResult;
import it.dtales.aprilia.navigator.preferences.PersistentPreferences;
import it.dtales.aprilia.navigator.routing.RoutingManager;
import it.dtales.aprilia.navigator.utils.NavigatorUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: NavigatorMap.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000à\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u009d\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0004\u009c\u0002\u009d\u0002B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010¤\u0001\u001a\u00030¥\u0001H\u0002J\u0007\u0010¦\u0001\u001a\u00020\u0011J\u0011\u0010§\u0001\u001a\u00030¥\u00012\u0007\u0010¨\u0001\u001a\u00020\u0011J\u0010\u0010©\u0001\u001a\u000b\u0012\u0005\u0012\u00030ª\u0001\u0018\u00010WJ\u0016\u0010«\u0001\u001a\u00030¥\u00012\n\u0010¬\u0001\u001a\u0005\u0018\u00010\u00ad\u0001H\u0016J\n\u0010®\u0001\u001a\u00030¥\u0001H\u0016J\u0013\u0010¯\u0001\u001a\u00030¥\u00012\u0007\u0010°\u0001\u001a\u00020:H\u0016J\u0014\u0010±\u0001\u001a\u00030¥\u00012\b\u0010²\u0001\u001a\u00030³\u0001H\u0016J\u001a\u0010´\u0001\u001a\u00030¥\u00012\u000e\u0010µ\u0001\u001a\t\u0012\u0005\u0012\u00030¶\u00010WH\u0016J(\u0010·\u0001\u001a\u00030¥\u00012\n\u0010¸\u0001\u001a\u0005\u0018\u00010¹\u00012\u0010\u0010º\u0001\u001a\u000b\u0012\u0004\u0012\u00020_\u0018\u00010\u009e\u0001H\u0016J\u0019\u0010»\u0001\u001a\u00030¥\u00012\u0007\u0010¼\u0001\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010½\u0001\u001a\u00030¥\u0001J\b\u0010¾\u0001\u001a\u00030¥\u0001J\u0012\u0010¿\u0001\u001a\u00030¥\u00012\b\u0010\u008b\u0001\u001a\u00030\u008c\u0001J\u001b\u0010À\u0001\u001a\u00030¥\u00012\u0006\u0010\n\u001a\u00020\u000b2\t\b\u0002\u0010Á\u0001\u001a\u00020\u0011J\b\u0010Â\u0001\u001a\u00030¥\u0001J\u0011\u0010Ã\u0001\u001a\u00030¥\u00012\u0007\u0010Ä\u0001\u001a\u00020\tJ*\u0010Å\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ª\u00010Ç\u00010Æ\u00012\b\u0010È\u0001\u001a\u00030É\u00012\b\u0010Ê\u0001\u001a\u00030É\u0001J\u0016\u0010Ë\u0001\u001a\u00020\u00112\r\u0010Ì\u0001\u001a\b\u0012\u0004\u0012\u00020H0WJ8\u0010Í\u0001\u001a\u0005\u0018\u00010¹\u00012\u0007\u0010Î\u0001\u001a\u00020:2\r\u0010Ï\u0001\u001a\b\u0012\u0004\u0012\u00020:0W2\u000b\b\u0002\u0010Ð\u0001\u001a\u0004\u0018\u00010HH\u0086@¢\u0006\u0003\u0010Ñ\u0001J\n\u0010Ò\u0001\u001a\u00030¥\u0001H\u0002J\n\u0010Ó\u0001\u001a\u00030¥\u0001H\u0002J\b\u0010Ô\u0001\u001a\u00030¥\u0001J\b\u0010Õ\u0001\u001a\u00030¥\u0001J)\u0010Ö\u0001\u001a\u00030¥\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0017\u0010Ï\u0001\u001a\u0012\u0012\u0004\u0012\u00020H0Gj\b\u0012\u0004\u0012\u00020H`IJ\u001f\u0010×\u0001\u001a\u0012\u0012\u0004\u0012\u00020>0Gj\b\u0012\u0004\u0012\u00020>`I2\u0006\u0010\n\u001a\u00020\u000bJ\u001f\u0010Ø\u0001\u001a\u0012\u0012\u0004\u0012\u00020>0Gj\b\u0012\u0004\u0012\u00020>`I2\u0006\u0010\n\u001a\u00020\u000bJ\u0011\u0010Ù\u0001\u001a\u0004\u0018\u00010>2\u0006\u0010\n\u001a\u00020\u000bJ\u0019\u0010Ú\u0001\u001a\u00030¥\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0007\u0010Ï\u0001\u001a\u00020>J\u0019\u0010Û\u0001\u001a\u00030¥\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0007\u0010Ï\u0001\u001a\u00020>J\u001f\u0010Ü\u0001\u001a\u00030¥\u00012\u0006\u0010\n\u001a\u00020\u000b2\r\u0010Ï\u0001\u001a\b\u0012\u0004\u0012\u00020H0WJ\u0010\u0010Ý\u0001\u001a\u00030¥\u00012\u0006\u0010\n\u001a\u00020\u000bJ\u0011\u0010Þ\u0001\u001a\u0004\u0018\u00010>2\u0006\u0010\n\u001a\u00020\u000bJ\u001f\u0010ß\u0001\u001a\u00030¥\u00012\u0006\u0010\n\u001a\u00020\u000b2\r\u0010Ï\u0001\u001a\b\u0012\u0004\u0012\u00020H0WJ\u0010\u0010à\u0001\u001a\u00030¥\u00012\u0006\u0010\n\u001a\u00020\u000bJ8\u0010á\u0001\u001a\u00030¥\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0007\u0010â\u0001\u001a\u00020\u00112\t\b\u0002\u0010ã\u0001\u001a\u00020\u00112\u0007\u0010ä\u0001\u001a\u00020\u00112\t\b\u0002\u0010 \u0001\u001a\u00020\u0011J\u0011\u0010å\u0001\u001a\u00030¥\u00012\u0007\u0010æ\u0001\u001a\u00020\u0011J\u0013\u0010ç\u0001\u001a\u00030¥\u00012\t\b\u0002\u0010æ\u0001\u001a\u00020\u0011J\b\u0010è\u0001\u001a\u00030¥\u0001J\u0007\u0010é\u0001\u001a\u00020\u0011J\u0010\u0010ê\u0001\u001a\u00020\u00112\u0007\u0010ë\u0001\u001a\u00020QJ\u0010\u0010ì\u0001\u001a\u00020\u00112\u0007\u0010ë\u0001\u001a\u00020QJ\u001b\u0010í\u0001\u001a\u00030¥\u00012\u0006\u0010\n\u001a\u00020\u000b2\t\b\u0002\u0010ã\u0001\u001a\u00020\u0011J\u0007\u0010î\u0001\u001a\u00020\u0011J\t\u0010ï\u0001\u001a\u0004\u0018\u00010_J\u0007\u0010ð\u0001\u001a\u00020QJ\n\u0010ñ\u0001\u001a\u00030¥\u0001H\u0002J\n\u0010ò\u0001\u001a\u00030¥\u0001H\u0002J\n\u0010ó\u0001\u001a\u00030¥\u0001H\u0002J\u0013\u0010ô\u0001\u001a\u00030¥\u00012\u0007\u0010Ï\u0001\u001a\u00020_H\u0002J\u0013\u0010õ\u0001\u001a\u00030¥\u00012\t\b\u0002\u0010ö\u0001\u001a\u00020\u0011J\u0013\u0010÷\u0001\u001a\u00030¥\u00012\u0007\u0010°\u0001\u001a\u00020:H\u0002J\u001a\u0010ø\u0001\u001a\u00030¥\u00012\u000e\u0010º\u0001\u001a\t\u0012\u0004\u0012\u00020_0\u009e\u0001H\u0002J\u0015\u0010ù\u0001\u001a\u00030¥\u00012\t\u0010Ï\u0001\u001a\u0004\u0018\u00010_H\u0002J\u0013\u0010ú\u0001\u001a\u00030¥\u00012\u0007\u0010Ï\u0001\u001a\u00020_H\u0002J\u0014\u0010û\u0001\u001a\u00030¥\u00012\b\u0010ü\u0001\u001a\u00030ý\u0001H\u0002J\u0013\u0010þ\u0001\u001a\u00030¥\u00012\u0007\u0010ÿ\u0001\u001a\u00020QH\u0002J\n\u0010\u0080\u0002\u001a\u00030¥\u0001H\u0002J\u0013\u0010\u0081\u0002\u001a\u00030¥\u00012\u0007\u0010\u0082\u0002\u001a\u00020\u0011H\u0002J!\u0010\u0083\u0002\u001a\u00030¥\u00012\u0017\u0010\u0084\u0002\u001a\u0012\u0012\u0004\u0012\u00020H0Gj\b\u0012\u0004\u0012\u00020H`IJ\b\u0010\u0085\u0002\u001a\u00030¥\u0001J\n\u0010\u0086\u0002\u001a\u00030¥\u0001H\u0002J\u0014\u0010\u0087\u0002\u001a\u00030¥\u00012\b\u0010\u0088\u0002\u001a\u00030\u009a\u0001H\u0002J\u0014\u0010\u0089\u0002\u001a\u00030¥\u00012\b\u0010\u008a\u0002\u001a\u00030\u009a\u0001H\u0002J2\u0010\u008b\u0002\u001a\u00030¥\u00012\b\u0010\u008c\u0002\u001a\u00030\u008d\u00022\b\u0010\u008a\u0002\u001a\u00030\u009a\u00012\b\u0010\u008e\u0002\u001a\u00030\u009a\u00012\b\u0010\u008f\u0002\u001a\u00030É\u0001H\u0002J2\u0010\u0090\u0002\u001a\u00030¥\u00012\b\u0010\u008c\u0002\u001a\u00030\u008d\u00022\b\u0010\u008a\u0002\u001a\u00030\u009a\u00012\b\u0010\u008e\u0002\u001a\u00030\u009a\u00012\b\u0010\u008f\u0002\u001a\u00030É\u0001H\u0002J\u0014\u0010\u0091\u0002\u001a\u00030¥\u00012\b\u0010\u008a\u0002\u001a\u00030\u009a\u0001H\u0002J<\u0010\u0092\u0002\u001a\u00030¥\u00012\b\u0010\u008c\u0002\u001a\u00030\u008d\u00022\b\u0010\u0093\u0002\u001a\u00030\u009a\u00012\b\u0010\u0094\u0002\u001a\u00030\u009a\u00012\b\u0010\u0095\u0002\u001a\u00030É\u00012\b\u0010\u0096\u0002\u001a\u00030\u0097\u0002H\u0002J\u0014\u0010\u0098\u0002\u001a\u00030¥\u00012\b\u0010\u0088\u0002\u001a\u00030\u009a\u0001H\u0002J\n\u0010\u0099\u0002\u001a\u00030¥\u0001H\u0002J\n\u0010\u009a\u0002\u001a\u00030¥\u0001H\u0002J\n\u0010\u009b\u0002\u001a\u00030¥\u0001H\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010)\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001e\u00100\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0012R\u000e\u00101\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00102\u001a\u0004\u0018\u000103X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001e\u00108\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0012R\"\u0010;\u001a\u0004\u0018\u00010:2\b\u0010/\u001a\u0004\u0018\u00010:@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\"\u0010?\u001a\u0004\u0018\u00010>2\b\u0010/\u001a\u0004\u0018\u00010>@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u001e\u0010B\u001a\u00020\t2\u0006\u0010/\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u000e\u0010E\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010F\u001a\u0012\u0012\u0004\u0012\u00020H0Gj\b\u0012\u0004\u0012\u00020H`IX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001e\u0010N\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u0012R\u001a\u0010P\u001a\u00020QX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010V\u001a\n\u0012\u0004\u0012\u00020:\u0018\u00010WX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u001a\u0010\\\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0012\"\u0004\b]\u0010\u0014R\u001c\u0010^\u001a\u0004\u0018\u00010_X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010d\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u001c\u0010j\u001a\u0004\u0018\u00010HX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u001a\u0010o\u001a\u00020pX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u0011\u0010u\u001a\u00020v8F¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0011\u0010y\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\by\u0010\u0012R\u0013\u0010z\u001a\u0004\u0018\u00010{8F¢\u0006\u0006\u001a\u0004\b|\u0010}R(\u0010\u007f\u001a\u00020~2\u0006\u0010/\u001a\u00020~8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R,\u0010\u0086\u0001\u001a\u00030\u0085\u00012\b\u0010\u0084\u0001\u001a\u00030\u0085\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0010\u0010\u008b\u0001\u001a\u00030\u008c\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u008d\u0001\u001a\u00030\u008e\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u008f\u0001\u001a\u00030\u0090\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0091\u0001\u001a\u00030\u0092\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0093\u0001\u001a\u00030\u0094\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0095\u0001\u001a\u00030\u0096\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0097\u0001\u001a\u00030\u0098\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0099\u0001\u001a\u00030\u009a\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009b\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009c\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u009d\u0001\u001a\n\u0012\u0005\u0012\u00030\u009f\u00010\u009e\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010 \u0001\u001a\u00020\u0011X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b \u0001\u0010\u0012\"\u0005\b¡\u0001\u0010\u0014R!\u0010¢\u0001\u001a\u0014\u0012\u0005\u0012\u00030£\u00010Gj\t\u0012\u0005\u0012\u00030£\u0001`IX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u009e\u0002"}, d2 = {"Lit/dtales/aprilia/navigator/NavigatorMap;", "Lcom/here/sdk/mapview/MapScene$LoadSceneCallback;", "Lcom/here/sdk/mapview/MapView$OnReadyListener;", "Lcom/here/sdk/core/LocationListener;", "Lcom/here/sdk/location/LocationStatusListener;", "Lcom/here/sdk/routing/CalculateRouteCallback;", "<init>", "()V", "TAG", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "isDebug", "", "()Z", "setDebug", "(Z)V", "isDebugNavigation", "setDebugNavigation", "delegate", "Lit/dtales/aprilia/navigator/NavigatorMap$Delegate;", "getDelegate", "()Lit/dtales/aprilia/navigator/NavigatorMap$Delegate;", "setDelegate", "(Lit/dtales/aprilia/navigator/NavigatorMap$Delegate;)V", "navigationDataDelegate", "Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationDataDelegate;", "getNavigationDataDelegate", "()Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationDataDelegate;", "setNavigationDataDelegate", "(Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationDataDelegate;)V", "routeDelegate", "Lit/dtales/aprilia/navigator/routing/RoutingManager$Delegate;", "getRouteDelegate", "()Lit/dtales/aprilia/navigator/routing/RoutingManager$Delegate;", "setRouteDelegate", "(Lit/dtales/aprilia/navigator/routing/RoutingManager$Delegate;)V", "searchDelegate", "Lit/dtales/aprilia/navigator/places/SearchPlaceManager$Delegate;", "getSearchDelegate", "()Lit/dtales/aprilia/navigator/places/SearchPlaceManager$Delegate;", "setSearchDelegate", "(Lit/dtales/aprilia/navigator/places/SearchPlaceManager$Delegate;)V", "value", "isSpeedLimitTrackingEnabled", "isSettingUpMapView", "lastPrefetchCoordinates", "Lcom/here/sdk/core/GeoCoordinates;", "getLastPrefetchCoordinates", "()Lcom/here/sdk/core/GeoCoordinates;", "setLastPrefetchCoordinates", "(Lcom/here/sdk/core/GeoCoordinates;)V", "navigatorOpened", "getNavigatorOpened", "Lcom/here/sdk/core/Location;", "myLocation", "getMyLocation", "()Lcom/here/sdk/core/Location;", "Lit/dtales/aprilia/navigator/places/model/SavedRoute;", "currentSearchResult", "getCurrentSearchResult", "()Lit/dtales/aprilia/navigator/places/model/SavedRoute;", "destinationAddress", "getDestinationAddress", "()Ljava/lang/String;", "destinationAddressInLatin", "waypointList", "Ljava/util/ArrayList;", "Lit/dtales/aprilia/navigator/places/model/SearchResult;", "Lkotlin/collections/ArrayList;", "getWaypointList", "()Ljava/util/ArrayList;", "setWaypointList", "(Ljava/util/ArrayList;)V", "navigationSkipWaypoint", "getNavigationSkipWaypoint", "navigationCurrentWaypointIndex", "", "getNavigationCurrentWaypointIndex", "()I", "setNavigationCurrentWaypointIndex", "(I)V", "trackPointsList", "", "getTrackPointsList", "()Ljava/util/List;", "setTrackPointsList", "(Ljava/util/List;)V", "isCalculatingImportedGpxRoute", "setCalculatingImportedGpxRoute", "importedGpxRoute", "Lcom/here/sdk/routing/Route;", "getImportedGpxRoute", "()Lcom/here/sdk/routing/Route;", "setImportedGpxRoute", "(Lcom/here/sdk/routing/Route;)V", "segmentIds", "", "getSegmentIds", "()Ljava/util/Set;", "setSegmentIds", "(Ljava/util/Set;)V", "lastWaypoint", "getLastWaypoint", "()Lit/dtales/aprilia/navigator/places/model/SearchResult;", "setLastWaypoint", "(Lit/dtales/aprilia/navigator/places/model/SearchResult;)V", "navigationOptions", "Lcom/here/sdk/routing/CarOptions;", "getNavigationOptions", "()Lcom/here/sdk/routing/CarOptions;", "setNavigationOptions", "(Lcom/here/sdk/routing/CarOptions;)V", "navigationRunningState", "Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationState;", "getNavigationRunningState", "()Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationState;", "isRunningHeadless", "liveNavigationData", "Lit/dtales/aprilia/navigator/NavigationData;", "getLiveNavigationData", "()Lit/dtales/aprilia/navigator/NavigationData;", "Lcom/here/sdk/core/UnitSystem;", "unitSystem", "getUnitSystem", "()Lcom/here/sdk/core/UnitSystem;", "setUnitSystem", "(Lcom/here/sdk/core/UnitSystem;)V", "code", "Lcom/here/sdk/core/LanguageCode;", "ttsLanguageCode", "getTtsLanguageCode", "()Lcom/here/sdk/core/LanguageCode;", "setTtsLanguageCode", "(Lcom/here/sdk/core/LanguageCode;)V", "mapView", "Lcom/here/sdk/mapview/MapView;", "locationEngine", "Lcom/here/sdk/location/LocationEngine;", "locationIndicator", "Lcom/here/sdk/mapview/LocationIndicator;", "searchPlaceManager", "Lit/dtales/aprilia/navigator/places/SearchPlaceManager;", "routingManager", "Lit/dtales/aprilia/navigator/routing/RoutingManager;", "turnByTurnManager", "Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager;", "positioningSimulator", "Lit/dtales/aprilia/navigator/navigation/HEREPositioningSimulator;", "cameraPrincipalPoint", "Lcom/here/sdk/core/Point2D;", "shouldCenterMap", "shouldLookAtRouteArea", "mapPolylineList", "", "Lcom/here/sdk/mapview/MapPolyline;", "isGPXRoute", "setGPXRoute", "addedMarkers", "Lcom/here/sdk/mapview/MapMarker;", "initialize", "", "gasStationSearchError", "searchAlongRoute", "utf8Enabled", "gasStationList", "Lcom/here/sdk/search/Place;", "onLoadScene", "mapError", "Lcom/here/sdk/mapview/MapError;", "onMapViewReady", "onLocationUpdated", "location", "onStatusChanged", "status", "Lcom/here/sdk/location/LocationEngineStatus;", "onFeaturesNotAvailable", "features", "Lcom/here/sdk/location/LocationFeature;", "onRouteCalculated", "routingError", "Lcom/here/sdk/routing/RoutingError;", "routeList", "onVehicleConnect", "isNavigationEnabled", "onVehicleDisconnect", "noLicenseShutoff", "setMapView", "handleConsentAndStartLocating", "isSpeedLimitTracking", "startLocating", "startDestinationSearch", "queryText", "fetchLatnAddress", "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Result;", "latitude", "", "longitude", UsageStats.MethodNames.CALCULATE_ROUTE, "searchResults", "calculateGpxRoute", "currentLocation", "route", "destinationWaypoint", "(Lcom/here/sdk/core/Location;Ljava/util/List;Lit/dtales/aprilia/navigator/places/model/SearchResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setupNavigationOptionCalculateRoute", "setupNavigationOptionImportRoute", "centerMapCamera", "clearAllRoutes", "saveRoute", "getNavigationList", "getSavedRouteList", "getLastDestination", "deleteRoute", "saveNavigation", "saveLastNavigation", "deleteLastDestination", "getIncompleteTrip", "saveIncompleteTrip", "deleteIncompleteTrip", "startTurnByTurnNavigation", "shouldSaveRoute", "simulated", "isResume", "pauseTurnByTurnNavigation", "simulation", "stopTurnByTurnNavigation", "manualStopForGPXNavigation", "navigateToLastDestination", "navigateToDestinationAtIndex", "destinationIndex", "navigateToGasStationAtIndex", "skipWaypoint", "destroy", "getCurrentRoute", "getTripDistanceLeftInMeters", "setSegmentIdsForCurrentRoute", "loadMapScene", "addLocationIndicatorToMap", "enableRoutePlayback", "stopLocating", "isForceStop", "updateLocationIndicatorOnMap", "drawRoutesAndSelectFirst", "lookAtRouteArea", "logRouteInstructions", "logManeuverInstructions", "section", "Lcom/here/sdk/routing/Section;", "changeSelectedMapPolyline", FirebaseAnalytics.Param.INDEX, "clearPolylines", "toggleLocationIndicator", "on", "drawGpxRouteMarker", "points", "clearMakers", "setMapGestureListeners", "onTapMap", "touchPoint", "onTwoFingerTapMap", "origin", "onPanMap", ServerProtocol.DIALOG_PARAM_STATE, "Lcom/here/sdk/gestures/GestureState;", "translation", "velocity", "onTwoFingerPanMap", "onDoubleTapMap", "onPinchRotateMap", "pinchOrigin", "rotationOrigin", "twoFingerDistance", Key.ROTATION, "Lcom/here/sdk/core/Angle;", "pickRoute", "zoomMap", "disableMapGestures", "enableMapGestures", "Delegate", "Companion", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigatorMap implements MapScene.LoadSceneCallback, MapView.OnReadyListener, LocationListener, LocationStatusListener, CalculateRouteCallback {
    private static NavigatorMap instance;
    public Context context;
    private SavedRoute currentSearchResult;
    private Delegate delegate;
    private Route importedGpxRoute;
    private boolean isCalculatingImportedGpxRoute;
    private boolean isDebug;
    private boolean isDebugNavigation;
    private boolean isGPXRoute;
    private boolean isSettingUpMapView;
    private boolean isSpeedLimitTrackingEnabled;
    private GeoCoordinates lastPrefetchCoordinates;
    private SearchResult lastWaypoint;
    private LocationEngine locationEngine;
    private LocationIndicator locationIndicator;
    private MapView mapView;
    private Location myLocation;
    private int navigationCurrentWaypointIndex;
    private TurnByTurnManager.NavigationDataDelegate navigationDataDelegate;
    private boolean navigationSkipWaypoint;
    private boolean navigatorOpened;
    private HEREPositioningSimulator positioningSimulator;
    private RoutingManager.Delegate routeDelegate;
    private RoutingManager routingManager;
    private SearchPlaceManager.Delegate searchDelegate;
    private SearchPlaceManager searchPlaceManager;
    private Set<String> segmentIds;
    private boolean shouldLookAtRouteArea;
    private List<Location> trackPointsList;
    private TurnByTurnManager turnByTurnManager;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static ArrayList<TurnByTurnManager.NavigationDelegate> navigationDelegates = new ArrayList<>();
    private final String TAG = Reflection.getOrCreateKotlinClass(NavigatorMap.class).getSimpleName();
    private String destinationAddress = "";
    private String destinationAddressInLatin = "";
    private ArrayList<SearchResult> waypointList = new ArrayList<>();
    private CarOptions navigationOptions = new CarOptions();
    private Point2D cameraPrincipalPoint = new Point2D(0.0d, 0.0d);
    private boolean shouldCenterMap = true;
    private List<MapPolyline> mapPolylineList = new ArrayList();
    private ArrayList<MapMarker> addedMarkers = new ArrayList<>();

    /* JADX INFO: compiled from: NavigatorMap.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lit/dtales/aprilia/navigator/NavigatorMap$Delegate;", "", "onNavigatorStartInit", "", "onNavigatorReady", "onNavigatorReadyWithPosition", "onCommandNavigateToLastDestination", "", "onCommandNavigateToDestinationAt", "destinationIndex", "", "onCommandNavigateToGasStationAt", "onLocationUpdated", "onHereConsentReceived", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        boolean onCommandNavigateToDestinationAt(int destinationIndex);

        boolean onCommandNavigateToGasStationAt(int destinationIndex);

        boolean onCommandNavigateToLastDestination();

        void onHereConsentReceived();

        void onLocationUpdated();

        void onNavigatorReady();

        void onNavigatorReadyWithPosition();

        void onNavigatorStartInit();
    }

    public NavigatorMap() {
        initialize();
    }

    public final Context getContext() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException(JexlScriptEngine.CONTEXT_KEY);
        return null;
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    /* JADX INFO: renamed from: isDebug, reason: from getter */
    public final boolean getIsDebug() {
        return this.isDebug;
    }

    public final void setDebug(boolean z) {
        this.isDebug = z;
    }

    /* JADX INFO: renamed from: isDebugNavigation, reason: from getter */
    public final boolean getIsDebugNavigation() {
        return this.isDebugNavigation;
    }

    public final void setDebugNavigation(boolean z) {
        this.isDebugNavigation = z;
    }

    public final Delegate getDelegate() {
        return this.delegate;
    }

    public final void setDelegate(Delegate delegate) {
        this.delegate = delegate;
    }

    public final TurnByTurnManager.NavigationDataDelegate getNavigationDataDelegate() {
        return this.navigationDataDelegate;
    }

    public final void setNavigationDataDelegate(TurnByTurnManager.NavigationDataDelegate navigationDataDelegate) {
        this.navigationDataDelegate = navigationDataDelegate;
    }

    public final RoutingManager.Delegate getRouteDelegate() {
        return this.routeDelegate;
    }

    public final void setRouteDelegate(RoutingManager.Delegate delegate) {
        this.routeDelegate = delegate;
    }

    public final SearchPlaceManager.Delegate getSearchDelegate() {
        return this.searchDelegate;
    }

    public final void setSearchDelegate(SearchPlaceManager.Delegate delegate) {
        this.searchDelegate = delegate;
    }

    /* JADX INFO: renamed from: isSpeedLimitTrackingEnabled, reason: from getter */
    public final boolean getIsSpeedLimitTrackingEnabled() {
        return this.isSpeedLimitTrackingEnabled;
    }

    public final GeoCoordinates getLastPrefetchCoordinates() {
        return this.lastPrefetchCoordinates;
    }

    public final void setLastPrefetchCoordinates(GeoCoordinates geoCoordinates) {
        this.lastPrefetchCoordinates = geoCoordinates;
    }

    public final boolean getNavigatorOpened() {
        return this.navigatorOpened;
    }

    public final Location getMyLocation() {
        return this.myLocation;
    }

    public final SavedRoute getCurrentSearchResult() {
        return this.currentSearchResult;
    }

    public final String getDestinationAddress() {
        return this.destinationAddress;
    }

    public final ArrayList<SearchResult> getWaypointList() {
        return this.waypointList;
    }

    public final void setWaypointList(ArrayList<SearchResult> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.waypointList = arrayList;
    }

    public final boolean getNavigationSkipWaypoint() {
        return this.navigationSkipWaypoint;
    }

    public final int getNavigationCurrentWaypointIndex() {
        return this.navigationCurrentWaypointIndex;
    }

    public final void setNavigationCurrentWaypointIndex(int i) {
        this.navigationCurrentWaypointIndex = i;
    }

    public final List<Location> getTrackPointsList() {
        return this.trackPointsList;
    }

    public final void setTrackPointsList(List<Location> list) {
        this.trackPointsList = list;
    }

    /* JADX INFO: renamed from: isCalculatingImportedGpxRoute, reason: from getter */
    public final boolean getIsCalculatingImportedGpxRoute() {
        return this.isCalculatingImportedGpxRoute;
    }

    public final void setCalculatingImportedGpxRoute(boolean z) {
        this.isCalculatingImportedGpxRoute = z;
    }

    public final Route getImportedGpxRoute() {
        return this.importedGpxRoute;
    }

    public final void setImportedGpxRoute(Route route) {
        this.importedGpxRoute = route;
    }

    public final Set<String> getSegmentIds() {
        return this.segmentIds;
    }

    public final void setSegmentIds(Set<String> set) {
        this.segmentIds = set;
    }

    public final SearchResult getLastWaypoint() {
        return this.lastWaypoint;
    }

    public final void setLastWaypoint(SearchResult searchResult) {
        this.lastWaypoint = searchResult;
    }

    public final CarOptions getNavigationOptions() {
        return this.navigationOptions;
    }

    public final void setNavigationOptions(CarOptions carOptions) {
        Intrinsics.checkNotNullParameter(carOptions, "<set-?>");
        this.navigationOptions = carOptions;
    }

    public final TurnByTurnManager.NavigationState getNavigationRunningState() {
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        if (turnByTurnManager == null) {
            return TurnByTurnManager.NavigationState.IDLE;
        }
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        return turnByTurnManager.getRunningState();
    }

    public final boolean isRunningHeadless() {
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        if (turnByTurnManager == null) {
            return false;
        }
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        return turnByTurnManager.isRunningHeadless();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final NavigationData getLiveNavigationData() {
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        TurnByTurnManager turnByTurnManager2 = null;
        if (turnByTurnManager != null) {
            if (turnByTurnManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
                turnByTurnManager = null;
            }
            if (turnByTurnManager.getRunningState().isIdle()) {
                if (!this.isSpeedLimitTrackingEnabled) {
                    return null;
                }
            }
        } else if (!this.isSpeedLimitTrackingEnabled) {
            return null;
        }
        TurnByTurnManager turnByTurnManager3 = this.turnByTurnManager;
        if (turnByTurnManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
        } else {
            turnByTurnManager2 = turnByTurnManager3;
        }
        return turnByTurnManager2.getMCurrentNavigationData();
    }

    public final UnitSystem getUnitSystem() {
        UnitSystem unitSystem = this.navigationOptions.textOptions.unitSystem;
        Intrinsics.checkNotNullExpressionValue(unitSystem, "unitSystem");
        return unitSystem;
    }

    public final void setUnitSystem(UnitSystem value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.navigationOptions.textOptions.unitSystem = value;
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        TurnByTurnManager turnByTurnManager2 = null;
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        if (turnByTurnManager.isRunningHeadless()) {
            return;
        }
        TurnByTurnManager turnByTurnManager3 = this.turnByTurnManager;
        if (turnByTurnManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
        } else {
            turnByTurnManager2 = turnByTurnManager3;
        }
        turnByTurnManager2.setUnitSystem(value);
    }

    public final LanguageCode getTtsLanguageCode() {
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        return turnByTurnManager.getTtsLanguageCode();
    }

    public final void setTtsLanguageCode(LanguageCode code) {
        Intrinsics.checkNotNullParameter(code, "code");
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        turnByTurnManager.setTtsLanguageCode(code);
    }

    /* JADX INFO: renamed from: isGPXRoute, reason: from getter */
    public final boolean getIsGPXRoute() {
        return this.isGPXRoute;
    }

    public final void setGPXRoute(boolean z) {
        this.isGPXRoute = z;
    }

    private final void initialize() {
        Timber.INSTANCE.d("[ST] NavMap init", new Object[0]);
        try {
            this.locationEngine = new LocationEngine();
            this.turnByTurnManager = new TurnByTurnManager();
            LocationEngine locationEngine = this.locationEngine;
            LocationEngine locationEngine2 = null;
            if (locationEngine == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
                locationEngine = null;
            }
            TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
            if (turnByTurnManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
                turnByTurnManager = null;
            }
            locationEngine.addLocationListener(turnByTurnManager.getVisualNavigator());
            LocationEngine locationEngine3 = this.locationEngine;
            if (locationEngine3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
                locationEngine3 = null;
            }
            locationEngine3.addLocationListener(this);
            LocationEngine locationEngine4 = this.locationEngine;
            if (locationEngine4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
            } else {
                locationEngine2 = locationEngine4;
            }
            locationEngine2.addLocationStatusListener(this);
        } catch (InstantiationErrorException e) {
            throw new RuntimeException("Initialization failed: " + e.getMessage());
        }
    }

    /* JADX INFO: compiled from: NavigatorMap.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\nR\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R*\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lit/dtales/aprilia/navigator/NavigatorMap$Companion;", "", "<init>", "()V", "sharedInstance", "Lit/dtales/aprilia/navigator/NavigatorMap;", "getSharedInstance", "()Lit/dtales/aprilia/navigator/NavigatorMap;", "navigationDelegates", "Ljava/util/ArrayList;", "Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationDelegate;", "Lkotlin/collections/ArrayList;", "getNavigationDelegates", "()Ljava/util/ArrayList;", "setNavigationDelegates", "(Ljava/util/ArrayList;)V", "instance", "clearSharedInstance", "", "addNavigationDelegate", "delegate", "removeNavigationDelegate", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NavigatorMap getSharedInstance() {
            NavigatorMap navigatorMap = NavigatorMap.instance;
            if (navigatorMap != null) {
                return navigatorMap;
            }
            NavigatorMap.instance = new NavigatorMap();
            NavigatorMap navigatorMap2 = NavigatorMap.instance;
            Intrinsics.checkNotNull(navigatorMap2, "null cannot be cast to non-null type it.dtales.aprilia.navigator.NavigatorMap");
            return navigatorMap2;
        }

        public final ArrayList<TurnByTurnManager.NavigationDelegate> getNavigationDelegates() {
            return NavigatorMap.navigationDelegates;
        }

        public final void setNavigationDelegates(ArrayList<TurnByTurnManager.NavigationDelegate> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
            NavigatorMap.navigationDelegates = arrayList;
        }

        public final void clearSharedInstance() {
            NavigatorMap navigatorMap = NavigatorMap.instance;
            if (navigatorMap != null) {
                navigatorMap.stopLocating(true);
            }
            NavigatorMap navigatorMap2 = NavigatorMap.instance;
            if (navigatorMap2 != null) {
                TurnByTurnManager turnByTurnManager = navigatorMap2.turnByTurnManager;
                if (turnByTurnManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
                    turnByTurnManager = null;
                }
                turnByTurnManager.removeListeners();
            }
            NavigatorMap navigatorMap3 = NavigatorMap.instance;
            if (navigatorMap3 != null) {
                navigatorMap3.destroy();
            }
            NavigatorMap.instance = null;
        }

        public final void addNavigationDelegate(TurnByTurnManager.NavigationDelegate delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            getNavigationDelegates().add(delegate);
            NavigatorMap navigatorMap = NavigatorMap.instance;
            if (navigatorMap == null || navigatorMap.turnByTurnManager == null) {
                return;
            }
            TurnByTurnManager turnByTurnManager = navigatorMap.turnByTurnManager;
            if (turnByTurnManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
                turnByTurnManager = null;
            }
            turnByTurnManager.setNavigationDelegates(NavigatorMap.INSTANCE.getNavigationDelegates());
        }

        public final void removeNavigationDelegate(TurnByTurnManager.NavigationDelegate delegate) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            getNavigationDelegates().remove(delegate);
            NavigatorMap navigatorMap = NavigatorMap.instance;
            if (navigatorMap != null) {
                navigatorMap.navigatorOpened = false;
                if (navigatorMap.turnByTurnManager != null) {
                    TurnByTurnManager turnByTurnManager = navigatorMap.turnByTurnManager;
                    if (turnByTurnManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
                        turnByTurnManager = null;
                    }
                    turnByTurnManager.setNavigationDelegates(NavigatorMap.INSTANCE.getNavigationDelegates());
                }
            }
        }
    }

    public final boolean gasStationSearchError() {
        SearchPlaceManager searchPlaceManager = this.searchPlaceManager;
        if (searchPlaceManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchPlaceManager");
            searchPlaceManager = null;
        }
        return searchPlaceManager.getGasStationSearchError();
    }

    public final void searchAlongRoute(boolean utf8Enabled) {
        Location location = this.myLocation;
        if (location != null) {
            SearchPlaceManager searchPlaceManager = this.searchPlaceManager;
            RoutingManager routingManager = null;
            if (searchPlaceManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchPlaceManager");
                searchPlaceManager = null;
            }
            searchPlaceManager.setGasStationList(null);
            LanguageCode mapLanguageCode = MapConstant.INSTANCE.getMapLanguageCode();
            if (!utf8Enabled && !LanguageCodeConverterKt.isLatin(mapLanguageCode)) {
                mapLanguageCode = LanguageCode.EN_US;
            }
            SearchPlaceManager searchPlaceManager2 = this.searchPlaceManager;
            if (searchPlaceManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchPlaceManager");
                searchPlaceManager2 = null;
            }
            RoutingManager routingManager2 = this.routingManager;
            if (routingManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("routingManager");
            } else {
                routingManager = routingManager2;
            }
            Route selectedRoute = routingManager.getSelectedRoute();
            Intrinsics.checkNotNull(selectedRoute);
            GeoCoordinates coordinates = location.coordinates;
            Intrinsics.checkNotNullExpressionValue(coordinates, "coordinates");
            searchPlaceManager2.searchAlongARoute(selectedRoute, coordinates, mapLanguageCode);
        }
    }

    public final List<Place> gasStationList() {
        SearchPlaceManager searchPlaceManager = null;
        if (this.searchPlaceManager == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        SearchPlaceManager searchPlaceManager2 = this.searchPlaceManager;
        if (searchPlaceManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchPlaceManager");
            searchPlaceManager2 = null;
        }
        List<Place> gasStationList = searchPlaceManager2.getGasStationList();
        if (gasStationList == null) {
            gasStationList = CollectionsKt.emptyList();
        }
        arrayList.addAll(gasStationList);
        if (!arrayList.isEmpty()) {
            ArrayList<SearchResult> arrayList2 = this.waypointList;
            ArrayList<SearchResult> arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                if (((SearchResult) obj).isGasStation()) {
                    arrayList3.add(obj);
                }
            }
            for (final SearchResult searchResult : arrayList3) {
                final Function1 function1 = new Function1() { // from class: it.dtales.aprilia.navigator.NavigatorMap$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(NavigatorMap.gasStationList$lambda$1$0(searchResult, (Place) obj2));
                    }
                };
                arrayList.removeIf(new Predicate() { // from class: it.dtales.aprilia.navigator.NavigatorMap$$ExternalSyntheticLambda1
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return NavigatorMap.gasStationList$lambda$1$1(function1, obj2);
                    }
                });
            }
        }
        SearchPlaceManager searchPlaceManager3 = this.searchPlaceManager;
        if (searchPlaceManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchPlaceManager");
            searchPlaceManager3 = null;
        }
        searchPlaceManager3.setGasStationList(arrayList);
        SearchPlaceManager searchPlaceManager4 = this.searchPlaceManager;
        if (searchPlaceManager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchPlaceManager");
        } else {
            searchPlaceManager = searchPlaceManager4;
        }
        return searchPlaceManager.getGasStationList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean gasStationList$lambda$1$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean gasStationList$lambda$1$0(SearchResult searchResult, Place it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        GeoCoordinates geoCoordinates = it2.getGeoCoordinates();
        if (!Intrinsics.areEqual(geoCoordinates != null ? Double.valueOf(geoCoordinates.latitude) : null, searchResult.getLatitude())) {
            return false;
        }
        GeoCoordinates geoCoordinates2 = it2.getGeoCoordinates();
        return Intrinsics.areEqual(geoCoordinates2 != null ? Double.valueOf(geoCoordinates2.longitude) : null, searchResult.getLongitude());
    }

    @Override // com.here.sdk.mapview.MapScene.LoadSceneCallback
    public void onLoadScene(MapError mapError) {
        if (mapError != null) {
            Timber.INSTANCE.d("Loading map failed: mapError: " + mapError.name(), new Object[0]);
            return;
        }
        MapView mapView = this.mapView;
        if (mapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView = null;
        }
        mapView.getMapScene().enableFeatures(MapsKt.mapOf(new Pair(MapFeatures.SAFETY_CAMERAS, "all")));
        LocationEngine locationEngine = this.locationEngine;
        if (locationEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
            locationEngine = null;
        }
        locationEngine.addLocationStatusListener(this);
        LocationEngine locationEngine2 = this.locationEngine;
        if (locationEngine2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
            locationEngine2 = null;
        }
        locationEngine2.addLocationListener(this);
        this.searchPlaceManager = new SearchPlaceManager(getContext(), this.searchDelegate);
        this.routingManager = new RoutingManager(getContext(), this.routeDelegate);
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        turnByTurnManager.setApplicationContext(getContext().getApplicationContext());
        TurnByTurnManager turnByTurnManager2 = this.turnByTurnManager;
        if (turnByTurnManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager2 = null;
        }
        RoutingManager routingManager = this.routingManager;
        if (routingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routingManager");
            routingManager = null;
        }
        turnByTurnManager2.setRoutingManager(routingManager);
        TurnByTurnManager turnByTurnManager3 = this.turnByTurnManager;
        if (turnByTurnManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager3 = null;
        }
        turnByTurnManager3.setNavigationDelegates(navigationDelegates);
        TurnByTurnManager turnByTurnManager4 = this.turnByTurnManager;
        if (turnByTurnManager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager4 = null;
        }
        turnByTurnManager4.setDataDelegate(this.navigationDataDelegate);
        TurnByTurnManager turnByTurnManager5 = this.turnByTurnManager;
        if (turnByTurnManager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager5 = null;
        }
        UnitSystem unitSystem = this.navigationOptions.textOptions.unitSystem;
        Intrinsics.checkNotNullExpressionValue(unitSystem, "unitSystem");
        turnByTurnManager5.setUnitSystem(unitSystem);
        this.positioningSimulator = new HEREPositioningSimulator();
        addLocationIndicatorToMap();
        handleConsentAndStartLocating$default(this, getContext(), false, 2, null);
    }

    @Override // com.here.sdk.mapview.MapView.OnReadyListener
    public void onMapViewReady() {
        Timber.INSTANCE.d("HERE Rendering Engine attached.", new Object[0]);
        setMapGestureListeners();
        MapView mapView = this.mapView;
        if (mapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView = null;
        }
        double width = mapView.getWidth();
        MapView mapView2 = this.mapView;
        if (mapView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView2 = null;
        }
        double d = 2;
        this.cameraPrincipalPoint = new Point2D(width / d, ((double) mapView2.getHeight()) / d);
        MapView mapView3 = this.mapView;
        if (mapView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView3 = null;
        }
        mapView3.getCamera().setPrincipalPoint(this.cameraPrincipalPoint);
        MapView mapView4 = this.mapView;
        if (mapView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView4 = null;
        }
        mapView4.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: it.dtales.aprilia.navigator.NavigatorMap$$ExternalSyntheticLambda0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws InstantiationErrorException {
                this.f$0.zoomMap();
            }
        });
        LanguageCode mapLanguageCode = MapConstant.INSTANCE.getMapLanguageCode();
        if (mapLanguageCode != LanguageCode.EN_US) {
            MapView.setPrimaryLanguage(mapLanguageCode);
            MapView.setSecondaryLanguage(LanguageCode.EN_US);
        } else {
            MapView.setSecondaryLanguage(LanguageCode.EN_US);
            MapView.setPrimaryLanguage(null);
        }
        Delegate delegate = this.delegate;
        if (delegate != null) {
            delegate.onNavigatorReady();
        }
    }

    @Override // com.here.sdk.core.LocationListener
    public void onLocationUpdated(Location location) {
        GeoCoordinates geoCoordinates;
        List<Section> sections;
        Section section;
        RoutePlace arrivalPlace;
        GeoCoordinates geoCoordinates2;
        Location location2;
        Intrinsics.checkNotNullParameter(location, "location");
        Log.d("[TRACK NM][ST]", "update location");
        if (this.myLocation == null) {
            this.myLocation = location;
            Delegate delegate = this.delegate;
            if (delegate != null) {
                delegate.onNavigatorReadyWithPosition();
            }
        } else if (this.isSettingUpMapView) {
            this.isSettingUpMapView = false;
            Delegate delegate2 = this.delegate;
            if (delegate2 != null) {
                delegate2.onNavigatorReadyWithPosition();
            }
        }
        Delegate delegate3 = this.delegate;
        if (delegate3 != null) {
            delegate3.onLocationUpdated();
        }
        this.myLocation = location;
        TurnByTurnManager turnByTurnManager = null;
        if (this.isSpeedLimitTrackingEnabled) {
            if (location != null) {
                if (this.lastPrefetchCoordinates == null) {
                    this.lastPrefetchCoordinates = location.coordinates;
                    TurnByTurnManager turnByTurnManager2 = this.turnByTurnManager;
                    if (turnByTurnManager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
                        turnByTurnManager2 = null;
                    }
                    turnByTurnManager2.getRoutePrefetcher().prefetchAroundLocationWithRadius(location.coordinates, null);
                } else {
                    GeoCoordinates geoCoordinates3 = location.coordinates;
                    GeoCoordinates geoCoordinates4 = this.lastPrefetchCoordinates;
                    Intrinsics.checkNotNull(geoCoordinates4);
                    if (geoCoordinates3.distanceTo(geoCoordinates4) > 1000.0d) {
                        Timber.INSTANCE.d("Prefetch data", new Object[0]);
                        this.lastPrefetchCoordinates = location.coordinates;
                        TurnByTurnManager turnByTurnManager3 = this.turnByTurnManager;
                        if (turnByTurnManager3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
                            turnByTurnManager3 = null;
                        }
                        turnByTurnManager3.getRoutePrefetcher().prefetchAroundLocationWithRadius(location.coordinates, null);
                    }
                }
            }
            if (isRunningHeadless()) {
                return;
            }
        }
        if (this.isGPXRoute) {
            List<Location> list = this.trackPointsList;
            Intrinsics.checkNotNull(list);
            if (list.size() == 1 && (location2 = this.myLocation) != null) {
                Intrinsics.checkNotNull(location2);
                GeoCoordinates geoCoordinates5 = location2.coordinates;
                List<Location> list2 = this.trackPointsList;
                Intrinsics.checkNotNull(list2);
                if (geoCoordinates5.distanceTo(((Location) CollectionsKt.last((List) list2)).coordinates) <= 10.0d) {
                    TurnByTurnManager turnByTurnManager4 = this.turnByTurnManager;
                    if (turnByTurnManager4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
                    } else {
                        turnByTurnManager = turnByTurnManager4;
                    }
                    turnByTurnManager.stopTurnByTurn(true);
                }
            }
        } else {
            Location location3 = this.myLocation;
            if (location3 != null && (geoCoordinates = location3.coordinates) != null) {
                TurnByTurnManager turnByTurnManager5 = this.turnByTurnManager;
                if (turnByTurnManager5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
                    turnByTurnManager5 = null;
                }
                Route mCurrentRoute = turnByTurnManager5.getMCurrentRoute();
                Double dValueOf = (mCurrentRoute == null || (sections = mCurrentRoute.getSections()) == null || (section = (Section) CollectionsKt.last((List) sections)) == null || (arrivalPlace = section.getArrivalPlace()) == null || (geoCoordinates2 = arrivalPlace.mapMatchedCoordinates) == null) ? null : Double.valueOf(geoCoordinates2.distanceTo(geoCoordinates));
                if (dValueOf != null && dValueOf.doubleValue() <= 10.0d) {
                    TurnByTurnManager turnByTurnManager6 = this.turnByTurnManager;
                    if (turnByTurnManager6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
                    } else {
                        turnByTurnManager = turnByTurnManager6;
                    }
                    turnByTurnManager.stopTurnByTurn(true);
                }
            }
        }
        updateLocationIndicatorOnMap(location);
    }

    @Override // com.here.sdk.location.LocationStatusListener
    public void onStatusChanged(LocationEngineStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        Timber.INSTANCE.d("[ST] Location status changed: " + status.name(), new Object[0]);
        LocationEngine locationEngine = null;
        if (status == LocationEngineStatus.ENGINE_STOPPED) {
            LocationEngine locationEngine2 = this.locationEngine;
            if (locationEngine2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
                locationEngine2 = null;
            }
            locationEngine2.removeLocationListener(this);
            LocationEngine locationEngine3 = this.locationEngine;
            if (locationEngine3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
            } else {
                locationEngine = locationEngine3;
            }
            locationEngine.removeLocationStatusListener(this);
            return;
        }
        if (status == LocationEngineStatus.ENGINE_STARTED) {
            LocationEngine locationEngine4 = this.locationEngine;
            if (locationEngine4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
                locationEngine4 = null;
            }
            locationEngine4.addLocationListener(this);
            LocationEngine locationEngine5 = this.locationEngine;
            if (locationEngine5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
            } else {
                locationEngine = locationEngine5;
            }
            locationEngine.addLocationStatusListener(this);
        }
    }

    @Override // com.here.sdk.location.LocationStatusListener
    public void onFeaturesNotAvailable(List<? extends LocationFeature> features) {
        Intrinsics.checkNotNullParameter(features, "features");
        for (LocationFeature locationFeature : features) {
            Timber.INSTANCE.d("Feature not available: " + locationFeature.name(), new Object[0]);
        }
    }

    @Override // com.here.sdk.routing.CalculateRouteCallback
    public void onRouteCalculated(RoutingError routingError, List<Route> routeList) throws InstantiationErrorException {
        GeoPolyline geometry;
        List<GeoCoordinates> list;
        TurnByTurnManager turnByTurnManager = null;
        arrayList = null;
        arrayList = null;
        ArrayList arrayList = null;
        if (this.isCalculatingImportedGpxRoute) {
            Timber.INSTANCE.d("[GA] isCalculatingImportedGpxRoute", new Object[0]);
            this.isCalculatingImportedGpxRoute = false;
            Route route = routeList != null ? (Route) CollectionsKt.first((List) routeList) : null;
            this.importedGpxRoute = route;
            if (route != null && (geometry = route.getGeometry()) != null && (list = geometry.vertices) != null) {
                List<GeoCoordinates> list2 = list;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new Location((GeoCoordinates) it2.next()));
                }
                arrayList = arrayList2;
            }
            this.trackPointsList = arrayList;
            setSegmentIdsForCurrentRoute();
            return;
        }
        if (routingError == null && routeList != null) {
            RoutingManager routingManager = this.routingManager;
            if (routingManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("routingManager");
                routingManager = null;
            }
            routingManager.setRouteList(routeList);
            drawRoutesAndSelectFirst(routeList);
            if (this.isDebug && this.isDebugNavigation) {
                HEREPositioningSimulator hEREPositioningSimulator = this.positioningSimulator;
                if (hEREPositioningSimulator == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("positioningSimulator");
                    hEREPositioningSimulator = null;
                }
                TurnByTurnManager turnByTurnManager2 = this.turnByTurnManager;
                if (turnByTurnManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
                } else {
                    turnByTurnManager = turnByTurnManager2;
                }
                hEREPositioningSimulator.startLocating(turnByTurnManager.getVisualNavigator(), (Route) CollectionsKt.first((List) routeList));
            }
        }
        RoutingManager.Delegate delegate = this.routeDelegate;
        if (delegate != null) {
            delegate.onRouteCalculated(routingError, routeList);
        }
    }

    public final void onVehicleConnect(boolean isNavigationEnabled, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Timber.INSTANCE.d("[ST] Nav speed tracking onVehicleConnect isNavigationEnabled " + isNavigationEnabled, new Object[0]);
        if (isNavigationEnabled) {
            if (this.isSpeedLimitTrackingEnabled) {
                return;
            }
            Timber.INSTANCE.d("[ST] isSpeedLimitTrackingEnabled set to true", new Object[0]);
            this.isSpeedLimitTrackingEnabled = true;
            handleConsentAndStartLocating(context, true);
            return;
        }
        if (getNavigationRunningState().isRunning() || getNavigationRunningState().isPausing()) {
            startLocating();
        }
    }

    public final void onVehicleDisconnect() {
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        LocationEngine locationEngine = null;
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        if (turnByTurnManager.isRunningHeadless() && getNavigationRunningState().isIdle()) {
            Timber.INSTANCE.d("[ST] onVehicleDisconnect isSpeedLimitTrackingEnabled set to false", new Object[0]);
            this.isSpeedLimitTrackingEnabled = false;
            LocationEngine locationEngine2 = this.locationEngine;
            if (locationEngine2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
            } else {
                locationEngine = locationEngine2;
            }
            locationEngine.stop();
        }
    }

    public final void noLicenseShutoff() {
        Timber.INSTANCE.d("noLicenseShutoff isSpeedLimitTrackingEnabled set to false", new Object[0]);
        this.isSpeedLimitTrackingEnabled = false;
        LocationEngine locationEngine = this.locationEngine;
        if (locationEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
            locationEngine = null;
        }
        locationEngine.stop();
        INSTANCE.clearSharedInstance();
    }

    public final void setMapView(MapView mapView) {
        Intrinsics.checkNotNullParameter(mapView, "mapView");
        Timber.INSTANCE.i("Initialize Navigator Map", new Object[0]);
        if (this.isSpeedLimitTrackingEnabled) {
            this.isSettingUpMapView = true;
        }
        Delegate delegate = this.delegate;
        if (delegate != null) {
            delegate.onNavigatorStartInit();
        }
        this.mapView = mapView;
        mapView.setOnReadyListener(this);
        loadMapScene();
        this.navigatorOpened = true;
    }

    public static /* synthetic */ void handleConsentAndStartLocating$default(NavigatorMap navigatorMap, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        navigatorMap.handleConsentAndStartLocating(context, z);
    }

    public final void handleConsentAndStartLocating(Context context, final boolean isSpeedLimitTracking) {
        Intrinsics.checkNotNullParameter(context, "context");
        Timber.INSTANCE.d("[ST] Handle HERE Privacy policy popup and start loading", new Object[0]);
        if (PersistentPreferences.INSTANCE.getHasShownHerePrivacy()) {
            if (isSpeedLimitTracking) {
                initialize();
            }
            if (this.locationEngine != null) {
                Timber.INSTANCE.d("[ST] Confirm we already showed the notice to HERE", new Object[0]);
                LocationEngine locationEngine = this.locationEngine;
                if (locationEngine == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
                    locationEngine = null;
                }
                locationEngine.confirmHEREPrivacyNoticeInclusion();
            }
            startLocating();
            return;
        }
        TextView textView = (TextView) new AlertDialog.Builder(context).setTitle(R.string.here_consent_title).setMessage(R.string.here_consent_text).setCancelable(false).setPositiveButton(R.string.msdkui_ok, new DialogInterface.OnClickListener() { // from class: it.dtales.aprilia.navigator.NavigatorMap$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                NavigatorMap.handleConsentAndStartLocating$lambda$0(isSpeedLimitTracking, this, dialogInterface, i);
            }
        }).show().findViewById(android.R.id.message);
        if (textView != null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleConsentAndStartLocating$lambda$0(boolean z, NavigatorMap navigatorMap, DialogInterface dialogInterface, int i) {
        Timber.INSTANCE.d("[ST] User hits ok on HERE data popup", new Object[0]);
        if (z) {
            navigatorMap.initialize();
        }
        if (navigatorMap.locationEngine != null) {
            Timber.INSTANCE.d("[ST] Confirm we just showed the notice to HERE", new Object[0]);
            LocationEngine locationEngine = navigatorMap.locationEngine;
            if (locationEngine == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
                locationEngine = null;
            }
            locationEngine.confirmHEREPrivacyNoticeInclusion();
        }
        navigatorMap.startLocating();
        PersistentPreferences.INSTANCE.setHasShownHerePrivacy(true);
    }

    public final void startLocating() {
        Timber.INSTANCE.d("[ST] Start locating", new Object[0]);
        if (this.locationEngine != null) {
            Timber.INSTANCE.d("[ST] Start actually locating", new Object[0]);
            LocationEngine locationEngine = this.locationEngine;
            if (locationEngine == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
                locationEngine = null;
            }
            locationEngine.start(LocationAccuracy.BEST_AVAILABLE);
        }
    }

    public final void startDestinationSearch(String queryText) {
        Intrinsics.checkNotNullParameter(queryText, "queryText");
        SearchPlaceManager searchPlaceManager = this.searchPlaceManager;
        if (searchPlaceManager == null || this.myLocation == null) {
            return;
        }
        if (searchPlaceManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchPlaceManager");
            searchPlaceManager = null;
        }
        Location location = this.myLocation;
        Intrinsics.checkNotNull(location);
        GeoCoordinates coordinates = location.coordinates;
        Intrinsics.checkNotNullExpressionValue(coordinates, "coordinates");
        searchPlaceManager.suggestDestination(queryText, coordinates);
    }

    public final Flow<Result<Place>> fetchLatnAddress(double latitude, double longitude) {
        SearchPlaceManager searchPlaceManager = this.searchPlaceManager;
        if (searchPlaceManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchPlaceManager");
            searchPlaceManager = null;
        }
        return searchPlaceManager.fetchPlaceInLatin(latitude, longitude);
    }

    public final boolean calculateRoute(List<SearchResult> searchResults) {
        Intrinsics.checkNotNullParameter(searchResults, "searchResults");
        if (searchResults.isEmpty()) {
            Timber.INSTANCE.d("Route is empty", new Object[0]);
            return false;
        }
        this.currentSearchResult = new SavedRoute(searchResults);
        clearAllRoutes();
        this.destinationAddress = ((SearchResult) CollectionsKt.last((List) searchResults)).getAddress();
        String latnAddress = ((SearchResult) CollectionsKt.last((List) searchResults)).getLatnAddress();
        if (latnAddress == null) {
            latnAddress = this.destinationAddress;
        }
        this.destinationAddressInLatin = latnAddress;
        setupNavigationOptionCalculateRoute();
        List<SearchResult> list = searchResults;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SearchResult searchResult = (SearchResult) obj;
            Timber.INSTANCE.d("WAYPOINT " + i + ": " + searchResult.getAddress(), new Object[0]);
            arrayList.add(new Waypoint(new GeoCoordinates(searchResult.getLatitude(), searchResult.getLongitude())));
            i = i2;
        }
        ArrayList arrayList2 = arrayList;
        RoutingManager routingManager = this.routingManager;
        if (routingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routingManager");
            routingManager = null;
        }
        routingManager.calculateRoute(arrayList2, this.navigationOptions, this);
        return true;
    }

    public static /* synthetic */ Object calculateGpxRoute$default(NavigatorMap navigatorMap, Location location, List list, SearchResult searchResult, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            searchResult = null;
        }
        return navigatorMap.calculateGpxRoute(location, list, searchResult, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupNavigationOptionCalculateRoute() {
        CarOptions carOptions = this.navigationOptions;
        carOptions.textOptions.language = MapConstant.INSTANCE.getMapLanguageCode();
        carOptions.routeOptions.alternatives = 3;
        carOptions.routeOptions.enableRouteHandle = true;
        carOptions.routeOptions.enableTolls = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupNavigationOptionImportRoute() {
        CarOptions carOptions = this.navigationOptions;
        carOptions.textOptions.language = MapConstant.INSTANCE.getMapLanguageCode();
        carOptions.routeOptions.alternatives = 0;
        carOptions.routeOptions.enableRouteHandle = true;
        carOptions.routeOptions.enableTolls = true;
    }

    public final void centerMapCamera() {
        Timber.INSTANCE.d("Center map camera function called", new Object[0]);
        Location location = this.myLocation;
        if (location != null) {
            this.shouldCenterMap = true;
            MapView mapView = null;
            TurnByTurnManager turnByTurnManager = null;
            if (getNavigationRunningState().isRunning()) {
                this.shouldCenterMap = false;
                TurnByTurnManager turnByTurnManager2 = this.turnByTurnManager;
                if (turnByTurnManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
                } else {
                    turnByTurnManager = turnByTurnManager2;
                }
                turnByTurnManager.centerCameraOnCurrentLocation();
                return;
            }
            MapView mapView2 = this.mapView;
            if (mapView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapView");
                mapView2 = null;
            }
            double width = mapView2.getWidth();
            MapView mapView3 = this.mapView;
            if (mapView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapView");
                mapView3 = null;
            }
            double height = mapView3.getHeight();
            MapView mapView4 = this.mapView;
            if (mapView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapView");
                mapView4 = null;
            }
            double d = 2;
            mapView4.getCamera().setPrincipalPoint(new Point2D(width / d, height / d));
            MapCameraAnimation mapCameraAnimationFlyTo = MapCameraAnimationFactory.flyTo(new GeoCoordinatesUpdate(location.coordinates), new GeoOrientationUpdate(Double.valueOf(0.0d), Double.valueOf(0.0d)), new MapMeasure(MapMeasure.Kind.DISTANCE_IN_METERS, 10000.0d), 10000.0d, Duration.ofMillis(3000L));
            Intrinsics.checkNotNullExpressionValue(mapCameraAnimationFlyTo, "flyTo(...)");
            MapView mapView5 = this.mapView;
            if (mapView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapView");
            } else {
                mapView = mapView5;
            }
            mapView.getCamera().startAnimation(mapCameraAnimationFlyTo);
        }
    }

    public final void clearAllRoutes() {
        RoutingManager routingManager = this.routingManager;
        if (routingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routingManager");
            routingManager = null;
        }
        routingManager.removeAllRoutes();
        clearPolylines();
        clearMakers();
    }

    public final void saveRoute(Context context, ArrayList<SearchResult> route) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(route, "route");
        SearchPlaceManager.INSTANCE.saveRoute(context, route);
    }

    public final ArrayList<SavedRoute> getNavigationList(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return SearchPlaceManager.INSTANCE.getNavigationList(context);
    }

    public final ArrayList<SavedRoute> getSavedRouteList(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return SearchPlaceManager.INSTANCE.getSavedRouteList(context);
    }

    public final SavedRoute getLastDestination(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return SearchPlaceManager.INSTANCE.getLastNavigationList(context);
    }

    public final void deleteRoute(Context context, SavedRoute route) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(route, "route");
        SearchPlaceManager.INSTANCE.deleteRoute(context, route);
    }

    public final void saveNavigation(Context context, SavedRoute route) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(route, "route");
        SearchPlaceManager.INSTANCE.saveNavigation(context, route);
    }

    public final void saveLastNavigation(Context context, List<SearchResult> route) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(route, "route");
        SearchPlaceManager.INSTANCE.saveLastNavigation(context, route);
    }

    public final void deleteLastDestination(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SearchPlaceManager.INSTANCE.deleteLastNavigation(context);
    }

    public final SavedRoute getIncompleteTrip(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return SearchPlaceManager.INSTANCE.getIncompleteTrip(context);
    }

    public final void saveIncompleteTrip(Context context, List<SearchResult> route) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(route, "route");
        SearchPlaceManager.INSTANCE.saveIncompleteTrip(context, route);
    }

    public final void deleteIncompleteTrip(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SearchPlaceManager.INSTANCE.deleteIncompleteTrip(context);
    }

    public static /* synthetic */ void startTurnByTurnNavigation$default(NavigatorMap navigatorMap, Context context, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 16) != 0) {
            z4 = false;
        }
        navigatorMap.startTurnByTurnNavigation(context, z, z2, z3, z4);
    }

    public final void startTurnByTurnNavigation(Context context, boolean shouldSaveRoute, boolean simulated, boolean isResume, boolean isGPXRoute) {
        TurnByTurnManager turnByTurnManager;
        MapView mapView;
        Intrinsics.checkNotNullParameter(context, "context");
        Timber.INSTANCE.d("startTurnByTurnNavigation", new Object[0]);
        this.shouldCenterMap = false;
        this.navigationSkipWaypoint = false;
        this.navigationCurrentWaypointIndex = 0;
        this.isGPXRoute = isGPXRoute;
        clearPolylines();
        toggleLocationIndicator(false);
        RoutingManager routingManager = this.routingManager;
        if (routingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routingManager");
            routingManager = null;
        }
        Route selectedRoute = routingManager.getSelectedRoute();
        if (selectedRoute != null) {
            if (simulated) {
                enableRoutePlayback(selectedRoute);
            } else {
                LocationEngine locationEngine = this.locationEngine;
                if (locationEngine == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
                    locationEngine = null;
                }
                TurnByTurnManager turnByTurnManager2 = this.turnByTurnManager;
                if (turnByTurnManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
                    turnByTurnManager2 = null;
                }
                locationEngine.addLocationListener(turnByTurnManager2.getVisualNavigator());
            }
            TurnByTurnManager turnByTurnManager3 = this.turnByTurnManager;
            if (turnByTurnManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
                turnByTurnManager = null;
            } else {
                turnByTurnManager = turnByTurnManager3;
            }
            MapView mapView2 = this.mapView;
            if (mapView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapView");
                mapView = null;
            } else {
                mapView = mapView2;
            }
            turnByTurnManager.startTurnByTurn(selectedRoute, mapView, this.destinationAddress, this.destinationAddressInLatin, isResume, isGPXRoute);
        }
        if (shouldSaveRoute) {
            IntRange intRangeUntil = RangesKt.until(1, this.waypointList.size());
            ArrayList arrayList = new ArrayList();
            for (Integer num : intRangeUntil) {
                if (!this.waypointList.get(num.intValue()).isGasStation()) {
                    arrayList.add(num);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(this.waypointList.get(((Number) it2.next()).intValue()));
            }
            saveLastNavigation(context, arrayList3);
        }
    }

    public final void pauseTurnByTurnNavigation(boolean simulation) {
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        HEREPositioningSimulator hEREPositioningSimulator = null;
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        RoutingManager routingManager = this.routingManager;
        if (routingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routingManager");
            routingManager = null;
        }
        Route selectedRoute = routingManager.getSelectedRoute();
        Intrinsics.checkNotNull(selectedRoute);
        turnByTurnManager.pauseTurnByTurn(selectedRoute);
        if (!this.isSpeedLimitTrackingEnabled) {
            LocationEngine locationEngine = this.locationEngine;
            if (locationEngine == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
                locationEngine = null;
            }
            TurnByTurnManager turnByTurnManager2 = this.turnByTurnManager;
            if (turnByTurnManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
                turnByTurnManager2 = null;
            }
            locationEngine.removeLocationListener(turnByTurnManager2.getVisualNavigator());
        }
        centerMapCamera();
        toggleLocationIndicator(true);
        enableMapGestures();
        if (simulation) {
            HEREPositioningSimulator hEREPositioningSimulator2 = this.positioningSimulator;
            if (hEREPositioningSimulator2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("positioningSimulator");
            } else {
                hEREPositioningSimulator = hEREPositioningSimulator2;
            }
            hEREPositioningSimulator.stopLocating();
            if (this.isSpeedLimitTrackingEnabled) {
                startLocating();
            }
        }
    }

    public static /* synthetic */ void stopTurnByTurnNavigation$default(NavigatorMap navigatorMap, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        navigatorMap.stopTurnByTurnNavigation(z);
    }

    public final void stopTurnByTurnNavigation(boolean simulation) {
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        HEREPositioningSimulator hEREPositioningSimulator = null;
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        turnByTurnManager.stopTurnByTurn(false);
        if (!this.isSpeedLimitTrackingEnabled) {
            LocationEngine locationEngine = this.locationEngine;
            if (locationEngine == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
                locationEngine = null;
            }
            TurnByTurnManager turnByTurnManager2 = this.turnByTurnManager;
            if (turnByTurnManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
                turnByTurnManager2 = null;
            }
            locationEngine.removeLocationListener(turnByTurnManager2.getVisualNavigator());
        }
        centerMapCamera();
        toggleLocationIndicator(true);
        enableMapGestures();
        if (simulation) {
            HEREPositioningSimulator hEREPositioningSimulator2 = this.positioningSimulator;
            if (hEREPositioningSimulator2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("positioningSimulator");
            } else {
                hEREPositioningSimulator = hEREPositioningSimulator2;
            }
            hEREPositioningSimulator.stopLocating();
            if (this.isSpeedLimitTrackingEnabled) {
                startLocating();
            }
        }
        this.isGPXRoute = false;
    }

    public final void manualStopForGPXNavigation() {
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        turnByTurnManager.manualStopForGPXNavigation();
    }

    public final boolean navigateToLastDestination() {
        Delegate delegate = this.delegate;
        if (delegate != null) {
            return delegate.onCommandNavigateToLastDestination();
        }
        return false;
    }

    public final boolean navigateToDestinationAtIndex(int destinationIndex) {
        Delegate delegate = this.delegate;
        if (delegate != null) {
            return delegate.onCommandNavigateToDestinationAt(destinationIndex);
        }
        return false;
    }

    public final boolean navigateToGasStationAtIndex(int destinationIndex) {
        Delegate delegate = this.delegate;
        if (delegate != null) {
            return delegate.onCommandNavigateToGasStationAt(destinationIndex);
        }
        return false;
    }

    public static /* synthetic */ void skipWaypoint$default(NavigatorMap navigatorMap, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        navigatorMap.skipWaypoint(context, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void skipWaypoint(Context context, boolean simulated) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.waypointList.isEmpty()) {
            return;
        }
        this.navigationSkipWaypoint = true;
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        TurnByTurnManager turnByTurnManager2 = null;
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        turnByTurnManager.stopTurnByTurn(true);
        ArrayList<SearchResult> arrayList = new ArrayList<>();
        arrayList.add(CollectionsKt.first((List) this.waypointList));
        int size = this.waypointList.size();
        for (int i = this.navigationCurrentWaypointIndex + 2; i < size; i++) {
            arrayList.add(this.waypointList.get(i));
        }
        this.waypointList = arrayList;
        if (!this.isGPXRoute) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!((SearchResult) obj).isYourLocation()) {
                    arrayList2.add(obj);
                }
            }
            saveIncompleteTrip(context, arrayList2);
        }
        if (simulated) {
            TurnByTurnManager turnByTurnManager3 = this.turnByTurnManager;
            if (turnByTurnManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
                turnByTurnManager3 = null;
            }
            if (turnByTurnManager3.getCurrentVisualLocation() != null) {
                TurnByTurnManager turnByTurnManager4 = this.turnByTurnManager;
                if (turnByTurnManager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
                } else {
                    turnByTurnManager2 = turnByTurnManager4;
                }
                NavigableLocation currentVisualLocation = turnByTurnManager2.getCurrentVisualLocation();
                Intrinsics.checkNotNull(currentVisualLocation);
                Location originalLocation = currentVisualLocation.originalLocation;
                Intrinsics.checkNotNullExpressionValue(originalLocation, "originalLocation");
                this.waypointList.remove(0);
                this.waypointList.add(0, new SearchResult(originalLocation.coordinates.latitude, originalLocation.coordinates.longitude, "Your Position", false, false, null, 56, null));
            }
        }
        calculateRoute(this.waypointList);
    }

    public final boolean destroy() {
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        turnByTurnManager.reset$navigator_release();
        MapView mapView = this.mapView;
        if (mapView != null) {
            if (mapView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapView");
                mapView = null;
            }
            mapView.onDestroy();
        }
        stopLocating$default(this, false, 1, null);
        this.navigatorOpened = false;
        return true;
    }

    public final Route getCurrentRoute() {
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        return turnByTurnManager.getMCurrentRoute();
    }

    public final int getTripDistanceLeftInMeters() {
        Integer numValueOf;
        NavigationData liveNavigationData = getLiveNavigationData();
        if ((liveNavigationData != null ? Integer.valueOf(liveNavigationData.getDistanceToArrival()) : null) != null) {
            NavigationData liveNavigationData2 = getLiveNavigationData();
            numValueOf = liveNavigationData2 != null ? Integer.valueOf(liveNavigationData2.getDistanceToArrival()) : null;
            Intrinsics.checkNotNull(numValueOf);
            return numValueOf.intValue();
        }
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        if (turnByTurnManager.getMCurrentRoute() == null) {
            return 0;
        }
        TurnByTurnManager turnByTurnManager2 = this.turnByTurnManager;
        if (turnByTurnManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager2 = null;
        }
        Route mCurrentRoute = turnByTurnManager2.getMCurrentRoute();
        numValueOf = mCurrentRoute != null ? Integer.valueOf(mCurrentRoute.getLengthInMeters()) : null;
        Intrinsics.checkNotNull(numValueOf);
        return numValueOf.intValue();
    }

    private final void setSegmentIdsForCurrentRoute() {
        List<Section> sections;
        ArrayList arrayList = new ArrayList();
        Route route = this.importedGpxRoute;
        if (route != null && (sections = route.getSections()) != null) {
            Iterator<T> it2 = sections.iterator();
            while (it2.hasNext()) {
                List<Span> spans = ((Section) it2.next()).getSpans();
                Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
                Iterator<T> it3 = spans.iterator();
                while (it3.hasNext()) {
                    arrayList.add(((Span) it3.next()).getSegmentReference().segmentId);
                }
            }
        }
        this.segmentIds = CollectionsKt.toSet(arrayList);
    }

    private final void loadMapScene() {
        MapView mapView = this.mapView;
        if (mapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView = null;
        }
        mapView.getMapScene().loadScene(MapScheme.NORMAL_DAY, this);
    }

    private final void addLocationIndicatorToMap() {
        GeoCoordinates geoCoordinates;
        LocationIndicator locationIndicator = new LocationIndicator();
        this.locationIndicator = locationIndicator;
        locationIndicator.setLocationIndicatorStyle(LocationIndicator.IndicatorStyle.PEDESTRIAN);
        LocationIndicator locationIndicator2 = this.locationIndicator;
        MapView mapView = null;
        if (locationIndicator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationIndicator");
            locationIndicator2 = null;
        }
        MapView mapView2 = this.mapView;
        if (mapView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView2 = null;
        }
        locationIndicator2.enable(mapView2);
        LocationEngine locationEngine = this.locationEngine;
        if (locationEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
            locationEngine = null;
        }
        Location lastKnownLocation = locationEngine.getLastKnownLocation();
        if (lastKnownLocation == null || (geoCoordinates = lastKnownLocation.coordinates) == null) {
            return;
        }
        MapView mapView3 = this.mapView;
        if (mapView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
        } else {
            mapView = mapView3;
        }
        mapView.getCamera().lookAt(geoCoordinates, new MapMeasure(MapMeasure.Kind.DISTANCE_IN_METERS, 10000.0d));
    }

    private final void enableRoutePlayback(Route route) {
        LocationEngine locationEngine = this.locationEngine;
        TurnByTurnManager turnByTurnManager = null;
        if (locationEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
            locationEngine = null;
        }
        locationEngine.stop();
        HEREPositioningSimulator hEREPositioningSimulator = this.positioningSimulator;
        if (hEREPositioningSimulator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("positioningSimulator");
            hEREPositioningSimulator = null;
        }
        TurnByTurnManager turnByTurnManager2 = this.turnByTurnManager;
        if (turnByTurnManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
        } else {
            turnByTurnManager = turnByTurnManager2;
        }
        hEREPositioningSimulator.startLocating(turnByTurnManager.getVisualNavigator(), route);
    }

    public static /* synthetic */ void stopLocating$default(NavigatorMap navigatorMap, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        navigatorMap.stopLocating(z);
    }

    public final void stopLocating(boolean isForceStop) {
        if (!this.isSpeedLimitTrackingEnabled || isForceStop) {
            LocationEngine locationEngine = this.locationEngine;
            HEREPositioningSimulator hEREPositioningSimulator = null;
            if (locationEngine == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationEngine");
                locationEngine = null;
            }
            locationEngine.stop();
            HEREPositioningSimulator hEREPositioningSimulator2 = this.positioningSimulator;
            if (hEREPositioningSimulator2 != null) {
                if (hEREPositioningSimulator2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("positioningSimulator");
                } else {
                    hEREPositioningSimulator = hEREPositioningSimulator2;
                }
                hEREPositioningSimulator.stopLocating();
            }
        }
    }

    private final void updateLocationIndicatorOnMap(Location location) {
        if (this.locationIndicator == null) {
            return;
        }
        Timber.INSTANCE.d("update location indicator", new Object[0]);
        Location location2 = this.myLocation;
        if (location2 != null) {
            LocationIndicator locationIndicator = this.locationIndicator;
            MapView mapView = null;
            if (locationIndicator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationIndicator");
                locationIndicator = null;
            }
            locationIndicator.updateLocation(location);
            if (this.shouldCenterMap) {
                MapView mapView2 = this.mapView;
                if (mapView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapView");
                    mapView2 = null;
                }
                mapView2.getCamera().setPrincipalPoint(this.cameraPrincipalPoint);
                MapView mapView3 = this.mapView;
                if (mapView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapView");
                } else {
                    mapView = mapView3;
                }
                mapView.getCamera().lookAt(location2.coordinates, new GeoOrientationUpdate(Double.valueOf(0.0d), Double.valueOf(0.0d)), new MapMeasure(MapMeasure.Kind.DISTANCE_IN_METERS, 10000.0d));
            }
        }
    }

    private final void drawRoutesAndSelectFirst(List<Route> routeList) throws InstantiationErrorException {
        MapPolyline mapPolyline;
        int i = 0;
        for (Object obj : routeList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Route route = (Route) obj;
            GeoPolyline geometry = route.getGeometry();
            Intrinsics.checkNotNullExpressionValue(geometry, "getGeometry(...)");
            MapView mapView = null;
            if (i == 0) {
                mapPolyline = new MapPolyline(geometry, new MapPolyline.SolidRepresentation(new MapMeasureDependentRenderSize(RenderSize.Unit.PIXELS, 10.0d), MapConstant.INSTANCE.getPrimaryRouteColor(), LineCap.ROUND));
                mapPolyline.setDrawOrder(255);
                RoutingManager routingManager = this.routingManager;
                if (routingManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("routingManager");
                    routingManager = null;
                }
                routingManager.setSelectedRoute(route);
                lookAtRouteArea(route);
            } else {
                mapPolyline = new MapPolyline(geometry, new MapPolyline.SolidRepresentation(new MapMeasureDependentRenderSize(RenderSize.Unit.PIXELS, 10.0d), MapConstant.INSTANCE.getSecondaryRouteColor(), LineCap.ROUND));
                mapPolyline.setDrawOrder(255 - i);
            }
            com.here.sdk.core.Metadata metadata = new com.here.sdk.core.Metadata();
            metadata.setInteger(MapConstant.POLYLINE_METADATA_INTEGER_KEY, i);
            metadata.setString(MapConstant.POLYLINE_METADATA_STRING_KEY, i == 0 ? MapConstant.PRIMARY_ROUTE_NAME : "");
            mapPolyline.setMetadata(metadata);
            this.mapPolylineList.add(mapPolyline);
            MapView mapView2 = this.mapView;
            if (mapView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapView");
            } else {
                mapView = mapView2;
            }
            mapView.getMapScene().addMapPolyline(mapPolyline);
            i = i2;
        }
    }

    private final void lookAtRouteArea(Route route) throws InstantiationErrorException {
        if (route == null) {
            return;
        }
        this.shouldCenterMap = false;
        GeoBox boundingBox = route.getBoundingBox();
        Intrinsics.checkNotNullExpressionValue(boundingBox, "getBoundingBox(...)");
        GeoCoordinates geoCoordinates = new GeoCoordinates(boundingBox.southWestCorner.latitude, boundingBox.northEastCorner.longitude);
        double dDistanceTo = geoCoordinates.distanceTo(boundingBox.northEastCorner) * 0.25d;
        double dDistanceTo2 = geoCoordinates.distanceTo(boundingBox.southWestCorner) * 0.25d;
        Point2D point2D = new Point2D(50.0d, 50.0d);
        MapView mapView = this.mapView;
        MapView mapView2 = null;
        if (mapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView = null;
        }
        double width = mapView.getWidth() - 100;
        MapView mapView3 = this.mapView;
        if (mapView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView3 = null;
        }
        Rectangle2D rectangle2D = new Rectangle2D(point2D, new Size2D(width, mapView3.getHeight() - 100));
        if (dDistanceTo == 0.0d && dDistanceTo2 == 0.0d) {
            return;
        }
        GeoBox geoBoxExpandedBy = boundingBox.expandedBy(dDistanceTo, dDistanceTo2, dDistanceTo, dDistanceTo2);
        Intrinsics.checkNotNullExpressionValue(geoBoxExpandedBy, "expandedBy(...)");
        MapCameraUpdate mapCameraUpdateLookAt = MapCameraUpdateFactory.lookAt(geoBoxExpandedBy, new GeoOrientationUpdate(Double.valueOf(0.0d), Double.valueOf(0.0d)), rectangle2D);
        Intrinsics.checkNotNullExpressionValue(mapCameraUpdateLookAt, "lookAt(...)");
        MapCameraAnimation mapCameraAnimationCreateAnimation = MapCameraAnimationFactory.createAnimation(mapCameraUpdateLookAt, Duration.ofMillis(3000L), new Easing(EasingFunction.IN_CUBIC));
        Intrinsics.checkNotNullExpressionValue(mapCameraAnimationCreateAnimation, "createAnimation(...)");
        MapView mapView4 = this.mapView;
        if (mapView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
        } else {
            mapView2 = mapView4;
        }
        mapView2.getCamera().startAnimation(mapCameraAnimationCreateAnimation);
    }

    private final void logRouteInstructions(Route route) {
        Timber.INSTANCE.d("[--------------------------------------------------]", new Object[0]);
        List<Section> sections = route.getSections();
        Intrinsics.checkNotNullExpressionValue(sections, "getSections(...)");
        Iterator<T> it2 = sections.iterator();
        while (it2.hasNext()) {
            logManeuverInstructions((Section) it2.next());
        }
        Timber.INSTANCE.d("[--------------------------------------------------]", new Object[0]);
    }

    private final void logManeuverInstructions(Section section) {
        List<Maneuver> maneuvers = section.getManeuvers();
        Intrinsics.checkNotNullExpressionValue(maneuvers, "getManeuvers(...)");
        for (Maneuver maneuver : maneuvers) {
            ManeuverAction action = maneuver.getAction();
            Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
            GeoCoordinates coordinates = maneuver.getCoordinates();
            Intrinsics.checkNotNullExpressionValue(coordinates, "getCoordinates(...)");
            String str = maneuver.getText() + ", Action: " + action.name() + " at: " + coordinates.latitude + " - " + coordinates.longitude;
            int i = action.value;
            if (36 <= i && i < 48) {
                str = str + " (exit roundabout at " + maneuver.getRoundaboutAngleInDegrees() + Constants.CLOSER;
            }
            Timber.INSTANCE.d(str, new Object[0]);
        }
    }

    private final void changeSelectedMapPolyline(int index) {
        RoutingManager routingManager;
        com.here.sdk.core.Metadata metadata = this.mapPolylineList.get(index).getMetadata();
        if (Intrinsics.areEqual(metadata != null ? metadata.getString(MapConstant.POLYLINE_METADATA_STRING_KEY) : null, MapConstant.PRIMARY_ROUTE_NAME)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : this.mapPolylineList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MapPolyline mapPolyline = (MapPolyline) obj;
            MapConstant mapConstant = MapConstant.INSTANCE;
            int i3 = i;
            MapPolyline mapPolyline2 = new MapPolyline(mapPolyline.getGeometry(), new MapPolyline.SolidRepresentation(new MapMeasureDependentRenderSize(RenderSize.Unit.PIXELS, 10.0d), i != index ? mapConstant.getSecondaryRouteColor() : mapConstant.getPrimaryRouteColor(), LineCap.ROUND));
            mapPolyline2.setMetadata(mapPolyline.getMetadata());
            if (i3 != index) {
                com.here.sdk.core.Metadata metadata2 = mapPolyline2.getMetadata();
                if (metadata2 != null) {
                    metadata2.setString(MapConstant.POLYLINE_METADATA_STRING_KEY, "");
                }
            } else {
                com.here.sdk.core.Metadata metadata3 = mapPolyline2.getMetadata();
                if (metadata3 != null) {
                    metadata3.setString(MapConstant.POLYLINE_METADATA_STRING_KEY, MapConstant.PRIMARY_ROUTE_NAME);
                }
            }
            mapPolyline2.setDrawOrder(i3 != index ? 0 : 255);
            arrayList.add(mapPolyline2);
            i = i2;
        }
        MapView mapView = this.mapView;
        if (mapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView = null;
        }
        mapView.getMapScene().removeMapPolylines(this.mapPolylineList);
        this.mapPolylineList.clear();
        this.mapPolylineList.addAll(arrayList);
        MapView mapView2 = this.mapView;
        if (mapView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView2 = null;
        }
        mapView2.getMapScene().addMapPolylines(this.mapPolylineList);
        RoutingManager routingManager2 = this.routingManager;
        if (routingManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routingManager");
            routingManager2 = null;
        }
        routingManager2.selectRoute(index);
        RoutingManager routingManager3 = this.routingManager;
        if (routingManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routingManager");
            routingManager = null;
        } else {
            routingManager = routingManager3;
        }
        if (routingManager.getSelectedRoute() != null) {
            this.shouldLookAtRouteArea = true;
        }
    }

    private final void clearPolylines() {
        for (MapPolyline mapPolyline : this.mapPolylineList) {
            MapView mapView = this.mapView;
            if (mapView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapView");
                mapView = null;
            }
            mapView.getMapScene().removeMapPolyline(mapPolyline);
        }
        this.mapPolylineList.clear();
    }

    private final void toggleLocationIndicator(boolean on) {
        LocationIndicator locationIndicator = null;
        MapView mapView = null;
        if (on) {
            LocationIndicator locationIndicator2 = this.locationIndicator;
            if (locationIndicator2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationIndicator");
                locationIndicator2 = null;
            }
            MapView mapView2 = this.mapView;
            if (mapView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapView");
            } else {
                mapView = mapView2;
            }
            locationIndicator2.enable(mapView);
            return;
        }
        LocationIndicator locationIndicator3 = this.locationIndicator;
        if (locationIndicator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationIndicator");
        } else {
            locationIndicator = locationIndicator3;
        }
        locationIndicator.disable();
    }

    public final void drawGpxRouteMarker(ArrayList<SearchResult> points) {
        Intrinsics.checkNotNullParameter(points, "points");
        if (points.isEmpty() || points.size() < 2) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        MapMarker mapMarkerGenerateMarker = NavigatorUtilsKt.generateMarker(getContext(), 0, points.get(1).getLatitude(), points.get(1).getLongitude());
        Intrinsics.checkNotNull(mapMarkerGenerateMarker);
        arrayList.add(mapMarkerGenerateMarker);
        ArrayList<SearchResult> arrayList2 = points;
        MapMarker mapMarkerGenerateMarker2 = NavigatorUtilsKt.generateMarker(getContext(), 1, ((SearchResult) CollectionsKt.last((List) arrayList2)).getLatitude(), ((SearchResult) CollectionsKt.last((List) arrayList2)).getLongitude());
        Intrinsics.checkNotNull(mapMarkerGenerateMarker2);
        arrayList.add(mapMarkerGenerateMarker2);
        MapView mapView = this.mapView;
        if (mapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView = null;
        }
        mapView.getMapScene().addMapMarkers(arrayList);
        this.addedMarkers.addAll(arrayList);
    }

    public final void clearMakers() {
        if (this.addedMarkers.isEmpty()) {
            return;
        }
        MapView mapView = this.mapView;
        if (mapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView = null;
        }
        mapView.getMapScene().removeMapMarkers(this.addedMarkers);
    }

    private final void setMapGestureListeners() {
        MapView mapView = this.mapView;
        MapView mapView2 = null;
        if (mapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView = null;
        }
        mapView.getGestures().setTapListener(new TapListener() { // from class: it.dtales.aprilia.navigator.NavigatorMap$$ExternalSyntheticLambda4
            @Override // com.here.sdk.gestures.TapListener
            public final void onTap(Point2D point2D) {
                this.f$0.onTapMap(point2D);
            }
        });
        MapView mapView3 = this.mapView;
        if (mapView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView3 = null;
        }
        mapView3.getGestures().setTwoFingerTapListener(new TwoFingerTapListener() { // from class: it.dtales.aprilia.navigator.NavigatorMap$$ExternalSyntheticLambda5
            @Override // com.here.sdk.gestures.TwoFingerTapListener
            public final void onTwoFingerTap(Point2D point2D) {
                this.f$0.onTwoFingerTapMap(point2D);
            }
        });
        MapView mapView4 = this.mapView;
        if (mapView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView4 = null;
        }
        mapView4.getGestures().setDoubleTapListener(new DoubleTapListener() { // from class: it.dtales.aprilia.navigator.NavigatorMap$$ExternalSyntheticLambda6
            @Override // com.here.sdk.gestures.DoubleTapListener
            public final void onDoubleTap(Point2D point2D) {
                this.f$0.onDoubleTapMap(point2D);
            }
        });
        MapView mapView5 = this.mapView;
        if (mapView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView5 = null;
        }
        mapView5.getGestures().setPanListener(new PanListener() { // from class: it.dtales.aprilia.navigator.NavigatorMap$$ExternalSyntheticLambda7
            @Override // com.here.sdk.gestures.PanListener
            public final void onPan(GestureState gestureState, Point2D point2D, Point2D point2D2, double d) {
                this.f$0.onPanMap(gestureState, point2D, point2D2, d);
            }
        });
        MapView mapView6 = this.mapView;
        if (mapView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView6 = null;
        }
        mapView6.getGestures().setTwoFingerPanListener(new TwoFingerPanListener() { // from class: it.dtales.aprilia.navigator.NavigatorMap$$ExternalSyntheticLambda8
            @Override // com.here.sdk.gestures.TwoFingerPanListener
            public final void onTwoFingerPan(GestureState gestureState, Point2D point2D, Point2D point2D2, double d) {
                this.f$0.onTwoFingerPanMap(gestureState, point2D, point2D2, d);
            }
        });
        MapView mapView7 = this.mapView;
        if (mapView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
        } else {
            mapView2 = mapView7;
        }
        mapView2.getGestures().setPinchRotateListener(new PinchRotateListener() { // from class: it.dtales.aprilia.navigator.NavigatorMap$$ExternalSyntheticLambda9
            @Override // com.here.sdk.gestures.PinchRotateListener
            public final void onPinchRotate(GestureState gestureState, Point2D point2D, Point2D point2D2, double d, Angle angle) {
                this.f$0.onPinchRotateMap(gestureState, point2D, point2D2, d, angle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTapMap(Point2D touchPoint) {
        if (this.mapPolylineList.size() > 1) {
            pickRoute(touchPoint);
        } else {
            Timber.INSTANCE.d("there is only one route on the map.", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTwoFingerTapMap(Point2D origin) {
        this.shouldCenterMap = false;
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        turnByTurnManager.decenterCameraOnCurrentLocation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPanMap(GestureState state, Point2D origin, Point2D translation, double velocity) {
        this.shouldCenterMap = false;
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        turnByTurnManager.decenterCameraOnCurrentLocation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTwoFingerPanMap(GestureState state, Point2D origin, Point2D translation, double velocity) {
        this.shouldCenterMap = false;
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        turnByTurnManager.decenterCameraOnCurrentLocation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDoubleTapMap(Point2D origin) {
        if (getNavigationRunningState().isRunning()) {
            centerMapCamera();
            return;
        }
        this.shouldCenterMap = false;
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        turnByTurnManager.decenterCameraOnCurrentLocation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPinchRotateMap(GestureState state, Point2D pinchOrigin, Point2D rotationOrigin, double twoFingerDistance, Angle rotation) {
        this.shouldCenterMap = false;
        TurnByTurnManager turnByTurnManager = this.turnByTurnManager;
        if (turnByTurnManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("turnByTurnManager");
            turnByTurnManager = null;
        }
        turnByTurnManager.decenterCameraOnCurrentLocation();
    }

    private final void pickRoute(Point2D touchPoint) {
        MapView mapView = this.mapView;
        if (mapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView = null;
        }
        mapView.pick(new MapScene.MapPickFilter(CollectionsKt.listOf(MapScene.MapPickFilter.ContentType.MAP_ITEMS)), new Rectangle2D(touchPoint, new Size2D(30.0d, 30.0d)), new MapViewBase.MapPickCallback() { // from class: it.dtales.aprilia.navigator.NavigatorMap$$ExternalSyntheticLambda2
            @Override // com.here.sdk.mapview.MapViewBase.MapPickCallback
            public final void onPickMap(MapPickResult mapPickResult) {
                NavigatorMap.pickRoute$lambda$0(this.f$0, mapPickResult);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pickRoute$lambda$0(NavigatorMap navigatorMap, MapPickResult mapPickResult) {
        PickMapItemsResult mapItems;
        if (mapPickResult != null && (mapItems = mapPickResult.getMapItems()) != null) {
            List<MapPolyline> polylines = mapItems.getPolylines();
            Intrinsics.checkNotNullExpressionValue(polylines, "getPolylines(...)");
            if (polylines.isEmpty()) {
                Timber.INSTANCE.e("No route picked.", new Object[0]);
                return;
            }
            com.here.sdk.core.Metadata metadata = ((MapPolyline) CollectionsKt.first((List) polylines)).getMetadata();
            if (metadata != null) {
                Integer integer = metadata.getInteger(MapConstant.POLYLINE_METADATA_INTEGER_KEY);
                Timber.INSTANCE.d("picked route at " + integer, new Object[0]);
                if (integer == null || integer.intValue() >= navigatorMap.mapPolylineList.size()) {
                    return;
                }
                navigatorMap.changeSelectedMapPolyline(integer.intValue());
                return;
            }
            Timber.INSTANCE.e("Route doesn't have metadata.", new Object[0]);
            return;
        }
        Timber.INSTANCE.e("An error occurred while performing the pick operation.", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zoomMap() throws InstantiationErrorException {
        Timber.INSTANCE.d("zoom map", new Object[0]);
        MapView mapView = this.mapView;
        RoutingManager routingManager = null;
        if (mapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView = null;
        }
        double width = mapView.getWidth();
        MapView mapView2 = this.mapView;
        if (mapView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView2 = null;
        }
        double d = 2;
        this.cameraPrincipalPoint = new Point2D(width / d, ((double) mapView2.getHeight()) / d);
        if (this.shouldLookAtRouteArea) {
            RoutingManager routingManager2 = this.routingManager;
            if (routingManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("routingManager");
            } else {
                routingManager = routingManager2;
            }
            lookAtRouteArea(routingManager.getSelectedRoute());
            this.shouldLookAtRouteArea = false;
        }
    }

    private final void disableMapGestures() {
        MapView mapView = this.mapView;
        if (mapView == null) {
            return;
        }
        MapView mapView2 = null;
        if (mapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView = null;
        }
        mapView.getGestures().disableDefaultAction(GestureType.TWO_FINGER_TAP);
        MapView mapView3 = this.mapView;
        if (mapView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView3 = null;
        }
        mapView3.getGestures().disableDefaultAction(GestureType.DOUBLE_TAP);
        MapView mapView4 = this.mapView;
        if (mapView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView4 = null;
        }
        mapView4.getGestures().disableDefaultAction(GestureType.PAN);
        MapView mapView5 = this.mapView;
        if (mapView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView5 = null;
        }
        mapView5.getGestures().disableDefaultAction(GestureType.TWO_FINGER_PAN);
        MapView mapView6 = this.mapView;
        if (mapView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
        } else {
            mapView2 = mapView6;
        }
        mapView2.getGestures().disableDefaultAction(GestureType.PINCH_ROTATE);
    }

    private final void enableMapGestures() {
        MapView mapView = this.mapView;
        if (mapView == null) {
            return;
        }
        MapView mapView2 = null;
        if (mapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView = null;
        }
        mapView.getGestures().enableDefaultAction(GestureType.TWO_FINGER_TAP);
        MapView mapView3 = this.mapView;
        if (mapView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView3 = null;
        }
        mapView3.getGestures().enableDefaultAction(GestureType.DOUBLE_TAP);
        MapView mapView4 = this.mapView;
        if (mapView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView4 = null;
        }
        mapView4.getGestures().enableDefaultAction(GestureType.PAN);
        MapView mapView5 = this.mapView;
        if (mapView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            mapView5 = null;
        }
        mapView5.getGestures().enableDefaultAction(GestureType.TWO_FINGER_PAN);
        MapView mapView6 = this.mapView;
        if (mapView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
        } else {
            mapView2 = mapView6;
        }
        mapView2.getGestures().enableDefaultAction(GestureType.PINCH_ROTATE);
    }

    public final Object calculateGpxRoute(Location location, final List<Location> list, SearchResult searchResult, Continuation<? super RoutingError> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        if (list.isEmpty()) {
            Timber.INSTANCE.d("Route is empty", new Object[0]);
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl2.resumeWith(Result.m1373constructorimpl(RoutingError.INVALID_PARAMETER));
        } else {
            clearAllRoutes();
            RoutingManager routingManager = null;
            String address = searchResult != null ? searchResult.getAddress() : null;
            if (address == null) {
                address = "";
            }
            this.destinationAddress = address;
            String latnAddress = searchResult != null ? searchResult.getLatnAddress() : null;
            this.destinationAddressInLatin = latnAddress != null ? latnAddress : "";
            setCalculatingImportedGpxRoute(true);
            setupNavigationOptionImportRoute();
            RoutingManager routingManager2 = this.routingManager;
            if (routingManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("routingManager");
                routingManager2 = null;
            }
            NavigatorMap navigatorMap = this;
            routingManager2.importRoute(list, getNavigationOptions(), navigatorMap);
            if (location.coordinates.distanceTo(((Location) CollectionsKt.first((List) list)).coordinates) < 10.0d) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(location);
                arrayList.addAll(list);
                setupNavigationOptionImportRoute();
                RoutingManager routingManager3 = this.routingManager;
                if (routingManager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("routingManager");
                    routingManager3 = null;
                }
                routingManager3.importRoute(arrayList, getNavigationOptions(), navigatorMap);
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuationImpl2.resumeWith(Result.m1373constructorimpl(null));
            } else {
                ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(NavigatorUtilsKt.toWaypoint(location), NavigatorUtilsKt.toWaypoint((Location) CollectionsKt.first((List) list)));
                setupNavigationOptionCalculateRoute();
                RoutingManager routingManager4 = this.routingManager;
                if (routingManager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("routingManager");
                } else {
                    routingManager = routingManager4;
                }
                routingManager.calculateRoute(arrayListArrayListOf, getNavigationOptions(), new CalculateRouteCallback() { // from class: it.dtales.aprilia.navigator.NavigatorMap$calculateGpxRoute$2$1
                    @Override // com.here.sdk.routing.CalculateRouteCallback
                    public final void onRouteCalculated(RoutingError routingError, List<Route> list2) {
                        if (routingError != null) {
                            Timber.INSTANCE.e(routingError.name(), new Object[0]);
                            CancellableContinuation<RoutingError> cancellableContinuation = cancellableContinuationImpl2;
                            Result.Companion companion3 = Result.INSTANCE;
                            cancellableContinuation.resumeWith(Result.m1373constructorimpl(routingError));
                            return;
                        }
                        List<Route> list3 = list2;
                        if (list3 == null || list3.isEmpty()) {
                            Timber.INSTANCE.d("Empty route", new Object[0]);
                            CancellableContinuation<RoutingError> cancellableContinuation2 = cancellableContinuationImpl2;
                            Result.Companion companion4 = Result.INSTANCE;
                            cancellableContinuation2.resumeWith(Result.m1373constructorimpl(RoutingError.NO_ROUTE_FOUND));
                            return;
                        }
                        List<GeoCoordinates> vertices = ((Route) CollectionsKt.first((List) list2)).getGeometry().vertices;
                        Intrinsics.checkNotNullExpressionValue(vertices, "vertices");
                        List<GeoCoordinates> list4 = vertices;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                        Iterator<T> it2 = list4.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(new Location((GeoCoordinates) it2.next()));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        List<Location> list5 = list;
                        arrayList3.addAll(arrayList2);
                        arrayList3.addAll(list5);
                        this.setupNavigationOptionImportRoute();
                        RoutingManager routingManager5 = this.routingManager;
                        if (routingManager5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("routingManager");
                            routingManager5 = null;
                        }
                        routingManager5.importRoute(arrayList3, this.getNavigationOptions(), this);
                        CancellableContinuation<RoutingError> cancellableContinuation3 = cancellableContinuationImpl2;
                        Result.Companion companion5 = Result.INSTANCE;
                        cancellableContinuation3.resumeWith(Result.m1373constructorimpl(null));
                    }
                });
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
