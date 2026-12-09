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
import com.piaggio.bike.data.VehicleDataMotoguzzi;
import com.piaggio.bike.data.vehicle.BaseVehicleDataManager;
import com.piaggio.bike.databinding.ViewVehicleLiveTrackingInfoGridBinding;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.apache.olingo.odata2.core.batch.v2.BatchLineReader;

/* JADX INFO: compiled from: TrackerInfoViewPagerAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u0018H\u0016J\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u0018H\u0016J\b\u0010$\u001a\u00020\u001cH\u0016J\u0016\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)R\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001a\u0010\u0011\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0014\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\r¨\u0006*"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/livetracking/adapters/TrackerInfoViewPagerAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "<init>", "()V", "viewList", "Ljava/util/ArrayList;", "Lcom/piaggio/bike/databinding/ViewVehicleLiveTrackingInfoGridBinding;", "Lkotlin/collections/ArrayList;", "distanceFormatter", "Ljava/text/DecimalFormat;", "getDistanceFormatter", "()Ljava/text/DecimalFormat;", "setDistanceFormatter", "(Ljava/text/DecimalFormat;)V", "averageSpeedFormatter", "getAverageSpeedFormatter", "setAverageSpeedFormatter", "batteryLevelFormatter", "getBatteryLevelFormatter", "setBatteryLevelFormatter", "fuelConsumptionFormatter", "getFuelConsumptionFormatter", "setFuelConsumptionFormatter", "instantiateItem", "", "container", "Landroid/view/ViewGroup;", "position", "", "destroyItem", "", "item", "isViewFromObject", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "getCount", "notifyUpdate", "vehicleDataManager", "Lcom/piaggio/bike/data/vehicle/BaseVehicleDataManager;", "vehicleData", "Lcom/piaggio/bike/data/VehicleDataMotoguzzi;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TrackerInfoViewPagerAdapter extends PagerAdapter {
    private final ArrayList<ViewVehicleLiveTrackingInfoGridBinding> viewList = new ArrayList<>();
    private DecimalFormat distanceFormatter = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
    private DecimalFormat averageSpeedFormatter = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
    private DecimalFormat batteryLevelFormatter = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
    private DecimalFormat fuelConsumptionFormatter = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return 1;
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
        viewVehicleLiveTrackingInfoGridBindingInflate.residualRange.getMIcon().setImageResource(R.drawable.ic_range);
        viewVehicleLiveTrackingInfoGridBindingInflate.residualRange.getMLabel().setText(container.getContext().getString(R.string.live_tracking_info_residual_range));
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

    public final void notifyUpdate(BaseVehicleDataManager vehicleDataManager, VehicleDataMotoguzzi vehicleData) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(vehicleDataManager, "vehicleDataManager");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        Iterator<ViewVehicleLiveTrackingInfoGridBinding> it2 = this.viewList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            ViewVehicleLiveTrackingInfoGridBinding next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ViewVehicleLiveTrackingInfoGridBinding viewVehicleLiveTrackingInfoGridBinding = next;
            ImageView imageView = viewVehicleLiveTrackingInfoGridBinding.absLight.icon;
            int absMap = vehicleData.getAbsMap();
            if (absMap == 2) {
                i = R.drawable.ic_abs_state_2;
            } else if (absMap == 3) {
                i = R.drawable.ic_abs_state_1;
            } else {
                i = R.drawable.ic_abs_off;
            }
            imageView.setImageResource(i);
            ImageView imageView2 = viewVehicleLiveTrackingInfoGridBinding.tcLight.icon;
            int tractionControlLevel = vehicleData.getTractionControlLevel();
            if (tractionControlLevel == 1) {
                i2 = R.drawable.ic_traction_control_state_1;
            } else if (tractionControlLevel == 2) {
                i2 = R.drawable.ic_traction_control_state_2;
            } else if (tractionControlLevel == 3) {
                i2 = R.drawable.ic_traction_control_state_3;
            } else {
                i2 = R.drawable.ic_traction_control_off;
            }
            imageView2.setImageResource(i2);
            viewVehicleLiveTrackingInfoGridBinding.tripDistance.getMValue().setText(this.distanceFormatter.format(vehicleDataManager.distanceFromMetricToCurrentUnit(vehicleData.getTripDistanceKm())));
            viewVehicleLiveTrackingInfoGridBinding.tripDistance.getMLabelUnit().setText(vehicleDataManager.getDistanceUnit().getSymbol());
            viewVehicleLiveTrackingInfoGridBinding.avgConsumption.getMValue().setText(this.fuelConsumptionFormatter.format(vehicleDataManager.fuelConsumptionFromMetricToCurrentUnit(vehicleData.getAvgConsumptionKml())));
            viewVehicleLiveTrackingInfoGridBinding.avgConsumption.getMLabelUnit().setText(vehicleDataManager.getFuelConsumptionUnit().getSymbol());
            viewVehicleLiveTrackingInfoGridBinding.avgSpeed.getMValue().setText(this.averageSpeedFormatter.format(vehicleDataManager.speedFromMetricToCurrentUnit(vehicleData.getAvgSpeedKmH())));
            viewVehicleLiveTrackingInfoGridBinding.avgSpeed.getMLabelUnit().setText(vehicleDataManager.getSpeedUnit().getSymbol());
            viewVehicleLiveTrackingInfoGridBinding.tripEvaluation.getMGraphicValue().setImageLevel(MathKt.roundToInt(vehicleData.getTripEvaluation()));
            viewVehicleLiveTrackingInfoGridBinding.battery.getMValue().setText(this.batteryLevelFormatter.format(vehicleData.getBatteryLevel()));
            viewVehicleLiveTrackingInfoGridBinding.residualRange.getMValue().setText(String.valueOf(MathKt.roundToInt(vehicleDataManager.distanceFromMetricToCurrentUnit(vehicleData.getResidualRangeKm()))));
            viewVehicleLiveTrackingInfoGridBinding.residualRange.getMLabelUnit().setText(vehicleDataManager.getDistanceUnit().getSymbol());
        }
    }
}
