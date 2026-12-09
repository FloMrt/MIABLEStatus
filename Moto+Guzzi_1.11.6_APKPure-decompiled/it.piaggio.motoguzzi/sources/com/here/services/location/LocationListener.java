package com.here.services.location;

import android.location.Location;
import com.here.services.common.PositioningError;

/* JADX INFO: loaded from: classes4.dex */
public interface LocationListener {
    void onLocationChanged(Location location);

    void onLocationInfoChanged(PositioningError positioningError);

    void onLocationRequestFailed(PositioningError positioningError);

    void onOptionsChanged(OptionsChangedEvent optionsChangedEvent);

    default void onOptionsRestored() {
    }
}
