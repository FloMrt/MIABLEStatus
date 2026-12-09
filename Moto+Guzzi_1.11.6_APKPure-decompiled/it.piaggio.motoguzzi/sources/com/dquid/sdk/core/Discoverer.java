package com.dquid.sdk.core;

/* JADX INFO: loaded from: classes.dex */
public abstract class Discoverer {
    public DiscovererListener listener;

    public abstract DQConnectivityType getDQConnectivityType();

    public abstract Integer getIdentifier();

    public abstract void startDiscovering();

    public abstract void stopDiscovering();

    public Discoverer(DiscovererListener discovererListener) {
        this.listener = discovererListener;
    }
}
