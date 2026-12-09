package com.piaggio.bike.ui.vehicle.statistics.tabs.graphs;

import android.util.Log;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.appdoit.utils.date.XRDateUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.github.mikephil.charting.data.Entry;
import com.piaggio.bike.R;
import com.piaggio.bike.connection.event.ConnectionEvent;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.BaseVehicleDataManager;
import com.piaggio.bike.data.vehicle.DistanceUnit;
import com.piaggio.bike.data.vehicle.FuelConsumptionUnit;
import com.piaggio.bike.data.vehicle.IDashboardConnector;
import com.piaggio.bike.data.vehicle.SpeedUnit;
import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.entities.Activity;
import com.piaggio.bike.database.livedata.ActivityLiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: TabStatisticsPresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u00019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0015\u001a\u00020\u0013J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\u0006\u0010\u0019\u001a\u00020\u0017J\u0006\u0010\u001a\u001a\u00020\u0017J\u0010\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001dH\u0007J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001fH\u0007J\u0006\u0010 \u001a\u00020\u0013J\u0016\u0010!\u001a\u00020\u00132\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002J\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#J&\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020(2\u0016\u0010)\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,J&\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020/2\u0016\u00100\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,J&\u00101\u001a\u00020\u00132\u0006\u00102\u001a\u0002032\u0016\u00104\u001a\u0012\u0012\u0004\u0012\u00020+0*j\b\u0012\u0004\u0012\u00020+`,J\u000e\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020\fJ\u000e\u00107\u001a\u00020\f2\u0006\u00108\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/graphs/TabStatisticsPresenter;", "", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/graphs/TabStatisticsFragment;", "<init>", "(Lcom/piaggio/bike/ui/vehicle/statistics/tabs/graphs/TabStatisticsFragment;)V", "TAG", "", "kotlin.jvm.PlatformType", "activityProvider", "Lcom/piaggio/bike/database/livedata/ActivityLiveData;", "MAX_DISTANCE_KM", "", "MAX_DISTANCE_MI", "MAX_CONSUMPTION_KML", "MAX_CONSUMPTION_MPG", "MAX_SPEED_KMH", "MAX_SPEED_MPH", "start", "", "registerEvents", "unregisterEvents", "getChartBackgroundResId", "", "getGraphCount", "getStatisticItemsCount", "getMainColor", "onDisconnected", "events", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$OnDisconnected;", "onConnected", "Lcom/piaggio/bike/connection/event/ConnectionEvent$Pmp2$OnConnected;", "deleteAllStatistics", "updateTripActivities", "tripActivityList", "", "Lcom/piaggio/bike/database/entities/Activity;", "createFakeTrips", "setupDistanceGraph", "distanceUnit", "Lcom/piaggio/bike/data/vehicle/DistanceUnit;", "distanceEntry", "Ljava/util/ArrayList;", "Lcom/github/mikephil/charting/data/Entry;", "Lkotlin/collections/ArrayList;", "setupSpeedGraph", "speedUnit", "Lcom/piaggio/bike/data/vehicle/SpeedUnit;", "averageSpeedEntry", "setupFuelConsumptionGraph", "consumptionUnit", "Lcom/piaggio/bike/data/vehicle/FuelConsumptionUnit;", "averageFuelConsumptionEntry", "getMaxYChartValue", "maxValue", "getMinYChartValue", "minValue", "Statistic", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TabStatisticsPresenter {
    private float MAX_CONSUMPTION_KML;
    private float MAX_CONSUMPTION_MPG;
    private float MAX_DISTANCE_KM;
    private float MAX_DISTANCE_MI;
    private float MAX_SPEED_KMH;
    private float MAX_SPEED_MPH;
    private final String TAG;
    private final ActivityLiveData activityProvider;
    private final TabStatisticsFragment view;

    public final int getGraphCount() {
        return 3;
    }

    public final float getMaxYChartValue(float maxValue) {
        double d = maxValue;
        if (d < 1.2d) {
            return 1.5f;
        }
        if (d >= 1.2d && maxValue < 6.0f) {
            return 6.0f;
        }
        if (maxValue >= 6.0f && maxValue < 10.0f) {
            return 15.0f;
        }
        if (maxValue >= 10.0f && maxValue < 30.0f) {
            return 35.0f;
        }
        if (maxValue >= 30.0f && maxValue < 50.0f) {
            return 55.0f;
        }
        if (maxValue >= 50.0f && maxValue < 90.0f) {
            return 95.0f;
        }
        if (maxValue >= 90.0f && maxValue < 120.0f) {
            return 125.0f;
        }
        if (maxValue >= 120.0f && maxValue < 150.0f) {
            return 155.0f;
        }
        if (maxValue >= 150.0f && maxValue < 180.0f) {
            return 185.0f;
        }
        if (maxValue >= 180.0f && maxValue < 210.0f) {
            return 215.0f;
        }
        if (maxValue >= 210.0f) {
            return (((int) (maxValue / 50)) * 50) + 55;
        }
        return 100.0f;
    }

    public final float getMinYChartValue(float minValue) {
        double d = minValue;
        if (d <= -1.2d) {
            return minValue;
        }
        return (d <= -1.2d || minValue >= 0.0f) ? 0.0f : -1.5f;
    }

    public final int getStatisticItemsCount() {
        return 2;
    }

    public TabStatisticsPresenter(TabStatisticsFragment view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.TAG = "TabStatisticsPresenter";
        this.MAX_DISTANCE_KM = 120.0f;
        this.MAX_DISTANCE_MI = 80.0f;
        this.MAX_CONSUMPTION_KML = 50.0f;
        this.MAX_CONSUMPTION_MPG = 120.0f;
        this.MAX_SPEED_KMH = 130.0f;
        this.MAX_SPEED_MPH = 80.0f;
        this.activityProvider = (ActivityLiveData) new ViewModelProvider(view).get(ActivityLiveData.class);
    }

    /* JADX INFO: compiled from: TabStatisticsPresenter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u00028\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/graphs/TabStatisticsPresenter$Statistic;", ExifInterface.GPS_DIRECTION_TRUE, "", "label", "", "value", "unit", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "getUnit", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Statistic<T> {
        private final String label;
        private final String unit;
        private T value;

        public Statistic(String label, T t, String unit) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(unit, "unit");
            this.label = label;
            this.value = t;
            this.unit = unit;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getUnit() {
            return this.unit;
        }

        public final T getValue() {
            return this.value;
        }

        public final void setValue(T t) {
            this.value = t;
        }
    }

    public final void start() {
        String associatedVehicleSerial = DataManager.INSTANCE.getAssociatedVehicleSerial();
        if (associatedVehicleSerial == null) {
            associatedVehicleSerial = "";
        }
        this.activityProvider.getAllTripActivities(AppDatabase.INSTANCE.getINSTANCE().activity(), associatedVehicleSerial).observe(this.view.getViewLifecycleOwner(), new Observer() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.graphs.TabStatisticsPresenter$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TabStatisticsPresenter.start$lambda$0(this.f$0, (List) obj);
            }
        });
        TabStatisticsFragment tabStatisticsFragment = this.view;
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        tabStatisticsFragment.setDeleteActivitiesEnabled$app_motoguzziRelease(!(dashboardConnector != null ? dashboardConnector.getIsConnected() : false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0(TabStatisticsPresenter tabStatisticsPresenter, List it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        tabStatisticsPresenter.updateTripActivities(it2);
    }

    public final void registerEvents() {
        EventBus.getDefault().register(this);
    }

    public final void unregisterEvents() {
        EventBus.getDefault().unregister(this);
    }

    public final int getChartBackgroundResId() {
        return R.drawable.bg_stat_chart;
    }

    public final int getMainColor() {
        return ContextCompat.getColor(this.view.requireContext(), R.color.appColorPrimary);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDisconnected(ConnectionEvent.Pmp2.OnDisconnected events) {
        Intrinsics.checkNotNullParameter(events, "events");
        this.view.setDeleteActivitiesEnabled$app_motoguzziRelease(true);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConnected(ConnectionEvent.Pmp2.OnConnected events) {
        Intrinsics.checkNotNullParameter(events, "events");
        this.view.setDeleteActivitiesEnabled$app_motoguzziRelease(false);
    }

    public final void deleteAllStatistics() {
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector == null || !dashboardConnector.getIsConnected()) {
            DataManager.INSTANCE.deleteAllActivitiesForCurrentVehicle();
        }
    }

    private final void updateTripActivities(List<Activity> tripActivityList) {
        Log.d(this.TAG, "updateTripActivities: " + tripActivityList.size());
        BaseVehicleDataManager vehicleDataManager = DataManager.INSTANCE.getVehicleDataManager();
        DistanceUnit distanceUnit = DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit();
        SpeedUnit speedUnit = DataManager.INSTANCE.getVehicleDataManager().getSpeedUnit();
        FuelConsumptionUnit fuelConsumptionUnit = DataManager.INSTANCE.getVehicleDataManager().getFuelConsumptionUnit();
        ArrayList<Entry> arrayList = new ArrayList<>();
        ArrayList<Entry> arrayList2 = new ArrayList<>();
        ArrayList<Entry> arrayList3 = new ArrayList<>();
        boolean z = false;
        Iterator it2 = CollectionsKt.reversed(tripActivityList.subList(0, Math.min(30, tripActivityList.size()))).iterator();
        int i = 0;
        long jLongValue = 0;
        double updatedValue = 0.0d;
        while (it2.hasNext()) {
            boolean z2 = z;
            int i2 = i + 1;
            Activity activity = (Activity) it2.next();
            Long endTimestamp = activity.getEndTimestamp();
            jLongValue += (endTimestamp != null ? endTimestamp.longValue() : activity.getUpdateTimestamp()) - activity.getTimestamp();
            updatedValue += activity.getUpdatedValue();
            float f = i2;
            arrayList.add(new Entry(f, (float) vehicleDataManager.distanceFromMetricToCurrentUnit(activity.getUpdatedValue())));
            Long endTimestamp2 = activity.getEndTimestamp();
            float fLongValue = ((endTimestamp2 != null ? endTimestamp2.longValue() : activity.getUpdateTimestamp()) - activity.getTimestamp()) / 3600000.0f;
            Iterator it3 = it2;
            arrayList2.add(new Entry(f, (float) vehicleDataManager.distanceFromMetricToCurrentUnit(fLongValue > 0.0f ? activity.getUpdatedValue() / ((double) fLongValue) : 0.0d)));
            arrayList3.add(new Entry(f, (float) vehicleDataManager.fuelConsumptionFromMetricToCurrentUnit(activity.getAvgTripFuelConsumption())));
            it2 = it3;
            z = z2;
            i = i2;
        }
        boolean z3 = z;
        String string = this.view.requireContext().getString(R.string.statistics_statistics_app_trip_time);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Statistic<String> statistic = new Statistic<>(string, XRDateUtils.INSTANCE.convertSecondsToHHMMSS(jLongValue / ((long) 1000)), "");
        double d = jLongValue > 0 ? updatedValue / ((double) (jLongValue / 3600000.0f)) : 0.0d;
        String string2 = this.view.requireContext().getString(R.string.statistics_statistics_app_average_speed);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Statistic<String> statistic2 = new Statistic<>(string2, String.valueOf(MathKt.roundToInt(vehicleDataManager.speedFromMetricToCurrentUnit(d))), vehicleDataManager.getSpeedUnit().getSymbol());
        TabStatisticsFragment tabStatisticsFragment = this.view;
        Statistic<String>[] statisticArr = new Statistic[2];
        statisticArr[z3 ? 1 : 0] = statistic;
        statisticArr[1] = statistic2;
        tabStatisticsFragment.setStatistics$app_motoguzziRelease(statisticArr);
        setupDistanceGraph(distanceUnit, arrayList);
        setupSpeedGraph(speedUnit, arrayList2);
        setupFuelConsumptionGraph(fuelConsumptionUnit, arrayList3);
    }

    public final List<Activity> createFakeTrips() {
        ArrayList arrayList = new ArrayList();
        int i = 20;
        for (int i2 = 0; i2 < 30; i2++) {
            Activity activity = new Activity("1578665142798_trip", "3000CC78AB0395CC", "b07c2b4e8a744745928b772ac43d69e1", Activity.Type.TRIP);
            double d = i2;
            activity.setAvgTripEnergyConsumption(5.0d + d);
            activity.setAvgTripFuelConsumption(i2 * 2);
            activity.setEcoLevelTrip(0.0d);
            activity.setEndTimestamp(null);
            activity.setFuelLevel(0);
            activity.setAlarmOn(false);
            activity.setSoc(0.0d);
            activity.setStartingValue(0.0d);
            activity.setTimestamp(1578665142733L);
            activity.setTripEarnedKm(12.0d);
            activity.setTripEnergyCons(d + 11.0d);
            activity.setTripRecoveredEnergy(0.0d);
            activity.setUpdateTimestamp(1578665988033L);
            if (i2 >= 0 && i2 <= 10) {
                activity.setUpdatedValue(i2 * 10);
            }
            if (i2 >= 11 && i2 <= 19) {
                activity.setUpdatedValue((i2 * 10) - i);
                i += 20;
            }
            if (i2 >= 20 && i2 <= 29) {
                activity.setUpdatedValue((i2 * 10) - 180);
            }
            arrayList.add(activity);
        }
        return arrayList;
    }

    public final void setupDistanceGraph(DistanceUnit distanceUnit, ArrayList<Entry> distanceEntry) {
        Object next;
        float maxYChartValue;
        Intrinsics.checkNotNullParameter(distanceUnit, "distanceUnit");
        Intrinsics.checkNotNullParameter(distanceEntry, "distanceEntry");
        ArrayList<Entry> arrayList = distanceEntry;
        Iterator<T> it2 = arrayList.iterator();
        Object next2 = null;
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                float y = ((Entry) next).getY();
                do {
                    Object next3 = it2.next();
                    float y2 = ((Entry) next3).getY();
                    if (Float.compare(y, y2) > 0) {
                        next = next3;
                        y = y2;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        Entry entry = (Entry) next;
        Iterator<T> it3 = arrayList.iterator();
        if (it3.hasNext()) {
            next2 = it3.next();
            if (it3.hasNext()) {
                float y3 = ((Entry) next2).getY();
                do {
                    Object next4 = it3.next();
                    float y4 = ((Entry) next4).getY();
                    if (Float.compare(y3, y4) < 0) {
                        next2 = next4;
                        y3 = y4;
                    }
                } while (it3.hasNext());
            }
        }
        Entry entry2 = (Entry) next2;
        float minYChartValue = entry != null ? getMinYChartValue(entry.getY()) : 0.0f;
        if (entry2 != null) {
            maxYChartValue = getMaxYChartValue(entry2.getY());
        } else {
            maxYChartValue = distanceUnit == DistanceUnit.METRIC ? this.MAX_DISTANCE_KM : this.MAX_DISTANCE_MI;
        }
        float f = maxYChartValue;
        TabStatisticsFragment tabStatisticsFragment = this.view;
        String string = tabStatisticsFragment.getString(R.string.statistics_graph_distance_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.view.getString(R.string.statistics_graph_distance_subtitle);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        tabStatisticsFragment.setupChart$app_motoguzziRelease(0, string, string2, distanceUnit.getSymbol(), distanceEntry, minYChartValue, f);
    }

    public final void setupSpeedGraph(SpeedUnit speedUnit, ArrayList<Entry> averageSpeedEntry) {
        Object next;
        float maxYChartValue;
        Intrinsics.checkNotNullParameter(speedUnit, "speedUnit");
        Intrinsics.checkNotNullParameter(averageSpeedEntry, "averageSpeedEntry");
        ArrayList<Entry> arrayList = averageSpeedEntry;
        Iterator<T> it2 = arrayList.iterator();
        Object next2 = null;
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                float y = ((Entry) next).getY();
                do {
                    Object next3 = it2.next();
                    float y2 = ((Entry) next3).getY();
                    if (Float.compare(y, y2) > 0) {
                        next = next3;
                        y = y2;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        Entry entry = (Entry) next;
        Iterator<T> it3 = arrayList.iterator();
        if (it3.hasNext()) {
            next2 = it3.next();
            if (it3.hasNext()) {
                float y3 = ((Entry) next2).getY();
                do {
                    Object next4 = it3.next();
                    float y4 = ((Entry) next4).getY();
                    if (Float.compare(y3, y4) < 0) {
                        next2 = next4;
                        y3 = y4;
                    }
                } while (it3.hasNext());
            }
        }
        Entry entry2 = (Entry) next2;
        float minYChartValue = entry != null ? getMinYChartValue(entry.getY()) : 0.0f;
        if (entry2 != null) {
            maxYChartValue = getMaxYChartValue(entry2.getY());
        } else {
            maxYChartValue = speedUnit == SpeedUnit.METRIC ? this.MAX_SPEED_KMH : this.MAX_SPEED_MPH;
        }
        float f = maxYChartValue;
        TabStatisticsFragment tabStatisticsFragment = this.view;
        String string = tabStatisticsFragment.getString(R.string.statistics_graph_average_speed_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.view.getString(R.string.statistics_graph_average_speed_subtitle);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        tabStatisticsFragment.setupChart$app_motoguzziRelease(2, string, string2, speedUnit.getSymbol(), averageSpeedEntry, minYChartValue, f);
    }

    public final void setupFuelConsumptionGraph(FuelConsumptionUnit consumptionUnit, ArrayList<Entry> averageFuelConsumptionEntry) {
        Object next;
        float maxYChartValue;
        Intrinsics.checkNotNullParameter(consumptionUnit, "consumptionUnit");
        Intrinsics.checkNotNullParameter(averageFuelConsumptionEntry, "averageFuelConsumptionEntry");
        ArrayList<Entry> arrayList = averageFuelConsumptionEntry;
        Iterator<T> it2 = arrayList.iterator();
        Object next2 = null;
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                float y = ((Entry) next).getY();
                do {
                    Object next3 = it2.next();
                    float y2 = ((Entry) next3).getY();
                    if (Float.compare(y, y2) > 0) {
                        next = next3;
                        y = y2;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        Entry entry = (Entry) next;
        Iterator<T> it3 = arrayList.iterator();
        if (it3.hasNext()) {
            next2 = it3.next();
            if (it3.hasNext()) {
                float y3 = ((Entry) next2).getY();
                do {
                    Object next4 = it3.next();
                    float y4 = ((Entry) next4).getY();
                    if (Float.compare(y3, y4) < 0) {
                        next2 = next4;
                        y3 = y4;
                    }
                } while (it3.hasNext());
            }
        }
        Entry entry2 = (Entry) next2;
        float minYChartValue = entry != null ? getMinYChartValue(entry.getY()) : 0.0f;
        if (entry2 != null) {
            maxYChartValue = getMaxYChartValue(entry2.getY());
        } else {
            maxYChartValue = consumptionUnit == FuelConsumptionUnit.METRIC ? this.MAX_CONSUMPTION_KML : this.MAX_CONSUMPTION_MPG;
        }
        float f = maxYChartValue;
        TabStatisticsFragment tabStatisticsFragment = this.view;
        String string = tabStatisticsFragment.getString(R.string.statistics_graph_average_consumption_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.view.getString(R.string.statistics_graph_average_consumption_subtitle);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        tabStatisticsFragment.setupChart$app_motoguzziRelease(1, string, string2, consumptionUnit.getSymbol(), averageFuelConsumptionEntry, minYChartValue, f);
    }
}
