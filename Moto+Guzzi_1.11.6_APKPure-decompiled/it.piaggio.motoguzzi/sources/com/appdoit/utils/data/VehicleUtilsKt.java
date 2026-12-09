package com.appdoit.utils.data;

import kotlin.Metadata;

/* JADX INFO: compiled from: VehicleUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0019\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"getBitValue", "", "position", "(ILjava/lang/Integer;)I", "appdoitUtils_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VehicleUtilsKt {
    public static final int getBitValue(int i, Integer num) {
        if (num == null) {
            return 0;
        }
        return (i >> num.intValue()) & 1;
    }
}
