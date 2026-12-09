package com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits;

import com.google.android.gms.actions.SearchIntents;
import com.piaggio.bike.data.model.Circuit;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CircuitsContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract;", "", "Event", "State", "SideEffect", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CircuitsContract {

    /* JADX INFO: compiled from: CircuitsContract.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract$Event;", "", "LoadCircuits", "FetchCircuitDetail", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract$Event$FetchCircuitDetail;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract$Event$LoadCircuits;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Event {

        /* JADX INFO: compiled from: CircuitsContract.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract$Event$LoadCircuits;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract$Event;", SearchIntents.EXTRA_QUERY, "", "<init>", "(Ljava/lang/String;)V", "getQuery", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class LoadCircuits implements Event {
            private final String query;

            /* JADX WARN: Multi-variable type inference failed */
            public LoadCircuits() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            public static /* synthetic */ LoadCircuits copy$default(LoadCircuits loadCircuits, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = loadCircuits.query;
                }
                return loadCircuits.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getQuery() {
                return this.query;
            }

            public final LoadCircuits copy(String query) {
                return new LoadCircuits(query);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LoadCircuits) && Intrinsics.areEqual(this.query, ((LoadCircuits) other).query);
            }

            public int hashCode() {
                String str = this.query;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return "LoadCircuits(query=" + this.query + Constants.CLOSER;
            }

            public LoadCircuits(String str) {
                this.query = str;
            }

            public /* synthetic */ LoadCircuits(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str);
            }

            public final String getQuery() {
                return this.query;
            }
        }

        /* JADX INFO: compiled from: CircuitsContract.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract$Event$FetchCircuitDetail;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract$Event;", "circuitId", "", "<init>", "(Ljava/lang/String;)V", "getCircuitId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class FetchCircuitDetail implements Event {
            private final String circuitId;

            public static /* synthetic */ FetchCircuitDetail copy$default(FetchCircuitDetail fetchCircuitDetail, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = fetchCircuitDetail.circuitId;
                }
                return fetchCircuitDetail.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCircuitId() {
                return this.circuitId;
            }

            public final FetchCircuitDetail copy(String circuitId) {
                Intrinsics.checkNotNullParameter(circuitId, "circuitId");
                return new FetchCircuitDetail(circuitId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FetchCircuitDetail) && Intrinsics.areEqual(this.circuitId, ((FetchCircuitDetail) other).circuitId);
            }

            public int hashCode() {
                return this.circuitId.hashCode();
            }

            public String toString() {
                return "FetchCircuitDetail(circuitId=" + this.circuitId + Constants.CLOSER;
            }

            public FetchCircuitDetail(String circuitId) {
                Intrinsics.checkNotNullParameter(circuitId, "circuitId");
                this.circuitId = circuitId;
            }

            public final String getCircuitId() {
                return this.circuitId;
            }
        }
    }

    /* JADX INFO: compiled from: CircuitsContract.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract$State;", "", "loading", "", "circuits", "", "Lcom/piaggio/bike/data/model/Circuit;", "<init>", "(ZLjava/util/List;)V", "getLoading", "()Z", "getCircuits", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class State {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final List<Circuit> circuits;
        private final boolean loading;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ State copy$default(State state, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = state.loading;
            }
            if ((i & 2) != 0) {
                list = state.circuits;
            }
            return state.copy(z, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        public final List<Circuit> component2() {
            return this.circuits;
        }

        public final State copy(boolean loading, List<Circuit> circuits) {
            Intrinsics.checkNotNullParameter(circuits, "circuits");
            return new State(loading, circuits);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return this.loading == state.loading && Intrinsics.areEqual(this.circuits, state.circuits);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.loading) * 31) + this.circuits.hashCode();
        }

        public String toString() {
            return "State(loading=" + this.loading + ", circuits=" + this.circuits + Constants.CLOSER;
        }

        public State(boolean z, List<Circuit> circuits) {
            Intrinsics.checkNotNullParameter(circuits, "circuits");
            this.loading = z;
            this.circuits = circuits;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        public final List<Circuit> getCircuits() {
            return this.circuits;
        }

        /* JADX INFO: compiled from: CircuitsContract.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract$State$Companion;", "", "<init>", "()V", "idle", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract$State;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final State idle() {
                return new State(false, CollectionsKt.emptyList());
            }
        }
    }

    /* JADX INFO: compiled from: CircuitsContract.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract$SideEffect;", "", "OpenCircuitDetail", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract$SideEffect$OpenCircuitDetail;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface SideEffect {

        /* JADX INFO: compiled from: CircuitsContract.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract$SideEffect$OpenCircuitDetail;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsContract$SideEffect;", "data", "Lcom/piaggio/bike/data/model/Circuit;", "<init>", "(Lcom/piaggio/bike/data/model/Circuit;)V", "getData", "()Lcom/piaggio/bike/data/model/Circuit;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class OpenCircuitDetail implements SideEffect {
            private final Circuit data;

            public static /* synthetic */ OpenCircuitDetail copy$default(OpenCircuitDetail openCircuitDetail, Circuit circuit, int i, Object obj) {
                if ((i & 1) != 0) {
                    circuit = openCircuitDetail.data;
                }
                return openCircuitDetail.copy(circuit);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Circuit getData() {
                return this.data;
            }

            public final OpenCircuitDetail copy(Circuit data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return new OpenCircuitDetail(data);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OpenCircuitDetail) && Intrinsics.areEqual(this.data, ((OpenCircuitDetail) other).data);
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            public String toString() {
                return "OpenCircuitDetail(data=" + this.data + Constants.CLOSER;
            }

            public OpenCircuitDetail(Circuit data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.data = data;
            }

            public final Circuit getData() {
                return this.data;
            }
        }
    }
}
