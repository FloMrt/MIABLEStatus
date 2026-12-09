package com.here.services.test.fingerprint;

import android.content.Context;
import com.here.odnp.util.Log;
import com.here.posclient.Status;
import com.here.services.HereLocationApiClient;
import com.here.services.internal.ServiceController;
import com.here.services.test.internal.ILocationTest;
import com.here.services.test.internal.LocationTestServicesController;

/* JADX INFO: loaded from: classes4.dex */
public class FingerprintCollectionTestProvider implements FingerprintCollectionTestApi {
    private static final String TAG = "services.test.fingerprint.FingerprintCollectionTestProvider";
    final ServiceController.Provider<LocationTestServicesController> mProvider;

    public FingerprintCollectionTestProvider(Context context, ServiceController.Provider<LocationTestServicesController> provider) {
        this.mProvider = provider;
    }

    @Override // com.here.services.test.fingerprint.FingerprintCollectionTestApi
    public void setUsername(HereLocationApiClient hereLocationApiClient, String str) {
        ILocationTest positioningTest = getPositioningTest(hereLocationApiClient);
        if (positioningTest == null) {
            Log.e(TAG, "setUsername: positioningTest is null", new Object[0]);
        } else {
            positioningTest.setUsername(str);
        }
    }

    @Override // com.here.services.test.fingerprint.FingerprintCollectionTestApi
    public Status getCollectionStats(HereLocationApiClient hereLocationApiClient, FingerprintCollectionTestApi.StatsListener statsListener) {
        ILocationTest positioningTest = getPositioningTest(hereLocationApiClient);
        if (positioningTest == null) {
            Log.e(TAG, "getCollectionStats: positioningTest is null", new Object[0]);
            return Status.GeneralError;
        }
        return positioningTest.getCollectionStats(statsListener);
    }

    @Override // com.here.services.test.fingerprint.FingerprintCollectionTestApi
    public boolean getCollectionStatus(HereLocationApiClient hereLocationApiClient) {
        ILocationTest positioningTest = getPositioningTest(hereLocationApiClient);
        if (positioningTest == null) {
            Log.e(TAG, "getCollectionStatus: positioningTest is null", new Object[0]);
            return false;
        }
        return positioningTest.getCollectionStatus();
    }

    @Override // com.here.services.test.fingerprint.FingerprintCollectionTestApi
    public void sendFingerprints(HereLocationApiClient hereLocationApiClient) {
        ILocationTest positioningTest = getPositioningTest(hereLocationApiClient);
        if (positioningTest == null) {
            Log.e(TAG, "sendFingerprints: positioningTest is null", new Object[0]);
        } else {
            positioningTest.sendFingerprints();
        }
    }

    @Override // com.here.services.test.fingerprint.FingerprintCollectionTestApi
    public void dumpFingerprints(HereLocationApiClient hereLocationApiClient) {
        ILocationTest positioningTest = getPositioningTest(hereLocationApiClient);
        if (positioningTest == null) {
            Log.e(TAG, "dumpFingerprints: positioningTest is null", new Object[0]);
        } else {
            positioningTest.dumpFingerprints();
        }
    }

    @Override // com.here.services.test.fingerprint.FingerprintCollectionTestApi
    public boolean getActiveCollection(HereLocationApiClient hereLocationApiClient) {
        ILocationTest positioningTest = getPositioningTest(hereLocationApiClient);
        if (positioningTest == null) {
            Log.e(TAG, "getActiveCollection: positioningTest is null", new Object[0]);
            return false;
        }
        return positioningTest.getActiveCollection();
    }

    @Override // com.here.services.test.fingerprint.FingerprintCollectionTestApi
    public boolean setActiveCollection(HereLocationApiClient hereLocationApiClient, boolean z) {
        ILocationTest positioningTest = getPositioningTest(hereLocationApiClient);
        if (positioningTest == null) {
            Log.e(TAG, "setActiveCollection: positioningTest is null", new Object[0]);
            return false;
        }
        return positioningTest.setActiveCollection(z);
    }

    @Override // com.here.services.test.fingerprint.FingerprintCollectionTestApi
    public boolean getAutoUpload(HereLocationApiClient hereLocationApiClient) {
        ILocationTest positioningTest = getPositioningTest(hereLocationApiClient);
        if (positioningTest == null) {
            Log.e(TAG, "getAutoUpload: positioningTest is null", new Object[0]);
            return false;
        }
        return positioningTest.getAutoUpload();
    }

    @Override // com.here.services.test.fingerprint.FingerprintCollectionTestApi
    public boolean setAutoUpload(HereLocationApiClient hereLocationApiClient, boolean z) {
        ILocationTest positioningTest = getPositioningTest(hereLocationApiClient);
        if (positioningTest == null) {
            Log.e(TAG, "setAutoUpload: positioningTest is null", new Object[0]);
            return false;
        }
        return positioningTest.setAutoUpload(z);
    }

    @Override // com.here.services.test.fingerprint.FingerprintCollectionTestApi
    public long getGnssFingerprintCount(HereLocationApiClient hereLocationApiClient) {
        ILocationTest positioningTest = getPositioningTest(hereLocationApiClient);
        if (positioningTest == null) {
            Log.e(TAG, "getGnssFingerprintCount: positioningTest is null", new Object[0]);
            return 0L;
        }
        return positioningTest.getGnssFingerprintCount();
    }

    @Override // com.here.services.test.fingerprint.FingerprintCollectionTestApi
    public long getNonGnssFingerprintCount(HereLocationApiClient hereLocationApiClient) {
        ILocationTest positioningTest = getPositioningTest(hereLocationApiClient);
        if (positioningTest == null) {
            Log.e(TAG, "getNonGnssFingerprintCount: positioningTest is null", new Object[0]);
            return 0L;
        }
        return positioningTest.getNonGnssFingerprintCount();
    }

    private ILocationTest getPositioningTest(HereLocationApiClient hereLocationApiClient) {
        LocationTestServicesController controller = this.mProvider.getController(hereLocationApiClient);
        if (controller == null) {
            Log.e(TAG, "getManager: controller is null, radio map manager instance not available", new Object[0]);
            return null;
        }
        return controller.getLocationTest();
    }
}
