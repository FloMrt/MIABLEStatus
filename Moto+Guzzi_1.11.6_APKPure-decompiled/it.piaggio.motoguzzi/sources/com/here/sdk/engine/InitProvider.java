package com.here.sdk.engine;

import android.content.Context;
import android.util.Log;
import com.here.sdk.core.SDKLibraryLoader;
import com.here.sdk.core.engine.ApplicationUtilsInitializer;
import com.here.sdk.core.engine.PlatformUtilsInitializer;
import com.here.sdk.core.threading.ThreadingInitializer;

/* JADX INFO: loaded from: classes4.dex */
public class InitProvider {
    private static final String CLASS_WITH_LIBRARY_LIST_SUFFIX = "SDK";
    private static final String TAG = "hsdk-InitProvider";
    private static SDKLibraryLoader mLibraryLoader = null;
    private static boolean mSdkInternalsIsInitialized = false;

    public static void initialize(Context context) {
        if (mSdkInternalsIsInitialized) {
            return;
        }
        mSdkInternalsIsInitialized = true;
        Log.d(TAG, "Initializing platform modules");
        PlatformUtilsInitializer.startAsyncPathLoader(context);
        if (mLibraryLoader == null) {
            mLibraryLoader = new SDKLibraryLoader(CLASS_WITH_LIBRARY_LIST_SUFFIX);
        }
        initializeSDK(context);
    }

    static void loadSDK(String str) {
        try {
            SDKLibraryLoader.class.getMethod("loadLibraries", String[].class, String.class).invoke(null, new String[]{str}, CLASS_WITH_LIBRARY_LIST_SUFFIX);
        } catch (Exception unused) {
            Log.w(TAG, "Failed to invoke default method to load library.");
            System.loadLibrary(str);
        }
    }

    static void initializeSDK(Context context) {
        ThreadingInitializer.initialize();
        NetworkingInitializer.initialize(context);
        PlatformUtilsInitializer.initialize(context);
        ApplicationUtilsInitializer.initialize(context);
        CompleteInitialization.completed();
    }
}
