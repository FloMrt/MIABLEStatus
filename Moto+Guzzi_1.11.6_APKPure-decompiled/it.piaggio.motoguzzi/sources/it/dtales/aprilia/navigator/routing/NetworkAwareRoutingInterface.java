package it.dtales.aprilia.navigator.routing;

import android.content.Context;
import com.appdoit.utils.network.NetworkUtilsKt;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.here.sdk.core.Location;
import com.here.sdk.core.engine.UsageStats;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.core.threading.TaskHandle;
import com.here.sdk.routing.CalculateRouteCallback;
import com.here.sdk.routing.CarOptions;
import com.here.sdk.routing.OfflineRoutingEngine;
import com.here.sdk.routing.Route;
import com.here.sdk.routing.RoutingEngine;
import com.here.sdk.routing.RoutingError;
import com.here.sdk.routing.RoutingInterface;
import com.here.sdk.routing.Waypoint;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: NetworkAwareRoutingInterface.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002+,B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0010\u001a\u00020\u0011H\u0002J$\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0001J.\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u0001J$\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00152\u0006\u0010%\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0001J\"\u0010&\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010(2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010*H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lit/dtales/aprilia/navigator/routing/NetworkAwareRoutingInterface;", "Lcom/here/sdk/routing/CalculateRouteCallback;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "onlineRoutingEngine", "Lcom/here/sdk/routing/RoutingEngine;", "offlineRoutingEngine", "Lcom/here/sdk/routing/OfflineRoutingEngine;", "cachedCalcRouteData", "Lit/dtales/aprilia/navigator/routing/NetworkAwareRoutingInterface$CachedCalculateRouteData;", "cachedReturnToRouteData", "Lit/dtales/aprilia/navigator/routing/NetworkAwareRoutingInterface$CachedReturnToRouteData;", "isCalcRoute", "", "getRoutingEngine", "Lcom/here/sdk/routing/RoutingInterface;", UsageStats.MethodNames.CALCULATE_ROUTE, "Lcom/here/sdk/core/threading/TaskHandle;", "waypoints", "", "Lcom/here/sdk/routing/Waypoint;", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lcom/here/sdk/routing/CarOptions;", "callback", "returnToRoute", "route", "Lcom/here/sdk/routing/Route;", "startingPoint", "lastTraveledSectionIndex", "", "traveledDistanceOnLastSectionInMeters", "importRoute", "", "locations", "Lcom/here/sdk/core/Location;", "carOptions", "onRouteCalculated", "error", "Lcom/here/sdk/routing/RoutingError;", "routes", "", "CachedCalculateRouteData", "CachedReturnToRouteData", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NetworkAwareRoutingInterface implements CalculateRouteCallback {
    private CachedCalculateRouteData cachedCalcRouteData;
    private CachedReturnToRouteData cachedReturnToRouteData;
    private final Context context;
    private boolean isCalcRoute;
    private OfflineRoutingEngine offlineRoutingEngine;
    private RoutingEngine onlineRoutingEngine;

    public NetworkAwareRoutingInterface(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        try {
            this.onlineRoutingEngine = new RoutingEngine();
            this.offlineRoutingEngine = new OfflineRoutingEngine();
        } catch (InstantiationErrorException e) {
            throw new RuntimeException("Initialization failed: " + e.getMessage());
        }
    }

    private final RoutingInterface getRoutingEngine() {
        if (NetworkUtilsKt.hasConnectivity(this.context)) {
            return this.onlineRoutingEngine;
        }
        return this.offlineRoutingEngine;
    }

    public final TaskHandle calculateRoute(List<Waypoint> waypoints, CarOptions options, CalculateRouteCallback callback) {
        Intrinsics.checkNotNullParameter(waypoints, "waypoints");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.cachedCalcRouteData = new CachedCalculateRouteData(waypoints, options, callback);
        this.isCalcRoute = true;
        TaskHandle taskHandleCalculateRoute = getRoutingEngine().calculateRoute(waypoints, options, this);
        Intrinsics.checkNotNullExpressionValue(taskHandleCalculateRoute, "calculateRoute(...)");
        return taskHandleCalculateRoute;
    }

    public final TaskHandle returnToRoute(Route route, Waypoint startingPoint, int lastTraveledSectionIndex, int traveledDistanceOnLastSectionInMeters, CalculateRouteCallback callback) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(startingPoint, "startingPoint");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.cachedReturnToRouteData = new CachedReturnToRouteData(route, startingPoint, lastTraveledSectionIndex, traveledDistanceOnLastSectionInMeters, callback);
        this.isCalcRoute = false;
        TaskHandle taskHandleReturnToRoute = getRoutingEngine().returnToRoute(route, startingPoint, lastTraveledSectionIndex, traveledDistanceOnLastSectionInMeters, this);
        Intrinsics.checkNotNullExpressionValue(taskHandleReturnToRoute, "returnToRoute(...)");
        return taskHandleReturnToRoute;
    }

    public final void importRoute(List<Location> locations, CarOptions carOptions, CalculateRouteCallback callback) {
        Intrinsics.checkNotNullParameter(locations, "locations");
        Intrinsics.checkNotNullParameter(carOptions, "carOptions");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.onlineRoutingEngine.importRoute(locations, carOptions, callback);
    }

    @Override // com.here.sdk.routing.CalculateRouteCallback
    public void onRouteCalculated(RoutingError error, List<Route> routes) {
        CalculateRouteCallback callback;
        CalculateRouteCallback callback2;
        if (error == RoutingError.TIMED_OUT || error == RoutingError.SERVER_UNREACHABLE || error == RoutingError.OFFLINE || error == RoutingError.PROXY_SERVER_UNREACHABLE) {
            if (this.isCalcRoute) {
                CachedCalculateRouteData cachedCalculateRouteData = this.cachedCalcRouteData;
                if (cachedCalculateRouteData != null) {
                    this.offlineRoutingEngine.calculateRoute(cachedCalculateRouteData.getWaypoints(), cachedCalculateRouteData.getOptions(), cachedCalculateRouteData.getCallback());
                    return;
                }
                return;
            }
            CachedReturnToRouteData cachedReturnToRouteData = this.cachedReturnToRouteData;
            if (cachedReturnToRouteData != null) {
                this.offlineRoutingEngine.returnToRoute(cachedReturnToRouteData.getRoute(), cachedReturnToRouteData.getStartingPoint(), cachedReturnToRouteData.getLastTraveledSectionIndex(), cachedReturnToRouteData.getTraveledDistanceOnLastSectionInMeters(), cachedReturnToRouteData.getCallback());
                return;
            }
            return;
        }
        if (this.isCalcRoute) {
            CachedCalculateRouteData cachedCalculateRouteData2 = this.cachedCalcRouteData;
            if (cachedCalculateRouteData2 == null || (callback2 = cachedCalculateRouteData2.getCallback()) == null) {
                return;
            }
            callback2.onRouteCalculated(error, routes);
            return;
        }
        CachedReturnToRouteData cachedReturnToRouteData2 = this.cachedReturnToRouteData;
        if (cachedReturnToRouteData2 == null || (callback = cachedReturnToRouteData2.getCallback()) == null) {
            return;
        }
        callback.onRouteCalculated(error, routes);
    }

    /* JADX INFO: compiled from: NetworkAwareRoutingInterface.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lit/dtales/aprilia/navigator/routing/NetworkAwareRoutingInterface$CachedCalculateRouteData;", "", "waypoints", "", "Lcom/here/sdk/routing/Waypoint;", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lcom/here/sdk/routing/CarOptions;", "callback", "Lcom/here/sdk/routing/CalculateRouteCallback;", "<init>", "(Ljava/util/List;Lcom/here/sdk/routing/CarOptions;Lcom/here/sdk/routing/CalculateRouteCallback;)V", "getWaypoints", "()Ljava/util/List;", "getOptions", "()Lcom/here/sdk/routing/CarOptions;", "getCallback", "()Lcom/here/sdk/routing/CalculateRouteCallback;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CachedCalculateRouteData {
        private final CalculateRouteCallback callback;
        private final CarOptions options;
        private final List<Waypoint> waypoints;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CachedCalculateRouteData copy$default(CachedCalculateRouteData cachedCalculateRouteData, List list, CarOptions carOptions, CalculateRouteCallback calculateRouteCallback, int i, Object obj) {
            if ((i & 1) != 0) {
                list = cachedCalculateRouteData.waypoints;
            }
            if ((i & 2) != 0) {
                carOptions = cachedCalculateRouteData.options;
            }
            if ((i & 4) != 0) {
                calculateRouteCallback = cachedCalculateRouteData.callback;
            }
            return cachedCalculateRouteData.copy(list, carOptions, calculateRouteCallback);
        }

        public final List<Waypoint> component1() {
            return this.waypoints;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CarOptions getOptions() {
            return this.options;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final CalculateRouteCallback getCallback() {
            return this.callback;
        }

        public final CachedCalculateRouteData copy(List<Waypoint> waypoints, CarOptions options, CalculateRouteCallback callback) {
            Intrinsics.checkNotNullParameter(waypoints, "waypoints");
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(callback, "callback");
            return new CachedCalculateRouteData(waypoints, options, callback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CachedCalculateRouteData)) {
                return false;
            }
            CachedCalculateRouteData cachedCalculateRouteData = (CachedCalculateRouteData) other;
            return Intrinsics.areEqual(this.waypoints, cachedCalculateRouteData.waypoints) && Intrinsics.areEqual(this.options, cachedCalculateRouteData.options) && Intrinsics.areEqual(this.callback, cachedCalculateRouteData.callback);
        }

        public int hashCode() {
            return (((this.waypoints.hashCode() * 31) + this.options.hashCode()) * 31) + this.callback.hashCode();
        }

        public String toString() {
            return "CachedCalculateRouteData(waypoints=" + this.waypoints + ", options=" + this.options + ", callback=" + this.callback + Constants.CLOSER;
        }

        public CachedCalculateRouteData(List<Waypoint> waypoints, CarOptions options, CalculateRouteCallback callback) {
            Intrinsics.checkNotNullParameter(waypoints, "waypoints");
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.waypoints = waypoints;
            this.options = options;
            this.callback = callback;
        }

        public final List<Waypoint> getWaypoints() {
            return this.waypoints;
        }

        public final CarOptions getOptions() {
            return this.options;
        }

        public final CalculateRouteCallback getCallback() {
            return this.callback;
        }
    }

    /* JADX INFO: compiled from: NetworkAwareRoutingInterface.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lit/dtales/aprilia/navigator/routing/NetworkAwareRoutingInterface$CachedReturnToRouteData;", "", "route", "Lcom/here/sdk/routing/Route;", "startingPoint", "Lcom/here/sdk/routing/Waypoint;", "lastTraveledSectionIndex", "", "traveledDistanceOnLastSectionInMeters", "callback", "Lcom/here/sdk/routing/CalculateRouteCallback;", "<init>", "(Lcom/here/sdk/routing/Route;Lcom/here/sdk/routing/Waypoint;IILcom/here/sdk/routing/CalculateRouteCallback;)V", "getRoute", "()Lcom/here/sdk/routing/Route;", "getStartingPoint", "()Lcom/here/sdk/routing/Waypoint;", "getLastTraveledSectionIndex", "()I", "getTraveledDistanceOnLastSectionInMeters", "getCallback", "()Lcom/here/sdk/routing/CalculateRouteCallback;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CachedReturnToRouteData {
        private final CalculateRouteCallback callback;
        private final int lastTraveledSectionIndex;
        private final Route route;
        private final Waypoint startingPoint;
        private final int traveledDistanceOnLastSectionInMeters;

        public static /* synthetic */ CachedReturnToRouteData copy$default(CachedReturnToRouteData cachedReturnToRouteData, Route route, Waypoint waypoint, int i, int i2, CalculateRouteCallback calculateRouteCallback, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                route = cachedReturnToRouteData.route;
            }
            if ((i3 & 2) != 0) {
                waypoint = cachedReturnToRouteData.startingPoint;
            }
            if ((i3 & 4) != 0) {
                i = cachedReturnToRouteData.lastTraveledSectionIndex;
            }
            if ((i3 & 8) != 0) {
                i2 = cachedReturnToRouteData.traveledDistanceOnLastSectionInMeters;
            }
            if ((i3 & 16) != 0) {
                calculateRouteCallback = cachedReturnToRouteData.callback;
            }
            CalculateRouteCallback calculateRouteCallback2 = calculateRouteCallback;
            int i4 = i;
            return cachedReturnToRouteData.copy(route, waypoint, i4, i2, calculateRouteCallback2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Route getRoute() {
            return this.route;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Waypoint getStartingPoint() {
            return this.startingPoint;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getLastTraveledSectionIndex() {
            return this.lastTraveledSectionIndex;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getTraveledDistanceOnLastSectionInMeters() {
            return this.traveledDistanceOnLastSectionInMeters;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final CalculateRouteCallback getCallback() {
            return this.callback;
        }

        public final CachedReturnToRouteData copy(Route route, Waypoint startingPoint, int lastTraveledSectionIndex, int traveledDistanceOnLastSectionInMeters, CalculateRouteCallback callback) {
            Intrinsics.checkNotNullParameter(route, "route");
            Intrinsics.checkNotNullParameter(startingPoint, "startingPoint");
            Intrinsics.checkNotNullParameter(callback, "callback");
            return new CachedReturnToRouteData(route, startingPoint, lastTraveledSectionIndex, traveledDistanceOnLastSectionInMeters, callback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CachedReturnToRouteData)) {
                return false;
            }
            CachedReturnToRouteData cachedReturnToRouteData = (CachedReturnToRouteData) other;
            return Intrinsics.areEqual(this.route, cachedReturnToRouteData.route) && Intrinsics.areEqual(this.startingPoint, cachedReturnToRouteData.startingPoint) && this.lastTraveledSectionIndex == cachedReturnToRouteData.lastTraveledSectionIndex && this.traveledDistanceOnLastSectionInMeters == cachedReturnToRouteData.traveledDistanceOnLastSectionInMeters && Intrinsics.areEqual(this.callback, cachedReturnToRouteData.callback);
        }

        public int hashCode() {
            return (((((((this.route.hashCode() * 31) + this.startingPoint.hashCode()) * 31) + Integer.hashCode(this.lastTraveledSectionIndex)) * 31) + Integer.hashCode(this.traveledDistanceOnLastSectionInMeters)) * 31) + this.callback.hashCode();
        }

        public String toString() {
            return "CachedReturnToRouteData(route=" + this.route + ", startingPoint=" + this.startingPoint + ", lastTraveledSectionIndex=" + this.lastTraveledSectionIndex + ", traveledDistanceOnLastSectionInMeters=" + this.traveledDistanceOnLastSectionInMeters + ", callback=" + this.callback + Constants.CLOSER;
        }

        public CachedReturnToRouteData(Route route, Waypoint startingPoint, int i, int i2, CalculateRouteCallback callback) {
            Intrinsics.checkNotNullParameter(route, "route");
            Intrinsics.checkNotNullParameter(startingPoint, "startingPoint");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.route = route;
            this.startingPoint = startingPoint;
            this.lastTraveledSectionIndex = i;
            this.traveledDistanceOnLastSectionInMeters = i2;
            this.callback = callback;
        }

        public final Route getRoute() {
            return this.route;
        }

        public final Waypoint getStartingPoint() {
            return this.startingPoint;
        }

        public final int getLastTraveledSectionIndex() {
            return this.lastTraveledSectionIndex;
        }

        public final int getTraveledDistanceOnLastSectionInMeters() {
            return this.traveledDistanceOnLastSectionInMeters;
        }

        public final CalculateRouteCallback getCallback() {
            return this.callback;
        }
    }
}
