package com.piaggio.bike.data.manager;

import com.onesignal.session.internal.influence.impl.InfluenceConstants;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CornerByCornerManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/piaggio/bike/data/manager/ParsedRoadFile;", "", "tag", "", "date", "Ljava/util/Date;", InfluenceConstants.TIME, "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "getDate", "()Ljava/util/Date;", "getTime", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class ParsedRoadFile {
    private final Date date;
    private final String tag;
    private final String time;

    public static /* synthetic */ ParsedRoadFile copy$default(ParsedRoadFile parsedRoadFile, String str, Date date, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = parsedRoadFile.tag;
        }
        if ((i & 2) != 0) {
            date = parsedRoadFile.date;
        }
        if ((i & 4) != 0) {
            str2 = parsedRoadFile.time;
        }
        return parsedRoadFile.copy(str, date, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Date getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    public final ParsedRoadFile copy(String tag, Date date, String time) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(time, "time");
        return new ParsedRoadFile(tag, date, time);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParsedRoadFile)) {
            return false;
        }
        ParsedRoadFile parsedRoadFile = (ParsedRoadFile) other;
        return Intrinsics.areEqual(this.tag, parsedRoadFile.tag) && Intrinsics.areEqual(this.date, parsedRoadFile.date) && Intrinsics.areEqual(this.time, parsedRoadFile.time);
    }

    public int hashCode() {
        int iHashCode = this.tag.hashCode() * 31;
        Date date = this.date;
        return ((iHashCode + (date == null ? 0 : date.hashCode())) * 31) + this.time.hashCode();
    }

    public String toString() {
        return "ParsedRoadFile(tag=" + this.tag + ", date=" + this.date + ", time=" + this.time + Constants.CLOSER;
    }

    public ParsedRoadFile(String tag, Date date, String time) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(time, "time");
        this.tag = tag;
        this.date = date;
        this.time = time;
    }

    public final String getTag() {
        return this.tag;
    }

    public final Date getDate() {
        return this.date;
    }

    public final String getTime() {
        return this.time;
    }
}
