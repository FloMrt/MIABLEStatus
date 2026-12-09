package com.hella.pmp3lib;

import android.app.PendingIntent;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.media.AudioManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.provider.CallLog;
import android.provider.ContactsContract;
import android.provider.Telephony;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.telecom.TelecomManager;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrengthLte;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.internal.ServerProtocol;
import com.facebook.internal.security.CertificateUtil;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class BLE {
    private static int connectionSessionNum = 0;
    public static boolean ignitionState = false;
    private static boolean isAlreadyScanning = false;
    public static boolean isBusy = true;
    public static boolean isConnected = false;
    public static boolean isinprocess = false;
    private static BLE mBle = null;
    private static String mIncomingNumber = null;
    private static Interfaces.BLEScanCallback mScanCallback = null;
    private static boolean outgoingon = false;
    private static ScanCallback scanCallback = new ScanCallback() { // from class: com.hella.pmp3lib.BLE.15
        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i, ScanResult scanResult) {
            Log.v("Scan: ", ">>> onScanResult: " + scanResult.toString());
            BLE.mScanCallback.onScanResult(scanResult);
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int i) {
            boolean unused = BLE.isAlreadyScanning = false;
            Log.w("Scan: ", ">>> onScanFailed()  Error: " + i);
            Log.w("Scan: ", "< End > SCAN SESSION: " + BLE.scanSessionNum + " <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<");
            Log.w("Scan: ", "         ");
        }
    };
    private static int scanSessionNum = 0;
    private static boolean statusSendingMandatory = false;
    private TimerTask imAliveTimer;
    public boolean iscallcame;
    long lastBLEWriteTime;
    public String lastcallnumber;
    private BluetoothDevice mBluetoothDevice;
    private BluetoothGatt mBluetoothGatt;
    private Interfaces.ConnectionStateCallback mConnectionStateCallbacks;
    private Context mContext;
    private PreferencesValues mPreferencesValues;
    private VehicleOperations mVehicleOperations;
    public byte[] musicnameanddatabyte;
    private TimerTask musicnamefeedbacktimer;
    private TimerTask musicstatusfeedbactimer;
    public byte[] myjoinedarray;
    public byte[] myjoinedarray_can;
    public byte mymusicstatusbyte;
    public byte[] mynavdataarray1;
    public byte[] mynavdataarray2;
    public String myvariatn;
    private TimerTask notificationfeedbacktimer;
    public byte[] publicdatabyte;
    public byte[] publicnavbyte;
    public byte publicperiodicbyte;
    public byte publicsequencebyte;
    private int retryAuthenticateAttempt;
    private TimerTask connectTimeoutTimer = null;
    private TimerTask authTimeoutTimer = null;
    public int imAliveCounter = 0;
    private TimerTask periodictimer = null;
    public boolean runshorttimer = false;
    public boolean ismusicplayin = false;
    private TimerTask periodictimer_can = null;
    private TimerTask short_timer = null;
    private TimerTask fivehundredtimer = null;
    private CountDownTimer mynewtimercheck = null;
    private TimerTask callfeedbacktimer = null;
    private TimerTask runtimefeedbacktimer = null;
    private TimerTask outgoingtimer = null;
    private UUID ECUService = UUID.fromString("00001815-0000-1000-8000-00805f9b34fb");
    private UUID ECUCharacteristicsNotify = UUID.fromString("00002a5a-0000-1000-8000-00805f9b34fb");
    private UUID ECUCharacteristicsWrite = UUID.fromString("00002a56-0000-1000-8000-00805f9b34fb");
    private String TAG = "BLE-Connect";
    CountDownTimer mytimer = null;
    CountDownTimer periodic_timer = null;
    private int retryConnectAttempt = 0;
    private int auth_delay = 100;
    private int fivehundredcounter = 0;
    private boolean isLastStateConnecting = false;
    private boolean musicGSMNotificationStatusRequired = false;
    private boolean isAuthResponseReceived = false;
    public int navitimercounter = 0;
    public int cantimercounter = 0;
    public int sentcancounter = 0;
    public boolean sendingdata = false;
    public byte[] publicanbyte = new byte[2];
    public int navdatastate = 2;
    public String newstring = "";
    public String oldstring = "";
    public String currenttrackandartistname = "";
    public boolean issendallowed = false;
    public boolean temppause = false;
    int defaultperiodictimer = 100;
    public int runtimedatarecievedcount = 0;
    public boolean navsentflag = false;
    public int runtimecounter = 0;
    public boolean isfirstringingstate = false;
    public boolean isfirstcallpickupstate = false;
    public boolean issecondcallringingstate = false;
    public boolean issecondcallpickupstate = false;
    public boolean ismyoutgoingcall = false;
    public boolean EVENT_ID_CHECK = false;
    public boolean OLD_FW_CKECK = false;
    public int skipnavcount = 0;
    private int musicstatusfeedbackcounter = 0;
    private int musicnamefeedbackcounter = 0;
    private boolean ispausedone = true;
    private final BluetoothGattCallback bleGattCallback = new BluetoothGattCallback() { // from class: com.hella.pmp3lib.BLE.17
        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
            Log.i("Connect: ", "onConnectionStateChange : status:" + i + ", newState: " + i2 + ", gatt :" + bluetoothGatt);
            if (i2 == 2) {
                bluetoothGatt.discoverServices();
            } else if (i2 == 0) {
                bluetoothGatt.close();
                Log.i("Connect: ", "gatt.close called");
                BLE.this.onDisconnected();
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            Log.i("BLE_Write: ", "onCharacteristicWrite:" + bluetoothGattCharacteristic.getUuid().toString() + " " + bluetoothGattCharacteristic.getValue() + " " + i);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            Log.i("BLE_Read: ", "value : " + bluetoothGattCharacteristic.getValue());
            BLE.this.readFromBLEDevice(bluetoothGattCharacteristic.getValue());
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
            BLE.this.mBluetoothGatt = bluetoothGatt;
            if (setNotifyCharacteristics()) {
                BLE.this.onConnected();
            }
        }

        private boolean setNotifyCharacteristics() {
            BluetoothGattService service = BLE.this.mBluetoothGatt.getService(BLE.this.ECUService);
            boolean characteristicNotification = false;
            if (service != null) {
                for (BluetoothGattCharacteristic bluetoothGattCharacteristic : service.getCharacteristics()) {
                    Log.v(BLE.this.TAG, "NotifyCharacteristic : " + bluetoothGattCharacteristic.getUuid().toString() + " " + bluetoothGattCharacteristic.getWriteType());
                    if (bluetoothGattCharacteristic.getUuid().equals(BLE.this.ECUCharacteristicsNotify)) {
                        for (BluetoothGattDescriptor bluetoothGattDescriptor : bluetoothGattCharacteristic.getDescriptors()) {
                            Log.v("descriptor", "" + bluetoothGattDescriptor.getUuid());
                            bluetoothGattDescriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                            BLE.this.mBluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
                        }
                        characteristicNotification = BLE.this.mBluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, true);
                    }
                }
            }
            return characteristicNotification;
        }
    };

    public static class Interfaces {

        interface BLEAccessOperationsInterface {
            public static final int ACCESS_AUTHENTICATION = 0;
            public static final int ACCESS_CONNECTED_ACTIVITY = 2;
            public static final int ACCESS_CONNECTED_PERIPHERAL = 1;
            public static final int ACCESS_CONNECTION_MANAGER = 3;

            void readWriteResponse(boolean z, Object obj);
        }

        public interface BLEOperationCallback {
            public static final int EVENT_ID_FIND_ME = 101;
            public static final int EVENT_ID_FIRMWARE_VERSION = 203;
            public static final int EVENT_ID_FOLLOW_ME = 102;
            public static final int EVENT_ID_HARDWARE_VERSION = 204;
            public static final int EVENT_ID_IGNITION_STATE = 201;
            public static final int EVENT_ID_RUNTIME_DATA = 202;
            public static final int EVENT_ID_SEAT_OPEN = 206;
            public static final int EVENT_ID_TRIP_DATA_30 = 103;
            public static final int EVENT_ID_TRIP_DATA_B2 = 104;
            public static final int EVENT_ID_TRIP_DATA_B3 = 105;
            public static final int EVENT_ID_TRIP_DATA_B4 = 106;
            public static final int EVENT_ID_VARIANT_ID = 205;
            public static final int EVENT_OFFSET = 100;
            public static final int PARAM_DATA_TYPE_DEBUG = 155;
            public static final int PARAM_DATA_TYPE_POLING = 2;
            public static final int PARAM_DATA_TYPE_RUNTIME = 1;
            public static final int PARAM_ID_COUNTER = 2;
            public static final int PARAM_ID_GAS = 1;
            public static final int PARAM_UNKNOWN = 0;

            void eventUpdate(int i, boolean z, String str);

            void paramUpdate(int i, int i2, String str);
        }

        public interface BLEScanCallback {
            void onScanResult(ScanResult scanResult);

            void onScanStop();
        }

        public interface ConnectionStateCallback {
            public static final String AlreadyConnected = "Already Connected";
            public static final String Authenticating = "Authenticating...";
            public static final String AuthenticationFail = "Authentication Fail";
            public static final String AuthenticationTimeout = "Authentication Timeout";
            public static final String Connected = "Connected";
            public static final String Connecting = "Connecting...";
            public static final String ConnectionTimeout = "Connection Timeout";
            public static final String DeviceReady = "Device Ready";
            public static final String Disconnected = "Disconnected";
            public static final String Paired = "Paired";

            void notifyState(String str);
        }
    }

    private boolean isSendingHeartBeatRequired() {
        return true;
    }

    static /* synthetic */ int access$3408(BLE ble) {
        int i = ble.fivehundredcounter;
        ble.fivehundredcounter = i + 1;
        return i;
    }

    static /* synthetic */ int access$608(BLE ble) {
        int i = ble.musicstatusfeedbackcounter;
        ble.musicstatusfeedbackcounter = i + 1;
        return i;
    }

    static /* synthetic */ int access$808(BLE ble) {
        int i = ble.musicnamefeedbackcounter;
        ble.musicnamefeedbackcounter = i + 1;
        return i;
    }

    public void sendmucisdata(String str, String str2) {
        if (str.length() > 50) {
            str = str.substring(0, 49);
        }
        if (str2.length() > 25) {
            str2 = str2.substring(0, 25);
        }
        MusicManagement.createMusicStatusDatafromnotification(str + ";" + str2);
    }

    public void sendnavdatawithtime() {
        if (this.publicnavbyte == null || !this.issendallowed) {
            return;
        }
        writeToBLEDevice(addAllBytes(new byte[]{Util.convertIntToByte(85, 1)[0], this.publicperiodicbyte, this.publicsequencebyte}, this.publicnavbyte));
        System.out.println("sendind nav data");
    }

    public void cancel_periodic_timer_can() {
        TimerTask timerTask = this.periodictimer_can;
        if (timerTask != null) {
            timerTask.cancel();
            this.periodictimer_can = null;
        }
    }

    public void periodictimerforcan(int i) {
        this.skipnavcount = 3;
        this.periodictimer_can = new TimerTask() { // from class: com.hella.pmp3lib.BLE.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (BLE.this.cantimercounter > 99) {
                    BLE.this.sentcancounter++;
                    if (BLE.this.myjoinedarray_can != null && BLE.isConnected && BLE.ignitionState && !BLE.isBusy) {
                        BLE ble = BLE.this;
                        ble.writeToBLEDevice(ble.myjoinedarray_can);
                    }
                    BLE.this.cantimercounter = 0;
                    BLE.this.cancel_periodic_timer_can();
                    return;
                }
                BLE.this.cantimercounter++;
            }
        };
        new Timer().schedule(this.periodictimer_can, 0L, 1L);
    }

    public void sendCanDatawithnavdata(byte b, byte b2, byte[] bArr, boolean z) {
        this.issendallowed = true;
        Log.v("Can: ", ">>> sendCanDatawithnav()");
        if (this.navdatastate == 2) {
            byte[] bArr2 = new byte[bArr.length / 2];
            byte[] bArr3 = new byte[bArr.length - (bArr.length / 2)];
            for (int i = 0; i < bArr.length / 2; i++) {
                bArr2[i] = bArr[i];
            }
            int i2 = 0;
            for (int length = bArr.length / 2; length < bArr.length; length++) {
                bArr3[i2] = bArr[length];
                i2++;
            }
            byte[] bArr4 = {Util.convertIntToByte(85, 1)[0], Util.convertIntToByte(1, 1)[0], b2};
            byte[] bArr5 = {Util.convertIntToByte(85, 1)[0], Util.convertIntToByte(2, 1)[0], b2};
            System.out.println("send data now");
            this.myjoinedarray = addAllBytes(bArr4, bArr);
            this.mynavdataarray1 = addAllBytes(bArr4, bArr2);
            this.mynavdataarray2 = addAllBytes(bArr5, bArr3);
            this.navdatastate = 0;
        }
    }

    public void cancel_short_timer() {
        TimerTask timerTask = this.short_timer;
        if (timerTask != null) {
            timerTask.cancel();
            this.short_timer = null;
            System.out.println("short timer is cancled");
        }
        this.navitimercounter = 0;
    }

    public void cancel_short_timer_2() {
        TimerTask timerTask = this.short_timer;
        if (timerTask != null) {
            timerTask.cancel();
            this.short_timer = null;
            System.out.println("short timer is cancled");
        }
        this.navitimercounter = 0;
    }

    public void short_timer(String str) {
        if (this.short_timer == null) {
            this.short_timer = new TimerTask() { // from class: com.hella.pmp3lib.BLE.2
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    if (BLE.this.navitimercounter > 75) {
                        if (BLE.this.runshorttimer) {
                            System.out.println("inside shorttimer true");
                            if (BLE.this.periodictimer != null) {
                                BLE.this.periodictimer.cancel();
                                BLE.this.periodictimer = null;
                            }
                            if (BLE.this.skipnavcount != 0) {
                                BLE.this.skipnavcount--;
                            }
                            if (BLE.this.issendallowed && BLE.this.skipnavcount == 0) {
                                if (BLE.isConnected && BLE.ignitionState && !BLE.isBusy) {
                                    if (BLE.this.navdatastate == 0) {
                                        BLE ble = BLE.this;
                                        ble.writeToBLEDevice(ble.mynavdataarray1);
                                        BLE.this.navdatastate = 1;
                                    } else if (BLE.this.navdatastate == 1) {
                                        BLE ble2 = BLE.this;
                                        ble2.writeToBLEDevice(ble2.mynavdataarray2);
                                        BLE.this.navdatastate = 2;
                                    }
                                } else {
                                    Log.w("Call: ", "Not sending nav  status.");
                                }
                            }
                            BLE.this.cancel_short_timer();
                            BLE.this.runshorttimer = false;
                            return;
                        }
                        BLE.this.cancel_short_timer();
                        return;
                    }
                    BLE.this.navitimercounter++;
                }
            };
            new Timer().schedule(this.short_timer, 1L, Integer.valueOf(str).intValue());
        }
    }

    public void short_timer_2(String str) {
        if (this.short_timer == null) {
            this.short_timer = new TimerTask() { // from class: com.hella.pmp3lib.BLE.3
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    if (BLE.this.navitimercounter > 15) {
                        if (BLE.this.runshorttimer) {
                            BLE.this.runshorttimer = false;
                            System.out.println("inside shorttimer true");
                            if (BLE.this.periodictimer != null) {
                                BLE.this.periodictimer.cancel();
                                BLE.this.periodictimer = null;
                            }
                            if (BLE.this.issendallowed && BLE.this.skipnavcount == 0) {
                                if (BLE.isConnected && BLE.ignitionState && !BLE.isBusy) {
                                    if (BLE.this.navdatastate == 0) {
                                        BLE.this.issendallowed = false;
                                        BLE ble = BLE.this;
                                        ble.writeToBLEDevice(ble.myjoinedarray);
                                        BLE.this.navdatastate = 2;
                                    }
                                } else {
                                    Log.w("Call: ", "Not sending nav  status.");
                                }
                            }
                            BLE.this.cancel_short_timer_2();
                            return;
                        }
                        BLE.this.cancel_short_timer_2();
                        return;
                    }
                    BLE.this.navitimercounter++;
                }
            };
            new Timer().schedule(this.short_timer, 1L, Integer.valueOf(str).intValue());
        }
    }

    public void myoutgoingtimer() {
        if (this.outgoingtimer == null) {
            this.outgoingtimer = new TimerTask() { // from class: com.hella.pmp3lib.BLE.4
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    Context context = BLE.this.mContext;
                    Context unused = BLE.this.mContext;
                    AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                    String strValueOf = String.valueOf(audioManager.getRingerMode());
                    audioManager.setMode(0);
                    String strValueOf2 = String.valueOf(audioManager.getMode());
                    System.out.println(" 500ms timer over current mode of audio manager is " + strValueOf + " new mode is " + strValueOf2);
                }
            };
            new Timer().schedule(this.outgoingtimer, 0L, 500L);
        }
    }

    public void callfeedbacktimer() {
        if (this.callfeedbacktimer == null) {
            this.callfeedbacktimer = new TimerTask() { // from class: com.hella.pmp3lib.BLE.5
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    Log.v("Can: ", ">>> finished call feedback called");
                    if (BLE.isConnected && BLE.ignitionState && !BLE.isBusy) {
                        if (BLE.mBle.EVENT_ID_CHECK) {
                            BLE.this.writeToBLEDevice(BLE.addAllBytes(Call.currentCallStateBytes, BLE.getNumberAndNameByte(BLE.mIncomingNumber, BLE.this.mContext)));
                            return;
                        } else {
                            if (BLE.mBle.EVENT_ID_CHECK) {
                                return;
                            }
                            BLE.mBle.writeToBLEDevice(Call.currentCallStateBytes);
                            return;
                        }
                    }
                    System.out.println("not sending call feedback");
                }
            };
            new Timer().schedule(this.callfeedbacktimer, 500L, 500L);
        }
    }

    public void musicstatusfeedbacktimer(final byte b) {
        if (this.musicstatusfeedbactimer == null) {
            this.musicstatusfeedbactimer = new TimerTask() { // from class: com.hella.pmp3lib.BLE.6
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    BLE.access$608(BLE.mBle);
                    if (BLE.mBle.musicstatusfeedbackcounter < 3) {
                        if (BLE.this.OLD_FW_CKECK) {
                            return;
                        }
                        BLE.mBle.skipnavcount = 2;
                        MusicManagement.notifyECU(b);
                        return;
                    }
                    System.out.println("nunber of times overflow canceling name timer timer");
                    BLE.this.cancelmusicstatusfeedbacktimer();
                }
            };
        }
        new Timer().schedule(this.musicstatusfeedbactimer, 500L, 500L);
    }

    public void cancelmusicstatusfeedbacktimer() {
        TimerTask timerTask = this.musicstatusfeedbactimer;
        if (timerTask != null) {
            timerTask.cancel();
            this.musicstatusfeedbactimer = null;
            mBle.musicstatusfeedbackcounter = 0;
        }
    }

    public void setMusicnamefeedbacktimer(final byte b, final String str) {
        if (this.musicnamefeedbacktimer == null) {
            this.musicnamefeedbacktimer = new TimerTask() { // from class: com.hella.pmp3lib.BLE.7
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    BLE.access$808(BLE.mBle);
                    if (BLE.mBle.EVENT_ID_CHECK) {
                        if (BLE.isConnected && BLE.ignitionState && !BLE.isBusy) {
                            if (BLE.mBle.musicnamefeedbackcounter < 3) {
                                BLE.mBle.skipnavcount = 2;
                                BLE.mBle.writeToBLEDevice(BLE.addAllBytes(new byte[]{74, 48, b}, BLE.convert_str_byte(str)));
                                BLE.mBle.musicnameanddatabyte = BLE.addAllBytes(new byte[]{74, 48, b}, BLE.convert_str_byte(str));
                                MusicManagement.isMusicDataUpdated = false;
                                return;
                            }
                            System.out.println("nunber of times overflow canceling name timer timer");
                            BLE.this.cancelMusicnamefeedbacktimer();
                            return;
                        }
                        Log.w("Music: ", "Not sending Music status to ECU");
                    }
                }
            };
        }
        new Timer().schedule(this.musicnamefeedbacktimer, 500L, 500L);
    }

    public void cancelMusicnamefeedbacktimer() {
        TimerTask timerTask = this.musicnamefeedbacktimer;
        if (timerTask != null) {
            timerTask.cancel();
            this.musicnamefeedbacktimer = null;
            mBle.musicnamefeedbackcounter = 0;
        }
    }

    public void cancelruntimefeedbacktimer() {
        TimerTask timerTask = this.runtimefeedbacktimer;
        if (timerTask != null) {
            timerTask.cancel();
            this.runtimefeedbacktimer = null;
        }
    }

    public void cancel_callfeedbacktimer() {
        Log.v("Can: ", ">>> cancel call feedback called");
        TimerTask timerTask = this.callfeedbacktimer;
        if (timerTask != null) {
            timerTask.cancel();
            this.callfeedbacktimer = null;
        }
    }

    public void start_periodic_timer(String str) {
        this.periodictimer = new TimerTask() { // from class: com.hella.pmp3lib.BLE.8
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                Log.v("Can: ", ">>> timer finished sendin data");
                if (BLE.this.skipnavcount != 0) {
                    BLE.this.skipnavcount--;
                }
                if (BLE.this.issendallowed && BLE.this.skipnavcount == 0) {
                    if (BLE.this.navdatastate == 0) {
                        BLE ble = BLE.this;
                        ble.writeToBLEDevice(ble.mynavdataarray1);
                        BLE.this.navdatastate = 1;
                    } else if (BLE.this.navdatastate == 1) {
                        BLE ble2 = BLE.this;
                        ble2.writeToBLEDevice(ble2.mynavdataarray2);
                        BLE.this.navdatastate = 2;
                    }
                }
            }
        };
        new Timer().schedule(this.periodictimer, 0L, Integer.valueOf(str).intValue());
    }

    public void cancel_periodic_timer() {
        TimerTask timerTask = this.periodictimer;
        if (timerTask != null) {
            timerTask.cancel();
            this.periodictimer = null;
        }
    }

    static final class Tag {
        static final String Authentication = "Auth: ";
        static final String BLE_Read = "BLE_Read: ";
        static final String BLE_Write = "BLE_Write: ";
        static final String Battery = "Battery: ";
        static final String Call = "Call: ";
        static final String Can = "Can: ";
        static final String Connect = "Connect: ";
        static final String Event = "Events: ";
        static final String Gsm = "GSM: ";
        static final String Heart_Beat = "I'm Alive: ";
        static final String Music = "Music: ";
        static final String Notification = "Notification: ";
        static final String Operation = "Operation: ";
        static final String Scan = "Scan: ";
        static final String Util = "Util: ";

        Tag() {
        }
    }

    private BLE(Context context) {
        this.mContext = context;
    }

    public static synchronized BLE getInstance(Context context) {
        if (mBle == null) {
            mBle = new BLE(context);
        }
        return mBle;
    }

    static boolean getOperationsAccess(Object obj, int i) {
        if (obj instanceof Interfaces.BLEAccessOperationsInterface) {
            Interfaces.BLEAccessOperationsInterface bLEAccessOperationsInterface = (Interfaces.BLEAccessOperationsInterface) obj;
            if (obj instanceof VehicleOperations) {
                if (i == 0) {
                    bLEAccessOperationsInterface.readWriteResponse(true, mBle);
                } else if (i == 2) {
                    bLEAccessOperationsInterface.readWriteResponse(true, mBle.mContext);
                }
                return true;
            }
            bLEAccessOperationsInterface.readWriteResponse(false, null);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendImAliveToECU() {
        Log.v("I'm Alive: ", "sendImAliveToECU");
        if (ignitionState) {
            Log.w("I'm Alive: ", "Not Sending! Ignition On.");
        } else if (isSendingHeartBeatRequired()) {
            writeToBLEDevice(new byte[]{72, 66});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleOperationWriteMusicNotificationBatteryGSM() {
        if (this.musicGSMNotificationStatusRequired) {
            int i = 200;
            if (MusicManagement.isMusicDataUpdated || statusSendingMandatory) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.9
                    @Override // java.lang.Runnable
                    public void run() {
                        MusicManagement.createMusicStatusData();
                    }
                }, 200);
                i = 400;
            }
            if (Battery.isBatteryLevelDataUpdated || statusSendingMandatory) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.10
                    @Override // java.lang.Runnable
                    public void run() {
                        Battery.createBatteryLevelData();
                    }
                }, i);
                i += 200;
            }
            if (GSM.isGSMDataUpdated || statusSendingMandatory) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.11
                    @Override // java.lang.Runnable
                    public void run() {
                        GSM.createGSMData();
                    }
                }, i);
                i += 200;
            }
            NotificationManagement.smsPackageName = Telephony.Sms.getDefaultSmsPackage(mBle.mContext);
            if (NotificationManagement.notificationDataUpdated) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.12
                    @Override // java.lang.Runnable
                    public void run() {
                        NotificationManagement.notifyECU();
                    }
                }, i);
            }
            statusSendingMandatory = false;
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.13
                @Override // java.lang.Runnable
                public void run() {
                    BLE.this.scheduleOperationWriteMusicNotificationBatteryGSM();
                }
            }, 2000L);
        }
    }

    public void registerConnectionCallback(Interfaces.ConnectionStateCallback connectionStateCallback) {
        this.mConnectionStateCallbacks = connectionStateCallback;
    }

    public void registerScanCallback(Interfaces.BLEScanCallback bLEScanCallback) {
        mScanCallback = bLEScanCallback;
    }

    public void unregisterConnectionCallback() {
        this.mConnectionStateCallbacks = null;
    }

    public void registerOperationObject(VehicleOperations vehicleOperations) {
        this.mVehicleOperations = vehicleOperations;
    }

    public static void scanLeDevice() {
        scanSessionNum++;
        Log.w("Scan: ", "         ");
        Log.w("Scan: ", "< Start > SCAN SESSION: " + scanSessionNum + " >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        if (isAlreadyScanning) {
            Log.w("Scan: ", "#Attention: Since scanning was already in progress returning from method.");
        } else {
            final ScanSettings scanSettingsBuild = new ScanSettings.Builder().setScanMode(2).build();
            AsyncTask.execute(new Runnable() { // from class: com.hella.pmp3lib.BLE.14
                @Override // java.lang.Runnable
                public void run() {
                    BluetoothLeScanner bluetoothLeScanner = BluetoothAdapter.getDefaultAdapter().getBluetoothLeScanner();
                    if (bluetoothLeScanner != null) {
                        bluetoothLeScanner.startScan((List<ScanFilter>) null, scanSettingsBuild, BLE.scanCallback);
                        boolean unused = BLE.isAlreadyScanning = true;
                        Log.i("Scan: ", "Scanning started successfully");
                        return;
                    }
                    Log.e("Scan: ", "mBluetoothLeScanner==null (Couldn't start scan)");
                }
            });
        }
    }

    public static void stopLeScanning() {
        Log.i("Scan: ", ">>> stopLeScanning()");
        isAlreadyScanning = false;
        BluetoothLeScanner bluetoothLeScanner = BluetoothAdapter.getDefaultAdapter().getBluetoothLeScanner();
        if (bluetoothLeScanner == null) {
            Log.e("Scan: ", "mBluetoothLeScanner==null (Couldn't stop scan)");
            return;
        }
        bluetoothLeScanner.stopScan(scanCallback);
        mScanCallback.onScanStop();
        Log.w("Scan: ", "< End > SCAN SESSION: " + scanSessionNum + " <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<");
        Log.w("Scan: ", "         ");
    }

    public void initiateConnection(BluetoothDevice bluetoothDevice) {
        Log.i("Connect: ", ">>> initiateConnection()");
        if (isConnected) {
            Log.i("Connect: ", "BLE already connected!!! So returning.");
            Interfaces.ConnectionStateCallback connectionStateCallback = this.mConnectionStateCallbacks;
            if (connectionStateCallback == null) {
                Log.w("Connect: ", ">>> mBleAuthenticationCallbacks is null so not sending \"already connected\" status msg  ");
                return;
            } else {
                connectionStateCallback.notifyState(Interfaces.ConnectionStateCallback.AlreadyConnected);
                initiateDisconnect();
                return;
            }
        }
        isBusy = true;
        this.retryConnectAttempt = 1;
        this.retryAuthenticateAttempt = 0;
        this.mBluetoothDevice = bluetoothDevice;
        Interfaces.ConnectionStateCallback connectionStateCallback2 = this.mConnectionStateCallbacks;
        if (connectionStateCallback2 == null) {
            Log.w("Connect: ", ">>> mBleAuthenticationCallbacks is null so not sending \"Connecting\" status msg  ");
        } else {
            connectionStateCallback2.notifyState(Interfaces.ConnectionStateCallback.Connecting);
        }
        this.mPreferencesValues = PreferencesValues.getInstance(this.mContext);
        connectPeripheral();
    }

    private void connectPeripheral() {
        Log.i("Connect: ", ">>> connectPeripheral()");
        connectionSessionNum++;
        Log.w("Scan: ", "         ");
        Log.w("Connect: ", "< Start > CONNECTION SESSION: " + connectionSessionNum + " >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        StringBuilder sb = new StringBuilder("Connecting to: ");
        sb.append(this.mBluetoothDevice.getName());
        Log.i("Connect: ", sb.toString());
        this.mBluetoothGatt = this.mBluetoothDevice.connectGatt(this.mContext, false, this.bleGattCallback, 2);
        this.isLastStateConnecting = true;
        scheduleConnectionTimeout();
    }

    private void scheduleConnectionTimeout() {
        try {
            TimerTask timerTask = this.connectTimeoutTimer;
            if (timerTask != null) {
                timerTask.cancel();
                this.connectTimeoutTimer = null;
            }
            this.connectTimeoutTimer = new TimerTask() { // from class: com.hella.pmp3lib.BLE.16
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    this.onConnectionTimeout();
                }
            };
            new Timer().schedule(this.connectTimeoutTimer, 15000L);
        } catch (Exception unused) {
            System.out.println("null pointer exception found");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onConnected() {
        Log.i("Connect: ", ">>> onConnected()");
        isConnected = true;
        TimerTask timerTask = this.connectTimeoutTimer;
        if (timerTask != null) {
            timerTask.cancel();
            this.connectTimeoutTimer = null;
        }
        Log.w("Scan: ", "         ");
        Log.w("Connect: ", "< Connected > CONNECTION SESSION: " + connectionSessionNum + " =========================================================================================\n");
        Log.w("Scan: ", "         ");
        this.isLastStateConnecting = false;
        initiateAuthentication();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDisconnected() {
        Log.i("Connect: ", ">>> onDisconnected()");
        isConnected = false;
        isBusy = false;
        TimerTask timerTask = this.connectTimeoutTimer;
        if (timerTask != null) {
            timerTask.cancel();
            this.connectTimeoutTimer = null;
        }
        if (this.isLastStateConnecting && this.retryConnectAttempt < 3) {
            Log.i("Connect: ", "Disconnected directly from Connecting state. And retryConnectAttempt is less than 3. So trying again.");
            this.retryConnectAttempt++;
            connectPeripheral();
            return;
        }
        this.isLastStateConnecting = false;
        TimerTask timerTask2 = this.imAliveTimer;
        if (timerTask2 != null) {
            timerTask2.cancel();
            this.imAliveTimer = null;
            Log.d("I'm Alive: ", "imAliveTimer cancelled & set to null");
        }
        Interfaces.ConnectionStateCallback connectionStateCallback = this.mConnectionStateCallbacks;
        if (connectionStateCallback == null) {
            Log.w("Connect: ", ">>> mBleAuthenticationCallbacks is null so not sending \"Disconnected\" status msg  ");
        } else {
            connectionStateCallback.notifyState(Interfaces.ConnectionStateCallback.Disconnected);
        }
        Log.w("Connect: ", "Disconnected Successfully. Was last state Connecting: " + this.isLastStateConnecting);
        Log.w("Connect: ", "< End > CONNECTION SESSION: " + connectionSessionNum + " <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<");
        Log.w("Scan: ", "         ");
        ignitionState = false;
        NotificationManagement.count_social = 0;
        NotificationManagement.count_email = 0;
        NotificationManagement.count_sms = 0;
        this.musicGSMNotificationStatusRequired = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onConnectionTimeout() {
        Log.e("Connect: ", ">>> Connection Timeout");
        this.mBluetoothGatt.disconnect();
        Interfaces.ConnectionStateCallback connectionStateCallback = this.mConnectionStateCallbacks;
        if (connectionStateCallback == null) {
            Log.w("Connect: ", ">>> mBleAuthenticationCallbacks is null so not sending \"Connection Timeout\" status msg  ");
        } else {
            connectionStateCallback.notifyState(Interfaces.ConnectionStateCallback.ConnectionTimeout);
        }
    }

    public void initiateDisconnect() {
        TimerTask timerTask = this.connectTimeoutTimer;
        if (timerTask != null) {
            timerTask.cancel();
            this.connectTimeoutTimer = null;
        }
        BluetoothGatt bluetoothGatt = this.mBluetoothGatt;
        if (bluetoothGatt == null) {
            return;
        }
        bluetoothGatt.disconnect();
        Log.w("Connect: ", "Disconnected " + this.mBluetoothDevice.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initiateAuthentication() {
        Log.i("Auth: ", ">>> startAuthentication() : Attempt " + this.retryAuthenticateAttempt);
        this.isAuthResponseReceived = false;
        if (this.retryAuthenticateAttempt == 3) {
            Interfaces.ConnectionStateCallback connectionStateCallback = this.mConnectionStateCallbacks;
            if (connectionStateCallback == null) {
                Log.w("Auth: ", ">>> mBleAuthenticationCallbacks is null so not sending \"Authentication Timeout\" status msg  ");
                return;
            } else {
                connectionStateCallback.notifyState(Interfaces.ConnectionStateCallback.AuthenticationTimeout);
                initiateDisconnect();
                return;
            }
        }
        TimerTask timerTask = this.authTimeoutTimer;
        if (timerTask != null) {
            timerTask.cancel();
            this.authTimeoutTimer = null;
        }
        this.authTimeoutTimer = new TimerTask() { // from class: com.hella.pmp3lib.BLE.18
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                BLE.mBle.initiateAuthentication();
            }
        };
        new Timer().schedule(this.authTimeoutTimer, 5000L);
        if (this.mConnectionStateCallbacks == null) {
            Log.w("Auth: ", ">>> mBleAuthenticationCallbacks is null so not sending \"Authenticating\" status msg  ");
        } else {
            Log.i("Auth: ", "> Authenticating...");
            this.mConnectionStateCallbacks.notifyState(Interfaces.ConnectionStateCallback.Authenticating);
        }
        mBle.createMacID();
        this.retryAuthenticateAttempt++;
    }

    private void checkAuthenticationResponse(byte[] bArr) {
        TimerTask timerTask = this.authTimeoutTimer;
        if (timerTask != null) {
            timerTask.cancel();
            this.authTimeoutTimer = null;
        }
        this.isAuthResponseReceived = true;
        if (bArr.length > 2) {
            for (int i = 2; i < bArr.length; i++) {
                if (bArr[i] != 0) {
                    Log.i("Auth: ", "> 3. Authentication Successful");
                    onPairOrAuthSuccess(Interfaces.ConnectionStateCallback.Connected);
                    return;
                }
            }
        }
        Log.e("Auth: ", "3. Authentication Failed!!!");
        Interfaces.ConnectionStateCallback connectionStateCallback = this.mConnectionStateCallbacks;
        if (connectionStateCallback == null) {
            Log.w("Auth: ", ">>> mBleAuthenticationCallbacks is null so not sending \"Authentication Fail\" status msg  ");
        } else {
            connectionStateCallback.notifyState(Interfaces.ConnectionStateCallback.AuthenticationFail);
        }
    }

    private void onPairOrAuthSuccess(String str) {
        if (this.authTimeoutTimer != null) {
            Log.d("Auth: ", "authTimeoutTimer != null");
            this.authTimeoutTimer.cancel();
            this.authTimeoutTimer = null;
        }
        PreferenceManager.getDefaultSharedPreferences(this.mContext).edit().putString("PairedDeviceID", this.mBluetoothDevice.getAddress()).apply();
        Interfaces.ConnectionStateCallback connectionStateCallback = this.mConnectionStateCallbacks;
        if (connectionStateCallback == null) {
            Log.w("Auth: ", ">>> mBleAuthenticationCallbacks is null so not sending " + str + " status msg  ");
        } else {
            connectionStateCallback.notifyState(str);
        }
        if (str.equals(Interfaces.ConnectionStateCallback.Paired)) {
            this.mPreferencesValues.putIsPairingIsDone(true);
        } else if (this.mVehicleOperations != null) {
            ignitionState = false;
        }
        Log.d("Auth: ", "=================================== Pair/Auth Completed ====================================== ");
        VehicleOperations vehicleOperations = this.mVehicleOperations;
        if (vehicleOperations != null) {
            vehicleOperations.onResponse(201, new byte[]{0});
        }
    }

    private void createMacID() {
        String storedMacIdPreferences = this.mPreferencesValues.getStoredMacIdPreferences();
        if (storedMacIdPreferences.equals(PreferencesValues.DEFAULT_MACID)) {
            storedMacIdPreferences = Util.getMacIdInByteArray();
            this.mPreferencesValues.putMacIdPreferences(storedMacIdPreferences);
            Log.w("Auth: ", "> 0. New Mac ID generated MacID!!!");
        }
        Log.i("Auth: ", "> 1. Sending macId: " + storedMacIdPreferences);
        final byte[] bArrHexStringToByteArray = Util.hexStringToByteArray(storedMacIdPreferences);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.19
            @Override // java.lang.Runnable
            public void run() {
                BLE.this.writeToBLEDevice(bArrHexStringToByteArray);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createRandomNumberForParing() {
        String randomNumberHexString = Util.getRandomNumberHexString();
        this.mPreferencesValues.putRandomNumberPreferences(randomNumberHexString);
        Log.i("Auth: ", ">sending random number hex string = " + randomNumberHexString);
        final byte[] bArrHexStringToByteArray = Util.hexStringToByteArray(randomNumberHexString);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.20
            @Override // java.lang.Runnable
            public void run() {
                BLE.this.writeToBLEDevice(bArrHexStringToByteArray);
            }
        }, 100L);
    }

    private void createEncryptedKey(byte[] bArr) {
        Log.i("Auth: ", "> 2. Read passed number from ECU and send encrypted key to ECU");
        int[] iArr = {bArr[2] & 255, bArr[3] & 255, bArr[4] & 255, bArr[5] & 255};
        String strSubstring = this.mPreferencesValues.getStoredRandomNumberPreferences().substring(4);
        Swc_XTEA swc_XTEA = new Swc_XTEA();
        int[] iArrHexToIntArray = Util.hexToIntArray(strSubstring);
        int[] iArrConversion_32_t0_8bit_DATA = swc_XTEA.Conversion_32_t0_8bit_DATA(iArrHexToIntArray, swc_XTEA.xtea1(iArr, swc_XTEA.Conversion_8_t0_32bit_DATA_Array2(iArrHexToIntArray)));
        String str = "0001";
        for (int i : iArrConversion_32_t0_8bit_DATA) {
            String hexString = Integer.toHexString(i);
            if (hexString.length() != 2) {
                hexString = AppEventsConstants.EVENT_PARAM_VALUE_NO + hexString;
            }
            str = str + hexString;
        }
        final byte[] bArrHexStringToByteArray = Util.hexStringToByteArray(str);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.21
            @Override // java.lang.Runnable
            public void run() {
                BLE.this.writeToBLEDevice(bArrHexStringToByteArray);
            }
        }, this.auth_delay);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeToBLEDevice(byte[] bArr) {
        try {
            Log.d("BLE_Write: ", "operation-write " + Arrays.toString(bArr));
            BluetoothGattCharacteristic characteristic = this.mBluetoothGatt.getService(this.ECUService).getCharacteristic(this.ECUCharacteristicsWrite);
            characteristic.setValue(bArr);
            this.mBluetoothGatt.writeCharacteristic(characteristic);
            System.out.println("mbluetooth=" + characteristic.getUuid().toString());
            this.lastBLEWriteTime = new Date().getTime();
        } catch (NullPointerException unused) {
            System.out.println("nullpointer exception for ble write");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void readFromBLEDevice(byte[] bArr) {
        Log.d("BLE_Read: ", "operation-read " + Arrays.toString(bArr));
        if (Arrays.equals(Response.deviceNameRequest(), bArr)) {
            Log.i("Auth: ", "> 2. DeviceNameRequest received from ECU");
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter != null && defaultAdapter.getName() != null) {
                byte[] bytes = defaultAdapter.getName().getBytes();
                Log.i("Auth: ", ">full device name = " + defaultAdapter.getName());
                if (defaultAdapter.getName().length() > 20) {
                    Log.i("Auth: ", "> sending device name = " + defaultAdapter.getName().substring(0, 20));
                } else {
                    Log.i("Auth: ", "> sending device name = " + defaultAdapter.getName());
                }
                int length = bytes.length > 20 ? 22 : bytes.length + 2;
                final byte[] bArr2 = new byte[length];
                for (int i = 0; i < length; i++) {
                    if (i == 0) {
                        bArr2[i] = 0;
                    } else if (i == 1) {
                        bArr2[i] = Ascii.SO;
                    } else {
                        bArr2[i] = bytes[i - 2];
                    }
                }
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.22
                    @Override // java.lang.Runnable
                    public void run() {
                        BLE.this.writeToBLEDevice(bArr2);
                    }
                }, this.auth_delay);
                return;
            }
            Log.e("Auth: ", ">## Device Name not available.");
            return;
        }
        if (Arrays.equals(Response.pairingResponse(), bArr)) {
            Log.i("Auth: ", "> 3. Pairing Request Received from ECU");
            Log.d("BLE_Read: ", "bytesQuery" + Arrays.toString(bArr));
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.23
                @Override // java.lang.Runnable
                public void run() {
                    BLE.this.createRandomNumberForParing();
                }
            }, (long) this.auth_delay);
            return;
        }
        if (Arrays.equals(Response.pairingSuccessResponse(), bArr)) {
            Log.i("Auth: ", "> 4. Pairing Successful");
            onPairOrAuthSuccess(Interfaces.ConnectionStateCallback.Paired);
            return;
        }
        byte b = bArr[0];
        if (b == 0 && bArr[1] == 1) {
            checkAuthenticationResponse(bArr);
            return;
        }
        if (b == 0 && bArr[1] == 3) {
            Log.d("BLE_Read: ", ">>> ECU Requested for Phone OS Type");
            writeToBLEDevice(Response.getPhoneOSType_request());
            return;
        }
        if (b == 64 && bArr[1] == 65) {
            Log.i("BLE_Read: ", "ECU requested for Variant ID ");
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.24
                @Override // java.lang.Runnable
                public void run() {
                    BLE.this.writeToBLEDevice(Response.getVariant_request());
                }
            }, 100L);
            return;
        }
        if (b == 68) {
            checkResponseIfFWHWActionRequired(bArr);
            return;
        }
        if (b == 69) {
            statusSendingMandatory = true;
            boolean z = bArr[4] == 1;
            ignitionState = z;
            VehicleOperations vehicleOperations = this.mVehicleOperations;
            if (vehicleOperations != null) {
                vehicleOperations.onResponse(201, z ? new byte[]{1} : new byte[]{0});
            }
            Log.i("BLE_Read: ", "IgnitionStatus: " + ignitionState);
            return;
        }
        if (b == 0 && bArr[1] == 32) {
            this.mVehicleOperations.registerAcknowledgement(bArr);
        }
        PreferencesValues preferencesValues = this.mPreferencesValues;
        if (preferencesValues == null || !preferencesValues.getIsPairingIsDone()) {
            Log.w("BLE_Read: ", "Not Paired so returning");
            return;
        }
        if (bArr[0] == 0 && bArr[1] == 0 && bArr[2] != 0 && bArr[3] != 15) {
            createEncryptedKey(bArr);
        } else {
            if (checkResponseIfCallActionRequired(bArr) || checkResponseIfMusicActionRequired(bArr) || this.mVehicleOperations == null) {
                return;
            }
            checkResponseIfVehicleActionRequired(bArr);
        }
    }

    private boolean checkResponseIfMusicActionRequired(byte[] bArr) {
        Log.d("BLE_Read: ", "checkResponseIfMusicActionRequired");
        if (Arrays.equals(bArr, Response.getVolumeIncreaseRequest())) {
            Log.d("BLE_Read: ", "Response.getVolumeIncreaseRequest()");
            Toast.makeText(this.mContext, "Response.getVolumeIncreaseRequest()", 0).show();
            MusicManagement.getInstance(this.mContext).onVolumeIncrease();
            return true;
        }
        if (Arrays.equals(bArr, Response.getVolumeDecreaseRequest())) {
            Log.d("BLE_Read: ", "Response.getVolumeDecreaseRequest()");
            Toast.makeText(this.mContext, "Response.getVolumeDecreaseRequest()", 0).show();
            MusicManagement.getInstance(this.mContext).onVolumeDecrease();
            return true;
        }
        if (Arrays.equals(bArr, Response.getNextTrackRequest())) {
            System.out.println("next track called");
            boolean isCALL_STATE_RINGING = this.mPreferencesValues.getIsCALL_STATE_RINGING();
            boolean isCALL_STATE_OFFHOOK = this.mPreferencesValues.getIsCALL_STATE_OFFHOOK();
            if (!isCALL_STATE_RINGING || !isCALL_STATE_OFFHOOK) {
                MusicManagement.getInstance(this.mContext).onNextTrack();
            }
            return true;
        }
        if (Arrays.equals(bArr, Response.getmymusicfeedback())) {
            System.out.println("got feedback for music name");
            cancelMusicnamefeedbacktimer();
            return true;
        }
        if (Arrays.equals(bArr, Response.getmymusicstatusfeedback())) {
            System.out.println("got feedback for music status");
            cancelmusicstatusfeedbacktimer();
        }
        if (!Arrays.equals(bArr, Response.getPreviousTrackRequest())) {
            return false;
        }
        boolean isCALL_STATE_RINGING2 = this.mPreferencesValues.getIsCALL_STATE_RINGING();
        boolean isCALL_STATE_OFFHOOK2 = this.mPreferencesValues.getIsCALL_STATE_OFFHOOK();
        if (!isCALL_STATE_RINGING2 || !isCALL_STATE_OFFHOOK2) {
            MusicManagement.getInstance(this.mContext).onPreviousTrack();
        }
        return true;
    }

    private boolean checkResponseIfCallActionRequired(byte[] bArr) {
        if (Arrays.equals(bArr, Response.getIncomingWithZeroSecCallRequest())) {
            Log.v("Call: ", "Callback on last Incoming call with zero duration request received from ECU");
            CallManagement.getInstance(this.mContext).callType = "IncomingWithZeroSec";
            CallManagement.getInstance(this.mContext).makeCall = true;
            return true;
        }
        if (Arrays.equals(bArr, Response.getRejectedCallRequest())) {
            Log.d("Call: ", "Callback on last Rejected call request received from ECU");
            CallManagement.getInstance(this.mContext).callType = "Rejected";
            CallManagement.getInstance(this.mContext).makeCall = true;
            return true;
        }
        if (Arrays.equals(bArr, Response.getMissedCallRequest())) {
            Log.d("Call: ", "Callback on last Missed call request received from ECU");
            CallManagement.getInstance(this.mContext).callType = "Missed";
            CallManagement.getInstance(this.mContext).makeCall = true;
            return true;
        }
        if (Arrays.equals(bArr, Response.getCallAcceptPlayPauseRequest())) {
            Log.d("Call: ", "Arrays.equals(bytesQuery, getCallAcceptPlayPauseRequest())");
            if (this.mPreferencesValues.getIsCALL_STATE_RINGING()) {
                Log.d("Call: ", "if (isCallRinging)");
                CallManagement.getInstance(this.mContext).onAnswerCall();
            } else {
                Log.d("Call: ", "else (isCallRinging)");
                MusicManagement.getInstance(this.mContext).onPlay();
            }
            return true;
        }
        if (Arrays.equals(bArr, Response.getCallRejectStopMusicRequest())) {
            boolean isCALL_STATE_RINGING = this.mPreferencesValues.getIsCALL_STATE_RINGING();
            boolean isCALL_STATE_OFFHOOK = this.mPreferencesValues.getIsCALL_STATE_OFFHOOK();
            if (isCALL_STATE_RINGING) {
                CallManagement.getInstance(this.mContext).onRejectCall();
            }
            if (isCALL_STATE_OFFHOOK) {
                CallManagement.getInstance(this.mContext).onEndCall();
            } else {
                MusicManagement.getInstance(this.mContext).onStop();
            }
            return true;
        }
        byte[] bArr2 = new byte[3];
        for (int i = 0; i < 3; i++) {
            bArr2[i] = bArr[i];
        }
        if (Arrays.equals(bArr2, Response.getCallmynumberPauseRequest())) {
            String str = "";
            for (int i2 = 3; i2 < bArr.length; i2++) {
                byte b = bArr[i2];
                Integer.valueOf(b).getClass();
                if (b == 0) {
                    break;
                }
                str = str + ((char) bArr[i2]);
                System.out.println("number " + i2 + Constants.compare + String.valueOf(str));
            }
            System.out.println("number i got is = " + str);
            CallManagement.getInstance(this.mContext).callmunumber(str);
            return true;
        }
        if (!Arrays.equals(bArr, Response.getmycallfeedback())) {
            return Arrays.equals(bArr, Response.getmynotificationfeedback());
        }
        cancel_callfeedbacktimer();
        return true;
    }

    private void checkResponseIfFWHWActionRequired(byte[] bArr) {
        if (this.mVehicleOperations == null) {
            return;
        }
        byte b = bArr[1];
        if (b == 52) {
            Log.d("Events: ", "> Variant ID received");
            this.mVehicleOperations.onResponse(Interfaces.BLEOperationCallback.EVENT_ID_VARIANT_ID, bArr);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.25
                @Override // java.lang.Runnable
                public void run() {
                    BLE.this.writeToBLEDevice(Response.getFWVersion_request());
                }
            }, 100L);
        } else if (b == 56) {
            Log.d("Events: ", "> FW version received");
            this.mVehicleOperations.onResponse(203, bArr);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.26
                @Override // java.lang.Runnable
                public void run() {
                    BLE.this.writeToBLEDevice(Response.getHWVersion_request());
                }
            }, 100L);
        } else if (b == 57) {
            Log.d("Events: ", "> HW version received");
            this.mVehicleOperations.onResponse(204, bArr);
            onDeviceReady();
        }
    }

    private void checkResponseIfVehicleActionRequired(byte[] bArr) {
        byte b = bArr[0];
        if ((b == 0 && bArr[1] == 2) || (b == 0 && bArr[1] == 5)) {
            if (bArr[2] == 0) {
                this.runtimecounter++;
                System.out.println("end of runtime data navsentflag is true now");
                if (this.runtimecounter == 2) {
                    int i = this.skipnavcount;
                    if (i != 0) {
                        this.skipnavcount = i - 1;
                    }
                    this.runtimecounter = 0;
                    this.navsentflag = true;
                }
            } else {
                this.navsentflag = false;
            }
            byte[] bArr2 = new byte[bArr.length - 2];
            System.arraycopy(bArr, 2, bArr2, 0, bArr.length - 2);
            byte b2 = bArr[1];
            if (b2 == 2) {
                Log.d("Events: ", "> RuntimeDataReceived" + Arrays.toString(bArr));
                this.mVehicleOperations.onResponse(1, bArr2);
            } else if (b2 == 5) {
                Log.d("Events: ", "> DebugDataReceived" + Arrays.toString(bArr));
                this.mVehicleOperations.onResponse(Interfaces.BLEOperationCallback.PARAM_DATA_TYPE_DEBUG, bArr2);
            }
            if (this.issendallowed && this.navsentflag) {
                this.runshorttimer = true;
                mBle.short_timer_2(String.valueOf(1));
                System.out.println("sending nav data navsentflag is false now");
                this.navsentflag = false;
                return;
            }
            return;
        }
        if (b == 16 && bArr[1] == 74) {
            Log.d("Events: ", "PolingDataReceived" + Arrays.toString(bArr));
            System.out.println("length of poling data=" + String.valueOf(bArr.length));
            byte[] bArr3 = new byte[bArr.length - 2];
            System.arraycopy(bArr, 2, bArr3, 0, bArr.length - 2);
            this.mVehicleOperations.onResponse(2, bArr3);
            return;
        }
        if (Arrays.equals(bArr, Response.getFindMe_response())) {
            this.mVehicleOperations.onResponse(101, null);
        } else if (Arrays.equals(bArr, Response.getFollowMe_response())) {
            this.mVehicleOperations.onResponse(102, null);
        }
    }

    private void onDeviceReady() {
        Log.d("Auth: ", ">>> deviceReady()");
        isBusy = false;
        Interfaces.ConnectionStateCallback connectionStateCallback = this.mConnectionStateCallbacks;
        if (connectionStateCallback == null) {
            Log.w("Connect: ", ">>> mBleAuthenticationCallbacks is null so not sending \"Device Ready\" status msg  ");
        } else {
            connectionStateCallback.notifyState(Interfaces.ConnectionStateCallback.DeviceReady);
        }
        if (ignitionState && isConnected && !isBusy) {
            CallManagement.getInstance(this.mContext).activateCallService();
            writeToBLEDevice(addAllBytes(Call.currentCallStateBytes, getNumberAndNameByte(mIncomingNumber, this.mContext)));
        }
        this.musicGSMNotificationStatusRequired = true;
        new MusicManagement(this.mContext).activateMusicTracking();
        new Battery().activateBatteryLevelTracking();
        new GSM().activateGSMSignalTracking();
        scheduleOperationWriteMusicNotificationBatteryGSM();
        this.imAliveTimer = new TimerTask() { // from class: com.hella.pmp3lib.BLE.27
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                BLE.this.sendImAliveToECU();
            }
        };
        new Timer().schedule(this.imAliveTimer, 0L, 3000L);
        Log.v("I'm Alive: ", "imAliveTimer activated");
    }

    public void start_callerservice() {
        mIncomingNumber = "incoming_number";
        CallManagement.getInstance(this.mContext).activateCallService();
        mIncomingNumber = "incoming_number";
        getNumberAndNameByte("incoming_number", this.mContext);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.hella.pmp3lib.BLE$28] */
    public void mytimer() {
        this.mytimer = new CountDownTimer(100L, 100L) { // from class: com.hella.pmp3lib.BLE.28
            @Override // android.os.CountDownTimer
            public void onTick(long j) {
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (BLE.outgoingon) {
                    AudioManager audioManager = (AudioManager) BLE.this.mContext.getSystemService("audio");
                    System.out.println("audio state = " + audioManager.toString());
                }
            }
        }.start();
    }

    public void sendCanData(byte b, byte b2, byte[] bArr, byte[] bArr2) {
        Log.v("Can: ", ">>> sendCanData()");
        byte[] bArr3 = new byte[13];
        bArr3[0] = Util.convertIntToByte(85, 1)[0];
        bArr3[1] = b;
        bArr3[2] = b2;
        bArr3[3] = bArr[0];
        bArr3[4] = bArr[1];
        System.arraycopy(bArr2, 0, bArr3, 5, 8);
        writeToBLEDevice(bArr3);
        this.myjoinedarray_can = bArr3;
    }

    static class CallManagement {
        private static CallManagement mCallManagement;
        private Context mContextCallManagement;
        private PendingIntent mIntent;
        private PreferencesValues mPreferencesValues;
        private StatusBarNotification mStatusBarNotification;
        private TelecomManager mTelecomsManager;
        public boolean makeCall = false;
        public String callType = "";
        private BroadcastReceiver mMessageReceiver = new BroadcastReceiver() { // from class: com.hella.pmp3lib.BLE.CallManagement.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                CallManagement.this.mStatusBarNotification = (StatusBarNotification) intent.getParcelableExtra("statusNotification");
                Log.v("Call: ", ">>> Notification Broadcast");
            }
        };

        private CallManagement(Context context) {
            this.mContextCallManagement = context;
            this.mTelecomsManager = (TelecomManager) context.getSystemService("telecom");
            LocalBroadcastManager.getInstance(context).registerReceiver(this.mMessageReceiver, new IntentFilter("Msg"));
        }

        public static CallManagement getInstance(Context context) {
            if (mCallManagement == null) {
                mCallManagement = new CallManagement(context);
            }
            return mCallManagement;
        }

        public void onAnswerCall() {
            PreferencesValues preferencesValues = PreferencesValues.getInstance(this.mContextCallManagement);
            this.mPreferencesValues = preferencesValues;
            boolean zFirstcallringing = preferencesValues.firstcallringing();
            boolean zSecondcallringing = this.mPreferencesValues.secondcallringing();
            if (zFirstcallringing && !zSecondcallringing) {
                Log.v("Call: ", ">>> firstcall pickup asked");
                this.mPreferencesValues.firstcallpickup(true);
                this.mPreferencesValues.secondcallpickup(false);
            } else if (zFirstcallringing && zSecondcallringing) {
                this.mPreferencesValues.secondcallpickup(true);
                Log.v("Call: ", ">>> second call pickup asked");
            }
            Log.v("Call: ", ">>> onAnswerCall()");
            Log.v("Call: ", "Build.VERSION.SDK_INT >= Build.VERSION_CODES.O");
            if (ActivityCompat.checkSelfPermission(this.mContextCallManagement, "android.permission.ANSWER_PHONE_CALLS") != 0) {
                Log.e("Call: ", "No Phone Call Permission");
                return;
            }
            Call.thisIsMissedCall = false;
            this.mTelecomsManager.acceptRingingCall();
            Log.v("Call: ", "mTelecomsManager.acceptRingingCall()");
        }

        public void onRejectCall() {
            PreferencesValues preferencesValues = PreferencesValues.getInstance(this.mContextCallManagement);
            this.mPreferencesValues = preferencesValues;
            if (preferencesValues.firstcallringing() && this.mPreferencesValues.secondcallringing()) {
                Log.v("Call: ", ">>> second call hangup asked");
                this.mPreferencesValues.secondcallpickup(false);
            } else if (this.mPreferencesValues.firstcallringing() && !this.mPreferencesValues.secondcallringing()) {
                Log.v("Call: ", ">>> firstcall hangup asked");
                this.mPreferencesValues.firstcallpickup(false);
                this.mPreferencesValues.putfirstcallringing(false);
            }
            Log.v("Call: ", ">>> onRejectCall()");
            if (ActivityCompat.checkSelfPermission(this.mContextCallManagement, "android.permission.ANSWER_PHONE_CALLS") != 0) {
                Log.e("Call: ", "onRejectCall no permission so returning.");
                Toast.makeText(this.mContextCallManagement, "onRejectCall no permission so returning", 0).show();
            } else {
                Call.thisIsMissedCall = false;
                this.mTelecomsManager.endCall();
                Log.v("Call: ", "mTelecomsManager.endCall()");
            }
        }

        public void onEndCall() {
            PreferencesValues preferencesValues = PreferencesValues.getInstance(this.mContextCallManagement);
            this.mPreferencesValues = preferencesValues;
            if (preferencesValues.firstcallringing() && this.mPreferencesValues.secondcallringing()) {
                Log.v("Call: ", ">>> second call hangup asked");
                this.mPreferencesValues.secondcallpickup(false);
            } else if (this.mPreferencesValues.firstcallringing() && !this.mPreferencesValues.secondcallringing()) {
                Log.v("Call: ", ">>> firstcall hangup asked");
                this.mPreferencesValues.firstcallpickup(false);
                this.mPreferencesValues.putfirstcallringing(false);
            }
            Log.v("Call: ", ">>> onEndCall()");
            if (ActivityCompat.checkSelfPermission(this.mContextCallManagement, "android.permission.ANSWER_PHONE_CALLS") != 0) {
                return;
            }
            this.mTelecomsManager.endCall();
        }

        public static byte[] getBytesForMissedNumberToECU(String str) {
            Log.v("Call: ", ">>> getBytesForMissedNumberToECU() phNUmber: " + str);
            int i = 2;
            byte[] bArr = {76, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
            bArr[1] = Util.convertIntToByte(str.length(), 1)[0];
            for (int i2 = 0; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                bArr[i] = Util.convertIntToByte(cCharAt, 1)[0];
                i++;
                System.out.println("char at " + i2 + " index is: " + cCharAt);
            }
            return bArr;
        }

        private String getPhoneNumberWithThe(String str) {
            Log.v("Call: ", "getPhoneNumberWithThe() clause: " + str);
            Cursor cursorQuery = this.mContextCallManagement.getContentResolver().query(CallLog.Calls.CONTENT_URI, new String[]{"number"}, str, null, "date DESC limit 1");
            String string = "No Number Found";
            while (cursorQuery.moveToNext()) {
                Log.v("Call: ", "Iterating over Call Log to find " + str + " call");
                string = cursorQuery.getString(0);
            }
            cursorQuery.close();
            return string;
        }

        private String getPhoneNumberWithThe2(String str) {
            Log.v("Call: ", "getPhoneNumberWithThe() clause: " + str);
            Cursor cursorQuery = this.mContextCallManagement.getContentResolver().query(CallLog.Calls.CONTENT_URI.buildUpon().appendQueryParameter("DESC", AppEventsConstants.EVENT_PARAM_VALUE_YES).build(), new String[]{"number"}, str, null, "date");
            String string = "No Number Found";
            while (cursorQuery.moveToNext()) {
                Log.v("Call: ", "Iterating over Call Log to find " + str + " call");
                string = cursorQuery.getString(0);
            }
            cursorQuery.close();
            return string;
        }

        public void activateCallService() {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.CallManagement.2
                @Override // java.lang.Runnable
                public void run() {
                    if (CallManagement.this.makeCall) {
                        Log.v("Call: ", "If block of activateCallService");
                        if (CallManagement.this.makeCallAllowed2()) {
                            return;
                        }
                    }
                    CallManagement.this.activateCallService();
                }
            }, 3000L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean makeCallAllowed2() {
            if (BLE.mBle.iscallcame) {
                callmunumber(BLE.mBle.lastcallnumber);
                this.makeCall = false;
            }
            return false;
        }

        private boolean makeCallAllowed() {
            String str;
            if (this.callType.equals("Missed")) {
                str = "type=3";
            } else {
                str = (this.callType.equals("Rejected") || this.callType.equals("IncomingWithZeroSec")) ? "type=5 OR (type=1 AND duration=0)" : "";
            }
            String phoneNumberWithThe2 = getPhoneNumberWithThe2(str);
            if (phoneNumberWithThe2.equals("No Number Found")) {
                Log.w("Call: ", "No " + this.callType + " Call");
                phoneNumberWithThe2 = "11111";
            } else {
                Log.v("Call: ", "Reach till intent");
            }
            Uri uriFromParts = Uri.fromParts("tel", phoneNumberWithThe2, null);
            Bundle bundle = new Bundle();
            bundle.putBoolean("android.telecom.extra.OUTGOING_CALL_EXTRAS", true);
            if (ActivityCompat.checkSelfPermission(this.mContextCallManagement, "android.permission.CALL_PHONE") != 0) {
                return true;
            }
            this.mTelecomsManager.placeCall(uriFromParts, bundle);
            Log.i("CallMgmt", "activateCallService placeCall: " + phoneNumberWithThe2);
            this.makeCall = false;
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void callmunumber(String str) {
            this.mPreferencesValues = PreferencesValues.getInstance(this.mContextCallManagement);
            if (str.equals(" ")) {
                Log.w("Call: ", "No " + this.callType + " Call");
                return;
            }
            Log.v("Call: ", "Reach till intent");
            Uri uriFromParts = Uri.fromParts("tel", str, null);
            Bundle bundle = new Bundle();
            bundle.putBoolean("android.telecom.extra.OUTGOING_CALL_EXTRAS", true);
            if (ActivityCompat.checkSelfPermission(this.mContextCallManagement, "android.permission.CALL_PHONE") != 0) {
                return;
            }
            this.mTelecomsManager.placeCall(uriFromParts, bundle);
            Log.i("CallMgmt", "activateCallService placeCall: " + str);
        }
    }

    public static class Call extends BroadcastReceiver {
        public static String firstcallnumber;
        private PreferencesValues mPreferencesValues;
        public static byte[] currentCallStateBytes = {74, 32, 0};
        public static byte[] idleBytes = {74, 32, 0};
        public static byte[] activeBytes = {74, 32, 1};
        public static byte[] incomingBytes = {74, 32, 2};
        public static byte[] missedBytes = {74, 32, 3};
        public static byte[] outgoingBytes = {74, 32, 4};
        public static byte[] secondincomingBytes = {74, 32, 5};
        public static byte[] secondmissedBytes = {74, 32, 6};
        public static int thisisfirstcall = 0;
        public static boolean thisIsMissedCall = false;

        public void checkifmissedcallanother() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            this.mPreferencesValues = PreferencesValues.getInstance(context);
            try {
                if (BLE.mBle.issendallowed) {
                    BLE.mBle.issendallowed = false;
                    BLE.mBle.temppause = true;
                }
                BLE.mBle.iscallcame = true;
                System.out.println("Receiver start");
                String stringExtra = intent.getStringExtra(ServerProtocol.DIALOG_PARAM_STATE);
                String stringExtra2 = intent.getStringExtra("incoming_number");
                String unused = BLE.mIncomingNumber = stringExtra2;
                System.out.println(" number is " + stringExtra2);
                System.out.println(" staet is " + stringExtra);
                System.out.println("connection state=telecom");
                if (stringExtra == null) {
                    Log.e("Call: ", "state == null so returning from onReceive method");
                    return;
                }
                if (stringExtra.equals(TelephonyManager.EXTRA_STATE_RINGING)) {
                    Log.d("Call: ", "EXTRA_STATE_RINGING");
                    if (stringExtra2 == null) {
                        return;
                    }
                    MusicManagement.getInstance(context).onPause();
                    this.mPreferencesValues.putIsCALL_STATE_RINGING(true);
                    System.out.println("incoming number is " + stringExtra2);
                    BLE.mBle.lastcallnumber = stringExtra2;
                    int i = thisisfirstcall;
                    if (i == 0) {
                        Log.d("Call: ", "firstcall ringing true");
                        firstcallnumber = stringExtra2;
                        this.mPreferencesValues.putfirstcallringing(true);
                        this.mPreferencesValues.putsecondcallringing(false);
                        thisisfirstcall++;
                    } else if (i == 1) {
                        Log.d("Call: ", "second call ringing true");
                        this.mPreferencesValues.putsecondcallringing(true);
                        thisisfirstcall++;
                    }
                    notifyECU(incomingBytes, context);
                    this.mPreferencesValues.putcallinstancenumber(thisisfirstcall);
                    thisIsMissedCall = true;
                } else if (stringExtra.equals(TelephonyManager.EXTRA_STATE_OFFHOOK) && stringExtra2 != null) {
                    BLE.mBle.lastcallnumber = stringExtra2;
                    boolean zFirstcallpickupstate = this.mPreferencesValues.firstcallpickupstate();
                    boolean zSecondcallpickupstate = this.mPreferencesValues.secondcallpickupstate();
                    Log.d("Call: ", "EXTRA_STATE_OFFHOOK");
                    this.mPreferencesValues.putIsCALL_STATE_OFFHOOK(true);
                    thisIsMissedCall = false;
                    if (!zFirstcallpickupstate || zSecondcallpickupstate) {
                        if (zFirstcallpickupstate && zSecondcallpickupstate) {
                            Log.d("Call: ", "inside second calll active");
                            notifyECU(activeBytes, context);
                        } else if (this.mPreferencesValues.firstcallringing() && !this.mPreferencesValues.secondcallringing()) {
                            Log.d("Call: ", "inside first call active through phone");
                            this.mPreferencesValues.firstcallpickup(true);
                            String unused2 = BLE.mIncomingNumber = firstcallnumber;
                            notifyECU(activeBytes, context);
                        } else if (this.mPreferencesValues.secondcallringing() && this.mPreferencesValues.firstcallpickupstate()) {
                            Log.d("Call: ", "inside second call active through phone");
                            if (BLE.mIncomingNumber.equals(firstcallnumber)) {
                                System.out.println("second call was not picked up");
                            } else {
                                System.out.println("second call was picked up");
                            }
                            this.mPreferencesValues.secondcallpickup(true);
                            notifyECU(activeBytes, context);
                        } else {
                            System.out.println("outgoing number is " + stringExtra2);
                            notifyECU(outgoingBytes, context);
                            boolean unused3 = BLE.outgoingon = true;
                            Log.d("Call: ", "Writing Outgoing Call on ECU");
                        }
                    } else if (!this.mPreferencesValues.secondcallringing()) {
                        Log.d("Call: ", "inside first calll active");
                        String unused4 = BLE.mIncomingNumber = firstcallnumber;
                        notifyECU(activeBytes, context);
                    } else {
                        System.out.println("rejecting second call");
                        if (BLE.mBle.EVENT_ID_CHECK) {
                            notifyECU(missedBytes, context);
                        } else {
                            thisIsMissedCall = true;
                            notifyECU(activeBytes, context);
                        }
                        this.mPreferencesValues.putsecondcallringing(false);
                        thisisfirstcall = 1;
                    }
                    this.mPreferencesValues.putIsCALL_STATE_RINGING(false);
                } else if (stringExtra.equals(TelephonyManager.EXTRA_STATE_IDLE)) {
                    Log.d("Call: ", "EXTRA_STATE_IDLE");
                    if (stringExtra2 == null) {
                        return;
                    }
                    this.mPreferencesValues.firstcallpickup(false);
                    this.mPreferencesValues.putfirstcallringing(false);
                    this.mPreferencesValues.putsecondcallringing(false);
                    this.mPreferencesValues.secondcallpickup(false);
                    if (this.mPreferencesValues.firstcallpickupstate() && !this.mPreferencesValues.secondcallpickupstate()) {
                        this.mPreferencesValues.firstcallpickup(false);
                        this.mPreferencesValues.putfirstcallringing(false);
                    }
                    if (!this.mPreferencesValues.firstcallpickupstate()) {
                        thisisfirstcall = 0;
                    }
                    System.out.println("missed call number is " + stringExtra2);
                    BLE.mBle.lastcallnumber = stringExtra2;
                    this.mPreferencesValues.putIsCALL_STATE_RINGING(false);
                    this.mPreferencesValues.putIsCALL_STATE_OFFHOOK(false);
                    this.mPreferencesValues.putcallinstancenumber(0);
                    checkIfThisIsMissedCall(context);
                }
                if (BLE.mBle.temppause) {
                    BLE.mBle.issendallowed = true;
                    BLE.mBle.temppause = false;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        private void checkIfThisIsMissedCall(Context context) {
            Log.v("Call: ", ">>> checkIfThisIsMissedCall()");
            if (thisIsMissedCall) {
                notifyECU(missedBytes, context);
                Log.i("Call: ", "This was missed call");
            } else {
                notifyECU(idleBytes, context);
            }
            thisIsMissedCall = false;
        }

        private void notifyECU(byte[] bArr, Context context) {
            Log.v("Call: ", ">>> notifyECU()");
            currentCallStateBytes = bArr;
            if (BLE.isConnected && BLE.ignitionState && !BLE.isBusy) {
                if (BLE.mBle.EVENT_ID_CHECK) {
                    BLE.mBle.writeToBLEDevice(BLE.addAllBytes(currentCallStateBytes, BLE.getNumberAndNameByte(BLE.mIncomingNumber, context)));
                } else {
                    BLE.mBle.writeToBLEDevice(currentCallStateBytes);
                }
                if (BLE.mBle.OLD_FW_CKECK) {
                    BLE.mBle.writeToBLEDevice(currentCallStateBytes);
                    BLE.mBle.writeToBLEDevice(currentCallStateBytes);
                    BLE.mBle.writeToBLEDevice(currentCallStateBytes);
                    return;
                } else {
                    if (BLE.mBle.OLD_FW_CKECK) {
                        return;
                    }
                    BLE.mBle.callfeedbacktimer();
                    return;
                }
            }
            Log.w("Call: ", "Not sending call status.");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.hella.pmp3lib.BLE$Call$1] */
        public void mytimer(final Context context) {
            new CountDownTimer(100L, 100L) { // from class: com.hella.pmp3lib.BLE.Call.1
                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    new Intent();
                    AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                    System.out.println("audio state = " + String.valueOf(audioManager.getMode()));
                    String strValueOf = String.valueOf(32);
                    System.out.println("caller state is = " + strValueOf);
                    Call.this.mytimer(context);
                }
            }.start();
        }
    }

    public static class callstate extends PhoneStateListener {
        private String mystate() {
            return String.valueOf(32);
        }
    }

    public static class mycallManagement extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String stringExtra = intent.getStringExtra(ServerProtocol.DIALOG_PARAM_STATE);
            System.out.println("extra state is " + stringExtra);
        }
    }

    static class MusicManagement {
        public static final String NAME = "command";
        public static final String SERVICE = "com.android.music.musicservicecommand";
        static boolean currentMusicStatus = false;
        static boolean isMusicDataUpdated = true;
        private static Context mContextMusicManagement_2;
        private static MusicManagement musicManagement;
        private Context mContextMusicManagement;

        private MusicManagement(Context context) {
            this.mContextMusicManagement = context;
        }

        public static MusicManagement getInstance(Context context) {
            if (musicManagement == null) {
                musicManagement = new MusicManagement(context);
            }
            return musicManagement;
        }

        public void onVolumeIncrease() {
            Log.d("Music: ", "onVolumeIncrease");
            Toast.makeText(this.mContextMusicManagement, "onVolumeIncrease", 0).show();
            AudioManager audioManager = (AudioManager) this.mContextMusicManagement.getSystemService("audio");
            audioManager.adjustVolume(1, 4);
            audioManager.getActivePlaybackConfigurations().toString();
        }

        public void onVolumeDecrease() {
            Log.d("Music: ", "onVolumeDecrease");
            Toast.makeText(this.mContextMusicManagement, "onVolumeDecrease", 0).show();
            ((AudioManager) this.mContextMusicManagement.getSystemService("audio")).adjustVolume(-1, 4);
        }

        public void onPlay() {
            Intent intent = new Intent(SERVICE);
            intent.putExtra(NAME, "play");
            this.mContextMusicManagement.sendBroadcast(intent);
            isMusicDataUpdated = true;
        }

        public void onPause() {
            Intent intent = new Intent(SERVICE);
            intent.putExtra(NAME, "pause");
            this.mContextMusicManagement.sendBroadcast(intent);
            isMusicDataUpdated = true;
        }

        public void onStop() {
            Intent intent = new Intent(SERVICE);
            intent.putExtra(NAME, "stop");
            this.mContextMusicManagement.sendBroadcast(intent);
            isMusicDataUpdated = true;
        }

        public void onNextTrack() {
            Intent intent = new Intent(SERVICE);
            intent.putExtra(NAME, "next");
            this.mContextMusicManagement.sendBroadcast(intent);
        }

        public void onPreviousTrack() {
            Intent intent = new Intent(SERVICE);
            intent.putExtra(NAME, "previous");
            this.mContextMusicManagement.sendBroadcast(intent);
        }

        public void activateMusicTracking() {
            if (BLE.mBle.ispausedone) {
                AudioManager audioManager = (AudioManager) this.mContextMusicManagement.getSystemService("audio");
                boolean z = currentMusicStatus;
                boolean zIsMusicActive = audioManager.isMusicActive();
                currentMusicStatus = zIsMusicActive;
                if (z != zIsMusicActive) {
                    createMusicStatusData();
                    BLE.mBle.ispausedone = false;
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.MusicManagement.1
                        @Override // java.lang.Runnable
                        public void run() {
                            BLE.mBle.ispausedone = true;
                        }
                    }, 1500L);
                }
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.MusicManagement.2
                @Override // java.lang.Runnable
                public void run() {
                    MusicManagement.this.activateMusicTracking();
                }
            }, 50L);
        }

        public void getmusicstatusforchange() {
            Log.v("Music: ", ">>> writeMusicStatusToFW()");
            if (BLE.mBle.musicnameanddatabyte == null || BLE.mBle.musicnameanddatabyte == null) {
                return;
            }
            BLE.mBle.skipnavcount = 2;
            System.out.println("resending music names and data");
            BLE.mBle.writeToBLEDevice(BLE.mBle.musicnameanddatabyte);
        }

        static void createMusicStatusData() {
            Log.v("Music: ", ">>> writeMusicStatusToFW()");
            BLE.mBle.skipnavcount = 2;
            System.out.println("music changed from scheduler");
            AudioManager audioManager = (AudioManager) BLE.mBle.mContext.getSystemService("audio");
            final byte b = audioManager.isMusicActive() ? (byte) 1 : (byte) 0;
            BLE.mBle.ismusicplayin = audioManager.isMusicActive();
            BLE.mBle.mymusicstatusbyte = b;
            if (BLE.mBle.ismusicplayin) {
                BLE.mBle.cancelmusicstatusfeedbacktimer();
                notifyECU(b);
                BLE.mBle.musicstatusfeedbacktimer(b);
                return;
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.MusicManagement.3
                @Override // java.lang.Runnable
                public void run() {
                    BLE.mBle.cancelmusicstatusfeedbacktimer();
                    MusicManagement.notifyECU(b);
                    BLE.mBle.musicstatusfeedbacktimer(b);
                }
            }, 50L);
        }

        static void createMusicstatusdatafromspotify(boolean z) {
            BLE.mBle.skipnavcount = 2;
            notifyECU(!z ? (byte) 0 : (byte) 1);
        }

        static void createMusicStatusDatafromnotification(String str) {
            Log.v("Music: ", ">>> writeMusicStatusToFW()");
            try {
                BLE.mBle.skipnavcount = 2;
                notifyECUformusicnotification(((AudioManager) BLE.mBle.mContext.getSystemService("audio")).isMusicActive() ? (byte) 1 : (byte) 0, str);
            } catch (NullPointerException unused) {
            }
        }

        private static void notifyECUformusicnotification(byte b, String str) {
            Log.i("Music: ", ">>> notifyECU() from notification");
            if (BLE.mBle.EVENT_ID_CHECK) {
                if (BLE.isConnected && BLE.ignitionState && !BLE.isBusy) {
                    BLE.mBle.cancelMusicnamefeedbacktimer();
                    BLE.mBle.writeToBLEDevice(BLE.addAllBytes(new byte[]{74, 48, b}, BLE.convert_str_byte(str)));
                    BLE.mBle.musicnameanddatabyte = BLE.addAllBytes(new byte[]{74, 48, b}, BLE.convert_str_byte(str));
                    BLE.mBle.setMusicnamefeedbacktimer(b, str);
                    isMusicDataUpdated = false;
                    return;
                }
                Log.w("Music: ", "Not sending Music status to ECU");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void notifyECU(byte b) {
            Log.i("Music: ", ">>> notifyECU()");
            if (BLE.isConnected && BLE.ignitionState && !BLE.isBusy) {
                System.out.println("sending music staus only");
                if (BLE.mBle.OLD_FW_CKECK) {
                    BLE.mBle.writeToBLEDevice(new byte[]{74, 48, b});
                    BLE.mBle.writeToBLEDevice(new byte[]{74, 48, b});
                    BLE.mBle.writeToBLEDevice(new byte[]{74, 48, b});
                    isMusicDataUpdated = false;
                    return;
                }
                BLE.mBle.writeToBLEDevice(new byte[]{74, 49, b});
                isMusicDataUpdated = false;
                return;
            }
            Log.w("Music: ", "Not sending Music status to ECU");
        }
    }

    static class Battery {
        static int currentLevel = 0;
        static boolean isBatteryLevelDataUpdated = true;
        static int previouslySent = -1;

        Battery() {
        }

        void activateBatteryLevelTracking() {
            int intExtra = BLE.mBle.mContext.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra(FirebaseAnalytics.Param.LEVEL, -1);
            currentLevel = intExtra;
            if (intExtra != -1 && intExtra != previouslySent) {
                previouslySent = intExtra;
                isBatteryLevelDataUpdated = true;
            }
            Log.d("Battery: ", "Battery Level: " + currentLevel);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.Battery.1
                @Override // java.lang.Runnable
                public void run() {
                    Battery.this.activateBatteryLevelTracking();
                }
            }, 20000L);
        }

        static void createBatteryLevelData() {
            Log.d("Battery: ", "writeBatteryLevelToFW() Level: " + currentLevel);
            notifyECU(Util.convertIntToByte(currentLevel, 1)[0]);
        }

        private static void notifyECU(byte b) {
            Log.i("Battery: ", ">>> notifyECU()");
            BLE.mBle.skipnavcount = 2;
            if (BLE.isConnected && BLE.ignitionState && !BLE.isBusy) {
                BLE.mBle.writeToBLEDevice(new byte[]{74, SignedBytes.MAX_POWER_OF_TWO, b});
                isBatteryLevelDataUpdated = false;
            } else {
                Log.w("Battery: ", "Not sending Battery level to ECU");
            }
        }
    }

    static class GSM {
        static int currentLevel = 2;
        static boolean isGSMDataUpdated = true;
        static int previouslySent = -1;

        GSM() {
        }

        void activateGSMSignalTracking() {
            int signalStrength = getSignalStrength();
            currentLevel = signalStrength;
            if (signalStrength != previouslySent) {
                previouslySent = signalStrength;
                isGSMDataUpdated = true;
            }
            Log.v("GSM: ", "Network Level: " + currentLevel);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.GSM.1
                @Override // java.lang.Runnable
                public void run() {
                    GSM.this.activateGSMSignalTracking();
                }
            }, 5000L);
        }

        private int getSignalStrength() throws SecurityException {
            List<CellInfo> allCellInfo = ((TelephonyManager) BLE.mBle.mContext.getSystemService("phone")).getAllCellInfo();
            CellSignalStrengthLte cellSignalStrength = null;
            if (allCellInfo != null) {
                for (int i = 0; i < allCellInfo.size(); i++) {
                    if (allCellInfo.get(i).isRegistered()) {
                        if (allCellInfo.get(i) instanceof CellInfoWcdma) {
                            ((CellInfoWcdma) allCellInfo.get(i)).getCellSignalStrength();
                        } else if (allCellInfo.get(i) instanceof CellInfoGsm) {
                            ((CellInfoGsm) allCellInfo.get(i)).getCellSignalStrength();
                        } else if (allCellInfo.get(i) instanceof CellInfoLte) {
                            cellSignalStrength = ((CellInfoLte) allCellInfo.get(i)).getCellSignalStrength();
                        } else if (allCellInfo.get(i) instanceof CellInfoCdma) {
                            ((CellInfoCdma) allCellInfo.get(i)).getCellSignalStrength();
                        }
                    }
                }
            }
            Log.v("GSM: ", "> Network cellSignalStrengthLte: " + cellSignalStrength);
            if (cellSignalStrength == null) {
                return 2;
            }
            return cellSignalStrength.getLevel();
        }

        public static void createGSMData() {
            Log.i("GSM: ", ">>> writeSignalToECU() signalStrength level: " + currentLevel);
            notifyECU(Util.convertIntToByte(currentLevel, 1)[0]);
        }

        private static void notifyECU(byte b) {
            Log.i("GSM: ", ">>> notifyECU()");
            BLE.mBle.skipnavcount = 2;
            if (BLE.isConnected && BLE.ignitionState && !BLE.isBusy) {
                BLE.mBle.writeToBLEDevice(new byte[]{74, 65, b});
                isGSMDataUpdated = false;
            } else {
                Log.w("Notification: ", "Not sending GSM Signal to ECU");
            }
        }
    }

    public static class NotificationManagement extends NotificationListenerService {
        public static int count_email = 0;
        public static int count_sms = 0;
        public static int count_social = 0;
        private static byte[] notificationData = new byte[0];
        static boolean notificationDataUpdated = false;
        public static String smsPackageName = "gtra";

        public NotificationManagement() {
            Log.v("Notification: ", ">>> NotificationService init()");
        }

        @Override // android.app.Service
        public void onCreate() {
            super.onCreate();
            Log.v("Notification: ", ">>> onCreate()");
        }

        @Override // android.service.notification.NotificationListenerService, android.app.Service
        public void onDestroy() {
            super.onDestroy();
            Log.w("Notification: ", ">>> onDestroy()");
        }

        @Override // android.service.notification.NotificationListenerService
        public void onListenerConnected() {
            super.onListenerConnected();
            Log.i("Notification: ", ">>> onListenerConnected()");
        }

        @Override // android.service.notification.NotificationListenerService
        public void onListenerDisconnected() {
            super.onListenerDisconnected();
            Log.w("Notification: ", ">>> onListenerDisconnected()");
        }

        @Override // android.service.notification.NotificationListenerService
        public void onNotificationPosted(StatusBarNotification statusBarNotification) {
            String str;
            String str2;
            byte b;
            NotificationManagement notificationManagement;
            try {
                System.out.println("getting notification");
                Bundle bundle = statusBarNotification.getNotification().extras;
                if (BLE.isConnected && !BLE.isBusy) {
                    if ((bundle.get(NotificationCompat.EXTRA_TEMPLATE) != null ? bundle.get(NotificationCompat.EXTRA_TEMPLATE).toString() : "").contains("MediaStyle")) {
                        String string = bundle.get(NotificationCompat.EXTRA_TITLE) != null ? bundle.get(NotificationCompat.EXTRA_TITLE).toString() : "";
                        String string2 = bundle.get(NotificationCompat.EXTRA_TEXT) != null ? bundle.get(NotificationCompat.EXTRA_TEXT).toString() : "";
                        Log.d("String: TITLE", string);
                        Log.d("String: ARTIST", string2);
                        if (string.toUpperCase().equals(BLE.mBle.currenttrackandartistname.toUpperCase())) {
                            return;
                        }
                        BLE.mBle.currenttrackandartistname = string;
                        if (string.length() > 50) {
                            string = string.substring(0, 50);
                        }
                        if (string2.length() > 25) {
                            string2 = string2.substring(0, 25);
                        }
                        String str3 = string + ";" + string2;
                        if (BLE.mBle.fivehundredtimer == null) {
                            doafivehundreddelay(str3);
                            return;
                        } else {
                            cancelfivehundredtimer();
                            doafivehundreddelay(str3);
                            return;
                        }
                    }
                }
                String packageName = statusBarNotification.getPackageName();
                Log.v("Notification: ", ">>> onNotificationPosted(): " + statusBarNotification.getId() + ", text: " + ((Object) statusBarNotification.getNotification().tickerText) + ", package: " + statusBarNotification.getPackageName());
                System.out.println("id=" + statusBarNotification.getId() + " keygroup=" + statusBarNotification.getGroupKey().toString() + " getkey=" + statusBarNotification.getKey().toString() + " getnoficication=" + statusBarNotification.getNotification() + " getnext=" + statusBarNotification.getTag() + " getuser=" + statusBarNotification.getUser() + " getnotification.text=");
                if (packageName.contains("com.spotify.music") || packageName.contains("com.google.android.music") || packageName.contains("com.google.android.apps.youtube.music") || packageName.contains("com.apple.android.music")) {
                    System.out.println("inside my if loop");
                    String[] strArr = new String[0];
                    try {
                        BLE.mBle.newstring = statusBarNotification.getNotification().tickerText.toString();
                        if (BLE.mBle.newstring.equals(BLE.mBle.oldstring)) {
                            return;
                        }
                        BLE.mBle.oldstring = statusBarNotification.getNotification().tickerText.toString();
                        if (statusBarNotification.getNotification().tickerText.toString().contains("—")) {
                            String[] strArrSplit = statusBarNotification.getNotification().tickerText.toString().split("—");
                            for (int i = 0; i <= strArrSplit.length - 1; i++) {
                                System.out.println("mylist2 " + strArrSplit[i]);
                            }
                            String str4 = strArrSplit[0];
                            String str5 = strArrSplit[1];
                            System.out.println("songname=" + str4 + " artist name=" + str5);
                            if (str4.length() > 55) {
                                str4.substring(0, 50);
                            }
                            if (str5.length() > 55) {
                                str5.substring(0, 50);
                            }
                        }
                    } catch (NullPointerException unused) {
                        System.out.println("null pointer exception");
                    }
                    System.out.println(Arrays.toString(strArr));
                }
                if (packageName == null) {
                    Log.w("Notification: ", "PackageName == null so returning from method");
                    return;
                }
                if (packageName.contains(".facebook") || packageName.contains(".snapchat") || packageName.contains(".line") || packageName.contains(".instagram") || packageName.contains(".snapchat") || packageName.contains(".whatsapp") || packageName.contains(".viber") || packageName.contains(".skype") || packageName.contains(".telegram") || packageName.contains(".toyopagroup.picaboo") || packageName.contains(".toyopagroup.Snapchat") || packageName.contains(".toyopagroup.Snapchat")) {
                    try {
                        Bundle bundle2 = statusBarNotification.getNotification().extras;
                        String string3 = bundle2.getString(NotificationCompat.EXTRA_TITLE);
                        String string4 = bundle2.getCharSequence(NotificationCompat.EXTRA_TEXT).toString();
                        str = NotificationCompat.EXTRA_TEXT;
                        PrintStream printStream = System.out;
                        str2 = NotificationCompat.EXTRA_TITLE;
                        printStream.println("title and message are =" + string3 + " , " + string4);
                        if (packageName.contains(".whatsapp")) {
                            b = Ascii.DLE;
                        } else if (packageName.contains(".telegram")) {
                            b = 17;
                        } else if (packageName.contains(".snapchat") || packageName.contains(".toyopagroup.Snapchat")) {
                            b = Ascii.DC2;
                        } else if (packageName.contains(".instagram")) {
                            b = 19;
                        } else if (packageName.contains(".viber")) {
                            b = Ascii.DC4;
                        } else if (packageName.contains(".skype")) {
                            b = Ascii.NAK;
                        } else if (packageName.contains(".toyopagroup.picaboo")) {
                            b = Ascii.SYN;
                        } else if (packageName.contains(".line")) {
                            b = Ascii.ETB;
                        } else {
                            b = packageName.contains(".facebook") ? Ascii.CAN : (byte) 0;
                        }
                        Log.v("Notification: ", "packageName.contains some social media package name");
                        Log.v("Notification: ", "packageName.contains some social media package name and names" + string3 + " , " + string4);
                        count_social = count_social + 1;
                        if (string4.length() > 118) {
                            string4 = string4.substring(0, 117);
                        }
                        BLE.mBle.skipnavcount = 2;
                        if (BLE.mBle.EVENT_ID_CHECK) {
                            notificationManagement = this;
                            notificationManagement.createNotificationDatawithpackagename(b, count_social, BLE.convert_str_byte(string4));
                        } else {
                            notificationManagement = this;
                            notificationManagement.createNotificationData((byte) 3, count_social);
                        }
                    } catch (NullPointerException unused2) {
                        return;
                    }
                } else {
                    notificationManagement = this;
                    str = NotificationCompat.EXTRA_TEXT;
                    str2 = NotificationCompat.EXTRA_TITLE;
                }
                if (!packageName.contains("apps.messaging") && !packageName.contains("truecaller") && !packageName.contains(smsPackageName)) {
                    if (packageName.contains("android.gm") || packageName.contains(".gmail") || packageName.contains(".outlook")) {
                        Log.v("Notification: ", "packageName.contains email");
                        Bundle bundle3 = statusBarNotification.getNotification().extras;
                        String string5 = bundle3.getString(str2);
                        String string6 = ((CharSequence) Objects.requireNonNull(bundle3.getCharSequence(NotificationCompat.EXTRA_BIG_TEXT))).toString();
                        System.out.println("title and message are =" + string5 + " , " + string6);
                        if (string6.length() > 180) {
                            string6 = string6.substring(0, 117);
                        }
                        Log.v("Notification: ", "packageName.contains some email package name");
                        Log.v("Notification: ", "packageName.contains email media package name and names and conectn" + string5 + "," + string6);
                        count_email = count_email + 1;
                        BLE.mBle.skipnavcount = 2;
                        if (BLE.mBle.EVENT_ID_CHECK) {
                            notificationManagement.createNotificationDatawithpackagename((byte) 2, count_email, BLE.convert_str_byte(string6));
                            return;
                        } else {
                            notificationManagement.createNotificationData((byte) 2, count_email);
                            return;
                        }
                    }
                    return;
                }
                String str6 = str2;
                Log.v("Notification: ", "packageName.contains messaging");
                Bundle bundle4 = statusBarNotification.getNotification().extras;
                String string7 = bundle4.getString(str6);
                String string8 = bundle4.getCharSequence(str).toString();
                System.out.println("title and message are =" + string7 + " , " + string8);
                Log.v("Notification: ", "packageName.contains some sms package name");
                Log.v("Notification: ", "packageName.contains some smspackage name and names" + string7 + " , " + string8);
                count_sms = count_sms + 1;
                if (string8.length() > 118) {
                    string8 = string8.substring(0, 117);
                }
                BLE.mBle.skipnavcount = 2;
                if (BLE.mBle.EVENT_ID_CHECK) {
                    notificationManagement.createNotificationDatawithpackagename((byte) 1, count_sms, BLE.convert_str_byte(string8));
                } else {
                    notificationManagement.createNotificationData((byte) 1, count_sms);
                }
            } catch (NullPointerException e) {
                System.out.println("null pointer execption" + e.toString());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cancelfivehundredtimer() {
            if (BLE.mBle.fivehundredtimer != null) {
                BLE.mBle.fivehundredtimer.cancel();
                BLE.mBle.fivehundredtimer = null;
                BLE.mBle.fivehundredcounter = 0;
            }
        }

        private void doafivehundreddelay(final String str) {
            if (BLE.mBle.fivehundredtimer == null) {
                BLE.mBle.fivehundredtimer = new TimerTask() { // from class: com.hella.pmp3lib.BLE.NotificationManagement.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        if (BLE.mBle.fivehundredcounter <= 500) {
                            BLE.access$3408(BLE.mBle);
                            return;
                        }
                        System.out.println("500 ms cleared now seding music data");
                        MusicManagement.createMusicStatusDatafromnotification(str);
                        NotificationManagement.this.cancelfivehundredtimer();
                        BLE.mBle.fivehundredcounter = 0;
                    }
                };
                new Timer().schedule(BLE.mBle.fivehundredtimer, 1L, 1L);
            }
        }

        private void createnotificationdatawithpackagenameandtext(byte b, int i, byte[] bArr, byte[] bArr2) {
            notificationData = BLE.addAllBytes(BLE.addAllBytes(new byte[]{77, b, Util.convertIntToByte(i, 1)[0]}, bArr), bArr2);
            notificationDataUpdated = true;
        }

        private void createNotificationDatawithpackagename(byte b, int i, byte[] bArr) {
            Log.v("Notification: ", ">>> createNotificationData()");
            notificationData = BLE.addAllBytes(new byte[]{77, b, Util.convertIntToByte(i, 1)[0]}, bArr);
            System.out.println(notificationData);
            notificationDataUpdated = true;
            notifyECU();
        }

        @Override // android.service.notification.NotificationListenerService
        public void onNotificationRemoved(StatusBarNotification statusBarNotification) {
            boolean z;
            try {
                Log.v("Notification: ", ">>> onNotificationRemoved ");
                if ((statusBarNotification.getNotification().flags & 512) != 0) {
                    Log.v("Notification: ", ">>> isGroupAction = true ");
                    z = true;
                } else {
                    z = false;
                }
                Log.v("Notification: ", "Notification Removed: " + statusBarNotification.getId() + ", text: " + ((Object) statusBarNotification.getNotification().tickerText) + ", package: " + statusBarNotification.getPackageName());
                String packageName = statusBarNotification.getPackageName();
                if (packageName == null) {
                    Log.w("Notification: ", "packageName == null so returning from method ");
                    return;
                }
                if (packageName.contains("apps.messaging") || packageName.contains(smsPackageName)) {
                    Log.v("Notification: ", "packageName.contains SMS");
                    if (z) {
                        Log.v("Notification: ", "isGroupAction == true ");
                        count_sms = 0;
                    } else {
                        Log.v("Notification: ", "isGroupAction == false ");
                        count_sms--;
                    }
                    createNotificationData((byte) 1, count_sms);
                }
                if (packageName.contains("android.gm") || packageName.contains(".gmail") || packageName.contains(".outlook")) {
                    Log.v("Notification: ", "packageName.contains(\"android.gm\") || packageName.contains(\".gmail\") || packageName.contains(\".outlook\") ");
                    if (z) {
                        count_email = 0;
                        Log.v("Notification: ", "isGroupAction == true ");
                    } else {
                        Log.v("Notification: ", "isGroupAction == false ");
                        count_email--;
                    }
                    createNotificationData((byte) 2, count_email);
                }
                if (!packageName.contains(".facebook") && !packageName.contains(".snapchat") && !packageName.contains(".line") && !packageName.contains(".instagram") && !packageName.contains(".snapchat") && !packageName.contains(".whatsapp") && !packageName.contains(".viber") && !packageName.contains(".skype") && !packageName.contains(".telegram") && !packageName.contains(".toyopagroup.picaboo") && !packageName.contains(".toyopagroup.Snapchat")) {
                    return;
                }
                Log.v("Notification: ", "packageName.contains some social media package name");
                if (z) {
                    count_social = 0;
                    Log.v("Notification: ", "Tag.NotificationisGroupAction == true");
                } else {
                    Log.v("Notification: ", "isGroupAction == false");
                    count_social--;
                }
                createNotificationData((byte) 3, count_social);
            } catch (NullPointerException e) {
                System.out.println("null pointer exception " + e.toString());
            }
        }

        private void createNotificationData(byte b, int i) {
            Log.v("Notification: ", ">>> createNotificationData()");
            notificationData = new byte[]{77, b, Util.convertIntToByte(i, 1)[0]};
            notificationDataUpdated = true;
        }

        static void notifyECU() {
            Log.i("Notification: ", ">>> notifyECU() : Data " + Arrays.toString(notificationData));
            if (BLE.isConnected && BLE.ignitionState && !BLE.isBusy) {
                BLE.mBle.writeToBLEDevice(notificationData);
                notificationDataUpdated = false;
            } else {
                Log.w("Notification: ", "Not sending Notification to ECU");
            }
        }
    }

    static class Swc_XTEA {
        int ITTERATION_COUNT2 = 2;
        int ITTERATION_COUNT4 = 4;
        int Shift8 = 8;
        int Shift16 = 16;
        int Shift24 = 24;
        long UnsignedInt = 4294967295L;

        Swc_XTEA() {
        }

        public long[] xtea1(int[] iArr, long[] jArr) {
            boolean z = false;
            long j = jArr[0];
            boolean z2 = true;
            long j2 = jArr[1];
            long j3 = 0;
            long j4 = 0;
            while (j3 < this.ITTERATION_COUNT2) {
                long j5 = this.UnsignedInt;
                boolean z3 = z;
                long j6 = (j + ((((long) iArr[(int) (j4 & 3)]) + j4) ^ (((((j2 << 4) & j5) ^ ((j2 >> 5) & j5)) + j2) & j5))) & j5 & j5;
                j4 -= 1640531527;
                boolean z4 = z2;
                long j7 = (j2 + ((((long) iArr[(int) ((j4 >> 11) & 3)]) + j4) ^ (((((j6 << 4) & j5) ^ ((j6 >> 5) & j5)) + j6) & j5))) & j5 & j5;
                j3++;
                z2 = z4;
                j2 = j6;
                j = j7;
                z = z3;
            }
            boolean z5 = z;
            boolean z6 = z2;
            long j8 = j + ((long) iArr[2]);
            long j9 = this.UnsignedInt;
            jArr[z5 ? 1 : 0] = j8 & j9;
            jArr[z6 ? 1 : 0] = (j2 + ((long) iArr[3])) & j9;
            return jArr;
        }

        public long[] Conversion_8_t0_32bit_DATA_Array2(int[] iArr) {
            long[] jArr = new long[this.ITTERATION_COUNT2];
            for (byte b = 0; b < this.ITTERATION_COUNT2; b = (byte) (b + 1)) {
                int i = this.ITTERATION_COUNT4;
                int i2 = iArr[i * b];
                int i3 = this.Shift8;
                long j = (i2 << i3) | iArr[(i * b) + 1];
                jArr[b] = j;
                long j2 = (j << i3) | ((long) iArr[(i * b) + 2]);
                jArr[b] = j2;
                jArr[b] = (j2 << i3) | ((long) iArr[(i * b) + 3]);
            }
            return jArr;
        }

        public int[] Conversion_32_t0_8bit_DATA(int[] iArr, long[] jArr) {
            for (int i = 0; i < this.ITTERATION_COUNT2; i++) {
                int i2 = this.ITTERATION_COUNT4;
                long j = jArr[i];
                iArr[i2 * i] = (int) (j >> this.Shift24);
                iArr[(i2 * i) + 1] = (int) ((j >> this.Shift16) & 255);
                iArr[(i2 * i) + 2] = (int) ((j >> this.Shift8) & 255);
                iArr[(i2 * i) + 3] = (int) (j & 255);
            }
            return iArr;
        }
    }

    static class PreferencesValues {
        public static final String DEFAULT_CALL_STATE_OFFHOOK = "DEFAULT_CALL_STATE_OFFHOOK";
        public static final String DEFAULT_CALL_STATE_RINGING = "DEFAULT_CALL_STATE_RINGING";
        public static final String DEFAULT_MACID = "DEFAULT_MACID";
        public static final String DEFAULT_NAME = "default_settings";
        public static final String DEFAULT_NUMBER = "DEFAULT_NUMBER";
        public static final String MAC_ID = "MAC_ID";
        public static final String RANDOM_NUMBER = "RANDOM_NUMBER";
        public static int callinstancenumber;
        private static PreferencesValues mPreferencesValues;
        private Context mContext;
        private SharedPreferences.Editor mEditor;
        private SharedPreferences mSharedPreferences;

        private PreferencesValues(Context context) {
            this.mContext = context;
            SharedPreferences sharedPreferences = context.getSharedPreferences(DEFAULT_NAME, 0);
            this.mSharedPreferences = sharedPreferences;
            this.mEditor = sharedPreferences.edit();
        }

        public static synchronized PreferencesValues getInstance(Context context) {
            PreferencesValues preferencesValues;
            preferencesValues = new PreferencesValues(context);
            mPreferencesValues = preferencesValues;
            return preferencesValues;
        }

        public void putMacIdPreferences(String str) {
            this.mEditor.putString(MAC_ID, str);
            this.mEditor.commit();
        }

        public String getStoredMacIdPreferences() {
            return this.mSharedPreferences.getString(MAC_ID, DEFAULT_MACID);
        }

        public void putRandomNumberPreferences(String str) {
            this.mEditor.putString(RANDOM_NUMBER, str);
            this.mEditor.commit();
        }

        public String getStoredRandomNumberPreferences() {
            return this.mSharedPreferences.getString(RANDOM_NUMBER, DEFAULT_NUMBER);
        }

        public void putIsPairingIsDone(boolean z) {
            this.mEditor.putBoolean("isPaired", z);
            this.mEditor.commit();
        }

        public boolean getIsPairingIsDone() {
            return this.mSharedPreferences.getBoolean("isPaired", false);
        }

        public void putIsCALL_STATE_RINGING(boolean z) {
            this.mEditor.putBoolean(DEFAULT_CALL_STATE_RINGING, z);
            this.mEditor.commit();
        }

        public boolean getIsCALL_STATE_RINGING() {
            return this.mSharedPreferences.getBoolean(DEFAULT_CALL_STATE_RINGING, false);
        }

        public void putIsCALL_STATE_OFFHOOK(boolean z) {
            this.mEditor.putBoolean(DEFAULT_CALL_STATE_OFFHOOK, z);
            this.mEditor.commit();
        }

        public boolean getIsCALL_STATE_OFFHOOK() {
            return this.mSharedPreferences.getBoolean(DEFAULT_CALL_STATE_OFFHOOK, false);
        }

        public void putcallinstancenumber(int i) {
            callinstancenumber = i;
            this.mEditor.putInt("callinstancenumber", i);
        }

        public int getCallinstancenumber() {
            return this.mSharedPreferences.getInt("callinstancenumber", callinstancenumber);
        }

        public void putfirstcallringing(boolean z) {
            this.mEditor.putBoolean("firstringingstate", z);
            this.mEditor.commit();
        }

        public void putsecondcallringing(boolean z) {
            this.mEditor.putBoolean("secondringingstate", z);
            this.mEditor.commit();
        }

        public void firstcallpickup(boolean z) {
            this.mEditor.putBoolean("firstcallstate", z);
            this.mEditor.commit();
        }

        public void secondcallpickup(boolean z) {
            this.mEditor.putBoolean("secondcallstate", z);
            this.mEditor.commit();
        }

        public void putmyoutgoingcall(boolean z) {
            this.mEditor.putBoolean("myoutgoingcall", z);
            this.mEditor.commit();
        }

        public boolean getmyoutgoingcallstate() {
            return this.mSharedPreferences.getBoolean("myoutgoingcall", false);
        }

        public boolean firstcallringing() {
            return this.mSharedPreferences.getBoolean("firstringingstate", false);
        }

        public boolean secondcallringing() {
            return this.mSharedPreferences.getBoolean("secondringingstate", false);
        }

        public boolean firstcallpickupstate() {
            return this.mSharedPreferences.getBoolean("firstcallstate", false);
        }

        public boolean secondcallpickupstate() {
            return this.mSharedPreferences.getBoolean("secondcallstate", false);
        }
    }

    private static class Response {
        private Response() {
        }

        public static byte[] pairingResponse() {
            byte[] bArr = new byte[16];
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            bArr[3] = Ascii.SI;
            return bArr;
        }

        public static byte[] deviceNameRequest() {
            byte[] bArr = new byte[16];
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            bArr[3] = Ascii.SO;
            return bArr;
        }

        public static byte[] pairingSuccessResponse() {
            byte[] bArr = new byte[16];
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            bArr[3] = 79;
            return bArr;
        }

        public static byte[] getIncomingWithZeroSecCallRequest() {
            return new byte[]{75, 83, 6, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        }

        public static byte[] getRejectedCallRequest() {
            return new byte[]{75, 83, 5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        }

        public static byte[] getMissedCallRequest() {
            return new byte[]{75, 83, 4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        }

        public static byte[] getCallAcceptPlayPauseRequest() {
            return new byte[]{75, 83, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        }

        public static byte[] getCallmynumberPauseRequest() {
            return new byte[]{75, 76, 4};
        }

        public static byte[] getmylooptimeRequest() {
            return new byte[]{75, 76, Ascii.SO};
        }

        public static byte[] getmymusicfeedback() {
            return new byte[]{78, 74, 48};
        }

        public static byte[] getmymusicstatusfeedback() {
            return new byte[]{78, 74, 49};
        }

        public static byte[] getmusicstatus() {
            return new byte[]{78, 79};
        }

        public static byte[] getmycallfeedback() {
            return new byte[]{78, 74, 32};
        }

        public static byte[] getmynotificationfeedback() {
            return new byte[]{78, 74, 3};
        }

        public static byte[] getCallRejectStopMusicRequest() {
            return new byte[]{75, 76, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        }

        public static byte[] getPreviousTrackRequest() {
            return new byte[]{75, 83, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        }

        public static byte[] getNextTrackRequest() {
            return new byte[]{75, 83, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        }

        public static byte[] getVolumeIncreaseRequest() {
            return new byte[]{75, 83, 7, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        }

        public static byte[] getVolumeDecreaseRequest() {
            return new byte[]{75, 83, 8, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        }

        public static byte[] getFindMe_request() {
            return new byte[]{65, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        }

        public static byte[] getFWVersion_request() {
            return new byte[]{68, 56, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        }

        public static byte[] getHWVersion_request() {
            return new byte[]{68, 57, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        }

        public static byte[] getVariant_request() {
            return new byte[]{68, 52, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        }

        public static byte[] getFindMe_response() {
            return new byte[]{65, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        }

        public static byte[] getFollowMe_request() {
            return new byte[]{66, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        }

        public static byte[] getSeatOpen_request() {
            return new byte[]{70, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        }

        public static byte[] getTripData30_request() {
            return new byte[]{Ascii.DLE, 10, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        }

        public static byte[] getFollowMe_response() {
            return new byte[]{66, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        }

        public static byte[] getPhoneOSType_request() {
            byte[] bArr = {0, 3, 65, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
            if (Build.MANUFACTURER.toLowerCase().contains("samsung")) {
                bArr[3] = 83;
            }
            return bArr;
        }
    }

    static class DBCReader {
        private static final String[] KEYWORDS = {"VERSION ", "NS_ : ", "BS_:", "BU_: ", "BO_ ", "BO_TX_BU_ ", "CM_ ", "CM_ BO_ ", "CM_ EV_ ", "CM_ SG_ ", "BA_DEF_ ", "BA_DEF_ BU_ ", "BA_DEF_REL_ BU_SG_REL_ ", "BA_DEF_ SG_ ", "BA_ ", "EV_ ", "VAL_ ", "BA_DEF_DEF_ ", "BA_DEF_DEF_REL_ ", "VAL_TABLE_ ", "SIG_VALTYPE_ ", "CAT_DEF_"};
        private static final String ORPHANED_SIGNALS = "VECTOR__INDEPENDENT_SIG_MSG";
        private static Bus bus;
        private Map<Long, Set<Signal>> muxed = new TreeMap();

        private enum SignalType {
            MULTIPLEXOR,
            MULTIPLEX,
            PLAIN
        }

        private static boolean isDivider(char c) {
            return c == '[' || c == ']' || c == '(' || c == ')' || c == '|' || c == ',' || c == '@' || c == ' ' || c == ';';
        }

        private static boolean isQuote(char c) {
            return c == '\"';
        }

        private static boolean isSymbol(char c) {
            return c == '+' || c == '-';
        }

        DBCReader() {
        }

        /* JADX INFO: Removed unreachable split cross block B:49:0x0076 */
        /* JADX WARN: Code duplicated, block: B:31:0x005c A[Catch: IOException -> 0x0046, PHI: r1
          0x005c: PHI (r1v5 java.io.BufferedReader) = (r1v18 java.io.BufferedReader), (r1v19 java.io.BufferedReader) binds: [B:30:0x005a, B:35:0x0064] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #3 {IOException -> 0x0046, blocks: (B:15:0x0042, B:31:0x005c), top: B:50:0x0016, outer: #5 }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.io.BufferedReader] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v7 */
        public boolean parseDCBFile(String str, Context context) throws Throwable {
            BufferedReader bufferedReader;
            String line;
            bus = new Bus();
            try {
                InputStream inputStreamOpen = context.getAssets().open(str);
                StringBuilder sb = new StringBuilder();
                ?? r1 = 0;
                BufferedReader bufferedReader2 = null;
                BufferedReader bufferedReader3 = null;
                r1 = 0;
                try {
                    try {
                        try {
                            BufferedReader bufferedReader4 = new BufferedReader(new InputStreamReader(inputStreamOpen));
                            boolean z = true;
                            while (true) {
                                try {
                                    line = bufferedReader4.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    if (startsWithKeyword(line) && !z) {
                                        processLine(sb);
                                        sb.delete(0, sb.length());
                                    }
                                    sb.append(line);
                                    z = false;
                                } catch (FileNotFoundException e) {
                                    e = e;
                                    bufferedReader2 = bufferedReader4;
                                    e.printStackTrace();
                                    r1 = bufferedReader2;
                                    bufferedReader = bufferedReader2;
                                    if (bufferedReader2 != null) {
                                        bufferedReader.close();
                                        r1 = bufferedReader;
                                    }
                                } catch (IOException e2) {
                                    e = e2;
                                    bufferedReader3 = bufferedReader4;
                                    e.printStackTrace();
                                    r1 = bufferedReader3;
                                    bufferedReader = bufferedReader3;
                                    if (bufferedReader3 != null) {
                                        bufferedReader.close();
                                        r1 = bufferedReader;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    r1 = bufferedReader4;
                                    if (r1 != 0) {
                                        try {
                                            r1.close();
                                        } catch (IOException e3) {
                                            e3.printStackTrace();
                                        }
                                    }
                                    throw th;
                                }
                            }
                            processLine(sb);
                            bufferedReader4.close();
                            r1 = line;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (FileNotFoundException e4) {
                        e = e4;
                    } catch (IOException e5) {
                        e = e5;
                    }
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            return true;
        }

        private static boolean startsWithKeyword(String str) {
            for (String str2 : KEYWORDS) {
                if (str.startsWith(str2)) {
                    return true;
                }
            }
            return false;
        }

        private void parseMessageDefinition(StringBuilder sb) {
            new TreeMap();
            sb.replace(0, 4, "");
            sb.trimToSize();
            String[] strArrSplit = sb.toString().split("\\s*SG_\\s+");
            String[] strArrSplit2 = strArrSplit[0].split("\\s+");
            Message message = new Message();
            message.setId("" + getCanIdFromString(strArrSplit2[0]));
            message.setName(strArrSplit2[1].replace(CertificateUtil.DELIMITER, ""));
            message.setLength(strArrSplit2[2]);
            for (int i = 1; i < strArrSplit.length; i++) {
                parseSignal(message, strArrSplit[i]);
            }
            if (message.getName().contains(ORPHANED_SIGNALS)) {
                return;
            }
            bus.getMessage().add(message);
        }

        private void processLine(StringBuilder sb) {
            if (Pattern.matches("BO_.?\\d+.*", sb)) {
                parseMessageDefinition(sb);
            }
        }

        public static int getCanIdFromString(String str) {
            return ((int) Long.valueOf(str).longValue()) & 536870911;
        }

        private Signal parseSignalLine(Message message, String str, SignalType signalType, String str2) {
            Signal signal = new Signal();
            signal.setSignalName(str);
            String[] strArrSplitString = splitString(str2);
            if (strArrSplitString != null) {
                signal.setStart_bit(Integer.parseInt(strArrSplitString[0]));
                int i = Integer.parseInt(strArrSplitString[1]);
                AppEventsConstants.EVENT_PARAM_VALUE_NO.equals(strArrSplitString[2]);
                if (i >= 1) {
                    signal.setLength(i);
                }
            }
            if (signalType == SignalType.MULTIPLEXOR) {
                return null;
            }
            Signal signal2 = new Signal();
            signal2.setSignalName(signal.getSignalName());
            signal2.setStart_bit(signal.getStart_bit());
            signal2.setLength(signal.getLength());
            if (signalType == SignalType.PLAIN) {
                message.getSignal().add(signal2);
            }
            return signal2;
        }

        protected static String[] splitString(String str) {
            ArrayList arrayList = new ArrayList(10);
            String str2 = "";
            boolean z = false;
            for (int i = 0; i < str.length(); i++) {
                if (!z && isDivider(str.charAt(i))) {
                    if (!"".equals(str2)) {
                        arrayList.add(str2);
                    }
                    str2 = "";
                } else if (!z && isSymbol(str.charAt(i))) {
                    if (str.charAt(i - 2) == '@') {
                        arrayList.add(str2);
                        str2 = "" + str.charAt(i);
                    } else {
                        str2 = str2 + str.charAt(i);
                    }
                } else if (isQuote(str.charAt(i))) {
                    str2 = str2 + str.charAt(i);
                    if (z) {
                        arrayList.add(str2);
                        str2 = "";
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    str2 = str2 + str.charAt(i);
                }
            }
            if (!"".equals(str2)) {
                arrayList.add(str2);
            }
            return (String[]) arrayList.toArray(new String[arrayList.size()]);
        }

        protected void parseSignal(Message message, String str) {
            String[] strArrSplit = str.split(CertificateUtil.DELIMITER);
            String strTrim = strArrSplit[0].trim();
            if (Pattern.compile("\\w+\\s+\\w+").matcher(strArrSplit[0]).find()) {
                if (strTrim.endsWith("M")) {
                    parseSignalLine(message, strTrim.substring(0, strTrim.length() - 2), SignalType.MULTIPLEXOR, strArrSplit[1]);
                    return;
                }
                String strTrim2 = strArrSplit[0].trim();
                for (int length = strTrim2.length() - 1; length > 0; length--) {
                    if (strTrim2.charAt(length) == 'm') {
                        strTrim2 = strTrim2.substring(length + 1);
                        break;
                    }
                }
                long j = Long.parseLong(strTrim2);
                Signal signalLine = parseSignalLine(message, strArrSplit[0].split(" ")[0], SignalType.MULTIPLEX, strArrSplit[1]);
                Set<Signal> hashSet = this.muxed.get(Long.valueOf(j));
                if (hashSet == null) {
                    hashSet = new HashSet<>();
                    this.muxed.put(Long.valueOf(j), hashSet);
                }
                hashSet.add(signalLine);
                return;
            }
            parseSignalLine(message, strTrim, SignalType.PLAIN, strArrSplit[1].trim());
        }

        public static Bus getBus() {
            return bus;
        }
    }

    static class DBCSignals {
        private List<CanMessage> canMessageList = new ArrayList();
        private Bus mBus;
        private Context mContext;

        DBCSignals() {
        }

        public void getSignals() {
            List<Message> message = this.mBus.getMessage();
            if (message.size() >= 0) {
                return;
            }
            Util.hexStringToByteArray(Long.toHexString(Long.parseLong(message.get(0).getId())));
            Byte.valueOf((byte) 0);
            throw null;
        }

        public void createSignals(byte[] bArr) {
            int i;
            int i2 = 0;
            while (i2 < bArr.length) {
                if (bArr.length > 3 && i2 < bArr.length - 2) {
                    byte b = bArr[i2];
                    byte b2 = bArr[i2 + 1];
                    byte b3 = bArr[i2 + 2];
                    i = i2 + 3;
                    byte b4 = bArr[i];
                    byte b5 = (byte) (b << 1);
                    Log.e("B1 : ", String.format("%8s", Integer.toBinaryString(b5 & 255)).replace(' ', '0'));
                    byte b6 = (byte) (b2 >> 4);
                    Log.e("dummy : ", String.format("%8s", Integer.toBinaryString(b6 & 255)).replace(' ', '0'));
                    int i3 = ((byte) (b5 | b6)) & 255;
                    Log.e("B1 : ", String.format("%8s", Integer.toBinaryString(i3)).replace(' ', '0'));
                    Log.e("B2 : ", String.format("%8s", Integer.toBinaryString(i3)).replace(' ', '0'));
                    byte b7 = (byte) (b3 >> 3);
                    Log.e("dummy : ", String.format("%8s", Integer.toBinaryString(b7 & 255)).replace(' ', '0'));
                    Log.e("B2 : ", String.format("%8s", Integer.toBinaryString(((byte) (b7 | ((byte) (b2 << 4)))) & 255)).replace(' ', '0'));
                    byte b8 = (byte) (b3 << 4);
                    Log.e("B3 : ", String.format("%8s", Integer.toBinaryString(b8 & 255)).replace(' ', '0'));
                    Log.e("B3 : ", String.format("%8s", Integer.toBinaryString(((byte) (b8 | b4)) & 255)).replace(' ', '0'));
                } else {
                    byte b9 = bArr[i2];
                    i = i2 + 1;
                    byte b10 = bArr[i];
                    byte b11 = (byte) (b9 << 1);
                    Log.e("B1 : ", String.format("%8s", Integer.toBinaryString(b11 & 255)).replace(' ', '0'));
                    byte b12 = (byte) (b10 << 5);
                    Log.e("dummy : ", String.format("%8s", Integer.toBinaryString(b12 & 255)).replace(' ', '0'));
                    Log.e("B1 : ", String.format("%8s", Integer.toBinaryString(((byte) (b11 | b12)) & 255)).replace(' ', '0'));
                    Log.e("B2 : ", String.format("%8s", Integer.toBinaryString(((byte) (b10 << 4)) & 255)).replace(' ', '0'));
                }
                i2 = i + 1;
            }
        }

        public byte[] getMessageDataStream(Message message) {
            byte[] bArr = new byte[(message.getSignal().size() * 2) + 2];
            byte[] bArrConvertIntToByte = Util.convertIntToByte(Integer.parseInt(message.getId()), 2);
            bArr[0] = bArrConvertIntToByte[0];
            bArr[1] = bArrConvertIntToByte[1];
            for (int i = 0; i < message.getSignal().size(); i++) {
                Signal signal = message.getSignal().get(i);
                int i2 = i * 2;
                bArr[i2 + 2] = Util.convertIntToByte(signal.getStart_bit(), 1)[0];
                bArr[i2 + 3] = Util.convertIntToByte(signal.getLength(), 1)[0];
            }
            return bArr;
        }
    }

    static class Bus {
        private List<Message> message = new ArrayList();

        Bus() {
        }

        public List<Message> getMessage() {
            return this.message;
        }

        public void setMessage(List<Message> list) {
            this.message = list;
        }
    }

    static class CanMessage {
        public byte[] signal;

        CanMessage() {
        }

        public byte[] getSignal() {
            return this.signal;
        }

        public void setSignal(byte[] bArr) {
            this.signal = bArr;
        }
    }

    static class Message {
        private String id;
        private String length;
        private String name;
        private List<Signal> signal = new ArrayList();

        Message() {
        }

        public List<Signal> getSignal() {
            return this.signal;
        }

        public void setSignal(List<Signal> list) {
            this.signal = list;
        }

        public String getId() {
            return this.id;
        }

        public void setId(String str) {
            this.id = str;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public String getLength() {
            return this.length;
        }

        public void setLength(String str) {
            this.length = str;
        }
    }

    static class Signal {
        private int length;
        private String signalName;
        private int start_bit;

        Signal() {
        }

        public int getStart_bit() {
            return this.start_bit;
        }

        public void setStart_bit(int i) {
            this.start_bit = i;
        }

        public int getLength() {
            return this.length;
        }

        public void setLength(int i) {
            this.length = i;
        }

        public String getSignalName() {
            return this.signalName;
        }

        public void setSignalName(String str) {
            this.signalName = str;
        }
    }

    static class Util {
        Util() {
        }

        public static String getMacIdInByteArray() {
            return createMacIdToByteArray();
        }

        private static String createMacIdToByteArray() {
            String string = "0000" + Long.toHexString(System.currentTimeMillis());
            if (string.length() % 2 == 1) {
                StringBuilder sb = new StringBuilder(string);
                sb.insert(string.length() - 1, '0');
                string = sb.toString();
            }
            Log.v("Util: ", string);
            return string;
        }

        public static String getRandomNumberHexString() {
            return createRandomNumberHexString();
        }

        private static String createRandomNumberHexString() {
            String str = currentDate() + System.currentTimeMillis();
            long j = Long.parseLong(str);
            Log.v("Util: ", "RandomLong: " + str);
            String string = "0001" + Long.toHexString(j);
            if (string.length() % 2 == 1) {
                StringBuilder sb = new StringBuilder(string);
                sb.insert(string.length() - 1, '0');
                string = sb.toString();
            }
            Log.v("Util: ", string);
            return string;
        }

        private static String currentDate() {
            return new SimpleDateFormat("ddMMyy").format(new Date());
        }

        public static byte[] hexStringToByteArray(String str) {
            int length = str.length();
            byte[] bArr = new byte[length / 2];
            for (int i = 0; i < length; i += 2) {
                bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
            }
            return bArr;
        }

        public static int[] hexToIntArray(String str) {
            int[] iArr = new int[8];
            int i = 0;
            int i2 = 0;
            int i3 = 2;
            while (i < str.length() / 2) {
                String strSubstring = str.substring(i2, i3);
                iArr[i] = Integer.parseInt(strSubstring, 16);
                Log.v("Util: ", "" + iArr[i] + " " + strSubstring);
                i++;
                i2 = i3;
                i3 += 2;
            }
            return iArr;
        }

        public static byte[] convertIntToByte(int i, int i2) {
            byte[] bArr = new byte[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                bArr[i3] = (byte) ((i >> (((i2 - i3) - 1) * 8)) & 255);
            }
            return bArr;
        }

        public static String convertByteToHexString(byte[] bArr) {
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : bArr) {
                stringBuffer.append(String.format("%02x", Byte.valueOf(b)));
            }
            return stringBuffer.toString();
        }

        public static int calculateCRC16(byte[] bArr) {
            int i = 65535;
            for (byte b : bArr) {
                int i2 = (((i << 8) | (i >>> 8)) & 65535) ^ (b & 255);
                int i3 = i2 ^ ((i2 & 255) >> 4);
                int i4 = i3 ^ ((i3 << 12) & 65535);
                i = i4 ^ (((i4 & 255) << 5) & 65535);
            }
            return i & 65535;
        }
    }

    public static final class VehicleOperations implements Interfaces.BLEAccessOperationsInterface {
        private static final int PACKET_SIZE_MAX = 20;
        private static VehicleOperations instance = new VehicleOperations();
        private BLE _authObject;
        private Bus _bus_runtimeData;
        private Interfaces.BLEOperationCallback _callback;
        private long _frequency_runtimeData;
        private Data_Buffer_Operator bdo_runtime;
        private Data_Buffer_Operator dbo_poling;
        TimerTask runtimetimerretry = null;
        public int runtimetrycount = 0;

        /* JADX INFO: Access modifiers changed from: private */
        public void runtimeretry2() {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.VehicleOperations.1
                @Override // java.lang.Runnable
                public void run() {
                    if (VehicleOperations.this.runtimetrycount < 6) {
                        VehicleOperations.this.registerRuntimeFrequency();
                        VehicleOperations.this.runtimetrycount++;
                        VehicleOperations.this.runtimeretry2();
                        return;
                    }
                    VehicleOperations.this.runtimetrycount = 0;
                }
            }, 200L);
        }

        private void runtimmeretry() {
            if (this.runtimetimerretry == null) {
                this.runtimetimerretry = new TimerTask() { // from class: com.hella.pmp3lib.BLE.VehicleOperations.2
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        if (VehicleOperations.this.runtimetrycount < 6) {
                            return;
                        }
                        VehicleOperations.this.runtimetrycount = 0;
                        VehicleOperations.this.runtimetimerretry.cancel();
                        VehicleOperations.this.runtimetimerretry = null;
                    }
                };
                new Timer().schedule(this.runtimetimerretry, 200L, 200L);
            }
        }

        private VehicleOperations() {
        }

        public static VehicleOperations getInstance() {
            return instance;
        }

        public void registerCallBack(Interfaces.BLEOperationCallback bLEOperationCallback) {
            this._callback = bLEOperationCallback;
            if (BLE.getOperationsAccess(this, 0)) {
                BLE.getOperationsAccess(this, 2);
                BLE.getOperationsAccess(this, 1);
                BLE.getOperationsAccess(this, 3);
                this._authObject.registerOperationObject(this);
            }
        }

        @Override // com.hella.pmp3lib.BLE.Interfaces.BLEAccessOperationsInterface
        public void readWriteResponse(boolean z, Object obj) {
            if (z && (obj instanceof BLE)) {
                this._authObject = (BLE) obj;
            }
        }

        public boolean triggerEvent(int i, String str) {
            Log.v("Operation: ", ">>> triggerEvent() eventID" + i + " info:" + str);
            if (!BLE.isConnected) {
                Log.w("Operation: ", "Disconnected so Triggered Event failed, returning...");
                return false;
            }
            if (BLE.isBusy) {
                Log.w("Operation: ", "BLE isBusy so Triggered Event failed, returning...");
                return false;
            }
            byte[] tripData30_request = Response.getTripData30_request();
            if (i != 201) {
                switch (i) {
                    case 101:
                        this._authObject.writeToBLEDevice(Response.getFindMe_request());
                        BLE.mBle.sendingdata = false;
                        return true;
                    case 102:
                        eventFollowMe(Integer.parseInt(str));
                        BLE.mBle.sendingdata = false;
                        return true;
                    case Interfaces.BLEOperationCallback.EVENT_ID_TRIP_DATA_30 /* 103 */:
                        tripData30_request[2] = 0;
                        tripData30_request[3] = 1;
                        byte[] bArrConvertIntToByte = Util.convertIntToByte(Integer.parseInt(str), 2);
                        tripData30_request[4] = bArrConvertIntToByte[0];
                        tripData30_request[5] = bArrConvertIntToByte[1];
                        this._authObject.writeToBLEDevice(tripData30_request);
                        BLE.mBle.sendingdata = false;
                        return true;
                    case 104:
                        tripData30_request[2] = 0;
                        tripData30_request[3] = 2;
                        this._authObject.writeToBLEDevice(tripData30_request);
                        BLE.mBle.sendingdata = false;
                        return true;
                    case 105:
                        tripData30_request[2] = 0;
                        tripData30_request[3] = 3;
                        this._authObject.writeToBLEDevice(tripData30_request);
                        BLE.mBle.sendingdata = false;
                        return true;
                    case Interfaces.BLEOperationCallback.EVENT_ID_TRIP_DATA_B4 /* 106 */:
                        tripData30_request[2] = 0;
                        tripData30_request[3] = 4;
                        this._authObject.writeToBLEDevice(tripData30_request);
                        BLE.mBle.sendingdata = false;
                        return true;
                    default:
                        switch (i) {
                            case 203:
                                this._authObject.writeToBLEDevice(Response.getFWVersion_request());
                                return true;
                            case 204:
                                this._authObject.writeToBLEDevice(Response.getHWVersion_request());
                                return true;
                            case Interfaces.BLEOperationCallback.EVENT_ID_VARIANT_ID /* 205 */:
                                this._authObject.writeToBLEDevice(Response.getVariant_request());
                                return true;
                            case Interfaces.BLEOperationCallback.EVENT_ID_SEAT_OPEN /* 206 */:
                                eventSeatOpen(Integer.parseInt(str));
                                return true;
                            default:
                                return false;
                        }
                }
            }
            if (this._authObject.mVehicleOperations != null) {
                this._authObject.mVehicleOperations.onResponse(201, BLE.ignitionState ? new byte[]{1} : new byte[]{0});
            }
            return true;
        }

        private void eventFollowMe(int i) {
            byte[] followMe_request = Response.getFollowMe_request();
            byte[] bArrConvertIntToByte = Util.convertIntToByte(i * 100, 2);
            followMe_request[2] = bArrConvertIntToByte[0];
            followMe_request[3] = bArrConvertIntToByte[1];
            this._authObject.writeToBLEDevice(followMe_request);
        }

        private void eventSeatOpen(int i) {
            byte[] seatOpen_request = Response.getSeatOpen_request();
            byte[] bArrConvertIntToByte = Util.convertIntToByte(i * 100, 2);
            seatOpen_request[2] = bArrConvertIntToByte[0];
            seatOpen_request[3] = bArrConvertIntToByte[1];
            this._authObject.writeToBLEDevice(seatOpen_request);
        }

        public boolean registerForRuntimeData(String str, long j, Context context) throws Throwable {
            BLE.mBle.cancel_periodic_timer();
            Log.v("Operation: ", ">>> RuntimeData request: " + j);
            this._frequency_runtimeData = j;
            new DBCReader().parseDCBFile(str, context);
            this._bus_runtimeData = DBCReader.getBus();
            this._authObject.writeToBLEDevice(new byte[]{0, 32, 1});
            return false;
        }

        void registerAcknowledgement(byte[] bArr) {
            Log.v("Operation: ", ">>> registerAcknowledgement()");
            byte b = bArr[2];
            boolean z = bArr[3] == 1;
            Log.v("Operation: ", ">>> Acknowledge- RTData registered: " + Util.convertByteToHexString(bArr));
            if (1 != b && 2 != b) {
                if (3 != b) {
                    Log.v("Operation: ", "0x03 != command");
                    if (this._callback != null) {
                        Log.v("Operation: ", "_callback != null");
                        this._callback.eventUpdate(Interfaces.BLEOperationCallback.EVENT_ID_RUNTIME_DATA, z, null);
                        BLE.ignitionState = z;
                        return;
                    }
                    return;
                }
                return;
            }
            Log.v("Operation: ", "0x01 == command || 0x02 == command");
            if (1 != b && this._bus_runtimeData.getMessage().size() > 0) {
                Log.v("Operation: ", "0x01 != command && _bus_runtimeData.getMessage().size() > 0");
                List<Message> message = this._bus_runtimeData.getMessage();
                message.remove(0);
                this._bus_runtimeData.setMessage(message);
            }
            if (this._bus_runtimeData.getMessage().size() > 0) {
                Log.v("Operation: ", "_bus_runtimeData.getMessage().size() > 0");
                registerNextRuntimeMessage();
            } else {
                Log.v("Operation: ", "else of (_bus_runtimeData.getMessage().size() > 0)");
                runtimeretry2();
                registerRuntimeFrequency();
            }
        }

        private void registerNextRuntimeMessage() {
            Log.v("Operation: ", ">>> registerNextRuntimeMessage()");
            if (this._bus_runtimeData.getMessage().size() > 0) {
                Log.v("Operation: ", "registerNextRuntimeMessage() _bus_runtimeData.getMessage().size() > 0");
                ArrayList<byte[]> arrayListSplitStreamToPackets = splitStreamToPackets(new DBCSignals().getMessageDataStream(this._bus_runtimeData.getMessage().get(0)));
                ArrayList<byte[]> arrayList = new ArrayList<>();
                for (byte[] bArr : arrayListSplitStreamToPackets) {
                    byte[] bArr2 = new byte[bArr.length + 2];
                    bArr2[0] = 0;
                    bArr2[1] = Ascii.DLE;
                    System.arraycopy(bArr, 0, bArr2, 2, bArr.length);
                    Log.v("Operation: ", ">>> RuntimeData msg: " + Util.convertByteToHexString(bArr2) + ", Left: " + this._bus_runtimeData.getMessage().size());
                    arrayList.add(bArr2);
                }
                writeToBLE_async(arrayList, 0);
                return;
            }
            Log.v("Operation: ", "registerNextRuntimeMessage() else");
            registerRuntimeFrequency();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void writeToBLE_async(final ArrayList<byte[]> arrayList, final int i) {
            Log.v("Operation: ", ">>> writeToBLE_async() sequence: " + i);
            if (i < arrayList.size()) {
                Log.v("Operation: ", "sequence < packets.size()");
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.VehicleOperations.3
                    @Override // java.lang.Runnable
                    public void run() {
                        VehicleOperations.this._authObject.writeToBLEDevice((byte[]) arrayList.get(i));
                        VehicleOperations.instance.writeToBLE_async(arrayList, i + 1);
                    }
                }, 200L);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void registerRuntimeFrequency() {
            Log.v("Operation: ", ">>> registerRuntimeFrequency()");
            byte[] bArrConvertIntToByte = Util.convertIntToByte((int) this._frequency_runtimeData, 2);
            byte[] bArrConvertIntToByte2 = Util.convertIntToByte(getCRCfromBus(this._bus_runtimeData), 2);
            byte[] bArr = {0, 2, bArrConvertIntToByte[0], bArrConvertIntToByte[1], bArrConvertIntToByte2[0], bArrConvertIntToByte2[1]};
            Log.v("Operation: ", ">>> RuntimeData registering: " + Util.convertByteToHexString(bArr));
            this._authObject.writeToBLEDevice(bArr);
        }

        private int getCRCfromBus(Bus bus) {
            Iterator<Message> it2 = bus.getMessage().iterator();
            int size = 0;
            while (it2.hasNext()) {
                size = size + 2 + (it2.next().getSignal().size() * 2);
            }
            byte[] bArr = new byte[size];
            int i = 0;
            for (Message message : bus.getMessage()) {
                byte[] bArrConvertIntToByte = Util.convertIntToByte(Integer.parseInt(message.getId()), 2);
                int i2 = i + 1;
                bArr[i] = bArrConvertIntToByte[0];
                i += 2;
                bArr[i2] = bArrConvertIntToByte[1];
                for (Signal signal : message.getSignal()) {
                    int i3 = i + 1;
                    bArr[i] = Util.convertIntToByte(signal.getStart_bit(), 1)[0];
                    i += 2;
                    bArr[i3] = Util.convertIntToByte(signal.getLength(), 1)[0];
                }
            }
            return Util.calculateCRC16(bArr);
        }

        private class Data_Buffer_Operator {
            ArrayList<Data_BufferReader> data_buffer;
            int data_length;
            long start_RTData = System.currentTimeMillis();

            Data_Buffer_Operator(int i) {
                this.data_length = i;
            }

            String addBuffer(Data_BufferReader data_BufferReader, boolean z) {
                if (this.data_buffer == null) {
                    this.data_buffer = new ArrayList<>();
                }
                this.data_buffer.add(data_BufferReader);
                String str = null;
                if (z) {
                    Log.v("Operation: ", ">>> BufferReader- time: " + (System.currentTimeMillis() - this.start_RTData));
                    String strConcat = "";
                    int i = 0;
                    while (true) {
                        if (i >= this.data_buffer.size()) {
                            str = strConcat;
                            break;
                        }
                        Data_BufferReader data_BufferReader2 = this.data_buffer.get(i);
                        int i2 = i + 1;
                        if (data_BufferReader2.sequenceNo == i2) {
                            strConcat = strConcat.concat(data_BufferReader2.data);
                            i = i2;
                        } else {
                            Log.w("Operation: ", ">># BufferReader- sequence mismatch: " + data_BufferReader2.sequenceNo + " with " + i + "1, " + data_BufferReader2.data);
                            break;
                        }
                    }
                    if (str != null && str.length() > this.data_length * 2) {
                        Log.v("Operation: ", ">>> BufferReader- length trimming to: " + this.data_length);
                        if (str.length() > 123) {
                            return str.substring(0, 124);
                        }
                        return str.substring(0, str.length());
                    }
                }
                return str;
            }
        }

        private class Data_BufferReader {
            String data;
            int sequenceNo;

            Data_BufferReader(String str, int i) {
                this.sequenceNo = i;
                this.data = str;
            }
        }

        void onResponse(int i, byte[] bArr) {
            Log.i("Operation: ", ">>> receivedResponse()");
            if (this._callback == null) {
                Log.w("Operation: ", "_callback == null so returning");
                return;
            }
            if (bArr == null) {
                Log.w("Operation: ", ">># Data not received");
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (byte b : bArr) {
                sb.append(String.format("%02x", Byte.valueOf(b)));
            }
            final String string = sb.toString();
            if (i == 1) {
                Log.v("Operation: ", "BufferReader- runtime received: " + string);
                processRuntimeData(string);
                return;
            }
            if (i == 155) {
                Log.v("Operation: ", "BufferReader- debug received: " + string);
                processDebugData(string);
                return;
            }
            if (i == 2) {
                Log.i("Operation: ", ">>> BufferReader- poling received: " + string);
                AsyncTask.execute(new Runnable() { // from class: com.hella.pmp3lib.BLE.VehicleOperations.4
                    @Override // java.lang.Runnable
                    public void run() {
                        boolean z = VehicleOperations.this.dbo_poling == null;
                        boolean zEquals = string.substring(0, 2).equals("00");
                        int i2 = Integer.parseInt(string.substring(2, 4), 16);
                        String str = string;
                        String strSubstring = str.substring(z ? 8 : 4, str.length());
                        if (z) {
                            VehicleOperations.this.dbo_poling = VehicleOperations.this.new Data_Buffer_Operator(Integer.parseInt(string.substring(4, 8), 16));
                        }
                        final String strAddBuffer = VehicleOperations.this.dbo_poling.addBuffer(VehicleOperations.this.new Data_BufferReader(strSubstring, i2), zEquals);
                        if (zEquals) {
                            VehicleOperations.this.dbo_poling = null;
                            Log.v("Operation: ", ">>> BufferReader - poling- Stream: " + strAddBuffer);
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.hella.pmp3lib.BLE.VehicleOperations.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    VehicleOperations.this._callback.paramUpdate(2, 0, strAddBuffer);
                                }
                            });
                        }
                    }
                });
                return;
            }
            if (i == 101) {
                this._callback.eventUpdate(i, true, null);
                return;
            }
            if (i == 102) {
                this._callback.eventUpdate(i, true, null);
                return;
            }
            if (i == 201) {
                this._callback.eventUpdate(i, bArr[0] == new byte[]{1}[0], null);
                return;
            }
            if (i == 203 || i == 204) {
                byte[] bArr2 = {bArr[2], bArr[3]};
                if (i == 203) {
                    System.out.println(130);
                    int i2 = (bArr[2] & 65535) << 8;
                    byte b2 = bArr[3];
                    int i3 = (b2 & 255) | i2;
                    int i4 = (b2 & 255) | i2;
                    System.out.println("firmware version second=" + String.valueOf(i3));
                    System.out.println("firmware version number=" + String.valueOf(i4));
                    if (i4 <= 308) {
                        BLE.mBle.OLD_FW_CKECK = true;
                    } else {
                        BLE.mBle.OLD_FW_CKECK = false;
                    }
                }
                this._callback.eventUpdate(i, true, Util.convertByteToHexString(bArr2));
                return;
            }
            if (i == 205) {
                String strConvertByteToHexString = Util.convertByteToHexString(new byte[]{bArr[2]});
                BLE.mBle.myvariatn = strConvertByteToHexString;
                this._callback.eventUpdate(i, true, strConvertByteToHexString);
                Log.d("Operation: ", "Variant Received: " + strConvertByteToHexString);
                if (strConvertByteToHexString.toUpperCase().equals("93") || strConvertByteToHexString.toUpperCase().equals("94") || strConvertByteToHexString.toUpperCase().equals("97") || strConvertByteToHexString.toUpperCase().equals("98") || strConvertByteToHexString.toUpperCase().equals("99") || strConvertByteToHexString.toUpperCase().equals("9A") || strConvertByteToHexString.toUpperCase().equals("A4") || strConvertByteToHexString.toUpperCase().equals("A0") || strConvertByteToHexString.toUpperCase().equals("A1") || strConvertByteToHexString.toUpperCase().equals("A2") || strConvertByteToHexString.toUpperCase().equals("A3") || strConvertByteToHexString.toUpperCase().equals("9F") || strConvertByteToHexString.toUpperCase().equals("9E") || strConvertByteToHexString.toUpperCase().equals("9D") || strConvertByteToHexString.toUpperCase().equals("41") || strConvertByteToHexString.toUpperCase().equals("40") || strConvertByteToHexString.toUpperCase().equals("25") || strConvertByteToHexString.toUpperCase().equals("26") || strConvertByteToHexString.toUpperCase().equals("AE") || strConvertByteToHexString.toUpperCase().equals("9C") || strConvertByteToHexString.toUpperCase().equals("AA") || strConvertByteToHexString.toUpperCase().equals("AB") || strConvertByteToHexString.toUpperCase().equals("AC") || strConvertByteToHexString.toUpperCase().equals("B2") || strConvertByteToHexString.toUpperCase().equals("B3") || strConvertByteToHexString.toUpperCase().equals("B4") || strConvertByteToHexString.toUpperCase().equals("B5") || strConvertByteToHexString.toUpperCase().equals("B6") || strConvertByteToHexString.toUpperCase().equals("B7") || strConvertByteToHexString.toUpperCase().equals("A9")) {
                    BLE.mBle.EVENT_ID_CHECK = true;
                } else {
                    BLE.mBle.EVENT_ID_CHECK = false;
                }
            }
        }

        private void processRuntimeData(final String str) {
            Log.v("Operation: ", ">>> processRuntimeData() data: " + str);
            AsyncTask.execute(new Runnable() { // from class: com.hella.pmp3lib.BLE.VehicleOperations.5
                @Override // java.lang.Runnable
                public void run() {
                    boolean z = VehicleOperations.this.bdo_runtime == null;
                    boolean zEquals = str.substring(0, 2).equals("00");
                    int i = Integer.parseInt(str.substring(2, 4), 16);
                    String str2 = str;
                    String strSubstring = str2.substring(z ? 8 : 4, str2.length());
                    if (z) {
                        VehicleOperations.this.bdo_runtime = VehicleOperations.this.new Data_Buffer_Operator(Integer.parseInt(str.substring(4, 8), 16));
                    }
                    final String strAddBuffer = VehicleOperations.this.bdo_runtime.addBuffer(VehicleOperations.this.new Data_BufferReader(strSubstring, i), zEquals);
                    if (zEquals) {
                        VehicleOperations.this.bdo_runtime = null;
                        if (strAddBuffer != null) {
                            Log.v("Operation: ", "BufferReader - runtime- Stream: " + strAddBuffer);
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.hella.pmp3lib.BLE.VehicleOperations.5.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    VehicleOperations.this._callback.paramUpdate(1, 0, strAddBuffer + "00000000000000000000000000000000");
                                }
                            });
                        }
                    }
                }
            });
        }

        private void processDebugData(final String str) {
            Log.v("Operation: ", ">>> processDebugData() data: " + str);
            AsyncTask.execute(new Runnable() { // from class: com.hella.pmp3lib.BLE.VehicleOperations.6
                @Override // java.lang.Runnable
                public void run() {
                    boolean z = VehicleOperations.this.bdo_runtime == null;
                    boolean zEquals = str.substring(0, 2).equals("00");
                    int i = Integer.parseInt(str.substring(2, 4), 16);
                    String str2 = str;
                    String strSubstring = str2.substring(z ? 8 : 4, str2.length());
                    if (z) {
                        VehicleOperations.this.bdo_runtime = VehicleOperations.this.new Data_Buffer_Operator(Integer.parseInt(str.substring(4, 8), 16));
                    }
                    final String strAddBuffer = VehicleOperations.this.bdo_runtime.addBuffer(VehicleOperations.this.new Data_BufferReader(strSubstring, i), zEquals);
                    if (zEquals) {
                        VehicleOperations.this.bdo_runtime = null;
                        if (strAddBuffer != null) {
                            Log.v("Operation: ", "BufferReader - runtime- Stream: " + strAddBuffer);
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.hella.pmp3lib.BLE.VehicleOperations.6.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    VehicleOperations.this._callback.paramUpdate(Interfaces.BLEOperationCallback.PARAM_DATA_TYPE_DEBUG, 0, strAddBuffer + "00000000000000000000000000000000");
                                }
                            });
                        }
                    }
                }
            });
        }

        private ArrayList<byte[]> splitStreamToPackets(byte[] bArr) {
            ArrayList<byte[]> arrayList = new ArrayList<>();
            int i = 0;
            int i2 = 0;
            while (i < bArr.length) {
                byte[] bArr2 = new byte[18];
                boolean z = i2 == 0;
                bArr2[0] = Util.convertIntToByte(((18 - ((z ? 2 : 0) + 2)) + i >= bArr.length ? 1 : 0) ^ 1, 1)[0];
                i2++;
                bArr2[1] = Util.convertIntToByte(i2, 1)[0];
                int i3 = 2;
                while (i3 < 18 && i < bArr.length) {
                    if (z && i3 == 2) {
                        byte[] bArrConvertIntToByte = Util.convertIntToByte(bArr.length, 2);
                        bArr2[2] = bArrConvertIntToByte[0];
                        bArr2[3] = bArrConvertIntToByte[1];
                        i3++;
                    } else {
                        bArr2[i3] = bArr[i];
                        i++;
                    }
                    i3++;
                }
                arrayList.add(bArr2);
            }
            return arrayList;
        }
    }

    public static byte[] addAllBytes(byte[] bArr, byte[] bArr2) {
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + bArr2.length);
        System.arraycopy(bArr2, 0, bArrCopyOf, bArr.length, bArr2.length);
        return bArrCopyOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] getNumberAndNameByte(String str, Context context) {
        String str2 = ";";
        if (str != null && !str.isEmpty()) {
            String name = getName(context, str);
            str2 = (name != null && !name.isEmpty()) ? str + ";" + name + " " : str + ";unknown ";
        }
        System.out.println("final str is = " + str2);
        byte[] bytes = str2.getBytes();
        int length = bytes.length;
        byte[] bArr = new byte[length + 1];
        for (int i = 0; i < bytes.length; i++) {
            bArr[i] = bytes[i];
        }
        bArr[length] = Ascii.CR;
        return bArr;
    }

    private static String getName(Context context, String str) {
        Cursor cursorQuery = context.getContentResolver().query(Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(str)), new String[]{"display_name"}, null, null, null);
        String string = "";
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                string = cursorQuery.getString(0);
            }
            cursorQuery.close();
        }
        return string;
    }

    private void myperiodictimernew(Context context) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.hella.pmp3lib.BLE.29
            @Override // java.lang.Runnable
            public void run() {
                System.out.println("100ms finished now sending data for nav");
                BLE.this.cancel_periodic_timer();
                if (BLE.this.issendallowed) {
                    BLE ble = BLE.this;
                    ble.writeToBLEDevice(ble.myjoinedarray);
                }
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] convert_str_byte(String str) {
        System.out.println("notification str is = " + str);
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        byte[] bArr = new byte[length + 1];
        for (int i = 0; i < bytes.length; i++) {
            bArr[i] = bytes[i];
        }
        bArr[length] = Ascii.CR;
        return bArr;
    }

    public boolean isCallActive(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        String.valueOf(audioManager.getMode());
        System.out.println("current mode of audio manager");
        return audioManager.getMode() == 2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.hella.pmp3lib.BLE$30] */
    public void short_timer2(String str) {
        Looper.prepare();
        this.mynewtimercheck = new CountDownTimer(150L, 1L) { // from class: com.hella.pmp3lib.BLE.30
            @Override // android.os.CountDownTimer
            public void onTick(long j) {
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (BLE.this.runshorttimer) {
                    System.out.println("inside shorttimer true");
                    if (BLE.this.periodictimer != null) {
                        BLE.this.periodictimer.cancel();
                        BLE.this.periodictimer = null;
                    }
                    if (BLE.this.skipnavcount != 0) {
                        BLE.this.skipnavcount--;
                    }
                    if (BLE.this.issendallowed && BLE.this.skipnavcount == 0) {
                        if (BLE.isConnected && BLE.ignitionState && !BLE.isBusy) {
                            if (BLE.this.navdatastate == 0) {
                                BLE ble = BLE.this;
                                ble.writeToBLEDevice(ble.mynavdataarray1);
                                BLE.this.navdatastate = 1;
                            } else if (BLE.this.navdatastate == 1) {
                                BLE ble2 = BLE.this;
                                ble2.writeToBLEDevice(ble2.mynavdataarray2);
                                BLE.this.navdatastate = 2;
                            }
                        } else {
                            Log.w("Call: ", "Not sending nav  status.");
                        }
                    }
                    BLE.this.cancel_short_timer();
                    BLE.this.runshorttimer = false;
                    return;
                }
                BLE.this.cancel_short_timer();
            }
        }.start();
    }
}
