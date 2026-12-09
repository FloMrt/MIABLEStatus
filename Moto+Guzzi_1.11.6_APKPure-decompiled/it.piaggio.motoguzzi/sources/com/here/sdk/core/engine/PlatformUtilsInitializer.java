package com.here.sdk.core.engine;

import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public final class PlatformUtilsInitializer {
    private static Future<String> mFutureCacheDir;
    private static Future<String> mFutureFilesDir;
    private static ExecutorService mExecutorService = Executors.newFixedThreadPool(2);
    private static final String LOG_TAG = "PlatformUtilsInitializer";

    /* JADX INFO: Access modifiers changed from: private */
    interface PathRetrieval {
        String getPath();
    }

    public static void startAsyncPathLoader(final Context context) {
        if (mFutureCacheDir != null) {
            SDKLogger.warn(LOG_TAG, "Attempt to call PlatformUtilsInitializer.startAsyncPathLoader() twice is detected, skipping.");
            return;
        }
        mFutureFilesDir = mExecutorService.submit(new Callable() { // from class: com.here.sdk.core.engine.PlatformUtilsInitializer$$ExternalSyntheticLambda2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return PlatformUtilsInitializer.getFilesPathRetrieval(context).getPath();
            }
        });
        mFutureCacheDir = mExecutorService.submit(new Callable() { // from class: com.here.sdk.core.engine.PlatformUtilsInitializer$$ExternalSyntheticLambda3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return PlatformUtilsInitializer.getCachePathRetrieval(context).getPath();
            }
        });
        mExecutorService.shutdown();
    }

    public static void initialize(Context context) {
        PlatformUtils.setPlatformInformation(new PlatformUtils.PlatformInformation("Android", Build.VERSION.RELEASE, getDirectoryFromFuture(mFutureFilesDir, getFilesPathRetrieval(context)), getDirectoryFromFuture(mFutureCacheDir, getCachePathRetrieval(context))));
        AndroidAssetsLoader androidAssetsLoader = new AndroidAssetsLoader(context);
        PlatformUtils.setAssetsLoader("core", androidAssetsLoader);
        PlatformUtils.setAssetsLoader("mapview-harp", androidAssetsLoader);
        PlatformUtils.setAssetsLoader(NotificationCompat.CATEGORY_NAVIGATION, androidAssetsLoader);
        PlatformUtils.setAssetsLoader("traffic-broadcast", androidAssetsLoader);
        PlatformUtils.setConnectivityStatusNotifier(AndroidConnectivityStatusNotifier.make(context));
        PlatformUtils.setDnsChangeNotifier(AndroidDnsChangeNotifier.make(context));
        PlatformUtils.setLocaleFactory(new AndroidLocaleFactory());
        PlatformUtils.setProcessKiller(new AndroidProcessKiller());
        PlatformUtils.setOptionalModulesInitializer(new AndroidOptionalModulesInitializer());
        PlatformUtils.setCAresInitialiserBridge(new AndroidCAresInitialiserBridge());
        PlatformUtils.setAndroidContext(context);
        PlatformUtils.setDeviceIdStorageImpl(new AndroidDeviceIdStorage());
        mExecutorService = null;
    }

    private static String getDirectoryFromFuture(Future<String> future, PathRetrieval pathRetrieval) {
        if (future == null) {
            SDKLogger.warn(LOG_TAG, "Cache and file paths are not initialized. The HERE SDK is calling PlatformUtilsInitializer.startAsyncPathLoader() to asynchronously initialize the paths in background. Consider to call this earlier to speed up start-up time.");
            return pathRetrieval.getPath();
        }
        try {
            return future.get();
        } catch (InterruptedException | ExecutionException e) {
            SDKLogger.warn(LOG_TAG, "Failed to retrieve directory path in background thread, falling back to sync approach Error:" + e.toString());
            return pathRetrieval.getPath();
        }
    }

    private static PathRetrieval getFilesPathRetrieval(final Context context) {
        return new PathRetrieval() { // from class: com.here.sdk.core.engine.PlatformUtilsInitializer$$ExternalSyntheticLambda1
            @Override // com.here.sdk.core.engine.PlatformUtilsInitializer.PathRetrieval
            public final String getPath() {
                return context.getFilesDir().getAbsolutePath();
            }
        };
    }

    private static PathRetrieval getCachePathRetrieval(final Context context) {
        return new PathRetrieval() { // from class: com.here.sdk.core.engine.PlatformUtilsInitializer$$ExternalSyntheticLambda0
            @Override // com.here.sdk.core.engine.PlatformUtilsInitializer.PathRetrieval
            public final String getPath() {
                return context.getCacheDir().getPath();
            }
        };
    }

    private PlatformUtilsInitializer() {
    }
}
