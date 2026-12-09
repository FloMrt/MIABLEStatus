package com.here.services.playback.internal.util;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Pair;
import com.here.odnp.cell.ICellManager;
import com.here.odnp.gnss.IGnssManager;
import com.here.odnp.posclient.util.DebugLocationExtras;
import com.here.odnp.util.Log;
import com.here.odnp.util.SafeHandler;
import com.here.odnp.util.TimeManager;
import com.here.odnp.wifi.IWifiManager;
import com.here.posclient.CellMeasurement;
import com.here.posclient.WifiMeasurement;
import com.here.services.playback.internal.PlaybackOptions;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes4.dex */
public class PlaybackReader implements IPullParser.IListener {
    private static final String GL3_TYPE_VALUE_LAC = "lac";
    private static final String GL3_TYPE_VALUE_TAC = "tac";
    private static final String KEY_GL1 = "GL1";
    private static final String KEY_GL2 = "GL2";
    private static final String KEY_GL3 = "GL3";
    private static final String KEY_GL3_TYPE = "GL3TYPE";
    private static final String KEY_GL4 = "GL4";
    private static final String KEY_RAN_TYPE = "rantype";
    private static final String PLAYBACK_CELL_LOCATION_AVAILABLE_ACTION = "com.here.odnp.util.tst.PLAYBACK_CELL_LOCATION";
    private static final String TAG = "services.playback.internal.util.PlaybackReader";
    private volatile boolean mClosed;
    private final Context mContext;
    private SafeHandler mHandler;
    private HandlerThread mHandlerThread;
    private volatile CellMeasurement mLastCellScanResult;
    private volatile IWifiManager.WifiScanResultContainer mLastWifiScanResult;
    private final IListener mListener;
    private final IModeProcessor mModeProcessor;
    private final IPullParser mParser;
    private final File mPlaybackFile;
    private boolean mRepeat;
    private volatile boolean mStarted;
    private final Random mRandom = new Random();
    private final Set<IWifiManager.IWifiListener> mWifiListeners = new HashSet();
    private final Set<ICellManager.ICellListener> mCellListeners = new HashSet();
    private final Set<IGnssManager.IGnnsListener> mGnssListeners = new HashSet();
    private final Set<MeasurementPushTask> mScheduledMeasurements = new HashSet();

    public interface IListener {
        void onPlaybackFinished();
    }

    private interface IModeProcessor extends IPullParser.IListener {
        void cancelCellScan();

        void cancelWifiScan();

        boolean isClosed();

        void start();

        boolean startCellScan();

        boolean startWifiScan();

        void stop();
    }

    void onFileNotFound() {
    }

    abstract class AbstractModeProcessor implements IModeProcessor {
        abstract void onMeasurementPushed(IPullParser.Measurement.Type type);

        abstract void onStart();

        abstract void onStop();

        AbstractModeProcessor() {
        }

        @Override // com.here.services.playback.internal.util.PlaybackReader.IModeProcessor
        public void start() {
            Log.v(PlaybackReader.TAG, "AbstractModeProcessor.start", new Object[0]);
            PlaybackReader.this.mStarted = true;
            PlaybackReader.this.mClosed = false;
            PlaybackReader.this.mScheduledMeasurements.clear();
            PlaybackReader.this.mHandler.removeCallbacks();
            PlaybackReader.this.mHandler.post(new Runnable() { // from class: com.here.services.playback.internal.util.PlaybackReader.AbstractModeProcessor.1
                @Override // java.lang.Runnable
                public void run() {
                    AbstractModeProcessor.this.onStart();
                }
            });
        }

        @Override // com.here.services.playback.internal.util.PlaybackReader.IModeProcessor
        public void stop() {
            PlaybackReader.this.mStarted = false;
            PlaybackReader.this.mClosed = true;
            onStop();
            PlaybackReader.this.mHandler.removeCallbacks();
            PlaybackReader.this.mScheduledMeasurements.clear();
        }

        @Override // com.here.services.playback.internal.util.IPullParser.IListener
        public void pushCell(long j, CellMeasurement cellMeasurement) {
            Log.v(PlaybackReader.TAG, "AbstractModeProcessor: pushCell", new Object[0]);
            pushCellMeasurement(cellMeasurement, 0L);
            onMeasurementPushed(IPullParser.Measurement.Type.Cell);
        }

        @Override // com.here.services.playback.internal.util.IPullParser.IListener
        public void pushGnss(long j, Location location) {
            Log.v(PlaybackReader.TAG, "AbstractModeProcessor: pushGnss", new Object[0]);
            Iterator it2 = new ArrayList(PlaybackReader.this.mGnssListeners).iterator();
            while (it2.hasNext()) {
                ((IGnssManager.IGnnsListener) it2.next()).onGnssLocationChanged(location, true);
            }
            onMeasurementPushed(IPullParser.Measurement.Type.Gnss);
        }

        @Override // com.here.services.playback.internal.util.IPullParser.IListener
        public void pushWifi(long j, IWifiManager.WifiScanResultContainer wifiScanResultContainer) {
            pushWifiScanResults(wifiScanResultContainer, 0L);
            onMeasurementPushed(IPullParser.Measurement.Type.Wifi);
        }

        void pushCellMeasurement(CellMeasurement cellMeasurement, long j) {
            if (cellMeasurement == null) {
                return;
            }
            try {
                Log.v(PlaybackReader.TAG, "pushCellMeasurement: cellMeasurement: %s", cellMeasurement);
                cellMeasurement.timeStamp = PlaybackReader.this.getRandomTimeStamp(j) / 1000;
                Iterator it2 = PlaybackReader.this.mCellListeners.iterator();
                while (it2.hasNext()) {
                    ((ICellManager.ICellListener) it2.next()).onCellMeasurementChanged(cellMeasurement);
                }
                PlaybackReader.this.mLastCellScanResult = cellMeasurement;
                PlaybackReader.this.mContext.sendBroadcast(PlaybackReader.this.createCellLocationIntent(cellMeasurement));
            } catch (Throwable th) {
                PlaybackReader.this.mLastCellScanResult = cellMeasurement;
                PlaybackReader.this.mContext.sendBroadcast(PlaybackReader.this.createCellLocationIntent(cellMeasurement));
                throw th;
            }
        }

        void pushWifiScanResults(IWifiManager.WifiScanResultContainer wifiScanResultContainer, long j) {
            if (wifiScanResultContainer == null) {
                return;
            }
            try {
                for (WifiMeasurement wifiMeasurement : wifiScanResultContainer.scanResultList) {
                    if (wifiMeasurement.tsf == Long.MIN_VALUE) {
                        wifiMeasurement.tsf = PlaybackReader.this.getRandomTimeStamp(j);
                    }
                }
                Iterator it2 = PlaybackReader.this.mWifiListeners.iterator();
                while (it2.hasNext()) {
                    ((IWifiManager.IWifiListener) it2.next()).onScanResultsAvailable(wifiScanResultContainer, false);
                }
            } finally {
                PlaybackReader.this.mLastWifiScanResult = wifiScanResultContainer;
                DebugLocationExtras.sendWifiScanResultDebugInfo(PlaybackReader.this.mContext, wifiScanResultContainer.scanResultList);
            }
        }

        void pushEmptyWifiScanResults() {
            IWifiManager.WifiScanResultContainer wifiScanResultContainer = new IWifiManager.WifiScanResultContainer(0L, true, new ArrayList());
            try {
                Log.v(PlaybackReader.TAG, "pushEmptyWifiScanResults", new Object[0]);
                Iterator it2 = PlaybackReader.this.mWifiListeners.iterator();
                while (it2.hasNext()) {
                    ((IWifiManager.IWifiListener) it2.next()).onScanResultsAvailable(wifiScanResultContainer, false);
                }
                DebugLocationExtras.sendWifiScanResultDebugInfo(PlaybackReader.this.mContext, wifiScanResultContainer.scanResultList);
            } catch (Throwable th) {
                DebugLocationExtras.sendWifiScanResultDebugInfo(PlaybackReader.this.mContext, wifiScanResultContainer.scanResultList);
                throw th;
            }
        }

        boolean pushPreviousOrEmptyWifiScanResults() {
            Log.v(PlaybackReader.TAG, "pushPreviousWifiScanResults", new Object[0]);
            if (PlaybackReader.this.mLastWifiScanResult != null) {
                pushWifiScanResults(PlaybackReader.this.mLastWifiScanResult, 0L);
                return true;
            }
            if (isClosed()) {
                return false;
            }
            pushEmptyWifiScanResults();
            return true;
        }

        boolean pushPreviousCellMeasurement() {
            if (PlaybackReader.this.mLastCellScanResult != null) {
                pushCellMeasurement(PlaybackReader.this.mLastCellScanResult, 0L);
                return true;
            }
            PlaybackReader.this.pushCellScanError();
            return false;
        }

        @Override // com.here.services.playback.internal.util.PlaybackReader.IModeProcessor
        public boolean isClosed() {
            return PlaybackReader.this.mClosed;
        }

        protected boolean isStarted() {
            return PlaybackReader.this.mStarted;
        }

        protected boolean isClosedOrNotStarted() {
            return isClosed() || !isStarted();
        }
    }

    class SchedulingModeProcessor extends AbstractModeProcessor {
        @Override // com.here.services.playback.internal.util.PlaybackReader.IModeProcessor
        public void cancelCellScan() {
        }

        @Override // com.here.services.playback.internal.util.PlaybackReader.IModeProcessor
        public void cancelWifiScan() {
        }

        @Override // com.here.services.playback.internal.util.PlaybackReader.AbstractModeProcessor
        void onStop() {
        }

        SchedulingModeProcessor() {
            super();
        }

        @Override // com.here.services.playback.internal.util.PlaybackReader.IModeProcessor
        public boolean startWifiScan() {
            if (PlaybackReader.this.mScheduledMeasurements.isEmpty()) {
                scheduleNextMeasurements();
            }
            boolean zScheduledMeasurementsContains = PlaybackReader.this.scheduledMeasurementsContains(IPullParser.Measurement.Type.Wifi);
            Log.i(PlaybackReader.TAG, "startWifiScan: %s", Boolean.valueOf(zScheduledMeasurementsContains));
            return zScheduledMeasurementsContains;
        }

        @Override // com.here.services.playback.internal.util.PlaybackReader.IModeProcessor
        public boolean startCellScan() {
            if (PlaybackReader.this.mScheduledMeasurements.isEmpty()) {
                scheduleNextMeasurements();
            }
            boolean zScheduledMeasurementsContains = PlaybackReader.this.scheduledMeasurementsContains(IPullParser.Measurement.Type.Cell);
            Log.i(PlaybackReader.TAG, "startCellScan: %s", Boolean.valueOf(zScheduledMeasurementsContains));
            return zScheduledMeasurementsContains;
        }

        @Override // com.here.services.playback.internal.util.PlaybackReader.AbstractModeProcessor
        void onStart() {
            scheduleNextMeasurements();
        }

        @Override // com.here.services.playback.internal.util.PlaybackReader.AbstractModeProcessor
        void onMeasurementPushed(IPullParser.Measurement.Type type) {
            scheduleNextMeasurements();
        }

        private boolean scheduleNextMeasurements() {
            Log.v(PlaybackReader.TAG, "scheduleNextMeasurements", new Object[0]);
            if (!isClosedOrNotStarted()) {
                if (!PlaybackReader.this.mParser.isEof()) {
                    for (IPullParser.Measurement measurement : PlaybackReader.this.mParser.pullNextMeasurements()) {
                        if (!PlaybackReader.this.mHandler.postDelayed(PlaybackReader.this.new MeasurementPushTask(measurement), TimeCalculatorBase.timeSinceBootDiff(measurement.getDueAt()))) {
                            Log.w(PlaybackReader.TAG, "scheduleNextMeasurements: postAtTime failed", new Object[0]);
                            return false;
                        }
                    }
                    return true;
                }
                if (!PlaybackReader.this.onEof()) {
                    Log.e(PlaybackReader.TAG, "scheduleNextMeasurements: error in onEof", new Object[0]);
                    PlaybackReader.this.close();
                }
                return false;
            }
            Log.w(PlaybackReader.TAG, "scheduleNextMeasurements: error: closed or not started", new Object[0]);
            return false;
        }
    }

    class ImmediateModeProcessor extends AbstractModeProcessor {
        private final List<IPullParser.Measurement> mPendingMeasurements;

        @Override // com.here.services.playback.internal.util.PlaybackReader.AbstractModeProcessor
        void onStop() {
        }

        ImmediateModeProcessor() {
            super();
            this.mPendingMeasurements = new ArrayList();
        }

        @Override // com.here.services.playback.internal.util.PlaybackReader.IModeProcessor
        public boolean startWifiScan() {
            Log.v(PlaybackReader.TAG, "imp:startWifiScan", new Object[0]);
            if (isClosedOrNotStarted()) {
                return false;
            }
            if (this.mPendingMeasurements.isEmpty()) {
                fetchNextMeasurements();
            }
            if (this.mPendingMeasurements.isEmpty() || this.mPendingMeasurements.get(0).getType() != IPullParser.Measurement.Type.Wifi) {
                Log.v(PlaybackReader.TAG, "startWifiScan: pending measurements empty or not Wi-Fi", new Object[0]);
                return pushPreviousOrEmptyWifiScanResults();
            }
            return scheduleMeasurement(this.mPendingMeasurements.remove(0), 500L);
        }

        @Override // com.here.services.playback.internal.util.PlaybackReader.IModeProcessor
        public void cancelWifiScan() {
            Log.v(PlaybackReader.TAG, "imp:cancelWifiScan", new Object[0]);
        }

        @Override // com.here.services.playback.internal.util.PlaybackReader.IModeProcessor
        public boolean startCellScan() {
            Log.v(PlaybackReader.TAG, "imp:startCellScan", new Object[0]);
            if (this.mPendingMeasurements.isEmpty() || this.mPendingMeasurements.get(0).getType() != IPullParser.Measurement.Type.Cell) {
                return pushPreviousCellMeasurement();
            }
            return scheduleMeasurement(this.mPendingMeasurements.remove(0), 500L);
        }

        @Override // com.here.services.playback.internal.util.PlaybackReader.IModeProcessor
        public void cancelCellScan() {
            Log.v(PlaybackReader.TAG, "imp:cancelCellScan", new Object[0]);
        }

        @Override // com.here.services.playback.internal.util.PlaybackReader.AbstractModeProcessor
        void onStart() {
            Log.v(PlaybackReader.TAG, "imp:onStart", new Object[0]);
            fetchNextMeasurements();
        }

        @Override // com.here.services.playback.internal.util.PlaybackReader.AbstractModeProcessor
        void onMeasurementPushed(IPullParser.Measurement.Type type) {
            Log.v(PlaybackReader.TAG, "imp:onMeasurementPushed", new Object[0]);
            if (type != IPullParser.Measurement.Type.Gnss && this.mPendingMeasurements.isEmpty()) {
                fetchNextMeasurements();
            }
        }

        private void fetchNextMeasurements() {
            Log.v(PlaybackReader.TAG, "imp:fetchNextMeasurements", new Object[0]);
            if (!isClosedOrNotStarted()) {
                if (!PlaybackReader.this.mParser.isEof()) {
                    this.mPendingMeasurements.addAll(PlaybackReader.this.mParser.pullNextMeasurements());
                    ArrayList arrayList = new ArrayList();
                    Iterator<IPullParser.Measurement> it2 = this.mPendingMeasurements.iterator();
                    while (it2.hasNext()) {
                        IPullParser.Measurement next = it2.next();
                        if (next == null) {
                            it2.remove();
                        } else if (AnonymousClass13.$SwitchMap$com$here$services$playback$internal$util$IPullParser$Measurement$Type[next.getType().ordinal()] == 1) {
                            it2.remove();
                            arrayList.add(next);
                        }
                    }
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        ((IPullParser.Measurement) it3.next()).dispatch(this);
                    }
                    return;
                }
                if (PlaybackReader.this.onEof()) {
                    return;
                }
                Log.e(PlaybackReader.TAG, "imp:fetchNextMeasurements: error in onEof", new Object[0]);
                PlaybackReader.this.close();
                return;
            }
            Log.v(PlaybackReader.TAG, "imp:fetchNextMeasurements: closed or not started", new Object[0]);
        }

        private boolean scheduleMeasurement(IPullParser.Measurement measurement, long j) {
            return PlaybackReader.this.mHandler.postAtTime(PlaybackReader.this.new MeasurementPushTask(measurement), j + SystemClock.uptimeMillis());
        }
    }

    class MeasurementPushTask implements Runnable {
        final IPullParser.Measurement mMeasurement;

        MeasurementPushTask(IPullParser.Measurement measurement) {
            Math.max(0L, measurement.getDueAt() - TimeManager.timeSinceBoot());
            this.mMeasurement = measurement;
            PlaybackReader.this.mScheduledMeasurements.add(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            PlaybackReader.this.mScheduledMeasurements.remove(this);
            this.mMeasurement.dispatch(PlaybackReader.this);
        }

        public boolean isDueBefore(long j) {
            return this.mMeasurement.getDueAt() < j;
        }

        public boolean isWifiMeasurement() {
            return this.mMeasurement.getType() == IPullParser.Measurement.Type.Wifi;
        }

        public boolean isCellMeasurement() {
            return this.mMeasurement.getType() == IPullParser.Measurement.Type.Cell;
        }
    }

    private PlaybackReader(Context context, PlaybackOptions playbackOptions, IListener iListener) throws XmlPullParserException, IOException {
        if (iListener == null) {
            throw new IllegalArgumentException("listener is null");
        }
        if (playbackOptions.getPlaybackFile() == null) {
            throw new IllegalArgumentException("file is null");
        }
        HandlerThread handlerThread = new HandlerThread("PlaybackReader@" + hashCode());
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        this.mHandler = new SafeHandler(this.mHandlerThread.getLooper());
        this.mContext = context;
        this.mListener = iListener;
        File playbackFile = playbackOptions.getPlaybackFile();
        this.mPlaybackFile = playbackFile;
        this.mRepeat = playbackOptions.getRepeat();
        if (playbackFile.getName().toLowerCase(Locale.US).endsWith(".ist")) {
            this.mParser = new IstPullParser(playbackOptions);
        } else {
            this.mParser = new LtaPullParser(playbackOptions);
        }
        initializeParser();
        if (AnonymousClass13.$SwitchMap$com$here$services$playback$internal$PlaybackOptions$Mode[playbackOptions.getMode().ordinal()] == 1) {
            Log.v(TAG, "using: ImmediateModeProcessor", new Object[0]);
            this.mModeProcessor = new ImmediateModeProcessor();
        } else {
            Log.v(TAG, "using: SchedulingModeProcessor", new Object[0]);
            this.mModeProcessor = new SchedulingModeProcessor();
        }
    }

    /* JADX INFO: renamed from: com.here.services.playback.internal.util.PlaybackReader$13, reason: invalid class name */
    static /* synthetic */ class AnonymousClass13 {
        static final /* synthetic */ int[] $SwitchMap$com$here$services$playback$internal$PlaybackOptions$Mode;
        static final /* synthetic */ int[] $SwitchMap$com$here$services$playback$internal$util$IPullParser$Measurement$Type;

        static {
            int[] iArr = new int[PlaybackOptions.Mode.values().length];
            $SwitchMap$com$here$services$playback$internal$PlaybackOptions$Mode = iArr;
            try {
                iArr[PlaybackOptions.Mode.Immediate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            int[] iArr2 = new int[IPullParser.Measurement.Type.values().length];
            $SwitchMap$com$here$services$playback$internal$util$IPullParser$Measurement$Type = iArr2;
            try {
                iArr2[IPullParser.Measurement.Type.Gnss.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$here$services$playback$internal$util$IPullParser$Measurement$Type[IPullParser.Measurement.Type.Wifi.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$here$services$playback$internal$util$IPullParser$Measurement$Type[IPullParser.Measurement.Type.Cell.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static PlaybackReader open(Context context, PlaybackOptions playbackOptions, IListener iListener) {
        try {
            return new PlaybackReader(context, playbackOptions, iListener);
        } catch (FileNotFoundException | IOException | XmlPullParserException unused) {
            return null;
        }
    }

    public String getPlaybackFileName() {
        return this.mPlaybackFile.getAbsolutePath();
    }

    public boolean start() {
        this.mModeProcessor.start();
        return true;
    }

    private void initializeParser() throws XmlPullParserException, FileNotFoundException {
        try {
            this.mParser.setInput(new InputStreamReader(new FileInputStream(this.mPlaybackFile), Charset.defaultCharset()));
        } catch (FileNotFoundException e) {
            onFileNotFound();
            throw e;
        } catch (XmlPullParserException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    boolean onEof() {
        if (this.mRepeat) {
            Log.v(TAG, "onEof: mRepeat == true => restarting playback", new Object[0]);
            try {
                initializeParser();
                return start();
            } catch (Exception unused) {
                return false;
            }
        }
        Log.v(TAG, "onEof: mRepeat == false => finished playback", new Object[0]);
        return this.mHandler.post(new Runnable() { // from class: com.here.services.playback.internal.util.PlaybackReader.1
            @Override // java.lang.Runnable
            public void run() {
                PlaybackReader.this.mListener.onPlaybackFinished();
            }
        }, false);
    }

    long getRandomTimeStamp(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return j == 0 ? jCurrentTimeMillis : jCurrentTimeMillis - (this.mRandom.nextLong() % j);
    }

    public void addWifiListener(final IWifiManager.IWifiListener iWifiListener) {
        this.mHandler.post(new Runnable() { // from class: com.here.services.playback.internal.util.PlaybackReader.2
            @Override // java.lang.Runnable
            public void run() {
                PlaybackReader.this.mWifiListeners.add(iWifiListener);
            }
        });
    }

    public void removeWifiListener(final IWifiManager.IWifiListener iWifiListener) {
        this.mHandler.post(new Runnable() { // from class: com.here.services.playback.internal.util.PlaybackReader.3
            @Override // java.lang.Runnable
            public void run() {
                PlaybackReader.this.mWifiListeners.remove(iWifiListener);
                PlaybackReader.this.closeIfNoListeners();
            }
        });
    }

    public boolean startWifiScan() {
        Log.v(TAG, "startWifiScan", new Object[0]);
        return this.mHandler.post(new Runnable() { // from class: com.here.services.playback.internal.util.PlaybackReader.4
            @Override // java.lang.Runnable
            public void run() {
                if (PlaybackReader.this.mModeProcessor.startWifiScan()) {
                    return;
                }
                PlaybackReader.this.pushWifiScanError();
            }
        });
    }

    public void cancelWifiScan() {
        Log.v(TAG, "cancelWifiScan", new Object[0]);
        this.mHandler.post(new Runnable() { // from class: com.here.services.playback.internal.util.PlaybackReader.5
            @Override // java.lang.Runnable
            public void run() {
                PlaybackReader.this.mModeProcessor.cancelWifiScan();
            }
        });
    }

    public boolean startGnss() {
        Log.v(TAG, "startGnss (does not do anything currently)", new Object[0]);
        return true;
    }

    public void stopGnss() {
        Log.v(TAG, "stopGnss (does not do anything currently)", new Object[0]);
    }

    public Pair<Long, List<WifiMeasurement>> getLastWifiScanResult() {
        long j;
        ArrayList arrayList;
        if (this.mLastWifiScanResult == null) {
            arrayList = new ArrayList();
            j = 0;
        } else {
            j = this.mLastWifiScanResult.measurementId;
            arrayList = new ArrayList(this.mLastWifiScanResult.scanResultList);
        }
        return new Pair<>(Long.valueOf(j), arrayList);
    }

    public void addCellListener(final ICellManager.ICellListener iCellListener) {
        this.mHandler.post(new Runnable() { // from class: com.here.services.playback.internal.util.PlaybackReader.6
            @Override // java.lang.Runnable
            public void run() {
                PlaybackReader.this.mCellListeners.add(iCellListener);
            }
        });
    }

    public void removeCellListener(final ICellManager.ICellListener iCellListener) {
        this.mHandler.post(new Runnable() { // from class: com.here.services.playback.internal.util.PlaybackReader.7
            @Override // java.lang.Runnable
            public void run() {
                PlaybackReader.this.mCellListeners.remove(iCellListener);
                PlaybackReader.this.closeIfNoListeners();
            }
        });
    }

    public void addGnssListener(final IGnssManager.IGnnsListener iGnnsListener) {
        this.mHandler.post(new Runnable() { // from class: com.here.services.playback.internal.util.PlaybackReader.8
            @Override // java.lang.Runnable
            public void run() {
                PlaybackReader.this.mGnssListeners.add(iGnnsListener);
            }
        });
    }

    public void removeGnssListener(final IGnssManager.IGnnsListener iGnnsListener) {
        this.mHandler.post(new Runnable() { // from class: com.here.services.playback.internal.util.PlaybackReader.9
            @Override // java.lang.Runnable
            public void run() {
                PlaybackReader.this.mGnssListeners.remove(iGnnsListener);
                PlaybackReader.this.closeIfNoListeners();
            }
        });
    }

    public boolean startCellScan() {
        Log.v(TAG, "startCellScan", new Object[0]);
        return this.mHandler.post(new Runnable() { // from class: com.here.services.playback.internal.util.PlaybackReader.10
            @Override // java.lang.Runnable
            public void run() {
                if (PlaybackReader.this.mModeProcessor.startCellScan()) {
                    return;
                }
                PlaybackReader.this.pushCellScanError();
            }
        });
    }

    void pushCellScanError() {
        Log.v(TAG, "pushCellScanError", new Object[0]);
        Iterator<ICellManager.ICellListener> it2 = this.mCellListeners.iterator();
        while (it2.hasNext()) {
            it2.next().onCellScanFailed();
        }
    }

    void pushWifiScanError() {
        Log.v(TAG, "pushWifiScanError", new Object[0]);
        Iterator<IWifiManager.IWifiListener> it2 = this.mWifiListeners.iterator();
        while (it2.hasNext()) {
            it2.next().onWifiScanFailed();
        }
    }

    public void cancelCellScan() {
        Log.v(TAG, "cancelCellScan", new Object[0]);
        this.mHandler.post(new Runnable() { // from class: com.here.services.playback.internal.util.PlaybackReader.11
            @Override // java.lang.Runnable
            public void run() {
                PlaybackReader.this.mModeProcessor.cancelCellScan();
            }
        });
    }

    public void close() {
        if (!this.mStarted) {
            Log.v(TAG, "close: not started -> ignored", new Object[0]);
            return;
        }
        Log.v(TAG, "close", new Object[0]);
        final ConditionVariable conditionVariable = new ConditionVariable();
        if (this.mHandler.post(new Runnable() { // from class: com.here.services.playback.internal.util.PlaybackReader.12
            @Override // java.lang.Runnable
            public void run() {
                PlaybackReader.this.mModeProcessor.stop();
                conditionVariable.open();
            }
        })) {
            conditionVariable.block();
        }
        this.mHandlerThread.quit();
        this.mHandlerThread = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Intent createCellLocationIntent(CellMeasurement cellMeasurement) {
        Intent intent = new Intent(PLAYBACK_CELL_LOCATION_AVAILABLE_ACTION);
        if (cellMeasurement == null) {
            return intent;
        }
        Bundle bundle = new Bundle();
        bundle.putString(KEY_RAN_TYPE, cellMeasurement.type.name().toLowerCase(Locale.US));
        bundle.putInt(KEY_GL1, cellMeasurement.gciL1Value);
        bundle.putInt(KEY_GL2, cellMeasurement.gciL2Value);
        if (cellMeasurement.hasGciL3Value) {
            bundle.putInt(KEY_GL3, cellMeasurement.gciL3Value);
            if (cellMeasurement.type == CellMeasurement.RANType.EUTRA) {
                bundle.putString(KEY_GL3_TYPE, GL3_TYPE_VALUE_TAC);
            } else {
                bundle.putString(KEY_GL3_TYPE, GL3_TYPE_VALUE_LAC);
            }
        }
        if (cellMeasurement.hasGciL4Value) {
            bundle.putInt(KEY_GL4, cellMeasurement.gciL4Value);
        }
        intent.putExtras(bundle);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeIfNoListeners() {
        if (this.mGnssListeners.isEmpty() && this.mCellListeners.isEmpty() && this.mWifiListeners.isEmpty()) {
            Log.v(TAG, "closeIfNoListeners: no listeners left -> closing", new Object[0]);
            close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean scheduledMeasurementsContains(IPullParser.Measurement.Type type) {
        if (this.mScheduledMeasurements.isEmpty()) {
            return false;
        }
        for (MeasurementPushTask measurementPushTask : this.mScheduledMeasurements) {
            int i = AnonymousClass13.$SwitchMap$com$here$services$playback$internal$util$IPullParser$Measurement$Type[type.ordinal()];
            if (i == 2) {
                if (measurementPushTask.isWifiMeasurement()) {
                    return true;
                }
            } else if (i == 3 && measurementPushTask.isCellMeasurement()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.here.services.playback.internal.util.IPullParser.IListener
    public void pushCell(long j, CellMeasurement cellMeasurement) {
        Log.v(TAG, "pushCell", new Object[0]);
        this.mModeProcessor.pushCell(j, cellMeasurement);
    }

    @Override // com.here.services.playback.internal.util.IPullParser.IListener
    public void pushGnss(long j, Location location) {
        Log.v(TAG, "pushGnss", new Object[0]);
        this.mModeProcessor.pushGnss(j, location);
    }

    @Override // com.here.services.playback.internal.util.IPullParser.IListener
    public void pushWifi(long j, IWifiManager.WifiScanResultContainer wifiScanResultContainer) {
        Log.v(TAG, "pushWifi", new Object[0]);
        this.mModeProcessor.pushWifi(j, wifiScanResultContainer);
    }
}
