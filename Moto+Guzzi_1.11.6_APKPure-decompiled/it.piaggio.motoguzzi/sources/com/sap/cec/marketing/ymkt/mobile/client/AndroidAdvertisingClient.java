package com.sap.cec.marketing.ymkt.mobile.client;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public class AndroidAdvertisingClient implements Callable<String> {
    private Context context;

    public AndroidAdvertisingClient(Context context) {
        this.context = context;
    }

    public static String getAndroidAdvertisingId(Context context) {
        AdvertisingIdClient.Info advertisingIdInfo;
        try {
            advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
        } catch (GooglePlayServicesNotAvailableException e) {
            Log.d("ServiceNotAvailable", e.getMessage());
            advertisingIdInfo = null;
        } catch (GooglePlayServicesRepairableException e2) {
            Log.d("GooglePalyServException", e2.getMessage());
            advertisingIdInfo = null;
        } catch (IOException e3) {
            Log.d("IOException", e3.getMessage());
            advertisingIdInfo = null;
        }
        return advertisingIdInfo.getId();
    }

    @Override // java.util.concurrent.Callable
    public String call() throws Exception {
        AdvertisingIdClient.Info advertisingIdInfo;
        try {
            advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.context);
        } catch (GooglePlayServicesNotAvailableException e) {
            Log.d("ServiceNotAvailable", e.getMessage());
            advertisingIdInfo = null;
        } catch (GooglePlayServicesRepairableException e2) {
            Log.d("GooglePalyServException", e2.getMessage());
            advertisingIdInfo = null;
        } catch (IOException e3) {
            Log.d("IOException", e3.getMessage());
            advertisingIdInfo = null;
        }
        return advertisingIdInfo.getId();
    }
}
