package com.here.sdk.venue.data;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class Property extends NativeBase {
    private native void cacheThisInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    private static native long fromBool(boolean z);

    private static native long fromInt(int i);

    private static native long fromString(String str);

    public native int getInt();

    public native String getString();

    public native PropertyType getType();

    public native boolean isBool();

    public enum PropertyType {
        BOOL(0),
        INT(1),
        STRING(2);

        public final int value;

        PropertyType(int i) {
            this.value = i;
        }
    }

    Property(boolean z) {
        this(fromBool(z), null);
        cacheThisInstance();
    }

    Property(int i) {
        this(fromInt(i), null);
        cacheThisInstance();
    }

    Property(String str) {
        this(fromString(str), null);
        cacheThisInstance();
    }

    protected Property(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.venue.data.Property.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                Property.disposeNativeHandle(j2);
            }
        });
    }
}
