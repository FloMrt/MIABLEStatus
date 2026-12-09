package com.piaggio.bike;

import androidx.hilt.work.HiltWorkerFactory;
import androidx.work.Configuration;
import com.google.firebase.crashlytics.ktx.FirebaseCrashlyticsKt;
import com.google.firebase.ktx.Firebase;
import com.piaggio.bike.data.notification.AppNotificationManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.sos.SosObserverManager;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
import com.piaggio.bike.utils.manager.AppInitializeManager;
import dagger.hilt.android.HiltAndroidApp;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PiaggioApplication.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00152\u00020\u00012\u00020\u0002:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/PiaggioApplication;", "Landroid/app/Application;", "Landroidx/work/Configuration$Provider;", "<init>", "()V", "sosObserverManager", "Lcom/piaggio/bike/data/sos/SosObserverManager;", "getSosObserverManager", "()Lcom/piaggio/bike/data/sos/SosObserverManager;", "setSosObserverManager", "(Lcom/piaggio/bike/data/sos/SosObserverManager;)V", "hiltWorkerFactory", "Landroidx/hilt/work/HiltWorkerFactory;", "getHiltWorkerFactory", "()Landroidx/hilt/work/HiltWorkerFactory;", "setHiltWorkerFactory", "(Landroidx/hilt/work/HiltWorkerFactory;)V", "onCreate", "", "getWorkManagerConfiguration", "Landroidx/work/Configuration;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@HiltAndroidApp
public final class PiaggioApplication extends Hilt_PiaggioApplication implements Configuration.Provider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static PiaggioApplication instance;

    @Inject
    public HiltWorkerFactory hiltWorkerFactory;

    @Inject
    public SosObserverManager sosObserverManager;

    /* JADX INFO: compiled from: PiaggioApplication.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/piaggio/bike/PiaggioApplication$Companion;", "", "<init>", "()V", "value", "Lcom/piaggio/bike/PiaggioApplication;", "instance", "getInstance", "()Lcom/piaggio/bike/PiaggioApplication;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PiaggioApplication getInstance() {
            PiaggioApplication piaggioApplication = PiaggioApplication.instance;
            if (piaggioApplication != null) {
                return piaggioApplication;
            }
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            return null;
        }
    }

    public final SosObserverManager getSosObserverManager() {
        SosObserverManager sosObserverManager = this.sosObserverManager;
        if (sosObserverManager != null) {
            return sosObserverManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sosObserverManager");
        return null;
    }

    public final void setSosObserverManager(SosObserverManager sosObserverManager) {
        Intrinsics.checkNotNullParameter(sosObserverManager, "<set-?>");
        this.sosObserverManager = sosObserverManager;
    }

    public final HiltWorkerFactory getHiltWorkerFactory() {
        HiltWorkerFactory hiltWorkerFactory = this.hiltWorkerFactory;
        if (hiltWorkerFactory != null) {
            return hiltWorkerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hiltWorkerFactory");
        return null;
    }

    public final void setHiltWorkerFactory(HiltWorkerFactory hiltWorkerFactory) {
        Intrinsics.checkNotNullParameter(hiltWorkerFactory, "<set-?>");
        this.hiltWorkerFactory = hiltWorkerFactory;
    }

    @Override // com.piaggio.bike.Hilt_PiaggioApplication, android.app.Application
    public void onCreate() {
        super.onCreate();
        instance = this;
        AppInitializeManager.INSTANCE.init(this);
        PersistentPreferences.INSTANCE.setNavFirstCreateInAppSession(true);
        AppNotificationManager.INSTANCE.createNotificationChannels(ContextExtensionKt.getNotificationManager(this));
        FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).setCrashlyticsCollectionEnabled(true);
    }

    @Override // androidx.work.Configuration.Provider
    public Configuration getWorkManagerConfiguration() {
        Configuration configurationBuild = new Configuration.Builder().setWorkerFactory(getHiltWorkerFactory()).build();
        Intrinsics.checkNotNullExpressionValue(configurationBuild, "build(...)");
        return configurationBuild;
    }
}
