package com.piaggio.bike.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CornerByCorner.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/data/model/CornerByCornerSettingMarkerType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "CBC", "FL", "I1", "I2", "I3", "getName", "", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum CornerByCornerSettingMarkerType {
    CBC(5),
    FL(1),
    I1(2),
    I2(3),
    I3(4);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: CornerByCorner.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CornerByCornerSettingMarkerType.values().length];
            try {
                iArr[CornerByCornerSettingMarkerType.FL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CornerByCornerSettingMarkerType.I1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CornerByCornerSettingMarkerType.I2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CornerByCornerSettingMarkerType.I3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final CornerByCornerSettingMarkerType fromValue(int i) {
        return INSTANCE.fromValue(i);
    }

    public static EnumEntries<CornerByCornerSettingMarkerType> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final String getNameByValue(int i) {
        return INSTANCE.getNameByValue(i);
    }

    CornerByCornerSettingMarkerType(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public final String getName() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return "FL";
        }
        if (i == 2) {
            return "I1";
        }
        if (i == 3) {
            return "I2";
        }
        if (i == 4) {
            return "I3";
        }
        return "CBC";
    }

    /* JADX INFO: compiled from: CornerByCorner.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/data/model/CornerByCornerSettingMarkerType$Companion;", "", "<init>", "()V", "getNameByValue", "", "value", "", "fromValue", "Lcom/piaggio/bike/data/model/CornerByCornerSettingMarkerType;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final String getNameByValue(int value) {
            CornerByCornerSettingMarkerType cornerByCornerSettingMarkerType;
            CornerByCornerSettingMarkerType[] cornerByCornerSettingMarkerTypeArrValues = CornerByCornerSettingMarkerType.values();
            int length = cornerByCornerSettingMarkerTypeArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    cornerByCornerSettingMarkerType = null;
                    break;
                }
                cornerByCornerSettingMarkerType = cornerByCornerSettingMarkerTypeArrValues[i];
                if (cornerByCornerSettingMarkerType.getValue() == value) {
                    break;
                }
                i++;
            }
            if (cornerByCornerSettingMarkerType == null) {
                cornerByCornerSettingMarkerType = CornerByCornerSettingMarkerType.CBC;
            }
            return cornerByCornerSettingMarkerType.getName();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0017  */
        /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
        @JvmStatic
        public final CornerByCornerSettingMarkerType fromValue(int value) {
            for (CornerByCornerSettingMarkerType cornerByCornerSettingMarkerType : CornerByCornerSettingMarkerType.values()) {
                if (cornerByCornerSettingMarkerType.getValue() == value) {
                    if (cornerByCornerSettingMarkerType == null) {
                        return CornerByCornerSettingMarkerType.CBC;
                    }
                    return cornerByCornerSettingMarkerType;
                }
            }
            cornerByCornerSettingMarkerType = null;
            if (cornerByCornerSettingMarkerType == null) {
                return CornerByCornerSettingMarkerType.CBC;
            }
            return cornerByCornerSettingMarkerType;
        }
    }
}
