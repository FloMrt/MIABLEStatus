package com.here.sdk.core;

import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes4.dex */
final class InetAddressConverter {
    InetAddressConverter() {
    }

    static InetAddress convertFromInternal(InetAddressInternal inetAddressInternal) {
        try {
            return InetAddress.getByName(inetAddressInternal.address);
        } catch (UnknownHostException e) {
            e.printStackTrace();
            return null;
        }
    }

    static InetAddressInternal convertToInternal(InetAddress inetAddress) {
        return new InetAddressInternal(inetAddress.getHostAddress());
    }
}
