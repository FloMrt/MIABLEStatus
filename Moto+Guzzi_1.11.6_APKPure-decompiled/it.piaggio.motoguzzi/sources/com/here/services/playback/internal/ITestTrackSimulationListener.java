package com.here.services.playback.internal;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface ITestTrackSimulationListener extends IInterface {
    public static final String DESCRIPTOR = "com.here.services.playback.internal.ITestTrackSimulationListener";

    public static class Default implements ITestTrackSimulationListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.here.services.playback.internal.ITestTrackSimulationListener
        public void onFinished(int i, Bundle bundle, boolean z) throws RemoteException {
        }

        @Override // com.here.services.playback.internal.ITestTrackSimulationListener
        public void onProgressUpdated(int i) throws RemoteException {
        }
    }

    void onFinished(int i, Bundle bundle, boolean z) throws RemoteException;

    void onProgressUpdated(int i) throws RemoteException;

    public static abstract class Stub extends Binder implements ITestTrackSimulationListener {
        static final int TRANSACTION_onFinished = 2;
        static final int TRANSACTION_onProgressUpdated = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, ITestTrackSimulationListener.DESCRIPTOR);
        }

        public static ITestTrackSimulationListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ITestTrackSimulationListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ITestTrackSimulationListener)) {
                return (ITestTrackSimulationListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ITestTrackSimulationListener.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(ITestTrackSimulationListener.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                onProgressUpdated(parcel.readInt());
            } else if (i == 2) {
                onFinished(parcel.readInt(), (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR), parcel.readInt() != 0);
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        private static class Proxy implements ITestTrackSimulationListener {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ITestTrackSimulationListener.DESCRIPTOR;
            }

            @Override // com.here.services.playback.internal.ITestTrackSimulationListener
            public void onProgressUpdated(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITestTrackSimulationListener.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.playback.internal.ITestTrackSimulationListener
            public void onFinished(int i, Bundle bundle, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITestTrackSimulationListener.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(2, parcelObtain, null, 1);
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
