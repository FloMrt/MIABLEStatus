package com.here.services.location.hybrid;

import android.os.Looper;
import com.here.posclient.UpdateOptions;
import com.here.services.Api;
import com.here.services.HereLocationApiClient;
import com.here.services.location.LocationApi;
import com.here.services.location.LocationListener;

/* JADX INFO: loaded from: classes4.dex */
public interface HybridLocationApi extends LocationApi {
    boolean requestSingleUpdate(HereLocationApiClient hereLocationApiClient, Options options, LocationListener locationListener);

    boolean startLocationUpdates(HereLocationApiClient hereLocationApiClient, Options options, LocationListener locationListener);

    boolean startLocationUpdates(HereLocationApiClient hereLocationApiClient, Options options, LocationListener locationListener, Looper looper);

    public static class GnssOptions implements Api.Options {
        boolean mGnssEnabled = true;
        boolean mHDGnssEnabled = false;
        long mDisabledTechnologies = 0;

        public GnssOptions setEnabled(boolean z) {
            this.mGnssEnabled = z;
            return this;
        }

        public GnssOptions setHDGnssEnabled(boolean z) {
            this.mHDGnssEnabled = z;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void apply(UpdateOptions updateOptions) {
            if (!this.mGnssEnabled) {
                updateOptions.disableTechnologies(1L);
                this.mDisabledTechnologies = 1L;
                updateOptions.disableSources(64L);
                updateOptions.disableSources(1024L);
                return;
            }
            if (this.mHDGnssEnabled) {
                return;
            }
            updateOptions.disableSources(1024L);
        }
    }

    public static class NetworkLocationOptions implements Api.Options {
        boolean mOnlineEnabled = true;
        boolean mCellEnabled = true;
        boolean mWifiEnabled = true;
        long mDisabledTechnologies = 0;

        public NetworkLocationOptions setEnabled(boolean z) {
            this.mOnlineEnabled = z;
            this.mCellEnabled = z;
            this.mWifiEnabled = z;
            return this;
        }

        public NetworkLocationOptions setOnlineEnabled(boolean z) {
            this.mOnlineEnabled = z;
            return this;
        }

        public NetworkLocationOptions setCellEnabled(boolean z) {
            this.mCellEnabled = z;
            return this;
        }

        public NetworkLocationOptions setWifiEnabled(boolean z) {
            this.mWifiEnabled = z;
            return this;
        }

        boolean isEnabled() {
            if (this.mOnlineEnabled) {
                return this.mCellEnabled || this.mWifiEnabled;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void apply(UpdateOptions updateOptions) {
            if (isEnabled()) {
                if (!this.mOnlineEnabled) {
                    updateOptions.disableSources(18L);
                } else if (this.mWifiEnabled) {
                    updateOptions.setOptions(32L);
                }
                if (this.mCellEnabled) {
                    return;
                }
                updateOptions.disableTechnologies(12L);
                this.mDisabledTechnologies = 12L;
                return;
            }
            updateOptions.disableTechnologies(12L);
            this.mDisabledTechnologies = 12L;
            updateOptions.disableSources(18L);
        }
    }

    public static class SensorOptions implements Api.Options {
        boolean mEnabled = true;
        long mDisabledTechnologies = 0;

        public SensorOptions setEnabled(boolean z) {
            this.mEnabled = z;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void apply(UpdateOptions updateOptions) {
            if (this.mEnabled) {
                return;
            }
            updateOptions.disableTechnologies(256L);
            this.mDisabledTechnologies = 256L;
        }
    }

    public static class Options extends LocationApi.CommonOptions<Options> {
        public static final long DEFAULT_DESIRED_INTERVAL = 100;
        public static final long DEFAULT_SMALLEST_INTERVAL = 100;
        public static final long MIN_DESIRED_INTERVAL = 100;
        public static final long MIN_SMALLEST_INTERVAL = 100;
        GnssOptions mGnnsOptions = new GnssOptions();
        NetworkLocationOptions mNetworkLocationOptions = new NetworkLocationOptions();
        SensorOptions mSensorOptions = new SensorOptions();
        long mSmallestInterval = 100;
        long mDesiredInterval = DEFAULT_DESIRED_INTERVAL;
        boolean mIgnoreAllDisabledFreeTechnologies = false;

        static class HybridPositioningOptions extends com.here.services.location.internal.Options {
            HybridPositioningOptions(Options options) {
                options.apply(getUpdateOptions().setHybridPositioningOptions());
            }
        }

        public Options setGnnsOptions(GnssOptions gnssOptions) {
            this.mGnnsOptions = gnssOptions;
            return this;
        }

        public Options setNetworkLocationOptions(NetworkLocationOptions networkLocationOptions) {
            this.mNetworkLocationOptions = networkLocationOptions;
            return this;
        }

        public Options setSensorOptions(SensorOptions sensorOptions) {
            this.mSensorOptions = sensorOptions;
            return this;
        }

        public Options setDesiredInterval(long j) {
            long jMax = Math.max(100L, j);
            this.mDesiredInterval = jMax;
            this.mSmallestInterval = Math.min(this.mSmallestInterval, jMax);
            return this;
        }

        public Options setSmallestInterval(long j) {
            long jMax = Math.max(100L, j);
            this.mSmallestInterval = jMax;
            this.mDesiredInterval = Math.max(this.mDesiredInterval, jMax);
            return this;
        }

        public Options setIgnoreAllDisabledFreeTechnologies(boolean z) {
            this.mIgnoreAllDisabledFreeTechnologies = z;
            return this;
        }

        protected com.here.services.location.internal.Options build() {
            return new HybridPositioningOptions(this);
        }

        @Override // com.here.services.location.LocationApi.CommonOptions
        protected void onApply(UpdateOptions updateOptions) {
            this.mSensorOptions.apply(updateOptions);
            this.mGnnsOptions.apply(updateOptions);
            this.mNetworkLocationOptions.apply(updateOptions);
            this.mIgnoredFreeTechnologies = 0L;
            if (this.mIgnoreAllDisabledFreeTechnologies) {
                this.mIgnoredFreeTechnologies |= this.mSensorOptions.mDisabledTechnologies;
                this.mIgnoredFreeTechnologies |= this.mGnnsOptions.mDisabledTechnologies;
                this.mIgnoredFreeTechnologies |= this.mNetworkLocationOptions.mDisabledTechnologies;
            }
            if (!this.mNetworkLocationOptions.mWifiEnabled) {
                updateOptions.disableTechnologies(2L);
                if (this.mIgnoreAllDisabledFreeTechnologies) {
                    this.mIgnoredFreeTechnologies = 2 | this.mIgnoredFreeTechnologies;
                }
            }
            if (this.mGnnsOptions.mGnssEnabled && !this.mNetworkLocationOptions.isEnabled()) {
                updateOptions.disableSources(128L);
            }
            updateOptions.setSmallestUpdateInterval(this.mSmallestInterval).setDesiredUpdateInterval(this.mDesiredInterval).setIgnoredFreeTechnologies(this.mIgnoredFreeTechnologies);
        }
    }
}
