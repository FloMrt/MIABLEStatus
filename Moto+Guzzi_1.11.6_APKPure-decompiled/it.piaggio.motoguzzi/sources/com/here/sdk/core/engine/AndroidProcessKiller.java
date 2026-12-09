package com.here.sdk.core.engine;

import android.os.Process;

/* JADX INFO: loaded from: classes4.dex */
class AndroidProcessKiller implements ProcessKiller {
    AndroidProcessKiller() {
    }

    @Override // com.here.sdk.core.engine.ProcessKiller
    public void killProcess(int i) {
        Process.killProcess(i);
    }
}
