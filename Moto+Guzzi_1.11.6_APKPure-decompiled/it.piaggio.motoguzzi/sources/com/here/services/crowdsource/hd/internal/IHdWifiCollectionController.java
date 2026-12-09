package com.here.services.crowdsource.hd.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface IHdWifiCollectionController extends IInterface {
    public static final String DESCRIPTOR = "com.here.services.crowdsource.hd.internal.IHdWifiCollectionController";

    public static class Default implements IHdWifiCollectionController {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.here.services.crowdsource.hd.internal.IHdWifiCollectionController
        public boolean registerActivityEvents(IHdWifiCollectionActivityListener iHdWifiCollectionActivityListener) throws RemoteException {
            return false;
        }

        @Override // com.here.services.crowdsource.hd.internal.IHdWifiCollectionController
        public boolean sendEvent(String str) throws RemoteException {
            return false;
        }

        @Override // com.here.services.crowdsource.hd.internal.IHdWifiCollectionController
        public boolean setWifiIntervals(int i, int i2) throws RemoteException {
            return false;
        }

        @Override // com.here.services.crowdsource.hd.internal.IHdWifiCollectionController
        public void unregisterActivityEvents(IHdWifiCollectionActivityListener iHdWifiCollectionActivityListener) throws RemoteException {
        }
    }

    boolean registerActivityEvents(IHdWifiCollectionActivityListener iHdWifiCollectionActivityListener) throws RemoteException;

    boolean sendEvent(String str) throws RemoteException;

    boolean setWifiIntervals(int i, int i2) throws RemoteException;

    void unregisterActivityEvents(IHdWifiCollectionActivityListener iHdWifiCollectionActivityListener) throws RemoteException;

    public static abstract class Stub extends Binder implements IHdWifiCollectionController {
        static final int TRANSACTION_registerActivityEvents = 3;
        static final int TRANSACTION_sendEvent = 1;
        static final int TRANSACTION_setWifiIntervals = 2;
        static final int TRANSACTION_unregisterActivityEvents = 4;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IHdWifiCollectionController.DESCRIPTOR);
        }

        public static IHdWifiCollectionController asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IHdWifiCollectionController.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IHdWifiCollectionController)) {
                return (IHdWifiCollectionController) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IHdWifiCollectionController.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IHdWifiCollectionController.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                boolean zSendEvent = sendEvent(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(zSendEvent ? 1 : 0);
            } else if (i == 2) {
                boolean wifiIntervals = setWifiIntervals(parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(wifiIntervals ? 1 : 0);
            } else if (i == 3) {
                boolean zRegisterActivityEvents = registerActivityEvents(IHdWifiCollectionActivityListener.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(zRegisterActivityEvents ? 1 : 0);
            } else if (i == 4) {
                unregisterActivityEvents(IHdWifiCollectionActivityListener.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        private static class Proxy implements IHdWifiCollectionController {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IHdWifiCollectionController.DESCRIPTOR;
            }

            @Override // com.here.services.crowdsource.hd.internal.IHdWifiCollectionController
            public boolean sendEvent(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHdWifiCollectionController.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.crowdsource.hd.internal.IHdWifiCollectionController
            public boolean setWifiIntervals(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHdWifiCollectionController.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.crowdsource.hd.internal.IHdWifiCollectionController
            public boolean registerActivityEvents(IHdWifiCollectionActivityListener iHdWifiCollectionActivityListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHdWifiCollectionController.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iHdWifiCollectionActivityListener);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.crowdsource.hd.internal.IHdWifiCollectionController
            public void unregisterActivityEvents(IHdWifiCollectionActivityListener iHdWifiCollectionActivityListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IHdWifiCollectionController.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iHdWifiCollectionActivityListener);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
