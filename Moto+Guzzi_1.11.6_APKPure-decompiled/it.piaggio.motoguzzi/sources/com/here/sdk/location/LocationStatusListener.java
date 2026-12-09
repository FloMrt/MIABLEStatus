package com.here.sdk.location;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface LocationStatusListener {
    void onFeaturesNotAvailable(List<LocationFeature> list);

    void onStatusChanged(LocationEngineStatus locationEngineStatus);
}
