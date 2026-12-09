package it.dtales.aprilia.navigator.navigation;

import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.hella.pmp3lib.BLE;
import com.here.sdk.core.GeoCircle;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.GeoCorridor;
import com.here.sdk.core.GeoPolygon;
import com.here.sdk.core.LanguageCode;
import com.here.sdk.core.LocalizedTexts;
import com.here.sdk.core.Location;
import com.here.sdk.core.UnitSystem;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.maploader.MapLoaderError;
import com.here.sdk.mapview.MapView;
import com.here.sdk.navigation.DestinationReachedListener;
import com.here.sdk.navigation.DistanceType;
import com.here.sdk.navigation.DynamicCameraBehavior;
import com.here.sdk.navigation.EventText;
import com.here.sdk.navigation.EventTextListener;
import com.here.sdk.navigation.Lane;
import com.here.sdk.navigation.LaneRecommendationState;
import com.here.sdk.navigation.ManeuverNotificationOptions;
import com.here.sdk.navigation.ManeuverProgress;
import com.here.sdk.navigation.ManeuverViewLaneAssistance;
import com.here.sdk.navigation.ManeuverViewLaneAssistanceListener;
import com.here.sdk.navigation.MapMatchedLocation;
import com.here.sdk.navigation.Milestone;
import com.here.sdk.navigation.MilestoneStatus;
import com.here.sdk.navigation.MilestoneStatusListener;
import com.here.sdk.navigation.NavigableLocation;
import com.here.sdk.navigation.NavigableLocationListener;
import com.here.sdk.navigation.RouteDeviation;
import com.here.sdk.navigation.RouteDeviationListener;
import com.here.sdk.navigation.RouteProgress;
import com.here.sdk.navigation.RouteProgressListener;
import com.here.sdk.navigation.SafetyCameraType;
import com.here.sdk.navigation.SafetyCameraWarning;
import com.here.sdk.navigation.SafetyCameraWarningListener;
import com.here.sdk.navigation.SectionProgress;
import com.here.sdk.navigation.SpeedLimit;
import com.here.sdk.navigation.SpeedLimitListener;
import com.here.sdk.navigation.VisualNavigator;
import com.here.sdk.prefetcher.PolygonPrefetcher;
import com.here.sdk.prefetcher.PrefetchStatusListener;
import com.here.sdk.prefetcher.RoutePrefetcher;
import com.here.sdk.routing.CalculateRouteCallback;
import com.here.sdk.routing.LocalizedRoadNumbers;
import com.here.sdk.routing.Maneuver;
import com.here.sdk.routing.ManeuverAction;
import com.here.sdk.routing.RoadTexts;
import com.here.sdk.routing.Route;
import com.here.sdk.routing.RoutingError;
import com.here.sdk.routing.Section;
import com.here.sdk.routing.SegmentReference;
import com.here.sdk.routing.Span;
import com.here.sdk.routing.Waypoint;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import it.dtales.aprilia.navigator.LanguageCodeConverter;
import it.dtales.aprilia.navigator.NavigationData;
import it.dtales.aprilia.navigator.NavigatorMap;
import it.dtales.aprilia.navigator.R;
import it.dtales.aprilia.navigator.preferences.PersistentPreferences;
import it.dtales.aprilia.navigator.routing.NetworkAwareRoutingInterface;
import it.dtales.aprilia.navigator.routing.RoutingManager;
import it.dtales.aprilia.navigator.utils.NavigatorUtilsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: TurnByTurnManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ³\u00012\u00020\u0001:\b°\u0001±\u0001²\u0001³\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020C2\u0006\u0010e\u001a\u00020f2\b\u0010g\u001a\u0004\u0018\u00010H2\b\u0010h\u001a\u0004\u0018\u00010H2\u0006\u0010i\u001a\u00020@2\b\b\u0002\u0010K\u001a\u00020@J\u000e\u0010j\u001a\u00020c2\u0006\u0010d\u001a\u00020CJ\u000e\u0010k\u001a\u00020c2\u0006\u0010l\u001a\u00020@J\u0006\u0010m\u001a\u00020cJ\u0006\u0010n\u001a\u00020cJ\u0006\u0010o\u001a\u00020cJ\u0016\u0010p\u001a\u00020c2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020s0rH\u0002J\r\u0010t\u001a\u00020cH\u0000¢\u0006\u0002\buJ\b\u0010v\u001a\u00020cH\u0002J\u0006\u0010w\u001a\u00020cJ\u0010\u0010x\u001a\u00020c2\u0006\u0010y\u001a\u00020zH\u0002J\u0016\u0010{\u001a\b\u0012\u0004\u0012\u00020|0r2\u0006\u0010}\u001a\u00020\u0006H\u0002J\u0016\u0010{\u001a\b\u0012\u0004\u0012\u00020|0r2\u0006\u0010~\u001a\u00020sH\u0002J\u0011\u0010\u007f\u001a\u00020^2\u0007\u0010\u0080\u0001\u001a\u00020^H\u0002J\u0014\u0010\u0081\u0001\u001a\u00020^2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010|H\u0002J\u0019\u0010\u0083\u0001\u001a\u00020c2\u000e\u0010\u0084\u0001\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010rH\u0002J\u0011\u0010\u0086\u0001\u001a\u00020c2\u0006\u0010y\u001a\u00020zH\u0002J@\u0010\u0089\u0001\u001a\u00020H2\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u008b\u00012\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u00012\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010H2\u0007\u0010\u008e\u0001\u001a\u00020\u00062\t\b\u0002\u0010\u008f\u0001\u001a\u00020@H\u0002J,\u0010\u0090\u0001\u001a\u00020H2\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u00012\n\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008b\u00012\t\b\u0002\u0010\u008f\u0001\u001a\u00020@H\u0002J,\u0010\u0092\u0001\u001a\u00020H2\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u00012\n\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008b\u00012\t\b\u0002\u0010\u008f\u0001\u001a\u00020@H\u0002J%\u0010\u0093\u0001\u001a\u00020^2\u0006\u0010d\u001a\u00020C2\b\u0010\u0094\u0001\u001a\u00030\u008b\u00012\b\u0010\u008c\u0001\u001a\u00030\u008b\u0001H\u0002J\u0012\u0010\u0095\u0001\u001a\u00020c2\u0007\u0010\u0096\u0001\u001a\u00020\bH\u0002J\"\u0010\u0097\u0001\u001a\u0002032\r\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u0002030r2\b\u0010\u0099\u0001\u001a\u00030\u0088\u0001H\u0002J\u0012\u0010\u009a\u0001\u001a\u00020c2\u0007\u0010\u009b\u0001\u001a\u000203H\u0002J\u0015\u0010\u009c\u0001\u001a\u00020\u00062\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u008b\u0001H\u0002J1\u0010\u009d\u0001\u001a\u00020\u00062\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u008b\u00012\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u00062\t\b\u0002\u0010\u009f\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0003\u0010 \u0001J\u001a\u0010¡\u0001\u001a\u00020@2\t\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0003\u0010¢\u0001J-\u0010£\u0001\u001a\u00020\u00062\b\u0010¤\u0001\u001a\u00030¥\u00012\t\u0010¦\u0001\u001a\u0004\u0018\u00010^2\u0007\u0010\u009f\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0003\u0010§\u0001J#\u0010¨\u0001\u001a\u00020\u00062\t\u0010©\u0001\u001a\u0004\u0018\u00010^2\u0007\u0010\u009f\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0003\u0010ª\u0001J\u0012\u0010«\u0001\u001a\u00020\u00062\u0007\u0010¬\u0001\u001a\u00020\u0006H\u0002J\u0013\u0010\u00ad\u0001\u001a\u00020@2\b\u0010®\u0001\u001a\u00030¯\u0001H\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u001c@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR*\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\"0!j\b\u0012\u0004\u0012\u00020\"`#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010/\u001a\u00020.2\u0006\u0010\u0007\u001a\u00020.@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R$\u00104\u001a\u0002032\u0006\u00102\u001a\u0002038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010:\u001a\u0002092\u0006\u0010\u0007\u001a\u000209@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0011\u0010?\u001a\u00020@8F¢\u0006\u0006\u001a\u0004\b?\u0010AR\u000e\u0010B\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010D\u001a\u0004\u0018\u00010C2\b\u0010\u0007\u001a\u0004\u0018\u00010C@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0010\u0010G\u001a\u0004\u0018\u00010HX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010HX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010J\u001a\u00020@2\u0006\u0010\u0007\u001a\u00020@@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010AR\u000e\u0010K\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010M\u001a\u00020NX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001c\u0010S\u001a\u0004\u0018\u00010TX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0012\u0010Y\u001a\u0004\u0018\u00010ZX\u0082\u000e¢\u0006\u0004\n\u0002\u0010[R\u000e\u0010\\\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020^X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010`\u001a\u0004\u0018\u00010aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006´\u0001"}, d2 = {"Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager;", "", "<init>", "()V", "mApplicationIconCodeMap", "Ljava/util/HashMap;", "", "value", "Landroid/content/Context;", "applicationContext", "getApplicationContext", "()Landroid/content/Context;", "setApplicationContext", "(Landroid/content/Context;)V", "Lcom/here/sdk/navigation/VisualNavigator;", "visualNavigator", "getVisualNavigator", "()Lcom/here/sdk/navigation/VisualNavigator;", "currentVisualLocation", "Lcom/here/sdk/navigation/NavigableLocation;", "getCurrentVisualLocation", "()Lcom/here/sdk/navigation/NavigableLocation;", "setCurrentVisualLocation", "(Lcom/here/sdk/navigation/NavigableLocation;)V", "Lcom/here/sdk/prefetcher/RoutePrefetcher;", "routePrefetcher", "getRoutePrefetcher", "()Lcom/here/sdk/prefetcher/RoutePrefetcher;", "Lcom/here/sdk/prefetcher/PolygonPrefetcher;", "polygonPrefetcher", "getPolygonPrefetcher", "()Lcom/here/sdk/prefetcher/PolygonPrefetcher;", "navigationDelegates", "Ljava/util/ArrayList;", "Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationDelegate;", "Lkotlin/collections/ArrayList;", "getNavigationDelegates", "()Ljava/util/ArrayList;", "setNavigationDelegates", "(Ljava/util/ArrayList;)V", "dataDelegate", "Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationDataDelegate;", "getDataDelegate", "()Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationDataDelegate;", "setDataDelegate", "(Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationDataDelegate;)V", "Lit/dtales/aprilia/navigator/NavigationData;", "mCurrentNavigationData", "getMCurrentNavigationData", "()Lit/dtales/aprilia/navigator/NavigationData;", "code", "Lcom/here/sdk/core/LanguageCode;", "ttsLanguageCode", "getTtsLanguageCode", "()Lcom/here/sdk/core/LanguageCode;", "setTtsLanguageCode", "(Lcom/here/sdk/core/LanguageCode;)V", "Lcom/here/sdk/core/UnitSystem;", "unitSystem", "getUnitSystem", "()Lcom/here/sdk/core/UnitSystem;", "setUnitSystem", "(Lcom/here/sdk/core/UnitSystem;)V", "isRunningHeadless", "", "()Z", "mPreviousNavigationData", "Lcom/here/sdk/routing/Route;", "mCurrentRoute", "getMCurrentRoute", "()Lcom/here/sdk/routing/Route;", "mDestinationAddress", "", "mDestinationAddressInLatin", "isRerouting", "isGPXRoute", "droppedTrackPoints", "runningState", "Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationState;", "getRunningState", "()Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationState;", "setRunningState", "(Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationState;)V", "routingManager", "Lit/dtales/aprilia/navigator/routing/RoutingManager;", "getRoutingManager", "()Lit/dtales/aprilia/navigator/routing/RoutingManager;", "setRoutingManager", "(Lit/dtales/aprilia/navigator/routing/RoutingManager;)V", "distanceSafetySpotFromStart", "", "Ljava/lang/Long;", "speedCameraDetected", "distanceFromSpeedCameraToArrival", "", "startingNavigation", "voiceAssistant", "Lit/dtales/aprilia/navigator/navigation/VoiceAssistant;", "startTurnByTurn", "", "route", "mapView", "Lcom/here/sdk/mapview/MapView;", "destinationAddress", "destinationAddressInLatin", "isResume", "pauseTurnByTurn", "stopTurnByTurn", "isFinished", "manualStopForGPXNavigation", "centerCameraOnCurrentLocation", "decenterCameraOnCurrentLocation", "prefetchMapData", "coordinates", "", "Lcom/here/sdk/core/GeoCoordinates;", "reset", "reset$navigator_release", "setupListeners", "removeListeners", "updateGpxProgress", "routeProgress", "Lcom/here/sdk/navigation/RouteProgress;", "removeTravelledGpxLocations", "Lcom/here/sdk/core/Location;", FirebaseAnalytics.Param.INDEX, "currCoordinates", "calculateDynamicDistanceThreshold", "seconds", "adjustDeviationThresholdBasedOnAccuracy", "location", "logLaneRecommendations", "lanes", "Lcom/here/sdk/navigation/Lane;", "updateNavigationData", "tempPreferredLocale", "Ljava/util/Locale;", "getAddressFromCurrentManeuver", "currentManeuver", "Lcom/here/sdk/routing/Maneuver;", "nextManeuver", "defaultValue", "distanceToNextManeuver", "getLatinAddress", "calculateNextAddress", "afterNextManeuver", "calculateRoadName", "calculateDistanceBetweenManeuver", "maneuver", "setupVoiceGuidance", JexlScriptEngine.CONTEXT_KEY, "getPreferredLanguageCodeForDevice", "supportedVoiceSkins", "defaultLanguage", "setVoiceAssistantLanguage", "languageCode", "exitNumberForRoundabout", "getApplicationManeuverIcon", "maneuverIndex", "roundaboutExitNumber", "(Lcom/here/sdk/routing/Maneuver;Ljava/lang/Integer;I)I", "checkIfLastManeuver", "(Ljava/lang/Integer;)Z", "getIconIdForDashboard", "action", "Lcom/here/sdk/routing/ManeuverAction;", "roundaboutAngle", "(Lcom/here/sdk/routing/ManeuverAction;Ljava/lang/Double;I)I", "getRoundaboutAppManeuverIcon", "angle", "(Ljava/lang/Double;I)I", "getRoundaboutManeuverIconId", "hereIconId", "isAlterableSafetyCameraType", "type", "Lcom/here/sdk/navigation/SafetyCameraType;", "NavigationDelegate", "NavigationDataDelegate", "NavigationState", "Companion", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TurnByTurnManager {
    private static final double DEVIATION_METERS_FOR_RECALCULATION = 30.0d;
    private static final int GO_STRAIGHT_DISTANCE = 2000;
    private static final int GO_STRAIGHT_DISTANCE_END = 150;
    private static final long REFRESH_RATE_MANEUVER_DATA = 400;
    private static final long SIMULATION_SPEED_MS = 25;
    private Context applicationContext;
    private NavigableLocation currentVisualLocation;
    private NavigationDataDelegate dataDelegate;
    private double distanceFromSpeedCameraToArrival;
    private Long distanceSafetySpotFromStart;
    private int droppedTrackPoints;
    private boolean isGPXRoute;
    private boolean isRerouting;
    private Route mCurrentRoute;
    private String mDestinationAddress;
    private String mDestinationAddressInLatin;
    private ArrayList<NavigationDelegate> navigationDelegates;
    private PolygonPrefetcher polygonPrefetcher;
    private RoutePrefetcher routePrefetcher;
    private RoutingManager routingManager;
    private boolean speedCameraDetected;
    private boolean startingNavigation;
    private Locale tempPreferredLocale;
    private VisualNavigator visualNavigator;
    private VoiceAssistant voiceAssistant;
    private static final ManeuverAction[] roundaboutRHIconArray = {ManeuverAction.RIGHT_ROUNDABOUT_EXIT1, ManeuverAction.RIGHT_ROUNDABOUT_EXIT2, ManeuverAction.RIGHT_ROUNDABOUT_EXIT3, ManeuverAction.RIGHT_ROUNDABOUT_EXIT4, ManeuverAction.RIGHT_ROUNDABOUT_EXIT5, ManeuverAction.RIGHT_ROUNDABOUT_EXIT6, ManeuverAction.RIGHT_ROUNDABOUT_EXIT7, ManeuverAction.RIGHT_ROUNDABOUT_EXIT8, ManeuverAction.RIGHT_ROUNDABOUT_EXIT9, ManeuverAction.RIGHT_ROUNDABOUT_EXIT10, ManeuverAction.RIGHT_ROUNDABOUT_EXIT11, ManeuverAction.RIGHT_ROUNDABOUT_EXIT12, ManeuverAction.RIGHT_ROUNDABOUT_PASS};
    private static final ManeuverAction[] roundaboutLHIconArray = {ManeuverAction.LEFT_ROUNDABOUT_EXIT1, ManeuverAction.LEFT_ROUNDABOUT_EXIT2, ManeuverAction.LEFT_ROUNDABOUT_EXIT3, ManeuverAction.LEFT_ROUNDABOUT_EXIT4, ManeuverAction.LEFT_ROUNDABOUT_EXIT5, ManeuverAction.LEFT_ROUNDABOUT_EXIT6, ManeuverAction.LEFT_ROUNDABOUT_EXIT7, ManeuverAction.LEFT_ROUNDABOUT_EXIT8, ManeuverAction.LEFT_ROUNDABOUT_EXIT9, ManeuverAction.LEFT_ROUNDABOUT_EXIT10, ManeuverAction.LEFT_ROUNDABOUT_EXIT11, ManeuverAction.LEFT_ROUNDABOUT_EXIT12, ManeuverAction.LEFT_ROUNDABOUT_PASS};
    private HashMap<Integer, Integer> mApplicationIconCodeMap = MapsKt.hashMapOf(TuplesKt.to(Integer.valueOf(ManeuverAction.RIGHT_ROUNDABOUT_EXIT1.value), 101), TuplesKt.to(Integer.valueOf(ManeuverAction.RIGHT_ROUNDABOUT_EXIT2.value), 102), TuplesKt.to(Integer.valueOf(ManeuverAction.RIGHT_ROUNDABOUT_EXIT3.value), Integer.valueOf(BLE.Interfaces.BLEOperationCallback.EVENT_ID_TRIP_DATA_30)), TuplesKt.to(Integer.valueOf(ManeuverAction.RIGHT_ROUNDABOUT_EXIT4.value), 104), TuplesKt.to(Integer.valueOf(ManeuverAction.RIGHT_ROUNDABOUT_EXIT5.value), 105), TuplesKt.to(Integer.valueOf(ManeuverAction.RIGHT_ROUNDABOUT_EXIT6.value), Integer.valueOf(BLE.Interfaces.BLEOperationCallback.EVENT_ID_TRIP_DATA_B4)), TuplesKt.to(Integer.valueOf(ManeuverAction.RIGHT_ROUNDABOUT_EXIT7.value), 107), TuplesKt.to(Integer.valueOf(ManeuverAction.RIGHT_ROUNDABOUT_EXIT8.value), 100), TuplesKt.to(Integer.valueOf(ManeuverAction.LEFT_ROUNDABOUT_EXIT1.value), 157), TuplesKt.to(Integer.valueOf(ManeuverAction.LEFT_ROUNDABOUT_EXIT2.value), 156), TuplesKt.to(Integer.valueOf(ManeuverAction.LEFT_ROUNDABOUT_EXIT3.value), Integer.valueOf(BLE.Interfaces.BLEOperationCallback.PARAM_DATA_TYPE_DEBUG)), TuplesKt.to(Integer.valueOf(ManeuverAction.LEFT_ROUNDABOUT_EXIT4.value), 154), TuplesKt.to(Integer.valueOf(ManeuverAction.LEFT_ROUNDABOUT_EXIT5.value), 153), TuplesKt.to(Integer.valueOf(ManeuverAction.LEFT_ROUNDABOUT_EXIT6.value), 152), TuplesKt.to(Integer.valueOf(ManeuverAction.LEFT_ROUNDABOUT_EXIT7.value), 151), TuplesKt.to(Integer.valueOf(ManeuverAction.LEFT_ROUNDABOUT_EXIT8.value), Integer.valueOf(GO_STRAIGHT_DISTANCE_END)));
    private NavigationData mCurrentNavigationData = new NavigationData();
    private UnitSystem unitSystem = UnitSystem.METRIC;
    private NavigationData mPreviousNavigationData = new NavigationData();
    private NavigationState runningState = NavigationState.IDLE;

    /* JADX INFO: compiled from: TurnByTurnManager.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationDataDelegate;", "", "onUpdateNavigationData", "", "navigationData", "Lit/dtales/aprilia/navigator/NavigationData;", "route", "Lcom/here/sdk/routing/Route;", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface NavigationDataDelegate {
        void onUpdateNavigationData(NavigationData navigationData, Route route);
    }

    /* JADX INFO: compiled from: TurnByTurnManager.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J\"\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0014H&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationDelegate;", "", "onNavigationStarted", "", "isResume", "", "onNavigationPaused", "route", "Lcom/here/sdk/routing/Route;", "onNavigationStopped", "isFinished", "onStopoverReached", "position", "", "milestoneStatus", "Lcom/here/sdk/navigation/MilestoneStatus;", "onReroutingResult", "error", "Lcom/here/sdk/routing/RoutingError;", "routeList", "", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface NavigationDelegate {
        void onNavigationPaused(Route route);

        void onNavigationStarted(boolean isResume);

        void onNavigationStopped(boolean isFinished);

        void onReroutingResult(RoutingError error, List<Route> routeList);

        void onStopoverReached(int position, MilestoneStatus milestoneStatus);
    }

    /* JADX INFO: compiled from: TurnByTurnManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ManeuverAction.values().length];
            try {
                iArr[ManeuverAction.DEPART.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ManeuverAction.ARRIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ManeuverAction.LEFT_U_TURN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ManeuverAction.SHARP_LEFT_TURN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ManeuverAction.LEFT_TURN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ManeuverAction.SLIGHT_LEFT_TURN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ManeuverAction.CONTINUE_ON.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ManeuverAction.SLIGHT_RIGHT_TURN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ManeuverAction.RIGHT_TURN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ManeuverAction.SHARP_RIGHT_TURN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ManeuverAction.RIGHT_U_TURN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ManeuverAction.LEFT_EXIT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ManeuverAction.RIGHT_EXIT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[ManeuverAction.LEFT_RAMP.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[ManeuverAction.RIGHT_RAMP.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[ManeuverAction.LEFT_FORK.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[ManeuverAction.MIDDLE_FORK.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[ManeuverAction.RIGHT_FORK.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[ManeuverAction.ENTER_HIGHWAY_FROM_LEFT.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[ManeuverAction.ENTER_HIGHWAY_FROM_RIGHT.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[ManeuverAction.RIGHT_ROUNDABOUT_ENTER.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[ManeuverAction.LEFT_ROUNDABOUT_ENTER.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TurnByTurnManager() {
        this.navigationDelegates = new ArrayList<>();
        try {
            this.visualNavigator = new VisualNavigator();
            this.navigationDelegates = NavigatorMap.INSTANCE.getNavigationDelegates();
            setupListeners();
            SDKNativeEngine sharedInstance = SDKNativeEngine.getSharedInstance();
            if (sharedInstance == null) {
                throw new RuntimeException("SDKNativeEngine not initialized.");
            }
            this.routePrefetcher = new RoutePrefetcher(sharedInstance);
            this.polygonPrefetcher = new PolygonPrefetcher(sharedInstance);
        } catch (InstantiationErrorException e) {
            throw new RuntimeException("Initialization of VisualNavigator failed: " + e.error.name());
        }
    }

    /* JADX INFO: compiled from: TurnByTurnManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u0011\u0010\n\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\tR\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\f"}, d2 = {"Lit/dtales/aprilia/navigator/navigation/TurnByTurnManager$NavigationState;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", DebugCoroutineInfoImplKt.RUNNING, "PAUSED", "isIdle", "", "()Z", "isRunning", "isPausing", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum NavigationState {
        IDLE,
        RUNNING,
        PAUSED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<NavigationState> getEntries() {
            return $ENTRIES;
        }

        public final boolean isIdle() {
            return this == IDLE;
        }

        public final boolean isRunning() {
            return this == RUNNING;
        }

        public final boolean isPausing() {
            return this == PAUSED;
        }
    }

    public final Context getApplicationContext() {
        return this.applicationContext;
    }

    public final void setApplicationContext(Context context) {
        if (context != null) {
            setupVoiceGuidance(context);
        }
        this.applicationContext = context;
    }

    public final VisualNavigator getVisualNavigator() {
        return this.visualNavigator;
    }

    public final NavigableLocation getCurrentVisualLocation() {
        return this.currentVisualLocation;
    }

    public final void setCurrentVisualLocation(NavigableLocation navigableLocation) {
        this.currentVisualLocation = navigableLocation;
    }

    public final RoutePrefetcher getRoutePrefetcher() {
        return this.routePrefetcher;
    }

    public final PolygonPrefetcher getPolygonPrefetcher() {
        return this.polygonPrefetcher;
    }

    public final ArrayList<NavigationDelegate> getNavigationDelegates() {
        return this.navigationDelegates;
    }

    public final void setNavigationDelegates(ArrayList<NavigationDelegate> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.navigationDelegates = arrayList;
    }

    public final NavigationDataDelegate getDataDelegate() {
        return this.dataDelegate;
    }

    public final void setDataDelegate(NavigationDataDelegate navigationDataDelegate) {
        this.dataDelegate = navigationDataDelegate;
    }

    public final NavigationData getMCurrentNavigationData() {
        return this.mCurrentNavigationData;
    }

    public final LanguageCode getTtsLanguageCode() {
        Locale navigationLanguage = PersistentPreferences.INSTANCE.getNavigationLanguage();
        if (navigationLanguage == null) {
            VoiceAssistant voiceAssistant = this.voiceAssistant;
            navigationLanguage = voiceAssistant != null ? voiceAssistant.getCurrentLanguage() : null;
            if (navigationLanguage == null) {
                navigationLanguage = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(navigationLanguage, "getDefault(...)");
            }
        }
        return LanguageCodeConverter.INSTANCE.getLanguageCode(navigationLanguage);
    }

    public final void setTtsLanguageCode(LanguageCode code) {
        Intrinsics.checkNotNullParameter(code, "code");
        setVoiceAssistantLanguage(code);
    }

    public final UnitSystem getUnitSystem() {
        return this.unitSystem;
    }

    public final void setUnitSystem(UnitSystem value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.visualNavigator.setManeuverNotificationOptions(new ManeuverNotificationOptions(getTtsLanguageCode(), value));
    }

    public final boolean isRunningHeadless() {
        return this.applicationContext == null;
    }

    public final Route getMCurrentRoute() {
        return this.mCurrentRoute;
    }

    /* JADX INFO: renamed from: isRerouting, reason: from getter */
    public final boolean getIsRerouting() {
        return this.isRerouting;
    }

    public final NavigationState getRunningState() {
        return this.runningState;
    }

    public final void setRunningState(NavigationState navigationState) {
        Intrinsics.checkNotNullParameter(navigationState, "<set-?>");
        this.runningState = navigationState;
    }

    public final RoutingManager getRoutingManager() {
        return this.routingManager;
    }

    public final void setRoutingManager(RoutingManager routingManager) {
        this.routingManager = routingManager;
    }

    public static /* synthetic */ void startTurnByTurn$default(TurnByTurnManager turnByTurnManager, Route route, MapView mapView, String str, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 32) != 0) {
            z2 = false;
        }
        turnByTurnManager.startTurnByTurn(route, mapView, str, str2, z, z2);
    }

    public final void startTurnByTurn(Route route, MapView mapView, String destinationAddress, String destinationAddressInLatin, boolean isResume, boolean isGPXRoute) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(mapView, "mapView");
        Timber.INSTANCE.d("startTurnByTurn", new Object[0]);
        this.startingNavigation = true;
        this.isGPXRoute = isGPXRoute;
        this.mCurrentRoute = route;
        this.mDestinationAddress = destinationAddress;
        this.mDestinationAddressInLatin = destinationAddressInLatin;
        this.visualNavigator.startRendering(mapView);
        this.visualNavigator.setRoute(route);
        this.visualNavigator.setCameraBehavior(new DynamicCameraBehavior());
        List<GeoCoordinates> vertices = route.getGeometry().vertices;
        Intrinsics.checkNotNullExpressionValue(vertices, "vertices");
        prefetchMapData(vertices);
        this.runningState = NavigationState.RUNNING;
        Iterator<T> it2 = this.navigationDelegates.iterator();
        while (it2.hasNext()) {
            ((NavigationDelegate) it2.next()).onNavigationStarted(isResume);
        }
    }

    public final void pauseTurnByTurn(Route route) {
        Intrinsics.checkNotNullParameter(route, "route");
        Timber.INSTANCE.d("pauseTurnByTurn", new Object[0]);
        reset$navigator_release();
        this.runningState = NavigationState.PAUSED;
        Iterator<T> it2 = this.navigationDelegates.iterator();
        while (it2.hasNext()) {
            ((NavigationDelegate) it2.next()).onNavigationPaused(route);
        }
    }

    public final void stopTurnByTurn(boolean isFinished) {
        Timber.INSTANCE.d("stopTurnByTurn", new Object[0]);
        reset$navigator_release();
        this.runningState = NavigationState.IDLE;
        Iterator<T> it2 = this.navigationDelegates.iterator();
        while (it2.hasNext()) {
            ((NavigationDelegate) it2.next()).onNavigationStopped(isFinished);
        }
    }

    public final void manualStopForGPXNavigation() {
        String string;
        VoiceAssistant voiceAssistant;
        NavigationData navigationData = this.mCurrentNavigationData;
        Context context = this.applicationContext;
        navigationData.setAddress(context != null ? context.getString(R.string.reached_destination) : null);
        Context context2 = this.applicationContext;
        navigationData.setAddressInLatin(context2 != null ? context2.getString(R.string.reached_destination) : null);
        Context context3 = this.applicationContext;
        if (context3 != null && (string = context3.getString(R.string.you_have_arrived)) != null && (voiceAssistant = this.voiceAssistant) != null) {
            voiceAssistant.speak(string);
        }
        stopTurnByTurn(true);
    }

    public final void centerCameraOnCurrentLocation() {
        try {
            this.visualNavigator.setCameraBehavior(new DynamicCameraBehavior());
        } catch (Exception e) {
            Timber.INSTANCE.e("Set behavior of VisualNavigator failed: " + e.getMessage(), new Object[0]);
        }
    }

    public final void decenterCameraOnCurrentLocation() {
        try {
            this.visualNavigator.setCameraBehavior(null);
        } catch (Exception e) {
            Timber.INSTANCE.e("Set behavior of VisualNavigator failed: " + e.getMessage(), new Object[0]);
        }
    }

    private final void prefetchMapData(List<GeoCoordinates> coordinates) {
        this.polygonPrefetcher.prefetch(new GeoPolygon(new GeoCircle(coordinates.get(0), 5000.0d)), new PrefetchStatusListener() { // from class: it.dtales.aprilia.navigator.navigation.TurnByTurnManager.prefetchMapData.1
            @Override // com.here.sdk.prefetcher.PrefetchStatusListener
            public void onProgress(int p0) {
                Timber.INSTANCE.d("[PF] Prefetch progress circle " + p0, new Object[0]);
            }

            @Override // com.here.sdk.prefetcher.PrefetchStatusListener
            public void onComplete(MapLoaderError p0) {
                Timber.INSTANCE.d("[PF] Prefetch copmpleted circle " + p0, new Object[0]);
            }
        });
        this.routePrefetcher.prefetchGeoCorridor(new GeoCorridor(coordinates), new PrefetchStatusListener() { // from class: it.dtales.aprilia.navigator.navigation.TurnByTurnManager.prefetchMapData.2
            @Override // com.here.sdk.prefetcher.PrefetchStatusListener
            public void onProgress(int p0) {
                Timber.INSTANCE.d("[PF] Prefetch progress corridor " + p0, new Object[0]);
            }

            @Override // com.here.sdk.prefetcher.PrefetchStatusListener
            public void onComplete(MapLoaderError p0) {
                Timber.INSTANCE.d("[PF] Prefetch corridor complete " + p0, new Object[0]);
                if (p0 != null) {
                    TurnByTurnManager.this.getRoutePrefetcher().prefetchAroundRouteOnIntervals(TurnByTurnManager.this.getVisualNavigator());
                }
            }
        });
    }

    public final void reset$navigator_release() {
        Timber.INSTANCE.d("reset", new Object[0]);
        this.tempPreferredLocale = null;
        this.visualNavigator.setRoute(null);
        this.visualNavigator.stopRendering();
        this.mCurrentRoute = null;
        this.mDestinationAddress = null;
        this.mDestinationAddressInLatin = null;
        this.isRerouting = false;
        this.startingNavigation = false;
        this.distanceSafetySpotFromStart = null;
        this.routePrefetcher.stopPrefetchAroundRoute();
        this.speedCameraDetected = false;
        this.distanceFromSpeedCameraToArrival = 0.0d;
        this.droppedTrackPoints = 0;
        Timber.INSTANCE.d("Reset nav data", new Object[0]);
        if (NavigatorMap.INSTANCE.getSharedInstance().getIsSpeedLimitTrackingEnabled()) {
            Timber.INSTANCE.d("Reset nav data while speed tracking enabled", new Object[0]);
            int speedLimit = this.mCurrentNavigationData.getSpeedLimit();
            Timber.INSTANCE.d("Current speed limit: " + speedLimit, new Object[0]);
            this.mPreviousNavigationData = new NavigationData();
            NavigationData navigationData = new NavigationData();
            navigationData.setSpeedLimit(speedLimit);
            this.mCurrentNavigationData = navigationData;
        } else {
            this.mPreviousNavigationData = new NavigationData();
            this.mCurrentNavigationData = new NavigationData();
        }
        Timber.INSTANCE.d("Current speed limit after reset: " + this.mCurrentNavigationData.getSpeedLimit(), new Object[0]);
    }

    private final void setupListeners() {
        this.visualNavigator.setNavigableLocationListener(new NavigableLocationListener() { // from class: it.dtales.aprilia.navigator.navigation.TurnByTurnManager$$ExternalSyntheticLambda5
            @Override // com.here.sdk.navigation.NavigableLocationListener
            public final void onNavigableLocationUpdated(NavigableLocation navigableLocation) {
                TurnByTurnManager.setupListeners$lambda$0(this.f$0, navigableLocation);
            }
        });
        this.visualNavigator.setRouteProgressListener(new RouteProgressListener() { // from class: it.dtales.aprilia.navigator.navigation.TurnByTurnManager$$ExternalSyntheticLambda6
            @Override // com.here.sdk.navigation.RouteProgressListener
            public final void onRouteProgressUpdated(RouteProgress routeProgress) {
                TurnByTurnManager.setupListeners$lambda$1(this.f$0, routeProgress);
            }
        });
        this.visualNavigator.setRouteDeviationListener(new RouteDeviationListener() { // from class: it.dtales.aprilia.navigator.navigation.TurnByTurnManager$$ExternalSyntheticLambda7
            @Override // com.here.sdk.navigation.RouteDeviationListener
            public final void onRouteDeviation(RouteDeviation routeDeviation) {
                TurnByTurnManager.setupListeners$lambda$2(this.f$0, routeDeviation);
            }
        });
        this.visualNavigator.setDestinationReachedListener(new DestinationReachedListener() { // from class: it.dtales.aprilia.navigator.navigation.TurnByTurnManager$$ExternalSyntheticLambda8
            @Override // com.here.sdk.navigation.DestinationReachedListener
            public final void onDestinationReached() {
                TurnByTurnManager.setupListeners$lambda$3(this.f$0);
            }
        });
        this.visualNavigator.setMilestoneStatusListener(new MilestoneStatusListener() { // from class: it.dtales.aprilia.navigator.navigation.TurnByTurnManager$$ExternalSyntheticLambda9
            @Override // com.here.sdk.navigation.MilestoneStatusListener
            public final void onMilestoneStatusUpdated(Milestone milestone, MilestoneStatus milestoneStatus) {
                TurnByTurnManager.setupListeners$lambda$4(this.f$0, milestone, milestoneStatus);
            }
        });
        this.visualNavigator.setEventTextListener(new EventTextListener() { // from class: it.dtales.aprilia.navigator.navigation.TurnByTurnManager$$ExternalSyntheticLambda10
            @Override // com.here.sdk.navigation.EventTextListener
            public final void onEventTextUpdated(EventText eventText) {
                TurnByTurnManager.setupListeners$lambda$5(this.f$0, eventText);
            }
        });
        this.visualNavigator.setSafetyCameraWarningListener(new SafetyCameraWarningListener() { // from class: it.dtales.aprilia.navigator.navigation.TurnByTurnManager$$ExternalSyntheticLambda11
            @Override // com.here.sdk.navigation.SafetyCameraWarningListener
            public final void onSafetyCameraWarningUpdated(SafetyCameraWarning safetyCameraWarning) {
                TurnByTurnManager.setupListeners$lambda$6(this.f$0, safetyCameraWarning);
            }
        });
        Timber.INSTANCE.d("[ST] Speed limit listener set", new Object[0]);
        this.visualNavigator.setSpeedLimitListener(new SpeedLimitListener() { // from class: it.dtales.aprilia.navigator.navigation.TurnByTurnManager$$ExternalSyntheticLambda1
            @Override // com.here.sdk.navigation.SpeedLimitListener
            public final void onSpeedLimitUpdated(SpeedLimit speedLimit) {
                TurnByTurnManager.setupListeners$lambda$7(this.f$0, speedLimit);
            }
        });
        this.visualNavigator.setManeuverViewLaneAssistanceListener(new ManeuverViewLaneAssistanceListener() { // from class: it.dtales.aprilia.navigator.navigation.TurnByTurnManager$$ExternalSyntheticLambda2
            @Override // com.here.sdk.navigation.ManeuverViewLaneAssistanceListener
            public final void onLaneAssistanceUpdated(ManeuverViewLaneAssistance maneuverViewLaneAssistance) {
                TurnByTurnManager.setupListeners$lambda$8(this.f$0, maneuverViewLaneAssistance);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$0(TurnByTurnManager turnByTurnManager, NavigableLocation it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        turnByTurnManager.currentVisualLocation = it2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$1(TurnByTurnManager turnByTurnManager, RouteProgress routeProgress) {
        Intrinsics.checkNotNullParameter(routeProgress, "routeProgress");
        turnByTurnManager.updateNavigationData(routeProgress);
        if (turnByTurnManager.isGPXRoute) {
            turnByTurnManager.updateGpxProgress(routeProgress);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$2(final TurnByTurnManager turnByTurnManager, RouteDeviation routeDeviation) {
        GeoCoordinates coordinates;
        GeoCoordinates mapMatchedCoordinates;
        NetworkAwareRoutingInterface routingEngine;
        List<Location> trackPointsList;
        Intrinsics.checkNotNullParameter(routeDeviation, "routeDeviation");
        Timber.INSTANCE.i("~> Route Deviation: " + turnByTurnManager.isRerouting, new Object[0]);
        Route route = turnByTurnManager.visualNavigator.getRoute();
        if (route == null || turnByTurnManager.isRerouting) {
            return;
        }
        if (turnByTurnManager.isGPXRoute && ((trackPointsList = NavigatorMap.INSTANCE.getSharedInstance().getTrackPointsList()) == null || trackPointsList.isEmpty())) {
            return;
        }
        MapMatchedLocation mapMatchedLocation = routeDeviation.currentLocation.mapMatchedLocation;
        if (mapMatchedLocation == null || (coordinates = mapMatchedLocation.coordinates) == null) {
            coordinates = routeDeviation.currentLocation.originalLocation.coordinates;
            Intrinsics.checkNotNullExpressionValue(coordinates, "coordinates");
        }
        Double d = mapMatchedLocation != null ? mapMatchedLocation.bearingInDegrees : null;
        if (routeDeviation.lastLocationOnRoute != null) {
            NavigableLocation navigableLocation = routeDeviation.lastLocationOnRoute;
            Intrinsics.checkNotNull(navigableLocation);
            MapMatchedLocation mapMatchedLocation2 = navigableLocation.mapMatchedLocation;
            if (mapMatchedLocation2 == null || (mapMatchedCoordinates = mapMatchedLocation2.coordinates) == null) {
                NavigableLocation navigableLocation2 = routeDeviation.lastLocationOnRoute;
                Intrinsics.checkNotNull(navigableLocation2);
                mapMatchedCoordinates = navigableLocation2.originalLocation.coordinates;
                Intrinsics.checkNotNullExpressionValue(mapMatchedCoordinates, "coordinates");
            }
        } else {
            Timber.INSTANCE.d("User was never following the route. So, we take the start of the route instead.", new Object[0]);
            mapMatchedCoordinates = route.getSections().get(0).getDeparturePlace().originalCoordinates;
            if (mapMatchedCoordinates == null) {
                mapMatchedCoordinates = route.getSections().get(0).getDeparturePlace().mapMatchedCoordinates;
                Intrinsics.checkNotNullExpressionValue(mapMatchedCoordinates, "mapMatchedCoordinates");
            }
        }
        int iDistanceTo = (int) coordinates.distanceTo(mapMatchedCoordinates);
        Integer numValueOf = Integer.valueOf(iDistanceTo);
        Timber.INSTANCE.d("RouteDeviation in meters is " + numValueOf, new Object[0]);
        numValueOf.getClass();
        if (iDistanceTo > turnByTurnManager.adjustDeviationThresholdBasedOnAccuracy(NavigatorMap.INSTANCE.getSharedInstance().getMyLocation())) {
            Timber.INSTANCE.d("RouteDeviation: re-routing", new Object[0]);
            turnByTurnManager.isRerouting = true;
            VoiceAssistant voiceAssistant = turnByTurnManager.voiceAssistant;
            if (voiceAssistant != null) {
                voiceAssistant.speak("Route recalculation.");
            }
            NavigationData navigationData = turnByTurnManager.mCurrentNavigationData;
            turnByTurnManager.mPreviousNavigationData = navigationData;
            navigationData.setDistanceToNextManeuver(-1);
            navigationData.setDistanceToAfterNextManeuver(-1);
            navigationData.setTimeToArrival(0);
            navigationData.setDistanceToArrival(-1);
            Context context = turnByTurnManager.applicationContext;
            navigationData.setAddress(context != null ? context.getString(R.string.navigator_rerouting) : null);
            NavigationDataDelegate navigationDataDelegate = turnByTurnManager.dataDelegate;
            if (navigationDataDelegate != null) {
                navigationDataDelegate.onUpdateNavigationData(turnByTurnManager.mCurrentNavigationData, route);
            }
            Waypoint waypoint = new Waypoint(coordinates);
            if (d != null) {
                waypoint.headingInDegrees = Double.valueOf(d.doubleValue());
            }
            if (turnByTurnManager.isGPXRoute) {
                final List<Location> trackPointsList2 = NavigatorMap.INSTANCE.getSharedInstance().getTrackPointsList();
                if (trackPointsList2 != null) {
                    ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(waypoint, new Waypoint(((Location) CollectionsKt.first((List) trackPointsList2)).coordinates));
                    RoutingManager routingManager = turnByTurnManager.routingManager;
                    if (routingManager != null) {
                        routingManager.calculateRoute(arrayListArrayListOf, NavigatorMap.INSTANCE.getSharedInstance().getNavigationOptions(), new CalculateRouteCallback() { // from class: it.dtales.aprilia.navigator.navigation.TurnByTurnManager$$ExternalSyntheticLambda0
                            @Override // com.here.sdk.routing.CalculateRouteCallback
                            public final void onRouteCalculated(RoutingError routingError, List list) {
                                TurnByTurnManager.setupListeners$lambda$2$2$0(this.f$0, trackPointsList2, routingError, list);
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            RoutingManager routingManager2 = turnByTurnManager.routingManager;
            if (routingManager2 == null || (routingEngine = routingManager2.getRoutingEngine()) == null) {
                return;
            }
            routingEngine.returnToRoute(route, waypoint, routeDeviation.lastTraveledSectionIndex, routeDeviation.traveledDistanceOnLastSectionInMeters, new CalculateRouteCallback() { // from class: it.dtales.aprilia.navigator.navigation.TurnByTurnManager$$ExternalSyntheticLambda3
                @Override // com.here.sdk.routing.CalculateRouteCallback
                public final void onRouteCalculated(RoutingError routingError, List list) {
                    TurnByTurnManager.setupListeners$lambda$2$3(this.f$0, routingError, list);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$2$2$0(final TurnByTurnManager turnByTurnManager, List list, RoutingError routingError, List list2) {
        if (routingError != null) {
            Timber.INSTANCE.e(routingError.name(), new Object[0]);
            return;
        }
        List list3 = list2;
        if (list3 == null || list3.isEmpty()) {
            Timber.INSTANCE.d("Empty route", new Object[0]);
            return;
        }
        List<GeoCoordinates> vertices = ((Route) CollectionsKt.first(list2)).getGeometry().vertices;
        Intrinsics.checkNotNullExpressionValue(vertices, "vertices");
        List<GeoCoordinates> list4 = vertices;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        Iterator<T> it2 = list4.iterator();
        while (it2.hasNext()) {
            arrayList.add(new Location((GeoCoordinates) it2.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        arrayList2.addAll(list);
        RoutingManager routingManager = turnByTurnManager.routingManager;
        if (routingManager != null) {
            routingManager.importRoute(arrayList2, NavigatorMap.INSTANCE.getSharedInstance().getNavigationOptions(), new CalculateRouteCallback() { // from class: it.dtales.aprilia.navigator.navigation.TurnByTurnManager$$ExternalSyntheticLambda4
                @Override // com.here.sdk.routing.CalculateRouteCallback
                public final void onRouteCalculated(RoutingError routingError2, List list5) {
                    TurnByTurnManager.setupListeners$lambda$2$2$0$2(this.f$0, routingError2, list5);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$2$2$0$2(TurnByTurnManager turnByTurnManager, RoutingError routingError, List list) {
        Route route;
        turnByTurnManager.isRerouting = false;
        if (routingError == null) {
            if (list == null || (route = (Route) CollectionsKt.firstOrNull(list)) == null) {
                return;
            }
            turnByTurnManager.visualNavigator.setRoute(route);
            return;
        }
        Timber.INSTANCE.d("Rerouting error " + routingError.name(), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$2$3(TurnByTurnManager turnByTurnManager, RoutingError routingError, List list) {
        Route route;
        turnByTurnManager.isRerouting = false;
        if (routingError == null) {
            if (list == null || (route = (Route) CollectionsKt.firstOrNull(list)) == null) {
                return;
            }
            turnByTurnManager.visualNavigator.setRoute(route);
            return;
        }
        Timber.INSTANCE.d("rerouting error " + routingError.name(), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$3(TurnByTurnManager turnByTurnManager) {
        List<Location> trackPointsList;
        Timber.INSTANCE.d("Destination reached. Stopping turn-by-turn navigation.", new Object[0]);
        if (turnByTurnManager.isGPXRoute && ((trackPointsList = NavigatorMap.INSTANCE.getSharedInstance().getTrackPointsList()) == null || trackPointsList.isEmpty())) {
            turnByTurnManager.stopTurnByTurn(true);
        } else {
            turnByTurnManager.stopTurnByTurn(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$4(TurnByTurnManager turnByTurnManager, Milestone milestone, MilestoneStatus milestoneStatus) {
        NavigationDataDelegate navigationDataDelegate;
        Intrinsics.checkNotNullParameter(milestone, "milestone");
        Intrinsics.checkNotNullParameter(milestoneStatus, "milestoneStatus");
        Timber.INSTANCE.d("Milestone updated: " + milestone.waypointIndex + " " + milestoneStatus, new Object[0]);
        int size = NavigatorMap.INSTANCE.getSharedInstance().getWaypointList().size() - 1;
        Integer num = milestone.waypointIndex;
        if (num != null && size == num.intValue()) {
            return;
        }
        if (milestone.waypointIndex == null) {
            Timber.INSTANCE.d("A system defined waypoint was reached at " + milestone.mapMatchedCoordinates, new Object[0]);
            return;
        }
        Integer num2 = milestone.waypointIndex;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            Timber.INSTANCE.d("A user-defined waypoint was reached, index of waypoint: " + iIntValue, new Object[0]);
            Timber.INSTANCE.d("Original coordinates: " + milestone.originalCoordinates, new Object[0]);
            Iterator<T> it2 = turnByTurnManager.navigationDelegates.iterator();
            while (it2.hasNext()) {
                ((NavigationDelegate) it2.next()).onStopoverReached(iIntValue, milestoneStatus);
            }
            NavigationData navigationData = turnByTurnManager.mCurrentNavigationData;
            turnByTurnManager.mPreviousNavigationData = navigationData;
            navigationData.setAddress("Waypoint - " + calculateNextAddress$default(turnByTurnManager, navigationData.getNextManeuver(), navigationData.getAfterNextManeuver(), false, 4, null));
            if (navigationData.getAddressInLatin() != null || !NavigatorUtilsKt.isLatinRoadName(navigationData.getNextManeuver())) {
                navigationData.setAddressInLatin("Waypoint - " + turnByTurnManager.calculateNextAddress(navigationData.getNextManeuver(), navigationData.getAfterNextManeuver(), true));
            }
            navigationData.setNextManeuverIcon(200);
            Route route = turnByTurnManager.visualNavigator.getRoute();
            if (route == null || (navigationDataDelegate = turnByTurnManager.dataDelegate) == null) {
                return;
            }
            navigationDataDelegate.onUpdateNavigationData(turnByTurnManager.mCurrentNavigationData, route);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$5(TurnByTurnManager turnByTurnManager, EventText eventText) {
        Intrinsics.checkNotNullParameter(eventText, "eventText");
        Timber.INSTANCE.d("Voice Text: " + eventText.text, new Object[0]);
        VoiceAssistant voiceAssistant = turnByTurnManager.voiceAssistant;
        if (voiceAssistant != null) {
            String text = eventText.text;
            Intrinsics.checkNotNullExpressionValue(text, "text");
            voiceAssistant.speak(text);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$6(TurnByTurnManager turnByTurnManager, SafetyCameraWarning warning) {
        NavigationDataDelegate navigationDataDelegate;
        Intrinsics.checkNotNullParameter(warning, "warning");
        Timber.INSTANCE.d("Camera warning: " + warning, new Object[0]);
        Timber.INSTANCE.d("Camera type: " + warning.type, new Object[0]);
        Timber.INSTANCE.d("Camera distance Type: " + warning.distanceType, new Object[0]);
        Timber.INSTANCE.d("Camera distance: " + warning.distanceToCameraInMeters, new Object[0]);
        if (warning.distanceType == DistanceType.AHEAD) {
            SafetyCameraType type = warning.type;
            Intrinsics.checkNotNullExpressionValue(type, "type");
            if (turnByTurnManager.isAlterableSafetyCameraType(type)) {
                turnByTurnManager.speedCameraDetected = true;
                NavigationData navigationData = turnByTurnManager.mCurrentNavigationData;
                turnByTurnManager.mPreviousNavigationData = navigationData;
                navigationData.setAfterNextManeuverIcon(204);
                navigationData.setDistanceToAfterNextManeuver((int) warning.distanceToCameraInMeters);
                turnByTurnManager.distanceFromSpeedCameraToArrival = ((double) turnByTurnManager.mCurrentNavigationData.getDistanceToArrival()) - warning.distanceToCameraInMeters;
                Route route = turnByTurnManager.visualNavigator.getRoute();
                if (route == null || (navigationDataDelegate = turnByTurnManager.dataDelegate) == null) {
                    return;
                }
                navigationDataDelegate.onUpdateNavigationData(turnByTurnManager.mCurrentNavigationData, route);
                return;
            }
        }
        turnByTurnManager.speedCameraDetected = false;
        turnByTurnManager.distanceFromSpeedCameraToArrival = 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$7(TurnByTurnManager turnByTurnManager, SpeedLimit speedLimit) {
        NavigationDataDelegate navigationDataDelegate;
        Intrinsics.checkNotNullParameter(speedLimit, "speedLimit");
        Timber.INSTANCE.d("[ST] Speed limit " + speedLimit.speedLimitInMetersPerSecond, new Object[0]);
        Double dEffectiveSpeedLimitInMetersPerSecond = speedLimit.effectiveSpeedLimitInMetersPerSecond();
        int iRoundToInt = dEffectiveSpeedLimitInMetersPerSecond != null ? MathKt.roundToInt(dEffectiveSpeedLimitInMetersPerSecond.doubleValue() * 3.6d) : 0;
        if (iRoundToInt != turnByTurnManager.mCurrentNavigationData.getSpeedLimit()) {
            NavigationData navigationData = turnByTurnManager.mCurrentNavigationData;
            turnByTurnManager.mPreviousNavigationData = navigationData;
            navigationData.setSpeedLimit(iRoundToInt);
            Route route = turnByTurnManager.visualNavigator.getRoute();
            if (route == null || (navigationDataDelegate = turnByTurnManager.dataDelegate) == null) {
                return;
            }
            navigationDataDelegate.onUpdateNavigationData(turnByTurnManager.mCurrentNavigationData, route);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupListeners$lambda$8(TurnByTurnManager turnByTurnManager, ManeuverViewLaneAssistance maneuverViewLaneAssistance) {
        Intrinsics.checkNotNullParameter(maneuverViewLaneAssistance, "maneuverViewLaneAssistance");
        List<Lane> lanesForNextManeuver = maneuverViewLaneAssistance.lanesForNextManeuver;
        Intrinsics.checkNotNullExpressionValue(lanesForNextManeuver, "lanesForNextManeuver");
        turnByTurnManager.logLaneRecommendations(lanesForNextManeuver);
        List<Lane> lanesForNextNextManeuver = maneuverViewLaneAssistance.lanesForNextNextManeuver;
        Intrinsics.checkNotNullExpressionValue(lanesForNextNextManeuver, "lanesForNextNextManeuver");
        if (lanesForNextNextManeuver.isEmpty()) {
            return;
        }
        Timber.INSTANCE.d("Attention, the next next maneuver is very close.", new Object[0]);
        Timber.INSTANCE.d("Please take the following lane(s) after the next maneuver: ", new Object[0]);
        turnByTurnManager.logLaneRecommendations(lanesForNextNextManeuver);
    }

    public final void removeListeners() {
        this.visualNavigator.setRouteProgressListener(null);
        this.visualNavigator.setRouteDeviationListener(null);
        this.visualNavigator.setDestinationReachedListener(null);
        this.visualNavigator.setMilestoneStatusListener(null);
        this.visualNavigator.setEventTextListener(null);
        VoiceAssistant voiceAssistant = this.voiceAssistant;
        if (voiceAssistant != null) {
            voiceAssistant.clearInstance();
        }
    }

    private final void updateGpxProgress(RouteProgress routeProgress) {
        List<Location> list;
        String str;
        SegmentReference segmentReference;
        List<Span> spans;
        List<Section> sections;
        List<Location> trackPointsList = NavigatorMap.INSTANCE.getSharedInstance().getTrackPointsList();
        int i = routeProgress.sectionIndex;
        int i2 = routeProgress.spanIndex;
        Route route = this.visualNavigator.getRoute();
        String str2 = null;
        Section section = (route == null || (sections = route.getSections()) == null) ? null : sections.get(i);
        Span span = (section == null || (spans = section.getSpans()) == null) ? null : spans.get(i2);
        Location myLocation = NavigatorMap.INSTANCE.getSharedInstance().getMyLocation();
        GeoCoordinates geoCoordinates = myLocation != null ? myLocation.coordinates : null;
        if (span != null && (segmentReference = span.getSegmentReference()) != null) {
            str2 = segmentReference.segmentId;
        }
        Set<String> segmentIds = NavigatorMap.INSTANCE.getSharedInstance().getSegmentIds();
        Route importedGpxRoute = NavigatorMap.INSTANCE.getSharedInstance().getImportedGpxRoute();
        Set<String> set = segmentIds;
        if (set == null || set.isEmpty() || (list = trackPointsList) == null || list.isEmpty() || trackPointsList.size() < 2 || (str = str2) == null || str.length() == 0 || importedGpxRoute == null || geoCoordinates == null) {
            return;
        }
        boolean zContains = segmentIds.contains(str2);
        GeoCoordinates coordinates = ((Location) CollectionsKt.first((List) trackPointsList)).coordinates;
        Intrinsics.checkNotNullExpressionValue(coordinates, "coordinates");
        double dDistanceTo = geoCoordinates.distanceTo(coordinates);
        if (zContains) {
            if (dDistanceTo > 200.0d) {
                NavigatorMap.INSTANCE.getSharedInstance().setTrackPointsList(removeTravelledGpxLocations(((int) importedGpxRoute.getGeometry().getNearestIndexTo(geoCoordinates)) - this.droppedTrackPoints));
            } else {
                NavigatorMap.INSTANCE.getSharedInstance().setTrackPointsList(removeTravelledGpxLocations(geoCoordinates));
            }
        }
    }

    private final List<Location> removeTravelledGpxLocations(int index) {
        Timber.INSTANCE.d("[GA] Gpx points catchup removal", new Object[0]);
        List<Location> trackPointsList = NavigatorMap.INSTANCE.getSharedInstance().getTrackPointsList();
        List<Location> list = trackPointsList;
        if (list == null || list.isEmpty() || index <= 0 || index >= trackPointsList.size()) {
            Timber.INSTANCE.d("[GA] Returning empty list index " + index + " and trackpoints size " + (trackPointsList != null ? Integer.valueOf(trackPointsList.size()) : null), new Object[0]);
            return CollectionsKt.emptyList();
        }
        Timber.INSTANCE.d("[GA] Returning the sublist of points", new Object[0]);
        int i = index + 1;
        if (i < trackPointsList.size() - 1) {
            List<Location> listSubList = trackPointsList.subList(i, trackPointsList.size() - 1);
            Timber.INSTANCE.d("[GA] Original trackpoints size " + trackPointsList.size() + " New trackpoints size " + listSubList.size(), new Object[0]);
            this.droppedTrackPoints = this.droppedTrackPoints + (trackPointsList.size() - listSubList.size());
            Timber.INSTANCE.d("[GA] Dropped points " + this.droppedTrackPoints, new Object[0]);
            return listSubList;
        }
        return CollectionsKt.emptyList();
    }

    private final List<Location> removeTravelledGpxLocations(GeoCoordinates currCoordinates) {
        Timber.INSTANCE.d("[GA] Gpx points iterative removal", new Object[0]);
        List<Location> trackPointsList = NavigatorMap.INSTANCE.getSharedInstance().getTrackPointsList();
        List<Location> list = trackPointsList;
        if (list == null || list.isEmpty()) {
            Timber.INSTANCE.d("[GA] Returning empty list", new Object[0]);
            return CollectionsKt.emptyList();
        }
        double dCalculateDynamicDistanceThreshold = calculateDynamicDistanceThreshold(1.5d);
        Timber.INSTANCE.d("[GA] Dynamic range " + dCalculateDynamicDistanceThreshold, new Object[0]);
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (Object obj : trackPointsList) {
            if (z) {
                arrayList.add(obj);
            } else if (currCoordinates.distanceTo(((Location) obj).coordinates) >= dCalculateDynamicDistanceThreshold) {
                arrayList.add(obj);
                z = true;
            }
        }
        ArrayList arrayList2 = arrayList;
        Timber.INSTANCE.d("[GA] Original list size " + trackPointsList.size() + " new list size " + arrayList2.size(), new Object[0]);
        this.droppedTrackPoints = this.droppedTrackPoints + (trackPointsList.size() - arrayList2.size());
        Timber.INSTANCE.d("[GA] Dropped points " + this.droppedTrackPoints, new Object[0]);
        return arrayList2;
    }

    private final double calculateDynamicDistanceThreshold(double seconds) {
        Double d;
        Location myLocation = NavigatorMap.INSTANCE.getSharedInstance().getMyLocation();
        if (myLocation == null || (d = myLocation.speedInMetersPerSecond) == null) {
            return 10.0d;
        }
        double dDoubleValue = seconds * d.doubleValue();
        if (dDoubleValue < 10.0d) {
            return 10.0d;
        }
        return dDoubleValue;
    }

    private final double adjustDeviationThresholdBasedOnAccuracy(Location location) {
        Double d;
        Double d2;
        double dDoubleValue = (location == null || (d2 = location.speedInMetersPerSecond) == null) ? 0.0d : d2.doubleValue();
        double dDoubleValue2 = (location == null || (d = location.horizontalAccuracyInMeters) == null) ? 0.0d : d.doubleValue();
        if (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) {
            return 30.0d;
        }
        return ((Math.max(dDoubleValue, 0.0d) * 1.0d) + 30.0d) * ((dDoubleValue2 > 0.0d ? 1 : (dDoubleValue2 == 0.0d ? 0 : -1)) > 0 ? Math.min(dDoubleValue2 / 10.0d, 2.0d) : 1.0d);
    }

    private final void logLaneRecommendations(List<Lane> lanes) {
        int i = 0;
        for (Lane lane : lanes) {
            int i2 = i + 1;
            if (lane.recommendationState == LaneRecommendationState.RECOMMENDED) {
                Timber.INSTANCE.d("Lane " + i + " leads to next maneuver, but not to the next next maneuver.", new Object[0]);
            }
            if (lane.recommendationState == LaneRecommendationState.HIGHLY_RECOMMENDED) {
                Timber.INSTANCE.d("Lane " + i + " leads to next maneuver and eventually to the next next maneuver.", new Object[0]);
            }
            if (lane.recommendationState == LaneRecommendationState.NOT_RECOMMENDED) {
                Timber.INSTANCE.d("Do not take lane " + i + " to follow the route.", new Object[0]);
            }
            i = i2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0233  */
    /* JADX WARN: Code duplicated, block: B:77:0x0238  */
    /* JADX WARN: Code duplicated, block: B:85:0x026a  */
    /* JADX WARN: Code duplicated, block: B:87:0x027a  */
    private final void updateNavigationData(RouteProgress routeProgress) {
        Maneuver maneuver;
        int i;
        int i2;
        Maneuver maneuver2;
        int iExitNumberForRoundabout;
        int i3;
        int iCalculateDistanceBetweenManeuver;
        Maneuver maneuver3;
        ManeuverAction action;
        int iExitNumberForRoundabout2;
        NavigationDataDelegate navigationDataDelegate;
        ManeuverAction action2;
        ManeuverAction action3;
        Timber.INSTANCE.d("TurnByTurn updateNavigationData", new Object[0]);
        List<SectionProgress> sectionProgress = routeProgress.sectionProgress;
        Intrinsics.checkNotNullExpressionValue(sectionProgress, "sectionProgress");
        SectionProgress sectionProgress2 = sectionProgress.get(sectionProgress.size() - 1);
        long seconds = sectionProgress2.remainingDuration.toSeconds();
        int i4 = sectionProgress2.remainingDistanceInMeters;
        List<ManeuverProgress> maneuverProgress = routeProgress.maneuverProgress;
        Intrinsics.checkNotNullExpressionValue(maneuverProgress, "maneuverProgress");
        ManeuverProgress maneuverProgress2 = maneuverProgress.get(0);
        ManeuverProgress maneuverProgress3 = maneuverProgress.size() < 2 ? null : maneuverProgress.get(1);
        if (maneuverProgress2 != null) {
            maneuver = this.visualNavigator.getManeuver(maneuverProgress2.maneuverIndex);
            Timber.INSTANCE.d("[TBTM] Next maneuever " + (maneuver != null ? maneuver.getText() : null) + " " + ((maneuver == null || (action3 = maneuver.getAction()) == null) ? null : action3.name()), new Object[0]);
            i = maneuverProgress2.remainingDistanceInMeters;
        } else {
            maneuver = null;
            i = -1;
        }
        if (maneuverProgress3 != null) {
            Maneuver maneuver4 = this.visualNavigator.getManeuver(maneuverProgress3.maneuverIndex);
            Timber.INSTANCE.d("[TBTM] After next maneuever " + (maneuver4 != null ? maneuver4.getText() : null) + " " + ((maneuver4 == null || (action2 = maneuver4.getAction()) == null) ? null : action2.name()), new Object[0]);
            i2 = maneuverProgress3.remainingDistanceInMeters;
            maneuver2 = maneuver4;
        } else {
            i2 = -1;
            maneuver2 = null;
        }
        NavigationData navigationData = this.mCurrentNavigationData;
        this.mPreviousNavigationData = navigationData;
        navigationData.setNextManeuver(maneuver);
        navigationData.setAfterNextManeuver(maneuver2);
        if (maneuver2 != null && (ArraysKt.contains(roundaboutRHIconArray, maneuver2.getAction()) || ArraysKt.contains(roundaboutLHIconArray, maneuver2.getAction()))) {
            iExitNumberForRoundabout = exitNumberForRoundabout(maneuver2);
        } else {
            iExitNumberForRoundabout = exitNumberForRoundabout(maneuver);
        }
        navigationData.setRoundAboutExitNumber(iExitNumberForRoundabout);
        navigationData.setRerouting(this.isRerouting);
        Maneuver maneuver5 = maneuver;
        navigationData.setNextManeuverIcon(getApplicationManeuverIcon$default(this, maneuver5, Integer.valueOf(maneuverProgress2.maneuverIndex), 0, 4, null));
        if (navigationData.getNextManeuverIcon() == 201) {
            navigationData.setAfterNextManeuverIcon(0);
            navigationData.setDistanceToAfterNextManeuver(-1);
            if (i >= GO_STRAIGHT_DISTANCE_END) {
                navigationData.setNextManeuverIcon(1);
                navigationData.setAfterNextManeuverIcon(201);
                navigationData.setDistanceToAfterNextManeuver(i);
            }
        } else if (this.speedCameraDetected) {
            Timber.INSTANCE.d("Camera write icon and distance", new Object[0]);
            navigationData.setAfterNextManeuverIcon(204);
            navigationData.setDistanceToAfterNextManeuver(Math.max(0, (int) (((double) i4) - this.distanceFromSpeedCameraToArrival)));
            Timber.INSTANCE.d("Camera distance calced " + navigationData.getDistanceToAfterNextManeuver(), new Object[0]);
        } else if (i >= 2000) {
            navigationData.setNextManeuverIcon(1);
            navigationData.setAfterNextManeuverIcon(0);
            navigationData.setDistanceToAfterNextManeuver(-1);
            Timber.INSTANCE.d("After Next Maneuver Icon: " + navigationData.getAfterNextManeuverIcon(), new Object[0]);
        } else {
            Integer numValueOf = maneuverProgress3 != null ? Integer.valueOf(maneuverProgress3.maneuverIndex) : null;
            Timber.INSTANCE.d("[TBTM] Originall Afternext maneuevr index " + numValueOf, new Object[0]);
            Timber.INSTANCE.d("[TBTM] Skipping roundabout exit", new Object[0]);
            if (maneuver2 != null) {
                ManeuverAction[] maneuverActionArr = roundaboutRHIconArray;
                if (ArraysKt.contains(maneuverActionArr, maneuver2.getAction()) || ArraysKt.contains(roundaboutLHIconArray, maneuver2.getAction())) {
                    int i5 = maneuverProgress3 != null ? maneuverProgress3.maneuverIndex : 0;
                    int i6 = i5 + 1;
                    if (this.visualNavigator.getRoute() != null) {
                        Route route = this.visualNavigator.getRoute();
                        Intrinsics.checkNotNull(route);
                        Maneuver maneuver6 = this.visualNavigator.getManeuver(i6);
                        Intrinsics.checkNotNull(maneuver6);
                        iCalculateDistanceBetweenManeuver = ((int) calculateDistanceBetweenManeuver(route, maneuver2, maneuver6)) + (maneuverProgress3 != null ? maneuverProgress3.remainingDistanceInMeters : 0);
                    } else {
                        if (maneuverProgress3 != null) {
                            iCalculateDistanceBetweenManeuver = maneuverProgress3.remainingDistanceInMeters;
                        } else {
                            i2 = 0;
                        }
                        Timber.INSTANCE.d("[TBTM] Afternext maneuevr index " + i6, new Object[0]);
                        Integer numValueOf2 = Integer.valueOf(i6);
                        maneuver3 = this.visualNavigator.getManeuver(i6);
                        Timber.Companion companion = Timber.INSTANCE;
                        if (maneuver3 != null) {
                            action = maneuver3.getAction();
                        } else {
                            action = null;
                        }
                        companion.d("[TBTM] Afternext maneuevr " + action, new Object[0]);
                        if (maneuver3 == null && (ArraysKt.contains(maneuverActionArr, maneuver3.getAction()) || ArraysKt.contains(roundaboutLHIconArray, maneuver3.getAction()))) {
                            iExitNumberForRoundabout2 = exitNumberForRoundabout(maneuver3);
                        } else {
                            iExitNumberForRoundabout2 = exitNumberForRoundabout(this.visualNavigator.getManeuver(i5 + 2));
                        }
                        i3 = iExitNumberForRoundabout2;
                        maneuver2 = maneuver3;
                        numValueOf = numValueOf2;
                    }
                    i2 = iCalculateDistanceBetweenManeuver;
                    Timber.INSTANCE.d("[TBTM] Afternext maneuevr index " + i6, new Object[0]);
                    Integer numValueOf3 = Integer.valueOf(i6);
                    maneuver3 = this.visualNavigator.getManeuver(i6);
                    Timber.Companion companion2 = Timber.INSTANCE;
                    if (maneuver3 != null) {
                        action = maneuver3.getAction();
                    } else {
                        action = null;
                    }
                    companion2.d("[TBTM] Afternext maneuevr " + action, new Object[0]);
                    if (maneuver3 == null) {
                        iExitNumberForRoundabout2 = exitNumberForRoundabout(this.visualNavigator.getManeuver(i5 + 2));
                    } else {
                        iExitNumberForRoundabout2 = exitNumberForRoundabout(this.visualNavigator.getManeuver(i5 + 2));
                    }
                    i3 = iExitNumberForRoundabout2;
                    maneuver2 = maneuver3;
                    numValueOf = numValueOf3;
                } else {
                    i3 = 0;
                }
            } else {
                i3 = 0;
            }
            Timber.INSTANCE.d("[TBTM] Afternext maneuevr index after if " + numValueOf, new Object[0]);
            navigationData.setAfterNextManeuverIcon(getApplicationManeuverIcon(maneuver2, numValueOf, i3));
            Timber.INSTANCE.d("[TBTM] Afternext maneuevr icon " + navigationData.getAfterNextManeuverIcon(), new Object[0]);
            if (i2 == -1) {
                i2 = i;
            }
            navigationData.setDistanceToAfterNextManeuver(i2);
            Timber.INSTANCE.d("[TBTM] Afternext maneuevr distancer " + navigationData.getDistanceToAfterNextManeuver(), new Object[0]);
        }
        Maneuver maneuver7 = maneuver2;
        navigationData.setDistanceToNextManeuver(i);
        navigationData.setTimeToArrival(((int) seconds) / 60);
        navigationData.setDistanceToArrival(i4);
        String str = this.mDestinationAddress;
        if (str == null) {
            str = "";
        }
        int i7 = i;
        navigationData.setAddress(getAddressFromCurrentManeuver$default(this, maneuver5, maneuver7, str, i7, false, 16, null));
        if (maneuver5 == null || !NavigatorUtilsKt.isLatinRoadName(maneuver5)) {
            String str2 = this.mDestinationAddressInLatin;
            if (str2 == null) {
                str2 = "";
            }
            navigationData.setAddressInLatin(getAddressFromCurrentManeuver(maneuver5, maneuver7, str2, i7, true));
        }
        this.mCurrentNavigationData.setDestinationAddress(this.mDestinationAddress);
        Timber.INSTANCE.d("[TBTM] Maneuver address " + navigationData.getAddress() + " in latin " + navigationData.getAddressInLatin(), new Object[0]);
        Timber.INSTANCE.d("[TBTM] Next Maneuver Icon: " + navigationData.getNextManeuverIcon() + " - Distance: " + navigationData.getDistanceToNextManeuver(), new Object[0]);
        Timber.INSTANCE.d("[TBTM] After Next Maneuver Icon: " + navigationData.getAfterNextManeuverIcon() + " - Distance: " + navigationData.getDistanceToAfterNextManeuver(), new Object[0]);
        Timber.INSTANCE.d("ETA: " + seconds + ", destination: " + this.mDestinationAddressInLatin + ", address: " + navigationData.getAddress() + ", address in Latin: " + navigationData.getAddressInLatin() + ", timeToArrival: " + navigationData.getTimeToArrival() + ", distanceToArrival: " + navigationData.getDistanceToArrival() + ",distanceToNextManeuver: " + navigationData.getDistanceToNextManeuver(), new Object[0]);
        Route route2 = this.visualNavigator.getRoute();
        if (route2 == null || (navigationDataDelegate = this.dataDelegate) == null) {
            return;
        }
        navigationDataDelegate.onUpdateNavigationData(this.mCurrentNavigationData, route2);
    }

    static /* synthetic */ String getAddressFromCurrentManeuver$default(TurnByTurnManager turnByTurnManager, Maneuver maneuver, Maneuver maneuver2, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            z = false;
        }
        return turnByTurnManager.getAddressFromCurrentManeuver(maneuver, maneuver2, str, i, z);
    }

    private final String getAddressFromCurrentManeuver(Maneuver currentManeuver, Maneuver nextManeuver, String defaultValue, int distanceToNextManeuver, boolean getLatinAddress) {
        Locale locale;
        Maneuver maneuver;
        Locale latinLocale;
        if (getLatinAddress && ((locale = this.tempPreferredLocale) == null || Intrinsics.areEqual(locale, Locale.getDefault()))) {
            if (currentManeuver == null || !NavigatorUtilsKt.hasNames(currentManeuver)) {
                maneuver = (nextManeuver == null || !NavigatorUtilsKt.hasNames(nextManeuver)) ? null : nextManeuver;
            } else {
                maneuver = currentManeuver;
            }
            if (maneuver == null || (latinLocale = NavigatorUtilsKt.getLatinLocale(maneuver)) == null) {
                latinLocale = Locale.getDefault();
            }
            this.tempPreferredLocale = latinLocale;
        } else if (!getLatinAddress) {
            this.tempPreferredLocale = Locale.getDefault();
        }
        List<Locale> listListOf = CollectionsKt.listOf(this.tempPreferredLocale);
        if (getLatinAddress) {
            Timber.INSTANCE.d("[Gas Station] " + this.tempPreferredLocale, new Object[0]);
        }
        if (currentManeuver == null) {
            return defaultValue == null ? "" : defaultValue;
        }
        if (distanceToNextManeuver > 2000) {
            return calculateRoadName(currentManeuver, nextManeuver, getLatinAddress);
        }
        if (currentManeuver.getAction() == ManeuverAction.ARRIVE) {
            if (this.mCurrentNavigationData.getNextManeuverIcon() != 201) {
                return calculateRoadName(currentManeuver, nextManeuver, getLatinAddress);
            }
            return String.valueOf(defaultValue);
        }
        if (currentManeuver.getAction() != ManeuverAction.RIGHT_EXIT && currentManeuver.getAction() != ManeuverAction.LEFT_EXIT) {
            return calculateNextAddress(null, nextManeuver, getLatinAddress);
        }
        String str = "" + currentManeuver.getExitSignTexts().getPreferredValueForLocales(listListOf);
        String strCalculateNextAddress = calculateNextAddress(currentManeuver, nextManeuver, getLatinAddress);
        if (strCalculateNextAddress.length() > 0) {
            str = str + strCalculateNextAddress;
        }
        Timber.INSTANCE.d("Calculated Address: " + str, new Object[0]);
        return str;
    }

    static /* synthetic */ String calculateNextAddress$default(TurnByTurnManager turnByTurnManager, Maneuver maneuver, Maneuver maneuver2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return turnByTurnManager.calculateNextAddress(maneuver, maneuver2, z);
    }

    private final String calculateNextAddress(Maneuver nextManeuver, Maneuver afterNextManeuver, boolean getLatinAddress) {
        String str;
        String str2;
        String str3;
        RoadTexts nextRoadTexts;
        LocalizedRoadNumbers localizedRoadNumbers;
        RoadTexts nextRoadTexts2;
        LocalizedTexts localizedTexts;
        RoadTexts roadTexts;
        LocalizedRoadNumbers localizedRoadNumbers2;
        RoadTexts roadTexts2;
        LocalizedTexts localizedTexts2;
        RoadTexts roadTexts3;
        LocalizedRoadNumbers localizedRoadNumbers3;
        RoadTexts roadTexts4;
        LocalizedTexts localizedTexts3;
        Locale locale;
        Maneuver maneuver;
        Locale latinLocale;
        Timber.INSTANCE.d("calculate next address", new Object[0]);
        String preferredValueForLocales = null;
        if (getLatinAddress && ((locale = this.tempPreferredLocale) == null || Intrinsics.areEqual(locale, Locale.getDefault()))) {
            if (nextManeuver == null || !NavigatorUtilsKt.hasNames(nextManeuver)) {
                maneuver = (afterNextManeuver == null || !NavigatorUtilsKt.hasNames(afterNextManeuver)) ? null : afterNextManeuver;
            } else {
                maneuver = nextManeuver;
            }
            if (maneuver == null || (latinLocale = NavigatorUtilsKt.getLatinLocale(maneuver)) == null) {
                latinLocale = Locale.getDefault();
            }
            this.tempPreferredLocale = latinLocale;
        } else if (!getLatinAddress) {
            this.tempPreferredLocale = Locale.getDefault();
        }
        List<Locale> listListOf = CollectionsKt.listOf(this.tempPreferredLocale);
        if (getLatinAddress) {
            Timber.INSTANCE.d("[Gas Station] " + this.tempPreferredLocale, new Object[0]);
        }
        String preferredValueForLocales2 = (nextManeuver == null || (roadTexts4 = nextManeuver.getRoadTexts()) == null || (localizedTexts3 = roadTexts4.names) == null) ? null : localizedTexts3.getPreferredValueForLocales(listListOf);
        String preferredValueForLocales3 = (nextManeuver == null || (roadTexts3 = nextManeuver.getRoadTexts()) == null || (localizedRoadNumbers3 = roadTexts3.numbersWithDirection) == null) ? null : localizedRoadNumbers3.getPreferredValueForLocales(listListOf);
        String preferredValueForLocales4 = (afterNextManeuver == null || (roadTexts2 = afterNextManeuver.getRoadTexts()) == null || (localizedTexts2 = roadTexts2.names) == null) ? null : localizedTexts2.getPreferredValueForLocales(listListOf);
        String preferredValueForLocales5 = (afterNextManeuver == null || (roadTexts = afterNextManeuver.getRoadTexts()) == null || (localizedRoadNumbers2 = roadTexts.numbersWithDirection) == null) ? null : localizedRoadNumbers2.getPreferredValueForLocales(listListOf);
        String preferredValueForLocales6 = (afterNextManeuver == null || (nextRoadTexts2 = afterNextManeuver.getNextRoadTexts()) == null || (localizedTexts = nextRoadTexts2.names) == null) ? null : localizedTexts.getPreferredValueForLocales(listListOf);
        if (afterNextManeuver != null && (nextRoadTexts = afterNextManeuver.getNextRoadTexts()) != null && (localizedRoadNumbers = nextRoadTexts.numbersWithDirection) != null) {
            preferredValueForLocales = localizedRoadNumbers.getPreferredValueForLocales(listListOf);
        }
        String str4 = preferredValueForLocales2;
        if (str4 != null && str4.length() != 0 && (str3 = preferredValueForLocales3) != null && str3.length() != 0) {
            return preferredValueForLocales3 + " - " + preferredValueForLocales2;
        }
        if (str4 != null && str4.length() != 0) {
            return preferredValueForLocales2;
        }
        String str5 = preferredValueForLocales3;
        if (str5 != null && str5.length() != 0) {
            return preferredValueForLocales3;
        }
        String str6 = preferredValueForLocales4;
        if (str6 != null && str6.length() != 0 && (str2 = preferredValueForLocales5) != null && str2.length() != 0) {
            return preferredValueForLocales5 + " - " + preferredValueForLocales4;
        }
        if (str6 != null && str6.length() != 0) {
            return preferredValueForLocales4;
        }
        String str7 = preferredValueForLocales5;
        if (str7 != null && str7.length() != 0) {
            return preferredValueForLocales5;
        }
        String str8 = preferredValueForLocales6;
        if (str8 != null && str8.length() != 0 && (str = preferredValueForLocales) != null && str.length() != 0) {
            return preferredValueForLocales + " - " + preferredValueForLocales6;
        }
        if (str8 != null && str8.length() != 0) {
            return preferredValueForLocales6;
        }
        String str9 = preferredValueForLocales;
        return (str9 == null || str9.length() == 0) ? "" : preferredValueForLocales;
    }

    static /* synthetic */ String calculateRoadName$default(TurnByTurnManager turnByTurnManager, Maneuver maneuver, Maneuver maneuver2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return turnByTurnManager.calculateRoadName(maneuver, maneuver2, z);
    }

    private final String calculateRoadName(Maneuver nextManeuver, Maneuver afterNextManeuver, boolean getLatinAddress) {
        String str;
        String str2;
        RoadTexts roadTexts;
        LocalizedRoadNumbers localizedRoadNumbers;
        RoadTexts roadTexts2;
        LocalizedTexts localizedTexts;
        RoadTexts roadTexts3;
        LocalizedRoadNumbers localizedRoadNumbers2;
        RoadTexts roadTexts4;
        LocalizedTexts localizedTexts2;
        Locale locale;
        Maneuver maneuver;
        Locale latinLocale;
        Timber.INSTANCE.d("calculate road name", new Object[0]);
        String preferredValueForLocales = null;
        if (getLatinAddress && ((locale = this.tempPreferredLocale) == null || Intrinsics.areEqual(locale, Locale.getDefault()))) {
            if (nextManeuver == null || !NavigatorUtilsKt.hasNames(nextManeuver)) {
                maneuver = (afterNextManeuver == null || !NavigatorUtilsKt.hasNames(afterNextManeuver)) ? null : afterNextManeuver;
            } else {
                maneuver = nextManeuver;
            }
            if (maneuver == null || (latinLocale = NavigatorUtilsKt.getLatinLocale(maneuver)) == null) {
                latinLocale = Locale.getDefault();
            }
            this.tempPreferredLocale = latinLocale;
        } else if (!getLatinAddress) {
            this.tempPreferredLocale = Locale.getDefault();
        }
        List<Locale> listListOf = CollectionsKt.listOf(this.tempPreferredLocale);
        if (getLatinAddress) {
            Timber.INSTANCE.d("[Gas Station] " + this.tempPreferredLocale, new Object[0]);
        }
        String preferredValueForLocales2 = (nextManeuver == null || (roadTexts4 = nextManeuver.getRoadTexts()) == null || (localizedTexts2 = roadTexts4.names) == null) ? null : localizedTexts2.getPreferredValueForLocales(listListOf);
        String preferredValueForLocales3 = (nextManeuver == null || (roadTexts3 = nextManeuver.getRoadTexts()) == null || (localizedRoadNumbers2 = roadTexts3.numbersWithDirection) == null) ? null : localizedRoadNumbers2.getPreferredValueForLocales(listListOf);
        String preferredValueForLocales4 = (afterNextManeuver == null || (roadTexts2 = afterNextManeuver.getRoadTexts()) == null || (localizedTexts = roadTexts2.names) == null) ? null : localizedTexts.getPreferredValueForLocales(listListOf);
        if (afterNextManeuver != null && (roadTexts = afterNextManeuver.getRoadTexts()) != null && (localizedRoadNumbers = roadTexts.numbersWithDirection) != null) {
            preferredValueForLocales = localizedRoadNumbers.getPreferredValueForLocales(listListOf);
        }
        String str3 = preferredValueForLocales2;
        if (str3 != null && str3.length() != 0 && (str2 = preferredValueForLocales3) != null && str2.length() != 0) {
            return preferredValueForLocales3 + "-" + preferredValueForLocales2;
        }
        if (str3 != null && str3.length() != 0) {
            return preferredValueForLocales2;
        }
        String str4 = preferredValueForLocales3;
        if (str4 != null && str4.length() != 0) {
            return preferredValueForLocales3;
        }
        String str5 = preferredValueForLocales4;
        if (str5 != null && str5.length() != 0 && (str = preferredValueForLocales) != null && str.length() != 0) {
            return preferredValueForLocales + "-" + preferredValueForLocales4;
        }
        if (str5 != null && str5.length() != 0) {
            return preferredValueForLocales4;
        }
        String str6 = preferredValueForLocales;
        return (str6 == null || str6.length() == 0) ? "" : preferredValueForLocales;
    }

    private final double calculateDistanceBetweenManeuver(Route route, Maneuver maneuver, Maneuver nextManeuver) {
        int nearestIndexTo = (int) route.getGeometry().getNearestIndexTo(maneuver.getCoordinates());
        int nearestIndexTo2 = (int) route.getGeometry().getNearestIndexTo(nextManeuver.getCoordinates());
        List<GeoCoordinates> vertices = route.getGeometry().vertices;
        Intrinsics.checkNotNullExpressionValue(vertices, "vertices");
        IntRange intRange = new IntRange(nearestIndexTo, nearestIndexTo2);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it2 = intRange.iterator();
        while (it2.hasNext()) {
            arrayList.add(vertices.get(((IntIterator) it2).nextInt()));
        }
        ArrayList arrayList2 = arrayList;
        Iterator<Integer> it3 = new IntRange(1, CollectionsKt.getIndices(arrayList2).getLast()).iterator();
        double dDistanceTo = 0.0d;
        while (it3.hasNext()) {
            int iNextInt = ((IntIterator) it3).nextInt();
            dDistanceTo += ((GeoCoordinates) arrayList2.get(iNextInt - 1)).distanceTo((GeoCoordinates) arrayList2.get(iNextInt));
        }
        return dDistanceTo;
    }

    private final void setupVoiceGuidance(Context context) {
        VoiceAssistant sharedInstance = VoiceAssistant.INSTANCE.getSharedInstance(context);
        this.voiceAssistant = sharedInstance;
        if (sharedInstance != null) {
            sharedInstance.addListener(new VoiceAssistant.VoiceAssistantListener() { // from class: it.dtales.aprilia.navigator.navigation.TurnByTurnManager.setupVoiceGuidance.1
                @Override // it.dtales.aprilia.navigator.navigation.VoiceAssistant.VoiceAssistantListener
                public void onInitSuccess() {
                    Locale defaultLanguage;
                    TurnByTurnManager turnByTurnManager = TurnByTurnManager.this;
                    List<LanguageCode> availableLanguagesForManeuverNotifications = VisualNavigator.getAvailableLanguagesForManeuverNotifications();
                    Intrinsics.checkNotNullExpressionValue(availableLanguagesForManeuverNotifications, "getAvailableLanguagesForManeuverNotifications(...)");
                    VoiceAssistant voiceAssistant = TurnByTurnManager.this.voiceAssistant;
                    if (voiceAssistant == null || (defaultLanguage = voiceAssistant.getDefaultLanguage()) == null) {
                        defaultLanguage = Locale.getDefault();
                    }
                    Intrinsics.checkNotNull(defaultLanguage);
                    turnByTurnManager.setTtsLanguageCode(turnByTurnManager.getPreferredLanguageCodeForDevice(availableLanguagesForManeuverNotifications, defaultLanguage));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LanguageCode getPreferredLanguageCodeForDevice(List<? extends LanguageCode> supportedVoiceSkins, Locale defaultLanguage) {
        Locale navigationLanguage = PersistentPreferences.INSTANCE.getNavigationLanguage();
        if (navigationLanguage != null) {
            defaultLanguage = navigationLanguage;
        }
        VoiceAssistant voiceAssistant = this.voiceAssistant;
        if (voiceAssistant != null && !voiceAssistant.isLanguageAvailable(defaultLanguage)) {
            Timber.INSTANCE.w("TextToSpeech engine does not support: " + defaultLanguage + ", falling back to EN_US.", new Object[0]);
            defaultLanguage = new Locale("en", "US");
        }
        LanguageCode languageCode = LanguageCodeConverter.INSTANCE.getLanguageCode(defaultLanguage);
        if (!supportedVoiceSkins.contains(languageCode)) {
            Timber.INSTANCE.d("No voice skins available for " + languageCode + ", falling back to EN_US.", new Object[0]);
            languageCode = LanguageCode.EN_US;
        }
        Timber.INSTANCE.d("GET TTS LANGUAGE " + languageCode, new Object[0]);
        return languageCode;
    }

    private final void setVoiceAssistantLanguage(LanguageCode languageCode) {
        this.visualNavigator.setManeuverNotificationOptions(new ManeuverNotificationOptions(languageCode, this.unitSystem));
        Timber.INSTANCE.d("LanguageCode for maneuver notifications: " + languageCode, new Object[0]);
        Locale locale = LanguageCodeConverter.INSTANCE.getLocale(languageCode);
        VoiceAssistant voiceAssistant = this.voiceAssistant;
        if (voiceAssistant != null) {
            voiceAssistant.setLanguage(locale);
        }
    }

    private final int exitNumberForRoundabout(Maneuver maneuver) {
        if (maneuver == null) {
            return 0;
        }
        boolean zContains = ArraysKt.contains(roundaboutRHIconArray, maneuver.getAction());
        boolean zContains2 = ArraysKt.contains(roundaboutLHIconArray, maneuver.getAction());
        if (!zContains && !zContains2) {
            return 0;
        }
        int i = ManeuverAction.RIGHT_ROUNDABOUT_EXIT1.value;
        if (zContains2) {
            i = ManeuverAction.LEFT_ROUNDABOUT_EXIT1.value;
        }
        return (maneuver.getAction().value - i) + 1;
    }

    static /* synthetic */ int getApplicationManeuverIcon$default(TurnByTurnManager turnByTurnManager, Maneuver maneuver, Integer num, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return turnByTurnManager.getApplicationManeuverIcon(maneuver, num, i);
    }

    private final int getApplicationManeuverIcon(Maneuver maneuver, Integer maneuverIndex, int roundaboutExitNumber) {
        ManeuverAction action;
        Timber.Companion companion = Timber.INSTANCE;
        Integer numValueOf = null;
        ManeuverAction action2 = maneuver != null ? maneuver.getAction() : null;
        if (maneuver != null && (action = maneuver.getAction()) != null) {
            numValueOf = Integer.valueOf(action.value);
        }
        companion.d("[TBTM] Get Maneuver icon for " + maneuverIndex + " with action " + action2 + " (" + numValueOf + Constants.CLOSER, new Object[0]);
        if (this.isRerouting) {
            return 203;
        }
        if (maneuver == null) {
            return 200;
        }
        if (maneuver.getAction().value > 0) {
            this.startingNavigation = false;
        }
        if (this.startingNavigation || maneuver.getAction().value == ManeuverAction.DEPART.value) {
            return 200;
        }
        if (maneuver.getAction().value == ManeuverAction.ARRIVE.value) {
            return checkIfLastManeuver(maneuverIndex) ? 201 : 200;
        }
        ManeuverAction action3 = maneuver.getAction();
        Intrinsics.checkNotNullExpressionValue(action3, "getAction(...)");
        return getIconIdForDashboard(action3, maneuver.getRoundaboutAngleInDegrees(), roundaboutExitNumber);
    }

    private final boolean checkIfLastManeuver(Integer maneuverIndex) {
        int size;
        List<Section> sections;
        Route route = this.mCurrentRoute;
        if (route == null || (sections = route.getSections()) == null) {
            size = 0;
        } else {
            Iterator<T> it2 = sections.iterator();
            size = 0;
            while (it2.hasNext()) {
                size += ((Section) it2.next()).getManeuvers().size();
            }
        }
        Timber.INSTANCE.d("checkIfLastManeuver totalMan = " + size, new Object[0]);
        boolean z = maneuverIndex != null && maneuverIndex.intValue() == size - 1;
        Timber.INSTANCE.d("checkIfLastManeuver result = " + z, new Object[0]);
        return z;
    }

    private final int getIconIdForDashboard(ManeuverAction action, Double roundaboutAngle, int roundaboutExitNumber) {
        int i = WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
        if (i == 1) {
            return 200;
        }
        if (i == 2) {
            return 201;
        }
        if (i == 3) {
            return 3;
        }
        if (i == 4) {
            return 12;
        }
        if (i == 5) {
            return 11;
        }
        if (i == 6) {
            return 10;
        }
        if (i == 7) {
            return 1;
        }
        if (i == 8) {
            return 5;
        }
        if (i == 9) {
            return 6;
        }
        if (i == 10) {
            return 7;
        }
        if (i == 11) {
            return 2;
        }
        if (i == 12) {
            return 16;
        }
        if (i == 13) {
            return 15;
        }
        if (i == 14) {
            return 14;
        }
        if (i == 15) {
            return 13;
        }
        if (i == 16) {
            return 9;
        }
        if (i == 17) {
            return 8;
        }
        if (i == 18) {
            return 4;
        }
        if (i == 19) {
            return 14;
        }
        if (i == 20) {
            return 13;
        }
        if (i == 21 || i == 22 || ArraysKt.contains(roundaboutLHIconArray, action) || ArraysKt.contains(roundaboutRHIconArray, action)) {
            return getRoundaboutAppManeuverIcon(roundaboutAngle, roundaboutExitNumber);
        }
        return 0;
    }

    private final int getRoundaboutAppManeuverIcon(Double angle, int roundaboutExitNumber) {
        if (angle != null) {
            double dDoubleValue = angle.doubleValue();
            boolean z = dDoubleValue < 0.0d;
            double dAbs = Math.abs(dDoubleValue);
            Timber.INSTANCE.d("[TBTM] Roundabout angle " + dDoubleValue, new Object[0]);
            if (roundaboutExitNumber == 1 && dAbs > 200.0d) {
                dAbs = Math.abs(((double) 360) - dAbs);
                Timber.INSTANCE.d("[TBTM] Roundabout angle with workaround " + dDoubleValue, new Object[0]);
            }
            if (dAbs < 22.5d || dAbs > 337.5d) {
                if (z) {
                    return getRoundaboutManeuverIconId(ManeuverAction.LEFT_ROUNDABOUT_EXIT8.value);
                }
                return getRoundaboutManeuverIconId(ManeuverAction.RIGHT_ROUNDABOUT_EXIT8.value);
            }
            if (dAbs > 23.0d && dAbs <= 67.0d) {
                if (z) {
                    return getRoundaboutManeuverIconId(ManeuverAction.LEFT_ROUNDABOUT_EXIT1.value);
                }
                return getRoundaboutManeuverIconId(ManeuverAction.RIGHT_ROUNDABOUT_EXIT1.value);
            }
            if (dAbs > 67.0d && dAbs <= 112.0d) {
                if (z) {
                    return getRoundaboutManeuverIconId(ManeuverAction.LEFT_ROUNDABOUT_EXIT2.value);
                }
                return getRoundaboutManeuverIconId(ManeuverAction.RIGHT_ROUNDABOUT_EXIT2.value);
            }
            if (dAbs > 112.0d && dAbs <= 157.0d) {
                if (z) {
                    return getRoundaboutManeuverIconId(ManeuverAction.LEFT_ROUNDABOUT_EXIT3.value);
                }
                return getRoundaboutManeuverIconId(ManeuverAction.RIGHT_ROUNDABOUT_EXIT3.value);
            }
            if (dAbs > 157.0d && dAbs <= 202.0d) {
                if (z) {
                    return getRoundaboutManeuverIconId(ManeuverAction.LEFT_ROUNDABOUT_EXIT4.value);
                }
                return getRoundaboutManeuverIconId(ManeuverAction.RIGHT_ROUNDABOUT_EXIT4.value);
            }
            if (dAbs > 202.0d && dAbs <= 247.0d) {
                if (z) {
                    return getRoundaboutManeuverIconId(ManeuverAction.LEFT_ROUNDABOUT_EXIT5.value);
                }
                return getRoundaboutManeuverIconId(ManeuverAction.RIGHT_ROUNDABOUT_EXIT5.value);
            }
            if (dAbs > 247.0d && dAbs <= 292.0d) {
                if (z) {
                    return getRoundaboutManeuverIconId(ManeuverAction.LEFT_ROUNDABOUT_EXIT6.value);
                }
                return getRoundaboutManeuverIconId(ManeuverAction.RIGHT_ROUNDABOUT_EXIT6.value);
            }
            if (dAbs > 292.0d && dAbs <= 337.0d) {
                if (z) {
                    return getRoundaboutManeuverIconId(ManeuverAction.LEFT_ROUNDABOUT_EXIT7.value);
                }
                return getRoundaboutManeuverIconId(ManeuverAction.RIGHT_ROUNDABOUT_EXIT7.value);
            }
        }
        return 0;
    }

    private final int getRoundaboutManeuverIconId(int hereIconId) {
        Integer num = this.mApplicationIconCodeMap.get(Integer.valueOf(hereIconId));
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    private final boolean isAlterableSafetyCameraType(SafetyCameraType type) {
        return type == SafetyCameraType.RED_LIGHT || type == SafetyCameraType.RED_LIGHT_AND_SPEED || type == SafetyCameraType.SPEED;
    }
}
