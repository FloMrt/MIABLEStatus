package it.dtales.aprilia.navigator.places.model;

import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedRoute.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lit/dtales/aprilia/navigator/places/model/SavedRoute;", "", "routeList", "", "Lit/dtales/aprilia/navigator/places/model/SearchResult;", "<init>", "(Ljava/util/List;)V", "getRouteList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SavedRoute {

    @SerializedName("route")
    private final List<SearchResult> routeList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SavedRoute copy$default(SavedRoute savedRoute, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = savedRoute.routeList;
        }
        return savedRoute.copy(list);
    }

    public final List<SearchResult> component1() {
        return this.routeList;
    }

    public final SavedRoute copy(List<SearchResult> routeList) {
        Intrinsics.checkNotNullParameter(routeList, "routeList");
        return new SavedRoute(routeList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SavedRoute) && Intrinsics.areEqual(this.routeList, ((SavedRoute) other).routeList);
    }

    public int hashCode() {
        return this.routeList.hashCode();
    }

    public String toString() {
        return "SavedRoute(routeList=" + this.routeList + Constants.CLOSER;
    }

    public SavedRoute(List<SearchResult> routeList) {
        Intrinsics.checkNotNullParameter(routeList, "routeList");
        this.routeList = routeList;
    }

    public final List<SearchResult> getRouteList() {
        return this.routeList;
    }
}
