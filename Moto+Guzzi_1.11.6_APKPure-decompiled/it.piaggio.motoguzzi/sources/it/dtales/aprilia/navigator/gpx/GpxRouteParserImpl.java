package it.dtales.aprilia.navigator.gpx;

import android.content.Context;
import android.net.Uri;
import dagger.hilt.android.qualifiers.ApplicationContext;
import io.ticofab.androidgpxparser.parser.GPXParser;
import io.ticofab.androidgpxparser.parser.domain.Gpx;
import io.ticofab.androidgpxparser.parser.domain.Route;
import io.ticofab.androidgpxparser.parser.domain.RoutePoint;
import io.ticofab.androidgpxparser.parser.domain.Track;
import io.ticofab.androidgpxparser.parser.domain.TrackSegment;
import it.dtales.aprilia.navigator.gpx.exception.ParsingGpxException;
import java.io.InputStream;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: GpxRouteParser.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lit/dtales/aprilia/navigator/gpx/GpxRouteParserImpl;", "Lit/dtales/aprilia/navigator/gpx/GpxRouteParser;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mParser", "Lio/ticofab/androidgpxparser/parser/GPXParser;", "parse", "Lio/ticofab/androidgpxparser/parser/domain/Gpx;", "uri", "Landroid/net/Uri;", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GpxRouteParserImpl implements GpxRouteParser {
    private final Context context;
    private GPXParser mParser;

    @Inject
    public GpxRouteParserImpl(@ApplicationContext Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.mParser = new GPXParser();
    }

    @Override // it.dtales.aprilia.navigator.gpx.GpxRouteParser
    public Gpx parse(Uri uri) throws Throwable {
        Track track;
        Intrinsics.checkNotNullParameter(uri, "uri");
        InputStream inputStream = null;
        try {
            InputStream inputStreamOpenInputStream = this.context.getContentResolver().openInputStream(uri);
            try {
                Gpx gpx = this.mParser.parse(inputStreamOpenInputStream);
                if (gpx == null) {
                    throw new ParsingGpxException("Error parsing gpx track!");
                }
                Timber.Companion companion = Timber.INSTANCE;
                List<Track> tracks = gpx.getTracks();
                companion.d("Parsed data with track count = " + (tracks != null ? Integer.valueOf(tracks.size()) : null), new Object[0]);
                List<Track> tracks2 = gpx.getTracks();
                List<TrackSegment> trackSegments = (tracks2 == null || (track = (Track) CollectionsKt.firstOrNull((List) tracks2)) == null) ? null : track.getTrackSegments();
                if (trackSegments == null || trackSegments.isEmpty()) {
                    List<Route> routes = gpx.getRoutes();
                    Intrinsics.checkNotNullExpressionValue(routes, "getRoutes(...)");
                    Route route = (Route) CollectionsKt.firstOrNull((List) routes);
                    List<RoutePoint> routePoints = route != null ? route.getRoutePoints() : null;
                    if (routePoints == null || routePoints.isEmpty()) {
                        throw new ParsingGpxException("Empty track");
                    }
                }
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                return gpx;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
