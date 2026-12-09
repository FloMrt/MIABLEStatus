package com.dquid.sdk.core;

import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public abstract class DQRequest {
    private Vector<Byte> packet;
    protected DQRequestType reqType;

    DQRequest(Vector<Byte> vector) {
        this.packet = vector;
    }

    Vector<Byte> getPacket() {
        return this.packet;
    }

    public DQRequestType getRequestType() {
        return this.reqType;
    }
}
