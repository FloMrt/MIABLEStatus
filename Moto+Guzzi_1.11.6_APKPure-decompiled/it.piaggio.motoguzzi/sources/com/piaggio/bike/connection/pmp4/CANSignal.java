package com.piaggio.bike.connection.pmp4;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;

/* JADX INFO: compiled from: CanSignal.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003Jm\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0014\u0010+\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\u001e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0015¨\u0006/"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/CANSignal;", "", "name", "", "startBit", "", "length", "isBigEndian", "", "isSigned", "factor", "", TypedValues.CycleType.S_WAVE_OFFSET, "min", XmlMetadataConstants.EDM_PROPERTY_MAX_LENGTH_MAX_VALUE_LOWERCASE, "unit", "<init>", "(Ljava/lang/String;IIZZDDDDLjava/lang/String;)V", "getName", "()Ljava/lang/String;", "getStartBit", "()I", "getLength", "()Z", "getFactor", "()D", "getOffset", "getMin", "getMax", "getUnit", "byteSize", "getByteSize", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CANSignal {
    private final double factor;
    private final boolean isBigEndian;
    private final boolean isSigned;
    private final int length;
    private final double max;
    private final double min;
    private final String name;
    private final double offset;
    private final int startBit;
    private final String unit;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getUnit() {
        return this.unit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStartBit() {
        return this.startBit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getLength() {
        return this.length;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsBigEndian() {
        return this.isBigEndian;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsSigned() {
        return this.isSigned;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getFactor() {
        return this.factor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getOffset() {
        return this.offset;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getMin() {
        return this.min;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getMax() {
        return this.max;
    }

    public final CANSignal copy(String name, int startBit, int length, boolean isBigEndian, boolean isSigned, double factor, double offset, double min, double max, String unit) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(unit, "unit");
        return new CANSignal(name, startBit, length, isBigEndian, isSigned, factor, offset, min, max, unit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CANSignal)) {
            return false;
        }
        CANSignal cANSignal = (CANSignal) other;
        return Intrinsics.areEqual(this.name, cANSignal.name) && this.startBit == cANSignal.startBit && this.length == cANSignal.length && this.isBigEndian == cANSignal.isBigEndian && this.isSigned == cANSignal.isSigned && Double.compare(this.factor, cANSignal.factor) == 0 && Double.compare(this.offset, cANSignal.offset) == 0 && Double.compare(this.min, cANSignal.min) == 0 && Double.compare(this.max, cANSignal.max) == 0 && Intrinsics.areEqual(this.unit, cANSignal.unit);
    }

    public int hashCode() {
        return (((((((((((((((((this.name.hashCode() * 31) + Integer.hashCode(this.startBit)) * 31) + Integer.hashCode(this.length)) * 31) + Boolean.hashCode(this.isBigEndian)) * 31) + Boolean.hashCode(this.isSigned)) * 31) + Double.hashCode(this.factor)) * 31) + Double.hashCode(this.offset)) * 31) + Double.hashCode(this.min)) * 31) + Double.hashCode(this.max)) * 31) + this.unit.hashCode();
    }

    public String toString() {
        return "CANSignal(name=" + this.name + ", startBit=" + this.startBit + ", length=" + this.length + ", isBigEndian=" + this.isBigEndian + ", isSigned=" + this.isSigned + ", factor=" + this.factor + ", offset=" + this.offset + ", min=" + this.min + ", max=" + this.max + ", unit=" + this.unit + Constants.CLOSER;
    }

    public CANSignal(String name, int i, int i2, boolean z, boolean z2, double d, double d2, double d3, double d4, String unit) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.name = name;
        this.startBit = i;
        this.length = i2;
        this.isBigEndian = z;
        this.isSigned = z2;
        this.factor = d;
        this.offset = d2;
        this.min = d3;
        this.max = d4;
        this.unit = unit;
    }

    public final String getName() {
        return this.name;
    }

    public final int getStartBit() {
        return this.startBit;
    }

    public final int getLength() {
        return this.length;
    }

    public final boolean isBigEndian() {
        return this.isBigEndian;
    }

    public final boolean isSigned() {
        return this.isSigned;
    }

    public final double getFactor() {
        return this.factor;
    }

    public final double getOffset() {
        return this.offset;
    }

    public final double getMin() {
        return this.min;
    }

    public final double getMax() {
        return this.max;
    }

    public final String getUnit() {
        return this.unit;
    }

    public final int getByteSize() {
        return (this.length + 7) / 8;
    }
}
