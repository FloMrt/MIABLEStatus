package com.piaggio.bike.data.featureflag;

import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.database.entities.Vehicle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigatorLicenseFeatureFlag.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0006\u0010\t\u001a\u00020\b¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/data/featureflag/NavigatorLicenseFeatureFlag;", "Lcom/piaggio/bike/data/featureflag/FeatureFlag;", "<init>", "()V", "getVid", "", "getModelId", "isEnabled", "", "isDashboardSupported", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigatorLicenseFeatureFlag implements FeatureFlag {
    private static final String DEBUG_MODEL_ID = "gts_125_supertech";
    private static final String DEBUG_VID = "3000463C32281E14";
    public static final int NAVIGATOR_LICENSE_DAY_EXPIRATION_RANGE = 30;
    private static NavigatorLicenseFeatureFlag instance;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static Object lock = new Object();

    public /* synthetic */ NavigatorLicenseFeatureFlag(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmStatic
    public static final NavigatorLicenseFeatureFlag getInstance() {
        return INSTANCE.getInstance();
    }

    private NavigatorLicenseFeatureFlag() {
    }

    /* JADX INFO: compiled from: NavigatorLicenseFeatureFlag.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\nH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/data/featureflag/NavigatorLicenseFeatureFlag$Companion;", "", "<init>", "()V", "DEBUG_VID", "", "DEBUG_MODEL_ID", "NAVIGATOR_LICENSE_DAY_EXPIRATION_RANGE", "", "instance", "Lcom/piaggio/bike/data/featureflag/NavigatorLicenseFeatureFlag;", "lock", "getInstance", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final NavigatorLicenseFeatureFlag getInstance() {
            if (NavigatorLicenseFeatureFlag.instance == null) {
                synchronized (NavigatorLicenseFeatureFlag.lock) {
                    if (NavigatorLicenseFeatureFlag.instance == null) {
                        Companion companion = NavigatorLicenseFeatureFlag.INSTANCE;
                        NavigatorLicenseFeatureFlag.instance = new NavigatorLicenseFeatureFlag(null);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            NavigatorLicenseFeatureFlag navigatorLicenseFeatureFlag = NavigatorLicenseFeatureFlag.instance;
            Intrinsics.checkNotNull(navigatorLicenseFeatureFlag);
            return navigatorLicenseFeatureFlag;
        }
    }

    public final String getVid() {
        Vehicle associatedVehicle;
        Vehicle associatedVehicle2 = DataManager.INSTANCE.getAssociatedVehicle();
        String serial = associatedVehicle2 != null ? associatedVehicle2.getSerial() : null;
        if (serial == null || serial.length() == 0 || (associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle()) == null) {
            return null;
        }
        return associatedVehicle.getSerial();
    }

    public final String getModelId() {
        Vehicle associatedVehicle;
        Vehicle associatedVehicle2 = DataManager.INSTANCE.getAssociatedVehicle();
        String model = associatedVehicle2 != null ? associatedVehicle2.getModel() : null;
        if (model == null || model.length() == 0 || (associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle()) == null) {
            return null;
        }
        return associatedVehicle.getModel();
    }

    @Override // com.piaggio.bike.data.featureflag.FeatureFlag
    public boolean isEnabled() {
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        return associatedVehicleModel != null && associatedVehicleModel.getHasNavigator();
    }

    public final boolean isDashboardSupported() {
        Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        if (associatedVehicle != null) {
            return Intrinsics.areEqual((Object) associatedVehicle.getHasNavigator(), (Object) true);
        }
        return false;
    }
}
