package com.dquid.sdk.core;

import com.dquid.sdk.utils.DQLog;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.util.EntityUtils;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
class MqttDiscoverer extends Discoverer implements RemoteRequestListener {
    private static final String TAG = "MqttDiscoverer";
    private DQConnectivityType connectivityType;

    @Override // com.dquid.sdk.core.RemoteRequestListener
    public void onRequestFailed(String str, String str2) {
    }

    @Override // com.dquid.sdk.core.Discoverer
    public void stopDiscovering() {
    }

    MqttDiscoverer(DiscovererListener discovererListener) {
        super(discovererListener);
        this.connectivityType = DQConnectivityType.Mqtt;
    }

    @Override // com.dquid.sdk.core.Discoverer
    public void startDiscovering() {
        _startDiscovering();
    }

    private void _startDiscovering() {
        HttpGet httpGet = new HttpGet("http://server-api.dquid.com/api/v1/units/online");
        httpGet.addHeader("Content-Type", "application/json");
        new RemoteRequest(httpGet, this).performRequest();
    }

    @Override // com.dquid.sdk.core.Discoverer
    public DQConnectivityType getDQConnectivityType() {
        return this.connectivityType;
    }

    @Override // com.dquid.sdk.core.Discoverer
    public Integer getIdentifier() {
        return 3;
    }

    @Override // com.dquid.sdk.core.RemoteRequestListener
    public void onResponseReceived(String str, HttpResponse httpResponse) {
        try {
            String string = EntityUtils.toString(httpResponse.getEntity());
            JSONArray jSONArray = new JSONArray(string);
            DQLog.d(TAG, string, new Object[0]);
            for (int i = 0; i < jSONArray.length(); i++) {
                String string2 = jSONArray.getJSONObject(i).getString("serialNumber");
                if (string2 != null) {
                    this.listener.onDQUnitDiscovered(string2, new MqttIdentifier(string2));
                }
            }
        } catch (Exception e) {
            String string3 = e.getMessage() == null ? e.toString() : e.getMessage();
            DQLog.e(TAG, string3, new Object[0]);
            this.listener.onDiscoveryError(new DQError(Integer.MAX_VALUE, string3));
        }
    }
}
