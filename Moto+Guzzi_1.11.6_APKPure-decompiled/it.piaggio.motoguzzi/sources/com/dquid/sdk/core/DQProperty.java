package com.dquid.sdk.core;

/* JADX INFO: loaded from: classes.dex */
public class DQProperty {
    private static final String TAG = "DQProperty";
    protected DQUnit dquidUnit;
    private String name;
    protected DQDataType readDataType;
    protected boolean readable;
    protected String um;
    protected boolean writable;
    protected DQDataType writeDataType;

    void setName(String str) {
        this.name = str;
    }

    DQUnit getDquidUnit() {
        return this.dquidUnit;
    }

    public String getName() {
        return this.name;
    }

    public String getUm() {
        return this.um;
    }

    public DQDataType getReadDataType() {
        return this.readDataType;
    }

    public DQDataType getWriteDataType() {
        return this.writeDataType;
    }

    public boolean isReadable() {
        return this.readable;
    }

    public boolean isWritable() {
        return this.writable;
    }

    public boolean isAvailable() {
        return this.dquidUnit.connected;
    }

    private DQProperty() {
    }

    DQProperty(DQUnit dQUnit, String str) {
        this.dquidUnit = dQUnit;
        this.name = str;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DQProperty)) {
            return false;
        }
        DQProperty dQProperty = (DQProperty) obj;
        return this.name.equals(dQProperty.getName()) && getReadDataType() == dQProperty.getReadDataType() && getWriteDataType() == dQProperty.getWriteDataType() && isReadable() == dQProperty.isReadable() && isWritable() == dQProperty.isWritable() && this.um.equals(dQProperty.um) && this.dquidUnit.equals(dQProperty.dquidUnit);
    }
}
