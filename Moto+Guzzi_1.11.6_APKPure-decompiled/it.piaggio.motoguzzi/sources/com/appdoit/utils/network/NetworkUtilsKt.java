package com.appdoit.utils.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0003\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0002¨\u0006\u0006"}, d2 = {"networkCapabilities", "Landroid/net/NetworkCapabilities;", "Landroid/content/Context;", "isMobileNetwork", "", "hasConnectivity", "appdoitUtils_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class NetworkUtilsKt {
    private static final NetworkCapabilities networkCapabilities(Context context) {
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return null;
        }
        return connectivityManager.getNetworkCapabilities(activeNetwork);
    }

    public static final boolean isMobileNetwork(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        NetworkCapabilities networkCapabilities = networkCapabilities(context);
        if (networkCapabilities != null) {
            return networkCapabilities.hasTransport(0);
        }
        return false;
    }

    public static final boolean hasConnectivity(Context context) {
        NetworkCapabilities networkCapabilities;
        Intrinsics.checkNotNullParameter(context, "<this>");
        NetworkCapabilities networkCapabilities2 = networkCapabilities(context);
        return networkCapabilities2 != null && networkCapabilities2.hasCapability(12) && (networkCapabilities = networkCapabilities(context)) != null && networkCapabilities.hasCapability(16);
    }
}
