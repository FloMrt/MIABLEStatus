package it.dtales.aprilia.navigator.places;

import android.content.Context;
import com.appdoit.utils.network.NetworkUtilsKt;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.core.GeoCorridor;
import com.here.sdk.core.LanguageCode;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.core.threading.TaskHandle;
import com.here.sdk.routing.Route;
import com.here.sdk.search.OfflineSearchEngine;
import com.here.sdk.search.Place;
import com.here.sdk.search.SearchCallback;
import com.here.sdk.search.SearchEngine;
import com.here.sdk.search.SearchError;
import com.here.sdk.search.SearchOptions;
import com.here.sdk.search.SuggestCallback;
import com.here.sdk.search.Suggestion;
import com.here.sdk.search.TextQuery;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import it.dtales.aprilia.navigator.constant.MapConstant;
import it.dtales.aprilia.navigator.places.model.SavedRoute;
import it.dtales.aprilia.navigator.places.model.SearchResult;
import it.dtales.aprilia.navigator.places.model.SearchResultKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import timber.log.Timber;

/* JADX INFO: compiled from: SearchPlaceManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0003DEFB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.H\u0016J\"\u00100\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010.H\u0016J&\u00101\u001a\u00020*2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020(2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208J\u001e\u00101\u001a\u00020*2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020(2\u0006\u00105\u001a\u000206J\"\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0;0:2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020=J\u0016\u0010?\u001a\u00020*2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020(J\u000e\u0010C\u001a\u00020*2\u0006\u0010B\u001a\u00020(R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lit/dtales/aprilia/navigator/places/SearchPlaceManager;", "Lcom/here/sdk/search/SuggestCallback;", "Lcom/here/sdk/search/SearchCallback;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "delegate", "Lit/dtales/aprilia/navigator/places/SearchPlaceManager$Delegate;", "<init>", "(Landroid/content/Context;Lit/dtales/aprilia/navigator/places/SearchPlaceManager$Delegate;)V", "getDelegate", "()Lit/dtales/aprilia/navigator/places/SearchPlaceManager$Delegate;", "setDelegate", "(Lit/dtales/aprilia/navigator/places/SearchPlaceManager$Delegate;)V", "gasStationList", "", "Lcom/here/sdk/search/Place;", "getGasStationList", "()Ljava/util/List;", "setGasStationList", "(Ljava/util/List;)V", "gasStationSearchError", "", "getGasStationSearchError", "()Z", "setGasStationSearchError", "(Z)V", "isGasStationSearch", "onlineSearchEngine", "Lcom/here/sdk/search/SearchEngine;", "offlineSearchEngine", "Lcom/here/sdk/search/OfflineSearchEngine;", "searchOptions", "Lcom/here/sdk/search/SearchOptions;", "mSearchTask", "Lcom/here/sdk/core/threading/TaskHandle;", "lastSearchAlongRouteData", "Lit/dtales/aprilia/navigator/places/SearchPlaceManager$SearchAlongRouteData;", "cachedSuggestQuery", "Lcom/here/sdk/search/TextQuery;", "cachedSearchCoordinates", "Lcom/here/sdk/core/GeoCoordinates;", "onSuggestCompleted", "", "searchError", "Lcom/here/sdk/search/SearchError;", "list", "", "Lcom/here/sdk/search/Suggestion;", "onSearchCompleted", "searchAlongARoute", "route", "Lcom/here/sdk/routing/Route;", "centerCoordinates", "languageCode", "Lcom/here/sdk/core/LanguageCode;", "halfWidthInMeters", "", "fetchPlaceInLatin", "Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Result;", "latitude", "", "longitude", "suggestDestination", "text", "", "coordinates", "searchDestination", "Delegate", "Companion", "SearchAlongRouteData", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SearchPlaceManager implements SuggestCallback, SearchCallback {
    private static final String INCOMPLETE_LAST_TRIP = "incompleteLastTripKey";
    private static final int MAX_SAVED_SEARCH_COUNT = 10;
    private static final int MAX_SEARCH_ITEM = 30;
    private static final String MIGRATE_SEARCH_KEY = "migratedSearchKey";
    private static final int MIN_QUERY_TEXT_LENGTH = 3;
    private static final String SAVED_LAST_ROUTES_KEY = "savedLastRoutesKe";
    private static final String SAVED_ROUTE_KEY = "savedRoute";
    private static final String SAVED_SEARCH_KEY = "savedSearch";
    private static final String SHARED_PREFERENCE_KEY = "navigatorSearchSettings";
    private GeoCoordinates cachedSearchCoordinates;
    private TextQuery cachedSuggestQuery;
    private final Context context;
    private Delegate delegate;
    private List<Place> gasStationList;
    private boolean gasStationSearchError;
    private boolean isGasStationSearch;
    private SearchAlongRouteData lastSearchAlongRouteData;
    private TaskHandle mSearchTask;
    private final OfflineSearchEngine offlineSearchEngine;
    private final SearchEngine onlineSearchEngine;
    private final SearchOptions searchOptions;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Gson mMapper = new GsonBuilder().create();

    /* JADX INFO: compiled from: SearchPlaceManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lit/dtales/aprilia/navigator/places/SearchPlaceManager$Delegate;", "", "onSearchResultAvailable", "", "list", "", "Lit/dtales/aprilia/navigator/places/model/SearchResult;", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onSearchResultAvailable(List<SearchResult> list);
    }

    public SearchPlaceManager(Context context, Delegate delegate) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        SearchOptions searchOptions = new SearchOptions();
        this.searchOptions = searchOptions;
        searchOptions.maxItems = 30;
        searchOptions.languageCode = MapConstant.INSTANCE.getMapLanguageCode();
        try {
            this.onlineSearchEngine = new SearchEngine();
            this.offlineSearchEngine = new OfflineSearchEngine();
            this.delegate = delegate;
        } catch (InstantiationErrorException e) {
            throw new RuntimeException("Initialization failed: " + e.getMessage());
        }
    }

    public final Delegate getDelegate() {
        return this.delegate;
    }

    public final void setDelegate(Delegate delegate) {
        this.delegate = delegate;
    }

    public final List<Place> getGasStationList() {
        return this.gasStationList;
    }

    public final void setGasStationList(List<Place> list) {
        this.gasStationList = list;
    }

    public final boolean getGasStationSearchError() {
        return this.gasStationSearchError;
    }

    public final void setGasStationSearchError(boolean z) {
        this.gasStationSearchError = z;
    }

    /* JADX INFO: compiled from: SearchPlaceManager.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u001c\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019J\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u001c\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019J\u000e\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015J\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130 2\u0006\u0010\u0014\u001a\u00020\u0015J\u001c\u0010!\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0 J\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130 2\u0006\u0010\u0014\u001a\u00020\u0015J\u0018\u0010#\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0013J\u0016\u0010$\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0013J\u000e\u0010%\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lit/dtales/aprilia/navigator/places/SearchPlaceManager$Companion;", "", "<init>", "()V", "mMapper", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "SHARED_PREFERENCE_KEY", "", "SAVED_SEARCH_KEY", "MIGRATE_SEARCH_KEY", "SAVED_ROUTE_KEY", "SAVED_LAST_ROUTES_KEY", "INCOMPLETE_LAST_TRIP", "MAX_SAVED_SEARCH_COUNT", "", "MAX_SEARCH_ITEM", "MIN_QUERY_TEXT_LENGTH", "getLastNavigationList", "Lit/dtales/aprilia/navigator/places/model/SavedRoute;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "saveLastNavigation", "", "route", "", "Lit/dtales/aprilia/navigator/places/model/SearchResult;", "deleteLastNavigation", "getIncompleteTrip", "saveIncompleteTrip", "deleteIncompleteTrip", "getSavedRouteList", "Ljava/util/ArrayList;", "saveRoute", "getNavigationList", "saveNavigation", "deleteRoute", "clearAll", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SavedRoute getLastNavigationList(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getSharedPreferences(SearchPlaceManager.SHARED_PREFERENCE_KEY, 0).getString(SearchPlaceManager.SAVED_LAST_ROUTES_KEY, null);
            if (string == null) {
                return null;
            }
            Object objFromJson = SearchPlaceManager.mMapper.fromJson(string, new TypeToken<ArrayList<SavedRoute>>() { // from class: it.dtales.aprilia.navigator.places.SearchPlaceManager$Companion$getLastNavigationList$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (SavedRoute) CollectionsKt.firstOrNull((List) objFromJson);
        }

        public final void saveLastNavigation(Context context, List<SearchResult> route) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(route, "route");
            ArrayList arrayList = new ArrayList();
            arrayList.add(0, new SavedRoute(route));
            context.getSharedPreferences(SearchPlaceManager.SHARED_PREFERENCE_KEY, 0).edit().putString(SearchPlaceManager.SAVED_LAST_ROUTES_KEY, SearchPlaceManager.mMapper.toJson(arrayList)).apply();
        }

        public final void deleteLastNavigation(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.getSharedPreferences(SearchPlaceManager.SHARED_PREFERENCE_KEY, 0).edit().remove(SearchPlaceManager.SAVED_LAST_ROUTES_KEY).apply();
        }

        public final SavedRoute getIncompleteTrip(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getSharedPreferences(SearchPlaceManager.SHARED_PREFERENCE_KEY, 0).getString(SearchPlaceManager.INCOMPLETE_LAST_TRIP, null);
            if (string == null) {
                return null;
            }
            return (SavedRoute) SearchPlaceManager.mMapper.fromJson(string, new TypeToken<SavedRoute>() { // from class: it.dtales.aprilia.navigator.places.SearchPlaceManager$Companion$getIncompleteTrip$1
            }.getType());
        }

        public final void saveIncompleteTrip(Context context, List<SearchResult> route) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(route, "route");
            context.getSharedPreferences(SearchPlaceManager.SHARED_PREFERENCE_KEY, 0).edit().putString(SearchPlaceManager.INCOMPLETE_LAST_TRIP, SearchPlaceManager.mMapper.toJson(new SavedRoute(route))).apply();
        }

        public final void deleteIncompleteTrip(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.getSharedPreferences(SearchPlaceManager.SHARED_PREFERENCE_KEY, 0).edit().remove(SearchPlaceManager.INCOMPLETE_LAST_TRIP).apply();
        }

        public final ArrayList<SavedRoute> getSavedRouteList(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getSharedPreferences(SearchPlaceManager.SHARED_PREFERENCE_KEY, 0).getString(SearchPlaceManager.SAVED_ROUTE_KEY, null);
            if (string != null) {
                Object objFromJson = SearchPlaceManager.mMapper.fromJson(string, new TypeToken<ArrayList<SavedRoute>>() { // from class: it.dtales.aprilia.navigator.places.SearchPlaceManager$Companion$getSavedRouteList$1
                }.getType());
                Intrinsics.checkNotNull(objFromJson);
                return (ArrayList) objFromJson;
            }
            return new ArrayList<>();
        }

        public final void saveRoute(Context context, ArrayList<SearchResult> route) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(route, "route");
            ArrayList<SavedRoute> savedRouteList = getSavedRouteList(context);
            SavedRoute savedRoute = new SavedRoute(route);
            Iterator<SavedRoute> it2 = savedRouteList.iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i = -1;
                    break;
                } else if (Intrinsics.areEqual(it2.next(), savedRoute)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == 0) {
                return;
            }
            if (i != -1) {
                savedRouteList.remove(i);
                savedRouteList.add(0, savedRoute);
            } else {
                savedRouteList.add(0, savedRoute);
            }
            context.getSharedPreferences(SearchPlaceManager.SHARED_PREFERENCE_KEY, 0).edit().putString(SearchPlaceManager.SAVED_ROUTE_KEY, SearchPlaceManager.mMapper.toJson(savedRouteList)).apply();
        }

        public final ArrayList<SavedRoute> getNavigationList(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = context.getSharedPreferences(SearchPlaceManager.SHARED_PREFERENCE_KEY, 0).getString(SearchPlaceManager.MIGRATE_SEARCH_KEY, null);
            if (string != null) {
                Object objFromJson = SearchPlaceManager.mMapper.fromJson(string, new TypeToken<ArrayList<SavedRoute>>() { // from class: it.dtales.aprilia.navigator.places.SearchPlaceManager$Companion$getNavigationList$1
                }.getType());
                Intrinsics.checkNotNull(objFromJson);
                return (ArrayList) objFromJson;
            }
            return new ArrayList<>();
        }

        public final void saveNavigation(Context context, SavedRoute route) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (route == null) {
                return;
            }
            ArrayList<SavedRoute> navigationList = getNavigationList(context);
            int i = -1;
            int i2 = 0;
            for (Object obj : navigationList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual((SavedRoute) obj, route)) {
                    i = i2;
                }
                i2 = i3;
            }
            if (i != -1) {
                navigationList.remove(i);
            }
            navigationList.add(0, route);
            if (navigationList.size() > 10) {
                navigationList.remove(navigationList.size() - 1);
            }
            context.getSharedPreferences(SearchPlaceManager.SHARED_PREFERENCE_KEY, 0).edit().putString(SearchPlaceManager.MIGRATE_SEARCH_KEY, SearchPlaceManager.mMapper.toJson(navigationList)).apply();
        }

        public final void deleteRoute(Context context, SavedRoute route) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(route, "route");
            ArrayList<SavedRoute> savedRouteList = getSavedRouteList(context);
            savedRouteList.remove(route);
            context.getSharedPreferences(SearchPlaceManager.SHARED_PREFERENCE_KEY, 0).edit().putString(SearchPlaceManager.SAVED_ROUTE_KEY, SearchPlaceManager.mMapper.toJson(savedRouteList)).apply();
        }

        public final void clearAll(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.getSharedPreferences(SearchPlaceManager.SHARED_PREFERENCE_KEY, 0).edit().clear().apply();
        }
    }

    @Override // com.here.sdk.search.SuggestCallback
    public void onSuggestCompleted(SearchError searchError, List<Suggestion> list) {
        TextQuery textQuery;
        if (searchError != null) {
            if ((searchError == SearchError.TIMED_OUT || searchError == SearchError.SERVER_UNREACHABLE) && (textQuery = this.cachedSuggestQuery) != null) {
                this.offlineSearchEngine.suggestByText(textQuery, this.searchOptions, this);
            }
            if (searchError != SearchError.OPERATION_CANCELLED) {
                Timber.INSTANCE.d("Suggest error " + searchError.name(), new Object[0]);
                return;
            }
            return;
        }
        this.mSearchTask = null;
        Intrinsics.checkNotNull(list);
        List<SearchResult> listSuggestionsToSearchResults = SearchResultKt.suggestionsToSearchResults(list);
        Delegate delegate = this.delegate;
        if (delegate != null) {
            delegate.onSearchResultAvailable(listSuggestionsToSearchResults);
        }
    }

    @Override // com.here.sdk.search.SearchCallback
    public void onSearchCompleted(SearchError searchError, List<Place> list) {
        GeoCoordinates geoCoordinates;
        if (!this.isGasStationSearch) {
            if (searchError != null) {
                if ((searchError == SearchError.TIMED_OUT || searchError == SearchError.SERVER_UNREACHABLE) && (geoCoordinates = this.cachedSearchCoordinates) != null) {
                    this.offlineSearchEngine.searchByCoordinates(geoCoordinates, this.searchOptions, this);
                }
                if (searchError != SearchError.OPERATION_CANCELLED) {
                    Timber.INSTANCE.d("Search error " + searchError.name(), new Object[0]);
                    return;
                }
            }
            this.mSearchTask = null;
            Intrinsics.checkNotNull(list);
            List<SearchResult> listPlacesToSearchResults = SearchResultKt.placesToSearchResults(list);
            Delegate delegate = this.delegate;
            if (delegate != null) {
                delegate.onSearchResultAvailable(listPlacesToSearchResults);
                return;
            }
            return;
        }
        this.isGasStationSearch = false;
        if (searchError != null) {
            Timber.INSTANCE.d("No gas stations found along the route. Error: " + searchError, new Object[0]);
            this.gasStationSearchError = true;
            return;
        }
        Timber.INSTANCE.d("Search along route found " + (list != null ? Integer.valueOf(list.size()) : null) + " gas stations:", new Object[0]);
        if (list != null) {
            if (!list.isEmpty() && list.size() > 1) {
                CollectionsKt.sortWith(list, new Comparator() { // from class: it.dtales.aprilia.navigator.places.SearchPlaceManager$onSearchCompleted$lambda$1$$inlined$sortBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((Place) t).getDistanceInMeters(), ((Place) t2).getDistanceInMeters());
                    }
                });
            }
            this.gasStationList = list;
        }
    }

    public final void searchAlongARoute(Route route, GeoCoordinates centerCoordinates, LanguageCode languageCode, int halfWidthInMeters) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(centerCoordinates, "centerCoordinates");
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        this.gasStationSearchError = false;
        TextQuery textQuery = new TextQuery("gas station", new TextQuery.Area(new GeoCorridor(route.getGeometry().vertices, halfWidthInMeters), centerCoordinates));
        SearchOptions searchOptions = new SearchOptions();
        searchOptions.languageCode = languageCode;
        searchOptions.maxItems = 10;
        this.lastSearchAlongRouteData = new SearchAlongRouteData(route, centerCoordinates, languageCode, halfWidthInMeters);
        this.isGasStationSearch = true;
        if (!NetworkUtilsKt.hasConnectivity(this.context)) {
            this.offlineSearchEngine.searchByText(textQuery, searchOptions, this);
        } else {
            this.onlineSearchEngine.searchByText(textQuery, searchOptions, this);
        }
    }

    public final void searchAlongARoute(Route route, GeoCoordinates centerCoordinates, LanguageCode languageCode) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(centerCoordinates, "centerCoordinates");
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        searchAlongARoute(route, centerCoordinates, languageCode, 500);
    }

    /* JADX INFO: renamed from: it.dtales.aprilia.navigator.places.SearchPlaceManager$fetchPlaceInLatin$1, reason: invalid class name */
    /* JADX INFO: compiled from: SearchPlaceManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lkotlin/Result;", "Lcom/here/sdk/search/Place;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "it.dtales.aprilia.navigator.places.SearchPlaceManager$fetchPlaceInLatin$1", f = "SearchPlaceManager.kt", i = {0, 0, 0}, l = {385}, m = "invokeSuspend", n = {"$this$callbackFlow", "searchOptions", "callback"}, nl = {386}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super Result<? extends Place>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ double $latitude;
        final /* synthetic */ double $longitude;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(double d, double d2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$latitude = d;
            this.$longitude = d2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = SearchPlaceManager.this.new AnonymousClass1(this.$latitude, this.$longitude, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super Result<? extends Place>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super Result<Place>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super Result<Place>> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SearchOptions searchOptions = new SearchOptions();
                searchOptions.languageCode = LanguageCode.EN_US;
                searchOptions.maxItems = Boxing.boxInt(1);
                SearchCallback searchCallback = new SearchCallback() { // from class: it.dtales.aprilia.navigator.places.SearchPlaceManager$fetchPlaceInLatin$1$callback$1
                    @Override // com.here.sdk.search.SearchCallback
                    public void onSearchCompleted(SearchError searchError, List<Place> result) {
                        List<Place> list;
                        if (searchError != null || (list = result) == null || list.isEmpty()) {
                            ProducerScope<Result<Place>> producerScope2 = producerScope;
                            Result.Companion companion = Result.INSTANCE;
                            producerScope2.mo2891trySendJP2dKIU(Result.m1372boximpl(Result.m1373constructorimpl(ResultKt.createFailure(new Exception("No Place found!")))));
                        } else {
                            ProducerScope<Result<Place>> producerScope3 = producerScope;
                            Result.Companion companion2 = Result.INSTANCE;
                            producerScope3.mo2891trySendJP2dKIU(Result.m1372boximpl(Result.m1373constructorimpl(CollectionsKt.first((List) result))));
                        }
                    }
                };
                if (!NetworkUtilsKt.hasConnectivity(SearchPlaceManager.this.context)) {
                    SearchPlaceManager.this.offlineSearchEngine.searchByCoordinates(new GeoCoordinates(this.$latitude, this.$longitude), searchOptions, searchCallback);
                } else {
                    SearchPlaceManager.this.onlineSearchEngine.searchByCoordinates(new GeoCoordinates(this.$latitude, this.$longitude), searchOptions, searchCallback);
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(searchOptions);
                this.L$2 = SpillingKt.nullOutSpilledVariable(searchCallback);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: it.dtales.aprilia.navigator.places.SearchPlaceManager$fetchPlaceInLatin$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final Flow<Result<Place>> fetchPlaceInLatin(double latitude, double longitude) {
        return FlowKt.callbackFlow(new AnonymousClass1(latitude, longitude, null));
    }

    public final void suggestDestination(String text, GeoCoordinates coordinates) {
        TaskHandle taskHandleSuggestByText;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        TaskHandle taskHandle = this.mSearchTask;
        if (taskHandle != null) {
            taskHandle.cancel();
        }
        if (text.length() < 3) {
            this.mSearchTask = null;
            Delegate delegate = this.delegate;
            if (delegate != null) {
                delegate.onSearchResultAvailable(CollectionsKt.emptyList());
                return;
            }
            return;
        }
        TextQuery textQuery = new TextQuery(text, new TextQuery.Area(coordinates));
        this.cachedSuggestQuery = textQuery;
        if (!NetworkUtilsKt.hasConnectivity(this.context)) {
            taskHandleSuggestByText = this.offlineSearchEngine.suggestByText(textQuery, this.searchOptions, this);
        } else {
            taskHandleSuggestByText = this.onlineSearchEngine.suggestByText(textQuery, this.searchOptions, this);
        }
        this.mSearchTask = taskHandleSuggestByText;
    }

    public final void searchDestination(GeoCoordinates coordinates) {
        TaskHandle taskHandleSearchByCoordinates;
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        TaskHandle taskHandle = this.mSearchTask;
        if (taskHandle != null) {
            taskHandle.cancel();
        }
        this.cachedSearchCoordinates = coordinates;
        if (!NetworkUtilsKt.hasConnectivity(this.context)) {
            taskHandleSearchByCoordinates = this.offlineSearchEngine.searchByCoordinates(coordinates, this.searchOptions, this);
        } else {
            taskHandleSearchByCoordinates = this.onlineSearchEngine.searchByCoordinates(coordinates, this.searchOptions, this);
        }
        this.mSearchTask = taskHandleSearchByCoordinates;
    }

    /* JADX INFO: compiled from: SearchPlaceManager.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lit/dtales/aprilia/navigator/places/SearchPlaceManager$SearchAlongRouteData;", "", "route", "Lcom/here/sdk/routing/Route;", "centerCoordinates", "Lcom/here/sdk/core/GeoCoordinates;", "languageCode", "Lcom/here/sdk/core/LanguageCode;", "halfWidthInMeters", "", "<init>", "(Lcom/here/sdk/routing/Route;Lcom/here/sdk/core/GeoCoordinates;Lcom/here/sdk/core/LanguageCode;I)V", "getRoute", "()Lcom/here/sdk/routing/Route;", "getCenterCoordinates", "()Lcom/here/sdk/core/GeoCoordinates;", "getLanguageCode", "()Lcom/here/sdk/core/LanguageCode;", "getHalfWidthInMeters", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SearchAlongRouteData {
        private final GeoCoordinates centerCoordinates;
        private final int halfWidthInMeters;
        private final LanguageCode languageCode;
        private final Route route;

        public static /* synthetic */ SearchAlongRouteData copy$default(SearchAlongRouteData searchAlongRouteData, Route route, GeoCoordinates geoCoordinates, LanguageCode languageCode, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                route = searchAlongRouteData.route;
            }
            if ((i2 & 2) != 0) {
                geoCoordinates = searchAlongRouteData.centerCoordinates;
            }
            if ((i2 & 4) != 0) {
                languageCode = searchAlongRouteData.languageCode;
            }
            if ((i2 & 8) != 0) {
                i = searchAlongRouteData.halfWidthInMeters;
            }
            return searchAlongRouteData.copy(route, geoCoordinates, languageCode, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Route getRoute() {
            return this.route;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final GeoCoordinates getCenterCoordinates() {
            return this.centerCoordinates;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LanguageCode getLanguageCode() {
            return this.languageCode;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getHalfWidthInMeters() {
            return this.halfWidthInMeters;
        }

        public final SearchAlongRouteData copy(Route route, GeoCoordinates centerCoordinates, LanguageCode languageCode, int halfWidthInMeters) {
            Intrinsics.checkNotNullParameter(route, "route");
            Intrinsics.checkNotNullParameter(centerCoordinates, "centerCoordinates");
            Intrinsics.checkNotNullParameter(languageCode, "languageCode");
            return new SearchAlongRouteData(route, centerCoordinates, languageCode, halfWidthInMeters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchAlongRouteData)) {
                return false;
            }
            SearchAlongRouteData searchAlongRouteData = (SearchAlongRouteData) other;
            return Intrinsics.areEqual(this.route, searchAlongRouteData.route) && Intrinsics.areEqual(this.centerCoordinates, searchAlongRouteData.centerCoordinates) && this.languageCode == searchAlongRouteData.languageCode && this.halfWidthInMeters == searchAlongRouteData.halfWidthInMeters;
        }

        public int hashCode() {
            return (((((this.route.hashCode() * 31) + this.centerCoordinates.hashCode()) * 31) + this.languageCode.hashCode()) * 31) + Integer.hashCode(this.halfWidthInMeters);
        }

        public String toString() {
            return "SearchAlongRouteData(route=" + this.route + ", centerCoordinates=" + this.centerCoordinates + ", languageCode=" + this.languageCode + ", halfWidthInMeters=" + this.halfWidthInMeters + Constants.CLOSER;
        }

        public SearchAlongRouteData(Route route, GeoCoordinates centerCoordinates, LanguageCode languageCode, int i) {
            Intrinsics.checkNotNullParameter(route, "route");
            Intrinsics.checkNotNullParameter(centerCoordinates, "centerCoordinates");
            Intrinsics.checkNotNullParameter(languageCode, "languageCode");
            this.route = route;
            this.centerCoordinates = centerCoordinates;
            this.languageCode = languageCode;
            this.halfWidthInMeters = i;
        }

        public final Route getRoute() {
            return this.route;
        }

        public final GeoCoordinates getCenterCoordinates() {
            return this.centerCoordinates;
        }

        public final LanguageCode getLanguageCode() {
            return this.languageCode;
        }

        public final int getHalfWidthInMeters() {
            return this.halfWidthInMeters;
        }
    }
}
