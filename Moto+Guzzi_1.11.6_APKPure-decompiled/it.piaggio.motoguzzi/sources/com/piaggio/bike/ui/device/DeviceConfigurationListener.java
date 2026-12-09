package com.piaggio.bike.ui.device;

import com.dquid.dquidpmp2.btrouter.event.InquiryEntry;

/* JADX INFO: loaded from: classes4.dex */
public interface DeviceConfigurationListener {
    void openAssociatedDevice(String name, int tableRow);

    void openNotAssociatedDevice(InquiryEntry inquiryEntry);
}
