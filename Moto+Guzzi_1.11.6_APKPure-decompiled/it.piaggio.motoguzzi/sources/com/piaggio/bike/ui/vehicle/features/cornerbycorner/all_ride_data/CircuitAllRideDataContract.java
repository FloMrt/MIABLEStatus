package com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data;

import com.facebook.share.internal.ShareInternalUtility;
import com.piaggio.bike.data.model.TelemetryFile;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CircuitAllRideDataContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract;", "", "Event", "State", "SideEffect", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CircuitAllRideDataContract {

    /* JADX INFO: compiled from: CircuitAllRideDataContract.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract$Event;", "", "FetchAllTelemetryFiles", "DeleteCircuitTelemetryFile", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract$Event$DeleteCircuitTelemetryFile;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract$Event$FetchAllTelemetryFiles;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Event {

        /* JADX INFO: compiled from: CircuitAllRideDataContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract$Event$FetchAllTelemetryFiles;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract$Event;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class FetchAllTelemetryFiles implements Event {
            public static final FetchAllTelemetryFiles INSTANCE = new FetchAllTelemetryFiles();

            private FetchAllTelemetryFiles() {
            }
        }

        /* JADX INFO: compiled from: CircuitAllRideDataContract.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract$Event$DeleteCircuitTelemetryFile;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract$Event;", ShareInternalUtility.STAGING_PARAM, "Lcom/piaggio/bike/data/model/TelemetryFile;", "<init>", "(Lcom/piaggio/bike/data/model/TelemetryFile;)V", "getFile", "()Lcom/piaggio/bike/data/model/TelemetryFile;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class DeleteCircuitTelemetryFile implements Event {
            private final TelemetryFile file;

            public static /* synthetic */ DeleteCircuitTelemetryFile copy$default(DeleteCircuitTelemetryFile deleteCircuitTelemetryFile, TelemetryFile telemetryFile, int i, Object obj) {
                if ((i & 1) != 0) {
                    telemetryFile = deleteCircuitTelemetryFile.file;
                }
                return deleteCircuitTelemetryFile.copy(telemetryFile);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TelemetryFile getFile() {
                return this.file;
            }

            public final DeleteCircuitTelemetryFile copy(TelemetryFile file) {
                Intrinsics.checkNotNullParameter(file, "file");
                return new DeleteCircuitTelemetryFile(file);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DeleteCircuitTelemetryFile) && Intrinsics.areEqual(this.file, ((DeleteCircuitTelemetryFile) other).file);
            }

            public int hashCode() {
                return this.file.hashCode();
            }

            public String toString() {
                return "DeleteCircuitTelemetryFile(file=" + this.file + Constants.CLOSER;
            }

            public DeleteCircuitTelemetryFile(TelemetryFile file) {
                Intrinsics.checkNotNullParameter(file, "file");
                this.file = file;
            }

            public final TelemetryFile getFile() {
                return this.file;
            }
        }
    }

    /* JADX INFO: compiled from: CircuitAllRideDataContract.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract$State;", "", "loading", "", "telemetryFiles", "", "Lcom/piaggio/bike/data/model/TelemetryFile;", "<init>", "(ZLjava/util/List;)V", "getLoading", "()Z", "getTelemetryFiles", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class State {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final boolean loading;
        private final List<TelemetryFile> telemetryFiles;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ State copy$default(State state, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = state.loading;
            }
            if ((i & 2) != 0) {
                list = state.telemetryFiles;
            }
            return state.copy(z, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        public final List<TelemetryFile> component2() {
            return this.telemetryFiles;
        }

        public final State copy(boolean loading, List<TelemetryFile> telemetryFiles) {
            Intrinsics.checkNotNullParameter(telemetryFiles, "telemetryFiles");
            return new State(loading, telemetryFiles);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return this.loading == state.loading && Intrinsics.areEqual(this.telemetryFiles, state.telemetryFiles);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.loading) * 31) + this.telemetryFiles.hashCode();
        }

        public String toString() {
            return "State(loading=" + this.loading + ", telemetryFiles=" + this.telemetryFiles + Constants.CLOSER;
        }

        public State(boolean z, List<TelemetryFile> telemetryFiles) {
            Intrinsics.checkNotNullParameter(telemetryFiles, "telemetryFiles");
            this.loading = z;
            this.telemetryFiles = telemetryFiles;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        public final List<TelemetryFile> getTelemetryFiles() {
            return this.telemetryFiles;
        }

        /* JADX INFO: compiled from: CircuitAllRideDataContract.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract$State$Companion;", "", "<init>", "()V", "idle", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract$State;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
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

    /* JADX INFO: compiled from: CircuitAllRideDataContract.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract$SideEffect;", "", "ErrorToast", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract$SideEffect$ErrorToast;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface SideEffect {

        /* JADX INFO: compiled from: CircuitAllRideDataContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract$SideEffect$ErrorToast;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataContract$SideEffect;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ErrorToast implements SideEffect {
            public static final ErrorToast INSTANCE = new ErrorToast();

            private ErrorToast() {
            }
        }
    }
}
