package com.here.sdk.search;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface SuggestCallbackExtended {
    void onSuggestExtendedCompleted(SearchError searchError, List<Suggestion> list, ResponseDetails responseDetails);
}
