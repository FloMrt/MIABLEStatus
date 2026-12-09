package com.here.services.positioning.upload.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface UploadListener extends IInterface {
    public static final String DESCRIPTOR = "com.here.services.positioning.upload.internal.UploadListener";

    public static class Default implements UploadListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.here.services.positioning.upload.internal.UploadListener
        public void onUploadFailed() throws RemoteException {
        }

        @Override // com.here.services.positioning.upload.internal.UploadListener
        public void onUploaded() throws RemoteException {
        }
    }

    void onUploadFailed() throws RemoteException;

    void onUploaded() throws RemoteException;

    public static abstract class Stub extends Binder implements UploadListener {
        static final int TRANSACTION_onUploadFailed = 2;
        static final int TRANSACTION_onUploaded = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, UploadListener.DESCRIPTOR);
        }

        public static UploadListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(UploadListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof UploadListener)) {
                return (UploadListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(UploadListener.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(UploadListener.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                onUploaded();
            } else if (i == 2) {
                onUploadFailed();
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        private static class Proxy implements UploadListener {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return UploadListener.DESCRIPTOR;
            }

            @Override // com.here.services.positioning.upload.internal.UploadListener
            public void onUploaded() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(UploadListener.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.positioning.upload.internal.UploadListener
            public void onUploadFailed() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(UploadListener.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }
}
