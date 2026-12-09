package com.dquid.dquidpmp2.btrouter.event;

import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothStatus extends BTRouterEvent {
    private static final int CONNECTIONS_DATA_POSITION = 4;
    private static final int COUNTER_DATA_POSITION = 6;
    private static final int CURR_CONFIG_DATA_POSITION = 7;
    private static final int MODE_DATA_POSITION = 3;
    private int mConnections;
    private int mCounter;
    private int mCurrentConfiguration;
    private int mMode;

    BluetoothStatus() {
    }

    BluetoothStatus(byte[] bArr) {
        super(bArr);
        parseData(bArr);
    }

    public int getCurrentConfiguration() {
        return this.mCurrentConfiguration;
    }

    public int getCounter() {
        return this.mCounter;
    }

    public int getConnections() {
        return this.mConnections;
    }

    public int getMode() {
        return this.mMode;
    }

    private void parseData(byte[] bArr) {
        if (bArr.length != 8) {
            return;
        }
        this.mMode = 3 & bArr[3];
        this.mConnections = bArr[4] & 7;
        this.mCounter = bArr[6] & Ascii.SI;
        this.mCurrentConfiguration = bArr[7] & 255;
    }
}
