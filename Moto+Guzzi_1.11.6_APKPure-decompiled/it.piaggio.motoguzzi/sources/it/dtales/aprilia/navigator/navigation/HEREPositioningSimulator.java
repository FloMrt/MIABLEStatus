package it.dtales.aprilia.navigator.navigation;

import com.here.sdk.core.LocationListener;
import com.here.sdk.core.errors.InstantiationErrorException;
import com.here.sdk.navigation.LocationSimulator;
import com.here.sdk.navigation.LocationSimulatorOptions;
import com.here.sdk.routing.Route;
import com.here.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HEREPositionSimulator.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u0007J\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lit/dtales/aprilia/navigator/navigation/HEREPositioningSimulator;", "", "<init>", "()V", "locationSimulator", "Lcom/here/sdk/navigation/LocationSimulator;", "startLocating", "", "locationListener", "Lcom/here/sdk/core/LocationListener;", "route", "Lcom/here/sdk/routing/Route;", "stopLocating", "createLocationSimulator", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HEREPositioningSimulator {
    private LocationSimulator locationSimulator;

    public final void startLocating(LocationListener locationListener, Route route) {
        Intrinsics.checkNotNullParameter(locationListener, "locationListener");
        Intrinsics.checkNotNullParameter(route, "route");
        LocationSimulator locationSimulator = this.locationSimulator;
        if (locationSimulator != null) {
            Intrinsics.checkNotNull(locationSimulator);
            locationSimulator.stop();
        }
        LocationSimulator locationSimulatorCreateLocationSimulator = createLocationSimulator(locationListener, route);
        this.locationSimulator = locationSimulatorCreateLocationSimulator;
        Intrinsics.checkNotNull(locationSimulatorCreateLocationSimulator);
        locationSimulatorCreateLocationSimulator.start();
    }

    public final void stopLocating() {
        LocationSimulator locationSimulator = this.locationSimulator;
        if (locationSimulator != null) {
            Intrinsics.checkNotNull(locationSimulator);
            locationSimulator.stop();
            this.locationSimulator = null;
        }
    }

    private final LocationSimulator createLocationSimulator(LocationListener locationListener, Route route) {
        LocationSimulatorOptions locationSimulatorOptions = new LocationSimulatorOptions();
        locationSimulatorOptions.speedFactor = 1.0d;
        locationSimulatorOptions.notificationInterval = Duration.ofMillis(500);
        try {
            LocationSimulator locationSimulator = new LocationSimulator(route, locationSimulatorOptions);
            locationSimulator.setListener(locationListener);
            return locationSimulator;
        } catch (InstantiationErrorException e) {
            throw new RuntimeException("Initialization of LocationSimulator failed: " + e.error.name());
        }
    }
}
