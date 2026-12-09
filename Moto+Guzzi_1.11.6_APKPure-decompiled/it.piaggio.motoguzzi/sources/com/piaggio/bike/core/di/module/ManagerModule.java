package com.piaggio.bike.core.di.module;

import com.piaggio.bike.data.backupdata.BackupDataManager;
import com.piaggio.bike.data.backupdata.BackupDataManagerImpl;
import com.piaggio.bike.data.gpx.RouteManager;
import com.piaggio.bike.data.gpx.RouteManagerImpl;
import com.piaggio.bike.data.hds.HDSManager;
import com.piaggio.bike.data.hds.HDSManagerImpl;
import com.piaggio.bike.data.manager.CornerByCornerManager;
import com.piaggio.bike.data.manager.CornerByCornerManagerImpl;
import com.piaggio.bike.data.manager.DealerManager;
import com.piaggio.bike.data.manager.DealerManagerImpl;
import com.piaggio.bike.data.manager.NavigatorLicenseManager;
import com.piaggio.bike.data.manager.NavigatorLicenseManagerImpl;
import com.piaggio.bike.data.manager.UnlockFeatureManager;
import com.piaggio.bike.data.manager.UnlockFeatureManagerImpl;
import com.piaggio.bike.data.permissions.AppPermissionManager;
import com.piaggio.bike.data.permissions.AppPermissionManagerImpl;
import com.piaggio.bike.data.sos.SosManager;
import com.piaggio.bike.data.sos.SosManagerImpl;
import com.piaggio.bike.data.sos.SosNotificationManager;
import com.piaggio.bike.data.sos.SosNotificationManagerImpl;
import com.piaggio.bike.data.sos.SosSoundAlertManager;
import com.piaggio.bike.data.sos.SosSoundAlertManagerImpl;
import dagger.Binds;
import dagger.Module;
import it.dtales.aprilia.navigator.gpx.GpxRouteParser;
import it.dtales.aprilia.navigator.gpx.GpxRouteParserImpl;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: compiled from: ManagerModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH'J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\rH'J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H'J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H'J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H'J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH'J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H'J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H'J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H'J\u0010\u0010*\u001a\u00020+2\u0006\u0010\u0018\u001a\u00020,H'J\u0010\u0010-\u001a\u00020.2\u0006\u0010\u0018\u001a\u00020/H'¨\u00061"}, d2 = {"Lcom/piaggio/bike/core/di/module/ManagerModule;", "", "<init>", "()V", "bindNavigatorLicenseManager", "Lcom/piaggio/bike/data/manager/NavigatorLicenseManager;", "manager", "Lcom/piaggio/bike/data/manager/NavigatorLicenseManagerImpl;", "bindDealerManager", "Lcom/piaggio/bike/data/manager/DealerManager;", "Lcom/piaggio/bike/data/manager/DealerManagerImpl;", "bindBackupDataManager", "Lcom/piaggio/bike/data/backupdata/BackupDataManager;", "Lcom/piaggio/bike/data/backupdata/BackupDataManagerImpl;", "bindGPXRouteParser", "Lit/dtales/aprilia/navigator/gpx/GpxRouteParser;", "parser", "Lit/dtales/aprilia/navigator/gpx/GpxRouteParserImpl;", "bindRouteManager", "Lcom/piaggio/bike/data/gpx/RouteManager;", "routeManager", "Lcom/piaggio/bike/data/gpx/RouteManagerImpl;", "bindAppPermissionManager", "Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "impl", "Lcom/piaggio/bike/data/permissions/AppPermissionManagerImpl;", "provideSosManager", "Lcom/piaggio/bike/data/sos/SosManager;", "sosManager", "Lcom/piaggio/bike/data/sos/SosManagerImpl;", "provideSosNotificationManager", "Lcom/piaggio/bike/data/sos/SosNotificationManager;", "sosNotificationManagerImpl", "Lcom/piaggio/bike/data/sos/SosNotificationManagerImpl;", "provideSosSoundAlertManager", "Lcom/piaggio/bike/data/sos/SosSoundAlertManager;", "sosSoundAlertManagerImpl", "Lcom/piaggio/bike/data/sos/SosSoundAlertManagerImpl;", "provideHdsManager", "Lcom/piaggio/bike/data/hds/HDSManager;", "hdsManager", "Lcom/piaggio/bike/data/hds/HDSManagerImpl;", "bindUnlockFeatureManager", "Lcom/piaggio/bike/data/manager/UnlockFeatureManager;", "Lcom/piaggio/bike/data/manager/UnlockFeatureManagerImpl;", "bindCornerByCornerManager", "Lcom/piaggio/bike/data/manager/CornerByCornerManager;", "Lcom/piaggio/bike/data/manager/CornerByCornerManagerImpl;", "UnlockFeatureManagerEntryPoint", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public abstract class ManagerModule {

    /* JADX INFO: compiled from: ManagerModule.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/core/di/module/ManagerModule$UnlockFeatureManagerEntryPoint;", "", "unlockFeatureManager", "Lcom/piaggio/bike/data/manager/UnlockFeatureManager;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface UnlockFeatureManagerEntryPoint {
        UnlockFeatureManager unlockFeatureManager();
    }

    @Singleton
    @Binds
    public abstract AppPermissionManager bindAppPermissionManager(AppPermissionManagerImpl impl);

    @Singleton
    @Binds
    public abstract BackupDataManager bindBackupDataManager(BackupDataManagerImpl manager);

    @Singleton
    @Binds
    public abstract CornerByCornerManager bindCornerByCornerManager(CornerByCornerManagerImpl impl);

    @Singleton
    @Binds
    public abstract DealerManager bindDealerManager(DealerManagerImpl manager);

    @Singleton
    @Binds
    public abstract GpxRouteParser bindGPXRouteParser(GpxRouteParserImpl parser);

    @Singleton
    @Binds
    public abstract NavigatorLicenseManager bindNavigatorLicenseManager(NavigatorLicenseManagerImpl manager);

    @Singleton
    @Binds
    public abstract RouteManager bindRouteManager(RouteManagerImpl routeManager);

    @Singleton
    @Binds
    public abstract UnlockFeatureManager bindUnlockFeatureManager(UnlockFeatureManagerImpl impl);

    @Singleton
    @Binds
    public abstract HDSManager provideHdsManager(HDSManagerImpl hdsManager);

    @Singleton
    @Binds
    public abstract SosManager provideSosManager(SosManagerImpl sosManager);

    @Singleton
    @Binds
    public abstract SosNotificationManager provideSosNotificationManager(SosNotificationManagerImpl sosNotificationManagerImpl);

    @Singleton
    @Binds
    public abstract SosSoundAlertManager provideSosSoundAlertManager(SosSoundAlertManagerImpl sosSoundAlertManagerImpl);
}
