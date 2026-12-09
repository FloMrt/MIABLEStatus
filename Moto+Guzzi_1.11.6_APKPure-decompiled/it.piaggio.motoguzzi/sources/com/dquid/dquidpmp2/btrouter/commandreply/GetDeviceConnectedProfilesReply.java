package com.dquid.dquidpmp2.btrouter.commandreply;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class GetDeviceConnectedProfilesReply extends BTRouterCommandReply {
    private static final int PHONE_POSITION = 6;
    private static final int PROFILES_MASK_POSITION = 4;
    private static final int ROLE_POSITION = 5;
    private int mPhone;
    private List<Integer> mProfiles;
    private int mRole;

    private int maskForProfile(int i) {
        return (1 << i) & 255;
    }

    GetDeviceConnectedProfilesReply() {
    }

    GetDeviceConnectedProfilesReply(byte[] bArr) {
        super(bArr);
        parseData(bArr);
    }

    public List<Integer> getProfiles() {
        return this.mProfiles;
    }

    public int getRole() {
        return this.mRole;
    }

    public int getPhone() {
        return this.mPhone;
    }

    private void parseData(byte[] bArr) {
        if (bArr.length != 8) {
            return;
        }
        int i = bArr[4] & 255;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 7; i2++) {
            if ((maskForProfile(i2) & i) != 0) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        this.mProfiles = arrayList;
        this.mRole = bArr[5] & 255;
        this.mPhone = bArr[6] & 255;
    }
}
