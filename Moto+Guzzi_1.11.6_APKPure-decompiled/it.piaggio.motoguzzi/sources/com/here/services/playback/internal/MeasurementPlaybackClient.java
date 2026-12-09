package com.here.services.playback.internal;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.RemoteException;
import com.here.odnp.util.Log;
import com.here.odnp.util.OdnpContext;
import com.here.posclient.Status;
import com.here.services.internal.IBoundService;
import com.here.services.internal.Manager;
import com.here.services.internal.ServiceUtil;
import com.here.services.playback.TestTrackSimulationApi;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MeasurementPlaybackClient implements Manager {
    protected static final String ACTION_PLAYBACK_BEGIN = "com.here.odnp.test.playback-begin";
    protected static final String ACTION_PLAYBACK_END = "com.here.odnp.test.playback-end";
    protected static final String EXTRA_INT_TECHNOLOGIES = "technologies";
    protected static final String EXTRA_STR_FILENAME = "filename";
    private static final String TAG = "services.playback.internal.MeasurementPlaybackClient";
    private volatile IMeasurementPlaybackClient mClient;
    private Connection mConnection;
    private final Context mContext;
    private Handler mHandler;
    private BroadcastReceiver mPlaybackReceiver;
    private final Map<String, IPlaybackStateListener> mPlaybackListeners = new HashMap();
    private final List<Runnable> mPendingTasks = new ArrayList();
    private final HandlerThread mHandlerThread = new HandlerThread("MeasurementPlaybackClient");

    public interface IPlaybackStateListener {
        void onPlaybackFinished(String str);

        void onPlaybackStarted(String str);
    }

    class Connection implements ServiceConnection {
        final Manager.ConnectionListener mListener;
        private IMeasurementPlaybackClient mService;

        Connection(Manager.ConnectionListener connectionListener) {
            this.mListener = connectionListener;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                if (ServiceUtil.isServiceNotAvailableBinder(iBinder)) {
                    throw new RemoteException("Service is not available");
                }
                IMeasurementPlaybackClient iMeasurementPlaybackClientAsInterface = IMeasurementPlaybackClient.Stub.asInterface(iBinder);
                this.mService = iMeasurementPlaybackClientAsInterface;
                MeasurementPlaybackClient.this.handleServiceConnected(iMeasurementPlaybackClientAsInterface);
                Manager.ConnectionListener connectionListener = this.mListener;
                if (connectionListener != null) {
                    connectionListener.onConnected();
                }
            } catch (RemoteException unused) {
                synchronized (MeasurementPlaybackClient.this) {
                    if (MeasurementPlaybackClient.this.mConnection != null) {
                        MeasurementPlaybackClient.this.mContext.unbindService(this);
                        MeasurementPlaybackClient.this.mConnection = null;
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
            Log.v(MeasurementPlaybackClient.TAG, "onServiceDisconnected: %s", this.mService);
            IMeasurementPlaybackClient iMeasurementPlaybackClient = this.mService;
            if (iMeasurementPlaybackClient == null) {
                return;
            }
            MeasurementPlaybackClient.this.handleServiceDisconnected(iMeasurementPlaybackClient);
            this.mService = null;
            Manager.ConnectionListener connectionListener = this.mListener;
            if (connectionListener != null) {
                connectionListener.onDisconnected();
            }
        }
    }

    private class PlaybackReceiver extends BroadcastReceiver {
        private PlaybackReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.v(MeasurementPlaybackClient.TAG, "onReceive: %s", intent);
            final String stringExtra = intent.getStringExtra(MeasurementPlaybackClient.EXTRA_STR_FILENAME);
            final String action = intent.getAction();
            MeasurementPlaybackClient.this.mHandler.post(new Runnable() { // from class: com.here.services.playback.internal.MeasurementPlaybackClient.PlaybackReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    IPlaybackStateListener iPlaybackStateListener;
                    synchronized (MeasurementPlaybackClient.this) {
                        iPlaybackStateListener = (IPlaybackStateListener) MeasurementPlaybackClient.this.mPlaybackListeners.get(stringExtra);
                    }
                    if (iPlaybackStateListener == null) {
                        return;
                    }
                    if (MeasurementPlaybackClient.ACTION_PLAYBACK_BEGIN.equals(action)) {
                        Log.v(MeasurementPlaybackClient.TAG, "onPlaybackStarted: %s", stringExtra);
                        iPlaybackStateListener.onPlaybackStarted(stringExtra);
                    } else if (MeasurementPlaybackClient.ACTION_PLAYBACK_END.equals(action)) {
                        try {
                            Log.v(MeasurementPlaybackClient.TAG, "onPlaybackFinished: %s", stringExtra);
                            iPlaybackStateListener.onPlaybackFinished(stringExtra);
                        } finally {
                            MeasurementPlaybackClient.this.mPlaybackListeners.remove(stringExtra);
                        }
                    }
                }
            });
        }
    }

    public MeasurementPlaybackClient(Context context) {
        this.mContext = context;
    }

    public boolean initialize() {
        this.mHandlerThread.start();
        if (this.mHandlerThread.getLooper() == null) {
            return false;
        }
        this.mHandler = new Handler(this.mHandlerThread.getLooper());
        return true;
    }

    public boolean startSimulation(final TestTrackSimulationApi.Listener listener, final Bundle bundle) {
        Log.v(TAG, "startSimulation options: %s", bundle);
        return postTask(new Runnable() { // from class: com.here.services.playback.internal.MeasurementPlaybackClient.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    synchronized (MeasurementPlaybackClient.this) {
                        if (MeasurementPlaybackClient.this.isBinderAlive()) {
                            MeasurementPlaybackClient.this.mClient.startSimulation(new ITestTrackSimulationListener.Stub() { // from class: com.here.services.playback.internal.MeasurementPlaybackClient.1.1
                                final List<Location> mLocations = new ArrayList();

                                @Override // com.here.services.playback.internal.ITestTrackSimulationListener
                                public void onProgressUpdated(int i) throws RemoteException {
                                    listener.onProgressUpdated(i);
                                }

                                @Override // com.here.services.playback.internal.ITestTrackSimulationListener
                                public void onFinished(int i, Bundle bundle2, boolean z) throws RemoteException {
                                    List<Location> locations = SimulationResult.fromBundle(bundle2).getLocations();
                                    if (locations != null) {
                                        this.mLocations.addAll(locations);
                                    }
                                    Log.i(MeasurementPlaybackClient.TAG, "onFinished: size: %d moreData: %s", Integer.valueOf(this.mLocations.size()), Boolean.valueOf(z));
                                    if (z) {
                                        return;
                                    }
                                    listener.onFinished(Status.fromInt(i), new SimulationResult().setLocations(this.mLocations));
                                }
                            }, bundle);
                        } else {
                            Log.w(MeasurementPlaybackClient.TAG, "startSimulation: Service was disconnected -> ignored.", new Object[0]);
                        }
                    }
                } catch (RemoteException unused) {
                }
            }
        });
    }

    public void stopSimulation() {
        Log.v(TAG, "stopSimulation", new Object[0]);
        if (postTask(new Runnable() { // from class: com.here.services.playback.internal.MeasurementPlaybackClient.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    synchronized (MeasurementPlaybackClient.this) {
                        if (MeasurementPlaybackClient.this.isBinderAlive()) {
                            MeasurementPlaybackClient.this.mClient.stopSimulation();
                        } else {
                            Log.w(MeasurementPlaybackClient.TAG, "stopSimulation: Service was disconnected -> ignored.", new Object[0]);
                        }
                    }
                } catch (RemoteException unused) {
                }
            }
        })) {
            return;
        }
        Log.e(TAG, "stopSimulation: post task failed", new Object[0]);
    }

    public boolean startNetworkMeasurementPlayback(final IPlaybackStateListener iPlaybackStateListener, final PlaybackOptions playbackOptions) {
        Log.v(TAG, "startNetworkMeasurementPlayback options: %s", playbackOptions);
        return postTask(new Runnable() { // from class: com.here.services.playback.internal.MeasurementPlaybackClient.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    synchronized (MeasurementPlaybackClient.this) {
                        if (MeasurementPlaybackClient.this.isBinderAlive()) {
                            MeasurementPlaybackClient.this.mPlaybackListeners.put(playbackOptions.getPlaybackFile().getAbsolutePath(), iPlaybackStateListener);
                            MeasurementPlaybackClient.this.mClient.startNetworkMeasurementPlayback(playbackOptions.asBundle());
                        } else {
                            Log.w(MeasurementPlaybackClient.TAG, "startNetworkMeasurementPlayback: Service was disconnected -> ignored.", new Object[0]);
                        }
                    }
                } catch (RemoteException unused) {
                    MeasurementPlaybackClient.this.mPlaybackListeners.remove(playbackOptions.getPlaybackFile().getAbsolutePath());
                }
            }
        });
    }

    public boolean startNetworkMeasurementPlayback(int i, String str) {
        Log.v(TAG, "startNetworkMeasurementPlayback technologies: %d, absoluteFilename: '%s'", Integer.valueOf(i), str);
        return startNetworkMeasurementPlayback(new IPlaybackStateListener() { // from class: com.here.services.playback.internal.MeasurementPlaybackClient.4
            @Override // com.here.services.playback.internal.MeasurementPlaybackClient.IPlaybackStateListener
            public void onPlaybackStarted(String str2) {
                Log.i(MeasurementPlaybackClient.TAG, "onPlaybackStarted: %s", str2);
            }

            @Override // com.here.services.playback.internal.MeasurementPlaybackClient.IPlaybackStateListener
            public void onPlaybackFinished(String str2) {
                Log.i(MeasurementPlaybackClient.TAG, "onPlaybackFinished: %s", str2);
            }
        }, i, str);
    }

    public synchronized boolean startNetworkMeasurementPlayback(IPlaybackStateListener iPlaybackStateListener, int i, String str) {
        PlaybackOptions playbackOptions;
        Log.v(TAG, "startNetworkMeasurementPlayback technologies: %d, absoluteFilename: '%s'", Integer.valueOf(i), str);
        playbackOptions = new PlaybackOptions();
        try {
            playbackOptions.setPlaybackFile(str).setTechnologies(i);
        } catch (FileNotFoundException unused) {
            return false;
        }
        return startNetworkMeasurementPlayback(iPlaybackStateListener, playbackOptions);
    }

    public synchronized void stopNetworkMeasurementPlayback() {
        if (!postTask(new Runnable() { // from class: com.here.services.playback.internal.MeasurementPlaybackClient.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    synchronized (MeasurementPlaybackClient.this) {
                        if (MeasurementPlaybackClient.this.isBinderAlive()) {
                            MeasurementPlaybackClient.this.mClient.stopNetworkMeasurementPlayback();
                            MeasurementPlaybackClient.this.mPlaybackListeners.clear();
                        } else {
                            Log.w(MeasurementPlaybackClient.TAG, "stopNetworkMeasurementPlayback: Service was disconnected -> ignored.", new Object[0]);
                        }
                    }
                } catch (RemoteException unused) {
                }
            }
        })) {
            Log.e(TAG, "stopNetworkMeasurementPlayback: postTask failed", new Object[0]);
        }
    }

    @Override // com.here.services.internal.Manager
    public void connect(Manager.ConnectionListener connectionListener) {
        bindService(connectionListener);
        registerBroadcastReceiver();
    }

    @Override // com.here.services.internal.Manager
    public synchronized void disconnect() {
        this.mPendingTasks.clear();
        this.mPlaybackListeners.clear();
        try {
            Connection connection = this.mConnection;
            if (connection != null) {
                this.mContext.unbindService(connection);
                this.mConnection = null;
            }
            BroadcastReceiver broadcastReceiver = this.mPlaybackReceiver;
            if (broadcastReceiver != null) {
                this.mContext.unregisterReceiver(broadcastReceiver);
                this.mPlaybackReceiver = null;
            }
            if (this.mClient != null) {
                try {
                    this.mClient.unBind();
                } catch (RemoteException unused) {
                } finally {
                    this.mClient = null;
                }
            }
        } catch (Exception unused2) {
        } catch (Throwable th) {
            this.mHandlerThread.quit();
            throw th;
        }
        this.mHandlerThread.quit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isBinderAlive() {
        return this.mClient != null && this.mClient.asBinder().isBinderAlive();
    }

    private synchronized void bindService(Manager.ConnectionListener connectionListener) {
        Log.v(TAG, "bindService", new Object[0]);
        if (this.mConnection == null) {
            try {
                ServiceUtil.ServiceInfo serviceInfo = ServiceUtil.getServiceInfo(this.mContext);
                Intent intent = serviceInfo.getIntent();
                intent.setAction(IBoundService.ACTION_BIND_MEASUREMENT_PLAYBACK_SERVICE);
                Connection connection = new Connection(connectionListener);
                this.mConnection = connection;
                if (!OdnpContext.bindService(this.mContext, intent, connection, 64, serviceInfo.isMultiUser())) {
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

    private synchronized boolean postTask(Runnable runnable) {
        if (this.mClient == null) {
            this.mPendingTasks.add(runnable);
            return true;
        }
        if (this.mHandler.post(runnable)) {
            return true;
        }
        Log.e(TAG, "postTask: Handler.post failed", new Object[0]);
        return false;
    }

    private synchronized void registerBroadcastReceiver() {
        if (this.mPlaybackReceiver == null) {
            IntentFilter intentFilter = new IntentFilter(ACTION_PLAYBACK_BEGIN);
            intentFilter.addAction(ACTION_PLAYBACK_END);
            this.mPlaybackReceiver = new PlaybackReceiver();
            this.mContext.registerReceiver(this.mPlaybackReceiver, intentFilter, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleServiceConnected(IMeasurementPlaybackClient iMeasurementPlaybackClient) {
        this.mClient = iMeasurementPlaybackClient;
        if (this.mClient == null) {
            Log.w(TAG, "handleServiceConnected: client is null", new Object[0]);
            return;
        }
        Iterator<Runnable> it2 = this.mPendingTasks.iterator();
        while (it2.hasNext()) {
            if (!this.mHandler.post(it2.next())) {
                Log.e(TAG, "handleServiceConnected: Handler.post failed", new Object[0]);
            }
        }
        this.mPendingTasks.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleServiceDisconnected(IMeasurementPlaybackClient iMeasurementPlaybackClient) {
        if (iMeasurementPlaybackClient != null) {
            if (iMeasurementPlaybackClient.equals(this.mClient)) {
                this.mClient = null;
            }
        }
        disconnect();
    }
}
