package com.here.sdk.search;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface PlaceIdSearchCallback {
    void onPlaceIdSearchCompleted(SearchError searchError, Place place);
}
