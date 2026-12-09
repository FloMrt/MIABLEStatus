package it.dtales.aprilia.navigator.routing;

import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.here.sdk.core.Location;
import com.here.sdk.core.engine.UsageStats;
import com.here.sdk.routing.CalculateRouteCallback;
import com.here.sdk.routing.CarOptions;
import com.here.sdk.routing.Route;
import com.here.sdk.routing.RoutingError;
import com.here.sdk.routing.Section;
import com.here.sdk.routing.Waypoint;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: RoutingManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001,B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0006\u0010 \u001a\u00020\u001bJ$\u0010!\u001a\u00020\u001b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(J$\u0010)\u001a\u00020\u001b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0#2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006-"}, d2 = {"Lit/dtales/aprilia/navigator/routing/RoutingManager;", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "delegate", "Lit/dtales/aprilia/navigator/routing/RoutingManager$Delegate;", "<init>", "(Landroid/content/Context;Lit/dtales/aprilia/navigator/routing/RoutingManager$Delegate;)V", "value", "Lit/dtales/aprilia/navigator/routing/NetworkAwareRoutingInterface;", "routingEngine", "getRoutingEngine", "()Lit/dtales/aprilia/navigator/routing/NetworkAwareRoutingInterface;", "route", "Lcom/here/sdk/routing/Route;", "selectedRoute", "getSelectedRoute", "()Lcom/here/sdk/routing/Route;", "setSelectedRoute", "(Lcom/here/sdk/routing/Route;)V", "routeList", "", "getRouteList", "()Ljava/util/List;", "setRouteList", "(Ljava/util/List;)V", "selectRoute", "", FirebaseAnalytics.Param.INDEX, "", "routeHasToll", "", "removeAllRoutes", UsageStats.MethodNames.CALCULATE_ROUTE, "waypoints", "", "Lcom/here/sdk/routing/Waypoint;", "carOptions", "Lcom/here/sdk/routing/CarOptions;", "callback", "Lcom/here/sdk/routing/CalculateRouteCallback;", "importRoute", "locations", "Lcom/here/sdk/core/Location;", "Delegate", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RoutingManager {
    private Delegate delegate;
    private List<Route> routeList;
    private NetworkAwareRoutingInterface routingEngine;
    private Route selectedRoute;

    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\"\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lit/dtales/aprilia/navigator/routing/RoutingManager$Delegate;", "", "onRouteSelected", "", "route", "Lcom/here/sdk/routing/Route;", "hasTollCost", "", "onRouteCalculated", "routingError", "Lcom/here/sdk/routing/RoutingError;", "routeList", "", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onRouteCalculated(RoutingError routingError, List<Route> routeList);

        void onRouteSelected(Route route, boolean hasTollCost);
    }

    public RoutingManager(Context context, Delegate delegate) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.routingEngine = new NetworkAwareRoutingInterface(context);
        this.delegate = delegate;
        this.routeList = new ArrayList();
    }

    public final NetworkAwareRoutingInterface getRoutingEngine() {
        return this.routingEngine;
    }

    public final Route getSelectedRoute() {
        return this.selectedRoute;
    }

    public final void setSelectedRoute(Route route) {
        if (route != null) {
            this.selectedRoute = route;
            boolean zRouteHasToll = routeHasToll(route);
            Timber.INSTANCE.d("route has toll: " + zRouteHasToll, new Object[0]);
            Delegate delegate = this.delegate;
            if (delegate != null) {
                delegate.onRouteSelected(route, zRouteHasToll);
            }
        }
    }

    public final List<Route> getRouteList() {
        return this.routeList;
    }

    public final void setRouteList(List<Route> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.routeList = list;
    }

    public final void selectRoute(int index) {
        Route route = this.routeList.get(index);
        setSelectedRoute(route);
        Delegate delegate = this.delegate;
        if (delegate != null) {
            delegate.onRouteSelected(route, routeHasToll(route));
        }
    }

    private final boolean routeHasToll(Route route) {
        List<Section> sections = route.getSections();
        Intrinsics.checkNotNullExpressionValue(sections, "getSections(...)");
        List<Section> list = sections;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            if (((Section) it2.next()).getTolls().size() > 0) {
                return true;
            }
        }
        return false;
    }

    public final void removeAllRoutes() {
        this.routeList.clear();
        setSelectedRoute(null);
    }

    public final void calculateRoute(List<Waypoint> waypoints, CarOptions carOptions, CalculateRouteCallback callback) {
        Intrinsics.checkNotNullParameter(waypoints, "waypoints");
        Intrinsics.checkNotNullParameter(carOptions, "carOptions");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Timber.INSTANCE.d(UsageStats.MethodNames.CALCULATE_ROUTE, new Object[0]);
        this.routingEngine.calculateRoute(waypoints, carOptions, callback);
    }

    public final void importRoute(List<Location> locations, CarOptions carOptions, CalculateRouteCallback callback) {
        Intrinsics.checkNotNullParameter(locations, "locations");
        Intrinsics.checkNotNullParameter(carOptions, "carOptions");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Timber.INSTANCE.d("importRoute", new Object[0]);
        this.routingEngine.importRoute(locations, carOptions, callback);
    }
}
