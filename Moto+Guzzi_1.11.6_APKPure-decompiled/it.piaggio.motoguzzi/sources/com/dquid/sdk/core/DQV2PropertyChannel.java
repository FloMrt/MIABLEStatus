package com.dquid.sdk.core;

import com.dquid.sdk.utils.DQLog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class DQV2PropertyChannel {
    private static final String CHANNEL_ENDIANNESS_KEY = "endian";
    private static final String CHANNEL_ID_KEY = "id";
    private static final String CHANNEL_TYPE_KEY = "type";
    private static final String TAG = "DQV2PropertyChannel";
    DQV2Channel channel;
    JSONObject configuration;

    DQV2PropertyChannel(DQV2Channel dQV2Channel, JSONObject jSONObject) {
        this.channel = dQV2Channel;
        this.configuration = jSONObject;
    }

    static DQV2PropertyChannel createPropertyChannel(JSONObject jSONObject) {
        int i;
        int i2;
        if (jSONObject == null) {
            return null;
        }
        int i3 = -1;
        try {
            i = jSONObject.getInt("type");
            try {
                i2 = jSONObject.getInt("id");
                try {
                    i3 = jSONObject.getInt(CHANNEL_ENDIANNESS_KEY);
                } catch (JSONException e) {
                    e = e;
                    DQLog.e(TAG, e.getMessage(), new Object[0]);
                }
            } catch (JSONException e2) {
                e = e2;
                i2 = -1;
            }
        } catch (JSONException e3) {
            e = e3;
            i = -1;
            i2 = -1;
        }
        DQV2Channel dQV2ChannelCreateChannel = DQV2Channel.createChannel(i2, i, i3, null);
        if (dQV2ChannelCreateChannel == null) {
            return null;
        }
        return new DQV2PropertyChannel(dQV2ChannelCreateChannel, jSONObject);
    }
}
