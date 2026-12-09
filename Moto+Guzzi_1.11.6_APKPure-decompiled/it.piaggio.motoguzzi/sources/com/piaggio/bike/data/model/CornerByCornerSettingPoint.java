package com.piaggio.bike.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CornerByCorner.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÑ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\b\u0012\b\b\u0002\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u000e\u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020GJ\u000e\u0010H\u001a\u00020\b2\u0006\u0010F\u001a\u00020GJ\u0016\u0010I\u001a\u00020J2\u0006\u0010F\u001a\u00020G2\u0006\u0010K\u001a\u00020\bJ\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0006HÆ\u0003J\t\u0010O\u001a\u00020\bHÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\bHÆ\u0003J\t\u0010R\u001a\u00020\bHÆ\u0003J\t\u0010S\u001a\u00020\bHÆ\u0003J\t\u0010T\u001a\u00020\bHÆ\u0003J\t\u0010U\u001a\u00020\bHÆ\u0003J\t\u0010V\u001a\u00020\bHÆ\u0003J\t\u0010W\u001a\u00020\bHÆ\u0003J\t\u0010X\u001a\u00020\bHÆ\u0003J\t\u0010Y\u001a\u00020\bHÆ\u0003J\t\u0010Z\u001a\u00020\bHÆ\u0003J\t\u0010[\u001a\u00020\bHÆ\u0003J\t\u0010\\\u001a\u00020\bHÆ\u0003J\t\u0010]\u001a\u00020\bHÆ\u0003J\t\u0010^\u001a\u00020\bHÆ\u0003J\t\u0010_\u001a\u00020\bHÆ\u0003J\t\u0010`\u001a\u00020\bHÆ\u0003JÛ\u0001\u0010a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\bHÆ\u0001J\u0006\u0010b\u001a\u00020\bJ\u0014\u0010c\u001a\u00020d2\b\u0010e\u001a\u0004\u0018\u00010fHÖ\u0083\u0004J\n\u0010g\u001a\u00020\bHÖ\u0081\u0004J\n\u0010h\u001a\u00020\u0006HÖ\u0081\u0004J\u0016\u0010i\u001a\u00020J2\u0006\u0010j\u001a\u00020k2\u0006\u0010l\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\"\"\u0004\b%\u0010&R\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\"\"\u0004\b(\u0010&R\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010&R\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\"\"\u0004\b,\u0010&R\u001a\u0010\u000e\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\"\"\u0004\b.\u0010&R\u001a\u0010\u000f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\"\"\u0004\b0\u0010&R\u001a\u0010\u0010\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\"\"\u0004\b2\u0010&R\u001a\u0010\u0011\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\"\"\u0004\b4\u0010&R\u001a\u0010\u0012\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\"\"\u0004\b6\u0010&R\u001a\u0010\u0013\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\"\"\u0004\b8\u0010&R\u001a\u0010\u0014\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\"\"\u0004\b:\u0010&R\u001a\u0010\u0015\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\"\"\u0004\b<\u0010&R\u001a\u0010\u0016\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\"\"\u0004\b>\u0010&R\u001a\u0010\u0017\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\"\"\u0004\b@\u0010&R\u001a\u0010\u0018\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\"\"\u0004\bB\u0010&R\u001a\u0010\u0019\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\"\"\u0004\bD\u0010&¨\u0006m"}, d2 = {"Lcom/piaggio/bike/data/model/CornerByCornerSettingPoint;", "Landroid/os/Parcelable;", "latitude", "", "longitude", "name", "", "type", "", "heading", "atc", "awc", "adcMode", "aeb", "asc", "ascFxdFC", "ascFxdFR", "ascFxdRC", "ascFxdRR", "ascFxdSD", "ascOBTiBR", "ascOBTiAC", "ascOBTiCO", "ascOBTiFF", "ascOBTiRF", "ascOBTiSD", "<init>", "(DDLjava/lang/String;IDIIIIIIIIIIIIIIII)V", "getLatitude", "()D", "getLongitude", "getName", "()Ljava/lang/String;", "getType", "()I", "getHeading", "getAtc", "setAtc", "(I)V", "getAwc", "setAwc", "getAdcMode", "setAdcMode", "getAeb", "setAeb", "getAsc", "setAsc", "getAscFxdFC", "setAscFxdFC", "getAscFxdFR", "setAscFxdFR", "getAscFxdRC", "setAscFxdRC", "getAscFxdRR", "setAscFxdRR", "getAscFxdSD", "setAscFxdSD", "getAscOBTiBR", "setAscOBTiBR", "getAscOBTiAC", "setAscOBTiAC", "getAscOBTiCO", "setAscOBTiCO", "getAscOBTiFF", "setAscOBTiFF", "getAscOBTiRF", "setAscOBTiRF", "getAscOBTiSD", "setAscOBTiSD", "getValueFromParameterType", "parameterType", "Lcom/piaggio/bike/data/model/CornerByCornerParameterType;", "getRealValueFromParameterType", "applyValueFromParameterType", "", "value", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CornerByCornerSettingPoint implements Parcelable {
    public static final Parcelable.Creator<CornerByCornerSettingPoint> CREATOR = new Creator();
    private int adcMode;
    private int aeb;
    private int asc;
    private int ascFxdFC;
    private int ascFxdFR;
    private int ascFxdRC;
    private int ascFxdRR;
    private int ascFxdSD;
    private int ascOBTiAC;
    private int ascOBTiBR;
    private int ascOBTiCO;
    private int ascOBTiFF;
    private int ascOBTiRF;
    private int ascOBTiSD;
    private int atc;
    private int awc;
    private final double heading;
    private final double latitude;
    private final double longitude;
    private final String name;
    private final int type;

    /* JADX INFO: compiled from: CornerByCorner.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CornerByCornerSettingPoint> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CornerByCornerSettingPoint createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CornerByCornerSettingPoint(parcel.readDouble(), parcel.readDouble(), parcel.readString(), parcel.readInt(), parcel.readDouble(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CornerByCornerSettingPoint[] newArray(int i) {
            return new CornerByCornerSettingPoint[i];
        }
    }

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
                iArr[CornerByCornerParameterType.ADC_MODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CornerByCornerParameterType.AEB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CornerByCornerParameterType.ASC.ordinal()] = 5;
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

    public static /* synthetic */ CornerByCornerSettingPoint copy$default(CornerByCornerSettingPoint cornerByCornerSettingPoint, double d, double d2, String str, int i, double d3, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, Object obj) {
        int i19;
        int i20;
        double d4 = (i18 & 1) != 0 ? cornerByCornerSettingPoint.latitude : d;
        double d5 = (i18 & 2) != 0 ? cornerByCornerSettingPoint.longitude : d2;
        String str2 = (i18 & 4) != 0 ? cornerByCornerSettingPoint.name : str;
        int i21 = (i18 & 8) != 0 ? cornerByCornerSettingPoint.type : i;
        double d6 = (i18 & 16) != 0 ? cornerByCornerSettingPoint.heading : d3;
        int i22 = (i18 & 32) != 0 ? cornerByCornerSettingPoint.atc : i2;
        int i23 = (i18 & 64) != 0 ? cornerByCornerSettingPoint.awc : i3;
        int i24 = (i18 & 128) != 0 ? cornerByCornerSettingPoint.adcMode : i4;
        int i25 = (i18 & 256) != 0 ? cornerByCornerSettingPoint.aeb : i5;
        int i26 = (i18 & 512) != 0 ? cornerByCornerSettingPoint.asc : i6;
        int i27 = (i18 & 1024) != 0 ? cornerByCornerSettingPoint.ascFxdFC : i7;
        double d7 = d4;
        int i28 = (i18 & 2048) != 0 ? cornerByCornerSettingPoint.ascFxdFR : i8;
        int i29 = (i18 & 4096) != 0 ? cornerByCornerSettingPoint.ascFxdRC : i9;
        int i30 = i28;
        int i31 = (i18 & 8192) != 0 ? cornerByCornerSettingPoint.ascFxdRR : i10;
        int i32 = (i18 & 16384) != 0 ? cornerByCornerSettingPoint.ascFxdSD : i11;
        int i33 = (i18 & 32768) != 0 ? cornerByCornerSettingPoint.ascOBTiBR : i12;
        int i34 = (i18 & 65536) != 0 ? cornerByCornerSettingPoint.ascOBTiAC : i13;
        int i35 = (i18 & 131072) != 0 ? cornerByCornerSettingPoint.ascOBTiCO : i14;
        int i36 = (i18 & 262144) != 0 ? cornerByCornerSettingPoint.ascOBTiFF : i15;
        int i37 = (i18 & 524288) != 0 ? cornerByCornerSettingPoint.ascOBTiRF : i16;
        if ((i18 & 1048576) != 0) {
            i20 = i37;
            i19 = cornerByCornerSettingPoint.ascOBTiSD;
        } else {
            i19 = i17;
            i20 = i37;
        }
        return cornerByCornerSettingPoint.copy(d7, d5, str2, i21, d6, i22, i23, i24, i25, i26, i27, i30, i29, i31, i32, i33, i34, i35, i36, i20, i19);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getAsc() {
        return this.asc;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getAscFxdFC() {
        return this.ascFxdFC;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getAscFxdFR() {
        return this.ascFxdFR;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getAscFxdRC() {
        return this.ascFxdRC;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getAscFxdRR() {
        return this.ascFxdRR;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getAscFxdSD() {
        return this.ascFxdSD;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getAscOBTiBR() {
        return this.ascOBTiBR;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getAscOBTiAC() {
        return this.ascOBTiAC;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getAscOBTiCO() {
        return this.ascOBTiCO;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getAscOBTiFF() {
        return this.ascOBTiFF;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getAscOBTiRF() {
        return this.ascOBTiRF;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getAscOBTiSD() {
        return this.ascOBTiSD;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getHeading() {
        return this.heading;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getAtc() {
        return this.atc;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getAwc() {
        return this.awc;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getAdcMode() {
        return this.adcMode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getAeb() {
        return this.aeb;
    }

    public final CornerByCornerSettingPoint copy(double latitude, double longitude, String name, int type, double heading, int atc, int awc, int adcMode, int aeb, int asc, int ascFxdFC, int ascFxdFR, int ascFxdRC, int ascFxdRR, int ascFxdSD, int ascOBTiBR, int ascOBTiAC, int ascOBTiCO, int ascOBTiFF, int ascOBTiRF, int ascOBTiSD) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new CornerByCornerSettingPoint(latitude, longitude, name, type, heading, atc, awc, adcMode, aeb, asc, ascFxdFC, ascFxdFR, ascFxdRC, ascFxdRR, ascFxdSD, ascOBTiBR, ascOBTiAC, ascOBTiCO, ascOBTiFF, ascOBTiRF, ascOBTiSD);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CornerByCornerSettingPoint)) {
            return false;
        }
        CornerByCornerSettingPoint cornerByCornerSettingPoint = (CornerByCornerSettingPoint) other;
        return Double.compare(this.latitude, cornerByCornerSettingPoint.latitude) == 0 && Double.compare(this.longitude, cornerByCornerSettingPoint.longitude) == 0 && Intrinsics.areEqual(this.name, cornerByCornerSettingPoint.name) && this.type == cornerByCornerSettingPoint.type && Double.compare(this.heading, cornerByCornerSettingPoint.heading) == 0 && this.atc == cornerByCornerSettingPoint.atc && this.awc == cornerByCornerSettingPoint.awc && this.adcMode == cornerByCornerSettingPoint.adcMode && this.aeb == cornerByCornerSettingPoint.aeb && this.asc == cornerByCornerSettingPoint.asc && this.ascFxdFC == cornerByCornerSettingPoint.ascFxdFC && this.ascFxdFR == cornerByCornerSettingPoint.ascFxdFR && this.ascFxdRC == cornerByCornerSettingPoint.ascFxdRC && this.ascFxdRR == cornerByCornerSettingPoint.ascFxdRR && this.ascFxdSD == cornerByCornerSettingPoint.ascFxdSD && this.ascOBTiBR == cornerByCornerSettingPoint.ascOBTiBR && this.ascOBTiAC == cornerByCornerSettingPoint.ascOBTiAC && this.ascOBTiCO == cornerByCornerSettingPoint.ascOBTiCO && this.ascOBTiFF == cornerByCornerSettingPoint.ascOBTiFF && this.ascOBTiRF == cornerByCornerSettingPoint.ascOBTiRF && this.ascOBTiSD == cornerByCornerSettingPoint.ascOBTiSD;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((Double.hashCode(this.latitude) * 31) + Double.hashCode(this.longitude)) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.type)) * 31) + Double.hashCode(this.heading)) * 31) + Integer.hashCode(this.atc)) * 31) + Integer.hashCode(this.awc)) * 31) + Integer.hashCode(this.adcMode)) * 31) + Integer.hashCode(this.aeb)) * 31) + Integer.hashCode(this.asc)) * 31) + Integer.hashCode(this.ascFxdFC)) * 31) + Integer.hashCode(this.ascFxdFR)) * 31) + Integer.hashCode(this.ascFxdRC)) * 31) + Integer.hashCode(this.ascFxdRR)) * 31) + Integer.hashCode(this.ascFxdSD)) * 31) + Integer.hashCode(this.ascOBTiBR)) * 31) + Integer.hashCode(this.ascOBTiAC)) * 31) + Integer.hashCode(this.ascOBTiCO)) * 31) + Integer.hashCode(this.ascOBTiFF)) * 31) + Integer.hashCode(this.ascOBTiRF)) * 31) + Integer.hashCode(this.ascOBTiSD);
    }

    public String toString() {
        return "CornerByCornerSettingPoint(latitude=" + this.latitude + ", longitude=" + this.longitude + ", name=" + this.name + ", type=" + this.type + ", heading=" + this.heading + ", atc=" + this.atc + ", awc=" + this.awc + ", adcMode=" + this.adcMode + ", aeb=" + this.aeb + ", asc=" + this.asc + ", ascFxdFC=" + this.ascFxdFC + ", ascFxdFR=" + this.ascFxdFR + ", ascFxdRC=" + this.ascFxdRC + ", ascFxdRR=" + this.ascFxdRR + ", ascFxdSD=" + this.ascFxdSD + ", ascOBTiBR=" + this.ascOBTiBR + ", ascOBTiAC=" + this.ascOBTiAC + ", ascOBTiCO=" + this.ascOBTiCO + ", ascOBTiFF=" + this.ascOBTiFF + ", ascOBTiRF=" + this.ascOBTiRF + ", ascOBTiSD=" + this.ascOBTiSD + Constants.CLOSER;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeDouble(this.latitude);
        dest.writeDouble(this.longitude);
        dest.writeString(this.name);
        dest.writeInt(this.type);
        dest.writeDouble(this.heading);
        dest.writeInt(this.atc);
        dest.writeInt(this.awc);
        dest.writeInt(this.adcMode);
        dest.writeInt(this.aeb);
        dest.writeInt(this.asc);
        dest.writeInt(this.ascFxdFC);
        dest.writeInt(this.ascFxdFR);
        dest.writeInt(this.ascFxdRC);
        dest.writeInt(this.ascFxdRR);
        dest.writeInt(this.ascFxdSD);
        dest.writeInt(this.ascOBTiBR);
        dest.writeInt(this.ascOBTiAC);
        dest.writeInt(this.ascOBTiCO);
        dest.writeInt(this.ascOBTiFF);
        dest.writeInt(this.ascOBTiRF);
        dest.writeInt(this.ascOBTiSD);
    }

    public CornerByCornerSettingPoint(double d, double d2, String name, int i, double d3, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.latitude = d;
        this.longitude = d2;
        this.name = name;
        this.type = i;
        this.heading = d3;
        this.atc = i2;
        this.awc = i3;
        this.adcMode = i4;
        this.aeb = i5;
        this.asc = i6;
        this.ascFxdFC = i7;
        this.ascFxdFR = i8;
        this.ascFxdRC = i9;
        this.ascFxdRR = i10;
        this.ascFxdSD = i11;
        this.ascOBTiBR = i12;
        this.ascOBTiAC = i13;
        this.ascOBTiCO = i14;
        this.ascOBTiFF = i15;
        this.ascOBTiRF = i16;
        this.ascOBTiSD = i17;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final String getName() {
        return this.name;
    }

    public /* synthetic */ CornerByCornerSettingPoint(double d, double d2, String str, int i, double d3, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, str, (i18 & 8) != 0 ? CornerByCornerSettingMarkerType.CBC.getValue() : i, d3, (i18 & 32) != 0 ? CornerByCornerParameterType.ATC.getDefaultValue() : i2, (i18 & 64) != 0 ? CornerByCornerParameterType.AWC.getDefaultValue() : i3, (i18 & 128) != 0 ? CornerByCornerParameterType.ADC_MODE.getDefaultValue() : i4, (i18 & 256) != 0 ? CornerByCornerParameterType.AEB.getDefaultValue() : i5, (i18 & 512) != 0 ? CornerByCornerParameterType.ASC.getDefaultValue() : i6, (i18 & 1024) != 0 ? CornerByCornerParameterType.ASC_FXD_FC.getDefaultValue() : i7, (i18 & 2048) != 0 ? CornerByCornerParameterType.ASC_FXD_FR.getDefaultValue() : i8, (i18 & 4096) != 0 ? CornerByCornerParameterType.ASC_FXD_RC.getDefaultValue() : i9, (i18 & 8192) != 0 ? CornerByCornerParameterType.ASC_FXD_RR.getDefaultValue() : i10, (i18 & 16384) != 0 ? CornerByCornerParameterType.ASC_FXD_SD.getDefaultValue() : i11, (32768 & i18) != 0 ? CornerByCornerParameterType.ASC_OBTI_BR.getDefaultValue() : i12, (65536 & i18) != 0 ? CornerByCornerParameterType.ASC_OBTI_AC.getDefaultValue() : i13, (131072 & i18) != 0 ? CornerByCornerParameterType.ASC_OBTI_CO.getDefaultValue() : i14, (262144 & i18) != 0 ? CornerByCornerParameterType.ASC_OBTI_FF.getDefaultValue() : i15, (524288 & i18) != 0 ? CornerByCornerParameterType.ASC_OBTI_RF.getDefaultValue() : i16, (i18 & 1048576) != 0 ? CornerByCornerParameterType.ASC_OBTI_SD.getDefaultValue() : i17);
    }

    public final int getType() {
        return this.type;
    }

    public final double getHeading() {
        return this.heading;
    }

    public final int getAtc() {
        return this.atc;
    }

    public final void setAtc(int i) {
        this.atc = i;
    }

    public final int getAwc() {
        return this.awc;
    }

    public final void setAwc(int i) {
        this.awc = i;
    }

    public final int getAdcMode() {
        return this.adcMode;
    }

    public final void setAdcMode(int i) {
        this.adcMode = i;
    }

    public final int getAeb() {
        return this.aeb;
    }

    public final void setAeb(int i) {
        this.aeb = i;
    }

    public final int getAsc() {
        return this.asc;
    }

    public final void setAsc(int i) {
        this.asc = i;
    }

    public final int getAscFxdFC() {
        return this.ascFxdFC;
    }

    public final void setAscFxdFC(int i) {
        this.ascFxdFC = i;
    }

    public final int getAscFxdFR() {
        return this.ascFxdFR;
    }

    public final void setAscFxdFR(int i) {
        this.ascFxdFR = i;
    }

    public final int getAscFxdRC() {
        return this.ascFxdRC;
    }

    public final void setAscFxdRC(int i) {
        this.ascFxdRC = i;
    }

    public final int getAscFxdRR() {
        return this.ascFxdRR;
    }

    public final void setAscFxdRR(int i) {
        this.ascFxdRR = i;
    }

    public final int getAscFxdSD() {
        return this.ascFxdSD;
    }

    public final void setAscFxdSD(int i) {
        this.ascFxdSD = i;
    }

    public final int getAscOBTiBR() {
        return this.ascOBTiBR;
    }

    public final void setAscOBTiBR(int i) {
        this.ascOBTiBR = i;
    }

    public final int getAscOBTiAC() {
        return this.ascOBTiAC;
    }

    public final void setAscOBTiAC(int i) {
        this.ascOBTiAC = i;
    }

    public final int getAscOBTiCO() {
        return this.ascOBTiCO;
    }

    public final void setAscOBTiCO(int i) {
        this.ascOBTiCO = i;
    }

    public final int getAscOBTiFF() {
        return this.ascOBTiFF;
    }

    public final void setAscOBTiFF(int i) {
        this.ascOBTiFF = i;
    }

    public final int getAscOBTiRF() {
        return this.ascOBTiRF;
    }

    public final void setAscOBTiRF(int i) {
        this.ascOBTiRF = i;
    }

    public final int getAscOBTiSD() {
        return this.ascOBTiSD;
    }

    public final void setAscOBTiSD(int i) {
        this.ascOBTiSD = i;
    }

    public final int getValueFromParameterType(CornerByCornerParameterType parameterType) {
        Intrinsics.checkNotNullParameter(parameterType, "parameterType");
        switch (WhenMappings.$EnumSwitchMapping$0[parameterType.ordinal()]) {
            case 1:
                return this.atc;
            case 2:
                return this.awc;
            case 3:
                return this.adcMode;
            case 4:
                return this.aeb;
            case 5:
                return this.asc;
            case 6:
                return this.ascFxdFC;
            case 7:
                return this.ascFxdFR;
            case 8:
                return this.ascFxdRC;
            case 9:
                return this.ascFxdRR;
            case 10:
                return this.ascFxdSD;
            case 11:
                return this.ascOBTiBR;
            case 12:
                return this.ascOBTiAC;
            case 13:
                return this.ascOBTiCO;
            case 14:
                return this.ascOBTiFF;
            case 15:
                return this.ascOBTiRF;
            case 16:
                return this.ascOBTiSD;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final int getRealValueFromParameterType(CornerByCornerParameterType parameterType) {
        Intrinsics.checkNotNullParameter(parameterType, "parameterType");
        switch (WhenMappings.$EnumSwitchMapping$0[parameterType.ordinal()]) {
            case 1:
                return this.atc + 7;
            case 2:
                return this.awc + 1;
            case 3:
                return this.adcMode;
            case 4:
                return this.aeb;
            case 5:
                return this.asc;
            case 6:
                return this.ascFxdFC;
            case 7:
                return this.ascFxdFR;
            case 8:
                return this.ascFxdRC;
            case 9:
                return this.ascFxdRR;
            case 10:
                return this.ascFxdSD;
            case 11:
                return this.ascOBTiBR;
            case 12:
                return this.ascOBTiAC;
            case 13:
                return this.ascOBTiCO;
            case 14:
                return this.ascOBTiFF;
            case 15:
                return this.ascOBTiRF;
            case 16:
                return this.ascOBTiSD;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void applyValueFromParameterType(CornerByCornerParameterType parameterType, int value) {
        Intrinsics.checkNotNullParameter(parameterType, "parameterType");
        switch (WhenMappings.$EnumSwitchMapping$0[parameterType.ordinal()]) {
            case 1:
                this.atc = value;
                return;
            case 2:
                this.awc = value;
                return;
            case 3:
                this.adcMode = value;
                return;
            case 4:
                this.aeb = value;
                return;
            case 5:
                this.asc = value;
                return;
            case 6:
                this.ascFxdFC = value;
                return;
            case 7:
                this.ascFxdFR = value;
                return;
            case 8:
                this.ascFxdRC = value;
                return;
            case 9:
                this.ascFxdRR = value;
                return;
            case 10:
                this.ascFxdSD = value;
                return;
            case 11:
                this.ascOBTiBR = value;
                return;
            case 12:
                this.ascOBTiAC = value;
                return;
            case 13:
                this.ascOBTiCO = value;
                return;
            case 14:
                this.ascOBTiFF = value;
                return;
            case 15:
                this.ascOBTiRF = value;
                return;
            case 16:
                this.ascOBTiSD = value;
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
