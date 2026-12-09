package com.piaggio.bike.ui.vehicle.statistics.tabs.maintenance;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.IVehicleModel;
import com.piaggio.bike.database.entities.Vehicle;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.apache.olingo.odata2.core.batch.v2.BatchLineReader;

/* JADX INFO: compiled from: TabMaintenancePresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u001a\u0010\u0011\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/maintenance/TabMaintenancePresenter;", "", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/maintenance/TabMaintenanceFragment;", "<init>", "(Lcom/piaggio/bike/ui/vehicle/statistics/tabs/maintenance/TabMaintenanceFragment;)V", "batteryLevelFormatter", "Ljava/text/DecimalFormat;", "getBatteryLevelFormatter", "()Ljava/text/DecimalFormat;", "setBatteryLevelFormatter", "(Ljava/text/DecimalFormat;)V", "start", "", "getMaintenanceBackgroundResId", "", "getItemCount", "updateData", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "vehicleModel", "Lcom/piaggio/bike/data/vehicle/IVehicleModel;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TabMaintenancePresenter {
    private DecimalFormat batteryLevelFormatter;
    private final TabMaintenanceFragment view;

    public final int getItemCount() {
        return 2;
    }

    public TabMaintenancePresenter(TabMaintenanceFragment view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.batteryLevelFormatter = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
    }

    public final DecimalFormat getBatteryLevelFormatter() {
        return this.batteryLevelFormatter;
    }

    public final void setBatteryLevelFormatter(DecimalFormat decimalFormat) {
        Intrinsics.checkNotNullParameter(decimalFormat, "<set-?>");
        this.batteryLevelFormatter = decimalFormat;
    }

    public final void start() {
        TabMaintenanceFragment tabMaintenanceFragment = this.view;
        String string = tabMaintenanceFragment.getString(R.string.statistics_maintenance_next_service_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        tabMaintenanceFragment.setQuadrantLabel$app_motoguzziRelease(0, string);
        TabMaintenanceFragment tabMaintenanceFragment2 = this.view;
        String string2 = tabMaintenanceFragment2.getString(R.string.statistics_maintenance_battery_level_title);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        tabMaintenanceFragment2.setQuadrantLabel$app_motoguzziRelease(1, string2);
        updateData(DataManager.INSTANCE.getAssociatedVehicle(), DataManager.INSTANCE.getAssociatedVehicleModel());
    }

    public final int getMaintenanceBackgroundResId() {
        return R.drawable.bg_stat_maintenance;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0047  */
    public final void updateData(Vehicle vehicle, IVehicleModel vehicleModel) {
        String str;
        if (vehicle == null || vehicleModel == null) {
            return;
        }
        Double kilometersToNextService = DataManager.INSTANCE.getVehicleDataManager().getKilometersToNextService(vehicle, vehicleModel);
        String str2 = BatchLineReader.DOUBLE_DASH;
        if (kilometersToNextService != null) {
            str = MathKt.roundToInt(DataManager.INSTANCE.getVehicleDataManager().distanceFromMetricToCurrentUnit(kilometersToNextService.doubleValue())) + DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol();
            if (str == null) {
                str = BatchLineReader.DOUBLE_DASH;
            }
        } else {
            str = BatchLineReader.DOUBLE_DASH;
        }
        this.view.setQuadrantValue$app_motoguzziRelease(0, str);
        Double batteryLevel = vehicle.getBatteryLevel();
        if (batteryLevel != null) {
            String str3 = this.batteryLevelFormatter.format(batteryLevel.doubleValue()) + " v";
            if (str3 != null) {
                str2 = str3;
            }
        }
        this.view.setQuadrantValue$app_motoguzziRelease(1, str2);
    }
}
