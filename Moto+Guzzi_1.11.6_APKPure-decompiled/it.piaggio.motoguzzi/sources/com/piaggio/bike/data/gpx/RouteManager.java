package com.piaggio.bike.data.gpx;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.gigya.android.sdk.GigyaDefinitions;
import com.piaggio.bike.data.gpx.model.GpxParseResult;
import com.piaggio.bike.data.gpx.model.Route;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: RouteManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\rH¦@¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\u000eJ@\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\bH¦@¢\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\nH¦@¢\u0006\u0002\u0010 J\u0010\u0010!\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\"\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\u001e\u0010#\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010$\u001a\u00020%H¦@¢\u0006\u0002\u0010&J\u001c\u0010'\u001a\u00020\u00112\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0\rH¦@¢\u0006\u0002\u0010)¨\u0006*À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/gpx/RouteManager;", "", "parseGpxFile", "Lcom/piaggio/bike/data/gpx/model/GpxParseResult;", "uri", "Landroid/net/Uri;", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRoute", "Lcom/piaggio/bike/data/gpx/model/Route;", "routeId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRoutes", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOngoingRoute", "insertRoute", "", "title", "wayPoints", "", TypedValues.TransitionType.S_DURATION, "", "distance", "thumbnail", "Landroid/graphics/Bitmap;", "(Ljava/lang/String;IJILandroid/graphics/Bitmap;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteRoute", "route", "(Lcom/piaggio/bike/data/gpx/model/Route;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTitle", "newTitle", "(Lcom/piaggio/bike/data/gpx/model/Route;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRemainingGpxPoints", "startRoute", "stopRoute", GigyaDefinitions.Plugin.FINISHED, "", "(Lcom/piaggio/bike/data/gpx/model/Route;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRoutes", "newRoutes", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RouteManager {
    Object deleteRoute(Route route, Continuation<? super Unit> continuation);

    Object getOngoingRoute(Continuation<? super Route> continuation);

    Object getRoute(String str, Continuation<? super Route> continuation);

    Object getRoutes(Continuation<? super List<Route>> continuation);

    Object insertRoute(String str, int i, long j, int i2, Bitmap bitmap, Uri uri, Continuation<? super Unit> continuation);

    Object parseGpxFile(Uri uri, Continuation<? super GpxParseResult> continuation);

    Object startRoute(String str, Continuation<? super Route> continuation);

    Object stopRoute(Route route, boolean z, Continuation<? super Unit> continuation);

    Object updateRemainingGpxPoints(Continuation<? super Route> continuation);

    Object updateRoutes(List<Route> list, Continuation<? super Unit> continuation);

    Object updateTitle(Route route, String str, Continuation<? super Route> continuation);
}
