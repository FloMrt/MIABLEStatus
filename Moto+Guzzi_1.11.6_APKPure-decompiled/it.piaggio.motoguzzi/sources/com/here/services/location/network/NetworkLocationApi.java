package com.here.services.location.network;

import android.os.Looper;
import com.here.posclient.UpdateOptions;
import com.here.services.HereLocationApiClient;
import com.here.services.activity.RecognizedActivity;
import com.here.services.location.LocationApi;
import com.here.services.location.LocationListener;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public interface NetworkLocationApi extends LocationApi {
    boolean injectActivityRecognition(HereLocationApiClient hereLocationApiClient, List<RecognizedActivity> list);

    boolean requestSingleUpdate(HereLocationApiClient hereLocationApiClient, Options options, LocationListener locationListener);

    boolean startLocationUpdates(HereLocationApiClient hereLocationApiClient, Options options, LocationListener locationListener);

    boolean startLocationUpdates(HereLocationApiClient hereLocationApiClient, Options options, LocationListener locationListener, Looper looper);

    public static class Options extends LocationApi.CommonOptions<Options> {
        public static final long DEFAULT_DESIRED_INTERVAL = 30000;
        public static final long DEFAULT_SMALLEST_INTERVAL = 200;
        public static final long MIN_DESIRED_INTERVAL = TimeUnit.SECONDS.toMillis(5);
        public static final long MIN_SMALLEST_INTERVAL = 200;
        long mSmallestInterval = 200;
        long mDesiredInterval = 30000;
        boolean mUseCell = true;
        boolean mUseWifi = true;
        boolean mUseCache = true;
        protected boolean mAlwaysUseRequestedOption = false;

        static class NetworkPositioningOptions extends com.here.services.location.internal.Options {
            NetworkPositioningOptions(Options options) {
                options.apply(getUpdateOptions().setMediumPowerOptions().setAlwaysUseRequestedOptions(options.mAlwaysUseRequestedOption).setIgnoredFreeTechnologies(((LocationApi.CommonOptions) options).mIgnoredFreeTechnologies).setClearDataItems(((LocationApi.CommonOptions) options).mClearDataItems));
            }
        }

        public Options setUseCell(boolean z) {
            this.mUseCell = z;
            return this;
        }

        public Options setUseWifi(boolean z) {
            this.mUseWifi = z;
            return this;
        }

        public Options setUseCache(boolean z) {
            this.mUseCache = z;
            return this;
        }

        public Options setSmallestInterval(long j) {
            if (j > 0) {
                this.mSmallestInterval = Math.max(200L, j);
            } else {
                this.mSmallestInterval = 0L;
            }
            this.mDesiredInterval = Math.max(this.mSmallestInterval, this.mDesiredInterval);
            return this;
        }

        public Options setDesiredInterval(long j) {
            if (j > 0) {
                this.mDesiredInterval = Math.max(MIN_DESIRED_INTERVAL, j);
            } else {
                this.mDesiredInterval = 0L;
            }
            this.mSmallestInterval = Math.min(this.mSmallestInterval, this.mDesiredInterval);
            return this;
        }

        protected com.here.services.location.internal.Options build() {
            return new NetworkPositioningOptions(this);
        }

        @Override // com.here.services.location.LocationApi.CommonOptions
        protected void onApply(UpdateOptions updateOptions) {
            updateOptions.setSmallestUpdateInterval(this.mSmallestInterval).setDesiredUpdateInterval(this.mDesiredInterval);
            if (!this.mUseCell) {
                updateOptions.disableTechnologies(12L);
            }
            if (!this.mUseWifi) {
                updateOptions.disableTechnologies(2L);
            }
            if (this.mUseCache) {
                return;
            }
            updateOptions.disableSources(16L);
            updateOptions.disableSources(1L);
            updateOptions.disableSources(128L);
        }
    }
}
