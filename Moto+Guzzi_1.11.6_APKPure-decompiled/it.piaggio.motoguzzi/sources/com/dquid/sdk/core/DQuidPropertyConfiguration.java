package com.dquid.sdk.core;

/* JADX INFO: loaded from: classes.dex */
class DQuidPropertyConfiguration {
    String conversionFormula;
    DQDataType dataType;
    short identifier;
    int payloadLength;
    String visibility;

    private DQuidPropertyConfiguration() {
    }

    DQuidPropertyConfiguration(int i, int i2, DQDataType dQDataType) {
        this.identifier = (short) i;
        this.payloadLength = i2;
        this.dataType = dQDataType;
    }

    DQuidPropertyConfiguration(int i, int i2, int i3) {
        this.identifier = (short) i;
        this.payloadLength = i2;
        this.dataType = DQDataType.values()[i3];
    }

    void setConversionFormula(String str) {
        this.conversionFormula = str;
    }

    void setVisibility(String str) {
        this.visibility = str;
    }
}
