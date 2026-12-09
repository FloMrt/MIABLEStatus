package com.here.services.positioning.analytics.internal;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface IUsageTrackingClient extends IInterface {
    public static final String DESCRIPTOR = "com.here.services.positioning.analytics.internal.IUsageTrackingClient";

    public static class Default implements IUsageTrackingClient {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.here.services.positioning.analytics.internal.IUsageTrackingClient
        public Bundle getSupportedTrackers() throws RemoteException {
            return null;
        }

        @Override // com.here.services.positioning.analytics.internal.IUsageTrackingClient
        public int subscribe(UsageTrackingListener usageTrackingListener, Bundle bundle) throws RemoteException {
            return 0;
        }

        @Override // com.here.services.positioning.analytics.internal.IUsageTrackingClient
        public int unsubscribe() throws RemoteException {
            return 0;
        }
    }

    Bundle getSupportedTrackers() throws RemoteException;

    int subscribe(UsageTrackingListener usageTrackingListener, Bundle bundle) throws RemoteException;

    int unsubscribe() throws RemoteException;

    public static abstract class Stub extends Binder implements IUsageTrackingClient {
        static final int TRANSACTION_getSupportedTrackers = 1;
        static final int TRANSACTION_subscribe = 2;
        static final int TRANSACTION_unsubscribe = 3;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IUsageTrackingClient.DESCRIPTOR);
        }

        public static IUsageTrackingClient asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IUsageTrackingClient.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IUsageTrackingClient)) {
                return (IUsageTrackingClient) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IUsageTrackingClient.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IUsageTrackingClient.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                Bundle supportedTrackers = getSupportedTrackers();
                parcel2.writeNoException();
                _Parcel.writeTypedObject(parcel2, supportedTrackers, 1);
            } else if (i == 2) {
                int iSubscribe = subscribe(UsageTrackingListener.Stub.asInterface(parcel.readStrongBinder()), (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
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

        private static class Proxy implements IUsageTrackingClient {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IUsageTrackingClient.DESCRIPTOR;
            }

            @Override // com.here.services.positioning.analytics.internal.IUsageTrackingClient
            public Bundle getSupportedTrackers() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUsageTrackingClient.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Bundle) _Parcel.readTypedObject(parcelObtain2, Bundle.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.positioning.analytics.internal.IUsageTrackingClient
            public int subscribe(UsageTrackingListener usageTrackingListener, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUsageTrackingClient.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(usageTrackingListener);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.positioning.analytics.internal.IUsageTrackingClient
            public int unsubscribe() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUsageTrackingClient.DESCRIPTOR);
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
