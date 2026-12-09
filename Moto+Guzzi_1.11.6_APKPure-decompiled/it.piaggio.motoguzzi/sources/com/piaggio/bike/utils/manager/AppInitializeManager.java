package com.piaggio.bike.utils.manager;

import com.piaggio.bike.PiaggioApplication;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.olingo.odata2.api.edm.Edm;

/* JADX INFO: compiled from: AppInitializeManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/utils/manager/AppInitializeManager;", "", "<init>", "()V", "init", "", Edm.PREFIX_APP, "Lcom/piaggio/bike/PiaggioApplication;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppInitializeManager {
    public static final AppInitializeManager INSTANCE = new AppInitializeManager();

    private AppInitializeManager() {
    }

    public final void init(PiaggioApplication app) {
        Intrinsics.checkNotNullParameter(app, "app");
        new TimberInitializer().run();
        new EventBusInitializer().run();
        PiaggioApplication piaggioApplication = app;
        new GigyaInitializer(piaggioApplication).run();
        new PersistentPreferencesInitializer(piaggioApplication).run();
        new AppDatabaseInitializer(piaggioApplication).run();
        new DataManagerInitializer(piaggioApplication).run();
        new AuthenticationManagerInitializer(piaggioApplication).run();
        new SyncManagerInitializer(piaggioApplication).run();
        new HybrisMarketingInitializer(piaggioApplication).run();
        new SosObserverInitializer(app).run();
        new HERESDKInitializer(piaggioApplication).run();
    }
}
