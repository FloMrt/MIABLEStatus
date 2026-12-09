package com.here.services.internal;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface ILocationServiceController extends IInterface {
    public static final String DESCRIPTOR = "com.here.services.internal.ILocationServiceController";

    public static class Default implements ILocationServiceController {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.here.services.internal.ILocationServiceController
        public boolean updateOptions(Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // com.here.services.internal.ILocationServiceController
        public boolean updateUserConsentState(boolean z) throws RemoteException {
            return false;
        }
    }

    boolean updateOptions(Bundle bundle) throws RemoteException;

    boolean updateUserConsentState(boolean z) throws RemoteException;

    public static abstract class Stub extends Binder implements ILocationServiceController {
        static final int TRANSACTION_updateOptions = 1;
        static final int TRANSACTION_updateUserConsentState = 2;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, ILocationServiceController.DESCRIPTOR);
        }

        public static ILocationServiceController asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ILocationServiceController.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ILocationServiceController)) {
                return (ILocationServiceController) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ILocationServiceController.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(ILocationServiceController.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                boolean zUpdateOptions = updateOptions((Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(zUpdateOptions ? 1 : 0);
            } else if (i == 2) {
                boolean zUpdateUserConsentState = updateUserConsentState(parcel.readInt() != 0);
                parcel2.writeNoException();
                parcel2.writeInt(zUpdateUserConsentState ? 1 : 0);
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        private static class Proxy implements ILocationServiceController {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ILocationServiceController.DESCRIPTOR;
            }

            @Override // com.here.services.internal.ILocationServiceController
            public boolean updateOptions(Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ILocationServiceController.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.internal.ILocationServiceController
            public boolean updateUserConsentState(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ILocationServiceController.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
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
