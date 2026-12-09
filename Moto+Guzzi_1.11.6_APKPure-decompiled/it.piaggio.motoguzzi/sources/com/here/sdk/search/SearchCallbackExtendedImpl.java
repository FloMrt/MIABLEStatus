package com.here.sdk.search;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class SearchCallbackExtendedImpl extends NativeBase implements SearchCallbackExtended {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.search.SearchCallbackExtended
    public native void onSearchExtendedCompleted(SearchError searchError, List<Place> list, ResponseDetails responseDetails);

    protected SearchCallbackExtendedImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.search.SearchCallbackExtendedImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SearchCallbackExtendedImpl.disposeNativeHandle(j2);
            }
        });
    }
}
