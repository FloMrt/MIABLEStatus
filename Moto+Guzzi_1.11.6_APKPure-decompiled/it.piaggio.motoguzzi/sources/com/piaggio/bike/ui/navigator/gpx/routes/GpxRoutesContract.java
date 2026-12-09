package com.piaggio.bike.ui.navigator.gpx.routes;

import com.piaggio.bike.data.gpx.model.Route;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GpxRoutesContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract;", "", "<init>", "()V", "Command", "State", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GpxRoutesContract {

    /* JADX INFO: compiled from: GpxRoutesContract.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$Command;", "", "UpdateIndex", "LoadRoutes", "Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$Command$LoadRoutes;", "Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$Command$UpdateIndex;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Command {

        /* JADX INFO: compiled from: GpxRoutesContract.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$Command$UpdateIndex;", "Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$Command;", "fromPosition", "", "toPosition", "<init>", "(II)V", "getFromPosition", "()I", "getToPosition", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class UpdateIndex implements Command {
            private final int fromPosition;
            private final int toPosition;

            public UpdateIndex(int i, int i2) {
                this.fromPosition = i;
                this.toPosition = i2;
            }

            public final int getFromPosition() {
                return this.fromPosition;
            }

            public final int getToPosition() {
                return this.toPosition;
            }
        }

        /* JADX INFO: compiled from: GpxRoutesContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$Command$LoadRoutes;", "Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$Command;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class LoadRoutes implements Command {
            public static final LoadRoutes INSTANCE = new LoadRoutes();

            private LoadRoutes() {
            }
        }
    }

    /* JADX INFO: compiled from: GpxRoutesContract.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$State;", "", "Idle", "RoutesState", "Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$State$Idle;", "Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$State$RoutesState;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface State {

        /* JADX INFO: compiled from: GpxRoutesContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$State$Idle;", "Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$State;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Idle implements State {
            public static final Idle INSTANCE = new Idle();

            private Idle() {
            }
        }

        /* JADX INFO: compiled from: GpxRoutesContract.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$State$RoutesState;", "Lcom/piaggio/bike/ui/navigator/gpx/routes/GpxRoutesContract$State;", "data", "", "Lcom/piaggio/bike/data/gpx/model/Route;", "<init>", "(Ljava/util/List;)V", "getData", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class RoutesState implements State {
            private final List<Route> data;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ RoutesState copy$default(RoutesState routesState, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = routesState.data;
                }
                return routesState.copy(list);
            }

            public final List<Route> component1() {
                return this.data;
            }

            public final RoutesState copy(List<Route> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return new RoutesState(data);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RoutesState) && Intrinsics.areEqual(this.data, ((RoutesState) other).data);
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            public String toString() {
                return "RoutesState(data=" + this.data + Constants.CLOSER;
            }

            public RoutesState(List<Route> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.data = data;
            }

            public final List<Route> getData() {
                return this.data;
            }
        }
    }
}
