package com.piaggio.bike.data.gpx;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.appdoit.utils.file.XRFileUtils;
import com.gigya.android.sdk.GigyaDefinitions;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.Location;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.gpx.model.GpxParseResult;
import com.piaggio.bike.data.gpx.model.Route;
import com.piaggio.bike.data.local.RouteLocalDataSource;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.ui.navigator.gpx.ConverterKt;
import com.yalantis.ucrop.UCrop;
import dagger.hilt.android.qualifiers.ApplicationContext;
import io.ticofab.androidgpxparser.parser.domain.Gpx;
import io.ticofab.androidgpxparser.parser.domain.Point;
import io.ticofab.androidgpxparser.parser.domain.RoutePoint;
import io.ticofab.androidgpxparser.parser.domain.Track;
import io.ticofab.androidgpxparser.parser.domain.TrackPoint;
import io.ticofab.androidgpxparser.parser.domain.TrackSegment;
import io.ticofab.androidgpxparser.parser.domain.WayPoint;
import it.dtales.aprilia.navigator.NavigatorMap;
import it.dtales.aprilia.navigator.gpx.GpxRouteParser;
import it.dtales.aprilia.navigator.gpx.exception.ParsingGpxException;
import it.dtales.aprilia.navigator.places.SearchPlaceAsyncManager;
import it.dtales.aprilia.navigator.places.model.SearchResult;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.jexl2.parser.ParserConstants;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: RouteManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u0017H\u0096@¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0002\u0010\u0018J@\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010$J\u0018\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00172\b\u0010'\u001a\u0004\u0018\u00010(H\u0002J\u0018\u0010)\u001a\b\u0012\u0004\u0012\u00020&0\u00172\b\u0010'\u001a\u0004\u0018\u00010(H\u0002J\"\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u00172\f\u0010,\u001a\b\u0012\u0004\u0012\u00020&0\u0017H\u0082@¢\u0006\u0002\u0010-J\u001e\u0010.\u001a\u00020+2\u0006\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u00101J$\u00102\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0002\u001a\u00020\u00032\b\u00103\u001a\u0004\u0018\u00010#2\u0006\u00104\u001a\u00020\u0014H\u0002J \u00105\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\u0014H\u0002J\u0016\u00106\u001a\u00020\u001b2\u0006\u00107\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u00108J\u001e\u00109\u001a\u00020\u00122\u0006\u00107\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010;J\u0010\u0010<\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0002\u0010\u0018J\u0016\u0010=\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0015J\u001e\u0010>\u001a\u00020\u001b2\u0006\u00107\u001a\u00020\u00122\u0006\u0010?\u001a\u00020@H\u0096@¢\u0006\u0002\u0010AJ\u001c\u0010B\u001a\u00020\u001b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00120\u0017H\u0096@¢\u0006\u0002\u0010-R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/piaggio/bike/data/gpx/RouteManagerImpl;", "Lcom/piaggio/bike/data/gpx/RouteManager;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "gpxRouteParser", "Lit/dtales/aprilia/navigator/gpx/GpxRouteParser;", "routeLocalDataSource", "Lcom/piaggio/bike/data/local/RouteLocalDataSource;", "<init>", "(Landroid/content/Context;Lit/dtales/aprilia/navigator/gpx/GpxRouteParser;Lcom/piaggio/bike/data/local/RouteLocalDataSource;)V", "searchPlaceManager", "Lit/dtales/aprilia/navigator/places/SearchPlaceAsyncManager;", "parseGpxFile", "Lcom/piaggio/bike/data/gpx/model/GpxParseResult;", "uri", "Landroid/net/Uri;", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRoute", "Lcom/piaggio/bike/data/gpx/model/Route;", "routeId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRoutes", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOngoingRoute", "insertRoute", "", "title", "wayPoints", "", TypedValues.TransitionType.S_DURATION, "", "distance", "thumbnail", "Landroid/graphics/Bitmap;", "(Ljava/lang/String;IJILandroid/graphics/Bitmap;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractTrackPoints", "Lcom/here/sdk/core/Location;", "gpx", "Lio/ticofab/androidgpxparser/parser/domain/Gpx;", "extractRoutePoints", "extractWaypoints", "Lio/ticofab/androidgpxparser/parser/domain/WayPoint;", "locations", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateWaypointFromLocation", "location", "displayName", "(Lcom/here/sdk/core/Location;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createThumbnailFile", "bitmap", "fileName", "createGpxFile", "deleteRoute", "route", "(Lcom/piaggio/bike/data/gpx/model/Route;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTitle", "newTitle", "(Lcom/piaggio/bike/data/gpx/model/Route;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRemainingGpxPoints", "startRoute", "stopRoute", GigyaDefinitions.Plugin.FINISHED, "", "(Lcom/piaggio/bike/data/gpx/model/Route;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRoutes", "newRoutes", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RouteManagerImpl implements RouteManager {
    private final Context context;
    private final GpxRouteParser gpxRouteParser;
    private final RouteLocalDataSource routeLocalDataSource;
    private final SearchPlaceAsyncManager searchPlaceManager;

    /* JADX INFO: renamed from: com.piaggio.bike.data.gpx.RouteManagerImpl$deleteRoute$1, reason: invalid class name */
    /* JADX INFO: compiled from: RouteManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.gpx.RouteManagerImpl", f = "RouteManager.kt", i = {0}, l = {189}, m = "deleteRoute", n = {"route"}, nl = {192}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteManagerImpl.this.deleteRoute(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.gpx.RouteManagerImpl$extractWaypoints$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RouteManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.gpx.RouteManagerImpl", f = "RouteManager.kt", i = {0, 1, 1}, l = {135, 136}, m = "extractWaypoints", n = {"locations", "locations", "startWaypoint"}, nl = {136, 137}, s = {"L$0", "L$0", "L$1"}, v = 2)
    static final class C03911 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C03911(Continuation<? super C03911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteManagerImpl.this.extractWaypoints(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.gpx.RouteManagerImpl$generateWaypointFromLocation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RouteManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.gpx.RouteManagerImpl", f = "RouteManager.kt", i = {0, 0, 0}, l = {142}, m = "generateWaypointFromLocation", n = {"location", "displayName", "geoCoordinates"}, nl = {143}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class C03921 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C03921(Continuation<? super C03921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteManagerImpl.this.generateWaypointFromLocation(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.gpx.RouteManagerImpl$insertRoute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RouteManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.gpx.RouteManagerImpl", f = "RouteManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {95, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, m = "insertRoute", n = {"title", "thumbnail", "uri", "id", "userId", "thumbnailPath", "gpxFilePath", "wayPoints", TypedValues.TransitionType.S_DURATION, "distance", "title", "thumbnail", "uri", "id", "userId", "thumbnailPath", "gpxFilePath", "route", "wayPoints", TypedValues.TransitionType.S_DURATION, "distance", "displayOrder"}, nl = {UCrop.RESULT_ERROR, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "J$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "J$0", "I$1", "I$2"}, v = 2)
    static final class C03931 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C03931(Continuation<? super C03931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteManagerImpl.this.insertRoute(null, 0, 0L, 0, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.gpx.RouteManagerImpl$parseGpxFile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RouteManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.gpx.RouteManagerImpl", f = "RouteManager.kt", i = {0, 0, 0}, l = {ParserConstants.DIGIT}, m = "parseGpxFile", n = {"uri", "gpx", "locations"}, nl = {ParserConstants.REGISTER}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class C03941 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C03941(Continuation<? super C03941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteManagerImpl.this.parseGpxFile(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.gpx.RouteManagerImpl$startRoute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RouteManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.gpx.RouteManagerImpl", f = "RouteManager.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {237, 238, 263}, m = "startRoute", n = {"routeId", "userId", "routes", "routeId", "userId", "routes", "ongoingRoute", "routeId", "userId", "routes", "ongoingRoute", "newStartRoute"}, nl = {238, 240, 265}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
    static final class C03951 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C03951(Continuation<? super C03951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteManagerImpl.this.startRoute(null, this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.gpx.RouteManagerImpl$updateRemainingGpxPoints$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RouteManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.gpx.RouteManagerImpl", f = "RouteManager.kt", i = {0, 1, 1}, l = {225, 228}, m = "updateRemainingGpxPoints", n = {"userId", "userId", "ongoingRoute"}, nl = {227, 230}, s = {"L$0", "L$0", "L$1"}, v = 2)
    static final class C03961 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C03961(Continuation<? super C03961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteManagerImpl.this.updateRemainingGpxPoints(this);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.gpx.RouteManagerImpl$updateTitle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RouteManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.gpx.RouteManagerImpl", f = "RouteManager.kt", i = {0, 0, 0}, l = {219}, m = "updateTitle", n = {"route", "newTitle", "newRoute"}, nl = {220}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class C03971 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C03971(Continuation<? super C03971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteManagerImpl.this.updateTitle(null, null, this);
        }
    }

    @Inject
    public RouteManagerImpl(@ApplicationContext Context context, GpxRouteParser gpxRouteParser, RouteLocalDataSource routeLocalDataSource) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gpxRouteParser, "gpxRouteParser");
        Intrinsics.checkNotNullParameter(routeLocalDataSource, "routeLocalDataSource");
        this.context = context;
        this.gpxRouteParser = gpxRouteParser;
        this.routeLocalDataSource = routeLocalDataSource;
        this.searchPlaceManager = new SearchPlaceAsyncManager(context);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.piaggio.bike.data.gpx.RouteManager
    public Object parseGpxFile(Uri uri, Continuation<? super GpxParseResult> continuation) throws ParsingGpxException {
        C03941 c03941;
        List<Location> listExtractRoutePoints;
        List<Location> list;
        if (continuation instanceof C03941) {
            c03941 = (C03941) continuation;
            if ((c03941.label & Integer.MIN_VALUE) != 0) {
                c03941.label -= Integer.MIN_VALUE;
            } else {
                c03941 = new C03941(continuation);
            }
        } else {
            c03941 = new C03941(continuation);
        }
        Object objExtractWaypoints = c03941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03941.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objExtractWaypoints);
                Gpx gpx = this.gpxRouteParser.parse(uri);
                List<Track> tracks = gpx != null ? gpx.getTracks() : null;
                if (tracks == null || tracks.isEmpty()) {
                    listExtractRoutePoints = extractRoutePoints(gpx);
                    if (listExtractRoutePoints.size() < 2) {
                        listExtractRoutePoints = null;
                    }
                } else {
                    listExtractRoutePoints = extractTrackPoints(gpx);
                }
                List<Location> list2 = listExtractRoutePoints;
                if (list2 == null || list2.isEmpty() || listExtractRoutePoints.size() < 2) {
                    throw new ParsingGpxException("Track point is empty!");
                }
                c03941.L$0 = SpillingKt.nullOutSpilledVariable(uri);
                c03941.L$1 = SpillingKt.nullOutSpilledVariable(gpx);
                c03941.L$2 = listExtractRoutePoints;
                c03941.label = 1;
                objExtractWaypoints = extractWaypoints(listExtractRoutePoints, c03941);
                if (objExtractWaypoints == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = listExtractRoutePoints;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) c03941.L$2;
                ResultKt.throwOnFailure(objExtractWaypoints);
            }
            return new GpxParseResult((List) objExtractWaypoints, list);
        } catch (ParsingGpxException e) {
            throw e;
        } catch (Exception e2) {
            Timber.INSTANCE.e(e2);
            throw new ParsingGpxException(null, 1, null);
        }
    }

    @Override // com.piaggio.bike.data.gpx.RouteManager
    public Object getRoute(String str, Continuation<? super Route> continuation) throws ParsingGpxException {
        String id;
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser == null || (id = currentUser.getId()) == null) {
            throw new ParsingGpxException("User ID is null");
        }
        return this.routeLocalDataSource.getRouteById(id, str, continuation);
    }

    @Override // com.piaggio.bike.data.gpx.RouteManager
    public Object getRoutes(Continuation<? super List<Route>> continuation) throws ParsingGpxException {
        String id;
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser == null || (id = currentUser.getId()) == null) {
            throw new ParsingGpxException("User ID is null");
        }
        return this.routeLocalDataSource.getRoutes(id, continuation);
    }

    @Override // com.piaggio.bike.data.gpx.RouteManager
    public Object getOngoingRoute(Continuation<? super Route> continuation) throws ParsingGpxException {
        String id;
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser == null || (id = currentUser.getId()) == null) {
            throw new ParsingGpxException("User ID is null");
        }
        return this.routeLocalDataSource.getOngoingRoute(id, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x01a7, code lost:
    
        if (r0.insertRoute(r13, r3) == r4) goto L27;
     */
    @Override // com.piaggio.bike.data.gpx.RouteManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object insertRoute(String str, int i, long j, int i2, Bitmap bitmap, Uri uri, Continuation<? super Unit> continuation) throws Throwable {
        C03931 c03931;
        String string;
        String id;
        String strCreateThumbnailFile;
        Uri uri2;
        String strCreateGpxFile;
        String str2;
        int i3;
        int i4;
        long j2;
        Bitmap bitmap2 = bitmap;
        if (continuation instanceof C03931) {
            c03931 = (C03931) continuation;
            if ((c03931.label & Integer.MIN_VALUE) != 0) {
                c03931.label -= Integer.MIN_VALUE;
            } else {
                c03931 = new C03931(continuation);
            }
        } else {
            c03931 = new C03931(continuation);
        }
        Object nextDisplayOrder = c03931.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c03931.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(nextDisplayOrder);
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            User currentUser = DataManager.INSTANCE.getCurrentUser();
            if (currentUser == null || (id = currentUser.getId()) == null) {
                throw new ParsingGpxException("User ID is null");
            }
            strCreateThumbnailFile = createThumbnailFile(this.context, bitmap2, "gpx_thumbnail_" + string);
            uri2 = uri;
            strCreateGpxFile = createGpxFile(this.context, uri2, "gpx_data_" + string);
            RouteLocalDataSource routeLocalDataSource = this.routeLocalDataSource;
            c03931.L$0 = str;
            c03931.L$1 = bitmap2;
            c03931.L$2 = SpillingKt.nullOutSpilledVariable(uri2);
            c03931.L$3 = string;
            c03931.L$4 = id;
            c03931.L$5 = strCreateThumbnailFile;
            c03931.L$6 = strCreateGpxFile;
            c03931.I$0 = i;
            c03931.J$0 = j;
            c03931.I$1 = i2;
            c03931.label = 1;
            nextDisplayOrder = routeLocalDataSource.getNextDisplayOrder(id, c03931);
            if (nextDisplayOrder != coroutine_suspended) {
                str2 = str;
                i3 = i2;
                i4 = i;
                j2 = j;
            }
            return coroutine_suspended;
        }
        if (i5 == 1) {
            int i6 = c03931.I$1;
            long j3 = c03931.J$0;
            int i7 = c03931.I$0;
            strCreateGpxFile = (String) c03931.L$6;
            strCreateThumbnailFile = (String) c03931.L$5;
            id = (String) c03931.L$4;
            string = (String) c03931.L$3;
            Uri uri3 = (Uri) c03931.L$2;
            Bitmap bitmap3 = (Bitmap) c03931.L$1;
            String str3 = (String) c03931.L$0;
            ResultKt.throwOnFailure(nextDisplayOrder);
            i3 = i6;
            i4 = i7;
            j2 = j3;
            uri2 = uri3;
            bitmap2 = bitmap3;
            str2 = str3;
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i8 = c03931.I$2;
            int i9 = c03931.I$1;
            long j4 = c03931.J$0;
            int i10 = c03931.I$0;
            ResultKt.throwOnFailure(nextDisplayOrder);
        }
        return Unit.INSTANCE;
        String str4 = strCreateGpxFile;
        String str5 = strCreateThumbnailFile;
        String str6 = id;
        String str7 = string;
        int iIntValue = ((Number) nextDisplayOrder).intValue();
        Route route = new Route(str7, str6, str2, i4, j2, i3, str5, str4, null, null, iIntValue, 0L, 2816, null);
        Timber.INSTANCE.d("Insert route with id = " + str7 + ", thumbnailPath = " + bitmap2 + ", gpxPath = " + str4 + " ", new Object[0]);
        RouteLocalDataSource routeLocalDataSource2 = this.routeLocalDataSource;
        c03931.L$0 = SpillingKt.nullOutSpilledVariable(str2);
        c03931.L$1 = SpillingKt.nullOutSpilledVariable(bitmap2);
        c03931.L$2 = SpillingKt.nullOutSpilledVariable(uri2);
        c03931.L$3 = SpillingKt.nullOutSpilledVariable(str7);
        c03931.L$4 = SpillingKt.nullOutSpilledVariable(str6);
        c03931.L$5 = SpillingKt.nullOutSpilledVariable(str5);
        c03931.L$6 = SpillingKt.nullOutSpilledVariable(str4);
        c03931.L$7 = SpillingKt.nullOutSpilledVariable(route);
        c03931.I$0 = i4;
        c03931.J$0 = j2;
        c03931.I$1 = i3;
        c03931.I$2 = iIntValue;
        c03931.label = 2;
    }

    private final List<Location> extractTrackPoints(Gpx gpx) {
        List<Track> tracks;
        ArrayList arrayList = new ArrayList();
        if (gpx != null && (tracks = gpx.getTracks()) != null) {
            Iterator<T> it2 = tracks.iterator();
            while (it2.hasNext()) {
                List<TrackSegment> trackSegments = ((Track) it2.next()).getTrackSegments();
                Intrinsics.checkNotNullExpressionValue(trackSegments, "getTrackSegments(...)");
                Iterator<T> it3 = trackSegments.iterator();
                while (it3.hasNext()) {
                    List<TrackPoint> trackPoints = ((TrackSegment) it3.next()).getTrackPoints();
                    Intrinsics.checkNotNullExpressionValue(trackPoints, "getTrackPoints(...)");
                    arrayList.addAll(ConverterKt.convertTrackPointToLocation(trackPoints));
                }
            }
        }
        return arrayList;
    }

    private final List<Location> extractRoutePoints(Gpx gpx) {
        List<io.ticofab.androidgpxparser.parser.domain.Route> routes;
        ArrayList arrayList = new ArrayList();
        if (gpx != null && (routes = gpx.getRoutes()) != null) {
            Iterator<T> it2 = routes.iterator();
            while (it2.hasNext()) {
                List<RoutePoint> routePoints = ((io.ticofab.androidgpxparser.parser.domain.Route) it2.next()).getRoutePoints();
                Intrinsics.checkNotNullExpressionValue(routePoints, "getRoutePoints(...)");
                for (RoutePoint routePoint : routePoints) {
                    Double latitude = routePoint.getLatitude();
                    Intrinsics.checkNotNullExpressionValue(latitude, "getLatitude(...)");
                    double dDoubleValue = latitude.doubleValue();
                    Double longitude = routePoint.getLongitude();
                    Intrinsics.checkNotNullExpressionValue(longitude, "getLongitude(...)");
                    arrayList.add(new Location(new GeoCoordinates(dDoubleValue, longitude.doubleValue())));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object extractWaypoints(List<Location> list, Continuation<? super List<? extends WayPoint>> continuation) {
        C03911 c03911;
        WayPoint wayPoint;
        if (continuation instanceof C03911) {
            c03911 = (C03911) continuation;
            if ((c03911.label & Integer.MIN_VALUE) != 0) {
                c03911.label -= Integer.MIN_VALUE;
            } else {
                c03911 = new C03911(continuation);
            }
        } else {
            c03911 = new C03911(continuation);
        }
        Object objGenerateWaypointFromLocation = c03911.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03911.label;
        if (i != 0) {
            if (i == 1) {
                list = (List) c03911.L$0;
                ResultKt.throwOnFailure(objGenerateWaypointFromLocation);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wayPoint = (WayPoint) c03911.L$1;
                ResultKt.throwOnFailure(objGenerateWaypointFromLocation);
            }
            return CollectionsKt.listOf((Object[]) new WayPoint[]{wayPoint, (WayPoint) objGenerateWaypointFromLocation});
        }
        ResultKt.throwOnFailure(objGenerateWaypointFromLocation);
        Location location = (Location) CollectionsKt.first((List) list);
        String string = this.context.getString(R.string.gpx_import_route_start);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c03911.L$0 = list;
        c03911.label = 1;
        objGenerateWaypointFromLocation = generateWaypointFromLocation(location, string, c03911);
        if (objGenerateWaypointFromLocation != coroutine_suspended) {
        }
        return coroutine_suspended;
        WayPoint wayPoint2 = (WayPoint) objGenerateWaypointFromLocation;
        Location location2 = (Location) CollectionsKt.last((List) list);
        String string2 = this.context.getString(R.string.gpx_import_route_destination);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        c03911.L$0 = SpillingKt.nullOutSpilledVariable(list);
        c03911.L$1 = wayPoint2;
        c03911.label = 2;
        Object objGenerateWaypointFromLocation2 = generateWaypointFromLocation(location2, string2, c03911);
        if (objGenerateWaypointFromLocation2 != coroutine_suspended) {
            objGenerateWaypointFromLocation = objGenerateWaypointFromLocation2;
            wayPoint = wayPoint2;
            return CollectionsKt.listOf((Object[]) new WayPoint[]{wayPoint, (WayPoint) objGenerateWaypointFromLocation});
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object generateWaypointFromLocation(Location location, String str, Continuation<? super WayPoint> continuation) {
        C03921 c03921;
        if (continuation instanceof C03921) {
            c03921 = (C03921) continuation;
            if ((c03921.label & Integer.MIN_VALUE) != 0) {
                c03921.label -= Integer.MIN_VALUE;
            } else {
                c03921 = new C03921(continuation);
            }
        } else {
            c03921 = new C03921(continuation);
        }
        Object objFirst = c03921.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03921.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objFirst);
            GeoCoordinates coordinates = location.coordinates;
            Intrinsics.checkNotNullExpressionValue(coordinates, "coordinates");
            Flow<List<SearchResult>> flowSearchDestination = this.searchPlaceManager.searchDestination(coordinates);
            c03921.L$0 = SpillingKt.nullOutSpilledVariable(location);
            c03921.L$1 = str;
            c03921.L$2 = SpillingKt.nullOutSpilledVariable(coordinates);
            c03921.label = 1;
            objFirst = FlowKt.first(flowSearchDestination, c03921);
            if (objFirst == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c03921.L$1;
            ResultKt.throwOnFailure(objFirst);
        }
        SearchResult searchResult = (SearchResult) CollectionsKt.first((List) objFirst);
        Point pointBuild = new WayPoint.Builder().setLatitude(Boxing.boxDouble(searchResult.getLatitude())).setLongitude(Boxing.boxDouble(searchResult.getLongitude())).setName(searchResult.getAddress()).setDesc(str).build();
        Intrinsics.checkNotNull(pointBuild, "null cannot be cast to non-null type io.ticofab.androidgpxparser.parser.domain.WayPoint");
        return (WayPoint) pointBuild;
    }

    private final String createThumbnailFile(Context context, Bitmap bitmap, String fileName) throws Throwable {
        if (bitmap == null) {
            return null;
        }
        String str = context.getFilesDir().getPath() + File.separator + "gpx" + File.separator + fileName;
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        File fileCreateFileFromBitmap = XRFileUtils.INSTANCE.createFileFromBitmap(bitmap, str);
        if (fileCreateFileFromBitmap != null) {
            return fileCreateFileFromBitmap.getPath();
        }
        return null;
    }

    private final String createGpxFile(Context context, Uri uri, String fileName) throws Throwable {
        String str = context.getFilesDir().getPath() + File.separator + "gpx" + File.separator + fileName;
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        File fileCreateFileFromUri = XRFileUtils.INSTANCE.createFileFromUri(context, uri, str);
        Intrinsics.checkNotNull(fileCreateFileFromUri);
        String path = fileCreateFileFromUri.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.piaggio.bike.data.gpx.RouteManager
    public Object deleteRoute(Route route, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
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
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RouteLocalDataSource routeLocalDataSource = this.routeLocalDataSource;
            String id = route.getId();
            anonymousClass1.L$0 = route;
            anonymousClass1.label = 1;
            if (routeLocalDataSource.deleteRoute(id, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            route = (Route) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        String thumbnailPath = route.getThumbnailPath();
        if (thumbnailPath != null && thumbnailPath.length() != 0) {
            String thumbnailPath2 = route.getThumbnailPath();
            Intrinsics.checkNotNull(thumbnailPath2);
            File file = new File(thumbnailPath2);
            if (file.exists()) {
                file.delete();
            }
        }
        String gpxPath = route.getGpxPath();
        if (gpxPath != null && gpxPath.length() != 0) {
            String gpxPath2 = route.getGpxPath();
            Intrinsics.checkNotNull(gpxPath2);
            File file2 = new File(gpxPath2);
            if (file2.exists()) {
                file2.delete();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.piaggio.bike.data.gpx.RouteManager
    public Object updateTitle(Route route, String str, Continuation<? super Route> continuation) {
        C03971 c03971;
        if (continuation instanceof C03971) {
            c03971 = (C03971) continuation;
            if ((c03971.label & Integer.MIN_VALUE) != 0) {
                c03971.label -= Integer.MIN_VALUE;
            } else {
                c03971 = new C03971(continuation);
            }
        } else {
            c03971 = new C03971(continuation);
        }
        Object obj = c03971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03971.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Route route2 = (Route) c03971.L$2;
            ResultKt.throwOnFailure(obj);
            return route2;
        }
        ResultKt.throwOnFailure(obj);
        Route route3 = new Route(route.getId(), route.getUserId(), str, route.getWaypointCount(), route.getDuration(), route.getDistance(), route.getThumbnailPath(), route.getGpxPath(), null, null, 0, 0L, 3840, null);
        RouteLocalDataSource routeLocalDataSource = this.routeLocalDataSource;
        Route[] routeArr = {route3};
        c03971.L$0 = SpillingKt.nullOutSpilledVariable(route);
        c03971.L$1 = SpillingKt.nullOutSpilledVariable(str);
        c03971.L$2 = route3;
        c03971.label = 1;
        return routeLocalDataSource.updateRoute(routeArr, c03971) == coroutine_suspended ? coroutine_suspended : route3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.piaggio.bike.data.gpx.RouteManager
    public Object updateRemainingGpxPoints(Continuation<? super Route> continuation) {
        C03961 c03961;
        String id;
        if (continuation instanceof C03961) {
            c03961 = (C03961) continuation;
            if ((c03961.label & Integer.MIN_VALUE) != 0) {
                c03961.label -= Integer.MIN_VALUE;
            } else {
                c03961 = new C03961(continuation);
            }
        } else {
            c03961 = new C03961(continuation);
        }
        Object ongoingRoute = c03961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03961.label;
        if (i == 0) {
            ResultKt.throwOnFailure(ongoingRoute);
            User currentUser = DataManager.INSTANCE.getCurrentUser();
            id = currentUser != null ? currentUser.getId() : null;
            Intrinsics.checkNotNull(id);
            RouteLocalDataSource routeLocalDataSource = this.routeLocalDataSource;
            c03961.L$0 = SpillingKt.nullOutSpilledVariable(id);
            c03961.label = 1;
            ongoingRoute = routeLocalDataSource.getOngoingRoute(id, c03961);
            if (ongoingRoute != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Route route = (Route) c03961.L$1;
            ResultKt.throwOnFailure(ongoingRoute);
            return route;
        }
        id = (String) c03961.L$0;
        ResultKt.throwOnFailure(ongoingRoute);
        Route route2 = (Route) ongoingRoute;
        if (route2 == null) {
            return null;
        }
        route2.setRemainingPoints(Route.INSTANCE.convertLocationsToParcelablePoints(NavigatorMap.INSTANCE.getSharedInstance().getTrackPointsList()));
        RouteLocalDataSource routeLocalDataSource2 = this.routeLocalDataSource;
        Route[] routeArr = {route2};
        c03961.L$0 = SpillingKt.nullOutSpilledVariable(id);
        c03961.L$1 = route2;
        c03961.label = 2;
        return routeLocalDataSource2.updateRoute(routeArr, c03961) == coroutine_suspended ? coroutine_suspended : route2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00de  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:44:0x013d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.piaggio.bike.data.gpx.RouteManager
    public Object startRoute(String str, Continuation<? super Route> continuation) {
        C03951 c03951;
        ArrayList arrayList;
        String str2;
        String str3;
        Route route;
        String str4;
        Route route2;
        String id;
        RouteLocalDataSource routeLocalDataSource;
        Route[] routeArr;
        if (continuation instanceof C03951) {
            c03951 = (C03951) continuation;
            if ((c03951.label & Integer.MIN_VALUE) != 0) {
                c03951.label -= Integer.MIN_VALUE;
            } else {
                c03951 = new C03951(continuation);
            }
        } else {
            c03951 = new C03951(continuation);
        }
        Object obj = c03951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03951.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            User currentUser = DataManager.INSTANCE.getCurrentUser();
            String id2 = currentUser != null ? currentUser.getId() : null;
            Intrinsics.checkNotNull(id2);
            arrayList = new ArrayList();
            RouteLocalDataSource routeLocalDataSource2 = this.routeLocalDataSource;
            c03951.L$0 = str;
            c03951.L$1 = id2;
            c03951.L$2 = arrayList;
            c03951.label = 1;
            Object ongoingRoute = routeLocalDataSource2.getOngoingRoute(id2, c03951);
            if (ongoingRoute != coroutine_suspended) {
                str2 = id2;
                obj = ongoingRoute;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ArrayList arrayList2 = (ArrayList) c03951.L$2;
            String str5 = (String) c03951.L$1;
            String str6 = (String) c03951.L$0;
            ResultKt.throwOnFailure(obj);
            arrayList = arrayList2;
            str = str6;
            str2 = str5;
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Route route3 = (Route) c03951.L$4;
                ResultKt.throwOnFailure(obj);
                return route3;
            }
            route = (Route) c03951.L$3;
            arrayList = (ArrayList) c03951.L$2;
            str4 = (String) c03951.L$1;
            str3 = (String) c03951.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Intrinsics.checkNotNull(obj);
        route2 = (Route) obj;
        if (route != null) {
            id = route.getId();
        } else {
            id = null;
        }
        if (Intrinsics.areEqual(id, route2.getId())) {
            route2.setRemainingPoints(null);
            Boxing.boxBoolean(arrayList.add(route2));
        } else {
            if (route != null) {
                route.setStatus(Route.Status.Idle.INSTANCE);
                route.setRemainingPoints(null);
                arrayList.add(route);
            }
            route2.setStatus(Route.Status.Ongoing.INSTANCE);
            route2.setRemainingPoints(null);
            arrayList.add(route2);
        }
        routeLocalDataSource = this.routeLocalDataSource;
        Route[] routeArr2 = (Route[]) arrayList.toArray(new Route[0]);
        routeArr = (Route[]) Arrays.copyOf(routeArr2, routeArr2.length);
        c03951.L$0 = SpillingKt.nullOutSpilledVariable(str3);
        c03951.L$1 = SpillingKt.nullOutSpilledVariable(str4);
        c03951.L$2 = SpillingKt.nullOutSpilledVariable(arrayList);
        c03951.L$3 = SpillingKt.nullOutSpilledVariable(route);
        c03951.L$4 = route2;
        c03951.label = 3;
        if (routeLocalDataSource.updateRoute(routeArr, c03951) != coroutine_suspended) {
            return coroutine_suspended;
        }
        return route2;
        Route route4 = (Route) obj;
        RouteLocalDataSource routeLocalDataSource3 = this.routeLocalDataSource;
        c03951.L$0 = SpillingKt.nullOutSpilledVariable(str);
        c03951.L$1 = SpillingKt.nullOutSpilledVariable(str2);
        c03951.L$2 = arrayList;
        c03951.L$3 = route4;
        c03951.label = 2;
        Object routeById = routeLocalDataSource3.getRouteById(str2, str, c03951);
        if (routeById != coroutine_suspended) {
            String str7 = str2;
            str3 = str;
            route = route4;
            obj = routeById;
            str4 = str7;
            Intrinsics.checkNotNull(obj);
            route2 = (Route) obj;
            if (route != null) {
                id = route.getId();
            } else {
                id = null;
            }
            if (Intrinsics.areEqual(id, route2.getId())) {
                route2.setRemainingPoints(null);
                Boxing.boxBoolean(arrayList.add(route2));
            } else {
                if (route != null) {
                    route.setStatus(Route.Status.Idle.INSTANCE);
                    route.setRemainingPoints(null);
                    arrayList.add(route);
                }
                route2.setStatus(Route.Status.Ongoing.INSTANCE);
                route2.setRemainingPoints(null);
                arrayList.add(route2);
            }
            routeLocalDataSource = this.routeLocalDataSource;
            Route[] routeArr3 = (Route[]) arrayList.toArray(new Route[0]);
            routeArr = (Route[]) Arrays.copyOf(routeArr3, routeArr3.length);
            c03951.L$0 = SpillingKt.nullOutSpilledVariable(str3);
            c03951.L$1 = SpillingKt.nullOutSpilledVariable(str4);
            c03951.L$2 = SpillingKt.nullOutSpilledVariable(arrayList);
            c03951.L$3 = SpillingKt.nullOutSpilledVariable(route);
            c03951.L$4 = route2;
            c03951.label = 3;
            if (routeLocalDataSource.updateRoute(routeArr, c03951) != coroutine_suspended) {
                return route2;
            }
        }
        return coroutine_suspended;
    }

    @Override // com.piaggio.bike.data.gpx.RouteManager
    public Object stopRoute(Route route, boolean z, Continuation<? super Unit> continuation) {
        if (z) {
            route.setStatus(Route.Status.Idle.INSTANCE);
            route.setRemainingPoints(null);
        } else {
            route.setRemainingPoints(Route.INSTANCE.convertLocationsToParcelablePoints(NavigatorMap.INSTANCE.getSharedInstance().getTrackPointsList()));
        }
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(route);
        RouteLocalDataSource routeLocalDataSource = this.routeLocalDataSource;
        Route[] routeArr = (Route[]) arrayListArrayListOf.toArray(new Route[0]);
        Object objUpdateRoute = routeLocalDataSource.updateRoute((Route[]) Arrays.copyOf(routeArr, routeArr.length), continuation);
        return objUpdateRoute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateRoute : Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.data.gpx.RouteManager
    public Object updateRoutes(List<Route> list, Continuation<? super Unit> continuation) {
        RouteLocalDataSource routeLocalDataSource = this.routeLocalDataSource;
        Route[] routeArr = (Route[]) list.toArray(new Route[0]);
        Object objUpdateRoute = routeLocalDataSource.updateRoute((Route[]) Arrays.copyOf(routeArr, routeArr.length), continuation);
        return objUpdateRoute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateRoute : Unit.INSTANCE;
    }
}
