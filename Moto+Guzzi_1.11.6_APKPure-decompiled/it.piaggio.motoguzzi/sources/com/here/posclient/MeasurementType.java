package com.here.posclient;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'MSMTYPE_CELLULAR_STATUS' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class MeasurementType {
    private static final /* synthetic */ MeasurementType[] $VALUES;
    public static final MeasurementType MSMTYPE_ACCELERATION;
    public static final MeasurementType MSMTYPE_ACTIVITY;
    public static final MeasurementType MSMTYPE_ALL;
    public static final MeasurementType MSMTYPE_BAROMETER;
    public static final MeasurementType MSMTYPE_CACHED_WLAN;
    public static final MeasurementType MSMTYPE_CELLULAR;
    public static final MeasurementType MSMTYPE_CELLULAR_STATUS;
    public static final MeasurementType MSMTYPE_GNSS;
    public static final MeasurementType MSMTYPE_GNSS_OBSERVATION;
    public static final MeasurementType MSMTYPE_GNSS_STATUS;
    public static final MeasurementType MSMTYPE_STATUS;
    public static final MeasurementType MSMTYPE_UNKNOWN = new MeasurementType("MSMTYPE_UNKNOWN", 0, 0);
    public static final MeasurementType MSMTYPE_WLAN;
    public static final MeasurementType MSMTYPE_WLAN_STATUS;
    public final int value;

    private static /* synthetic */ MeasurementType[] $values() {
        return new MeasurementType[]{MSMTYPE_UNKNOWN, MSMTYPE_CELLULAR, MSMTYPE_WLAN, MSMTYPE_GNSS, MSMTYPE_CACHED_WLAN, MSMTYPE_ACTIVITY, MSMTYPE_ACCELERATION, MSMTYPE_BAROMETER, MSMTYPE_GNSS_OBSERVATION, MSMTYPE_STATUS, MSMTYPE_CELLULAR_STATUS, MSMTYPE_WLAN_STATUS, MSMTYPE_GNSS_STATUS, MSMTYPE_ALL};
    }

    public static MeasurementType valueOf(String str) {
        return (MeasurementType) Enum.valueOf(MeasurementType.class, str);
    }

    public static MeasurementType[] values() {
        return (MeasurementType[]) $VALUES.clone();
    }

    static {
        MeasurementType measurementType = new MeasurementType("MSMTYPE_CELLULAR", 1, 1);
        MSMTYPE_CELLULAR = measurementType;
        MeasurementType measurementType2 = new MeasurementType("MSMTYPE_WLAN", 2, 2);
        MSMTYPE_WLAN = measurementType2;
        MeasurementType measurementType3 = new MeasurementType("MSMTYPE_GNSS", 3, 4);
        MSMTYPE_GNSS = measurementType3;
        MSMTYPE_CACHED_WLAN = new MeasurementType("MSMTYPE_CACHED_WLAN", 4, 64);
        MSMTYPE_ACTIVITY = new MeasurementType("MSMTYPE_ACTIVITY", 5, 128);
        MSMTYPE_ACCELERATION = new MeasurementType("MSMTYPE_ACCELERATION", 6, 256);
        MSMTYPE_BAROMETER = new MeasurementType("MSMTYPE_BAROMETER", 7, 512);
        MSMTYPE_GNSS_OBSERVATION = new MeasurementType("MSMTYPE_GNSS_OBSERVATION", 8, 16384);
        MeasurementType measurementType4 = new MeasurementType("MSMTYPE_STATUS", 9, 1048576);
        MSMTYPE_STATUS = measurementType4;
        MSMTYPE_CELLULAR_STATUS = new MeasurementType("MSMTYPE_CELLULAR_STATUS", 10, measurementType.value | measurementType4.value);
        MSMTYPE_WLAN_STATUS = new MeasurementType("MSMTYPE_WLAN_STATUS", 11, measurementType2.value | measurementType4.value);
        MSMTYPE_GNSS_STATUS = new MeasurementType("MSMTYPE_GNSS_STATUS", 12, measurementType3.value | measurementType4.value);
        MSMTYPE_ALL = new MeasurementType("MSMTYPE_ALL", 13, Integer.MAX_VALUE);
        $VALUES = $values();
    }

    private MeasurementType(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static MeasurementType fromInt(int i) {
        for (MeasurementType measurementType : values()) {
            if (measurementType.toInt() == i) {
                return measurementType;
            }
        }
        return MSMTYPE_UNKNOWN;
    }

    public int toInt() {
        return this.value;
    }
}
