package com.piaggio.bike.ui.vehicle.features.cornerbycorner.detail;

import android.content.Context;
import com.facebook.share.internal.ShareInternalUtility;
import com.piaggio.bike.data.model.CircuitDetail;
import com.piaggio.bike.data.model.CornerByCornerSetting;
import com.piaggio.bike.data.model.LapTime;
import com.piaggio.bike.data.model.TelemetryFile;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: CircuitDetailContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract;", "", "Event", "State", "SideEffect", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CircuitDetailContract {

    /* JADX INFO: compiled from: CircuitDetailContract.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\f\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u0082\u0001\f\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event;", "", "FetchCircuitDetail", "FetchCircuitSettings", "DeleteCircuitSetting", "GenerateDefaultCircuitSetting", "HighlightPushedSetting", "PushDefaultSettings", "FetchCircuitLapTimes", "SortHistoryByDate", "SortHistoryByBestTime", "DeleteHistory", "FetchCircuitTelemetryFiles", "DeleteCircuitTelemetryFile", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$DeleteCircuitSetting;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$DeleteCircuitTelemetryFile;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$DeleteHistory;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$FetchCircuitDetail;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$FetchCircuitLapTimes;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$FetchCircuitSettings;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$FetchCircuitTelemetryFiles;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$GenerateDefaultCircuitSetting;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$HighlightPushedSetting;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$PushDefaultSettings;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$SortHistoryByBestTime;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$SortHistoryByDate;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Event {

        /* JADX INFO: compiled from: CircuitDetailContract.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$FetchCircuitDetail;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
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

        /* JADX INFO: compiled from: CircuitDetailContract.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$FetchCircuitSettings;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class FetchCircuitSettings implements Event {
            private final String id;

            public static /* synthetic */ FetchCircuitSettings copy$default(FetchCircuitSettings fetchCircuitSettings, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = fetchCircuitSettings.id;
                }
                return fetchCircuitSettings.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            public final FetchCircuitSettings copy(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                return new FetchCircuitSettings(id);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FetchCircuitSettings) && Intrinsics.areEqual(this.id, ((FetchCircuitSettings) other).id);
            }

            public int hashCode() {
                return this.id.hashCode();
            }

            public String toString() {
                return "FetchCircuitSettings(id=" + this.id + Constants.CLOSER;
            }

            public FetchCircuitSettings(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                this.id = id;
            }

            public final String getId() {
                return this.id;
            }
        }

        /* JADX INFO: compiled from: CircuitDetailContract.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$DeleteCircuitSetting;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class DeleteCircuitSetting implements Event {
            private final String id;

            public static /* synthetic */ DeleteCircuitSetting copy$default(DeleteCircuitSetting deleteCircuitSetting, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = deleteCircuitSetting.id;
                }
                return deleteCircuitSetting.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            public final DeleteCircuitSetting copy(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                return new DeleteCircuitSetting(id);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DeleteCircuitSetting) && Intrinsics.areEqual(this.id, ((DeleteCircuitSetting) other).id);
            }

            public int hashCode() {
                return this.id.hashCode();
            }

            public String toString() {
                return "DeleteCircuitSetting(id=" + this.id + Constants.CLOSER;
            }

            public DeleteCircuitSetting(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                this.id = id;
            }

            public final String getId() {
                return this.id;
            }
        }

        /* JADX INFO: compiled from: CircuitDetailContract.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$GenerateDefaultCircuitSetting;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event;", "circuitName", "", "<init>", "(Ljava/lang/String;)V", "getCircuitName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class GenerateDefaultCircuitSetting implements Event {
            private final String circuitName;

            public static /* synthetic */ GenerateDefaultCircuitSetting copy$default(GenerateDefaultCircuitSetting generateDefaultCircuitSetting, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = generateDefaultCircuitSetting.circuitName;
                }
                return generateDefaultCircuitSetting.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCircuitName() {
                return this.circuitName;
            }

            public final GenerateDefaultCircuitSetting copy(String circuitName) {
                Intrinsics.checkNotNullParameter(circuitName, "circuitName");
                return new GenerateDefaultCircuitSetting(circuitName);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof GenerateDefaultCircuitSetting) && Intrinsics.areEqual(this.circuitName, ((GenerateDefaultCircuitSetting) other).circuitName);
            }

            public int hashCode() {
                return this.circuitName.hashCode();
            }

            public String toString() {
                return "GenerateDefaultCircuitSetting(circuitName=" + this.circuitName + Constants.CLOSER;
            }

            public GenerateDefaultCircuitSetting(String circuitName) {
                Intrinsics.checkNotNullParameter(circuitName, "circuitName");
                this.circuitName = circuitName;
            }

            public final String getCircuitName() {
                return this.circuitName;
            }
        }

        /* JADX INFO: compiled from: CircuitDetailContract.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$HighlightPushedSetting;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event;", "settingId", "", "<init>", "(Ljava/lang/String;)V", "getSettingId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class HighlightPushedSetting implements Event {
            private final String settingId;

            public static /* synthetic */ HighlightPushedSetting copy$default(HighlightPushedSetting highlightPushedSetting, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = highlightPushedSetting.settingId;
                }
                return highlightPushedSetting.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSettingId() {
                return this.settingId;
            }

            public final HighlightPushedSetting copy(String settingId) {
                Intrinsics.checkNotNullParameter(settingId, "settingId");
                return new HighlightPushedSetting(settingId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof HighlightPushedSetting) && Intrinsics.areEqual(this.settingId, ((HighlightPushedSetting) other).settingId);
            }

            public int hashCode() {
                return this.settingId.hashCode();
            }

            public String toString() {
                return "HighlightPushedSetting(settingId=" + this.settingId + Constants.CLOSER;
            }

            public HighlightPushedSetting(String settingId) {
                Intrinsics.checkNotNullParameter(settingId, "settingId");
                this.settingId = settingId;
            }

            public final String getSettingId() {
                return this.settingId;
            }
        }

        /* JADX INFO: compiled from: CircuitDetailContract.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$PushDefaultSettings;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class PushDefaultSettings implements Event {
            private final Context context;

            public static /* synthetic */ PushDefaultSettings copy$default(PushDefaultSettings pushDefaultSettings, Context context, int i, Object obj) {
                if ((i & 1) != 0) {
                    context = pushDefaultSettings.context;
                }
                return pushDefaultSettings.copy(context);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Context getContext() {
                return this.context;
            }

            public final PushDefaultSettings copy(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new PushDefaultSettings(context);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PushDefaultSettings) && Intrinsics.areEqual(this.context, ((PushDefaultSettings) other).context);
            }

            public int hashCode() {
                return this.context.hashCode();
            }

            public String toString() {
                return "PushDefaultSettings(context=" + this.context + Constants.CLOSER;
            }

            public PushDefaultSettings(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.context = context;
            }

            public final Context getContext() {
                return this.context;
            }
        }

        /* JADX INFO: compiled from: CircuitDetailContract.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$FetchCircuitLapTimes;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event;", "circuitName", "", "<init>", "(Ljava/lang/String;)V", "getCircuitName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class FetchCircuitLapTimes implements Event {
            private final String circuitName;

            public static /* synthetic */ FetchCircuitLapTimes copy$default(FetchCircuitLapTimes fetchCircuitLapTimes, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = fetchCircuitLapTimes.circuitName;
                }
                return fetchCircuitLapTimes.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCircuitName() {
                return this.circuitName;
            }

            public final FetchCircuitLapTimes copy(String circuitName) {
                Intrinsics.checkNotNullParameter(circuitName, "circuitName");
                return new FetchCircuitLapTimes(circuitName);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FetchCircuitLapTimes) && Intrinsics.areEqual(this.circuitName, ((FetchCircuitLapTimes) other).circuitName);
            }

            public int hashCode() {
                return this.circuitName.hashCode();
            }

            public String toString() {
                return "FetchCircuitLapTimes(circuitName=" + this.circuitName + Constants.CLOSER;
            }

            public FetchCircuitLapTimes(String circuitName) {
                Intrinsics.checkNotNullParameter(circuitName, "circuitName");
                this.circuitName = circuitName;
            }

            public final String getCircuitName() {
                return this.circuitName;
            }
        }

        /* JADX INFO: compiled from: CircuitDetailContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$SortHistoryByDate;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class SortHistoryByDate implements Event {
            public static final SortHistoryByDate INSTANCE = new SortHistoryByDate();

            private SortHistoryByDate() {
            }
        }

        /* JADX INFO: compiled from: CircuitDetailContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$SortHistoryByBestTime;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class SortHistoryByBestTime implements Event {
            public static final SortHistoryByBestTime INSTANCE = new SortHistoryByBestTime();

            private SortHistoryByBestTime() {
            }
        }

        /* JADX INFO: compiled from: CircuitDetailContract.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$DeleteHistory;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class DeleteHistory implements Event {
            private final String id;

            public static /* synthetic */ DeleteHistory copy$default(DeleteHistory deleteHistory, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = deleteHistory.id;
                }
                return deleteHistory.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            public final DeleteHistory copy(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                return new DeleteHistory(id);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DeleteHistory) && Intrinsics.areEqual(this.id, ((DeleteHistory) other).id);
            }

            public int hashCode() {
                return this.id.hashCode();
            }

            public String toString() {
                return "DeleteHistory(id=" + this.id + Constants.CLOSER;
            }

            public DeleteHistory(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                this.id = id;
            }

            public final String getId() {
                return this.id;
            }
        }

        /* JADX INFO: compiled from: CircuitDetailContract.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$FetchCircuitTelemetryFiles;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class FetchCircuitTelemetryFiles implements Event {
            private final String id;

            public static /* synthetic */ FetchCircuitTelemetryFiles copy$default(FetchCircuitTelemetryFiles fetchCircuitTelemetryFiles, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = fetchCircuitTelemetryFiles.id;
                }
                return fetchCircuitTelemetryFiles.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            public final FetchCircuitTelemetryFiles copy(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                return new FetchCircuitTelemetryFiles(id);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FetchCircuitTelemetryFiles) && Intrinsics.areEqual(this.id, ((FetchCircuitTelemetryFiles) other).id);
            }

            public int hashCode() {
                return this.id.hashCode();
            }

            public String toString() {
                return "FetchCircuitTelemetryFiles(id=" + this.id + Constants.CLOSER;
            }

            public FetchCircuitTelemetryFiles(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
                this.id = id;
            }

            public final String getId() {
                return this.id;
            }
        }

        /* JADX INFO: compiled from: CircuitDetailContract.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event$DeleteCircuitTelemetryFile;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$Event;", ShareInternalUtility.STAGING_PARAM, "Lcom/piaggio/bike/data/model/TelemetryFile;", "<init>", "(Lcom/piaggio/bike/data/model/TelemetryFile;)V", "getFile", "()Lcom/piaggio/bike/data/model/TelemetryFile;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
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

    /* JADX INFO: compiled from: CircuitDetailContract.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001#BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007HÆ\u0003JO\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u0006$"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$State;", "", "loading", "", "circuitDetail", "Lcom/piaggio/bike/data/model/CircuitDetail;", "circuitSettings", "", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "circuitLapTimes", "Lcom/piaggio/bike/data/model/LapTime;", "circuitTelemetryFiles", "Lcom/piaggio/bike/data/model/TelemetryFile;", "<init>", "(ZLcom/piaggio/bike/data/model/CircuitDetail;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getLoading", "()Z", "getCircuitDetail", "()Lcom/piaggio/bike/data/model/CircuitDetail;", "getCircuitSettings", "()Ljava/util/List;", "getCircuitLapTimes", "getCircuitTelemetryFiles", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class State {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final CircuitDetail circuitDetail;
        private final List<LapTime> circuitLapTimes;
        private final List<CornerByCornerSetting> circuitSettings;
        private final List<TelemetryFile> circuitTelemetryFiles;
        private final boolean loading;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ State copy$default(State state, boolean z, CircuitDetail circuitDetail, List list, List list2, List list3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = state.loading;
            }
            if ((i & 2) != 0) {
                circuitDetail = state.circuitDetail;
            }
            if ((i & 4) != 0) {
                list = state.circuitSettings;
            }
            if ((i & 8) != 0) {
                list2 = state.circuitLapTimes;
            }
            if ((i & 16) != 0) {
                list3 = state.circuitTelemetryFiles;
            }
            List list4 = list3;
            List list5 = list;
            return state.copy(z, circuitDetail, list5, list2, list4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CircuitDetail getCircuitDetail() {
            return this.circuitDetail;
        }

        public final List<CornerByCornerSetting> component3() {
            return this.circuitSettings;
        }

        public final List<LapTime> component4() {
            return this.circuitLapTimes;
        }

        public final List<TelemetryFile> component5() {
            return this.circuitTelemetryFiles;
        }

        public final State copy(boolean loading, CircuitDetail circuitDetail, List<CornerByCornerSetting> circuitSettings, List<LapTime> circuitLapTimes, List<TelemetryFile> circuitTelemetryFiles) {
            Intrinsics.checkNotNullParameter(circuitSettings, "circuitSettings");
            Intrinsics.checkNotNullParameter(circuitLapTimes, "circuitLapTimes");
            Intrinsics.checkNotNullParameter(circuitTelemetryFiles, "circuitTelemetryFiles");
            return new State(loading, circuitDetail, circuitSettings, circuitLapTimes, circuitTelemetryFiles);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return this.loading == state.loading && Intrinsics.areEqual(this.circuitDetail, state.circuitDetail) && Intrinsics.areEqual(this.circuitSettings, state.circuitSettings) && Intrinsics.areEqual(this.circuitLapTimes, state.circuitLapTimes) && Intrinsics.areEqual(this.circuitTelemetryFiles, state.circuitTelemetryFiles);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.loading) * 31;
            CircuitDetail circuitDetail = this.circuitDetail;
            return ((((((iHashCode + (circuitDetail == null ? 0 : circuitDetail.hashCode())) * 31) + this.circuitSettings.hashCode()) * 31) + this.circuitLapTimes.hashCode()) * 31) + this.circuitTelemetryFiles.hashCode();
        }

        public String toString() {
            return "State(loading=" + this.loading + ", circuitDetail=" + this.circuitDetail + ", circuitSettings=" + this.circuitSettings + ", circuitLapTimes=" + this.circuitLapTimes + ", circuitTelemetryFiles=" + this.circuitTelemetryFiles + Constants.CLOSER;
        }

        public State(boolean z, CircuitDetail circuitDetail, List<CornerByCornerSetting> circuitSettings, List<LapTime> circuitLapTimes, List<TelemetryFile> circuitTelemetryFiles) {
            Intrinsics.checkNotNullParameter(circuitSettings, "circuitSettings");
            Intrinsics.checkNotNullParameter(circuitLapTimes, "circuitLapTimes");
            Intrinsics.checkNotNullParameter(circuitTelemetryFiles, "circuitTelemetryFiles");
            this.loading = z;
            this.circuitDetail = circuitDetail;
            this.circuitSettings = circuitSettings;
            this.circuitLapTimes = circuitLapTimes;
            this.circuitTelemetryFiles = circuitTelemetryFiles;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        public final CircuitDetail getCircuitDetail() {
            return this.circuitDetail;
        }

        public final List<CornerByCornerSetting> getCircuitSettings() {
            return this.circuitSettings;
        }

        public final List<LapTime> getCircuitLapTimes() {
            return this.circuitLapTimes;
        }

        public final List<TelemetryFile> getCircuitTelemetryFiles() {
            return this.circuitTelemetryFiles;
        }

        /* JADX INFO: compiled from: CircuitDetailContract.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$State$Companion;", "", "<init>", "()V", "idle", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$State;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final State idle() {
                return new State(false, null, CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
            }
        }
    }

    /* JADX INFO: compiled from: CircuitDetailContract.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$SideEffect;", "", "DefaultCircuitSettingGenerated", "ErrorToast", "PushedDefaultSettings", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$SideEffect$DefaultCircuitSettingGenerated;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$SideEffect$ErrorToast;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$SideEffect$PushedDefaultSettings;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface SideEffect {

        /* JADX INFO: compiled from: CircuitDetailContract.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$SideEffect$DefaultCircuitSettingGenerated;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$SideEffect;", "setting", "Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "<init>", "(Lcom/piaggio/bike/data/model/CornerByCornerSetting;)V", "getSetting", "()Lcom/piaggio/bike/data/model/CornerByCornerSetting;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class DefaultCircuitSettingGenerated implements SideEffect {
            private final CornerByCornerSetting setting;

            public static /* synthetic */ DefaultCircuitSettingGenerated copy$default(DefaultCircuitSettingGenerated defaultCircuitSettingGenerated, CornerByCornerSetting cornerByCornerSetting, int i, Object obj) {
                if ((i & 1) != 0) {
                    cornerByCornerSetting = defaultCircuitSettingGenerated.setting;
                }
                return defaultCircuitSettingGenerated.copy(cornerByCornerSetting);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final CornerByCornerSetting getSetting() {
                return this.setting;
            }

            public final DefaultCircuitSettingGenerated copy(CornerByCornerSetting setting) {
                Intrinsics.checkNotNullParameter(setting, "setting");
                return new DefaultCircuitSettingGenerated(setting);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof DefaultCircuitSettingGenerated) && Intrinsics.areEqual(this.setting, ((DefaultCircuitSettingGenerated) other).setting);
            }

            public int hashCode() {
                return this.setting.hashCode();
            }

            public String toString() {
                return "DefaultCircuitSettingGenerated(setting=" + this.setting + Constants.CLOSER;
            }

            public DefaultCircuitSettingGenerated(CornerByCornerSetting setting) {
                Intrinsics.checkNotNullParameter(setting, "setting");
                this.setting = setting;
            }

            public final CornerByCornerSetting getSetting() {
                return this.setting;
            }
        }

        /* JADX INFO: compiled from: CircuitDetailContract.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$SideEffect$ErrorToast;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$SideEffect;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class ErrorToast implements SideEffect {
            public static final ErrorToast INSTANCE = new ErrorToast();

            private ErrorToast() {
            }
        }

        /* JADX INFO: compiled from: CircuitDetailContract.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$SideEffect$PushedDefaultSettings;", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/detail/CircuitDetailContract$SideEffect;", "isSuccess", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class PushedDefaultSettings implements SideEffect {
            private final boolean isSuccess;

            public static /* synthetic */ PushedDefaultSettings copy$default(PushedDefaultSettings pushedDefaultSettings, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = pushedDefaultSettings.isSuccess;
                }
                return pushedDefaultSettings.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsSuccess() {
                return this.isSuccess;
            }

            public final PushedDefaultSettings copy(boolean isSuccess) {
                return new PushedDefaultSettings(isSuccess);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PushedDefaultSettings) && this.isSuccess == ((PushedDefaultSettings) other).isSuccess;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isSuccess);
            }

            public String toString() {
                return "PushedDefaultSettings(isSuccess=" + this.isSuccess + Constants.CLOSER;
            }

            public PushedDefaultSettings(boolean z) {
                this.isSuccess = z;
            }

            public final boolean isSuccess() {
                return this.isSuccess;
            }
        }
    }
}
