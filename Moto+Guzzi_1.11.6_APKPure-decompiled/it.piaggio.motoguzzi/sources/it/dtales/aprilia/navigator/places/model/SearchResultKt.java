package it.dtales.aprilia.navigator.places.model;

import com.here.sdk.core.GeoCoordinates;
import com.here.sdk.search.Place;
import com.here.sdk.search.Suggestion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SearchResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000\u001a\u0018\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00060\u0003H\u0000\u001a\f\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0000¨\u0006\b"}, d2 = {"suggestionsToSearchResults", "", "Lit/dtales/aprilia/navigator/places/model/SearchResult;", "", "Lcom/here/sdk/search/Suggestion;", "placesToSearchResults", "Lcom/here/sdk/search/Place;", "toSearchResult", "navigator_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SearchResultKt {
    public static final List<SearchResult> suggestionsToSearchResults(List<Suggestion> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            Place place = ((Suggestion) it2.next()).getPlace();
            SearchResult searchResult = place != null ? toSearchResult(place) : null;
            if (searchResult != null) {
                arrayList.add(searchResult);
            }
        }
        return arrayList;
    }

    public static final List<SearchResult> placesToSearchResults(List<Place> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<Place> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(toSearchResult((Place) it2.next()));
        }
        return arrayList;
    }

    public static final SearchResult toSearchResult(Place place) {
        Intrinsics.checkNotNullParameter(place, "<this>");
        GeoCoordinates geoCoordinates = place.getGeoCoordinates();
        double d = geoCoordinates != null ? geoCoordinates.latitude : 0.0d;
        GeoCoordinates geoCoordinates2 = place.getGeoCoordinates();
        double d2 = geoCoordinates2 != null ? geoCoordinates2.longitude : 0.0d;
        String addressText = place.getAddress().addressText;
        Intrinsics.checkNotNullExpressionValue(addressText, "addressText");
        return new SearchResult(d, d2, StringsKt.replace$default(addressText, "<br/>", " ", false, 4, (Object) null), false, false, null, 56, null);
    }
}
