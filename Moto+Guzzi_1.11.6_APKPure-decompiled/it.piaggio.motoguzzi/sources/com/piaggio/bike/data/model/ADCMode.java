package com.piaggio.bike.data.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: CornerByCorner.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/data/model/ADCMode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "CA1", "CA2", "CM1", "CM2", "CM3", "CM4", "getName", "", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ADCMode {
    CA1(1),
    CA2(2),
    CM1(3),
    CM2(4),
    CM3(5),
    CM4(6);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: CornerByCorner.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ADCMode.values().length];
            try {
                iArr[ADCMode.CA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ADCMode.CA2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ADCMode.CM1.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ADCMode.CM2.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ADCMode.CM3.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ADCMode.CM4.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final ADCMode fromName(String str) {
        return INSTANCE.fromName(str);
    }

    @JvmStatic
    public static final ADCMode fromValue(int i) {
        return INSTANCE.fromValue(i);
    }

    public static EnumEntries<ADCMode> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final List<String> getNames() {
        return INSTANCE.getNames();
    }

    @JvmStatic
    public static final IntRange getValueRange() {
        return INSTANCE.getValueRange();
    }

    ADCMode(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public final String getName() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "CTA";
            case 2:
                return "CSA";
            case 3:
                return "CM1";
            case 4:
                return "CM2";
            case 5:
                return "CM3";
            case 6:
                return "CM4";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: CornerByCorner.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0007J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0007J\b\u0010\r\u001a\u00020\u000eH\u0007¨\u0006\u000f"}, d2 = {"Lcom/piaggio/bike/data/model/ADCMode$Companion;", "", "<init>", "()V", "fromValue", "Lcom/piaggio/bike/data/model/ADCMode;", "value", "", "fromName", "name", "", "getNames", "", "getValueRange", "Lkotlin/ranges/IntRange;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0017  */
        /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
        @JvmStatic
        public final ADCMode fromValue(int value) {
            for (ADCMode aDCMode : ADCMode.values()) {
                if (aDCMode.getValue() == value) {
                    if (aDCMode == null) {
                        return ADCMode.CA1;
                    }
                    return aDCMode;
                }
            }
            aDCMode = null;
            if (aDCMode == null) {
                return ADCMode.CA1;
            }
            return aDCMode;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:12:0x0023 A[RETURN] */
        @JvmStatic
        public final ADCMode fromName(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            for (ADCMode aDCMode : ADCMode.values()) {
                if (Intrinsics.areEqual(aDCMode.getName(), name)) {
                    if (aDCMode == null) {
                        return ADCMode.CA1;
                    }
                    return aDCMode;
                }
            }
            aDCMode = null;
            if (aDCMode == null) {
                return ADCMode.CA1;
            }
            return aDCMode;
        }

        @JvmStatic
        public final List<String> getNames() {
            ADCMode[] aDCModeArrValues = ADCMode.values();
            ArrayList arrayList = new ArrayList(aDCModeArrValues.length);
            for (ADCMode aDCMode : aDCModeArrValues) {
                arrayList.add(aDCMode.getName());
            }
            return arrayList;
        }

        @JvmStatic
        public final IntRange getValueRange() {
            ADCMode[] aDCModeArrValues = ADCMode.values();
            ArrayList arrayList = new ArrayList(aDCModeArrValues.length);
            for (ADCMode aDCMode : aDCModeArrValues) {
                arrayList.add(Integer.valueOf(aDCMode.getValue()));
            }
            ArrayList arrayList2 = arrayList;
            return new IntRange(((Number) CollectionsKt.minOrThrow((Iterable<Double>) arrayList2)).intValue(), ((Number) CollectionsKt.maxOrThrow((Iterable<Double>) arrayList2)).intValue());
        }
    }
}
