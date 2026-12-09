package com.here.services.positioning.auth.internal;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface IAuthClient extends IInterface {
    public static final String DESCRIPTOR = "com.here.services.positioning.auth.internal.IAuthClient";

    public static class Default implements IAuthClient {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.here.services.positioning.auth.internal.IAuthClient
        public int setAuthData(Bundle bundle) throws RemoteException {
            return 0;
        }

        @Override // com.here.services.positioning.auth.internal.IAuthClient
        public int subscribe(AuthListener authListener) throws RemoteException {
            return 0;
        }

        @Override // com.here.services.positioning.auth.internal.IAuthClient
        public int unsubscribe() throws RemoteException {
            return 0;
        }
    }

    int setAuthData(Bundle bundle) throws RemoteException;

    int subscribe(AuthListener authListener) throws RemoteException;

    int unsubscribe() throws RemoteException;

    public static abstract class Stub extends Binder implements IAuthClient {
        static final int TRANSACTION_setAuthData = 1;
        static final int TRANSACTION_subscribe = 2;
        static final int TRANSACTION_unsubscribe = 3;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IAuthClient.DESCRIPTOR);
        }

        public static IAuthClient asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IAuthClient.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IAuthClient)) {
                return (IAuthClient) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IAuthClient.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IAuthClient.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                int authData = setAuthData((Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(authData);
            } else if (i == 2) {
                int iSubscribe = subscribe(AuthListener.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(iSubscribe);
            } else if (i == 3) {
                int iUnsubscribe = unsubscribe();
                parcel2.writeNoException();
                parcel2.writeInt(iUnsubscribe);
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        private static class Proxy implements IAuthClient {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAuthClient.DESCRIPTOR;
            }

            @Override // com.here.services.positioning.auth.internal.IAuthClient
            public int setAuthData(Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAuthClient.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.positioning.auth.internal.IAuthClient
            public int subscribe(AuthListener authListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAuthClient.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(authListener);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.positioning.auth.internal.IAuthClient
            public int unsubscribe() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IAuthClient.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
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
