package com.here.odnp.posclient.upload;

import android.content.Context;
import com.here.odnp.config.OdnpConfigStatic;
import com.here.odnp.posclient.PosClientManager;
import com.here.odnp.util.Log;
import com.here.posclient.upload.UploadListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class UploadProxy implements UploadListener {
    private static final String TAG = "odnp.posclient.upload.UploadProxy";
    private final WeakReference<Context> mContextRef;
    private final WeakReference<PosClientManager> mPosClientManager;
    private ArrayList<UploadListener> mUploadListenerList = new ArrayList<>();
    private IUploadScheduler mUploadScheduler;

    public UploadProxy(Context context, PosClientManager posClientManager) {
        this.mContextRef = new WeakReference<>(context);
        this.mPosClientManager = new WeakReference<>(posClientManager);
    }

    public void subscribe(UploadListener uploadListener) {
        this.mUploadListenerList.add(uploadListener);
        Log.d(TAG, "subscribe, listeners: %d", Integer.valueOf(this.mUploadListenerList.size()));
    }

    public void unsubscribe(UploadListener uploadListener) {
        this.mUploadListenerList.remove(uploadListener);
        Log.d(TAG, "unsubscribe, listeners: %d", Integer.valueOf(this.mUploadListenerList.size()));
    }

    public void open() {
        Log.d(TAG, "open called", new Object[0]);
        if (this.mUploadScheduler != null) {
            Log.e(TAG, "open: Upload scheduler already exists.", new Object[0]);
            return;
        }
        int i = AnonymousClass1.$SwitchMap$com$here$odnp$config$OdnpConfigStatic$UploadSchedulingStrategy[OdnpConfigStatic.UPLOAD_SCHEDULING.ordinal()];
        if (i == 1) {
            this.mUploadScheduler = TimerUploadStrategy.getUploadScheduler(this.mPosClientManager.get());
        } else if (i == 2) {
            this.mUploadScheduler = JobUploadStrategy.getUploadScheduler();
        } else {
            Log.v(TAG, "open: upload disabled", new Object[0]);
            this.mContextRef.clear();
        }
    }

    /* JADX INFO: renamed from: com.here.odnp.posclient.upload.UploadProxy$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$here$odnp$config$OdnpConfigStatic$UploadSchedulingStrategy;

        static {
            int[] iArr = new int[OdnpConfigStatic.UploadSchedulingStrategy.values().length];
            $SwitchMap$com$here$odnp$config$OdnpConfigStatic$UploadSchedulingStrategy = iArr;
            try {
                iArr[OdnpConfigStatic.UploadSchedulingStrategy.Timer.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$here$odnp$config$OdnpConfigStatic$UploadSchedulingStrategy[OdnpConfigStatic.UploadSchedulingStrategy.JobService.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$here$odnp$config$OdnpConfigStatic$UploadSchedulingStrategy[OdnpConfigStatic.UploadSchedulingStrategy.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void close() {
        Log.d(TAG, "close called", new Object[0]);
        IUploadScheduler iUploadScheduler = this.mUploadScheduler;
        if (iUploadScheduler != null) {
            iUploadScheduler.close();
            this.mUploadScheduler = null;
        }
    }

    @Override // com.here.posclient.upload.UploadListener
    public void onUploaded() {
        Context context;
        if (this.mUploadScheduler != null && (context = this.mContextRef.get()) != null) {
            this.mUploadScheduler.dataUploaded(context);
        }
        Iterator<UploadListener> it2 = this.mUploadListenerList.iterator();
        while (it2.hasNext()) {
            it2.next().onUploaded();
        }
    }

    @Override // com.here.posclient.upload.UploadListener
    public void onUploadFailed() {
        Iterator<UploadListener> it2 = this.mUploadListenerList.iterator();
        while (it2.hasNext()) {
            it2.next().onUploadFailed();
        }
    }

    @Override // com.here.posclient.upload.UploadListener
    public void onUploadDataAvailable(int i) {
        if (this.mUploadScheduler == null) {
            Log.e(TAG, "onUploadDataAvailable: upload disabled", new Object[0]);
            return;
        }
        Context context = this.mContextRef.get();
        if (context != null) {
            Log.d(TAG, "onUploadAvailable, delay %d secs", Integer.valueOf(i));
            this.mUploadScheduler.schedule(context, i);
        }
    }
}
