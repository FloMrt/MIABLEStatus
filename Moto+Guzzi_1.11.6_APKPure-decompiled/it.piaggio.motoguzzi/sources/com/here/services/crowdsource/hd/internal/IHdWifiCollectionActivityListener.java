package com.here.services.crowdsource.hd.internal;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface IHdWifiCollectionActivityListener extends IInterface {
    public static final String DESCRIPTOR = "com.here.services.crowdsource.hd.internal.IHdWifiCollectionActivityListener";

    public static class Default implements IHdWifiCollectionActivityListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.here.services.crowdsource.hd.internal.IHdWifiCollectionActivityListener
        public void onActivityEvent(Bundle bundle) throws RemoteException {
        }
    }

    void onActivityEvent(Bundle bundle) throws RemoteException;

    public static abstract class Stub extends Binder implements IHdWifiCollectionActivityListener {
        static final int TRANSACTION_onActivityEvent = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IHdWifiCollectionActivityListener.DESCRIPTOR);
        }

        public static IHdWifiCollectionActivityListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IHdWifiCollectionActivityListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IHdWifiCollectionActivityListener)) {
                return (IHdWifiCollectionActivityListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IHdWifiCollectionActivityListener.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IHdWifiCollectionActivityListener.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                onActivityEvent((Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }

        private static class Proxy implements IHdWifiCollectionActivityListener {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IHdWifiCollectionActivityListener.DESCRIPTOR;
            }

            @Override // com.here.services.crowdsource.hd.internal.IHdWifiCollectionActivityListener
            public void onActivityEvent(Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHdWifiCollectionActivityListener.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }

    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t, int i) {
            if (t != null) {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
            } else {
                parcel.writeInt(0);
            }
        }
    }
}
