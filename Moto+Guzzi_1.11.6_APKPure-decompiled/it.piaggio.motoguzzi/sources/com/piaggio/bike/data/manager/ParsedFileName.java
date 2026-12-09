package com.piaggio.bike.data.manager;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CornerByCornerManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/piaggio/bike/data/manager/ParsedFileName;", "", "circuitName", "", "settingName", "date", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)V", "getCircuitName", "()Ljava/lang/String;", "getSettingName", "getDate", "()Ljava/util/Date;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class ParsedFileName {
    private final String circuitName;
    private final Date date;
    private final String settingName;

    public static /* synthetic */ ParsedFileName copy$default(ParsedFileName parsedFileName, String str, String str2, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            str = parsedFileName.circuitName;
        }
        if ((i & 2) != 0) {
            str2 = parsedFileName.settingName;
        }
        if ((i & 4) != 0) {
            date = parsedFileName.date;
        }
        return parsedFileName.copy(str, str2, date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCircuitName() {
        return this.circuitName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSettingName() {
        return this.settingName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getDate() {
        return this.date;
    }

    public final ParsedFileName copy(String circuitName, String settingName, Date date) {
        Intrinsics.checkNotNullParameter(circuitName, "circuitName");
        Intrinsics.checkNotNullParameter(settingName, "settingName");
        return new ParsedFileName(circuitName, settingName, date);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParsedFileName)) {
            return false;
        }
        ParsedFileName parsedFileName = (ParsedFileName) other;
        return Intrinsics.areEqual(this.circuitName, parsedFileName.circuitName) && Intrinsics.areEqual(this.settingName, parsedFileName.settingName) && Intrinsics.areEqual(this.date, parsedFileName.date);
    }

    public int hashCode() {
        int iHashCode = ((this.circuitName.hashCode() * 31) + this.settingName.hashCode()) * 31;
        Date date = this.date;
        return iHashCode + (date == null ? 0 : date.hashCode());
    }

    public String toString() {
        return "ParsedFileName(circuitName=" + this.circuitName + ", settingName=" + this.settingName + ", date=" + this.date + Constants.CLOSER;
    }

    public ParsedFileName(String circuitName, String settingName, Date date) {
        Intrinsics.checkNotNullParameter(circuitName, "circuitName");
        Intrinsics.checkNotNullParameter(settingName, "settingName");
        this.circuitName = circuitName;
        this.settingName = settingName;
        this.date = date;
    }

    public final String getCircuitName() {
        return this.circuitName;
    }

    public final String getSettingName() {
        return this.settingName;
    }

    public final Date getDate() {
        return this.date;
    }
}
