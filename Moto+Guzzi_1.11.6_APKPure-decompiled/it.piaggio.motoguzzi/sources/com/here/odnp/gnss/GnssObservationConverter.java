package com.here.odnp.gnss;

import android.location.GnssClock;
import android.location.GnssMeasurement;
import android.location.GnssMeasurementsEvent;
import android.os.Build;
import android.os.SystemClock;
import com.here.odnp.util.Log;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class GnssObservationConverter {
    private static final String TAG = "com.here.odnp.posclient.GnssObservationConverter";
    private static boolean mCarrierPhaseMeasurements;
    private static boolean mDeltaRangeCycleSlips;
    private static boolean mDualBandMeasurements;
    private static final float[] mFirstDetectedCarrierFreq = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};

    private GnssObservationConverter() {
    }

    public static GnssObservationHeader createObservationHeader(GnssMeasurementsEvent gnssMeasurementsEvent) {
        GnssClock clock = gnssMeasurementsEvent.getClock();
        GnssObservationHeader gnssObservationHeader = new GnssObservationHeader();
        gnssObservationHeader.timeNanos = clock.getTimeNanos();
        gnssObservationHeader.hasTimeNanosUncertainty = clock.hasTimeUncertaintyNanos();
        gnssObservationHeader.timeNanosUncertainty = gnssObservationHeader.hasTimeNanosUncertainty ? clock.getTimeUncertaintyNanos() : 0.0d;
        gnssObservationHeader.hasLeapSecond = clock.hasLeapSecond();
        gnssObservationHeader.leapSecond = gnssObservationHeader.hasLeapSecond ? clock.getLeapSecond() : 0;
        gnssObservationHeader.hasBiasNanos = clock.hasBiasNanos();
        gnssObservationHeader.biasNanos = gnssObservationHeader.hasBiasNanos ? clock.getBiasNanos() : 0.0d;
        gnssObservationHeader.hasBiasNanosUncertainty = clock.hasBiasUncertaintyNanos();
        gnssObservationHeader.biasNanosUncertainty = gnssObservationHeader.hasBiasNanosUncertainty ? clock.getBiasUncertaintyNanos() : 0.0d;
        gnssObservationHeader.hasFullBiasNanos = clock.hasFullBiasNanos();
        gnssObservationHeader.fullBiasNanos = gnssObservationHeader.hasFullBiasNanos ? clock.getFullBiasNanos() : 0L;
        gnssObservationHeader.hasDriftNanosPerSecond = clock.hasDriftNanosPerSecond();
        gnssObservationHeader.driftNanosPerSecond = gnssObservationHeader.hasDriftNanosPerSecond ? clock.getDriftNanosPerSecond() : 0.0d;
        gnssObservationHeader.hasDriftNanosPerSecondUncertainty = clock.hasDriftUncertaintyNanosPerSecond();
        gnssObservationHeader.driftNanosPerSecondUncertainty = gnssObservationHeader.hasDriftNanosPerSecondUncertainty ? clock.getDriftUncertaintyNanosPerSecond() : 0.0d;
        gnssObservationHeader.hwClockDiscontinuityCount = clock.getHardwareClockDiscontinuityCount();
        if (clock.hasElapsedRealtimeNanos()) {
            gnssObservationHeader.elapsedRealtimeNanos = clock.getElapsedRealtimeNanos();
        } else {
            gnssObservationHeader.elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        }
        gnssObservationHeader.carrierPhaseMeasurements = mCarrierPhaseMeasurements;
        gnssObservationHeader.dualBandMeasurements = mDualBandMeasurements;
        gnssObservationHeader.deltaRangeCycleSlips = mDeltaRangeCycleSlips;
        if (Build.VERSION.SDK_INT > 30) {
            gnssObservationHeader.fullGnssMeasurements = true;
            return gnssObservationHeader;
        }
        gnssObservationHeader.fullGnssMeasurements = false;
        return gnssObservationHeader;
    }

    public static GnssObservationData[] createObservationDataArray(GnssMeasurementsEvent gnssMeasurementsEvent) {
        Collection<GnssMeasurement> measurements = gnssMeasurementsEvent.getMeasurements();
        GnssObservationData[] gnssObservationDataArr = new GnssObservationData[measurements.size()];
        Iterator<GnssMeasurement> it2 = measurements.iterator();
        int i = 0;
        while (it2.hasNext()) {
            gnssObservationDataArr[i] = createObservationData(it2.next());
            i++;
        }
        return gnssObservationDataArr;
    }

    public static GnssObservationData createObservationData(GnssMeasurement gnssMeasurement) {
        GnssObservationData gnssObservationData = new GnssObservationData();
        gnssObservationData.svId = gnssMeasurement.getSvid();
        gnssObservationData.constellationType = gnssMeasurement.getConstellationType();
        gnssObservationData.state = gnssMeasurement.getState();
        gnssObservationData.timeOffsetNanos = gnssMeasurement.getTimeOffsetNanos();
        gnssObservationData.receivedSvTimeNanos = gnssMeasurement.getReceivedSvTimeNanos();
        gnssObservationData.receivedSvTimeNanosUncertainty = gnssMeasurement.getReceivedSvTimeUncertaintyNanos();
        gnssObservationData.accumulatedDeltaRangeState = gnssMeasurement.getAccumulatedDeltaRangeState();
        if (gnssObservationData.accumulatedDeltaRangeState != 0) {
            mCarrierPhaseMeasurements = true;
            if ((gnssObservationData.accumulatedDeltaRangeState & 4) != 0) {
                Log.d(TAG, "createObservationData: cycle slip in constellation %d, svId %d", Integer.valueOf(gnssObservationData.constellationType), Integer.valueOf(gnssObservationData.svId));
                mDeltaRangeCycleSlips = true;
            }
            if ((gnssObservationData.accumulatedDeltaRangeState & 2) != 0) {
                Log.d(TAG, "createObservationData: delta range reset in constellation %d, svId %d", Integer.valueOf(gnssObservationData.constellationType), Integer.valueOf(gnssObservationData.svId));
                mDeltaRangeCycleSlips = true;
            }
            gnssObservationData.accumulatedDeltaRangeMeters = gnssMeasurement.getAccumulatedDeltaRangeMeters();
            gnssObservationData.accumulatedDeltaRangeMetersUncertainty = gnssMeasurement.getAccumulatedDeltaRangeUncertaintyMeters();
        } else {
            gnssObservationData.accumulatedDeltaRangeMeters = 0.0d;
            gnssObservationData.accumulatedDeltaRangeMetersUncertainty = 0.0d;
        }
        gnssObservationData.hasAutomaticGainControlLevelDb = gnssMeasurement.hasAutomaticGainControlLevelDb();
        gnssObservationData.automaticGainControlLevelDb = gnssMeasurement.getAutomaticGainControlLevelDb();
        gnssObservationData.hasCarrierFrequencyHz = gnssMeasurement.hasCarrierFrequencyHz();
        gnssObservationData.carrierFrequencyHz = gnssMeasurement.getCarrierFrequencyHz();
        gnssObservationData.cn0DbHz = gnssMeasurement.getCn0DbHz();
        gnssObservationData.pseudorangeRateMetersPerSecond = gnssMeasurement.getPseudorangeRateMetersPerSecond();
        gnssObservationData.pseudorangeRateMetersPerSecondUncertainty = gnssMeasurement.getPseudorangeRateUncertaintyMetersPerSecond();
        gnssObservationData.multipathIndicator = gnssMeasurement.getMultipathIndicator();
        if (gnssObservationData.multipathIndicator == 1) {
            Log.d(TAG, "createObservationData: measurement shows signs of multi-path, constellation %d, svId %d", Integer.valueOf(gnssObservationData.constellationType), Integer.valueOf(gnssObservationData.svId));
        }
        gnssObservationData.hasSnrInDb = gnssMeasurement.hasSnrInDb();
        gnssObservationData.snrInDb = gnssMeasurement.getSnrInDb();
        if (gnssObservationData.hasCarrierFrequencyHz) {
            updateDualBandSupportedInfo(gnssObservationData.constellationType, gnssObservationData.carrierFrequencyHz);
        }
        return gnssObservationData;
    }

    public static void resetCapabilitiesChecks() {
        mCarrierPhaseMeasurements = false;
        mDualBandMeasurements = false;
        mDeltaRangeCycleSlips = false;
        for (int i = 0; i < 7; i++) {
            mFirstDetectedCarrierFreq[i] = 0.0f;
        }
    }

    private static void updateDualBandSupportedInfo(int i, float f) {
        if (i != 1 && i != 6 && i != 5) {
            if (i == 3) {
                float[] fArr = mFirstDetectedCarrierFreq;
                float f2 = fArr[i];
                if (f2 == 0.0f) {
                    fArr[i] = (int) (f / 1.4E7f);
                    return;
                }
                float f3 = (int) (f / 1.4E7f);
                if (f2 != f3) {
                    if (!mDualBandMeasurements) {
                        Log.v(TAG, "updateDualBandSupportedInfo", new Object[0]);
                        Log.v(TAG, "constellationType is Glonass", new Object[0]);
                        Log.v(TAG, "(int)(carrierFrequencyHz / 14MHz) %f", Float.valueOf(f3));
                        Log.v(TAG, "mFirstDetectedCarrierFreq[constellationType] %f", Float.valueOf(fArr[i]));
                    }
                    mDualBandMeasurements = true;
                    return;
                }
                return;
            }
            return;
        }
        float[] fArr2 = mFirstDetectedCarrierFreq;
        float f4 = fArr2[i];
        if (f4 == 0.0f) {
            fArr2[i] = f;
            return;
        }
        if (f4 != f) {
            if (!mDualBandMeasurements) {
                Log.v(TAG, "updateDualBandSupportedInfo", new Object[0]);
                if (i == 1) {
                    Log.v(TAG, "constellationType is GPS", new Object[0]);
                } else if (i == 6) {
                    Log.v(TAG, "constellationType is GALILEO", new Object[0]);
                } else {
                    Log.v(TAG, "constellationType is BEIDOU", new Object[0]);
                }
                Log.v(TAG, "carrierFrequencyHz %f", Float.valueOf(f));
                Log.v(TAG, "mFirstDetectedCarrierFreq[constellationType] %f", Float.valueOf(fArr2[i]));
            }
            mDualBandMeasurements = true;
        }
    }
}
