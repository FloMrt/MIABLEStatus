package com.here.sdk.venue.threading;

/* JADX INFO: loaded from: classes4.dex */
interface VenueThreads {
    void createThread(String str, VenueRunnable venueRunnable);

    void postToMainThread(VenueRunnable venueRunnable);
}
