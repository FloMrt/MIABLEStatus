package com.gigya.android.sdk.ui.plugin;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class GigyaPluginEvent {
    public static final String EVENT_NAME = "eventName";
    public static final String FINALIZED = "isFlowFinalized";
    private final Map<String, Object> eventMap;

    public GigyaPluginEvent(Map<String, Object> map) {
        this.eventMap = map;
    }

    public String getEvent() {
        String str = (String) this.eventMap.get(EVENT_NAME);
        if (str == null) {
            return null;
        }
        return str;
    }

    public String asJson() {
        return new JSONObject(this.eventMap).toString();
    }

    public Map<String, Object> getEventMap() {
        return this.eventMap;
    }

    public static GigyaPluginEvent hide() {
        HashMap map = new HashMap(1);
        map.put(EVENT_NAME, PluginEventDef.HIDE);
        map.put(FINALIZED, true);
        return new GigyaPluginEvent(map);
    }
}
