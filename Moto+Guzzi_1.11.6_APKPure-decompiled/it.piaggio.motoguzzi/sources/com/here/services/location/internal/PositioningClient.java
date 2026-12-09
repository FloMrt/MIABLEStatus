package com.here.services.location.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.location.Location;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import com.here.odnp.util.Log;
import com.here.odnp.util.SafeHandler;
import com.here.posclient.PositioningFeature;
import com.here.posclient.Status;
import com.here.posclient.UpdateOptions;
import com.here.posclient.sensors.GeneralActivityResult;
import com.here.services.common.PositioningError;
import com.here.services.common.Types;
import com.here.services.internal.IBoundService;
import com.here.services.internal.Manager;
import com.here.services.internal.ServiceUtil;
import com.here.services.location.util.LocationHelper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: loaded from: classes4.dex */
public class PositioningClient implements IPositioning {
    private static final long HD_GNSS_JITTER_PERCENTAGE = 60;
    private static final long JITTER_PERCENTAGE = 10;
    private static final long MAX_JITTER = TimeUnit.SECONDS.toMillis(1);
    private static final String TAG = "services.location.internal.PositioningClient";
    private IPositioningClient mClient;
    private Options mCombinedOptions;
    private Connection mConnection;
    private final Context mContext;
    private final SafeHandler mHandler;
    private final HandlerThread mHandlerThread;
    private final PositionListener.Stub mListener;
    private final Map<IPositioning.IPositionListener, PositionRequest> mPositionRequests;

    interface PositionRequest {
        Options getOptions();

        void offerPositionUpdate(Location location);

        void optionsChanged(UpdateOptions updateOptions, UpdateOptions updateOptions2);

        void positionInfoChanged(PositioningError positioningError);

        void positionResolvingFailed(PositioningError positioningError);

        void sessionClosed();

        void update(Options options);
    }

    class Connection implements ServiceConnection {
        final Manager.ConnectionListener mListener;
        private IPositioningClient mService;

        Connection(Manager.ConnectionListener connectionListener) {
            this.mListener = connectionListener;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                if (ServiceUtil.isServiceNotAvailableBinder(iBinder)) {
                    throw new RemoteException("service is not available");
                }
                IPositioningClient iPositioningClientAsInterface = IPositioningClient.Stub.asInterface(iBinder);
                this.mService = iPositioningClientAsInterface;
                PositioningClient.this.handleServiceConnected(iPositioningClientAsInterface);
                Manager.ConnectionListener connectionListener = this.mListener;
                if (connectionListener != null) {
                    connectionListener.onConnected();
                }
            } catch (RemoteException unused) {
                synchronized (PositioningClient.this) {
                    if (PositioningClient.this.mConnection != null) {
                        PositioningClient.this.mContext.unbindService(this);
                        PositioningClient.this.mConnection = null;
                    }
                    Manager.ConnectionListener connectionListener2 = this.mListener;
                    if (connectionListener2 != null) {
                        connectionListener2.onConnectionFailed();
                    }
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.v(PositioningClient.TAG, "onServiceDisconnected: %s", this.mService);
            IPositioningClient iPositioningClient = this.mService;
            if (iPositioningClient == null) {
                return;
            }
            PositioningClient.this.handleServiceDisconnected(iPositioningClient);
            this.mService = null;
            Manager.ConnectionListener connectionListener = this.mListener;
            if (connectionListener != null) {
                connectionListener.onDisconnected();
            }
        }
    }

    static class NlpPositionRequest implements PositionRequest {
        private final IPositioning.IPositionListener mListener;
        private long mNextUpdateTime;
        private Options mOptions;

        NlpPositionRequest(Options options, IPositioning.IPositionListener iPositionListener) {
            this.mListener = iPositionListener;
            update(options);
        }

        @Override // com.here.services.location.internal.PositioningClient.PositionRequest
        public void update(Options options) {
            this.mOptions = options;
            this.mNextUpdateTime = SystemClock.elapsedRealtime();
        }

        @Override // com.here.services.location.internal.PositioningClient.PositionRequest
        public void offerPositionUpdate(Location location) {
            if (this.mNextUpdateTime <= SystemClock.elapsedRealtime()) {
                this.mNextUpdateTime = PositioningClient.getJitterAdjustedUpdateTime(this.mOptions.getSmallestUpdateInterval(), (location == null || !LocationHelper.getSources(location).contains(Types.Source.HDGnss)) ? 10L : PositioningClient.HD_GNSS_JITTER_PERCENTAGE);
                this.mListener.onPositionUpdate(location);
            } else {
                Log.v(PositioningClient.TAG, "offerPositionUpdate: update rejected", new Object[0]);
            }
        }

        @Override // com.here.services.location.internal.PositioningClient.PositionRequest
        public void positionInfoChanged(PositioningError positioningError) {
            this.mListener.onPositionInfoChanged(positioningError);
        }

        @Override // com.here.services.location.internal.PositioningClient.PositionRequest
        public void positionResolvingFailed(PositioningError positioningError) {
            this.mListener.onPositionResolvingFailed(positioningError);
        }

        @Override // com.here.services.location.internal.PositioningClient.PositionRequest
        public void optionsChanged(UpdateOptions updateOptions, UpdateOptions updateOptions2) {
            this.mListener.onOptionsChanged(updateOptions, updateOptions2);
        }

        @Override // com.here.services.location.internal.PositioningClient.PositionRequest
        public void sessionClosed() {
            this.mListener.onSessionClosed();
        }

        @Override // com.here.services.location.internal.PositioningClient.PositionRequest
        public Options getOptions() {
            return this.mOptions;
        }
    }

    static class InjectPositionRequest implements PositionRequest {
        private final IPositioning.IPositionListener mListener;

        @Override // com.here.services.location.internal.PositioningClient.PositionRequest
        public Options getOptions() {
            return null;
        }

        @Override // com.here.services.location.internal.PositioningClient.PositionRequest
        public void update(Options options) {
        }

        InjectPositionRequest(IPositioning.IPositionListener iPositionListener) {
            this.mListener = iPositionListener;
        }

        @Override // com.here.services.location.internal.PositioningClient.PositionRequest
        public void offerPositionUpdate(Location location) {
            this.mListener.onPositionUpdate(location);
        }

        @Override // com.here.services.location.internal.PositioningClient.PositionRequest
        public void positionInfoChanged(PositioningError positioningError) {
            this.mListener.onPositionInfoChanged(positioningError);
        }

        @Override // com.here.services.location.internal.PositioningClient.PositionRequest
        public void positionResolvingFailed(PositioningError positioningError) {
            this.mListener.onPositionResolvingFailed(positioningError);
        }

        @Override // com.here.services.location.internal.PositioningClient.PositionRequest
        public void optionsChanged(UpdateOptions updateOptions, UpdateOptions updateOptions2) {
            this.mListener.onOptionsChanged(updateOptions, updateOptions2);
        }

        @Override // com.here.services.location.internal.PositioningClient.PositionRequest
        public void sessionClosed() {
            this.mListener.onSessionClosed();
        }
    }

    @Override // com.here.services.location.internal.IPositioning
    public synchronized boolean requestSingleUpdate(Options options, final IPositioning.IPositionListener iPositionListener) {
        Log.v(TAG, "requestSingleUpdate", new Object[0]);
        IPositioningClient iPositioningClient = this.mClient;
        if (iPositioningClient != null) {
            try {
                iPositioningClient.requestSingleUpdate(options.getUpdateOptionsAsBundle(), new PositionListener.Stub() { // from class: com.here.services.location.internal.PositioningClient.2
                    @Override // com.here.services.location.internal.PositionListener
                    public void onPositionUpdate(final Location location) throws RemoteException {
                        Log.v(PositioningClient.TAG, "requestSingleUpdate.onPositionUpdate", new Object[0]);
                        if (location == null) {
                            onPositionResolvingFailed(new PositioningError(Status.GeneralError));
                            return;
                        }
                        if (!location.hasAccuracy()) {
                            onPositionResolvingFailed(new PositioningError(Status.GeneralError));
                            return;
                        }
                        if (PositioningClient.this.mHandler.post(new Runnable() { // from class: com.here.services.location.internal.PositioningClient.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                iPositionListener.onPositionUpdate(location);
                            }
                        })) {
                            return;
                        }
                        Log.w(PositioningClient.TAG, "requestSingleUpdate.onPositionUpdate: handler post failed, calling directly", new Object[0]);
                        iPositionListener.onPositionUpdate(location);
                    }

                    @Override // com.here.services.location.internal.PositionListener
                    public void onPositionInfoChanged(final PositioningError positioningError) throws RemoteException {
                        Log.v(PositioningClient.TAG, "requestSingleUpdate.onPositionInfoChanged: %s", positioningError);
                        if (PositioningClient.this.mHandler.post(new Runnable() { // from class: com.here.services.location.internal.PositioningClient.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                iPositionListener.onPositionInfoChanged(positioningError);
                            }
                        })) {
                            return;
                        }
                        Log.w(PositioningClient.TAG, "requestSingleUpdate.onPositionInfoChanged: handler post failed, calling directly", new Object[0]);
                        iPositionListener.onPositionInfoChanged(positioningError);
                    }

                    @Override // com.here.services.location.internal.PositionListener
                    public void onPositionResolvingFailed(final PositioningError positioningError) throws RemoteException {
                        Log.v(PositioningClient.TAG, "requestSingleUpdate.onPositionResolvingFailed: %s", positioningError);
                        if (PositioningClient.this.mHandler.post(new Runnable() { // from class: com.here.services.location.internal.PositioningClient.2.3
                            @Override // java.lang.Runnable
                            public void run() {
                                iPositionListener.onPositionResolvingFailed(positioningError);
                            }
                        })) {
                            return;
                        }
                        Log.w(PositioningClient.TAG, "requestSingleUpdate.onPositionResolvingFailed: handler post failed, calling directly", new Object[0]);
                        iPositionListener.onPositionResolvingFailed(positioningError);
                    }

                    @Override // com.here.services.location.internal.PositionListener
                    public void onOptionsChanged(final UpdateOptions updateOptions, final UpdateOptions updateOptions2) throws RemoteException {
                        Log.v(PositioningClient.TAG, "requestSingleUpdate.onOptionsChanged", new Object[0]);
                        if (PositioningClient.this.mHandler.post(new Runnable() { // from class: com.here.services.location.internal.PositioningClient.2.4
                            @Override // java.lang.Runnable
                            public void run() {
                                iPositionListener.onOptionsChanged(updateOptions, updateOptions2);
                            }
                        })) {
                            return;
                        }
                        Log.w(PositioningClient.TAG, "requestSingleUpdate.onOptionsChanged: handler post failed, calling directly", new Object[0]);
                        iPositionListener.onOptionsChanged(updateOptions, updateOptions2);
                    }
                });
            } catch (RemoteException unused) {
                return false;
            }
        }
        return true;
    }

    @Override // com.here.services.location.internal.IPositioning
    public synchronized boolean startPositionUpdates(Options options, IPositioning.IPositionListener iPositionListener) {
        Log.v(TAG, "startPositionUpdates", new Object[0]);
        boolean zIsEmpty = this.mPositionRequests.isEmpty();
        Options optionsAddNlpPositionRequest = addNlpPositionRequest(options, iPositionListener);
        if (zIsEmpty || !optionsAddNlpPositionRequest.isEqual(this.mCombinedOptions)) {
            this.mCombinedOptions = optionsAddNlpPositionRequest;
            IPositioningClient iPositioningClient = this.mClient;
            if (iPositioningClient != null) {
                try {
                    iPositioningClient.startPositionUpdates(optionsAddNlpPositionRequest.getUpdateOptionsAsBundle(), this.mListener);
                } catch (RemoteException unused) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.here.services.location.internal.IPositioning
    public synchronized boolean startInjectionUpdates(IPositioning.IPositionListener iPositionListener) {
        Log.v(TAG, "startInjectionUpdates", new Object[0]);
        addInjectPositionRequest(iPositionListener);
        IPositioningClient iPositioningClient = this.mClient;
        if (iPositioningClient != null) {
            try {
                iPositioningClient.startInjectionUpdates(this.mListener);
                return true;
            } catch (RemoteException unused) {
            }
        }
        return false;
    }

    @Override // com.here.services.location.internal.IPositioning
    public synchronized boolean injectLocation(Location location) {
        Log.v(TAG, "injectLocation", new Object[0]);
        IPositioningClient iPositioningClient = this.mClient;
        if (iPositioningClient != null) {
            try {
                iPositioningClient.injectLocation(location);
                return true;
            } catch (RemoteException unused) {
            }
        }
        return false;
    }

    @Override // com.here.services.location.internal.IPositioning
    public synchronized boolean injectActivity(GeneralActivityResult generalActivityResult) {
        Log.v(TAG, "injectActivity", new Object[0]);
        IPositioningClient iPositioningClient = this.mClient;
        if (iPositioningClient != null) {
            try {
                iPositioningClient.injectActivity(generalActivityResult);
                return true;
            } catch (RemoteException unused) {
            }
        }
        return false;
    }

    @Override // com.here.services.location.internal.IPositioning
    public synchronized void stopPositionUpdates(IPositioning.IPositionListener iPositionListener) {
        Log.v(TAG, "stopPositionUpdates", new Object[0]);
        Options optionsRemovePositionRequest = removePositionRequest(iPositionListener);
        if (this.mClient != null) {
            if (this.mPositionRequests.isEmpty()) {
                try {
                    Log.i(TAG, "stopPositionUpdates: last client -> stopping all updates", new Object[0]);
                    this.mClient.stopPositionUpdates(this.mListener);
                } catch (RemoteException unused) {
                }
            } else if (!optionsRemovePositionRequest.isEqual(this.mCombinedOptions)) {
                try {
                    Log.i(TAG, "stopPositionUpdates: clients left -> updating options", new Object[0]);
                    this.mClient.startPositionUpdates(this.mCombinedOptions.getUpdateOptionsAsBundle(), this.mListener);
                } catch (RemoteException e) {
                    Log.e(TAG, "startPositionUpdates: error: %s", Log.getStackTraceString(e));
                }
            }
        }
        this.mCombinedOptions = optionsRemovePositionRequest;
    }

    @Override // com.here.services.location.internal.IPositioning
    public synchronized Location getLastPosition() {
        Log.v(TAG, "getLastPosition", new Object[0]);
        IPositioningClient iPositioningClient = this.mClient;
        if (iPositioningClient == null) {
            return null;
        }
        try {
            return iPositioningClient.getLastPosition();
        } catch (RemoteException | SecurityException unused) {
            return null;
        }
    }

    @Override // com.here.services.location.internal.IPositioning
    public synchronized void clearPositioningData() {
        IPositioningClient iPositioningClient = this.mClient;
        if (iPositioningClient == null) {
            return;
        }
        try {
            iPositioningClient.clearPositioningData();
        } catch (RemoteException unused) {
        }
    }

    @Override // com.here.services.location.internal.IPositioning
    public synchronized void close() {
        Log.v(TAG, "close", new Object[0]);
        Connection connection = this.mConnection;
        if (connection != null) {
            this.mContext.unbindService(connection);
            this.mConnection = null;
        }
        this.mHandlerThread.quit();
    }

    @Override // com.here.services.internal.Manager
    public void connect(Manager.ConnectionListener connectionListener) {
        bindService(connectionListener);
    }

    @Override // com.here.services.internal.Manager
    public void disconnect() {
        close();
    }

    @Override // com.here.services.location.internal.IPositioning
    public synchronized void toggleFeature(PositioningFeature positioningFeature, boolean z) {
        IPositioningClient iPositioningClient = this.mClient;
        if (iPositioningClient == null) {
            return;
        }
        try {
            iPositioningClient.toggleFeature(positioningFeature.name(), z);
        } catch (RemoteException unused) {
        }
    }

    @Override // com.here.services.location.internal.IPositioning
    public synchronized int availableFeatures() {
        Log.v(TAG, "availableFeatures", new Object[0]);
        IPositioningClient iPositioningClient = this.mClient;
        if (iPositioningClient == null) {
            return (int) PositioningFeature.None.value;
        }
        try {
            return iPositioningClient.availableFeatures();
        } catch (RemoteException unused) {
            return (int) PositioningFeature.None.value;
        }
    }

    @Override // com.here.services.location.internal.IPositioning
    public synchronized int enabledFeatures() {
        Log.v(TAG, "enabledFeatures", new Object[0]);
        IPositioningClient iPositioningClient = this.mClient;
        if (iPositioningClient == null) {
            return (int) PositioningFeature.None.value;
        }
        try {
            return iPositioningClient.enabledFeatures();
        } catch (RemoteException unused) {
            return (int) PositioningFeature.None.value;
        }
    }

    static IPositioning open(Context context) {
        Log.v(TAG, AbstractCircuitBreaker.PROPERTY_NAME, new Object[0]);
        return new PositioningClient(context);
    }

    private PositioningClient(Context context) {
        HandlerThread handlerThread = new HandlerThread("PosCln@" + hashCode());
        this.mHandlerThread = handlerThread;
        this.mListener = new PositionListener.Stub() { // from class: com.here.services.location.internal.PositioningClient.1
            @Override // com.here.services.location.internal.PositionListener
            public void onPositionUpdate(Location location) throws RemoteException {
                PositioningClient.this.handlePositionUpdate(location);
            }

            @Override // com.here.services.location.internal.PositionListener
            public void onPositionInfoChanged(PositioningError positioningError) throws RemoteException {
                PositioningClient.this.handlePositionInfo(positioningError);
            }

            @Override // com.here.services.location.internal.PositionListener
            public void onPositionResolvingFailed(PositioningError positioningError) throws RemoteException {
                PositioningClient.this.handlePositionResolvingFailed(positioningError);
            }

            @Override // com.here.services.location.internal.PositionListener
            public void onOptionsChanged(UpdateOptions updateOptions, UpdateOptions updateOptions2) throws RemoteException {
                PositioningClient.this.handleOptionsChanged(updateOptions, updateOptions2);
            }
        };
        this.mPositionRequests = new HashMap();
        Log.v(TAG, "PositioningClient", new Object[0]);
        if (context == null) {
            throw new IllegalArgumentException("context is null");
        }
        this.mContext = context;
        handlerThread.start();
        this.mHandler = new SafeHandler(handlerThread.getLooper());
    }

    private Options addNlpPositionRequest(Options options, IPositioning.IPositionListener iPositionListener) {
        PositionRequest positionRequest = this.mPositionRequests.get(iPositionListener);
        if (positionRequest == null) {
            this.mPositionRequests.put(iPositionListener, new NlpPositionRequest(options, iPositionListener));
        } else {
            positionRequest.update(options);
        }
        return getCombinedRequestOptions();
    }

    private void addInjectPositionRequest(IPositioning.IPositionListener iPositionListener) {
        if (this.mPositionRequests.get(iPositionListener) == null) {
            this.mPositionRequests.put(iPositionListener, new InjectPositionRequest(iPositionListener));
        }
    }

    private Options removePositionRequest(IPositioning.IPositionListener iPositionListener) {
        this.mPositionRequests.remove(iPositionListener);
        return getCombinedRequestOptions();
    }

    private Options getCombinedRequestOptions() {
        Options options = new Options();
        if (!this.mPositionRequests.isEmpty()) {
            long j = Long.MAX_VALUE;
            Long lValueOf = null;
            Long lValueOf2 = null;
            Long lValueOf3 = null;
            long j2 = Long.MAX_VALUE;
            for (PositionRequest positionRequest : this.mPositionRequests.values()) {
                if (positionRequest.getOptions() != null) {
                    UpdateOptions updateOptions = positionRequest.getOptions().getUpdateOptions();
                    options.getUpdateOptions().setAlwaysUseRequestedOptions(updateOptions.alwaysUseRequestedOptions);
                    options.getUpdateOptions().setIgnoredFreeTechnologies(updateOptions.ignoredFreeTechnologies);
                    if (updateOptions.clearDataItems != 0) {
                        options.getUpdateOptions().setClearDataItems(updateOptions.clearDataItems);
                    }
                    if (updateOptions.desiredUpdateInterval < j) {
                        j = updateOptions.desiredUpdateInterval;
                    }
                    if (updateOptions.smallestUpdateInterval < j2) {
                        j2 = updateOptions.smallestUpdateInterval;
                    }
                    if (updateOptions.allowedSourcesSet) {
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(updateOptions.allowedSources);
                        } else {
                            lValueOf = Long.valueOf(lValueOf.longValue() | updateOptions.allowedSources);
                        }
                    }
                    if (updateOptions.allowedTechnologiesSet) {
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(updateOptions.allowedTechnologies);
                        } else {
                            lValueOf2 = Long.valueOf(lValueOf2.longValue() | updateOptions.allowedTechnologies);
                        }
                    }
                    if (updateOptions.optionsSet) {
                        lValueOf3 = lValueOf3 == null ? Long.valueOf(updateOptions.options) : Long.valueOf(updateOptions.options | lValueOf3.longValue());
                    }
                }
            }
            options.setDesiredUpdateInterval(j);
            options.setSmallestUpdateInterval(j2);
            if (lValueOf != null) {
                options.setAllowedSources(lValueOf.longValue());
            }
            if (lValueOf2 != null) {
                options.setAllowedTechnologies(lValueOf2.longValue());
            }
            if (lValueOf3 != null) {
                options.setOptions(lValueOf3.longValue());
            }
        }
        return options;
    }

    private synchronized void bindService(Manager.ConnectionListener connectionListener) {
        Log.v(TAG, "bindService", new Object[0]);
        if (this.mConnection == null) {
            try {
                Intent intent = ServiceUtil.getServiceInfo(this.mContext).getIntent();
                intent.setAction(IBoundService.ACTION_BIND_LOCATION_SERVICE);
                Connection connection = new Connection(connectionListener);
                this.mConnection = connection;
                if (!this.mContext.bindService(intent, connection, 64)) {
                    throw new RuntimeException();
                }
            } catch (Exception unused) {
                this.mConnection = null;
                connectionListener.onConnectionFailed();
            }
        } else {
            connectionListener.onConnected();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleServiceConnected(IPositioningClient iPositioningClient) {
        Log.v(TAG, "handleServiceConnected", new Object[0]);
        this.mClient = iPositioningClient;
        if (iPositioningClient == null) {
            return;
        }
        if (!this.mPositionRequests.isEmpty()) {
            try {
                Log.v(TAG, "handleServiceConnected: scheduling pending requests to service", new Object[0]);
                this.mClient.startPositionUpdates(this.mCombinedOptions.getUpdateOptionsAsBundle(), this.mListener);
            } catch (RemoteException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleServiceDisconnected(IPositioningClient iPositioningClient) {
        if (iPositioningClient != null) {
            if (iPositioningClient.equals(this.mClient)) {
                this.mClient = null;
            }
        }
        disconnect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePositionUpdate(final Location location) {
        if (location == null) {
            Log.w(TAG, "handlePositionUpdate: null position -> update ignored", new Object[0]);
            return;
        }
        if (!location.hasAccuracy()) {
            Log.w(TAG, "handlePositionUpdate: position has no accuracy -> update ignored", new Object[0]);
            return;
        }
        if (this.mHandler.post(new Runnable() { // from class: com.here.services.location.internal.PositioningClient.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (PositioningClient.this) {
                    Iterator it2 = PositioningClient.this.mPositionRequests.values().iterator();
                    while (it2.hasNext()) {
                        ((PositionRequest) it2.next()).offerPositionUpdate(location);
                    }
                }
            }
        })) {
            return;
        }
        Log.e(TAG, "handlePositionUpdate: Handler.post() failed", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePositionInfo(final PositioningError positioningError) {
        Log.v(TAG, "handlePositionInfo: %s", positioningError);
        if (this.mHandler.post(new Runnable() { // from class: com.here.services.location.internal.PositioningClient.4
            @Override // java.lang.Runnable
            public void run() {
                synchronized (PositioningClient.this) {
                    Iterator it2 = PositioningClient.this.mPositionRequests.values().iterator();
                    while (it2.hasNext()) {
                        ((PositionRequest) it2.next()).positionInfoChanged(positioningError);
                    }
                }
            }
        })) {
            return;
        }
        Log.e(TAG, "handlePositionInfo: Handler.post() failed", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePositionResolvingFailed(final PositioningError positioningError) {
        if (this.mHandler.post(new Runnable() { // from class: com.here.services.location.internal.PositioningClient.5
            @Override // java.lang.Runnable
            public void run() {
                synchronized (PositioningClient.this) {
                    Iterator it2 = PositioningClient.this.mPositionRequests.values().iterator();
                    while (it2.hasNext()) {
                        ((PositionRequest) it2.next()).positionResolvingFailed(positioningError);
                    }
                }
            }
        })) {
            return;
        }
        Log.e(TAG, "handlePositionUpdate: Handler.post() failed", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOptionsChanged(final UpdateOptions updateOptions, final UpdateOptions updateOptions2) {
        Log.v(TAG, "handleOptionsChanged", new Object[0]);
        if (this.mHandler.post(new Runnable() { // from class: com.here.services.location.internal.PositioningClient.6
            @Override // java.lang.Runnable
            public void run() {
                synchronized (PositioningClient.this) {
                    Iterator it2 = PositioningClient.this.mPositionRequests.values().iterator();
                    while (it2.hasNext()) {
                        ((PositionRequest) it2.next()).optionsChanged(updateOptions, updateOptions2);
                    }
                }
            }
        })) {
            return;
        }
        Log.e(TAG, "handleOptionsChanged: Handler.post() failed", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long getJitterAdjustedUpdateTime(long j, long j2) {
        long jMin = Math.min((j2 * j) / 100, MAX_JITTER);
        Log.v(TAG, "getJitterAdjustedUpdateTime: jitter: %d ms", Long.valueOf(jMin));
        return Math.max(0L, (SystemClock.elapsedRealtime() + j) - jMin);
    }
}
