package com.dquid.sdk.core;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
class TestDiscoverer extends Discoverer {
    @Override // com.dquid.sdk.core.Discoverer
    public DQConnectivityType getDQConnectivityType() {
        return null;
    }

    @Override // com.dquid.sdk.core.Discoverer
    public void startDiscovering() {
    }

    @Override // com.dquid.sdk.core.Discoverer
    public void stopDiscovering() {
    }

    TestDiscoverer(DiscovererListener discovererListener) {
        super(discovererListener);
    }

    @Override // com.dquid.sdk.core.Discoverer
    public Integer getIdentifier() {
        return 0;
    }

    public static void discoverNewUnit(final String str, int i) {
        new Timer().schedule(new TimerTask() { // from class: com.dquid.sdk.core.TestDiscoverer.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                CoreLogic.MAIN_INSTANCE.onDQUnitDiscovered(str, new TestHardwareIdentifier(str));
            }
        }, i);
    }
}
