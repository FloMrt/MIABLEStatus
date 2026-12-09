package com.dquid.sdk.core;

import java.util.Collection;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class DQSubscribeRequest extends DQCommandRequest {
    DQSubscribeRequest(Vector<Byte> vector, Collection<? extends DQProperty> collection) {
        super(vector, collection);
        this.reqType = DQRequestType.SUBSCRIBE;
    }
}
