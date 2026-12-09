package com.here.posclient;

import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import com.here.odnp.util.Log;
import com.here.odnp.util.TimeManager;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class CellLocationParser {
    private static final String TAG = "posclient.CellLocationParser";

    private CellLocationParser() {
    }

    public static CellMeasurement createCellMeasurement(CellMeasurement.RANType rANType, String str, GsmCellLocation gsmCellLocation) {
        CellMeasurement cellMeasurement = new CellMeasurement();
        int i = AnonymousClass1.$SwitchMap$com$here$posclient$CellMeasurement$RANType[rANType.ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            cellMeasurement.type = rANType;
            cellMeasurement.timeStamp = TimeManager.currentTimeMillis() / 1000;
            if (str == null || str.length() < 5 || str.length() > 6) {
                Log.w(TAG, "createCellMeasurement: Invalid operator string length: %s", str);
                return null;
            }
            try {
                if (!CellMeasurement.storeOperator(cellMeasurement, Integer.parseInt(str.substring(0, 3)), Integer.parseInt(str.substring(3)))) {
                    return null;
                }
                cellMeasurement.gciL3Value = gsmCellLocation.getLac();
                if (cellMeasurement.gciL3Value >= 1 && cellMeasurement.gciL3Value <= 65535 && (cellMeasurement.type == CellMeasurement.RANType.EUTRA || Arrays.binarySearch(CellMeasurement.INVALID_LACS, cellMeasurement.gciL3Value) < 0)) {
                    cellMeasurement.hasGciL3Value = true;
                }
                if (!cellMeasurement.hasGciL3Value) {
                    Log.w(TAG, "createCellMeasurement: Invalid gciL3Value: %d", Integer.valueOf(cellMeasurement.gciL3Value));
                    if (cellMeasurement.type == CellMeasurement.RANType.GERAN) {
                        return null;
                    }
                }
                cellMeasurement.gciL4Value = gsmCellLocation.getCid();
                if (cellMeasurement.gciL4Value >= 1 && cellMeasurement.gciL4Value <= 268435455) {
                    cellMeasurement.hasGciL4Value = true;
                    cellMeasurement.simulated = false;
                    return cellMeasurement;
                }
                Log.w(TAG, "createCellMeasurement: Invalid gciL4Value: %d", Integer.valueOf(cellMeasurement.gciL4Value));
                return null;
            } catch (NumberFormatException e) {
                Log.w(TAG, "createCellMeasurement: Operator string parsing failed: %s, %s", str, Log.getStackTraceString(e));
                return null;
            }
        }
        Log.w(TAG, "createCellMeasurement: Unsupported GSM network type: %s", rANType);
        return null;
    }

    /* JADX INFO: renamed from: com.here.posclient.CellLocationParser$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$here$posclient$CellMeasurement$RANType;

        static {
            int[] iArr = new int[CellMeasurement.RANType.values().length];
            $SwitchMap$com$here$posclient$CellMeasurement$RANType = iArr;
            try {
                iArr[CellMeasurement.RANType.GERAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$here$posclient$CellMeasurement$RANType[CellMeasurement.RANType.EUTRA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$here$posclient$CellMeasurement$RANType[CellMeasurement.RANType.UTRAFDD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$here$posclient$CellMeasurement$RANType[CellMeasurement.RANType.UTRATDD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static CellMeasurement createCellMeasurement(CdmaCellLocation cdmaCellLocation) {
        CellMeasurement cellMeasurement = new CellMeasurement();
        cellMeasurement.type = CellMeasurement.RANType.CDMA;
        cellMeasurement.timeStamp = TimeManager.currentTimeMillis() / 1000;
        cellMeasurement.gciL1Value = cdmaCellLocation.getSystemId();
        if (cellMeasurement.gciL1Value < 0 || cellMeasurement.gciL1Value > 32767) {
            Log.w(TAG, "createCellMeasurement: Invalid gciL1Value: %d", Integer.valueOf(cellMeasurement.gciL1Value));
            return null;
        }
        cellMeasurement.gciL2Value = cdmaCellLocation.getNetworkId();
        if (cellMeasurement.gciL2Value < 0 || cellMeasurement.gciL2Value > 65535) {
            Log.w(TAG, "createCellMeasurement: Invalid gciL2Value: %d", Integer.valueOf(cellMeasurement.gciL2Value));
            return null;
        }
        cellMeasurement.gciL4Value = cdmaCellLocation.getBaseStationId();
        if (cellMeasurement.gciL4Value < 0 || cellMeasurement.gciL4Value > 65535) {
            Log.w(TAG, "createCellMeasurement: Invalid gciL4Value: %d", Integer.valueOf(cellMeasurement.gciL4Value));
            return null;
        }
        cellMeasurement.hasGciL4Value = true;
        cellMeasurement.simulated = false;
        return cellMeasurement;
    }
}
