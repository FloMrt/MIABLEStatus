package com.here.services.location.internal;

import android.location.Location;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.here.posclient.sensors.GeneralActivityResult;

/* JADX INFO: loaded from: classes4.dex */
public interface IPositioningClient extends IInterface {
    public static final String DESCRIPTOR = "com.here.services.location.internal.IPositioningClient";

    public static class Default implements IPositioningClient {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.here.services.location.internal.IPositioningClient
        public int availableFeatures() throws RemoteException {
            return 0;
        }

        @Override // com.here.services.location.internal.IPositioningClient
        public void clearPositioningData() throws RemoteException {
        }

        @Override // com.here.services.location.internal.IPositioningClient
        public int enabledFeatures() throws RemoteException {
            return 0;
        }

        @Override // com.here.services.location.internal.IPositioningClient
        public Location getLastPosition() throws RemoteException {
            return null;
        }

        @Override // com.here.services.location.internal.IPositioningClient
        public boolean injectActivity(GeneralActivityResult generalActivityResult) throws RemoteException {
            return false;
        }

        @Override // com.here.services.location.internal.IPositioningClient
        public boolean injectLocation(Location location) throws RemoteException {
            return false;
        }

        @Override // com.here.services.location.internal.IPositioningClient
        public boolean requestSingleUpdate(Bundle bundle, PositionListener positionListener) throws RemoteException {
            return false;
        }

        @Override // com.here.services.location.internal.IPositioningClient
        public boolean startInjectionUpdates(PositionListener positionListener) throws RemoteException {
            return false;
        }

        @Override // com.here.services.location.internal.IPositioningClient
        public boolean startPositionUpdates(Bundle bundle, PositionListener positionListener) throws RemoteException {
            return false;
        }

        @Override // com.here.services.location.internal.IPositioningClient
        public void stopPositionUpdates(PositionListener positionListener) throws RemoteException {
        }

        @Override // com.here.services.location.internal.IPositioningClient
        public void toggleFeature(String str, boolean z) throws RemoteException {
        }
    }

    int availableFeatures() throws RemoteException;

    void clearPositioningData() throws RemoteException;

    int enabledFeatures() throws RemoteException;

    Location getLastPosition() throws RemoteException;

    boolean injectActivity(GeneralActivityResult generalActivityResult) throws RemoteException;

    boolean injectLocation(Location location) throws RemoteException;

    boolean requestSingleUpdate(Bundle bundle, PositionListener positionListener) throws RemoteException;

    boolean startInjectionUpdates(PositionListener positionListener) throws RemoteException;

    boolean startPositionUpdates(Bundle bundle, PositionListener positionListener) throws RemoteException;

    void stopPositionUpdates(PositionListener positionListener) throws RemoteException;

    void toggleFeature(String str, boolean z) throws RemoteException;

    public static abstract class Stub extends Binder implements IPositioningClient {
        static final int TRANSACTION_availableFeatures = 10;
        static final int TRANSACTION_clearPositioningData = 8;
        static final int TRANSACTION_enabledFeatures = 11;
        static final int TRANSACTION_getLastPosition = 7;
        static final int TRANSACTION_injectActivity = 5;
        static final int TRANSACTION_injectLocation = 4;
        static final int TRANSACTION_requestSingleUpdate = 1;
        static final int TRANSACTION_startInjectionUpdates = 3;
        static final int TRANSACTION_startPositionUpdates = 2;
        static final int TRANSACTION_stopPositionUpdates = 6;
        static final int TRANSACTION_toggleFeature = 9;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IPositioningClient.DESCRIPTOR);
        }

        public static IPositioningClient asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IPositioningClient.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IPositioningClient)) {
                return (IPositioningClient) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IPositioningClient.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IPositioningClient.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    boolean zRequestSingleUpdate = requestSingleUpdate((Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR), PositionListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zRequestSingleUpdate ? 1 : 0);
                    return true;
                case 2:
                    boolean zStartPositionUpdates = startPositionUpdates((Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR), PositionListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zStartPositionUpdates ? 1 : 0);
                    return true;
                case 3:
                    boolean zStartInjectionUpdates = startInjectionUpdates(PositionListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zStartInjectionUpdates ? 1 : 0);
                    return true;
                case 4:
                    boolean zInjectLocation = injectLocation((Location) _Parcel.readTypedObject(parcel, Location.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zInjectLocation ? 1 : 0);
                    return true;
                case 5:
                    boolean zInjectActivity = injectActivity((GeneralActivityResult) _Parcel.readTypedObject(parcel, GeneralActivityResult.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(zInjectActivity ? 1 : 0);
                    return true;
                case 6:
                    stopPositionUpdates(PositionListener.Stub.asInterface(parcel.readStrongBinder()));
                    return true;
                case 7:
                    Location lastPosition = getLastPosition();
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, lastPosition, 1);
                    return true;
                case 8:
                    clearPositioningData();
                    return true;
                case 9:
                    toggleFeature(parcel.readString(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 10:
                    int iAvailableFeatures = availableFeatures();
                    parcel2.writeNoException();
                    parcel2.writeInt(iAvailableFeatures);
                    return true;
                case 11:
                    int iEnabledFeatures = enabledFeatures();
                    parcel2.writeNoException();
                    parcel2.writeInt(iEnabledFeatures);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements IPositioningClient {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IPositioningClient.DESCRIPTOR;
            }

            @Override // com.here.services.location.internal.IPositioningClient
            public boolean requestSingleUpdate(Bundle bundle, PositionListener positionListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPositioningClient.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    parcelObtain.writeStrongInterface(positionListener);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.location.internal.IPositioningClient
            public boolean startPositionUpdates(Bundle bundle, PositionListener positionListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPositioningClient.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    parcelObtain.writeStrongInterface(positionListener);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.location.internal.IPositioningClient
            public boolean startInjectionUpdates(PositionListener positionListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPositioningClient.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(positionListener);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.location.internal.IPositioningClient
            public boolean injectLocation(Location location) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPositioningClient.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, location, 0);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.location.internal.IPositioningClient
            public boolean injectActivity(GeneralActivityResult generalActivityResult) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPositioningClient.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, generalActivityResult, 0);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.location.internal.IPositioningClient
            public void stopPositionUpdates(PositionListener positionListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPositioningClient.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(positionListener);
                    this.mRemote.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.location.internal.IPositioningClient
            public Location getLastPosition() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPositioningClient.DESCRIPTOR);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Location) _Parcel.readTypedObject(parcelObtain2, Location.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.location.internal.IPositioningClient
            public void clearPositioningData() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPositioningClient.DESCRIPTOR);
                    this.mRemote.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.location.internal.IPositioningClient
            public void toggleFeature(String str, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPositioningClient.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.location.internal.IPositioningClient
            public int availableFeatures() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPositioningClient.DESCRIPTOR);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.location.internal.IPositioningClient
            public int enabledFeatures() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPositioningClient.DESCRIPTOR);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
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
