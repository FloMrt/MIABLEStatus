package it.dtales.aprilia.navigator;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.here.sdk.core.GeoBox;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.GeoOrientationUpdate;
import com.here.sdk.core.GeoPolyline;
import com.here.sdk.core.Location;
import com.here.sdk.core.Point2D;
import com.here.sdk.core.Rectangle2D;
import com.here.sdk.core.Size2D;
import com.here.sdk.core.engine.UsageStats;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.mapview.LineCap;
import com.here.sdk.mapview.MapCameraUpdate;
import com.here.sdk.mapview.MapCameraUpdateFactory;
import com.here.sdk.mapview.MapError;
import com.here.sdk.mapview.MapMarker;
import com.here.sdk.mapview.MapMeasureDependentRenderSize;
import com.here.sdk.mapview.MapPolyline;
import com.here.sdk.mapview.MapScene;
import com.here.sdk.mapview.MapScheme;
import com.here.sdk.mapview.MapView;
import com.here.sdk.mapview.RenderSize;
import com.here.sdk.routing.CalculateRouteCallback;
import com.here.sdk.routing.CarOptions;
import com.here.sdk.routing.Route;
import com.here.sdk.routing.RoutingError;
import it.dtales.aprilia.navigator.constant.MapConstant;
import it.dtales.aprilia.navigator.routing.RoutingManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: RouteMap.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001CB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010$\u001a\u00020%J\u0016\u0010&\u001a\u00020%2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0016H\u0002J\u0012\u0010)\u001a\u00020%2\b\u0010*\u001a\u0004\u0018\u00010(H\u0002J\u001f\u0010+\u001a\u00020%2\u0012\u0010,\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170-\"\u00020\u0017¢\u0006\u0002\u0010.J\u0006\u0010/\u001a\u00020%J\u0010\u00100\u001a\u0004\u0018\u000101H\u0086@¢\u0006\u0002\u00102J\u0014\u00103\u001a\u00020\u00102\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001f05J\b\u00106\u001a\u00020%H\u0002J\b\u00107\u001a\u00020%H\u0002J\b\u00108\u001a\u00020%H\u0016J\b\u00109\u001a\u00020%H\u0002J\u0012\u0010:\u001a\u00020%2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\u0018\u0010=\u001a\u00020%2\u0006\u0010*\u001a\u00020(2\u0006\u0010>\u001a\u00020\u0010H\u0016J\"\u0010?\u001a\u00020%2\b\u0010@\u001a\u0004\u0018\u00010A2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u0016H\u0016J\u0006\u0010B\u001a\u00020%R\u001c\u0010\u000b\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00060\u00060\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\b0\b0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006D"}, d2 = {"Lit/dtales/aprilia/navigator/RouteMap;", "Lcom/here/sdk/mapview/MapView$OnReadyListener;", "Lcom/here/sdk/mapview/MapScene$LoadSceneCallback;", "Lit/dtales/aprilia/navigator/routing/RoutingManager$Delegate;", "Lcom/here/sdk/routing/CalculateRouteCallback;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "mapView", "Lcom/here/sdk/mapview/MapView;", "<init>", "(Landroid/content/Context;Lcom/here/sdk/mapview/MapView;)V", "wContext", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "wMapView", "mapDestroy", "", "routingManager", "Lit/dtales/aprilia/navigator/routing/RoutingManager;", "navigationOptions", "Lcom/here/sdk/routing/CarOptions;", "mapMarkerList", "", "Lcom/here/sdk/mapview/MapMarker;", "shouldLookAtRouteArea", "mapPolylineList", "Lcom/here/sdk/mapview/MapPolyline;", "_eventSharedFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lit/dtales/aprilia/navigator/RouteMap$Event;", "endPointLastRouteCalculated", "Lcom/here/sdk/core/Location;", "eventSharedFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "getEventSharedFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "start", "", "drawRoutesAndSelectFirst", "routeList", "Lcom/here/sdk/routing/Route;", "lookAtRouteArea", "route", "addMarkers", "markers", "", "([Lcom/here/sdk/mapview/MapMarker;)V", "clearMakers", "takeScreenshot", "Landroid/graphics/Bitmap;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UsageStats.MethodNames.CALCULATE_ROUTE, "locations", "", "clearAllRoutes", "removeAllMapPolyLines", "onMapViewReady", "zoomMap", "onLoadScene", "mapError", "Lcom/here/sdk/mapview/MapError;", "onRouteSelected", "hasTollCost", "onRouteCalculated", "routingError", "Lcom/here/sdk/routing/RoutingError;", "destroy", "Event", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RouteMap implements MapView.OnReadyListener, MapScene.LoadSceneCallback, RoutingManager.Delegate, CalculateRouteCallback {
    private final MutableSharedFlow<Event> _eventSharedFlow;
    private Location endPointLastRouteCalculated;
    private final SharedFlow<Event> eventSharedFlow;
    private boolean mapDestroy;
    private List<MapMarker> mapMarkerList;
    private List<MapPolyline> mapPolylineList;
    private CarOptions navigationOptions;
    private RoutingManager routingManager;
    private boolean shouldLookAtRouteArea;
    private final WeakReference<Context> wContext;
    private final WeakReference<MapView> wMapView;

    /* JADX INFO: renamed from: it.dtales.aprilia.navigator.RouteMap$takeScreenshot$1, reason: invalid class name */
    /* JADX INFO: compiled from: RouteMap.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "it.dtales.aprilia.navigator.RouteMap", f = "RouteMap.kt", i = {1}, l = {201, 354}, m = "takeScreenshot", n = {"$i$f$suspendCancellableCoroutine"}, nl = {203, 364}, s = {"I$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteMap.this.takeScreenshot(this);
        }
    }

    @Override // it.dtales.aprilia.navigator.routing.RoutingManager.Delegate
    public void onRouteSelected(Route route, boolean hasTollCost) {
        Intrinsics.checkNotNullParameter(route, "route");
    }

    public RouteMap(Context context, MapView mapView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mapView, "mapView");
        this.wContext = new WeakReference<>(context);
        this.wMapView = new WeakReference<>(mapView);
        this.navigationOptions = new CarOptions();
        this.mapMarkerList = new ArrayList();
        this.mapPolylineList = new ArrayList();
        MutableSharedFlow<Event> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 3, BufferOverflow.DROP_OLDEST, 1, null);
        this._eventSharedFlow = mutableSharedFlowMutableSharedFlow$default;
        this.eventSharedFlow = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
    }

    public final SharedFlow<Event> getEventSharedFlow() {
        return this.eventSharedFlow;
    }

    public final void start() {
        this._eventSharedFlow.tryEmit(Event.OnInitializing.INSTANCE);
        Timber.INSTANCE.i("Initialize Route Map", new Object[0]);
        MapView mapView = this.wMapView.get();
        if (mapView != null) {
            mapView.setOnReadyListener(this);
            mapView.getMapScene().loadScene(MapScheme.NORMAL_DAY, this);
        }
    }

    private final void drawRoutesAndSelectFirst(List<Route> routeList) throws InstantiationErrorException {
        MapPolyline mapPolyline;
        MapScene mapScene;
        int i = 0;
        for (Object obj : routeList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Route route = (Route) obj;
            GeoPolyline geometry = route.getGeometry();
            Intrinsics.checkNotNullExpressionValue(geometry, "getGeometry(...)");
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
            MapView mapView = this.wMapView.get();
            if (mapView != null && (mapScene = mapView.getMapScene()) != null) {
                mapScene.addMapPolyline(mapPolyline);
            }
            i = i2;
        }
        this._eventSharedFlow.tryEmit(Event.OnRouteDrawn.INSTANCE);
    }

    private final void lookAtRouteArea(Route route) throws InstantiationErrorException {
        MapView mapView;
        if (route == null || (mapView = this.wMapView.get()) == null) {
            return;
        }
        GeoBox boundingBox = route.getBoundingBox();
        Intrinsics.checkNotNullExpressionValue(boundingBox, "getBoundingBox(...)");
        GeoCoordinates geoCoordinates = new GeoCoordinates(boundingBox.southWestCorner.latitude, boundingBox.northEastCorner.longitude);
        double dDistanceTo = geoCoordinates.distanceTo(boundingBox.northEastCorner) * 0.25d;
        double dDistanceTo2 = geoCoordinates.distanceTo(boundingBox.southWestCorner) * 0.25d;
        Rectangle2D rectangle2D = new Rectangle2D(new Point2D(0.0d, 0.0d), new Size2D(mapView.getWidth() - 100, mapView.getHeight() - 100));
        GeoBox geoBoxExpandedBy = boundingBox.expandedBy(dDistanceTo, dDistanceTo2, dDistanceTo, dDistanceTo2);
        Intrinsics.checkNotNullExpressionValue(geoBoxExpandedBy, "expandedBy(...)");
        MapCameraUpdate mapCameraUpdateLookAt = MapCameraUpdateFactory.lookAt(geoBoxExpandedBy, new GeoOrientationUpdate(Double.valueOf(0.0d), Double.valueOf(0.0d)), rectangle2D);
        Intrinsics.checkNotNullExpressionValue(mapCameraUpdateLookAt, "lookAt(...)");
        if (this.mapDestroy) {
            return;
        }
        mapView.getCamera().applyUpdate(mapCameraUpdateLookAt);
    }

    public final void addMarkers(MapMarker... markers) {
        MapScene mapScene;
        Intrinsics.checkNotNullParameter(markers, "markers");
        MapView mapView = this.wMapView.get();
        if (mapView != null && (mapScene = mapView.getMapScene()) != null) {
            mapScene.addMapMarkers(ArraysKt.toList(markers));
        }
        CollectionsKt.addAll(this.mapMarkerList, markers);
    }

    public final void clearMakers() {
        MapView mapView;
        MapScene mapScene;
        if (this.mapMarkerList.isEmpty() || (mapView = this.wMapView.get()) == null || (mapScene = mapView.getMapScene()) == null) {
            return;
        }
        mapScene.removeMapMarkers(this.mapMarkerList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object takeScreenshot(Continuation<? super Bitmap> continuation) {
        AnonymousClass1 anonymousClass1;
        final CancellableContinuationImpl cancellableContinuationImpl;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                clearMakers();
                RoutingManager routingManager = this.routingManager;
                if (routingManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("routingManager");
                    routingManager = null;
                }
                lookAtRouteArea(routingManager.getSelectedRoute());
                anonymousClass1.label = 1;
                if (DelayKt.delay(250L, anonymousClass1) != coroutine_suspended) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i2 = anonymousClass1.I$0;
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            MapView mapView = (MapView) this.wMapView.get();
            if (mapView != null) {
                mapView.takeScreenshot(new MapView.TakeScreenshotCallback() { // from class: it.dtales.aprilia.navigator.RouteMap$takeScreenshot$2$1
                    @Override // com.here.sdk.mapview.MapView.TakeScreenshotCallback
                    public final void onScreenshotTaken(Bitmap bitmap) {
                        CancellableContinuation<Bitmap> cancellableContinuation = cancellableContinuationImpl;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m1373constructorimpl(bitmap));
                    }
                });
            }
        } catch (Exception e) {
            Timber.INSTANCE.e(e);
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m1373constructorimpl(null));
        }
        anonymousClass1.I$0 = 0;
        anonymousClass1.label = 2;
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        CancellableContinuationImpl cancellableContinuationImpl2 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(anonymousClass2), 1);
        cancellableContinuationImpl2.initCancellability();
        cancellableContinuationImpl = cancellableContinuationImpl2;
        Object result = cancellableContinuationImpl2.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(anonymousClass2);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }

    public final boolean calculateRoute(List<Location> locations) {
        Intrinsics.checkNotNullParameter(locations, "locations");
        if (locations.isEmpty()) {
            return false;
        }
        clearAllRoutes();
        CarOptions carOptions = this.navigationOptions;
        carOptions.textOptions.language = MapConstant.INSTANCE.getMapLanguageCode();
        carOptions.routeOptions.enableRouteHandle = true;
        carOptions.routeOptions.alternatives = 0;
        RoutingManager routingManager = this.routingManager;
        if (routingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routingManager");
            routingManager = null;
        }
        routingManager.importRoute(locations, this.navigationOptions, this);
        this.endPointLastRouteCalculated = (Location) CollectionsKt.last((List) locations);
        return true;
    }

    private final void clearAllRoutes() {
        RoutingManager routingManager = this.routingManager;
        if (routingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routingManager");
            routingManager = null;
        }
        routingManager.removeAllRoutes();
        removeAllMapPolyLines();
    }

    private final void removeAllMapPolyLines() {
        MapScene mapScene;
        for (MapPolyline mapPolyline : this.mapPolylineList) {
            MapView mapView = this.wMapView.get();
            if (mapView != null && (mapScene = mapView.getMapScene()) != null) {
                mapScene.removeMapPolyline(mapPolyline);
            }
        }
        this.mapPolylineList.clear();
    }

    @Override // com.here.sdk.mapview.MapView.OnReadyListener
    public void onMapViewReady() {
        MapView mapView = this.wMapView.get();
        if (mapView != null) {
            double d = 2;
            mapView.getCamera().setPrincipalPoint(new Point2D(((double) mapView.getWidth()) / d, ((double) mapView.getHeight()) / d));
            mapView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: it.dtales.aprilia.navigator.RouteMap$$ExternalSyntheticLambda0
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws InstantiationErrorException {
                    this.f$0.zoomMap();
                }
            });
            this._eventSharedFlow.tryEmit(Event.OnMapReady.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zoomMap() throws InstantiationErrorException {
        Timber.INSTANCE.d("zoom map", new Object[0]);
        if (this.shouldLookAtRouteArea) {
            RoutingManager routingManager = this.routingManager;
            if (routingManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("routingManager");
                routingManager = null;
            }
            lookAtRouteArea(routingManager.getSelectedRoute());
            this.shouldLookAtRouteArea = false;
        }
    }

    @Override // com.here.sdk.mapview.MapScene.LoadSceneCallback
    public void onLoadScene(MapError mapError) {
        if (mapError != null) {
            Timber.INSTANCE.d("Loading map failed: mapError: " + mapError.name(), new Object[0]);
            return;
        }
        if (this.wContext.get() == null) {
            return;
        }
        Context context = this.wContext.get();
        Intrinsics.checkNotNull(context);
        this.routingManager = new RoutingManager(context, this);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    /* JADX WARN: Code duplicated, block: B:20:0x0066  */
    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    @Override // it.dtales.aprilia.navigator.routing.RoutingManager.Delegate
    public void onRouteCalculated(RoutingError routingError, List<Route> routeList) throws InstantiationErrorException {
        List<Route> list;
        int i;
        int i2;
        boolean z = false;
        if (routingError == null && (list = routeList) != null && !list.isEmpty()) {
            boolean z2 = false;
            for (Route route : routeList) {
                Location location = this.endPointLastRouteCalculated;
                if (location != null) {
                    List<GeoCoordinates> vertices = route.getGeometry().vertices;
                    Intrinsics.checkNotNullExpressionValue(vertices, "vertices");
                    if (((GeoCoordinates) CollectionsKt.last((List) vertices)).distanceTo(location.coordinates) <= 50.0d) {
                        List<GeoCoordinates> vertices2 = route.getGeometry().vertices;
                        Intrinsics.checkNotNullExpressionValue(vertices2, "vertices");
                        i = 0;
                        for (Object obj : vertices2) {
                            i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            GeoCoordinates geoCoordinates = (GeoCoordinates) obj;
                            if (i2 >= route.getGeometry().vertices.size() || route.getGeometry().vertices.get(i2).distanceTo(geoCoordinates) < 5000.0d) {
                                i = i2;
                            }
                        }
                    }
                    z2 = true;
                    break;
                }
                List<GeoCoordinates> vertices3 = route.getGeometry().vertices;
                Intrinsics.checkNotNullExpressionValue(vertices3, "vertices");
                i = 0;
                while (r8.hasNext()) {
                    i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    GeoCoordinates geoCoordinates2 = (GeoCoordinates) obj;
                    if (i2 >= route.getGeometry().vertices.size()) {
                        z2 = true;
                        break;
                        break;
                    }
                    i = i2;
                }
            }
            if (routeList != null) {
                RoutingManager routingManager = this.routingManager;
                if (routingManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("routingManager");
                    routingManager = null;
                }
                routingManager.setRouteList(routeList);
                if (!this.mapDestroy) {
                    drawRoutesAndSelectFirst(routeList);
                }
            }
            z = z2;
        }
        this._eventSharedFlow.tryEmit(new Event.OnRouteCalculated(routeList != null ? (Route) CollectionsKt.firstOrNull((List) routeList) : null, routingError, z));
    }

    public final void destroy() {
        MapView mapView = this.wMapView.get();
        if (mapView != null) {
            mapView.onDestroy();
        }
        this.mapDestroy = true;
    }

    /* JADX INFO: compiled from: RouteMap.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lit/dtales/aprilia/navigator/RouteMap$Event;", "", "<init>", "()V", "OnInitializing", "OnMapReady", "OnRouteDrawn", "OnRouteCalculated", "Lit/dtales/aprilia/navigator/RouteMap$Event$OnInitializing;", "Lit/dtales/aprilia/navigator/RouteMap$Event$OnMapReady;", "Lit/dtales/aprilia/navigator/RouteMap$Event$OnRouteCalculated;", "Lit/dtales/aprilia/navigator/RouteMap$Event$OnRouteDrawn;", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Event {
        public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: RouteMap.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lit/dtales/aprilia/navigator/RouteMap$Event$OnInitializing;", "Lit/dtales/aprilia/navigator/RouteMap$Event;", "<init>", "()V", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnInitializing extends Event {
            public static final OnInitializing INSTANCE = new OnInitializing();

            private OnInitializing() {
                super(null);
            }
        }

        private Event() {
        }

        /* JADX INFO: compiled from: RouteMap.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lit/dtales/aprilia/navigator/RouteMap$Event$OnMapReady;", "Lit/dtales/aprilia/navigator/RouteMap$Event;", "<init>", "()V", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnMapReady extends Event {
            public static final OnMapReady INSTANCE = new OnMapReady();

            private OnMapReady() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: RouteMap.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lit/dtales/aprilia/navigator/RouteMap$Event$OnRouteDrawn;", "Lit/dtales/aprilia/navigator/RouteMap$Event;", "<init>", "()V", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnRouteDrawn extends Event {
            public static final OnRouteDrawn INSTANCE = new OnRouteDrawn();

            private OnRouteDrawn() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: RouteMap.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u000f"}, d2 = {"Lit/dtales/aprilia/navigator/RouteMap$Event$OnRouteCalculated;", "Lit/dtales/aprilia/navigator/RouteMap$Event;", "route", "Lcom/here/sdk/routing/Route;", "error", "Lcom/here/sdk/routing/RoutingError;", "isBadRoute", "", "<init>", "(Lcom/here/sdk/routing/Route;Lcom/here/sdk/routing/RoutingError;Z)V", "getRoute", "()Lcom/here/sdk/routing/Route;", "getError", "()Lcom/here/sdk/routing/RoutingError;", "()Z", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class OnRouteCalculated extends Event {
            private final RoutingError error;
            private final boolean isBadRoute;
            private final Route route;

            public OnRouteCalculated(Route route, RoutingError routingError, boolean z) {
                super(null);
                this.route = route;
                this.error = routingError;
                this.isBadRoute = z;
            }

            public final Route getRoute() {
                return this.route;
            }

            public final RoutingError getError() {
                return this.error;
            }

            /* JADX INFO: renamed from: isBadRoute, reason: from getter */
            public final boolean getIsBadRoute() {
                return this.isBadRoute;
            }
        }
    }
}
