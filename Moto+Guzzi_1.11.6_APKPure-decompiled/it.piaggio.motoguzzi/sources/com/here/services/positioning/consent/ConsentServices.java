package com.here.services.positioning.consent;

import android.content.Context;
import com.here.odnp.util.Log;
import com.here.services.Api;
import com.here.services.HereLocationApiClient;
import com.here.services.internal.ServiceController;
import com.here.services.positioning.consent.internal.ConsentClient;
import com.here.services.positioning.consent.internal.ConsentServicesController;

/* JADX INFO: loaded from: classes4.dex */
public class ConsentServices {
    public static final Api<Api.Options.None> API = new Api<Api.Options.None>() { // from class: com.here.services.positioning.consent.ConsentServices.1
        @Override // com.here.services.Api
        public ServiceController createController(Context context, Api.Options options) {
            Log.v(ConsentServices.TAG, "createController", new Object[0]);
            ConsentServicesController consentServicesController = new ConsentServicesController(ConsentClient.open(context));
            ConsentServices.ConsentProvider = new ConsentProvider(context, new ServiceController.Provider<ConsentServicesController>() { // from class: com.here.services.positioning.consent.ConsentServices.1.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.here.services.internal.ServiceController.Provider
                public ConsentServicesController getController(HereLocationApiClient hereLocationApiClient) {
                    try {
                        return (ConsentServicesController) hereLocationApiClient.getServiceController(ConsentServices.API);
                    } catch (Exception unused) {
                        return null;
                    }
                }
            });
            return consentServicesController;
        }
    };
    public static ConsentApi ConsentProvider = null;
    private static final String TAG = "services.positioning.ConsentServices";
}
