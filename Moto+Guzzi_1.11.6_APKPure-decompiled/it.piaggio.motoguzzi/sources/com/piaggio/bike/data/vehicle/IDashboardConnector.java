package com.piaggio.bike.data.vehicle;

import android.os.Looper;
import com.piaggio.bike.data.service.VehicleService;
import com.piaggio.bike.database.entities.Vehicle;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;

/* JADX INFO: compiled from: IDashboardConnector.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u000278J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\tH&J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\rH&J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H&J(\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\tH&J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u001bH&J\b\u0010\u001c\u001a\u00020\tH&J\b\u0010\u001d\u001a\u00020\tH&J\u0010\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0003H&J\b\u0010 \u001a\u00020\tH&J\b\u0010!\u001a\u00020\tH&J\u0010\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u000bH&J\u0010\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u000bH&J \u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000bH&J \u0010)\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000bH&J\u0010\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u000bH&J \u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010/\u001a\u000200H&J\u0010\u00101\u001a\u00020\t2\u0006\u0010/\u001a\u000200H&J&\u00102\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u000b2\b\u0010/\u001a\u0004\u0018\u0001002\n\b\u0002\u00103\u001a\u0004\u0018\u000100H&J\b\u00104\u001a\u00020\tH&J\u0010\u00105\u001a\u00020\t2\u0006\u00105\u001a\u000206H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u00069À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/vehicle/IDashboardConnector;", "", "isConnected", "", "()Z", "ignitionOn", "getIgnitionOn", "()Ljava/lang/Boolean;", "startDiscovery", "", "dbcRawResourceId", "", VehicleService.EXTRA_DBC_FILENAME, "", "stopDiscovery", "setBluetoothDeviceAddress", "bluetoothDeviceAddress", "setConnectionLooper", "looper", "Landroid/os/Looper;", "connect", "vehicleSerial", "connectionTickRate", "", "disconnect", "deleteAndDisconnectVehicle", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "pauseReading", "resumeReading", "setConfigurationMode", "isConfigurationMode", "startInquiry", "stopInquiry", "readPmp2TableRow", "associatedTableRow", "unpair", "pair", "inquiryEntry", "currentRole", "currentDriver", "editAssociation", "getDevicesList", "type", "setPMP2CustomCanMessage", "id", "dlc", "payload", "", "setPMP2CustomMessage", "sendCommand", "extra", "startLiveTracking", "action", "Lcom/piaggio/bike/data/vehicle/IDashboardConnector$Action;", "ConnectionState", XmlMetadataConstants.EDM_ONDELETE_ACTION, "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IDashboardConnector {

    /* JADX INFO: compiled from: IDashboardConnector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/piaggio/bike/data/vehicle/IDashboardConnector$Action;", "", "<init>", "(Ljava/lang/String;I)V", "FIND_ME", "FOLLOW_ME", "OPEN_SEAT", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Action {
        FIND_ME,
        FOLLOW_ME,
        OPEN_SEAT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: IDashboardConnector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/piaggio/bike/data/vehicle/IDashboardConnector$ConnectionState;", "", "<init>", "(Ljava/lang/String;I)V", "DISCONNECTED", "DISCOVERING", "DISCOVERED", "CONNECTING", "CONNECTED", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ConnectionState {
        DISCONNECTED,
        DISCOVERING,
        DISCOVERED,
        CONNECTING,
        CONNECTED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ConnectionState> getEntries() {
            return $ENTRIES;
        }
    }

    void action(Action action);

    void connect(int dbcRawResourceId, String dbcFilename, String vehicleSerial, long connectionTickRate);

    void deleteAndDisconnectVehicle(Vehicle vehicle);

    void disconnect();

    void editAssociation(int associatedTableRow, int currentRole, int currentDriver);

    void getDevicesList(int type);

    Boolean getIgnitionOn();

    boolean isConnected();

    void pair(int inquiryEntry, int currentRole, int currentDriver);

    void pauseReading();

    void readPmp2TableRow(int associatedTableRow);

    void resumeReading();

    void sendCommand(int type, byte[] payload, byte[] extra);

    void setBluetoothDeviceAddress(String bluetoothDeviceAddress);

    void setConfigurationMode(boolean isConfigurationMode);

    void setConnectionLooper(Looper looper);

    boolean setPMP2CustomCanMessage(int id, int dlc, byte[] payload);

    void setPMP2CustomMessage(byte[] payload);

    void startDiscovery(int dbcRawResourceId, String dbcFilename);

    void startInquiry();

    void startLiveTracking();

    void stopDiscovery();

    void stopInquiry();

    void unpair(int associatedTableRow);

    /* JADX INFO: compiled from: IDashboardConnector.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void sendCommand$default(IDashboardConnector iDashboardConnector, int i, byte[] bArr, byte[] bArr2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendCommand");
        }
        if ((i2 & 4) != 0) {
            bArr2 = null;
        }
        iDashboardConnector.sendCommand(i, bArr, bArr2);
    }
}
