package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class DataAttributeValue extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long make(double d);

    private static native long make(float f);

    private static native long make(long j);

    private static native long make(String str);

    private static native long make(List<DataAttributeValue> list);

    private static native long make(boolean z);

    public native List<DataAttributeValue> getArray();

    public native String getAsString();

    public native Boolean getBoolean();

    public native Double getDouble();

    public native Float getFloat();

    public native Long getInt64();

    public native String getString();

    public native ValueType getType();

    public enum ValueType {
        STRING(0),
        INT64(1),
        FLOAT(2),
        DOUBLE(3),
        BOOLEAN(4),
        ARRAY(5);

        public final int value;

        ValueType(int i) {
            this.value = i;
        }
    }

    public DataAttributeValue(String str) {
        this(make(str), null);
        cacheThisInstance();
    }

    public DataAttributeValue(long j) {
        this(make(j), null);
        cacheThisInstance();
    }

    public DataAttributeValue(float f) {
        this(make(f), null);
        cacheThisInstance();
    }

    public DataAttributeValue(double d) {
        this(make(d), null);
        cacheThisInstance();
    }

    public DataAttributeValue(boolean z) {
        this(make(z), null);
        cacheThisInstance();
    }

    public DataAttributeValue(List<DataAttributeValue> list) {
        this(make(list), null);
        cacheThisInstance();
    }

    protected DataAttributeValue(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.DataAttributeValue.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                DataAttributeValue.disposeNativeHandle(j2);
            }
        });
    }
}
