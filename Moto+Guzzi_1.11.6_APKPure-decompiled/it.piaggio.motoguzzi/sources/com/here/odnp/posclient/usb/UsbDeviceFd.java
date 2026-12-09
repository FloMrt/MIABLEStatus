package com.here.odnp.posclient.usb;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.os.Build;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.here.odnp.util.Log;
import com.here.posclient.PosClientLib;

/* JADX INFO: loaded from: classes4.dex */
public class UsbDeviceFd {
    private static final String ACTION_USB_PERMISSION = "com.here.odnp.posclient.usb.USB_PERMISSION";
    public static final String TAG = "UsbDeviceFd";
    private static final int UBLOX_NEO_M8U_ID = 424;
    private static final int UBLOX_VENDOR_ID = 5446;
    private static final int UBLOX_ZED_F9R_ID = 425;
    static UsbDeviceFd mUsbDeviceFd;
    private boolean mIsReceiverRegistered;
    private UsbDeviceConnection mUsbDeviceConnection;
    private int mFdUBloxDeviceConnection = -1;
    BroadcastReceiver usbReceiver = new BroadcastReceiver() { // from class: com.here.odnp.posclient.usb.UsbDeviceFd.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.v(UsbDeviceFd.TAG, "Received USB permission intent: " + intent.toString(), new Object[0]);
            if (UsbDeviceFd.ACTION_USB_PERMISSION.equals(intent.getAction())) {
                synchronized (this) {
                    UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra(DeviceRequestsHelper.DEVICE_INFO_DEVICE);
                    if (!intent.getBooleanExtra("permission", true)) {
                        Log.e(UsbDeviceFd.TAG, "User did not give permission to use uBlox F9 USB device", new Object[0]);
                        UsbDeviceFd.this.setFd(-1);
                    } else if (usbDevice != null) {
                        Log.v(UsbDeviceFd.TAG, "User gave permission to use uBlox F9 USB device", new Object[0]);
                        UsbDeviceFd.this.openConnection(context, usbDevice);
                    } else {
                        Log.e(UsbDeviceFd.TAG, "No device in permission result intent", new Object[0]);
                        UsbDeviceFd.this.setFd(-1);
                    }
                    PosClientLib.setUsbDeviceFd(UsbDeviceFd.this.getFd());
                }
            }
        }
    };

    public enum PermissionState {
        NO,
        YES,
        ASKING
    }

    public static synchronized UsbDeviceFd getInstance() {
        Log.v(TAG, "getInstance called", new Object[0]);
        if (mUsbDeviceFd == null) {
            mUsbDeviceFd = new UsbDeviceFd();
        }
        return mUsbDeviceFd;
    }

    public static synchronized void destroy(Context context) {
        Log.v(TAG, "destroy called", new Object[0]);
        UsbDeviceFd usbDeviceFd = mUsbDeviceFd;
        if (usbDeviceFd != null) {
            if (usbDeviceFd.mIsReceiverRegistered) {
                context.unregisterReceiver(usbDeviceFd.usbReceiver);
                mUsbDeviceFd.mIsReceiverRegistered = false;
            }
            UsbDeviceConnection usbDeviceConnection = mUsbDeviceFd.mUsbDeviceConnection;
            if (usbDeviceConnection != null) {
                usbDeviceConnection.close();
                mUsbDeviceFd.mUsbDeviceConnection = null;
            }
            mUsbDeviceFd = null;
        }
    }

    public PermissionState askPermissionIfConnected(Context context) {
        UsbManager usbManager = (UsbManager) context.getSystemService("usb");
        if (usbManager == null) {
            Log.e(TAG, "UsbManager is not available", new Object[0]);
            setFd(-1);
            return PermissionState.NO;
        }
        UsbDevice usbDevice = null;
        for (UsbDevice usbDevice2 : usbManager.getDeviceList().values()) {
            int vendorId = usbDevice2.getVendorId();
            int productId = usbDevice2.getProductId();
            Log.d(TAG, "Found USBDevice (vendor " + vendorId + ", product " + productId + ") at: " + usbDevice2.getDeviceName(), new Object[0]);
            if (vendorId == UBLOX_VENDOR_ID) {
                if (productId == 425) {
                    Log.v(TAG, "uBlox F9 device found", new Object[0]);
                } else if (productId == 424) {
                    Log.v(TAG, "uBlox NEO-M8U device found", new Object[0]);
                }
                usbDevice = usbDevice2;
            }
        }
        if (usbDevice == null) {
            Log.e(TAG, "uBlox USB device not found", new Object[0]);
            setFd(-1);
            return PermissionState.NO;
        }
        if (this.mIsReceiverRegistered) {
            Log.v(TAG, "usbReceiver was already registered. No need to register it again.", new Object[0]);
        } else {
            IntentFilter intentFilter = new IntentFilter(ACTION_USB_PERMISSION);
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this.usbReceiver, intentFilter, 2);
            } else {
                context.registerReceiver(this.usbReceiver, intentFilter);
            }
            this.mIsReceiverRegistered = true;
            Log.v(TAG, "usbReceiver was registered", new Object[0]);
        }
        if (usbManager.hasPermission(usbDevice)) {
            Log.v(TAG, "We already have USB permission", new Object[0]);
            if (openConnection(context, usbDevice)) {
                return PermissionState.YES;
            }
            return PermissionState.NO;
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, new Intent(ACTION_USB_PERMISSION).setPackage(context.getPackageName()), 167772160);
        Log.v(TAG, "Going to requestPermission", new Object[0]);
        usbManager.requestPermission(usbDevice, broadcast);
        return PermissionState.ASKING;
    }

    public boolean openConnection(Context context, UsbDevice usbDevice) {
        int fileDescriptor;
        UsbDeviceConnection usbDeviceConnectionOpenDevice = ((UsbManager) context.getSystemService("usb")).openDevice(usbDevice);
        this.mUsbDeviceConnection = usbDeviceConnectionOpenDevice;
        if (usbDeviceConnectionOpenDevice == null) {
            Log.w(TAG, "Opening USB device failed: " + usbDevice.getDeviceName(), new Object[0]);
            fileDescriptor = -1;
        } else {
            boolean z = false;
            for (int i = 0; i < usbDevice.getInterfaceCount(); i++) {
                UsbInterface usbInterface = usbDevice.getInterface(i);
                for (int i2 = 0; i2 < usbInterface.getEndpointCount(); i2++) {
                    UsbEndpoint endpoint = usbInterface.getEndpoint(i2);
                    int endpointNumber = endpoint.getEndpointNumber();
                    int direction = endpoint.getDirection();
                    int type = endpoint.getType();
                    int maxPacketSize = endpoint.getMaxPacketSize();
                    String string = getString(type);
                    StringBuilder sb = new StringBuilder("USBEndpoint: Endpoint #");
                    sb.append(endpointNumber);
                    sb.append(", Direction: ");
                    sb.append(direction == 128 ? "IN" : "OUT");
                    sb.append(", Type: ");
                    sb.append(string);
                    sb.append(", MaxPacketSize: ");
                    sb.append(maxPacketSize);
                    Log.d(TAG, sb.toString(), new Object[0]);
                    if (direction == 128 && type == 2) {
                        Log.d(TAG, "USBEndpoint: This is the BULK IN endpoint we need. Endpoint: " + endpointNumber, new Object[0]);
                        z = true;
                    }
                }
                if (z && this.mUsbDeviceConnection.claimInterface(usbInterface, true)) {
                    Log.v(TAG, "Claimed interface #" + i + ": " + usbInterface, new Object[0]);
                    break;
                }
            }
            fileDescriptor = this.mUsbDeviceConnection.getFileDescriptor();
            Log.v(TAG, "File descriptor from UsbManager is " + fileDescriptor, new Object[0]);
        }
        setFd(fileDescriptor);
        return fileDescriptor != -1;
    }

    private static String getString(int i) {
        if (i == 2) {
            return "BULK";
        }
        if (i == 3) {
            return "INTERRUPT";
        }
        if (i == 0) {
            return "CONTROL";
        }
        return "OTHER";
    }

    public void setFd(int i) {
        this.mFdUBloxDeviceConnection = i;
    }

    public int getFd() {
        return this.mFdUBloxDeviceConnection;
    }
}
