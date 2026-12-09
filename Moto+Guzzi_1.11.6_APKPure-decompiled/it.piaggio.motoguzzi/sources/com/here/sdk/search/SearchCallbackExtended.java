package com.here.sdk.search;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface SearchCallbackExtended {
    void onSearchExtendedCompleted(SearchError searchError, List<Place> list, ResponseDetails responseDetails);
}
