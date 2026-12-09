package com.dquid.sdk.core;

import java.util.Collection;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public abstract class DQCommandRequest extends DQRequest {
    private Collection<? extends DQProperty> properties;

    DQCommandRequest(Vector<Byte> vector, Collection<? extends DQProperty> collection) {
        super(vector);
        this.properties = collection;
    }

    public Collection<? extends DQProperty> getProperties() {
        return this.properties;
    }
}
