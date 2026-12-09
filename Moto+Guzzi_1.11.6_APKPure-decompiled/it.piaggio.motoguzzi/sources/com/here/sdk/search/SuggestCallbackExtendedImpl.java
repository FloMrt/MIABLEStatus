package com.here.sdk.search;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class SuggestCallbackExtendedImpl extends NativeBase implements SuggestCallbackExtended {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.search.SuggestCallbackExtended
    public native void onSuggestExtendedCompleted(SearchError searchError, List<Suggestion> list, ResponseDetails responseDetails);

    protected SuggestCallbackExtendedImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.search.SuggestCallbackExtendedImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SuggestCallbackExtendedImpl.disposeNativeHandle(j2);
            }
        });
    }
}
