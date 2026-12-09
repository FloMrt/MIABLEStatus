package com.piaggio.bike.ui.vehicle.livetracking.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.viewpager.widget.PagerAdapter;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.piaggio.bike.R;
import com.piaggio.bike.data.VehicleDataRs660;
import com.piaggio.bike.data.VehicleDataV100Stelvio;
import com.piaggio.bike.data.VehicleDataV7;
import com.piaggio.bike.data.VehicleDataV85Euro5Plus;
import com.piaggio.bike.data.vehicle.BaseVehicleDataManager;
import com.piaggio.bike.databinding.ViewVehicleLiveTrackingInfoGridBinding;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.apache.olingo.odata2.core.batch.v2.BatchLineReader;

/* JADX INFO: compiled from: TrackerInfoViewPagerAdapterV7.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J \u0010\u001f\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001aH\u0016J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010!\u001a\u00020\u001aH\u0016J\b\u0010&\u001a\u00020\u001eH\u0016J\u0016\u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+J\u0016\u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020,J\u0016\u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020-J\u0016\u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020.R!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000f¨\u0006/"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/livetracking/adapters/TrackerInfoViewPagerAdapterV7;", "Landroidx/viewpager/widget/PagerAdapter;", "<init>", "()V", "viewList", "Ljava/util/ArrayList;", "Lcom/piaggio/bike/databinding/ViewVehicleLiveTrackingInfoGridBinding;", "Lkotlin/collections/ArrayList;", "getViewList", "()Ljava/util/ArrayList;", "distanceFormatter", "Ljava/text/DecimalFormat;", "getDistanceFormatter", "()Ljava/text/DecimalFormat;", "setDistanceFormatter", "(Ljava/text/DecimalFormat;)V", "averageSpeedFormatter", "getAverageSpeedFormatter", "setAverageSpeedFormatter", "batteryLevelFormatter", "getBatteryLevelFormatter", "setBatteryLevelFormatter", "fuelConsumptionFormatter", "getFuelConsumptionFormatter", "setFuelConsumptionFormatter", "instantiateItem", "", "container", "Landroid/view/ViewGroup;", "position", "", "destroyItem", "", "item", "isViewFromObject", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "getCount", "notifyUpdate", "vehicleDataManager", "Lcom/piaggio/bike/data/vehicle/BaseVehicleDataManager;", "vehicleData", "Lcom/piaggio/bike/data/VehicleDataV7;", "Lcom/piaggio/bike/data/VehicleDataRs660;", "Lcom/piaggio/bike/data/VehicleDataV100Stelvio;", "Lcom/piaggio/bike/data/VehicleDataV85Euro5Plus;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TrackerInfoViewPagerAdapterV7 extends PagerAdapter {
    private final ArrayList<ViewVehicleLiveTrackingInfoGridBinding> viewList = new ArrayList<>();
    private DecimalFormat distanceFormatter = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
    private DecimalFormat averageSpeedFormatter = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
    private DecimalFormat batteryLevelFormatter = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
    private DecimalFormat fuelConsumptionFormatter = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return 1;
    }

    public final ArrayList<ViewVehicleLiveTrackingInfoGridBinding> getViewList() {
        return this.viewList;
    }

    public final DecimalFormat getDistanceFormatter() {
        return this.distanceFormatter;
    }

    public final void setDistanceFormatter(DecimalFormat decimalFormat) {
        Intrinsics.checkNotNullParameter(decimalFormat, "<set-?>");
        this.distanceFormatter = decimalFormat;
    }

    public final DecimalFormat getAverageSpeedFormatter() {
        return this.averageSpeedFormatter;
    }

    public final void setAverageSpeedFormatter(DecimalFormat decimalFormat) {
        Intrinsics.checkNotNullParameter(decimalFormat, "<set-?>");
        this.averageSpeedFormatter = decimalFormat;
    }

    public final DecimalFormat getBatteryLevelFormatter() {
        return this.batteryLevelFormatter;
    }

    public final void setBatteryLevelFormatter(DecimalFormat decimalFormat) {
        Intrinsics.checkNotNullParameter(decimalFormat, "<set-?>");
        this.batteryLevelFormatter = decimalFormat;
    }

    public final DecimalFormat getFuelConsumptionFormatter() {
        return this.fuelConsumptionFormatter;
    }

    public final void setFuelConsumptionFormatter(DecimalFormat decimalFormat) {
        Intrinsics.checkNotNullParameter(decimalFormat, "<set-?>");
        this.fuelConsumptionFormatter = decimalFormat;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup container, int position) {
        Intrinsics.checkNotNullParameter(container, "container");
        ViewVehicleLiveTrackingInfoGridBinding viewVehicleLiveTrackingInfoGridBindingInflate = ViewVehicleLiveTrackingInfoGridBinding.inflate(LayoutInflater.from(container.getContext()), container, false);
        Intrinsics.checkNotNullExpressionValue(viewVehicleLiveTrackingInfoGridBindingInflate, "inflate(...)");
        viewVehicleLiveTrackingInfoGridBindingInflate.getRoot().setTag(Integer.valueOf(position));
        viewVehicleLiveTrackingInfoGridBindingInflate.tripDistance.getMIcon().setImageResource(R.drawable.ic_distance);
        viewVehicleLiveTrackingInfoGridBindingInflate.tripDistance.getMLabel().setText(container.getContext().getString(R.string.live_tracking_info_trip_distance));
        viewVehicleLiveTrackingInfoGridBindingInflate.tripDistance.getMValue().setText(BatchLineReader.DOUBLE_DASH);
        viewVehicleLiveTrackingInfoGridBindingInflate.avgConsumption.getMIcon().setImageResource(R.drawable.ic_avg_cons);
        viewVehicleLiveTrackingInfoGridBindingInflate.avgConsumption.getMLabel().setText(container.getContext().getString(R.string.live_tracking_info_trip_avg_consumption));
        viewVehicleLiveTrackingInfoGridBindingInflate.avgConsumption.getMValue().setText(BatchLineReader.DOUBLE_DASH);
        viewVehicleLiveTrackingInfoGridBindingInflate.avgSpeed.getMIcon().setImageResource(R.drawable.ic_avg_speed);
        viewVehicleLiveTrackingInfoGridBindingInflate.avgSpeed.getMLabel().setText(container.getContext().getString(R.string.live_tracking_info_trip_avg_speed));
        viewVehicleLiveTrackingInfoGridBindingInflate.avgSpeed.getMValue().setText(BatchLineReader.DOUBLE_DASH);
        viewVehicleLiveTrackingInfoGridBindingInflate.tripEvaluation.getMIcon().setImageResource(R.drawable.ic_ecobars);
        viewVehicleLiveTrackingInfoGridBindingInflate.tripEvaluation.getMLabel().setText(container.getContext().getString(R.string.live_tracking_info_trip_evaluation));
        viewVehicleLiveTrackingInfoGridBindingInflate.tripEvaluation.getMGraphicValue().setImageResource(R.drawable.fuel_levels);
        viewVehicleLiveTrackingInfoGridBindingInflate.battery.getMIcon().setImageResource(R.drawable.ic_battery_voltage);
        viewVehicleLiveTrackingInfoGridBindingInflate.battery.getMLabel().setText(container.getContext().getString(R.string.live_tracking_info_battery_voltage));
        viewVehicleLiveTrackingInfoGridBindingInflate.battery.getMValue().setText(BatchLineReader.DOUBLE_DASH);
        viewVehicleLiveTrackingInfoGridBindingInflate.battery.getMLabelUnit().setText(ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        viewVehicleLiveTrackingInfoGridBindingInflate.residualRange.getMIcon().setImageResource(R.drawable.ic_setting_white);
        viewVehicleLiveTrackingInfoGridBindingInflate.residualRange.getMLabel().setText(container.getContext().getString(R.string.trip_detail_graph_title_gear));
        viewVehicleLiveTrackingInfoGridBindingInflate.residualRange.getMValue().setText(BatchLineReader.DOUBLE_DASH);
        this.viewList.add(viewVehicleLiveTrackingInfoGridBindingInflate);
        container.addView(viewVehicleLiveTrackingInfoGridBindingInflate.getRoot());
        LinearLayout root = viewVehicleLiveTrackingInfoGridBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup container, int position, Object item) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(item, "item");
        container.removeView(item instanceof View ? (View) item : null);
        this.viewList.remove(position);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object item) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(view, item);
    }

    public final void notifyUpdate(BaseVehicleDataManager vehicleDataManager, VehicleDataV7 vehicleData) {
        int i;
        Intrinsics.checkNotNullParameter(vehicleDataManager, "vehicleDataManager");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        Iterator<ViewVehicleLiveTrackingInfoGridBinding> it2 = this.viewList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            ViewVehicleLiveTrackingInfoGridBinding next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ViewVehicleLiveTrackingInfoGridBinding viewVehicleLiveTrackingInfoGridBinding = next;
            viewVehicleLiveTrackingInfoGridBinding.absLight.getRoot().setVisibility(8);
            viewVehicleLiveTrackingInfoGridBinding.containerAbs.setWeightSum(1.0f);
            ImageView imageView = viewVehicleLiveTrackingInfoGridBinding.tcLight.icon;
            int tractionControlLevel = vehicleData.getTractionControlLevel();
            if (tractionControlLevel == 1) {
                i = R.drawable.ic_traction_control_state_1_v7;
            } else if (tractionControlLevel == 2) {
                i = R.drawable.ic_traction_control_state_2_v7;
            } else {
                i = R.drawable.ic_traction_control_off_v7;
            }
            imageView.setImageResource(i);
            viewVehicleLiveTrackingInfoGridBinding.tripDistance.getMValue().setText(this.distanceFormatter.format(vehicleDataManager.distanceFromMetricToCurrentUnit(vehicleData.getTripDistanceKm())));
            viewVehicleLiveTrackingInfoGridBinding.tripDistance.getMLabelUnit().setText(vehicleDataManager.getDistanceUnit().getSymbol());
            viewVehicleLiveTrackingInfoGridBinding.avgConsumption.getMValue().setText(this.fuelConsumptionFormatter.format(vehicleDataManager.fuelConsumptionFromMetricToCurrentUnit(vehicleData.getAvgConsumptionKml())));
            viewVehicleLiveTrackingInfoGridBinding.avgConsumption.getMLabelUnit().setText(vehicleDataManager.getFuelConsumptionUnit().getSymbol());
            viewVehicleLiveTrackingInfoGridBinding.avgSpeed.getMValue().setText(this.averageSpeedFormatter.format(vehicleDataManager.speedFromMetricToCurrentUnit(vehicleData.getAvgSpeedKmH())));
            viewVehicleLiveTrackingInfoGridBinding.avgSpeed.getMLabelUnit().setText(vehicleDataManager.getSpeedUnit().getSymbol());
            viewVehicleLiveTrackingInfoGridBinding.tripEvaluation.getMGraphicValue().setImageLevel(MathKt.roundToInt(vehicleData.getTripEvaluation()));
            viewVehicleLiveTrackingInfoGridBinding.battery.getMValue().setText(this.batteryLevelFormatter.format(vehicleData.getBatteryLevel()));
            if (vehicleData.getGear() <= 0.9d || vehicleData.getGear() >= 6.5d) {
                viewVehicleLiveTrackingInfoGridBinding.residualRange.getMValue().setText("-");
            } else {
                viewVehicleLiveTrackingInfoGridBinding.residualRange.getMValue().setText(String.valueOf(MathKt.roundToInt(vehicleData.getGear())));
            }
        }
    }

    public final void notifyUpdate(BaseVehicleDataManager vehicleDataManager, VehicleDataRs660 vehicleData) {
        int i;
        Intrinsics.checkNotNullParameter(vehicleDataManager, "vehicleDataManager");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        Iterator<ViewVehicleLiveTrackingInfoGridBinding> it2 = this.viewList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            ViewVehicleLiveTrackingInfoGridBinding next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ViewVehicleLiveTrackingInfoGridBinding viewVehicleLiveTrackingInfoGridBinding = next;
            viewVehicleLiveTrackingInfoGridBinding.absLight.getRoot().setVisibility(8);
            viewVehicleLiveTrackingInfoGridBinding.containerAbs.setWeightSum(1.0f);
            ImageView imageView = viewVehicleLiveTrackingInfoGridBinding.tcLight.icon;
            int tractionControlLevel = vehicleData.getTractionControlLevel();
            if (tractionControlLevel == 1) {
                i = R.drawable.ic_traction_control_state_1_v100;
            } else if (tractionControlLevel == 2) {
                i = R.drawable.ic_traction_control_state_2_v100;
            } else if (tractionControlLevel == 3) {
                i = R.drawable.ic_traction_control_state_3_v100;
            } else if (tractionControlLevel == 4) {
                i = R.drawable.ic_traction_control_state_4_v100;
            } else {
                i = R.drawable.ic_traction_control_off_v100;
            }
            imageView.setImageResource(i);
            viewVehicleLiveTrackingInfoGridBinding.tripDistance.getMValue().setText(this.distanceFormatter.format(vehicleDataManager.distanceFromMetricToCurrentUnit(vehicleData.getTripDistanceKm())));
            viewVehicleLiveTrackingInfoGridBinding.tripDistance.getMLabelUnit().setText(vehicleDataManager.getDistanceUnit().getSymbol());
            viewVehicleLiveTrackingInfoGridBinding.avgConsumption.getMValue().setText(this.fuelConsumptionFormatter.format(vehicleDataManager.fuelConsumptionFromMetricToCurrentUnit(vehicleData.getAvgConsumptionKml())));
            viewVehicleLiveTrackingInfoGridBinding.avgConsumption.getMLabelUnit().setText(vehicleDataManager.getFuelConsumptionUnit().getSymbol());
            viewVehicleLiveTrackingInfoGridBinding.avgSpeed.getMValue().setText(this.averageSpeedFormatter.format(vehicleDataManager.speedFromMetricToCurrentUnit(vehicleData.getAvgSpeedKmH())));
            viewVehicleLiveTrackingInfoGridBinding.avgSpeed.getMLabelUnit().setText(vehicleDataManager.getSpeedUnit().getSymbol());
            viewVehicleLiveTrackingInfoGridBinding.tripEvaluation.getMGraphicValue().setImageLevel(MathKt.roundToInt(vehicleData.getTripEvaluation()));
            viewVehicleLiveTrackingInfoGridBinding.battery.getMValue().setText(this.batteryLevelFormatter.format(vehicleData.getBatteryLevel()));
            if (vehicleData.getGear() <= 0.9d || vehicleData.getGear() >= 6.5d) {
                viewVehicleLiveTrackingInfoGridBinding.residualRange.getMValue().setText("-");
            } else {
                viewVehicleLiveTrackingInfoGridBinding.residualRange.getMValue().setText(String.valueOf(MathKt.roundToInt(vehicleData.getGear())));
            }
        }
    }

    public final void notifyUpdate(BaseVehicleDataManager vehicleDataManager, VehicleDataV100Stelvio vehicleData) {
        int i;
        Intrinsics.checkNotNullParameter(vehicleDataManager, "vehicleDataManager");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        Iterator<ViewVehicleLiveTrackingInfoGridBinding> it2 = this.viewList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            ViewVehicleLiveTrackingInfoGridBinding next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ViewVehicleLiveTrackingInfoGridBinding viewVehicleLiveTrackingInfoGridBinding = next;
            viewVehicleLiveTrackingInfoGridBinding.absLight.getRoot().setVisibility(8);
            viewVehicleLiveTrackingInfoGridBinding.containerAbs.setWeightSum(1.0f);
            ImageView imageView = viewVehicleLiveTrackingInfoGridBinding.tcLight.icon;
            int tractionControlLevel = vehicleData.getTractionControlLevel();
            if (tractionControlLevel == 1) {
                i = R.drawable.ic_traction_control_state_1_v100;
            } else if (tractionControlLevel == 2) {
                i = R.drawable.ic_traction_control_state_2_v100;
            } else if (tractionControlLevel == 3) {
                i = R.drawable.ic_traction_control_state_3_v100;
            } else if (tractionControlLevel == 4) {
                i = R.drawable.ic_traction_control_state_4_v100;
            } else {
                i = R.drawable.ic_traction_control_off_v100;
            }
            imageView.setImageResource(i);
            viewVehicleLiveTrackingInfoGridBinding.tripDistance.getMValue().setText(this.distanceFormatter.format(vehicleDataManager.distanceFromMetricToCurrentUnit(vehicleData.getTripDistanceKm())));
            viewVehicleLiveTrackingInfoGridBinding.tripDistance.getMLabelUnit().setText(vehicleDataManager.getDistanceUnit().getSymbol());
            viewVehicleLiveTrackingInfoGridBinding.avgConsumption.getMValue().setText(this.fuelConsumptionFormatter.format(vehicleDataManager.fuelConsumptionFromMetricToCurrentUnit(vehicleData.getAvgConsumptionKml())));
            viewVehicleLiveTrackingInfoGridBinding.avgConsumption.getMLabelUnit().setText(vehicleDataManager.getFuelConsumptionUnit().getSymbol());
            viewVehicleLiveTrackingInfoGridBinding.avgSpeed.getMValue().setText(this.averageSpeedFormatter.format(vehicleDataManager.speedFromMetricToCurrentUnit(vehicleData.getAvgSpeedKmH())));
            viewVehicleLiveTrackingInfoGridBinding.avgSpeed.getMLabelUnit().setText(vehicleDataManager.getSpeedUnit().getSymbol());
            viewVehicleLiveTrackingInfoGridBinding.tripEvaluation.getMGraphicValue().setImageLevel(MathKt.roundToInt(vehicleData.getTripEvaluation()));
            viewVehicleLiveTrackingInfoGridBinding.battery.getMValue().setText(this.batteryLevelFormatter.format(vehicleData.getBatteryLevel()));
            if (vehicleData.getGear() <= 0.9d || vehicleData.getGear() >= 6.5d) {
                viewVehicleLiveTrackingInfoGridBinding.residualRange.getMValue().setText("-");
            } else {
                viewVehicleLiveTrackingInfoGridBinding.residualRange.getMValue().setText(String.valueOf(MathKt.roundToInt(vehicleData.getGear())));
            }
        }
    }

    public final void notifyUpdate(BaseVehicleDataManager vehicleDataManager, VehicleDataV85Euro5Plus vehicleData) {
        int i;
        Intrinsics.checkNotNullParameter(vehicleDataManager, "vehicleDataManager");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        Iterator<ViewVehicleLiveTrackingInfoGridBinding> it2 = this.viewList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            ViewVehicleLiveTrackingInfoGridBinding next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ViewVehicleLiveTrackingInfoGridBinding viewVehicleLiveTrackingInfoGridBinding = next;
            viewVehicleLiveTrackingInfoGridBinding.absLight.getRoot().setVisibility(8);
            viewVehicleLiveTrackingInfoGridBinding.containerAbs.setWeightSum(1.0f);
            ImageView imageView = viewVehicleLiveTrackingInfoGridBinding.tcLight.icon;
            int tractionControlLevel = vehicleData.getTractionControlLevel();
            if (tractionControlLevel == 1) {
                i = R.drawable.ic_traction_control_state_1_v100;
            } else if (tractionControlLevel == 2) {
                i = R.drawable.ic_traction_control_state_2_v100;
            } else if (tractionControlLevel == 3) {
                i = R.drawable.ic_traction_control_state_3_v100;
            } else if (tractionControlLevel == 4) {
                i = R.drawable.ic_traction_control_state_4_v100;
            } else {
                i = R.drawable.ic_traction_control_off_v100;
            }
            imageView.setImageResource(i);
            viewVehicleLiveTrackingInfoGridBinding.tripDistance.getMValue().setText(this.distanceFormatter.format(vehicleDataManager.distanceFromMetricToCurrentUnit(vehicleData.getTripDistanceKm())));
            viewVehicleLiveTrackingInfoGridBinding.tripDistance.getMLabelUnit().setText(vehicleDataManager.getDistanceUnit().getSymbol());
            viewVehicleLiveTrackingInfoGridBinding.avgConsumption.getMValue().setText(this.fuelConsumptionFormatter.format(vehicleDataManager.fuelConsumptionFromMetricToCurrentUnit(vehicleData.getAvgConsumptionKml())));
            viewVehicleLiveTrackingInfoGridBinding.avgConsumption.getMLabelUnit().setText(vehicleDataManager.getFuelConsumptionUnit().getSymbol());
            viewVehicleLiveTrackingInfoGridBinding.avgSpeed.getMValue().setText(this.averageSpeedFormatter.format(vehicleDataManager.speedFromMetricToCurrentUnit(vehicleData.getAvgSpeedKmH())));
            viewVehicleLiveTrackingInfoGridBinding.avgSpeed.getMLabelUnit().setText(vehicleDataManager.getSpeedUnit().getSymbol());
            viewVehicleLiveTrackingInfoGridBinding.tripEvaluation.getMGraphicValue().setImageLevel(MathKt.roundToInt(vehicleData.getTripEvaluation()));
            viewVehicleLiveTrackingInfoGridBinding.battery.getMValue().setText(this.batteryLevelFormatter.format(vehicleData.getBatteryLevel()));
            if (vehicleData.getGear() <= 0.9d || vehicleData.getGear() >= 6.5d) {
                viewVehicleLiveTrackingInfoGridBinding.residualRange.getMValue().setText("-");
            } else {
                viewVehicleLiveTrackingInfoGridBinding.residualRange.getMValue().setText(String.valueOf(MathKt.roundToInt(vehicleData.getGear())));
            }
        }
    }
}
