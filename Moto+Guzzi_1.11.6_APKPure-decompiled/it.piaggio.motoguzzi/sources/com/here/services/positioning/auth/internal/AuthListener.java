package com.here.services.positioning.auth.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface AuthListener extends IInterface {
    public static final String DESCRIPTOR = "com.here.services.positioning.auth.internal.AuthListener";

    public static class Default implements AuthListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.here.services.positioning.auth.internal.AuthListener
        public void onAuthDataRequested() throws RemoteException {
        }
    }

    void onAuthDataRequested() throws RemoteException;

    public static abstract class Stub extends Binder implements AuthListener {
        static final int TRANSACTION_onAuthDataRequested = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, AuthListener.DESCRIPTOR);
        }

        public static AuthListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(AuthListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof AuthListener)) {
                return (AuthListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(AuthListener.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(AuthListener.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                onAuthDataRequested();
                return true;
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }

        private static class Proxy implements AuthListener {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return AuthListener.DESCRIPTOR;
            }

            @Override // com.here.services.positioning.auth.internal.AuthListener
            public void onAuthDataRequested() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AuthListener.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }
}
