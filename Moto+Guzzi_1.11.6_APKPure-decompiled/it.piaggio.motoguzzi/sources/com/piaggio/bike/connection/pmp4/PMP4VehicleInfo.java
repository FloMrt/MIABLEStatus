package com.piaggio.bike.connection.pmp4;

import com.piaggio.bike.data.entities.ServiceProgram;
import com.piaggio.bike.data.model.request.CheckDashboardStatusRequest;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PMP4VehicleInfo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\fJ\u0010\u0010\u0017\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0018\u0010\fJ\u0010\u0010\u0019\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\fJ\u0010\u0010\u001b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\fJ\u0010\u0010\u001d\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\fJL\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b \u0010!J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\u0007\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\b\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0012\u0010\f¨\u0006)"}, d2 = {"Lcom/piaggio/bike/connection/pmp4/PMP4VehicleInfo;", "", "idModelV", "Lkotlin/UInt;", "veicfg1", "veicfg2", "ppucfg1", "ppucfg2", CheckDashboardStatusRequest.GPS, "<init>", "(IIIIIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getIdModelV-pVg5ArA", "()I", ServiceProgram.Intervention.INSPECTION, "getVeicfg1-pVg5ArA", "getVeicfg2-pVg5ArA", "getPpucfg1-pVg5ArA", "getPpucfg2-pVg5ArA", "getGps-pVg5ArA", "component1", "component1-pVg5ArA", "component2", "component2-pVg5ArA", "component3", "component3-pVg5ArA", "component4", "component4-pVg5ArA", "component5", "component5-pVg5ArA", "component6", "component6-pVg5ArA", "copy", "copy-EzGyQNc", "(IIIIII)Lcom/piaggio/bike/connection/pmp4/PMP4VehicleInfo;", "equals", "", "other", "hashCode", "", "toString", "", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PMP4VehicleInfo {
    private final int gps;
    private final int idModelV;
    private final int ppucfg1;
    private final int ppucfg2;
    private final int veicfg1;
    private final int veicfg2;

    public /* synthetic */ PMP4VehicleInfo(int i, int i2, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: copy-EzGyQNc$default, reason: not valid java name */
    public static /* synthetic */ PMP4VehicleInfo m931copyEzGyQNc$default(PMP4VehicleInfo pMP4VehicleInfo, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = pMP4VehicleInfo.idModelV;
        }
        if ((i7 & 2) != 0) {
            i2 = pMP4VehicleInfo.veicfg1;
        }
        if ((i7 & 4) != 0) {
            i3 = pMP4VehicleInfo.veicfg2;
        }
        if ((i7 & 8) != 0) {
            i4 = pMP4VehicleInfo.ppucfg1;
        }
        if ((i7 & 16) != 0) {
            i5 = pMP4VehicleInfo.ppucfg2;
        }
        if ((i7 & 32) != 0) {
            i6 = pMP4VehicleInfo.gps;
        }
        int i8 = i5;
        int i9 = i6;
        return pMP4VehicleInfo.m938copyEzGyQNc(i, i2, i3, i4, i8, i9);
    }

    /* JADX INFO: renamed from: component1-pVg5ArA, reason: not valid java name and from getter */
    public final int getIdModelV() {
        return this.idModelV;
    }

    /* JADX INFO: renamed from: component2-pVg5ArA, reason: not valid java name and from getter */
    public final int getVeicfg1() {
        return this.veicfg1;
    }

    /* JADX INFO: renamed from: component3-pVg5ArA, reason: not valid java name and from getter */
    public final int getVeicfg2() {
        return this.veicfg2;
    }

    /* JADX INFO: renamed from: component4-pVg5ArA, reason: not valid java name and from getter */
    public final int getPpucfg1() {
        return this.ppucfg1;
    }

    /* JADX INFO: renamed from: component5-pVg5ArA, reason: not valid java name and from getter */
    public final int getPpucfg2() {
        return this.ppucfg2;
    }

    /* JADX INFO: renamed from: component6-pVg5ArA, reason: not valid java name and from getter */
    public final int getGps() {
        return this.gps;
    }

    /* JADX INFO: renamed from: copy-EzGyQNc, reason: not valid java name */
    public final PMP4VehicleInfo m938copyEzGyQNc(int idModelV, int veicfg1, int veicfg2, int ppucfg1, int ppucfg2, int gps) {
        return new PMP4VehicleInfo(idModelV, veicfg1, veicfg2, ppucfg1, ppucfg2, gps, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PMP4VehicleInfo)) {
            return false;
        }
        PMP4VehicleInfo pMP4VehicleInfo = (PMP4VehicleInfo) other;
        return this.idModelV == pMP4VehicleInfo.idModelV && this.veicfg1 == pMP4VehicleInfo.veicfg1 && this.veicfg2 == pMP4VehicleInfo.veicfg2 && this.ppucfg1 == pMP4VehicleInfo.ppucfg1 && this.ppucfg2 == pMP4VehicleInfo.ppucfg2 && this.gps == pMP4VehicleInfo.gps;
    }

    public int hashCode() {
        return (((((((((UInt.m1480hashCodeimpl(this.idModelV) * 31) + UInt.m1480hashCodeimpl(this.veicfg1)) * 31) + UInt.m1480hashCodeimpl(this.veicfg2)) * 31) + UInt.m1480hashCodeimpl(this.ppucfg1)) * 31) + UInt.m1480hashCodeimpl(this.ppucfg2)) * 31) + UInt.m1480hashCodeimpl(this.gps);
    }

    public String toString() {
        return "PMP4VehicleInfo(idModelV=" + UInt.m1514toStringimpl(this.idModelV) + ", veicfg1=" + UInt.m1514toStringimpl(this.veicfg1) + ", veicfg2=" + UInt.m1514toStringimpl(this.veicfg2) + ", ppucfg1=" + UInt.m1514toStringimpl(this.ppucfg1) + ", ppucfg2=" + UInt.m1514toStringimpl(this.ppucfg2) + ", gps=" + UInt.m1514toStringimpl(this.gps) + Constants.CLOSER;
    }

    private PMP4VehicleInfo(int i, int i2, int i3, int i4, int i5, int i6) {
        this.idModelV = i;
        this.veicfg1 = i2;
        this.veicfg2 = i3;
        this.ppucfg1 = i4;
        this.ppucfg2 = i5;
        this.gps = i6;
    }

    /* JADX INFO: renamed from: getIdModelV-pVg5ArA, reason: not valid java name */
    public final int m940getIdModelVpVg5ArA() {
        return this.idModelV;
    }

    /* JADX INFO: renamed from: getVeicfg1-pVg5ArA, reason: not valid java name */
    public final int m943getVeicfg1pVg5ArA() {
        return this.veicfg1;
    }

    /* JADX INFO: renamed from: getVeicfg2-pVg5ArA, reason: not valid java name */
    public final int m944getVeicfg2pVg5ArA() {
        return this.veicfg2;
    }

    /* JADX INFO: renamed from: getPpucfg1-pVg5ArA, reason: not valid java name */
    public final int m941getPpucfg1pVg5ArA() {
        return this.ppucfg1;
    }

    /* JADX INFO: renamed from: getPpucfg2-pVg5ArA, reason: not valid java name */
    public final int m942getPpucfg2pVg5ArA() {
        return this.ppucfg2;
    }

    /* JADX INFO: renamed from: getGps-pVg5ArA, reason: not valid java name */
    public final int m939getGpspVg5ArA() {
        return this.gps;
    }
}
