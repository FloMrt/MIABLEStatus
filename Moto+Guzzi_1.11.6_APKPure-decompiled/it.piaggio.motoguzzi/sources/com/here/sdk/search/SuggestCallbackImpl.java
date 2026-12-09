package com.here.sdk.search;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class SuggestCallbackImpl extends NativeBase implements SuggestCallback {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.search.SuggestCallback
    public native void onSuggestCompleted(SearchError searchError, List<Suggestion> list);

    protected SuggestCallbackImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.search.SuggestCallbackImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                SuggestCallbackImpl.disposeNativeHandle(j2);
            }
        });
    }
}
