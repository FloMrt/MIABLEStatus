package com.here.sdk.venue.control;

/* JADX INFO: loaded from: classes4.dex */
public final class VenueException extends Exception {
    public final VenueErrorCode error;

    public VenueException(VenueErrorCode venueErrorCode) {
        super(venueErrorCode.toString());
        this.error = venueErrorCode;
    }
}
