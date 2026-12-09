package com.piaggio.bike.data.model;

import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.VehicleModel;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.piaggio.bike.data.model.CornerByCornerParameterType, still in use, count: 1, list:
  (r0v0 com.piaggio.bike.data.model.CornerByCornerParameterType) from 0x011d: FILLED_NEW_ARRAY 
  (r1v1 com.piaggio.bike.data.model.CornerByCornerParameterType)
  (r0v0 com.piaggio.bike.data.model.CornerByCornerParameterType)
  (r7v1 com.piaggio.bike.data.model.CornerByCornerParameterType)
 A[WRAPPED] (LINE:285) elemType: com.piaggio.bike.data.model.CornerByCornerParameterType
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: CornerByCorner.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001eB\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001f"}, d2 = {"Lcom/piaggio/bike/data/model/CornerByCornerParameterType;", "", "value", "", "isOptions", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "getValue", "()Ljava/lang/String;", "()Z", "ATC", "AWC", "ADC_MODE", "AEB", "ASC", "ASC_FXD_FC", "ASC_FXD_FR", "ASC_FXD_RC", "ASC_FXD_RR", "ASC_FXD_SD", "ASC_OBTI_BR", "ASC_OBTI_AC", "ASC_OBTI_CO", "ASC_OBTI_FF", "ASC_OBTI_RF", "ASC_OBTI_SD", "getDefaultValue", "", "getStringRes", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CornerByCornerParameterType {
    ATC("ATC", false, 2, null),
    AWC("AWC", false, 2, null),
    ADC_MODE("ADCMode", true),
    AEB("AEB", false, 2, null),
    ASC("ASC", false, 2, null),
    ASC_FXD_FC("ASC_Fxd_FC", false, 2, null),
    ASC_FXD_FR("ASC_Fxd_FR", false, 2, null),
    ASC_FXD_RC("ASC_Fxd_RC", false, 2, null),
    ASC_FXD_RR("ASC_Fxd_RR", false, 2, null),
    ASC_FXD_SD("ASC_Fxd_SD", false, 2, null),
    ASC_OBTI_BR("ASC_OBTi_BR", false, 2, null),
    ASC_OBTI_AC("ASC_OBTi_AC", false, 2, null),
    ASC_OBTI_CO("ASC_OBTi_CO", false, 2, null),
    ASC_OBTI_FF("ASC_OBTi_FF", false, 2, null),
    ASC_OBTI_RF("ASC_OBTi_RF", false, 2, null),
    ASC_OBTI_SD("ASC_OBTi_SD", false, 2, null);

    private static final List<CornerByCornerParameterType> RACE_PACK_SETTINGS = CollectionsKt.listOf((Object[]) new CornerByCornerParameterType[]{new CornerByCornerParameterType("AWC", false, 2, null), new CornerByCornerParameterType("ATC", false, 2, null), new CornerByCornerParameterType("AEB", false, 2, null)});
    private final boolean isOptions;
    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<CornerByCornerParameterType> SUSPENSION_PACK_SETTINGS = CollectionsKt.listOf(new CornerByCornerParameterType("ADCMode", true));

    /* JADX INFO: compiled from: CornerByCorner.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CornerByCornerParameterType.values().length];
            try {
                iArr[CornerByCornerParameterType.ATC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CornerByCornerParameterType.AWC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CornerByCornerParameterType.AEB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CornerByCornerParameterType.ASC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CornerByCornerParameterType.ASC_FXD_FC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CornerByCornerParameterType.ADC_MODE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CornerByCornerParameterType.ASC_FXD_FR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CornerByCornerParameterType.ASC_FXD_RC.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[CornerByCornerParameterType.ASC_FXD_RR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[CornerByCornerParameterType.ASC_FXD_SD.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[CornerByCornerParameterType.ASC_OBTI_BR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[CornerByCornerParameterType.ASC_OBTI_AC.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[CornerByCornerParameterType.ASC_OBTI_CO.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[CornerByCornerParameterType.ASC_OBTI_FF.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[CornerByCornerParameterType.ASC_OBTI_RF.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[CornerByCornerParameterType.ASC_OBTI_SD.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final List<CornerByCornerParameterType> getCornerByCornerParameters(String str) {
        return INSTANCE.getCornerByCornerParameters(str);
    }

    public static EnumEntries<CornerByCornerParameterType> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final IntRange getValueRange(CornerByCornerParameterType cornerByCornerParameterType) {
        return INSTANCE.getValueRange(cornerByCornerParameterType);
    }

    @JvmStatic
    public static final boolean isRacePackSetting(CornerByCornerParameterType cornerByCornerParameterType) {
        return INSTANCE.isRacePackSetting(cornerByCornerParameterType);
    }

    public static CornerByCornerParameterType valueOf(String str) {
        return (CornerByCornerParameterType) Enum.valueOf(CornerByCornerParameterType.class, str);
    }

    public static CornerByCornerParameterType[] values() {
        return (CornerByCornerParameterType[]) $VALUES.clone();
    }

    private CornerByCornerParameterType(String str, boolean z) {
        super(str, i);
        this.value = str;
        this.isOptions = z;
    }

    /* synthetic */ CornerByCornerParameterType(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z);
    }

    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: isOptions, reason: from getter */
    public final boolean getIsOptions() {
        return this.isOptions;
    }

    static {
    }

    public final int getDefaultValue() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return 0;
            case 2:
            case 3:
            case 4:
            case 5:
                return 2;
            case 6:
                return ADCMode.CM2.getValue();
            case 7:
                return 10;
            case 8:
                return 20;
            case 9:
                return 30;
            case 10:
                return 40;
            case 11:
                return -4;
            case 12:
                return -3;
            case 13:
                return -2;
            case 14:
                return -1;
            case 15:
                return 0;
            case 16:
                return 1;
            default:
                return 0;
        }
    }

    public final String getStringRes() {
        String lowerCase = this.value.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return "cxc_" + lowerCase + "_description";
    }

    /* JADX INFO: compiled from: CornerByCorner.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0007R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/piaggio/bike/data/model/CornerByCornerParameterType$Companion;", "", "<init>", "()V", "RACE_PACK_SETTINGS", "", "Lcom/piaggio/bike/data/model/CornerByCornerParameterType;", "getRACE_PACK_SETTINGS", "()Ljava/util/List;", "SUSPENSION_PACK_SETTINGS", "getSUSPENSION_PACK_SETTINGS", "getCornerByCornerParameters", "modelId", "", "isRacePackSetting", "", "type", "getValueRange", "Lkotlin/ranges/IntRange;", "parameterType", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: CornerByCorner.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[CornerByCornerParameterType.values().length];
                try {
                    iArr[CornerByCornerParameterType.AWC.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CornerByCornerParameterType.ATC.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CornerByCornerParameterType.AEB.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[CornerByCornerParameterType.ASC.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[CornerByCornerParameterType.ADC_MODE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[CornerByCornerParameterType.ASC_FXD_FC.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[CornerByCornerParameterType.ASC_FXD_FR.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[CornerByCornerParameterType.ASC_FXD_RC.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[CornerByCornerParameterType.ASC_FXD_RR.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[CornerByCornerParameterType.ASC_FXD_SD.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<CornerByCornerParameterType> getRACE_PACK_SETTINGS() {
            return CornerByCornerParameterType.RACE_PACK_SETTINGS;
        }

        public final List<CornerByCornerParameterType> getSUSPENSION_PACK_SETTINGS() {
            return CornerByCornerParameterType.SUSPENSION_PACK_SETTINGS;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
        
            if (r5.equals("tuono_v4") == false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
        
            if (r5.equals("rsv4_x_works_adc") == false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
        
            if (r5.equals("rsv4_e5_plus") == false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
        
            return kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) new com.piaggio.bike.data.model.CornerByCornerParameterType[]{com.piaggio.bike.data.model.CornerByCornerParameterType.AWC, com.piaggio.bike.data.model.CornerByCornerParameterType.ATC, com.piaggio.bike.data.model.CornerByCornerParameterType.AEB, com.piaggio.bike.data.model.CornerByCornerParameterType.ADC_MODE});
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
        
            if (r5.equals("rs660_e5_plus") == false) goto L24;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final List<CornerByCornerParameterType> getCornerByCornerParameters(String modelId) {
            Intrinsics.checkNotNullParameter(modelId, "modelId");
            switch (modelId.hashCode()) {
                case -757217207:
                    break;
                case -288415844:
                    break;
                case 49109102:
                    break;
                case 150048059:
                    if (modelId.equals("rsv4_x_works")) {
                        return CollectionsKt.listOf((Object[]) new CornerByCornerParameterType[]{CornerByCornerParameterType.AWC, CornerByCornerParameterType.ATC, CornerByCornerParameterType.AEB});
                    }
                    return CollectionsKt.listOf((Object[]) new CornerByCornerParameterType[]{CornerByCornerParameterType.ATC, CornerByCornerParameterType.AWC, CornerByCornerParameterType.ADC_MODE});
                case 855357273:
                    break;
                default:
                    return CollectionsKt.listOf((Object[]) new CornerByCornerParameterType[]{CornerByCornerParameterType.ATC, CornerByCornerParameterType.AWC, CornerByCornerParameterType.ADC_MODE});
            }
        }

        @JvmStatic
        public final boolean isRacePackSetting(CornerByCornerParameterType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            return i == 1 || i == 2 || i == 3;
        }

        @JvmStatic
        public final IntRange getValueRange(CornerByCornerParameterType parameterType) {
            Intrinsics.checkNotNullParameter(parameterType, "parameterType");
            switch (WhenMappings.$EnumSwitchMapping$0[parameterType.ordinal()]) {
                case 1:
                case 4:
                    return new IntRange(1, 3);
                case 2:
                    return new IntRange(-2, 2);
                case 3:
                    VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
                    if (!Intrinsics.areEqual(associatedVehicleModel != null ? associatedVehicleModel.getModelId() : null, "rsv4_x_works_adc")) {
                        VehicleModel associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
                        if (!Intrinsics.areEqual(associatedVehicleModel2 != null ? associatedVehicleModel2.getModelId() : null, "rsv4_x_works")) {
                            return new IntRange(1, 3);
                        }
                    }
                    return new IntRange(1, 5);
                case 5:
                    return ADCMode.INSTANCE.getValueRange();
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    return new IntRange(0, 100);
                default:
                    return new IntRange(-5, 5);
            }
        }
    }
}
