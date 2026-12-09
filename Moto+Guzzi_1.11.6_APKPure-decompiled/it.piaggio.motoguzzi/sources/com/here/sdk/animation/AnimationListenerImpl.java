package com.here.sdk.animation;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
class AnimationListenerImpl extends NativeBase implements AnimationListener {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    @Override // com.here.sdk.animation.AnimationListener
    public native void onAnimationStateChanged(AnimationState animationState);

    protected AnimationListenerImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.animation.AnimationListenerImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                AnimationListenerImpl.disposeNativeHandle(j2);
            }
        });
    }
}
