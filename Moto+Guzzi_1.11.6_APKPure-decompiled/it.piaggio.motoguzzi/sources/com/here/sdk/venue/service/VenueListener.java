package com.here.sdk.venue.service;

import com.here.sdk.venue.data.VenueModel;
import com.here.sdk.venue.style.VenueStyle;

/* JADX INFO: loaded from: classes4.dex */
public interface VenueListener {
    void onGetVenueCompleted(int i, VenueModel venueModel, boolean z, VenueStyle venueStyle);
}
