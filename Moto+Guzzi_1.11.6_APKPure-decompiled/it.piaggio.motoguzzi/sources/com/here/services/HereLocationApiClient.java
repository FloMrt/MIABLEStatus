package com.here.services;

import android.content.Context;
import android.os.Bundle;
import com.here.posclient.InitOptions;
import com.here.posclient.PositioningFeature;
import com.here.posclient.auth.AuthData;
import com.here.posclient.auth.AuthUtils;
import com.here.services.internal.CommonServiceController;
import com.here.services.internal.ServiceController;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class HereLocationApiClient {
    final CommonServiceController mCommonServiceController;

    public interface ConnectionCallbacks {
        void onConnected();

        void onConnectionFailed(Reason reason);

        void onDisconnected();

        void onInitializationFailed(Api<? extends Api.Options> api);
    }

    public enum Reason {
        ServiceInitializationError,
        ServiceConfigurationError,
        ServiceNotFound,
        PermissionDenied,
        ApiNotLicensed,
        ApiInitializationFailed,
        MissingPermissions,
        UserConsentNotGranted,
        ServiceUsageForbidden
    }

    private static class ClientOptions implements Api.ServiceOptions {
        AuthData mAuthData;

        private ClientOptions() {
        }

        void setAuthData(AuthData authData) {
            this.mAuthData = authData;
        }

        @Override // com.here.services.Api.ServiceOptions
        public void put(Context context, Bundle bundle) {
            if (bundle == null) {
                throw new IllegalArgumentException("bundle is null");
            }
            AuthUtils.authDataToBundle(bundle, this.mAuthData);
        }
    }

    public static class Options implements Api.ServiceOptions {
        boolean mDisableHdCrowdsourcing;
        String mLogPath;
        boolean mOfflineMode = false;
        long mMobileDataLimitPerDay = -1;
        boolean mCleanBeforeStart = false;
        boolean mDisableCrowdsourcing = false;
        boolean mEnableInstantCrowdsourcing = false;
        boolean mEnableSubprocessorEndpoint = true;
        boolean mStoreLastKnownLocation = true;

        public Options setOfflineMode(boolean z) {
            this.mOfflineMode = z;
            return this;
        }

        public Options setMobileDataLimitPerDay(long j) {
            this.mMobileDataLimitPerDay = j;
            return this;
        }

        public Options setLogPath(String str) {
            this.mLogPath = str;
            return this;
        }

        public Options setCleanBeforeStart(boolean z) {
            this.mCleanBeforeStart = z;
            return this;
        }

        public Options setDisableCrowdsourcing(boolean z) {
            this.mDisableCrowdsourcing = z;
            return this;
        }

        public Options setDisableHdCrowdsourcing(boolean z) {
            this.mDisableHdCrowdsourcing = z;
            return this;
        }

        public Options setEnableInstantCrowdsourcing(boolean z) {
            this.mEnableInstantCrowdsourcing = z;
            return this;
        }

        public Options setEnableSubprocessorEndpoint(boolean z) {
            this.mEnableSubprocessorEndpoint = z;
            return this;
        }

        public Options setStoreLastKnownLocationEnabled(boolean z) {
            this.mStoreLastKnownLocation = z;
            return this;
        }

        @Override // com.here.services.Api.ServiceOptions
        public void put(Context context, Bundle bundle) {
            if (bundle == null) {
                throw new IllegalArgumentException("bundle is null");
            }
            bundle.putBoolean(InitOptions.KEY_OPTION_OFFLINE_MODE, this.mOfflineMode);
            bundle.putString(InitOptions.KEY_OPTION_LOG_PATH, this.mLogPath);
            bundle.putLong(InitOptions.KEY_OPTION_CELLULAR_LIMIT, this.mMobileDataLimitPerDay);
            bundle.putBoolean(InitOptions.KEY_OPTION_CLEAN, this.mCleanBeforeStart);
            bundle.putBoolean(InitOptions.KEY_OPTION_INSTANT_CROWDSOURCING, this.mEnableInstantCrowdsourcing);
            bundle.putBoolean(InitOptions.KEY_OPTION_SUBPROCESSOR_ENDPOINT, this.mEnableSubprocessorEndpoint);
            bundle.putBoolean(InitOptions.KEY_OPTION_STORE_LAST_KNOWN_LOCATION, this.mStoreLastKnownLocation);
        }
    }

    public static class SdkOptions implements Api.ServiceOptions {
        long mEnabledFeatures;
        long mHttpAdaptationPointer;
        boolean mKeepCrowdsourcingFiles;
        boolean mKeepHdCrowdsourcingFiles;

        public SdkOptions() {
            this.mKeepCrowdsourcingFiles = true;
            this.mKeepHdCrowdsourcingFiles = true;
            this.mEnabledFeatures = PositioningFeature.All.value;
        }

        public SdkOptions(long j) {
            this.mKeepCrowdsourcingFiles = true;
            this.mKeepHdCrowdsourcingFiles = true;
            this.mEnabledFeatures = j;
        }

        public SdkOptions setHttpAdaptation(long j) {
            this.mHttpAdaptationPointer = j;
            return this;
        }

        public SdkOptions toggleFeature(long j, boolean z) {
            if (z) {
                this.mEnabledFeatures = j | this.mEnabledFeatures;
                return this;
            }
            this.mEnabledFeatures = (~j) & this.mEnabledFeatures;
            return this;
        }

        public SdkOptions toggleCrowdsourcing(boolean z) {
            toggleFeature(PositioningFeature.Collector.value, z);
            return this;
        }

        public SdkOptions toggleHdCrowdsourcing(boolean z) {
            toggleFeature(PositioningFeature.HDWifiCollector.value, z);
            return this;
        }

        @Override // com.here.services.Api.ServiceOptions
        public void put(Context context, Bundle bundle) {
            if (bundle == null) {
                throw new IllegalArgumentException("bundle is null");
            }
            bundle.putLong(InitOptions.KEY_OPTION_FEATURES, this.mEnabledFeatures);
            bundle.putBoolean(InitOptions.KEY_OPTION_KEEP_COLLECTOR_FILES, this.mKeepCrowdsourcingFiles);
            bundle.putBoolean(InitOptions.KEY_OPTION_KEEP_HDWIFI_COLLECTOR_FILES, this.mKeepHdCrowdsourcingFiles);
            long j = this.mHttpAdaptationPointer;
            if (j != 0) {
                bundle.putLong(InitOptions.KEY_OPTION_HTTP_ADAPTATION_PTR, j);
            }
        }
    }

    public static class Builder {
        final ClientOptions mClientOptions;
        final Context mContext;
        final ConnectionCallbacks mListener;
        SdkOptions mSdkOptions;
        Options mOptions = new Options();
        Map<Api<? extends Api.Options>, Api.Options> mApis = new HashMap();

        public Builder(Context context, ConnectionCallbacks connectionCallbacks) {
            if (context == null) {
                throw new IllegalArgumentException("context is null");
            }
            if (connectionCallbacks == null) {
                throw new IllegalArgumentException("listener is null");
            }
            this.mContext = context;
            this.mClientOptions = new ClientOptions();
            this.mListener = connectionCallbacks;
        }

        public Builder setAuthData(AuthData authData) {
            this.mClientOptions.setAuthData(authData);
            return this;
        }

        public Builder setOptions(Options options) {
            if (options == null) {
                throw new IllegalArgumentException("options is null");
            }
            this.mOptions = options;
            return this;
        }

        public Builder setSdkOptions(SdkOptions sdkOptions) {
            if (sdkOptions == null) {
                throw new IllegalArgumentException("options is null");
            }
            this.mSdkOptions = sdkOptions;
            return this;
        }

        public Builder addApi(Api<? extends Api.Options.None> api) {
            if (api == null) {
                throw new IllegalArgumentException("api is null");
            }
            this.mApis.put(api, null);
            return this;
        }

        public Builder addApi(Api<? extends Api.Options.Optional> api, Api.Options.Optional optional) {
            if (api == null) {
                throw new IllegalArgumentException("api is null");
            }
            this.mApis.put(api, optional);
            return this;
        }

        public Builder addApi(Api<? extends Api.Options.Required> api, Api.Options.Required required) {
            if (api == null) {
                throw new IllegalArgumentException("api is null");
            }
            if (required == null) {
                throw new IllegalArgumentException("required options is null");
            }
            this.mApis.put(api, required);
            return this;
        }

        private void checkDuplicateOptions(Options options, SdkOptions sdkOptions) {
            boolean z = (sdkOptions.mEnabledFeatures & PositioningFeature.Collector.value) != 0;
            boolean z2 = (sdkOptions.mEnabledFeatures & PositioningFeature.HDWifiCollector.value) != 0;
            if (options.mDisableCrowdsourcing && z) {
                throw new IllegalArgumentException("SD crowdsourcing is disabled by Options, but enabled by SdkOptions");
            }
            if (options.mDisableHdCrowdsourcing && z2) {
                throw new IllegalArgumentException("HD crowdsourcing is disabled by Options, but enabled by SdkOptions");
            }
        }

        private void setOverrideOptions(Options options, SdkOptions sdkOptions) {
            if (options.mDisableCrowdsourcing) {
                sdkOptions.toggleCrowdsourcing(false);
                sdkOptions.mKeepCrowdsourcingFiles = false;
            }
            if (options.mDisableHdCrowdsourcing) {
                sdkOptions.toggleHdCrowdsourcing(false);
                sdkOptions.mKeepHdCrowdsourcingFiles = false;
            }
        }

        public HereLocationApiClient build() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.mClientOptions);
            arrayList.add(this.mOptions);
            SdkOptions sdkOptions = this.mSdkOptions;
            if (sdkOptions == null) {
                this.mSdkOptions = new SdkOptions();
            } else {
                checkDuplicateOptions(this.mOptions, sdkOptions);
            }
            setOverrideOptions(this.mOptions, this.mSdkOptions);
            arrayList.add(this.mSdkOptions);
            return new HereLocationApiClient(this.mContext, arrayList, this.mListener, this.mApis);
        }
    }

    private HereLocationApiClient(Context context, List<Api.ServiceOptions> list, ConnectionCallbacks connectionCallbacks, Map<Api<? extends Api.Options>, Api.Options> map) {
        this.mCommonServiceController = new CommonServiceController(context, list, connectionCallbacks, map);
    }

    public void connect() {
        this.mCommonServiceController.startServiceAndConnect();
    }

    public void disconnect() {
        this.mCommonServiceController.stopServiceAndDisconnect();
    }

    public boolean isConnected() {
        return this.mCommonServiceController.isConnected();
    }

    public boolean changeOptions(Options options) {
        return this.mCommonServiceController.changeServiceOptions(options);
    }

    public boolean updateUserConsentState(boolean z) {
        return this.mCommonServiceController.updateUserConsentState(z);
    }

    public ServiceController getServiceController(Api<? extends Api.Options> api) {
        return this.mCommonServiceController.getServiceController(api);
    }

    public String getServiceVersion() {
        return this.mCommonServiceController.getServiceVersion();
    }
}
