package com.piaggio.bike.ui.findmybike;

import com.appdoit.utils.date.XRDateUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.maps.model.LatLng;
import com.piaggio.bike.R;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FindMyBikePresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\r\u0010\t\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/ui/findmybike/FindMyBikePresenter;", "", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/findmybike/FindMyBikeFragment;", "<init>", "(Lcom/piaggio/bike/ui/findmybike/FindMyBikeFragment;)V", "start", "", "start$app_motoguzziRelease", "onMapReady", "onMapReady$app_motoguzziRelease", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FindMyBikePresenter {
    private final FindMyBikeFragment view;

    public FindMyBikePresenter(FindMyBikeFragment view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    public final void start$app_motoguzziRelease() {
        this.view.setupViews$app_motoguzziRelease();
        long lastPositionTimeMillis = PersistentPreferences.INSTANCE.getLastPositionTimeMillis();
        if (lastPositionTimeMillis != -1) {
            Date date = new Date();
            date.setTime(lastPositionTimeMillis);
            String string = this.view.requireContext().getString(R.string.find_my_vespa_marker_parking_date_time, XRDateUtils.INSTANCE.formatDateHour(date));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.view.setupDateTimeView(string);
        }
    }

    public final void onMapReady$app_motoguzziRelease() {
        double lastPositionLatitude = PersistentPreferences.INSTANCE.getLastPositionLatitude();
        double lastPositionLongitude = PersistentPreferences.INSTANCE.getLastPositionLongitude();
        this.view.setupMap((lastPositionLatitude == -1.0d || lastPositionLongitude == -1.0d) ? null : new LatLng(lastPositionLatitude, lastPositionLongitude));
    }
}
