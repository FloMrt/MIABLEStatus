package com.sap.cec.marketing.ymkt.mobile.tracker.model;

import com.sap.cec.marketing.ymkt.mobile.callback.InteractionCallback;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseTracker {
    public abstract void execute();

    public abstract void execute(InteractionCallback interactionCallback);
}
