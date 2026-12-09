package com.piaggio.bike.data.vehicle;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DataUnits.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/data/vehicle/FuelConsumptionUnit;", "", "symbol", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getSymbol", "()Ljava/lang/String;", "METRIC", "IMPERIAL", "IMPERIAL_US", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum FuelConsumptionUnit {
    METRIC("km/l"),
    IMPERIAL("mpg"),
    IMPERIAL_US("mpg");

    public static final float K_IMP_UK_TO_METRIC = 0.35400736f;
    public static final float K_IMP_US_TO_METRIC = 0.42514297f;
    public static final float K_METRIC_TO_IMP_UK = 2.8248f;
    public static final float K_METRIC_TO_IMP_US = 2.35215f;
    private final String symbol;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<FuelConsumptionUnit> getEntries() {
        return $ENTRIES;
    }

    FuelConsumptionUnit(String str) {
        this.symbol = str;
    }

    public final String getSymbol() {
        return this.symbol;
    }

    /* JADX INFO: compiled from: DataUnits.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nJ\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/data/vehicle/FuelConsumptionUnit$Companion;", "", "<init>", "()V", "K_METRIC_TO_IMP_UK", "", "K_METRIC_TO_IMP_US", "K_IMP_UK_TO_METRIC", "K_IMP_US_TO_METRIC", "fromMetricToImperialUK", "", "metricValue", "fromMetricToImperialUS", "fromImperialUKToMetric", "imperialValue", "fromImperialUSToMetric", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final double fromImperialUKToMetric(double imperialValue) {
            return imperialValue * ((double) 0.35400736f);
        }

        public final double fromImperialUSToMetric(double imperialValue) {
            return imperialValue * ((double) 0.42514297f);
        }

        public final double fromMetricToImperialUK(double metricValue) {
            return metricValue * ((double) 2.8248f);
        }

        public final double fromMetricToImperialUS(double metricValue) {
            return metricValue * ((double) 2.35215f);
        }

        private Companion() {
        }
    }
}
