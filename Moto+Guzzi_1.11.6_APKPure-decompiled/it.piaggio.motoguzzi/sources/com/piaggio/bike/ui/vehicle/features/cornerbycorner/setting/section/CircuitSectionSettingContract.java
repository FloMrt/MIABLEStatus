package com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section;

import com.piaggio.bike.data.model.CircuitDetail;
import com.piaggio.bike.data.model.CornerByCornerParameterType;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CircuitSectionSettingContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingContract;", "", "Event", "State", "SideEffect", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CircuitSectionSettingContract {

    /* JADX INFO: compiled from: CircuitSectionSettingContract.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bv\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingContract$SideEffect;", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface SideEffect {
    }

    /* JADX INFO: compiled from: CircuitSectionSettingContract.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingContract$Event;", "", "FetchCircuitDetail", "FetchSettingsToHide", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingContract$Event$FetchCircuitDetail;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingContract$Event$FetchSettingsToHide;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Event {

        /* JADX INFO: compiled from: CircuitSectionSettingContract.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingContract$Event$FetchCircuitDetail;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingContract$Event;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class FetchCircuitDetail implements Event {
            private final String id;

            public static /* synthetic */ FetchCircuitDetail copy$default(FetchCircuitDetail fetchCircuitDetail, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = fetchCircuitDetail.id;
                }
                return fetchCircuitDetail.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            public final FetchCircuitDetail copy(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                return new FetchCircuitDetail(id);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FetchCircuitDetail) && Intrinsics.areEqual(this.id, ((FetchCircuitDetail) other).id);
            }

            public int hashCode() {
                return this.id.hashCode();
            }

            public String toString() {
                return "FetchCircuitDetail(id=" + this.id + Constants.CLOSER;
            }

            public FetchCircuitDetail(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                this.id = id;
            }

            public final String getId() {
                return this.id;
            }
        }

        /* JADX INFO: compiled from: CircuitSectionSettingContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingContract$Event$FetchSettingsToHide;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingContract$Event;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class FetchSettingsToHide implements Event {
            public static final FetchSettingsToHide INSTANCE = new FetchSettingsToHide();

            private FetchSettingsToHide() {
            }
        }
    }

    /* JADX INFO: compiled from: CircuitSectionSettingContract.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingContract$State;", "", "loading", "", "circuitDetail", "Lcom/piaggio/bike/data/model/CircuitDetail;", "settingsToHide", "", "Lcom/piaggio/bike/data/model/CornerByCornerParameterType;", "<init>", "(ZLcom/piaggio/bike/data/model/CircuitDetail;Ljava/util/List;)V", "getLoading", "()Z", "getCircuitDetail", "()Lcom/piaggio/bike/data/model/CircuitDetail;", "getSettingsToHide", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class State {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final CircuitDetail circuitDetail;
        private final boolean loading;
        private final List<CornerByCornerParameterType> settingsToHide;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ State copy$default(State state, boolean z, CircuitDetail circuitDetail, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = state.loading;
            }
            if ((i & 2) != 0) {
                circuitDetail = state.circuitDetail;
            }
            if ((i & 4) != 0) {
                list = state.settingsToHide;
            }
            return state.copy(z, circuitDetail, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CircuitDetail getCircuitDetail() {
            return this.circuitDetail;
        }

        public final List<CornerByCornerParameterType> component3() {
            return this.settingsToHide;
        }

        public final State copy(boolean loading, CircuitDetail circuitDetail, List<? extends CornerByCornerParameterType> settingsToHide) {
            Intrinsics.checkNotNullParameter(settingsToHide, "settingsToHide");
            return new State(loading, circuitDetail, settingsToHide);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return this.loading == state.loading && Intrinsics.areEqual(this.circuitDetail, state.circuitDetail) && Intrinsics.areEqual(this.settingsToHide, state.settingsToHide);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.loading) * 31;
            CircuitDetail circuitDetail = this.circuitDetail;
            return ((iHashCode + (circuitDetail == null ? 0 : circuitDetail.hashCode())) * 31) + this.settingsToHide.hashCode();
        }

        public String toString() {
            return "State(loading=" + this.loading + ", circuitDetail=" + this.circuitDetail + ", settingsToHide=" + this.settingsToHide + Constants.CLOSER;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public State(boolean z, CircuitDetail circuitDetail, List<? extends CornerByCornerParameterType> settingsToHide) {
            Intrinsics.checkNotNullParameter(settingsToHide, "settingsToHide");
            this.loading = z;
            this.circuitDetail = circuitDetail;
            this.settingsToHide = settingsToHide;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        public final CircuitDetail getCircuitDetail() {
            return this.circuitDetail;
        }

        public final List<CornerByCornerParameterType> getSettingsToHide() {
            return this.settingsToHide;
        }

        /* JADX INFO: compiled from: CircuitSectionSettingContract.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingContract$State$Companion;", "", "<init>", "()V", "idle", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/CircuitSectionSettingContract$State;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final State idle() {
                return new State(false, null, CollectionsKt.emptyList());
            }
        }
    }
}
