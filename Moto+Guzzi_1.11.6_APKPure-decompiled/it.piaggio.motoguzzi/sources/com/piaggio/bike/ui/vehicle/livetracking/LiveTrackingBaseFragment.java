package com.piaggio.bike.ui.vehicle.livetracking;

import android.view.Window;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.data.events.VehicleManagerEvent;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: LiveTrackingBaseFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0002\f\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0017¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/livetracking/LiveTrackingBaseFragment;", "Lcom/piaggio/bike/base/BaseFragment;", "<init>", "()V", "onStart", "", "onStop", "onResume", "onPause", "onDataReceived", NotificationCompat.CATEGORY_EVENT, "Lcom/piaggio/bike/data/events/VehicleManagerEvent$OnLowLatencyDataUpdated;", "QuadrantType", "InfoType", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class LiveTrackingBaseFragment extends BaseFragment {

    /* JADX INFO: compiled from: LiveTrackingBaseFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/livetracking/LiveTrackingBaseFragment$InfoType;", "", "<init>", "(Ljava/lang/String;I)V", "TRIP_DISTANCE", "AVG_SPEED", "TRIP_EVALUATION", "BATTERY_VOLTAGE", "TRIP_AVG_FUEL_CONSUMPTION", "TRIP_AVG_ENERGY_CONSUMPTION", "TRIP_ENERGY_CONSUMPTION", "TRIP_ENERGY_RECOVERED", "BRAKE_LEVEL", "RESIDUAL_RANGE", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum InfoType {
        TRIP_DISTANCE,
        AVG_SPEED,
        TRIP_EVALUATION,
        BATTERY_VOLTAGE,
        TRIP_AVG_FUEL_CONSUMPTION,
        TRIP_AVG_ENERGY_CONSUMPTION,
        TRIP_ENERGY_CONSUMPTION,
        TRIP_ENERGY_RECOVERED,
        BRAKE_LEVEL,
        RESIDUAL_RANGE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<InfoType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: LiveTrackingBaseFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/livetracking/LiveTrackingBaseFragment$QuadrantType;", "", "<init>", "(Ljava/lang/String;I)V", "RPM", "SPEED", "FUEL_CONSUMPTION", "TORQUE", "ENERGY_POWER", "ENERGY_CONSUMPTION", "ACCELERATION", "SLIPPING", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum QuadrantType {
        RPM,
        SPEED,
        FUEL_CONSUMPTION,
        TORQUE,
        ENERGY_POWER,
        ENERGY_CONSUMPTION,
        ACCELERATION,
        SLIPPING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<QuadrantType> getEntries() {
            return $ENTRIES;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onDataReceived(VehicleManagerEvent.OnLowLatencyDataUpdated event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        EventBus.getDefault().unregister(this);
        super.onStop();
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.addFlags(128);
        }
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.clearFlags(128);
        }
        super.onPause();
    }
}
