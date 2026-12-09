package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class DataAttributesAccessor extends NativeBase implements DataAttributesBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public native void addOrReplace(String str, double d);

    public native void addOrReplace(String str, float f);

    public native void addOrReplace(String str, long j);

    public native void addOrReplace(String str, DataAttributeValue dataAttributeValue);

    public native void addOrReplace(String str, String str2);

    public native void addOrReplace(String str, boolean z);

    @Override // com.here.sdk.mapview.datasource.DataAttributesBase
    public native String getAsString(String str);

    @Override // com.here.sdk.mapview.datasource.DataAttributesBase
    public native List<String> getAttributeNames();

    @Override // com.here.sdk.mapview.datasource.DataAttributesBase
    public native Boolean getBoolean(String str);

    @Override // com.here.sdk.mapview.datasource.DataAttributesBase
    public native Double getDouble(String str);

    @Override // com.here.sdk.mapview.datasource.DataAttributesBase
    public native Float getFloat(String str);

    @Override // com.here.sdk.mapview.datasource.DataAttributesBase
    public native Long getInt64(String str);

    @Override // com.here.sdk.mapview.datasource.DataAttributesBase
    public native String getString(String str);

    @Override // com.here.sdk.mapview.datasource.DataAttributesBase
    public native DataAttributeValue getValue(String str);

    @Override // com.here.sdk.mapview.datasource.DataAttributesBase
    public native DataAttributeValue.ValueType getValueType(String str);

    public native void remove(String str);

    public native void removeAll();

    protected DataAttributesAccessor(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.DataAttributesAccessor.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                DataAttributesAccessor.disposeNativeHandle(j2);
            }
        });
    }
}
