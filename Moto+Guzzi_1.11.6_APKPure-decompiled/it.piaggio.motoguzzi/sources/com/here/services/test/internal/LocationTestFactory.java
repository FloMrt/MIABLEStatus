package com.here.services.test.internal;

import android.content.Context;
import com.here.services.internal.ServiceNotFoundException;

/* JADX INFO: loaded from: classes4.dex */
public class LocationTestFactory {
    public static ILocationTest open(Context context) throws ServiceNotFoundException {
        return new LocationTestClient(context);
    }

    private LocationTestFactory() {
    }
}
