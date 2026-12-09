package com.piaggio.bike.data.vehicle;

import com.piaggio.bike.data.notification.AppAlertManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: IVehicleModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\bf\u0018\u00002\u00020\u0001:\u0002&'J\b\u0010\u0002\u001a\u00020\u0003H&J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H&J\b\u0010\t\u001a\u00020\u0003H&J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&R\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0012\u0010\u0014\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0012\u0010\u0017\u001a\u00020\u0018X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0012\u0010\u001e\u001a\u00020\u001fX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0012\u0010\"\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0016R\u0012\u0010$\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0016¨\u0006(À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/vehicle/IVehicleModel;", "", "canManageDevices", "", "getNotificationList", "", "Lcom/piaggio/bike/data/notification/AppAlertManager$NotificationType;", "getBluetoothRoleList", "Lcom/piaggio/bike/data/vehicle/IVehicleModel$BluetoothRoleType;", "dataUnitsFromAppSettings", "dealersFilter", "", "enableClockSync", "enableFollowMe", "firstServiceKm", "", "getFirstServiceKm", "()D", "otherServiceKm", "getOtherServiceKm", "totalMileageFromOdometer", "getTotalMileageFromOdometer", "()Z", "dashboardModel", "Lcom/piaggio/bike/data/vehicle/IVehicleModel$DashboardModel;", "getDashboardModel", "()Lcom/piaggio/bike/data/vehicle/IVehicleModel$DashboardModel;", "hasSeatOpener", "hasTwoLines", "supportsHighRate", "servicesFileRawResourceId", "", "getServicesFileRawResourceId", "()I", "hasSearchGasStation", "getHasSearchGasStation", "advancedFeatureEnabled", "getAdvancedFeatureEnabled", "BluetoothRoleType", "DashboardModel", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IVehicleModel {

    /* JADX INFO: compiled from: IVehicleModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/vehicle/IVehicleModel$BluetoothRoleType;", "", "<init>", "(Ljava/lang/String;I)V", "SMARTPHONE", "HANDSFREE_DRIVER", "HANDSFREE_PASSENGER", "APP_ONLY", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum BluetoothRoleType {
        SMARTPHONE,
        HANDSFREE_DRIVER,
        HANDSFREE_PASSENGER,
        APP_ONLY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<BluetoothRoleType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: IVehicleModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/piaggio/bike/data/vehicle/IVehicleModel$DashboardModel;", "", "<init>", "(Ljava/lang/String;I)V", "PMP2", "PMP3", "PMP4", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum DashboardModel {
        PMP2,
        PMP3,
        PMP4;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<DashboardModel> getEntries() {
            return $ENTRIES;
        }
    }

    boolean canManageDevices();

    boolean dataUnitsFromAppSettings();

    String dealersFilter();

    boolean enableClockSync();

    boolean enableFollowMe();

    boolean getAdvancedFeatureEnabled();

    List<BluetoothRoleType> getBluetoothRoleList();

    DashboardModel getDashboardModel();

    double getFirstServiceKm();

    boolean getHasSearchGasStation();

    List<AppAlertManager.NotificationType> getNotificationList();

    double getOtherServiceKm();

    int getServicesFileRawResourceId();

    boolean getTotalMileageFromOdometer();

    boolean hasSeatOpener();

    boolean hasTwoLines();

    boolean supportsHighRate();
}
