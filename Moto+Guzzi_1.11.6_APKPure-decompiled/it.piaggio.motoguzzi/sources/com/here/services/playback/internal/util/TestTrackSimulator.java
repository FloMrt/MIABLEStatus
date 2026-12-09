package com.here.services.playback.internal.util;

import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.here.odnp.posclient.IPosClientManager;
import com.here.odnp.posclient.simulation.ISimulationSession;
import com.here.odnp.util.Log;
import com.here.odnp.util.ObjectHolder;
import com.here.odnp.wifi.IWifiManager;
import com.here.posclient.CellMeasurement;
import com.here.posclient.PositionEstimate;
import com.here.posclient.Status;
import com.here.posclient.StatusCallback;
import com.here.posclient.UpdateOptions;
import com.here.services.playback.TestTrackSimulationApi;
import com.here.services.playback.internal.PlaybackOptions;
import com.here.services.playback.internal.wifi.SimulatedWlanMeasurement;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class TestTrackSimulator {
    private static final int MAX_MEAS_PER_IPC = 50;
    private static final int MEAS_PER_PASS = 50;
    private static final String TAG = "services.playback.internal.util.TestTrackSimulator";
    TestTrackSimulationApi.Options.FileFormat mFormat;
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final Listener mListener;
    private final IPosClientManager mManager;
    private TestTrackSimulationApi.Options.PositioningOptions[] mOptions;
    private Runnable mParserTask;
    private ProgressReader mReader;
    private ISimulationSession mSession;
    private final UpdateOptions mUpdateOptions;

    public interface Listener {
        void onError(Status status);

        void onParsingCompleted();

        void onParsingProgress(int i);

        void onSimulationCompleted(List<Location> list, boolean z);

        void onSimulationProgress(int i);

        void onStarted();
    }

    private static class ProgressReader extends InputStreamReader {
        final FileChannel mChannel;

        ProgressReader(FileInputStream fileInputStream) {
            super(fileInputStream, Charset.forName("UTF-8"));
            this.mChannel = fileInputStream.getChannel();
        }

        public int getProgress() {
            try {
                return (int) ((this.mChannel.position() * 100) / this.mChannel.size());
            } catch (IOException unused) {
                return -1;
            }
        }
    }

    public static class SimulationException extends Exception {
        SimulationException(String str) {
            super(str);
        }
    }

    private TestTrackSimulator(IPosClientManager iPosClientManager, Listener listener, Bundle bundle) throws SimulationException {
        if (iPosClientManager == null) {
            throw new SimulationException("manager is null");
        }
        this.mManager = iPosClientManager;
        if (listener == null) {
            throw new SimulationException("listener is null");
        }
        this.mListener = listener;
        TestTrackSimulationApi.Options.FileFormat fileFormat = TestTrackSimulationApi.Options.getFileFormat(bundle);
        this.mFormat = fileFormat;
        if (fileFormat == null) {
            throw new SimulationException("no file format");
        }
        UpdateOptions updateOptions = TestTrackSimulationApi.Options.getUpdateOptions(bundle);
        this.mUpdateOptions = updateOptions;
        if (updateOptions == null) {
            throw new SimulationException("no update options");
        }
        TestTrackSimulationApi.Options.PositioningOptions[] positioningOptions = TestTrackSimulationApi.Options.getPositioningOptions(bundle);
        this.mOptions = positioningOptions;
        if (positioningOptions == null) {
            throw new SimulationException("no positionings options");
        }
        try {
            File testTrackFile = TestTrackSimulationApi.Options.getTestTrackFile(bundle);
            if (!testTrackFile.canRead()) {
                Log.e(TAG, "File: %s cannot read", testTrackFile);
            }
            this.mReader = new ProgressReader(new FileInputStream(testTrackFile));
        } catch (FileNotFoundException unused) {
            throw new SimulationException("failed to open test track file");
        }
    }

    public static TestTrackSimulator create(IPosClientManager iPosClientManager, Listener listener, Bundle bundle) throws SimulationException {
        return new TestTrackSimulator(iPosClientManager, listener, bundle);
    }

    private static class ParserListener implements IPullParser.IListener {
        long mAvailableTechnologies;
        final List<Object> mMeasurements;
        final ObjectHolder<PositionEstimate> mReferencePosition;

        private ParserListener() {
            this.mMeasurements = new ArrayList();
            this.mReferencePosition = new ObjectHolder<>();
            this.mAvailableTechnologies = 0L;
        }

        @Override // com.here.services.playback.internal.util.IPullParser.IListener
        public void pushCell(long j, CellMeasurement cellMeasurement) {
            Log.v(TestTrackSimulator.TAG, "pushCell: %d size: %d", Long.valueOf(j), Integer.valueOf(cellMeasurement.networkMeasurements == null ? 0 : cellMeasurement.networkMeasurements.length));
            this.mMeasurements.add(cellMeasurement);
            this.mAvailableTechnologies |= 4;
        }

        @Override // com.here.services.playback.internal.util.IPullParser.IListener
        public void pushGnss(long j, Location location) {
            PositionEstimate positionEstimateFromAndroidLocation = PositionEstimate.fromAndroidLocation(location);
            positionEstimateFromAndroidLocation.timeSinceBoot = TimeUnit.NANOSECONDS.toMillis(location.getElapsedRealtimeNanos());
            this.mMeasurements.add(positionEstimateFromAndroidLocation);
            if (this.mReferencePosition.get() == null) {
                this.mReferencePosition.set(positionEstimateFromAndroidLocation);
            }
        }

        @Override // com.here.services.playback.internal.util.IPullParser.IListener
        public void pushWifi(long j, IWifiManager.WifiScanResultContainer wifiScanResultContainer) {
            Log.v(TestTrackSimulator.TAG, "pushWifi: %d size: %d", Long.valueOf(j), Integer.valueOf(wifiScanResultContainer.scanResultList.size()));
            this.mMeasurements.add(new SimulatedWlanMeasurement(j, wifiScanResultContainer));
            this.mAvailableTechnologies |= 2;
        }
    }

    public synchronized boolean start() {
        final IPullParser iPullParserCreateParser = createParser(this.mReader);
        if (iPullParserCreateParser == null) {
            Log.e(TAG, "start: parser is null", new Object[0]);
            return false;
        }
        final ParserListener parserListener = new ParserListener();
        Runnable runnable = new Runnable() { // from class: com.here.services.playback.internal.util.TestTrackSimulator.1
            private int mPass;
            private int mProgress;

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                int i = this.mPass + 1;
                this.mPass = i;
                if (i == 1) {
                    TestTrackSimulator.this.mListener.onStarted();
                }
                for (int i2 = 50; i2 > 0; i2--) {
                    Iterator<IPullParser.Measurement> it2 = iPullParserCreateParser.pullNextMeasurements().iterator();
                    while (it2.hasNext()) {
                        it2.next().dispatch(parserListener);
                    }
                    int progress = TestTrackSimulator.this.mReader.getProgress();
                    if (progress != this.mProgress) {
                        TestTrackSimulator.this.mListener.onParsingProgress(progress);
                        this.mProgress = progress;
                    }
                    if (iPullParserCreateParser.isEof()) {
                        break;
                    }
                }
                if (iPullParserCreateParser.isEof()) {
                    synchronized (TestTrackSimulator.this) {
                        TestTrackSimulator.this.mParserTask = null;
                    }
                    TestTrackSimulator.this.mListener.onParsingCompleted();
                    TestTrackSimulator.this.mUpdateOptions.setAllowedTechnologies(parserListener.mAvailableTechnologies);
                    TestTrackSimulator.this.simulateMeasurements(parserListener.mReferencePosition.get(), parserListener.mMeasurements, TestTrackSimulator.this.mUpdateOptions);
                    return;
                }
                synchronized (TestTrackSimulator.this) {
                    if (TestTrackSimulator.this.mParserTask == null) {
                        return;
                    }
                    boolean zPost = TestTrackSimulator.this.mHandler.post(TestTrackSimulator.this.mParserTask);
                    if (zPost) {
                        return;
                    }
                    TestTrackSimulator.this.mListener.onError(Status.GeneralError);
                }
            }
        };
        this.mParserTask = runnable;
        return this.mHandler.post(runnable);
    }

    public synchronized void stop() {
        Status status = null;
        if (this.mParserTask != null) {
            this.mParserTask = null;
            this.mHandler.removeCallbacksAndMessages(null);
            status = Status.CancelError;
        }
        if (!stopSimulation()) {
            status = Status.CancelError;
        }
        if (status != null) {
            this.mListener.onError(status);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean stopSimulation() {
        ISimulationSession iSimulationSession = this.mSession;
        if (iSimulationSession == null) {
            return false;
        }
        iSimulationSession.stopSimulation();
        this.mSession = null;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean isSimulating() {
        return this.mSession != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void simulateMeasurements(PositionEstimate positionEstimate, List<Object> list, UpdateOptions updateOptions) throws Throwable {
        TestTrackSimulator testTrackSimulator;
        try {
            try {
                ISimulationSession iSimulationSessionCreateSimulationSession = this.mManager.createSimulationSession();
                this.mSession = iSimulationSessionCreateSimulationSession;
                if (iSimulationSessionCreateSimulationSession != null) {
                    testTrackSimulator = this;
                    if (!testTrackSimulator.mHandler.post(new Runnable(list, new StatusCallback() { // from class: com.here.services.playback.internal.util.TestTrackSimulator.2
                        @Override // com.here.posclient.StatusCallback
                        public void onStatus(Status status) {
                            if (status.equals(Status.Ok)) {
                                return;
                            }
                            TestTrackSimulator.this.mListener.onError(status);
                            TestTrackSimulator.this.stopSimulation();
                        }
                    }, positionEstimate, updateOptions) { // from class: com.here.services.playback.internal.util.TestTrackSimulator.3
                        private final ISimulationSession mSimulationSession;
                        private int mStepTotal;
                        private final int mTotal;
                        final /* synthetic */ List val$measurements;
                        final /* synthetic */ PositionEstimate val$referencePosition;
                        final /* synthetic */ StatusCallback val$statusCallback;
                        final /* synthetic */ UpdateOptions val$updateOptions;

                        {
                            this.val$measurements = list;
                            this.val$statusCallback = statusCallback;
                            this.val$referencePosition = positionEstimate;
                            this.val$updateOptions = updateOptions;
                            this.mSimulationSession = TestTrackSimulator.this.mSession;
                            this.mTotal = list.size();
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            if (this.mSimulationSession.startSimulation(new ISimulationSession.Listener() { // from class: com.here.services.playback.internal.util.TestTrackSimulator.3.1
                                @Override // com.here.odnp.posclient.simulation.ISimulationSession.Listener
                                public void onProgressUpdated(int i) {
                                    reportCurrentProgress(((100 - i) * AnonymousClass3.this.mStepTotal) / 100);
                                }

                                @Override // com.here.odnp.posclient.simulation.ISimulationSession.Listener
                                public void onFinished(int i, List<PositionEstimate> list2) {
                                    Status statusFromInt = Status.fromInt(i);
                                    if (statusFromInt != Status.Ok) {
                                        TestTrackSimulator.this.mListener.onError(statusFromInt);
                                    } else {
                                        boolean zIsEmpty = AnonymousClass3.this.val$measurements.isEmpty();
                                        TestTrackSimulator.this.mListener.onSimulationCompleted(TestTrackSimulator.this.positionEstimatesToLocationList(list2), !zIsEmpty);
                                        if (!zIsEmpty && TestTrackSimulator.this.isSimulating()) {
                                            ISimulationSession iSimulationSession = AnonymousClass3.this.mSimulationSession;
                                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                            if (iSimulationSession.continueSimulation(anonymousClass3.removeCopyN(anonymousClass3.val$measurements, 50), AnonymousClass3.this.val$statusCallback)) {
                                                return;
                                            }
                                            AnonymousClass3.this.val$statusCallback.onStatus(Status.GeneralError);
                                            return;
                                        }
                                    }
                                    TestTrackSimulator.this.stopSimulation();
                                }
                            }, this.val$referencePosition, removeCopyN(this.val$measurements, 50), this.val$updateOptions)) {
                                return;
                            }
                            TestTrackSimulator.this.mListener.onError(Status.GeneralError);
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public Object[] removeCopyN(List<Object> list2, int i) {
                            if (i < 1 || list2 == null || list2.isEmpty()) {
                                this.mStepTotal = 0;
                                return new Object[0];
                            }
                            ArrayList arrayList = new ArrayList();
                            while (!list2.isEmpty()) {
                                int i2 = i - 1;
                                if (i <= 0) {
                                    break;
                                }
                                arrayList.add(list2.remove(0));
                                i = i2;
                            }
                            this.mStepTotal = arrayList.size();
                            return arrayList.toArray();
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public void reportCurrentProgress(int i) {
                            TestTrackSimulator.this.mListener.onSimulationProgress((((this.mTotal - this.val$measurements.size()) - i) * 100) / this.mTotal);
                        }
                    })) {
                        testTrackSimulator.mListener.onError(Status.GeneralError);
                    }
                } else {
                    testTrackSimulator = this;
                    testTrackSimulator.mListener.onError(Status.InternalError);
                }
                return;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Location> positionEstimatesToLocationList(List<PositionEstimate> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        Iterator<PositionEstimate> it2 = list.iterator();
        while (it2.hasNext()) {
            Location androidLocation = PositionEstimate.toAndroidLocation(it2.next());
            if (androidLocation != null) {
                arrayList.add(androidLocation);
            }
        }
        Log.v(TAG, "positionEstimatesToLocationList: size: %d", Integer.valueOf(list.size()));
        return arrayList;
    }

    /* JADX INFO: renamed from: com.here.services.playback.internal.util.TestTrackSimulator$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$here$services$playback$TestTrackSimulationApi$Options$FileFormat;

        static {
            int[] iArr = new int[TestTrackSimulationApi.Options.FileFormat.values().length];
            $SwitchMap$com$here$services$playback$TestTrackSimulationApi$Options$FileFormat = iArr;
            try {
                iArr[TestTrackSimulationApi.Options.FileFormat.IST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$here$services$playback$TestTrackSimulationApi$Options$FileFormat[TestTrackSimulationApi.Options.FileFormat.LTA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private IPullParser createParser(ProgressReader progressReader) {
        try {
            int i = AnonymousClass4.$SwitchMap$com$here$services$playback$TestTrackSimulationApi$Options$FileFormat[this.mFormat.ordinal()];
            if (i == 1) {
                return new IstPullParser(this.mReader);
            }
            if (i != 2) {
                Log.e(TAG, "createParser: unsupported file format: %s", this.mFormat);
                return null;
            }
            PlaybackOptions mode = new PlaybackOptions().setMode(PlaybackOptions.Mode.Immediate);
            if (!Arrays.asList(this.mOptions).contains(TestTrackSimulationApi.Options.PositioningOptions.NoOdnpPos)) {
                mode.setFlag(1);
            }
            return new LtaPullParser(this.mReader, mode);
        } catch (Exception e) {
            Log.e(TAG, "createParser: parser instantiation exception", e);
            return null;
        }
    }
}
