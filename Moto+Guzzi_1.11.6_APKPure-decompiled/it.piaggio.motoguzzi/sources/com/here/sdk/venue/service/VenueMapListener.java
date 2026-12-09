package com.here.sdk.venue.service;

import com.here.sdk.venue.data.VenueModel;
import com.here.sdk.venue.style.VenueStyle;

/* JADX INFO: loaded from: classes4.dex */
public interface VenueMapListener {
    void onGetVenueCompleted(String str, VenueModel venueModel, boolean z, VenueStyle venueStyle);
}
