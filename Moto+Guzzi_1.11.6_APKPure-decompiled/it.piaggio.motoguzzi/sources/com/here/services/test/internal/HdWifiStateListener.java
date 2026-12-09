package com.here.services.test.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface HdWifiStateListener extends IInterface {
    public static final String DESCRIPTOR = "com.here.services.test.internal.HdWifiStateListener";

    public static class Default implements HdWifiStateListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.here.services.test.internal.HdWifiStateListener
        public void onStateUpdate(String str) throws RemoteException {
        }
    }

    void onStateUpdate(String str) throws RemoteException;

    public static abstract class Stub extends Binder implements HdWifiStateListener {
        static final int TRANSACTION_onStateUpdate = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, HdWifiStateListener.DESCRIPTOR);
        }

        public static HdWifiStateListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(HdWifiStateListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof HdWifiStateListener)) {
                return (HdWifiStateListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(HdWifiStateListener.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(HdWifiStateListener.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                onStateUpdate(parcel.readString());
                return true;
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }

        private static class Proxy implements HdWifiStateListener {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return HdWifiStateListener.DESCRIPTOR;
            }

            @Override // com.here.services.test.internal.HdWifiStateListener
            public void onStateUpdate(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(HdWifiStateListener.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }
}
