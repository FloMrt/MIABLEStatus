package com.here.posclient;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'CELL_NW_TYPE_ALL_GSM_SERVING' uses external variables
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
public final class CellNetworkType {
    private static final /* synthetic */ CellNetworkType[] $VALUES;
    public static final CellNetworkType CELL_NW_TYPE_ALL_GSM_NEIGHBOR;
    public static final CellNetworkType CELL_NW_TYPE_ALL_GSM_SERVING;
    public static final CellNetworkType CELL_NW_TYPE_CDMA;
    public static final CellNetworkType CELL_NW_TYPE_CDMA_NB;
    public static final CellNetworkType CELL_NW_TYPE_EUTRA;
    public static final CellNetworkType CELL_NW_TYPE_EUTRA_NB;
    public static final CellNetworkType CELL_NW_TYPE_GERAN;
    public static final CellNetworkType CELL_NW_TYPE_GERAN_NB;
    public static final CellNetworkType CELL_NW_TYPE_NR;
    public static final CellNetworkType CELL_NW_TYPE_NR_NB;
    public static final CellNetworkType CELL_NW_TYPE_UNKNOWN = new CellNetworkType("CELL_NW_TYPE_UNKNOWN", 0, 0);
    public static final CellNetworkType CELL_NW_TYPE_UTRA_FDD;
    public static final CellNetworkType CELL_NW_TYPE_UTRA_FDD_NB;
    public static final CellNetworkType CELL_NW_TYPE_UTRA_TDD;
    public static final CellNetworkType CELL_NW_TYPE_UTRA_TDD_NB;
    public final int value;

    private static /* synthetic */ CellNetworkType[] $values() {
        return new CellNetworkType[]{CELL_NW_TYPE_UNKNOWN, CELL_NW_TYPE_GERAN, CELL_NW_TYPE_GERAN_NB, CELL_NW_TYPE_UTRA_FDD, CELL_NW_TYPE_UTRA_FDD_NB, CELL_NW_TYPE_UTRA_TDD, CELL_NW_TYPE_UTRA_TDD_NB, CELL_NW_TYPE_EUTRA, CELL_NW_TYPE_EUTRA_NB, CELL_NW_TYPE_CDMA, CELL_NW_TYPE_CDMA_NB, CELL_NW_TYPE_NR, CELL_NW_TYPE_NR_NB, CELL_NW_TYPE_ALL_GSM_SERVING, CELL_NW_TYPE_ALL_GSM_NEIGHBOR};
    }

    public static CellNetworkType valueOf(String str) {
        return (CellNetworkType) Enum.valueOf(CellNetworkType.class, str);
    }

    public static CellNetworkType[] values() {
        return (CellNetworkType[]) $VALUES.clone();
    }

    static {
        CellNetworkType cellNetworkType = new CellNetworkType("CELL_NW_TYPE_GERAN", 1, 1);
        CELL_NW_TYPE_GERAN = cellNetworkType;
        CellNetworkType cellNetworkType2 = new CellNetworkType("CELL_NW_TYPE_GERAN_NB", 2, 2);
        CELL_NW_TYPE_GERAN_NB = cellNetworkType2;
        CellNetworkType cellNetworkType3 = new CellNetworkType("CELL_NW_TYPE_UTRA_FDD", 3, 4);
        CELL_NW_TYPE_UTRA_FDD = cellNetworkType3;
        CellNetworkType cellNetworkType4 = new CellNetworkType("CELL_NW_TYPE_UTRA_FDD_NB", 4, 8);
        CELL_NW_TYPE_UTRA_FDD_NB = cellNetworkType4;
        CellNetworkType cellNetworkType5 = new CellNetworkType("CELL_NW_TYPE_UTRA_TDD", 5, 16);
        CELL_NW_TYPE_UTRA_TDD = cellNetworkType5;
        CellNetworkType cellNetworkType6 = new CellNetworkType("CELL_NW_TYPE_UTRA_TDD_NB", 6, 32);
        CELL_NW_TYPE_UTRA_TDD_NB = cellNetworkType6;
        CellNetworkType cellNetworkType7 = new CellNetworkType("CELL_NW_TYPE_EUTRA", 7, 64);
        CELL_NW_TYPE_EUTRA = cellNetworkType7;
        CellNetworkType cellNetworkType8 = new CellNetworkType("CELL_NW_TYPE_EUTRA_NB", 8, 128);
        CELL_NW_TYPE_EUTRA_NB = cellNetworkType8;
        CELL_NW_TYPE_CDMA = new CellNetworkType("CELL_NW_TYPE_CDMA", 9, 256);
        CELL_NW_TYPE_CDMA_NB = new CellNetworkType("CELL_NW_TYPE_CDMA_NB", 10, 512);
        CellNetworkType cellNetworkType9 = new CellNetworkType("CELL_NW_TYPE_NR", 11, 1024);
        CELL_NW_TYPE_NR = cellNetworkType9;
        CellNetworkType cellNetworkType10 = new CellNetworkType("CELL_NW_TYPE_NR_NB", 12, 2048);
        CELL_NW_TYPE_NR_NB = cellNetworkType10;
        CELL_NW_TYPE_ALL_GSM_SERVING = new CellNetworkType("CELL_NW_TYPE_ALL_GSM_SERVING", 13, cellNetworkType.value | cellNetworkType3.value | cellNetworkType5.value | cellNetworkType7.value | cellNetworkType9.value);
        CELL_NW_TYPE_ALL_GSM_NEIGHBOR = new CellNetworkType("CELL_NW_TYPE_ALL_GSM_NEIGHBOR", 14, cellNetworkType2.value | cellNetworkType4.value | cellNetworkType6.value | cellNetworkType8.value | cellNetworkType10.value);
        $VALUES = $values();
    }

    private CellNetworkType(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }
}
