package com.dquid.sdk.core;

import android.os.Handler;
import androidx.work.WorkRequest;
import com.dquid.sdk.utils.DQLog;
import java.util.Iterator;
import java.util.Map;
import org.eclipse.paho.android.service.MqttAndroidClient;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.IMqttToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;

/* JADX INFO: loaded from: classes.dex */
class MqttHardwareModule extends HardwareModule implements MqttCallback, IMqttActionListener {
    private static final String CONNECT_ACTION = "connect";
    private static final String DISCONNECT_ACTION = "disconnect";
    private static final String SUBSCRIBE_ACTION = "subscribe";
    private static final String TAG = "MqttHardwareModule";
    private static final String UNSUBSCRIBE_ACTION = "unsubscribe";
    private MqttAndroidClient mClient;
    private DQUnit connectingUnit = null;
    private DQUnit connectedUnit = null;
    private DQConnectivityType connectivityType = DQConnectivityType.Mqtt;
    private Handler connectionHandler = new Handler();
    private Runnable connectionRunnable = new Runnable() { // from class: com.dquid.sdk.core.MqttHardwareModule.1
        @Override // java.lang.Runnable
        public void run() {
            MqttHardwareModule mqttHardwareModule = MqttHardwareModule.this;
            mqttHardwareModule.disconnect(mqttHardwareModule.connectingUnit);
        }
    };

    @Override // com.dquid.sdk.core.HardwareModule
    public boolean isAvailable() {
        return true;
    }

    @Override // com.dquid.sdk.core.HardwareModule
    public boolean sendData(DQUnit dQUnit, byte[] bArr) {
        return false;
    }

    MqttHardwareModule() {
    }

    private boolean connectToBroker() {
        try {
            this.mClient = new MqttAndroidClient(SharedObjects.MAIN_INSTANCE.getAppCtx(), "tcp://mqtt-broker.dquid.com:1883", MqttClient.generateClientId());
            MqttConnectOptions mqttConnectOptions = new MqttConnectOptions();
            mqttConnectOptions.setUserName("dquidio");
            mqttConnectOptions.setPassword("ZQTSeTCY".toCharArray());
            mqttConnectOptions.setCleanSession(true);
            mqttConnectOptions.setKeepAliveInterval(10);
            this.mClient.setCallback(this);
            this.mClient.connect(mqttConnectOptions, CONNECT_ACTION, this);
            this.connectionHandler.postDelayed(this.connectionRunnable, WorkRequest.MIN_BACKOFF_MILLIS);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean disconnectFromBroker() {
        MqttAndroidClient mqttAndroidClient = this.mClient;
        if (mqttAndroidClient == null) {
            return false;
        }
        try {
            mqttAndroidClient.disconnect(DISCONNECT_ACTION, this);
            return true;
        } catch (MqttException e) {
            e.printStackTrace();
            return false;
        }
    }

    boolean subscribeToProperties(String[] strArr) {
        MqttAndroidClient mqttAndroidClient = this.mClient;
        if (mqttAndroidClient != null && this.connectedUnit != null && mqttAndroidClient.isConnected()) {
            String str = "" + this.connectedUnit.objectId + "/";
            String[] strArr2 = new String[strArr.length];
            int[] iArr = new int[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                strArr2[i] = str + strArr[i];
                iArr[i] = 0;
            }
            try {
                this.mClient.subscribe(strArr2, iArr, SUBSCRIBE_ACTION, this);
                return true;
            } catch (MqttException e) {
                DQLog.e(TAG, "Subscribe error: " + e.getMessage(), new Object[0]);
                this.listener.onHardwareError(this, this.connectedUnit, new DQError(Integer.MAX_VALUE, e.getMessage()));
            }
        }
        return false;
    }

    boolean writeData(DQUnit dQUnit, Map<String, String> map) {
        if (map == null) {
            DQLog.e(TAG, "Trying to write something null", new Object[0]);
            return false;
        }
        if (dQUnit != this.connectedUnit) {
            DQLog.e(TAG, "Trying to write to a unit different to the connected", new Object[0]);
            return false;
        }
        for (String str : map.keySet()) {
            String str2 = map.get(str);
            try {
                this.mClient.publish(dQUnit.objectId + "/" + str + "/command", str2.toLowerCase().getBytes(), 1, false);
            } catch (MqttException e) {
                e.printStackTrace();
                return false;
            }
        }
        return true;
    }

    boolean unsubscribeToProperties(String[] strArr) {
        MqttAndroidClient mqttAndroidClient = this.mClient;
        if (mqttAndroidClient != null && this.connectedUnit != null && mqttAndroidClient.isConnected()) {
            String str = "" + this.connectedUnit.objectId + "/";
            String[] strArr2 = new String[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                strArr2[i] = str + strArr[i];
            }
            try {
                this.mClient.unsubscribe(strArr2, UNSUBSCRIBE_ACTION, this);
                return true;
            } catch (MqttException e) {
                DQLog.e(TAG, "Unubscribe error: " + e.getMessage(), new Object[0]);
                this.listener.onHardwareError(this, this.connectedUnit, new DQError(Integer.MAX_VALUE, e.getMessage()));
            }
        }
        return false;
    }

    @Override // com.dquid.sdk.core.HardwareModule
    public boolean connect(DQUnit dQUnit) {
        if (this.connectingUnit != dQUnit && this.connectedUnit != dQUnit) {
            Iterator<HardwareIdentifier> it2 = dQUnit.hardwareIdentifiers.iterator();
            while (it2.hasNext()) {
                if (it2.next() instanceof MqttIdentifier) {
                    this.connectingUnit = dQUnit;
                    String str = dQUnit.objectId;
                    this.connectingUnit.crypter = new NullCrypter();
                    return connectToBroker();
                }
            }
        }
        return false;
    }

    @Override // com.dquid.sdk.core.HardwareModule
    public boolean disconnect(DQUnit dQUnit) {
        return disconnectFromBroker();
    }

    @Override // com.dquid.sdk.core.HardwareModule
    public DQConnectivityType getDQConnectivityType() {
        return this.connectivityType;
    }

    @Override // com.dquid.sdk.core.HardwareModule
    public Integer getIdentifier() {
        return 3;
    }

    public void connectionLost(Throwable th) {
        DQLog.d(TAG, "connectionLost", new Object[0]);
        DQUnit dQUnit = this.connectedUnit;
        if (dQUnit != null) {
            disconnect(dQUnit);
        }
    }

    public void messageArrived(String str, MqttMessage mqttMessage) throws Exception {
        DQLog.d(TAG, "messageArrived", new Object[0]);
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length == 2 && strArrSplit[0].equals(this.connectedUnit.objectId)) {
            byte[] bytes = (str + "/").getBytes();
            byte[] bArr = new byte[bytes.length + mqttMessage.getPayload().length];
            System.arraycopy(bytes, 0, bArr, 0, bytes.length);
            System.arraycopy(mqttMessage.getPayload(), 0, bArr, bytes.length, mqttMessage.getPayload().length);
            this.listener.onDataReceived(this, this.connectedUnit, bArr);
        }
    }

    public void deliveryComplete(IMqttDeliveryToken iMqttDeliveryToken) {
        DQLog.d(TAG, "deliveryComplete", new Object[0]);
    }

    public void onSuccess(IMqttToken iMqttToken) {
        DQLog.d(TAG, "onSuccess", new Object[0]);
        String str = (String) iMqttToken.getUserContext();
        str.hashCode();
        if (str.equals(DISCONNECT_ACTION)) {
            this.listener.onDisconnection(this, this.connectedUnit);
            this.connectedUnit = null;
            this.connectingUnit = null;
            this.mClient = null;
            return;
        }
        if (str.equals(CONNECT_ACTION)) {
            this.connectionHandler.removeCallbacks(this.connectionRunnable);
            this.connectedUnit = this.connectingUnit;
            this.listener.onConnection(this, this.connectedUnit);
        }
    }

    public void onFailure(IMqttToken iMqttToken, Throwable th) {
        this.listener.onHardwareError(this, this.connectingUnit, new DQError(th.getMessage()));
        this.connectingUnit = null;
        this.connectedUnit = null;
        this.mClient = null;
    }
}
