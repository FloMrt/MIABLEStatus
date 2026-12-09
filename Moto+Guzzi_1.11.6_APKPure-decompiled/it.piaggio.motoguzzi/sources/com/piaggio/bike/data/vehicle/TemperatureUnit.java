package com.piaggio.bike.data.vehicle;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DataUnits.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/data/vehicle/TemperatureUnit;", "", "symbol", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getSymbol", "()Ljava/lang/String;", "CELSIUS", "FAHRENHEIT", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum TemperatureUnit {
    CELSIUS("°C"),
    FAHRENHEIT("°F");

    private final String symbol;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<TemperatureUnit> getEntries() {
        return $ENTRIES;
    }

    TemperatureUnit(String str) {
        this.symbol = str;
    }

    public final String getSymbol() {
        return this.symbol;
    }

    /* JADX INFO: compiled from: DataUnits.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005¨\u0006\t"}, d2 = {"Lcom/piaggio/bike/data/vehicle/TemperatureUnit$Companion;", "", "<init>", "()V", "fromCelsiusToFahrenheit", "", "celsiusValue", "fromFahrenheitToCelsius", "fahrenheitValue", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final double fromCelsiusToFahrenheit(double celsiusValue) {
            return ((celsiusValue * ((double) 9.0f)) / ((double) 5.0f)) + ((double) 32);
        }

        public final double fromFahrenheitToCelsius(double fahrenheitValue) {
            return (fahrenheitValue - ((double) 32)) * ((double) 0.5555556f);
        }

        private Companion() {
        }
    }
}
