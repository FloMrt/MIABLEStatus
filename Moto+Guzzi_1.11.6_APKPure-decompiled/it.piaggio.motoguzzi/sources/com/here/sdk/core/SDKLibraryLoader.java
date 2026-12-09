package com.here.sdk.core;

import android.util.Log;
import com.here.sdk.core.engine.SDKBuildInformation;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public final class SDKLibraryLoader {
    private static final String TAG = "hsdk-SDKLibraryLoader";
    private static final HashSet<String> loadedLibraries = new HashSet<>();

    public SDKLibraryLoader(String str) {
        if (isLoaded(str)) {
            return;
        }
        loadLibraries(getLibrariesToLoad(str), str);
        Log.i(TAG, "HERESDK Version " + SDKBuildInformation.sdkVersion().versionName);
    }

    public static String[] getLibrariesToLoad(String str) {
        String[] libraryListFromClass = readLibraryListFromClass(str + "LibraryListTest");
        if (libraryListFromClass != null) {
            return libraryListFromClass;
        }
        String str2 = str + "LibraryList";
        String[] libraryListFromClass2 = readLibraryListFromClass(str2);
        if (libraryListFromClass2 != null) {
            return libraryListFromClass2;
        }
        throw new RuntimeException("Failed to retrieve libraries to load from class " + str2);
    }

    static void loadLibraries(String[] strArr, String str) {
        if (isLoaded(str)) {
            return;
        }
        loadedLibraries.add(str);
        for (String str2 : strArr) {
            Log.d(TAG, "Loading shared library: " + str2);
            System.loadLibrary(str2);
        }
    }

    private static String[] readLibraryListFromClass(String str) {
        boolean z = false;
        try {
            Class<?> cls = Class.forName("com.here.sdk.core." + str);
            Log.i(TAG, "Reading library list");
            z = true;
            return (String[]) cls.getField("LIBRARIES_TO_LOAD").get(null);
        } catch (Exception e) {
            if (z) {
                Log.e(TAG, "Failed to read library list", e);
            }
            return null;
        }
    }

    private static boolean isLoaded(String str) {
        boolean zContains = loadedLibraries.contains(str);
        if (zContains) {
            Log.d(TAG, "Libraries listed for " + str + " are already loaded");
        }
        return zContains;
    }
}
