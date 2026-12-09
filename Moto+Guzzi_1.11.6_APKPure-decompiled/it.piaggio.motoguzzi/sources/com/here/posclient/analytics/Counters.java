package com.here.posclient.analytics;

import com.here.odnp.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class Counters {
    private static final String TAG = "posclient.analytics.Counters";
    public final int event;

    public interface Handler {
        void onHandlePositioningCounters(PositioningCounters positioningCounters);
    }

    public static void parse(int i, long[] jArr, Handler handler) {
        if (i == 111 || i == 121 || i == 131) {
            handler.onHandlePositioningCounters(new PositioningCounters(i, jArr));
        } else {
            Log.w(TAG, "Unknown tracker event: %d", Integer.valueOf(i));
        }
    }

    protected Counters(int i) {
        this.event = i;
    }
}
