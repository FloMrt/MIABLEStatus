package com.here.sdk.mapview.datasource;

import com.here.NativeBase;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class DataAttributesBaseImpl extends NativeBase implements DataAttributesBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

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

    protected DataAttributesBaseImpl(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.mapview.datasource.DataAttributesBaseImpl.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                DataAttributesBaseImpl.disposeNativeHandle(j2);
            }
        });
    }
}
