package com.here.posclient;

import android.os.Build;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthNr;
import android.telephony.CellSignalStrengthWcdma;
import android.util.Pair;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.FrameMetricsAggregator;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import com.here.odnp.util.Log;
import com.here.odnp.util.TimeManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class CellInfoParser {
    private static final int EUTRA_MAX_ANDROID_REFERENCE_SIGNAL_RECEIVED_POWER = -43;
    private static final int EUTRA_MAX_ANDROID_REFERENCE_SIGNAL_RECEIVED_QUALITY = -3;
    private static final int EUTRA_MIN_ANDROID_REFERENCE_SIGNAL_RECEIVED_POWER = -140;
    private static final int EUTRA_MIN_ANDROID_REFERENCE_SIGNAL_RECEIVED_QUALITY = -40;
    private static final int GERAN_ANDROID_MAX_SIGNAL_STRENGTH_DBM_VALUE = -25;
    private static final int GERAN_ANDROID_MIN_SIGNAL_STRENGTH_DBM_VALUE = -110;
    private static final int GERAN_MAX_ANDROID_TIMING_ADVANCE_VALUE = 219;
    private static final int GERAN_MAX_POSCLIENT_TIMING_ADVANCE_VALUE = 63;
    private static final int GERAN_POSCLIENT_MAX_SIGNAL_STRENGTH_DBM_VALUE = 87;
    private static final int GERAN_POSCLIENT_MIN_SIGNAL_STRENGTH_DBM_VALUE = 0;
    private static final int GERAN_POSCLIENT_RX_LEVEL_BASE = 111;
    private static final String TAG = "posclient.CellInfoParser";
    private static final int UTRAFDD_ANDROID_MIN_DBM_VALUE = -120;
    private static final int UTRAFDD_POSCLIENT_MAX_RSCP_VALUE = 91;
    private static final int UTRAFDD_POSCLIENT_MIN_RSCP_VALUE = -5;

    interface Predicate<T> {
        boolean test(T t);
    }

    private static int geranDbmToRxLevel(int i) {
        if (i < GERAN_ANDROID_MIN_SIGNAL_STRENGTH_DBM_VALUE) {
            return 0;
        }
        return i >= GERAN_ANDROID_MAX_SIGNAL_STRENGTH_DBM_VALUE ? GERAN_POSCLIENT_MAX_SIGNAL_STRENGTH_DBM_VALUE : i + 111;
    }

    private static boolean inRange(int i, int i2, int i3) {
        return i >= i2 && i <= i3;
    }

    private static boolean inRange(long j, long j2, long j3) {
        return j >= j2 && j <= j3;
    }

    private CellInfoParser() {
    }

    public static CellMeasurement createCellMeasurement(List<CellInfo> list) {
        if (list == null || list.isEmpty()) {
            Log.w(TAG, "createCellMeasurement: No measurements found", new Object[0]);
            return null;
        }
        Pair<CellInfo, List<CellInfo>> primaryCellAndNeighbors = getPrimaryCellAndNeighbors(list);
        CellInfo cellInfo = (CellInfo) primaryCellAndNeighbors.first;
        if (cellInfo == null) {
            Log.w(TAG, "createCellMeasurement: Null serving cell", new Object[0]);
            return null;
        }
        CellMeasurement cellMeasurementCreateServingCell = createServingCell(cellInfo);
        if (cellMeasurementCreateServingCell == null) {
            Log.w(TAG, "createCellMeasurement: Ignoring due to invalid serving cell", new Object[0]);
            return null;
        }
        LinkedList linkedList = new LinkedList();
        Iterator it2 = ((List) primaryCellAndNeighbors.second).iterator();
        while (it2.hasNext()) {
            NetworkMeasurement networkMeasurementCreateNeighbor = createNeighbor(cellMeasurementCreateServingCell, (CellInfo) it2.next());
            if (networkMeasurementCreateNeighbor != null) {
                linkedList.add(networkMeasurementCreateNeighbor);
            }
        }
        if (!linkedList.isEmpty()) {
            cellMeasurementCreateServingCell.networkMeasurements = new NetworkMeasurement[linkedList.size()];
            linkedList.toArray(cellMeasurementCreateServingCell.networkMeasurements);
        }
        return cellMeasurementCreateServingCell;
    }

    public static String cellInfoToString(List<CellInfo> list) {
        return "";
    }

    private static CellMeasurement createServingCell(CellInfo cellInfo) {
        if (cellInfo instanceof CellInfoGsm) {
            return createGeranServingCell((CellInfoGsm) cellInfo);
        }
        if (cellInfo instanceof CellInfoWcdma) {
            return createUtraFddServingCell((CellInfoWcdma) cellInfo);
        }
        if (cellInfo instanceof CellInfoLte) {
            return createEutraServingCell((CellInfoLte) cellInfo);
        }
        if (cellInfo instanceof CellInfoCdma) {
            return createCdmaServingCell((CellInfoCdma) cellInfo);
        }
        if (cellInfo instanceof CellInfoNr) {
            return createNrServingCell((CellInfoNr) cellInfo);
        }
        Log.e(TAG, "createServingCell: Unsupported cell info type: %s", cellInfo);
        return null;
    }

    private static CellMeasurement createGeranServingCell(CellInfoGsm cellInfoGsm) {
        CellMeasurement cellMeasurement = new CellMeasurement();
        cellMeasurement.type = CellMeasurement.RANType.GERAN;
        cellMeasurement.timeStamp = getCellTimeStamp(cellInfoGsm);
        cellMeasurement.elapsedRealtimeTimeStamp = getCellElapsedTimeStamp(cellInfoGsm);
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        if (!CellMeasurement.storeOperator(cellMeasurement, cellIdentity.getMccString(), cellIdentity.getMncString())) {
            return null;
        }
        cellMeasurement.gciL3Value = cellIdentity.getLac();
        if (inRange(cellMeasurement.gciL3Value, 1, 65535)) {
            cellMeasurement.hasGciL3Value = Arrays.binarySearch(CellMeasurement.INVALID_LACS, cellMeasurement.gciL3Value) < 0;
        }
        if (!cellMeasurement.hasGciL3Value) {
            Log.w(TAG, "createGeranServingCell: Invalid gciL3Value: %d", Integer.valueOf(cellMeasurement.gciL3Value));
            return null;
        }
        cellMeasurement.gciL4Value = cellIdentity.getCid();
        cellMeasurement.hasGciL4Value = inRange(cellMeasurement.gciL4Value, 1, 65535);
        if (!cellMeasurement.hasGciL4Value) {
            Log.w(TAG, "createGeranServingCell: Invalid gciL4Value %d", Integer.valueOf(cellMeasurement.gciL4Value));
            return null;
        }
        int bsic = cellIdentity.getBsic();
        int arfcn = cellIdentity.getArfcn();
        if (inRange(bsic, 1, 63) && inRange(arfcn, 1, 1023)) {
            cellMeasurement.lciL1Value = bsic;
            cellMeasurement.hasLciL1Value = true;
            cellMeasurement.lciL2Value = arfcn;
            cellMeasurement.hasLciL2Value = true;
        }
        CellSignalStrengthGsm cellSignalStrength = cellInfoGsm.getCellSignalStrength();
        if (cellSignalStrength != null) {
            int dbm = cellSignalStrength.getDbm();
            if (dbm != Integer.MAX_VALUE) {
                cellMeasurement.lciL3Value = geranDbmToRxLevel(dbm);
                cellMeasurement.hasLciL3Value = true;
            }
            int timingAdvance = cellSignalStrength.getTimingAdvance();
            if (timingAdvance != Integer.MAX_VALUE) {
                cellMeasurement.lciL4Value = scaleGeranTimingAdvance(timingAdvance);
                cellMeasurement.hasLciL4Value = true;
            }
        }
        cellMeasurement.simulated = false;
        return cellMeasurement;
    }

    private static CellMeasurement createUtraFddServingCell(CellInfoWcdma cellInfoWcdma) {
        int iScaleUtraFddRscp;
        CellMeasurement cellMeasurement = new CellMeasurement();
        cellMeasurement.type = CellMeasurement.RANType.UTRAFDD;
        cellMeasurement.timeStamp = getCellTimeStamp(cellInfoWcdma);
        cellMeasurement.elapsedRealtimeTimeStamp = getCellElapsedTimeStamp(cellInfoWcdma);
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        if (!CellMeasurement.storeOperator(cellMeasurement, cellIdentity.getMccString(), cellIdentity.getMncString())) {
            return null;
        }
        cellMeasurement.gciL4Value = cellIdentity.getCid();
        cellMeasurement.hasGciL4Value = inRange(cellMeasurement.gciL4Value, 1, 268435455);
        if (!cellMeasurement.hasGciL4Value) {
            Log.w(TAG, "createUtraFddServingCell: Invalid gciL4Value %d", Integer.valueOf(cellMeasurement.gciL4Value));
            return null;
        }
        cellMeasurement.gciL3Value = cellIdentity.getLac();
        if (inRange(cellMeasurement.gciL3Value, 1, 65535)) {
            cellMeasurement.hasGciL3Value = Arrays.binarySearch(CellMeasurement.INVALID_LACS, cellMeasurement.gciL3Value) < 0;
        }
        if (!cellMeasurement.hasGciL3Value) {
            Log.w(TAG, "createUtraFddServingCell: Invalid gciL3Value ignored: %d", Integer.valueOf(cellMeasurement.gciL3Value));
        }
        int psc = cellIdentity.getPsc();
        int uarfcn = cellIdentity.getUarfcn();
        if (inRange(psc, 1, FrameMetricsAggregator.EVERY_DURATION) && inRange(uarfcn, 1, 16383)) {
            cellMeasurement.lciL1Value = psc;
            cellMeasurement.hasLciL1Value = true;
            cellMeasurement.lciL2Value = uarfcn;
            cellMeasurement.hasLciL2Value = true;
        }
        CellSignalStrengthWcdma cellSignalStrength = cellInfoWcdma.getCellSignalStrength();
        if (cellSignalStrength != null && (iScaleUtraFddRscp = scaleUtraFddRscp(cellSignalStrength.getDbm())) != Integer.MAX_VALUE) {
            cellMeasurement.lciL3Value = iScaleUtraFddRscp;
            cellMeasurement.hasLciL3Value = true;
        }
        cellMeasurement.simulated = false;
        return cellMeasurement;
    }

    private static CellMeasurement createNrServingCell(CellInfoNr cellInfoNr) {
        CellMeasurement cellMeasurement = new CellMeasurement();
        cellMeasurement.type = CellMeasurement.RANType.NR;
        cellMeasurement.timeStamp = getCellTimeStamp(cellInfoNr);
        cellMeasurement.elapsedRealtimeTimeStamp = getCellElapsedTimeStamp(cellInfoNr);
        CellIdentityNr cellIdentityNr = (CellIdentityNr) cellInfoNr.getCellIdentity();
        if (!CellMeasurement.storeOperator(cellMeasurement, cellIdentityNr.getMccString(), cellIdentityNr.getMncString())) {
            return null;
        }
        cellMeasurement.gclL4Value = cellIdentityNr.getNci();
        cellMeasurement.hasGclL4Value = inRange(cellMeasurement.gclL4Value, 0L, 68719476735L);
        if (!cellMeasurement.hasGclL4Value) {
            Log.w(TAG, "createNrServingCell: Invalid gclL4Value %d", Long.valueOf(cellMeasurement.gclL4Value));
            return null;
        }
        cellMeasurement.gciL3Value = cellIdentityNr.getTac();
        cellMeasurement.hasGciL3Value = inRange(cellMeasurement.gciL3Value, 0, ViewCompat.MEASURED_SIZE_MASK);
        if (!cellMeasurement.hasGciL3Value) {
            Log.w(TAG, "createNrServingCell: Invalid gciL3Value ignored: %d", Integer.valueOf(cellMeasurement.gciL3Value));
        }
        int pci = cellIdentityNr.getPci();
        int nrarfcn = cellIdentityNr.getNrarfcn();
        if (inRange(pci, 0, PointerIconCompat.TYPE_CROSSHAIR) && inRange(nrarfcn, 0, 3279165)) {
            cellMeasurement.lciL1Value = pci;
            cellMeasurement.hasLciL1Value = true;
            cellMeasurement.lciL2Value = nrarfcn;
            cellMeasurement.hasLciL2Value = true;
        }
        CellSignalStrengthNr cellSignalStrengthNr = (CellSignalStrengthNr) cellInfoNr.getCellSignalStrength();
        if (cellSignalStrengthNr != null) {
            cellMeasurement.lciL3Value = cellSignalStrengthNr.getSsRsrp();
            boolean zIsValid = isValid(cellMeasurement.lciL3Value, -156, -31);
            cellMeasurement.lciL4Value = cellSignalStrengthNr.getSsRsrq();
            boolean zIsValid2 = isValid(cellMeasurement.lciL4Value, EUTRA_MAX_ANDROID_REFERENCE_SIGNAL_RECEIVED_POWER, 20);
            cellMeasurement.lciL5Value = cellSignalStrengthNr.getSsSinr();
            boolean zIsValid3 = isValid(cellMeasurement.lciL5Value, -23, 40);
            if (zIsValid) {
                cellMeasurement.hasLciL3Value = inRange(cellMeasurement.lciL3Value, -156, -31);
                if (cellMeasurement.hasLciL3Value) {
                    cellMeasurement.hasLciL4Value = zIsValid2 && inRange(cellMeasurement.lciL4Value, EUTRA_MAX_ANDROID_REFERENCE_SIGNAL_RECEIVED_POWER, 20);
                    cellMeasurement.hasLciL5Value = zIsValid3 && inRange(cellMeasurement.lciL5Value, -23, 40);
                }
            }
            cellMeasurement.lciL6Value = cellSignalStrengthNr.getCsiRsrp();
            boolean zIsValid4 = isValid(cellMeasurement.lciL6Value, -156, -31);
            cellMeasurement.lciL7Value = cellSignalStrengthNr.getCsiRsrq();
            boolean zIsValid5 = isValid(cellMeasurement.lciL7Value, EUTRA_MAX_ANDROID_REFERENCE_SIGNAL_RECEIVED_POWER, 20);
            cellMeasurement.lciL8Value = cellSignalStrengthNr.getCsiSinr();
            boolean zIsValid6 = isValid(cellMeasurement.lciL8Value, -23, 40);
            if (zIsValid4) {
                cellMeasurement.hasLciL6Value = inRange(cellMeasurement.lciL6Value, -156, -31);
                if (cellMeasurement.hasLciL6Value) {
                    cellMeasurement.hasLciL7Value = zIsValid5 && inRange(cellMeasurement.lciL7Value, EUTRA_MAX_ANDROID_REFERENCE_SIGNAL_RECEIVED_POWER, 20);
                    cellMeasurement.hasLciL8Value = zIsValid6 && inRange(cellMeasurement.lciL8Value, -23, 40);
                }
            }
        }
        cellMeasurement.simulated = false;
        return cellMeasurement;
    }

    private static CellMeasurement createEutraServingCell(CellInfoLte cellInfoLte) {
        CellMeasurement cellMeasurement = new CellMeasurement();
        cellMeasurement.type = CellMeasurement.RANType.EUTRA;
        cellMeasurement.timeStamp = getCellTimeStamp(cellInfoLte);
        cellMeasurement.elapsedRealtimeTimeStamp = getCellElapsedTimeStamp(cellInfoLte);
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        if (!CellMeasurement.storeOperator(cellMeasurement, cellIdentity.getMccString(), cellIdentity.getMncString())) {
            return null;
        }
        cellMeasurement.gciL4Value = cellIdentity.getCi();
        cellMeasurement.hasGciL4Value = inRange(cellMeasurement.gciL4Value, 1, 268435455);
        if (!cellMeasurement.hasGciL4Value) {
            Log.w(TAG, "createEutraServingCell: Invalid gciL4Value %d", Integer.valueOf(cellMeasurement.gciL4Value));
            return null;
        }
        cellMeasurement.gciL3Value = cellIdentity.getTac();
        cellMeasurement.hasGciL3Value = inRange(cellMeasurement.gciL3Value, 1, 65535);
        if (!cellMeasurement.hasGciL3Value) {
            Log.w(TAG, "createEutraServingCell: Invalid gciL3Value ignored: %d", Integer.valueOf(cellMeasurement.gciL3Value));
        }
        int pci = cellIdentity.getPci();
        int earfcn = cellIdentity.getEarfcn();
        if (inRange(pci, 1, TypedValues.PositionType.TYPE_PERCENT_WIDTH) && inRange(earfcn, 1, 262143)) {
            cellMeasurement.lciL1Value = pci;
            cellMeasurement.hasLciL1Value = true;
            cellMeasurement.lciL2Value = earfcn;
            cellMeasurement.hasLciL2Value = true;
        }
        CellSignalStrengthLte cellSignalStrength = cellInfoLte.getCellSignalStrength();
        if (cellSignalStrength != null) {
            int timingAdvance = cellSignalStrength.getTimingAdvance();
            cellMeasurement.hasLciL3Value = timingAdvance != Integer.MAX_VALUE;
            if (cellMeasurement.hasLciL3Value) {
                cellMeasurement.lciL3Value = timingAdvance;
            }
            int rsrp = cellSignalStrength.getRsrp();
            boolean zInRange = inRange(rsrp, EUTRA_MIN_ANDROID_REFERENCE_SIGNAL_RECEIVED_POWER, EUTRA_MAX_ANDROID_REFERENCE_SIGNAL_RECEIVED_POWER);
            if (!zInRange && rsrp != Integer.MAX_VALUE) {
                Log.w(TAG, "createEutraServingCell: Invalid RSRP %d", Integer.valueOf(rsrp));
            }
            int rsrq = cellSignalStrength.getRsrq();
            boolean zInRange2 = inRange(rsrq, EUTRA_MIN_ANDROID_REFERENCE_SIGNAL_RECEIVED_QUALITY, -3);
            if (!zInRange2 && rsrq != Integer.MAX_VALUE) {
                Log.w(TAG, "createEutraServingCell: Invalid RSRQ %d", Integer.valueOf(rsrq));
            }
            if (zInRange) {
                cellMeasurement.lciL4Value = rsrp;
                cellMeasurement.hasLciL4Value = true;
                if (zInRange2) {
                    cellMeasurement.lciL5Value = rsrq;
                    cellMeasurement.hasLciL5Value = true;
                }
            }
        }
        cellMeasurement.simulated = false;
        return cellMeasurement;
    }

    private static CellMeasurement createCdmaServingCell(CellInfoCdma cellInfoCdma) {
        Log.w(TAG, "createCdmaServingCell: CDMA disabled", new Object[0]);
        return null;
    }

    private static NetworkMeasurement createNeighbor(CellMeasurement cellMeasurement, CellInfo cellInfo) {
        if (cellMeasurement.type == CellMeasurement.RANType.GERAN && (cellInfo instanceof CellInfoGsm)) {
            return createGeranNeighbor(cellMeasurement, (CellInfoGsm) cellInfo);
        }
        if (cellMeasurement.type == CellMeasurement.RANType.UTRAFDD && (cellInfo instanceof CellInfoWcdma)) {
            return createUtraFddNeighbor(cellMeasurement, (CellInfoWcdma) cellInfo);
        }
        if (cellMeasurement.type == CellMeasurement.RANType.EUTRA && (cellInfo instanceof CellInfoLte)) {
            return createEutraNeighbor(cellMeasurement, (CellInfoLte) cellInfo);
        }
        if (cellMeasurement.type == CellMeasurement.RANType.EUTRA && (cellInfo instanceof CellInfoNr)) {
            return createNrNeighbor(cellMeasurement, (CellInfoNr) cellInfo);
        }
        if (cellMeasurement.type == CellMeasurement.RANType.NR && (cellInfo instanceof CellInfoNr)) {
            return createNrNeighbor(cellMeasurement, (CellInfoNr) cellInfo);
        }
        Log.v(TAG, "createNeighbor: Ignoring unsupported neighbor cell: %s", cellInfo);
        return null;
    }

    private static GeranNetworkMeasurement createGeranNeighbor(CellMeasurement cellMeasurement, CellInfoGsm cellInfoGsm) {
        int dbm;
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        if (cellIdentity == null) {
            Log.w(TAG, "createGeranNeighbor: No cell identity", new Object[0]);
            return null;
        }
        if (!validateNeighborOperator(cellMeasurement, cellIdentity.getMccString(), cellIdentity.getMncString())) {
            return null;
        }
        int bsic = cellIdentity.getBsic();
        if (!inRange(bsic, 1, 63)) {
            Log.w(TAG, "createGeranNeighbor: Invalid BSIC value: %d", Integer.valueOf(bsic));
            return null;
        }
        int arfcn = cellIdentity.getArfcn();
        if (!inRange(arfcn, 1, 1023)) {
            Log.w(TAG, "createGeranNeighbor: Invalid ARFCN value: %d", Integer.valueOf(arfcn));
            return null;
        }
        if (cellMeasurement.hasLciL1Value && cellMeasurement.lciL1Value == bsic && cellMeasurement.hasLciL2Value && cellMeasurement.lciL2Value == arfcn) {
            Log.w(TAG, "createGeranNeighbor: Duplicate neighbor measurement for serving cell: BSIC: %d, ARFCN: %d", Integer.valueOf(bsic), Integer.valueOf(arfcn));
            return null;
        }
        GeranNetworkMeasurement geranNetworkMeasurement = new GeranNetworkMeasurement(bsic, arfcn);
        CellSignalStrengthGsm cellSignalStrength = cellInfoGsm.getCellSignalStrength();
        if (cellSignalStrength != null && (dbm = cellSignalStrength.getDbm()) != Integer.MAX_VALUE) {
            geranNetworkMeasurement.setRxLevel(geranDbmToRxLevel(dbm));
        }
        return geranNetworkMeasurement;
    }

    private static UtraFddNetworkMeasurement createUtraFddNeighbor(CellMeasurement cellMeasurement, CellInfoWcdma cellInfoWcdma) {
        int iScaleUtraFddRscp;
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        if (cellIdentity == null) {
            Log.w(TAG, "createUtraFddNeighbor: No cell identity", new Object[0]);
            return null;
        }
        if (!validateNeighborOperator(cellMeasurement, cellIdentity.getMccString(), cellIdentity.getMncString())) {
            return null;
        }
        int psc = cellIdentity.getPsc();
        if (!inRange(psc, 1, FrameMetricsAggregator.EVERY_DURATION)) {
            Log.w(TAG, "createUtraFddNeighbor: Invalid PSC value: %d", Integer.valueOf(psc));
            return null;
        }
        int uarfcn = cellIdentity.getUarfcn();
        if (!inRange(uarfcn, 1, 16383)) {
            Log.w(TAG, "createUtraFddNeighbor: Invalid UARFCN value: %d", Integer.valueOf(uarfcn));
            return null;
        }
        if (cellMeasurement.hasLciL1Value && cellMeasurement.lciL1Value == psc && cellMeasurement.hasLciL2Value && cellMeasurement.lciL2Value == uarfcn) {
            Log.w(TAG, "createUtraFddNeighbor: Duplicate neighbor measurement for serving cell: PSC: %d, UARFCN: %d", Integer.valueOf(psc), Integer.valueOf(uarfcn));
            return null;
        }
        UtraFddNetworkMeasurement utraFddNetworkMeasurement = new UtraFddNetworkMeasurement(psc, uarfcn);
        CellSignalStrengthWcdma cellSignalStrength = cellInfoWcdma.getCellSignalStrength();
        if (cellSignalStrength != null && (iScaleUtraFddRscp = scaleUtraFddRscp(cellSignalStrength.getDbm())) != Integer.MAX_VALUE) {
            utraFddNetworkMeasurement.setRscp(iScaleUtraFddRscp);
        }
        return utraFddNetworkMeasurement;
    }

    private static EutraNetworkMeasurement createEutraNeighbor(CellMeasurement cellMeasurement, CellInfoLte cellInfoLte) {
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        if (cellIdentity == null) {
            Log.w(TAG, "createEutraNeighbor: No cell identity", new Object[0]);
            return null;
        }
        if (!validateNeighborOperator(cellMeasurement, cellIdentity.getMccString(), cellIdentity.getMncString())) {
            return null;
        }
        int pci = cellIdentity.getPci();
        if (!inRange(pci, 1, TypedValues.PositionType.TYPE_PERCENT_WIDTH)) {
            Log.w(TAG, "createEutraNeighbor: Invalid PCI value: %d", Integer.valueOf(pci));
            return null;
        }
        int earfcn = cellIdentity.getEarfcn();
        if (!inRange(earfcn, 1, 262143)) {
            Log.w(TAG, "createEutraNeighbor: Invalid EARFCN value: %d", Integer.valueOf(earfcn));
            return null;
        }
        if (cellMeasurement.hasLciL1Value && cellMeasurement.lciL1Value == pci && cellMeasurement.hasLciL2Value && cellMeasurement.lciL2Value == earfcn) {
            Log.w(TAG, "createEutraNeighbor: Duplicate neighbor measurement for serving cell: PCI: %d, EARFCN: %d", Integer.valueOf(pci), Integer.valueOf(earfcn));
            return null;
        }
        EutraNetworkMeasurement eutraNetworkMeasurement = new EutraNetworkMeasurement(pci, earfcn);
        CellSignalStrengthLte cellSignalStrength = cellInfoLte.getCellSignalStrength();
        if (cellSignalStrength != null) {
            int rsrp = cellSignalStrength.getRsrp();
            boolean zInRange = inRange(rsrp, EUTRA_MIN_ANDROID_REFERENCE_SIGNAL_RECEIVED_POWER, EUTRA_MAX_ANDROID_REFERENCE_SIGNAL_RECEIVED_POWER);
            if (!zInRange && rsrp != Integer.MAX_VALUE) {
                Log.w(TAG, "createEutraNeighbor: Invalid RSRP %d", Integer.valueOf(rsrp));
            }
            int rsrq = cellSignalStrength.getRsrq();
            boolean zInRange2 = inRange(rsrq, EUTRA_MIN_ANDROID_REFERENCE_SIGNAL_RECEIVED_QUALITY, -3);
            if (!zInRange2 && rsrq != Integer.MAX_VALUE) {
                Log.w(TAG, "createEutraNeighbor: Invalid RSRQ %d", Integer.valueOf(rsrq));
            }
            if (zInRange) {
                eutraNetworkMeasurement.setReferenceSignalPower(rsrp);
                if (zInRange2) {
                    eutraNetworkMeasurement.setReferenceSignalQuality(rsrq);
                }
            }
        }
        return eutraNetworkMeasurement;
    }

    private static NrNetworkMeasurement createNrNeighbor(CellMeasurement cellMeasurement, CellInfoNr cellInfoNr) {
        CellIdentityNr cellIdentityNr = (CellIdentityNr) cellInfoNr.getCellIdentity();
        if (cellIdentityNr == null) {
            Log.w(TAG, "createNrNeighbor: No cell identity", new Object[0]);
            return null;
        }
        if (!validateNeighborOperator(cellMeasurement, cellIdentityNr.getMccString(), cellIdentityNr.getMncString())) {
            return null;
        }
        int pci = cellIdentityNr.getPci();
        if (!inRange(pci, 0, PointerIconCompat.TYPE_CROSSHAIR)) {
            Log.w(TAG, "createNrNeighbor: Invalid PCI %d", Integer.valueOf(pci));
            return null;
        }
        int nrarfcn = cellIdentityNr.getNrarfcn();
        if (!inRange(nrarfcn, 0, 3279165)) {
            Log.w(TAG, "createNrNeighbor: Invalid NRARFCN %d", Integer.valueOf(nrarfcn));
            return null;
        }
        NrNetworkMeasurement nrNetworkMeasurement = new NrNetworkMeasurement(pci, nrarfcn);
        int tac = cellIdentityNr.getTac();
        if (inRange(tac, 0, ViewCompat.MEASURED_SIZE_MASK)) {
            nrNetworkMeasurement.setTac(tac);
        }
        CellSignalStrengthNr cellSignalStrengthNr = (CellSignalStrengthNr) cellInfoNr.getCellSignalStrength();
        if (cellSignalStrengthNr != null) {
            int ssRsrp = cellSignalStrengthNr.getSsRsrp();
            boolean zIsValid = isValid(ssRsrp, -156, -31);
            if (!inRange(ssRsrp, -156, -31)) {
                ssRsrp = Integer.MAX_VALUE;
            }
            int ssRsrq = cellSignalStrengthNr.getSsRsrq();
            if (!inRange(ssRsrq, EUTRA_MAX_ANDROID_REFERENCE_SIGNAL_RECEIVED_POWER, 20)) {
                ssRsrq = Integer.MAX_VALUE;
            }
            int ssSinr = cellSignalStrengthNr.getSsSinr();
            if (!inRange(cellSignalStrengthNr.getSsSinr(), -23, 40)) {
                ssSinr = Integer.MAX_VALUE;
            }
            if (zIsValid && ssRsrp != Integer.MAX_VALUE) {
                nrNetworkMeasurement.setSynchronizationSignal(ssRsrp, ssRsrq, ssSinr);
            }
            int csiRsrp = cellSignalStrengthNr.getCsiRsrp();
            boolean zIsValid2 = isValid(csiRsrp, -156, -31);
            if (!inRange(csiRsrp, -156, -31)) {
                csiRsrp = Integer.MAX_VALUE;
            }
            int csiRsrq = cellSignalStrengthNr.getCsiRsrq();
            if (!inRange(csiRsrq, EUTRA_MAX_ANDROID_REFERENCE_SIGNAL_RECEIVED_POWER, 20)) {
                csiRsrq = Integer.MAX_VALUE;
            }
            int csiSinr = cellSignalStrengthNr.getCsiSinr();
            if (!inRange(csiSinr, -23, 40)) {
                csiSinr = Integer.MAX_VALUE;
            }
            if (zIsValid2 && csiRsrp != Integer.MAX_VALUE) {
                nrNetworkMeasurement.setChannelStateSignal(csiRsrp, csiRsrq, csiSinr);
            }
        }
        return nrNetworkMeasurement;
    }

    private static boolean validateNeighborOperator(CellMeasurement cellMeasurement, int i, int i2) {
        if ((i == Integer.MAX_VALUE || i == cellMeasurement.gciL1Value) && (i2 == Integer.MAX_VALUE || i2 == cellMeasurement.gciL2Value)) {
            return true;
        }
        Log.v(TAG, "validateNeighborOperator: Mismatch operator: MCC: %d, MNC: %d", Integer.valueOf(i), Integer.valueOf(i2));
        return false;
    }

    private static boolean validateNeighborOperator(CellMeasurement cellMeasurement, String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null) {
            Log.w(TAG, "validateNeighborOperator: invalid MCC: null", new Object[0]);
            return false;
        }
        if (str2 == null) {
            Log.w(TAG, "validateNeighborOperator: invalid MNC: null", new Object[0]);
            return false;
        }
        boolean z = str.equals(cellMeasurement.mccStr) && str2.equals(cellMeasurement.mncStr);
        if (!z) {
            Log.v(TAG, "validateNeighborOperator: Mismatch operator: MCC: %s, MNC: %s", str, str2);
        }
        return z;
    }

    private static long getCellTimeStamp(CellInfo cellInfo) {
        long seconds = TimeUnit.MILLISECONDS.toSeconds(TimeManager.timeSinceBoot());
        long seconds2 = TimeUnit.MILLISECONDS.toSeconds(getCellElapsedTimeStamp(cellInfo));
        long jMax = Math.max(0L, seconds - seconds2);
        long seconds3 = TimeUnit.MILLISECONDS.toSeconds(TimeManager.currentTimeMillis());
        long jMax2 = Math.max(Math.min(seconds3, seconds3 - jMax), 0L);
        Log.v(TAG, "getCellTimeStamp: age: %d, secBoot: %d, secCell: %d, secTime: %d, secTimeStamp: %d", Long.valueOf(jMax), Long.valueOf(seconds), Long.valueOf(seconds2), Long.valueOf(seconds3), Long.valueOf(jMax2));
        return jMax2;
    }

    private static long getCellElapsedTimeStamp(CellInfo cellInfo) {
        if (Build.VERSION.SDK_INT >= 30) {
            return cellInfo.getTimestampMillis();
        }
        return TimeUnit.NANOSECONDS.toMillis(cellInfo.getTimeStamp());
    }

    private static int scaleGeranTimingAdvance(int i) {
        return (int) Math.floor(((double) (i * 64)) / 220.0d);
    }

    private static int scaleUtraFddRscp(int i) {
        return i == Integer.MAX_VALUE ? i : Math.max(UTRAFDD_POSCLIENT_MIN_RSCP_VALUE, Math.min(UTRAFDD_POSCLIENT_MAX_RSCP_VALUE, i + 116));
    }

    private static boolean isValid(int i, int i2, int i3) {
        return i == Integer.MAX_VALUE || inRange(i, i2, i3);
    }

    public static Pair<CellInfo, List<CellInfo>> getPrimaryCellAndNeighbors(List<CellInfo> list) {
        ArrayList arrayList = new ArrayList();
        boolean zAllMatch = list.stream().allMatch(new java.util.function.Predicate() { // from class: com.here.posclient.CellInfoParser$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return CellInfoParser.lambda$getPrimaryCellAndNeighbors$0((CellInfo) obj);
            }
        });
        if (zAllMatch) {
            Log.v(TAG, "getPrimaryCellAndNeighbors: getCellConnectionStatus() not reliable or available, using isRegistered()", new Object[0]);
        }
        Predicate predicate = zAllMatch ? new Predicate() { // from class: com.here.posclient.CellInfoParser$$ExternalSyntheticLambda3
            @Override // com.here.posclient.CellInfoParser.Predicate
            public final boolean test(Object obj) {
                return ((CellInfo) obj).isRegistered();
            }
        } : new Predicate() { // from class: com.here.posclient.CellInfoParser$$ExternalSyntheticLambda2
            @Override // com.here.posclient.CellInfoParser.Predicate
            public final boolean test(Object obj) {
                return CellInfoParser.lambda$getPrimaryCellAndNeighbors$1((CellInfo) obj);
            }
        };
        CellInfo cellInfo = null;
        for (CellInfo cellInfo2 : list) {
            if (cellInfo2 != null) {
                if (cellInfo2.isRegistered() && cellInfo != null) {
                    break;
                }
                if (predicate.test(cellInfo2)) {
                    if (cellInfo != null) {
                        break;
                    }
                    cellInfo = cellInfo2;
                } else if (cellInfo == null) {
                    Log.w(TAG, "getPrimaryCellAndNeighbors: skipping neighbor without serving cell", new Object[0]);
                } else {
                    arrayList.add(cellInfo2);
                }
            }
        }
        if (cellInfo == null) {
            Log.w(TAG, "getPrimaryCellAndNeighbors: no serving cell found", new Object[0]);
        }
        return new Pair<>(cellInfo, arrayList);
    }

    static /* synthetic */ boolean lambda$getPrimaryCellAndNeighbors$0(CellInfo cellInfo) {
        return cellInfo == null || cellInfo.getCellConnectionStatus() == 0 || cellInfo.getCellConnectionStatus() == Integer.MAX_VALUE;
    }

    static /* synthetic */ boolean lambda$getPrimaryCellAndNeighbors$1(CellInfo cellInfo) {
        return cellInfo.getCellConnectionStatus() == 1;
    }
}
