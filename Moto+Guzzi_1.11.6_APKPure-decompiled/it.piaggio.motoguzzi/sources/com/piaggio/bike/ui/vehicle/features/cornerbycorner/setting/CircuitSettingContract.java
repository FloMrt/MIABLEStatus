package com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting;

import android.content.Context;
import com.piaggio.bike.data.model.CircuitDetail;
import com.piaggio.bike.data.model.CornerByCornerSetting;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: CircuitSettingContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract;", "", "Event", "State", "SideEffect", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CircuitSettingContract {

    /* JADX INFO: compiled from: CircuitSettingContract.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event;", "", "FetchCircuitDetail", "UpdateCornerByCornerSetting", "SaveAndPushChanges", "SaveChanges", "CompareSettingsBeforeExit", "FetchSettingsAccess", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event$CompareSettingsBeforeExit;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event$FetchCircuitDetail;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event$FetchSettingsAccess;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event$SaveAndPushChanges;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event$SaveChanges;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event$UpdateCornerByCornerSetting;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Event {

        /* JADX INFO: compiled from: CircuitSettingContract.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event$FetchCircuitDetail;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event;", "id", "", "cornerByCornerSetting", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "<init>", "(Ljava/lang/String;Lcom/piaggio/bike/data/model/CornerByCornerSetting;)V", "getId", "()Ljava/lang/String;", "getCornerByCornerSetting", "()Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class FetchCircuitDetail implements Event {
            private final CornerByCornerSetting cornerByCornerSetting;
            private final String id;

            public static /* synthetic */ FetchCircuitDetail copy$default(FetchCircuitDetail fetchCircuitDetail, String str, CornerByCornerSetting cornerByCornerSetting, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = fetchCircuitDetail.id;
                }
                if ((i & 2) != 0) {
                    cornerByCornerSetting = fetchCircuitDetail.cornerByCornerSetting;
                }
                return fetchCircuitDetail.copy(str, cornerByCornerSetting);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final CornerByCornerSetting getCornerByCornerSetting() {
                return this.cornerByCornerSetting;
            }

            public final FetchCircuitDetail copy(String id, CornerByCornerSetting cornerByCornerSetting) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(cornerByCornerSetting, "cornerByCornerSetting");
                return new FetchCircuitDetail(id, cornerByCornerSetting);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FetchCircuitDetail)) {
                    return false;
                }
                FetchCircuitDetail fetchCircuitDetail = (FetchCircuitDetail) other;
                return Intrinsics.areEqual(this.id, fetchCircuitDetail.id) && Intrinsics.areEqual(this.cornerByCornerSetting, fetchCircuitDetail.cornerByCornerSetting);
            }

            public int hashCode() {
                return (this.id.hashCode() * 31) + this.cornerByCornerSetting.hashCode();
            }

            public String toString() {
                return "FetchCircuitDetail(id=" + this.id + ", cornerByCornerSetting=" + this.cornerByCornerSetting + Constants.CLOSER;
            }

            public FetchCircuitDetail(String id, CornerByCornerSetting cornerByCornerSetting) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(cornerByCornerSetting, "cornerByCornerSetting");
                this.id = id;
                this.cornerByCornerSetting = cornerByCornerSetting;
            }

            public final String getId() {
                return this.id;
            }

            public final CornerByCornerSetting getCornerByCornerSetting() {
                return this.cornerByCornerSetting;
            }
        }

        /* JADX INFO: compiled from: CircuitSettingContract.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event$UpdateCornerByCornerSetting;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event;", "cornerByCornerSetting", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "<init>", "(Lcom/piaggio/bike/data/model/CornerByCornerSetting;)V", "getCornerByCornerSetting", "()Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class UpdateCornerByCornerSetting implements Event {
            private final CornerByCornerSetting cornerByCornerSetting;

            public static /* synthetic */ UpdateCornerByCornerSetting copy$default(UpdateCornerByCornerSetting updateCornerByCornerSetting, CornerByCornerSetting cornerByCornerSetting, int i, Object obj) {
                if ((i & 1) != 0) {
                    cornerByCornerSetting = updateCornerByCornerSetting.cornerByCornerSetting;
                }
                return updateCornerByCornerSetting.copy(cornerByCornerSetting);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final CornerByCornerSetting getCornerByCornerSetting() {
                return this.cornerByCornerSetting;
            }

            public final UpdateCornerByCornerSetting copy(CornerByCornerSetting cornerByCornerSetting) {
                Intrinsics.checkNotNullParameter(cornerByCornerSetting, "cornerByCornerSetting");
                return new UpdateCornerByCornerSetting(cornerByCornerSetting);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UpdateCornerByCornerSetting) && Intrinsics.areEqual(this.cornerByCornerSetting, ((UpdateCornerByCornerSetting) other).cornerByCornerSetting);
            }

            public int hashCode() {
                return this.cornerByCornerSetting.hashCode();
            }

            public String toString() {
                return "UpdateCornerByCornerSetting(cornerByCornerSetting=" + this.cornerByCornerSetting + Constants.CLOSER;
            }

            public UpdateCornerByCornerSetting(CornerByCornerSetting cornerByCornerSetting) {
                Intrinsics.checkNotNullParameter(cornerByCornerSetting, "cornerByCornerSetting");
                this.cornerByCornerSetting = cornerByCornerSetting;
            }

            public final CornerByCornerSetting getCornerByCornerSetting() {
                return this.cornerByCornerSetting;
            }
        }

        /* JADX INFO: compiled from: CircuitSettingContract.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event$SaveAndPushChanges;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class SaveAndPushChanges implements Event {
            private final Context context;

            public static /* synthetic */ SaveAndPushChanges copy$default(SaveAndPushChanges saveAndPushChanges, Context context, int i, Object obj) {
                if ((i & 1) != 0) {
                    context = saveAndPushChanges.context;
                }
                return saveAndPushChanges.copy(context);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Context getContext() {
                return this.context;
            }

            public final SaveAndPushChanges copy(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new SaveAndPushChanges(context);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SaveAndPushChanges) && Intrinsics.areEqual(this.context, ((SaveAndPushChanges) other).context);
            }

            public int hashCode() {
                return this.context.hashCode();
            }

            public String toString() {
                return "SaveAndPushChanges(context=" + this.context + Constants.CLOSER;
            }

            public SaveAndPushChanges(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.context = context;
            }

            public final Context getContext() {
                return this.context;
            }
        }

        /* JADX INFO: compiled from: CircuitSettingContract.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event$SaveChanges;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event;", "isForceSave", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class SaveChanges implements Event {
            private final boolean isForceSave;

            public SaveChanges() {
                this(false, 1, null);
            }

            public static /* synthetic */ SaveChanges copy$default(SaveChanges saveChanges, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = saveChanges.isForceSave;
                }
                return saveChanges.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsForceSave() {
                return this.isForceSave;
            }

            public final SaveChanges copy(boolean isForceSave) {
                return new SaveChanges(isForceSave);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SaveChanges) && this.isForceSave == ((SaveChanges) other).isForceSave;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isForceSave);
            }

            public String toString() {
                return "SaveChanges(isForceSave=" + this.isForceSave + Constants.CLOSER;
            }

            public SaveChanges(boolean z) {
                this.isForceSave = z;
            }

            public /* synthetic */ SaveChanges(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? false : z);
            }

            public final boolean isForceSave() {
                return this.isForceSave;
            }
        }

        /* JADX INFO: compiled from: CircuitSettingContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event$CompareSettingsBeforeExit;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class CompareSettingsBeforeExit implements Event {
            public static final CompareSettingsBeforeExit INSTANCE = new CompareSettingsBeforeExit();

            private CompareSettingsBeforeExit() {
            }
        }

        /* JADX INFO: compiled from: CircuitSettingContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event$FetchSettingsAccess;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$Event;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class FetchSettingsAccess implements Event {
            public static final FetchSettingsAccess INSTANCE = new FetchSettingsAccess();

            private FetchSettingsAccess() {
            }
        }
    }

    /* JADX INFO: compiled from: CircuitSettingContract.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$State;", "", "loading", "", "circuitDetail", "Lcom/piaggio/bike/data/model/CircuitDetail;", "cornerByCornerSetting", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "showRacePackSettings", "showSuspensionPackSettings", "<init>", "(ZLcom/piaggio/bike/data/model/CircuitDetail;Lcom/piaggio/bike/data/model/CornerByCornerSetting;ZZ)V", "getLoading", "()Z", "getCircuitDetail", "()Lcom/piaggio/bike/data/model/CircuitDetail;", "getCornerByCornerSetting", "()Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "getShowRacePackSettings", "getShowSuspensionPackSettings", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class State {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final CircuitDetail circuitDetail;
        private final CornerByCornerSetting cornerByCornerSetting;
        private final boolean loading;
        private final boolean showRacePackSettings;
        private final boolean showSuspensionPackSettings;

        public static /* synthetic */ State copy$default(State state, boolean z, CircuitDetail circuitDetail, CornerByCornerSetting cornerByCornerSetting, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = state.loading;
            }
            if ((i & 2) != 0) {
                circuitDetail = state.circuitDetail;
            }
            if ((i & 4) != 0) {
                cornerByCornerSetting = state.cornerByCornerSetting;
            }
            if ((i & 8) != 0) {
                z2 = state.showRacePackSettings;
            }
            if ((i & 16) != 0) {
                z3 = state.showSuspensionPackSettings;
            }
            boolean z4 = z3;
            CornerByCornerSetting cornerByCornerSetting2 = cornerByCornerSetting;
            return state.copy(z, circuitDetail, cornerByCornerSetting2, z2, z4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CircuitDetail getCircuitDetail() {
            return this.circuitDetail;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final CornerByCornerSetting getCornerByCornerSetting() {
            return this.cornerByCornerSetting;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getShowRacePackSettings() {
            return this.showRacePackSettings;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getShowSuspensionPackSettings() {
            return this.showSuspensionPackSettings;
        }

        public final State copy(boolean loading, CircuitDetail circuitDetail, CornerByCornerSetting cornerByCornerSetting, boolean showRacePackSettings, boolean showSuspensionPackSettings) {
            return new State(loading, circuitDetail, cornerByCornerSetting, showRacePackSettings, showSuspensionPackSettings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return this.loading == state.loading && Intrinsics.areEqual(this.circuitDetail, state.circuitDetail) && Intrinsics.areEqual(this.cornerByCornerSetting, state.cornerByCornerSetting) && this.showRacePackSettings == state.showRacePackSettings && this.showSuspensionPackSettings == state.showSuspensionPackSettings;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.loading) * 31;
            CircuitDetail circuitDetail = this.circuitDetail;
            int iHashCode2 = (iHashCode + (circuitDetail == null ? 0 : circuitDetail.hashCode())) * 31;
            CornerByCornerSetting cornerByCornerSetting = this.cornerByCornerSetting;
            return ((((iHashCode2 + (cornerByCornerSetting != null ? cornerByCornerSetting.hashCode() : 0)) * 31) + Boolean.hashCode(this.showRacePackSettings)) * 31) + Boolean.hashCode(this.showSuspensionPackSettings);
        }

        public String toString() {
            return "State(loading=" + this.loading + ", circuitDetail=" + this.circuitDetail + ", cornerByCornerSetting=" + this.cornerByCornerSetting + ", showRacePackSettings=" + this.showRacePackSettings + ", showSuspensionPackSettings=" + this.showSuspensionPackSettings + Constants.CLOSER;
        }

        public State(boolean z, CircuitDetail circuitDetail, CornerByCornerSetting cornerByCornerSetting, boolean z2, boolean z3) {
            this.loading = z;
            this.circuitDetail = circuitDetail;
            this.cornerByCornerSetting = cornerByCornerSetting;
            this.showRacePackSettings = z2;
            this.showSuspensionPackSettings = z3;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        public final CircuitDetail getCircuitDetail() {
            return this.circuitDetail;
        }

        public final CornerByCornerSetting getCornerByCornerSetting() {
            return this.cornerByCornerSetting;
        }

        public final boolean getShowRacePackSettings() {
            return this.showRacePackSettings;
        }

        public final boolean getShowSuspensionPackSettings() {
            return this.showSuspensionPackSettings;
        }

        /* JADX INFO: compiled from: CircuitSettingContract.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$State$Companion;", "", "<init>", "()V", "idle", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$State;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final State idle() {
                return new State(false, null, null, false, false);
            }
        }
    }

    /* JADX INFO: compiled from: CircuitSettingContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$SideEffect;", "", "SaveChangesSuccess", "SaveAndPushSuccess", "SaveAndPushFail", "NameNotChangeError", "SettingsSaved", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$SideEffect$NameNotChangeError;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$SideEffect$SaveAndPushFail;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$SideEffect$SaveAndPushSuccess;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$SideEffect$SaveChangesSuccess;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$SideEffect$SettingsSaved;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface SideEffect {

        /* JADX INFO: compiled from: CircuitSettingContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$SideEffect$SaveChangesSuccess;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$SideEffect;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class SaveChangesSuccess implements SideEffect {
            public static final SaveChangesSuccess INSTANCE = new SaveChangesSuccess();

            private SaveChangesSuccess() {
            }
        }

        /* JADX INFO: compiled from: CircuitSettingContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$SideEffect$SaveAndPushSuccess;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$SideEffect;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class SaveAndPushSuccess implements SideEffect {
            public static final SaveAndPushSuccess INSTANCE = new SaveAndPushSuccess();

            private SaveAndPushSuccess() {
            }
        }

        /* JADX INFO: compiled from: CircuitSettingContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$SideEffect$SaveAndPushFail;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$SideEffect;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class SaveAndPushFail implements SideEffect {
            public static final SaveAndPushFail INSTANCE = new SaveAndPushFail();

            private SaveAndPushFail() {
            }
        }

        /* JADX INFO: compiled from: CircuitSettingContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$SideEffect$NameNotChangeError;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$SideEffect;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class NameNotChangeError implements SideEffect {
            public static final NameNotChangeError INSTANCE = new NameNotChangeError();

            private NameNotChangeError() {
            }
        }

        /* JADX INFO: compiled from: CircuitSettingContract.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$SideEffect$SettingsSaved;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/CircuitSettingContract$SideEffect;", "isSaved", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class SettingsSaved implements SideEffect {
            private final boolean isSaved;

            public static /* synthetic */ SettingsSaved copy$default(SettingsSaved settingsSaved, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = settingsSaved.isSaved;
                }
                return settingsSaved.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsSaved() {
                return this.isSaved;
            }

            public final SettingsSaved copy(boolean isSaved) {
                return new SettingsSaved(isSaved);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SettingsSaved) && this.isSaved == ((SettingsSaved) other).isSaved;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isSaved);
            }

            public String toString() {
                return "SettingsSaved(isSaved=" + this.isSaved + Constants.CLOSER;
            }

            public SettingsSaved(boolean z) {
                this.isSaved = z;
            }

            public final boolean isSaved() {
                return this.isSaved;
            }
        }
    }
}
