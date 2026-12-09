package com.piaggio.bike.ui.maps.dealerlocator;

import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.LatLng;
import com.google.maps.android.clustering.ClusterItem;
import com.piaggio.bike.data.model.Dealer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DealerCluster.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0011\u001a\u00020\rH\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/piaggio/bike/ui/maps/dealerlocator/DealerCluster;", "Lcom/google/maps/android/clustering/ClusterItem;", DealerLocatorActivity.RESULT_EXTRA_DEALER, "Lcom/piaggio/bike/data/model/Dealer;", "icon", "Lcom/google/android/gms/maps/model/BitmapDescriptor;", "<init>", "(Lcom/piaggio/bike/data/model/Dealer;Lcom/google/android/gms/maps/model/BitmapDescriptor;)V", "getDealer", "()Lcom/piaggio/bike/data/model/Dealer;", "getIcon", "()Lcom/google/android/gms/maps/model/BitmapDescriptor;", "mPosition", "Lcom/google/android/gms/maps/model/LatLng;", "mTitle", "", "mSnippet", "getPosition", "getTitle", "getSnippet", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DealerCluster implements ClusterItem {
    private final Dealer dealer;
    private final BitmapDescriptor icon;
    private final LatLng mPosition;
    private final String mSnippet;
    private final String mTitle;

    public DealerCluster(Dealer dealer, BitmapDescriptor icon) {
        Intrinsics.checkNotNullParameter(dealer, "dealer");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.dealer = dealer;
        this.icon = icon;
        this.mPosition = new LatLng(dealer.getProperties().getLatitude(), dealer.getProperties().getLongitude());
        this.mTitle = dealer.getProperties().getCompanyName();
        this.mSnippet = dealer.getProperties().getAddress() + ", " + dealer.getProperties().getCity();
    }

    public final Dealer getDealer() {
        return this.dealer;
    }

    public final BitmapDescriptor getIcon() {
        return this.icon;
    }

    @Override // com.google.maps.android.clustering.ClusterItem
    /* JADX INFO: renamed from: getPosition, reason: from getter */
    public LatLng getMPosition() {
        return this.mPosition;
    }

    @Override // com.google.maps.android.clustering.ClusterItem
    /* JADX INFO: renamed from: getTitle, reason: from getter */
    public String getMTitle() {
        return this.mTitle;
    }

    @Override // com.google.maps.android.clustering.ClusterItem
    /* JADX INFO: renamed from: getSnippet, reason: from getter */
    public String getMSnippet() {
        return this.mSnippet;
    }
}
