package com.here.sdk.mapview;

/* JADX INFO: loaded from: classes4.dex */
public interface MapViewLifecycleListener {
    void onAttach(MapViewBase mapViewBase);

    void onDestroy();

    void onDetach(MapViewBase mapViewBase);

    void onPause();

    void onResume();
}
