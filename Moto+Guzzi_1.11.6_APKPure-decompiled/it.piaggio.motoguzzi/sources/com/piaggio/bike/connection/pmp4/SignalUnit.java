package com.piaggio.bike.connection.pmp4;

import com.gigya.android.sdk.GigyaDefinitions;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.apache.olingo.odata2.api.edm.Edm;

/* JADX INFO: compiled from: SignalUnit.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001bB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u001c"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/SignalUnit;", "", "displayName", "", "format", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "getFormat", "MBAR", "BAR", "KMH", "METER", "BOOLEAN", "DEGREE", "PERCENT", "RPM", "NOTCH", "CELSIUS", "NM", "GFORCE", "KML", GigyaDefinitions.SessionEncryption.DEFAULT, "formatValue", "value", "", "Companion", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SignalUnit {
    MBAR("mbar", "%06.1f"),
    BAR("Bar", "%06.2f"),
    KMH("km/h", "%07.3f"),
    METER(Edm.PREFIX_M, "%+08.2f"),
    BOOLEAN("Bool", "%01d"),
    DEGREE("deg", "%06.2f"),
    PERCENT("%", "%05.1f"),
    RPM("RPM", "%05.0f"),
    NOTCH("Notch", "%02.0f"),
    CELSIUS("°C", "%+06.1f"),
    NM("Nm", "%06.1f"),
    GFORCE("g", "%+07.4f"),
    KML("km/l", "%06.2f"),
    DEFAULT("", "%+E");

    private final String displayName;
    private final String format;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<SignalUnit> getEntries() {
        return $ENTRIES;
    }

    SignalUnit(String str, String str2) {
        this.displayName = str;
        this.format = str2;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getFormat() {
        return this.format;
    }

    public final String formatValue(double value) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, this.format, Arrays.copyOf(new Object[]{Double.valueOf(value)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: compiled from: SignalUnit.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/SignalUnit$Companion;", "", "<init>", "()V", "fromDisplayName", "Lcom/piaggio/bike/connection/pmp4/SignalUnit;", "name", "", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:12:0x0023 A[RETURN] */
        public final SignalUnit fromDisplayName(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            for (SignalUnit signalUnit : SignalUnit.values()) {
                if (Intrinsics.areEqual(signalUnit.getDisplayName(), name)) {
                    if (signalUnit == null) {
                        return SignalUnit.DEFAULT;
                    }
                    return signalUnit;
                }
            }
            signalUnit = null;
            if (signalUnit == null) {
                return SignalUnit.DEFAULT;
            }
            return signalUnit;
        }
    }
}
