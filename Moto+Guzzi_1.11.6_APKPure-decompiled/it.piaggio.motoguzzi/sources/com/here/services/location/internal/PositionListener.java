package com.here.services.location.internal;

import android.location.Location;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.here.posclient.UpdateOptions;
import com.here.services.common.PositioningError;

/* JADX INFO: loaded from: classes4.dex */
public interface PositionListener extends IInterface {
    public static final String DESCRIPTOR = "com.here.services.location.internal.PositionListener";

    public static class Default implements PositionListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.here.services.location.internal.PositionListener
        public void onOptionsChanged(UpdateOptions updateOptions, UpdateOptions updateOptions2) throws RemoteException {
        }

        @Override // com.here.services.location.internal.PositionListener
        public void onPositionInfoChanged(PositioningError positioningError) throws RemoteException {
        }

        @Override // com.here.services.location.internal.PositionListener
        public void onPositionResolvingFailed(PositioningError positioningError) throws RemoteException {
        }

        @Override // com.here.services.location.internal.PositionListener
        public void onPositionUpdate(Location location) throws RemoteException {
        }
    }

    void onOptionsChanged(UpdateOptions updateOptions, UpdateOptions updateOptions2) throws RemoteException;

    void onPositionInfoChanged(PositioningError positioningError) throws RemoteException;

    void onPositionResolvingFailed(PositioningError positioningError) throws RemoteException;

    void onPositionUpdate(Location location) throws RemoteException;

    public static abstract class Stub extends Binder implements PositionListener {
        static final int TRANSACTION_onOptionsChanged = 4;
        static final int TRANSACTION_onPositionInfoChanged = 1;
        static final int TRANSACTION_onPositionResolvingFailed = 3;
        static final int TRANSACTION_onPositionUpdate = 2;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, PositionListener.DESCRIPTOR);
        }

        public static PositionListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(PositionListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof PositionListener)) {
                return (PositionListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(PositionListener.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(PositionListener.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                onPositionInfoChanged((PositioningError) _Parcel.readTypedObject(parcel, PositioningError.CREATOR));
            } else if (i == 2) {
                onPositionUpdate((Location) _Parcel.readTypedObject(parcel, Location.CREATOR));
            } else if (i == 3) {
                onPositionResolvingFailed((PositioningError) _Parcel.readTypedObject(parcel, PositioningError.CREATOR));
            } else if (i == 4) {
                onOptionsChanged((UpdateOptions) _Parcel.readTypedObject(parcel, UpdateOptions.CREATOR), (UpdateOptions) _Parcel.readTypedObject(parcel, UpdateOptions.CREATOR));
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        private static class Proxy implements PositionListener {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return PositionListener.DESCRIPTOR;
            }

            @Override // com.here.services.location.internal.PositionListener
            public void onPositionInfoChanged(PositioningError positioningError) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(PositionListener.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, positioningError, 0);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.location.internal.PositionListener
            public void onPositionUpdate(Location location) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(PositionListener.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, location, 0);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.location.internal.PositionListener
            public void onPositionResolvingFailed(PositioningError positioningError) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(PositionListener.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, positioningError, 0);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.location.internal.PositionListener
            public void onOptionsChanged(UpdateOptions updateOptions, UpdateOptions updateOptions2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(PositionListener.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, updateOptions, 0);
                    _Parcel.writeTypedObject(parcelObtain, updateOptions2, 0);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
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
