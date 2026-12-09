package com.here.services.positioning.consent.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface IConsentClient extends IInterface {
    public static final String DESCRIPTOR = "com.here.services.positioning.consent.internal.IConsentClient";

    public static class Default implements IConsentClient {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.here.services.positioning.consent.internal.IConsentClient
        public void onConsentUpdated(int i) throws RemoteException {
        }
    }

    void onConsentUpdated(int i) throws RemoteException;

    public static abstract class Stub extends Binder implements IConsentClient {
        static final int TRANSACTION_onConsentUpdated = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IConsentClient.DESCRIPTOR);
        }

        public static IConsentClient asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IConsentClient.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IConsentClient)) {
                return (IConsentClient) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IConsentClient.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IConsentClient.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                onConsentUpdated(parcel.readInt());
                parcel2.writeNoException();
                return true;
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }

        private static class Proxy implements IConsentClient {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IConsentClient.DESCRIPTOR;
            }

            @Override // com.here.services.positioning.consent.internal.IConsentClient
            public void onConsentUpdated(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IConsentClient.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
