package com.here.sdk.venue.control;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.InputDeviceCompat;

/* JADX INFO: loaded from: classes4.dex */
public enum VenueErrorCode {
    NO_NETWORK(1),
    NO_META_DATA_FOUND(2),
    HRN_MISSING(3),
    HRN_MISMATCH(4),
    NO_DEFAULT_COLLECTION(5),
    MAP_ID_NOT_FOUND(6),
    MAP_DATA_INCORRECT(7),
    NO_MAP_IN_COLLECTION(8),
    BAD_REQUEST(400),
    TOKEN_INVALID(TypedValues.CycleType.TYPE_CURVE_FIT),
    NOT_FOUND(404),
    INTERNAL_SERVER_ERROR(500),
    SERVICE_UNAVAILABLE(TypedValues.PositionType.TYPE_DRAWPATH),
    PAYLOAD_TOO_LARGE(InputDeviceCompat.SOURCE_DPAD);

    public final int value;

    VenueErrorCode(int i) {
        this.value = i;
    }
}
