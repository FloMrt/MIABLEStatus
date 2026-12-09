package com.dquid.dquidpmp2.btrouter.commandreply;

import com.dquid.dquidpmp2.btrouter.BTRouterParser;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class GetDevicesListReply extends BTRouterCommandReply {
    private static final int TOTAL_DEVICE_NUMBER_POSITION = 0;
    private Map<Integer, String> mDevices;

    GetDevicesListReply() {
    }

    GetDevicesListReply(byte[] bArr) {
        super(bArr);
        parseData(bArr);
    }

    public Map<Integer, String> getDevices() {
        return this.mDevices;
    }

    private void parseData(byte[] bArr) {
        byte[] clearDataFromMultipacket;
        if (bArr.length > 8 && (clearDataFromMultipacket = BTRouterParser.getClearDataFromMultipacket(bArr)) != null) {
            int i = clearDataFromMultipacket[0] & 255;
            HashMap map = new HashMap();
            int i2 = 0;
            int i3 = 1;
            while (true) {
                if (i3 >= clearDataFromMultipacket.length && i2 == i) {
                    break;
                }
                int i4 = i3 + 1;
                int i5 = clearDataFromMultipacket[i3] & 255;
                int i6 = i4;
                while (i6 < clearDataFromMultipacket.length && clearDataFromMultipacket[i6] != 0) {
                    i6++;
                }
                i2++;
                map.put(Integer.valueOf(i5), new String(clearDataFromMultipacket, i4, i6 - i4, Charset.forName("UTF-8")));
                i3 = i6 + 1;
            }
            if (map.size() > 0) {
                this.mDevices = map;
            }
            this.mResult = true;
            this.mOverrun = false;
        }
    }
}
