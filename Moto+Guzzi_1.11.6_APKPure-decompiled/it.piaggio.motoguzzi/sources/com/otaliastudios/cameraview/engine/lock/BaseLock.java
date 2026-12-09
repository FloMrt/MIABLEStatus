package com.otaliastudios.cameraview.engine.lock;

import com.otaliastudios.cameraview.engine.action.ActionHolder;
import com.otaliastudios.cameraview.engine.action.BaseAction;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseLock extends BaseAction {
    protected abstract boolean checkIsSupported(ActionHolder actionHolder);

    protected abstract boolean checkShouldSkip(ActionHolder actionHolder);

    protected abstract void onStarted(ActionHolder actionHolder);

    @Override // com.otaliastudios.cameraview.engine.action.BaseAction
    protected final void onStart(ActionHolder actionHolder) {
        super.onStart(actionHolder);
        boolean zCheckShouldSkip = checkShouldSkip(actionHolder);
        if (checkIsSupported(actionHolder) && !zCheckShouldSkip) {
            onStarted(actionHolder);
        } else {
            setState(Integer.MAX_VALUE);
        }
    }
}
