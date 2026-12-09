package com.here.services.positioning.upload.internal;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface IUploadClient extends IInterface {
    public static final String DESCRIPTOR = "com.here.services.positioning.upload.internal.IUploadClient";

    public static class Default implements IUploadClient {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.here.services.positioning.upload.internal.IUploadClient
        public void cancelUpload() throws RemoteException {
        }

        @Override // com.here.services.positioning.upload.internal.IUploadClient
        public int subscribe(UploadListener uploadListener) throws RemoteException {
            return 0;
        }

        @Override // com.here.services.positioning.upload.internal.IUploadClient
        public int unsubscribe() throws RemoteException {
            return 0;
        }

        @Override // com.here.services.positioning.upload.internal.IUploadClient
        public int upload(Bundle bundle) throws RemoteException {
            return 0;
        }
    }

    void cancelUpload() throws RemoteException;

    int subscribe(UploadListener uploadListener) throws RemoteException;

    int unsubscribe() throws RemoteException;

    int upload(Bundle bundle) throws RemoteException;

    public static abstract class Stub extends Binder implements IUploadClient {
        static final int TRANSACTION_cancelUpload = 2;
        static final int TRANSACTION_subscribe = 3;
        static final int TRANSACTION_unsubscribe = 4;
        static final int TRANSACTION_upload = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IUploadClient.DESCRIPTOR);
        }

        public static IUploadClient asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IUploadClient.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IUploadClient)) {
                return (IUploadClient) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IUploadClient.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IUploadClient.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                int iUpload = upload((Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(iUpload);
            } else if (i == 2) {
                cancelUpload();
                parcel2.writeNoException();
            } else if (i == 3) {
                int iSubscribe = subscribe(UploadListener.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(iSubscribe);
            } else if (i == 4) {
                int iUnsubscribe = unsubscribe();
                parcel2.writeNoException();
                parcel2.writeInt(iUnsubscribe);
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        private static class Proxy implements IUploadClient {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IUploadClient.DESCRIPTOR;
            }

            @Override // com.here.services.positioning.upload.internal.IUploadClient
            public int upload(Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUploadClient.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.positioning.upload.internal.IUploadClient
            public void cancelUpload() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUploadClient.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.positioning.upload.internal.IUploadClient
            public int subscribe(UploadListener uploadListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUploadClient.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(uploadListener);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.positioning.upload.internal.IUploadClient
            public int unsubscribe() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUploadClient.DESCRIPTOR);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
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
