package com.piaggio.bike.data.featureflag;

import com.piaggio.bike.data.DataManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SosFeatureFlag.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/piaggio/bike/data/featureflag/SosFeatureFlag;", "Lcom/piaggio/bike/data/featureflag/FeatureFlag;", "<init>", "()V", "isEnabled", "", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosFeatureFlag implements FeatureFlag {
    private static SosFeatureFlag instance;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static Object lock = new Object();

    @JvmStatic
    public static final SosFeatureFlag getInstance() {
        return INSTANCE.getInstance();
    }

    /* JADX INFO: compiled from: SosFeatureFlag.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\u0005H\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/featureflag/SosFeatureFlag$Companion;", "", "<init>", "()V", "instance", "Lcom/piaggio/bike/data/featureflag/SosFeatureFlag;", "lock", "getInstance", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final SosFeatureFlag getInstance() {
            if (SosFeatureFlag.instance == null) {
                synchronized (SosFeatureFlag.lock) {
                    if (SosFeatureFlag.instance == null) {
                        Companion companion = SosFeatureFlag.INSTANCE;
                        SosFeatureFlag.instance = new SosFeatureFlag();
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            SosFeatureFlag sosFeatureFlag = SosFeatureFlag.instance;
            Intrinsics.checkNotNull(sosFeatureFlag);
            return sosFeatureFlag;
        }
    }

    @Override // com.piaggio.bike.data.featureflag.FeatureFlag
    public boolean isEnabled() {
        return DataManager.INSTANCE.getAssociatedVehicle() != null && DataManager.INSTANCE.getAppStatus().isVehicleConnectedState();
    }
}
