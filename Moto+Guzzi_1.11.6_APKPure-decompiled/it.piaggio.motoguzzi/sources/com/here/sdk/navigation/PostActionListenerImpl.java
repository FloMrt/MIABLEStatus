package com.here.sdk.navigation;

import com.here.NativeBase;
import com.here.sdk.routing.PostAction;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class PostActionListenerImpl extends NativeBase implements PostActionListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.navigation.PostActionListener
    public native void onPostActions(List<PostAction> list);

    protected PostActionListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.navigation.PostActionListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                PostActionListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
