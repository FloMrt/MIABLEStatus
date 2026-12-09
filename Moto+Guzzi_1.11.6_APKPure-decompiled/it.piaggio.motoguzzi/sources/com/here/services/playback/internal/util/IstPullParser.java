package com.here.services.playback.internal.util;

import android.location.Location;
import android.os.Bundle;
import com.facebook.internal.security.CertificateUtil;
import com.here.odnp.util.Log;
import com.here.odnp.wifi.IWifiManager;
import com.here.posclient.WifiMeasurement;
import com.here.services.playback.internal.PlaybackOptions;
import com.piaggio.bike.data.model.request.CheckDashboardStatusRequest;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Reader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.time.TimeZones;

/* JADX INFO: loaded from: classes4.dex */
public class IstPullParser implements IPullParser {
    private static final float DEF_GNSS_CEP68 = 10.0f;
    private static final String TAG = "services.playback.internal.util.IstPullParser";
    private boolean mEof;
    private final boolean mFastForwardLongBreaks;
    private boolean mGnnsReferenceAdded;
    private BufferedReader mInput;
    private final SimpleDateFormat mSimpleDateFormat;
    private TimeCalculatorBase mTimeCalculator;

    interface IMeasurementParser {
        boolean addGnssReference(String str, List<IPullParser.Measurement> list);

        boolean appendLine(String str, List<IPullParser.Measurement> list);

        IPullParser.Measurement getResult();
    }

    public enum TimeHandlingMode {
        Adjusted,
        Raw
    }

    private static class IstWifiScanResult extends IPullParser.Measurement {
        private final List<WifiMeasurement> mResult;

        IstWifiScanResult(long j, long j2, long j3) {
            super(IPullParser.Measurement.Type.Wifi, j, j2, j3);
            this.mResult = new ArrayList();
        }

        @Override // com.here.services.playback.internal.util.IPullParser.Measurement
        public void dispatch(IPullParser.IListener iListener) {
            if (iListener == null) {
                Log.e(IstPullParser.TAG, "IstWifiScanResult.dispatch: listener is null -> ignored", new Object[0]);
            } else {
                iListener.pushWifi(getTimeStamp(), new IWifiManager.WifiScanResultContainer(getId(), true, this.mResult));
            }
        }

        void addWifiScanResult(WifiMeasurement wifiMeasurement) {
            this.mResult.add(wifiMeasurement);
        }
    }

    static class IstGnssMeasurement extends IPullParser.Measurement {
        private final Location mLocation;

        IstGnssMeasurement(long j, long j2, long j3, double d, double d2, float f) {
            super(IPullParser.Measurement.Type.Gnss, j, j2, j3);
            Location location = new Location(CheckDashboardStatusRequest.GPS);
            this.mLocation = location;
            location.setAccuracy(f);
            location.setLatitude(d);
            location.setLongitude(d2);
            location.setTime(j);
            location.setElapsedRealtimeNanos(TimeUnit.MILLISECONDS.toNanos(j));
            Bundle bundle = new Bundle();
            bundle.putLong("com.here.services.location:measurementId", getId());
            location.setExtras(bundle);
        }

        @Override // com.here.services.playback.internal.util.IPullParser.Measurement
        public void dispatch(IPullParser.IListener iListener) {
            if (iListener == null) {
                Log.e(IstPullParser.TAG, "IstGnssMeasurement.send: listener is null -> ignored", new Object[0]);
            } else {
                iListener.pushGnss(getTimeStamp(), this.mLocation);
            }
        }
    }

    private abstract class MeasurementParserBase implements IMeasurementParser {
        abstract IPullParser.Measurement onGetResult();

        private MeasurementParserBase() {
        }

        @Override // com.here.services.playback.internal.util.IstPullParser.IMeasurementParser
        public boolean addGnssReference(String str, List<IPullParser.Measurement> list) {
            try {
                String[] strArrSplit = str.split(";");
                IstPullParser istPullParser = IstPullParser.this;
                return IstPullParser.this.addGnssMeasurement(list, strArrSplit, istPullParser.getAdjustedTimeSinceBoot(istPullParser.mSimpleDateFormat.parse(strArrSplit[4]).getTime()));
            } catch (ParseException unused) {
                return false;
            }
        }

        @Override // com.here.services.playback.internal.util.IstPullParser.IMeasurementParser
        public IPullParser.Measurement getResult() {
            return onGetResult();
        }
    }

    private class WifiMeasurementParser extends MeasurementParserBase {
        private final IstWifiScanResult mResult;

        WifiMeasurementParser(long j, long j2, long j3) {
            super();
            this.mResult = new IstWifiScanResult(j, j2, j3);
        }

        @Override // com.here.services.playback.internal.util.IstPullParser.IMeasurementParser
        public boolean appendLine(String str, List<IPullParser.Measurement> list) {
            if (!str.startsWith("\t")) {
                return false;
            }
            try {
                IstWifiScanResult istWifiScanResult = this.mResult;
                istWifiScanResult.addWifiScanResult(parseWifiAp(str, istWifiScanResult.getTimeStamp()));
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        @Override // com.here.services.playback.internal.util.IstPullParser.MeasurementParserBase
        public IPullParser.Measurement onGetResult() {
            return this.mResult;
        }

        private WifiMeasurement parseWifiAp(String str, long j) {
            WifiMeasurement wifiMeasurement = new WifiMeasurement();
            String[] strArrSplit = str.split(",");
            if (strArrSplit.length >= 7) {
                wifiMeasurement.bssid = WifiMeasurement.toMac64(IstPullParser.formatBSSID(strArrSplit[0].substring(1)));
                wifiMeasurement.ssid = strArrSplit[2];
                wifiMeasurement.setFrequency(Integer.parseInt(strArrSplit[4]));
                wifiMeasurement.rxLevel = Integer.parseInt(strArrSplit[1]);
                wifiMeasurement.tsf = Long.parseLong(strArrSplit[5]);
                wifiMeasurement.elapsedRealtimeTimeStamp = j;
                wifiMeasurement.timeStamp = j / 1000;
                return wifiMeasurement;
            }
            Log.e(IstPullParser.TAG, "ParseWifiAp: Invalid Wi-Fi MAC format: '%s'", str);
            wifiMeasurement.bssid = WifiMeasurement.toMac64("00:00:00:00:00:00");
            return wifiMeasurement;
        }
    }

    IstPullParser(Reader reader) {
        this.mTimeCalculator = new TimeCalculatorBase() { // from class: com.here.services.playback.internal.util.IstPullParser.1
            @Override // com.here.services.playback.internal.util.TimeCalculatorBase
            public void doFastForwardAdjustments(long j) {
            }

            @Override // com.here.services.playback.internal.util.TimeCalculatorBase
            public long getAdjustedCurrentTimeMillis(long j) {
                return j;
            }

            @Override // com.here.services.playback.internal.util.TimeCalculatorBase
            public long getAdjustedTimeSinceBoot(long j) {
                return j;
            }
        };
        this.mFastForwardLongBreaks = false;
        this.mEof = false;
        this.mInput = new BufferedReader(reader);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS", Locale.US);
        this.mSimpleDateFormat = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(TimeZones.GMT_ID));
    }

    IstPullParser(PlaybackOptions playbackOptions) {
        this.mFastForwardLongBreaks = playbackOptions.getFastForwardLongBreaks();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS", Locale.US);
        this.mSimpleDateFormat = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(TimeZones.GMT_ID));
    }

    @Override // com.here.services.playback.internal.util.IPullParser
    public List<IPullParser.Measurement> pullNextMeasurements() {
        ArrayList arrayList = new ArrayList();
        IMeasurementParser iMeasurementParserCreateMeasurementGenerator = null;
        while (true) {
            try {
                this.mInput.mark(1024);
                String line = this.mInput.readLine();
                if (line == null) {
                    throw new IOException("end of file");
                }
                if (!line.startsWith("MAP_CALIBRATION") && !line.startsWith("EXTENSION_")) {
                    if (iMeasurementParserCreateMeasurementGenerator == null) {
                        iMeasurementParserCreateMeasurementGenerator = createMeasurementGenerator(line, arrayList);
                        if (iMeasurementParserCreateMeasurementGenerator != null && !this.mGnnsReferenceAdded) {
                            this.mGnnsReferenceAdded = iMeasurementParserCreateMeasurementGenerator.addGnssReference(line, arrayList);
                        }
                    } else if (!iMeasurementParserCreateMeasurementGenerator.appendLine(line, arrayList)) {
                        arrayList.add(iMeasurementParserCreateMeasurementGenerator.getResult());
                        this.mInput.reset();
                        return arrayList;
                    }
                }
            } catch (IOException unused) {
                this.mEof = true;
                if (iMeasurementParserCreateMeasurementGenerator != null) {
                    arrayList.add(iMeasurementParserCreateMeasurementGenerator.getResult());
                }
                return arrayList;
            }
        }
    }

    @Override // com.here.services.playback.internal.util.IPullParser
    public boolean isEof() {
        return this.mEof;
    }

    @Override // com.here.services.playback.internal.util.IPullParser
    public void setInput(Reader reader) throws Exception {
        this.mGnnsReferenceAdded = false;
        this.mEof = false;
        this.mTimeCalculator = null;
        this.mInput = new BufferedReader(reader);
    }

    IMeasurementParser createMeasurementGenerator(String str, List<IPullParser.Measurement> list) {
        try {
            String[] strArrSplit = str.split(";");
            long j = Long.parseLong(strArrSplit[0]);
            long time = this.mSimpleDateFormat.parse(strArrSplit[4]).getTime();
            if (this.mFastForwardLongBreaks) {
                doFastForwardAdjustments(time);
            }
            return new WifiMeasurementParser(time, getAdjustedTimeSinceBoot(time), j);
        } catch (Exception e) {
            Log.e(TAG, "createMeasurementGenerator: line: '%s', error: '%s'", str, Log.getStackTraceString(e));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean addGnssMeasurement(List<IPullParser.Measurement> list, String[] strArr, long j) {
        try {
            long j2 = Long.parseLong(strArr[0]);
            String[] strArrSplit = strArr[2].split(",");
            if (strArrSplit.length != 0 && strArrSplit[0].length() != 0) {
                list.add(new IstGnssMeasurement(j, j, j2, Double.parseDouble(strArrSplit[0]), Double.parseDouble(strArrSplit[1]), 10.0f));
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getAdjustedTimeSinceBoot(long j) {
        if (this.mTimeCalculator == null) {
            this.mTimeCalculator = new TimeCalculator(j);
        }
        return this.mTimeCalculator.getAdjustedTimeSinceBoot(j);
    }

    private long getAdjustedCurrentTimeMillis(long j) {
        if (this.mTimeCalculator == null) {
            this.mTimeCalculator = new TimeCalculator(j);
        }
        return this.mTimeCalculator.getAdjustedCurrentTimeMillis(j);
    }

    private void doFastForwardAdjustments(long j) {
        TimeCalculatorBase timeCalculatorBase = this.mTimeCalculator;
        if (timeCalculatorBase != null) {
            timeCalculatorBase.doFastForwardAdjustments(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String formatBSSID(String str) {
        if (str.indexOf(58) != -1) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        sb.append(str.substring(0, 2));
        int i2 = 0;
        while (i < 5) {
            int i3 = i2 + 2;
            sb.append(CertificateUtil.DELIMITER);
            sb.append(str.substring(i3, i2 + 4));
            i++;
            i2 = i3;
        }
        return sb.toString();
    }

    private static byte[] convertStringToBytes(String str) {
        int i = 0;
        if (str == null || str.isEmpty() || (str.length() & 1) == 1) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length() / 2);
        while (i < str.length()) {
            int i2 = i + 2;
            byteArrayOutputStream.write((byte) Integer.valueOf(str.substring(i, i2), 16).intValue());
            i = i2;
        }
        return byteArrayOutputStream.toByteArray();
    }
}
