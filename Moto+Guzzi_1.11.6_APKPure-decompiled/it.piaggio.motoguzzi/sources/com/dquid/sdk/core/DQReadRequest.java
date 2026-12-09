package com.dquid.sdk.core;

import java.util.Collection;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class DQReadRequest extends DQCommandRequest {
    DQReadRequest(Vector<Byte> vector, Collection<? extends DQProperty> collection) {
        super(vector, collection);
        this.reqType = DQRequestType.READ;
    }
}
