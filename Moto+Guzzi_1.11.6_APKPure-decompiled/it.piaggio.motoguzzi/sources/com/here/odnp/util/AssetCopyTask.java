package com.here.odnp.util;

import android.content.Context;
import android.os.AsyncTask;
import android.os.ConditionVariable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class AssetCopyTask extends AsyncTask<OdnpAssetManager.Asset[], Void, Boolean> {
    private static final String TAG = "CopyTask";
    private final WeakReference<Context> mContext;
    private final OdnpAssetManager.AsyncCopyListener mListener;
    private final ConditionVariable mLock = new ConditionVariable();

    public AssetCopyTask(Context context, OdnpAssetManager.AsyncCopyListener asyncCopyListener) {
        this.mContext = new WeakReference<>(context);
        this.mListener = asyncCopyListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public Boolean doInBackground(OdnpAssetManager.Asset[]... assetArr) {
        boolean zValueOf;
        Thread.currentThread().setName("CopyTask:AMGR");
        try {
            Log.v(TAG, "doInBackground: start", new Object[0]);
            Context context = this.mContext.get();
            if (context == null) {
                Log.v(TAG, "doInBackground: Context no longer available", new Object[0]);
                zValueOf = false;
                Log.v(TAG, "doInBackground: end", new Object[0]);
            } else {
                boolean zCopyAsset = true;
                for (OdnpAssetManager.Asset asset : assetArr[0]) {
                    zCopyAsset &= OdnpAssetManager.copyAsset(context, asset);
                    if (isCancelled()) {
                        Log.v(TAG, "doInBackground: Cancelled", new Object[0]);
                        zValueOf = false;
                        Log.v(TAG, "doInBackground: end", new Object[0]);
                    }
                }
                zValueOf = Boolean.valueOf(zCopyAsset);
                Log.v(TAG, "doInBackground: end", new Object[0]);
            }
            return zValueOf;
        } finally {
            Log.v(TAG, "doInBackground: end", new Object[0]);
            this.mLock.open();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(Boolean bool) {
        this.mListener.asyncCopyFinished(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onCancelled(Boolean bool) {
        this.mListener.asyncCopyFinished(false);
    }

    public void cancel() {
        super.cancel(false);
    }

    public AssetCopyTask start(OdnpAssetManager.Asset[] assetArr) {
        executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, assetArr);
        return this;
    }

    public void waitForCompletion() {
        this.mLock.block();
    }

    public boolean waitForCompletion(long j) {
        return this.mLock.block(j);
    }
}
