package com.piaggio.bike.ui.device.list;

import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.piaggio.bike.ui.device.adapters.DeviceItem;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceListFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/device/list/OnDeviceClickListener;", "", "onDeviceClick", "", DeviceRequestsHelper.DEVICE_INFO_DEVICE, "Lcom/piaggio/bike/ui/device/adapters/DeviceItem;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OnDeviceClickListener {
    void onDeviceClick(DeviceItem device);
}
