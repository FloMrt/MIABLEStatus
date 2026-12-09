package com.here.sdk.mapview.datasource;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class DataAttributesBuilder extends NativeBase {
    private static native long create();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native DataAttributes build();

    public native DataAttributesBuilder with(String str, double d);

    public native DataAttributesBuilder with(String str, float f);

    public native DataAttributesBuilder with(String str, long j);

    public native DataAttributesBuilder with(String str, DataAttributeValue dataAttributeValue);

    public native DataAttributesBuilder with(String str, String str2);

    public native DataAttributesBuilder with(String str, boolean z);

    public DataAttributesBuilder() {
        this(create(), null);
    }

    protected DataAttributesBuilder(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.DataAttributesBuilder.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                DataAttributesBuilder.disposeNativeHandle(j2);
            }
        });
    }
}
