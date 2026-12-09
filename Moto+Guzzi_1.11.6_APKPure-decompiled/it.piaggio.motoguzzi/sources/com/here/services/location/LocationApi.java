package com.here.services.location;

import android.location.Location;
import com.here.posclient.PositioningFeature;
import com.here.posclient.UpdateOptions;
import com.here.services.Api;
import com.here.services.HereLocationApiClient;

/* JADX INFO: loaded from: classes4.dex */
public interface LocationApi {
    int availableFeatures(HereLocationApiClient hereLocationApiClient);

    int enabledFeatures(HereLocationApiClient hereLocationApiClient);

    Location getLastLocation(HereLocationApiClient hereLocationApiClient);

    void stopLocationUpdates(HereLocationApiClient hereLocationApiClient, LocationListener locationListener);

    void toggleFeature(HereLocationApiClient hereLocationApiClient, PositioningFeature positioningFeature, boolean z);

    public static abstract class CommonOptions<T> implements Api.Options {
        protected int mClearDataItems = 0;
        protected long mIgnoredFreeTechnologies = 0;
        private boolean mStateless;

        protected abstract void onApply(UpdateOptions updateOptions);

        /* JADX WARN: Multi-variable type inference failed */
        public T setUseStatelessRequest(boolean z) {
            this.mStateless = z;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void apply(UpdateOptions updateOptions) {
            if (this.mStateless) {
                updateOptions.enableOptions(4096L);
            }
            onApply(updateOptions);
        }
    }
}
