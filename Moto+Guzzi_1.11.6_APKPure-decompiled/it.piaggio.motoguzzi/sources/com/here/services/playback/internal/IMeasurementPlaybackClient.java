package com.here.services.playback.internal;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface IMeasurementPlaybackClient extends IInterface {
    public static final String DESCRIPTOR = "com.here.services.playback.internal.IMeasurementPlaybackClient";

    public static class Default implements IMeasurementPlaybackClient {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.here.services.playback.internal.IMeasurementPlaybackClient
        public boolean startNetworkMeasurementPlayback(Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // com.here.services.playback.internal.IMeasurementPlaybackClient
        public boolean startSimulation(ITestTrackSimulationListener iTestTrackSimulationListener, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // com.here.services.playback.internal.IMeasurementPlaybackClient
        public void stopNetworkMeasurementPlayback() throws RemoteException {
        }

        @Override // com.here.services.playback.internal.IMeasurementPlaybackClient
        public void stopSimulation() throws RemoteException {
        }

        @Override // com.here.services.playback.internal.IMeasurementPlaybackClient
        public void unBind() throws RemoteException {
        }
    }

    boolean startNetworkMeasurementPlayback(Bundle bundle) throws RemoteException;

    boolean startSimulation(ITestTrackSimulationListener iTestTrackSimulationListener, Bundle bundle) throws RemoteException;

    void stopNetworkMeasurementPlayback() throws RemoteException;

    void stopSimulation() throws RemoteException;

    void unBind() throws RemoteException;

    public static abstract class Stub extends Binder implements IMeasurementPlaybackClient {
        static final int TRANSACTION_startNetworkMeasurementPlayback = 3;
        static final int TRANSACTION_startSimulation = 1;
        static final int TRANSACTION_stopNetworkMeasurementPlayback = 4;
        static final int TRANSACTION_stopSimulation = 2;
        static final int TRANSACTION_unBind = 5;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IMeasurementPlaybackClient.DESCRIPTOR);
        }

        public static IMeasurementPlaybackClient asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IMeasurementPlaybackClient.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IMeasurementPlaybackClient)) {
                return (IMeasurementPlaybackClient) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IMeasurementPlaybackClient.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IMeasurementPlaybackClient.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                boolean zStartSimulation = startSimulation(ITestTrackSimulationListener.Stub.asInterface(parcel.readStrongBinder()), (Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(zStartSimulation ? 1 : 0);
            } else if (i == 2) {
                stopSimulation();
            } else if (i == 3) {
                boolean zStartNetworkMeasurementPlayback = startNetworkMeasurementPlayback((Bundle) _Parcel.readTypedObject(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                parcel2.writeInt(zStartNetworkMeasurementPlayback ? 1 : 0);
            } else if (i == 4) {
                stopNetworkMeasurementPlayback();
            } else if (i == 5) {
                unBind();
                parcel2.writeNoException();
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        private static class Proxy implements IMeasurementPlaybackClient {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMeasurementPlaybackClient.DESCRIPTOR;
            }

            @Override // com.here.services.playback.internal.IMeasurementPlaybackClient
            public boolean startSimulation(ITestTrackSimulationListener iTestTrackSimulationListener, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMeasurementPlaybackClient.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iTestTrackSimulationListener);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.playback.internal.IMeasurementPlaybackClient
            public void stopSimulation() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMeasurementPlaybackClient.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.playback.internal.IMeasurementPlaybackClient
            public boolean startNetworkMeasurementPlayback(Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMeasurementPlaybackClient.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, bundle, 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.playback.internal.IMeasurementPlaybackClient
            public void stopNetworkMeasurementPlayback() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMeasurementPlaybackClient.DESCRIPTOR);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.here.services.playback.internal.IMeasurementPlaybackClient
            public void unBind() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMeasurementPlaybackClient.DESCRIPTOR);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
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
