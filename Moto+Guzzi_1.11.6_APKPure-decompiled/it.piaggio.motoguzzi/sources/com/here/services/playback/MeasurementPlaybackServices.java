package com.here.services.playback;

import android.content.Context;
import com.here.services.Api;
import com.here.services.HereLocationApiClient;
import com.here.services.internal.ServiceController;
import com.here.services.playback.internal.MeasurementPlaybackClient;
import com.here.services.playback.internal.MeasurementPlaybackServicesController;

/* JADX INFO: loaded from: classes4.dex */
public class MeasurementPlaybackServices {
    public static final Api<Api.Options.None> API = new Api<Api.Options.None>() { // from class: com.here.services.playback.MeasurementPlaybackServices.1
        @Override // com.here.services.Api
        public ServiceController createController(Context context, Api.Options options) {
            try {
                MeasurementPlaybackClient measurementPlaybackClient = new MeasurementPlaybackClient(context);
                if (!measurementPlaybackClient.initialize()) {
                    throw new Exception("MeasurementPlaybackClient initialization failed");
                }
                MeasurementPlaybackServicesController measurementPlaybackServicesController = new MeasurementPlaybackServicesController(measurementPlaybackClient);
                MeasurementPlaybackServices.MeasurementPlayback = new MeasurementPlaybackProvider(context, new ServiceController.Provider<MeasurementPlaybackServicesController>() { // from class: com.here.services.playback.MeasurementPlaybackServices.1.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.here.services.internal.ServiceController.Provider
                    public MeasurementPlaybackServicesController getController(HereLocationApiClient hereLocationApiClient) {
                        try {
                            return (MeasurementPlaybackServicesController) hereLocationApiClient.getServiceController(MeasurementPlaybackServices.API);
                        } catch (Exception unused) {
                            return null;
                        }
                    }
                });
                MeasurementPlaybackServices.TestTrackSimulation = new TestTrackSimulationProvider(context, new ServiceController.Provider<MeasurementPlaybackServicesController>() { // from class: com.here.services.playback.MeasurementPlaybackServices.1.2
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.here.services.internal.ServiceController.Provider
                    public MeasurementPlaybackServicesController getController(HereLocationApiClient hereLocationApiClient) {
                        try {
                            return (MeasurementPlaybackServicesController) hereLocationApiClient.getServiceController(MeasurementPlaybackServices.API);
                        } catch (Exception unused) {
                            return null;
                        }
                    }
                });
                return measurementPlaybackServicesController;
            } catch (Exception unused) {
                return null;
            }
        }
    };
    public static MeasurementPlaybackApi MeasurementPlayback = null;
    private static final String TAG = "services.playback.MeasurementPlaybackServices";
    public static TestTrackSimulationApi TestTrackSimulation;
}
