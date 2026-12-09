package com.here.sdk.search;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
public interface SuggestCallback {
    void onSuggestCompleted(SearchError searchError, List<Suggestion> list);
}
