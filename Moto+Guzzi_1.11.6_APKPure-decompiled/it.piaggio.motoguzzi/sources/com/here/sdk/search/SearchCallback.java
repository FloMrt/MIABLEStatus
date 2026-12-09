package com.here.sdk.search;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface SearchCallback {
    void onSearchCompleted(SearchError searchError, List<Place> list);
}
