package com.here.sdk.routing;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class SectionNotice {
    public SectionNoticeCode code;
    public NoticeSeverity severity;
    public List<ViolatedRestriction> violatedRestrictions = new ArrayList();

    public SectionNotice(SectionNoticeCode sectionNoticeCode, NoticeSeverity noticeSeverity) {
        this.code = sectionNoticeCode;
        this.severity = noticeSeverity;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SectionNotice)) {
            return false;
        }
        SectionNotice sectionNotice = (SectionNotice) obj;
        return Objects.equals(this.code, sectionNotice.code) && Objects.equals(this.severity, sectionNotice.severity) && Objects.equals(this.violatedRestrictions, sectionNotice.violatedRestrictions);
    }

    public int hashCode() {
        SectionNoticeCode sectionNoticeCode = this.code;
        int iHashCode = (217 + (sectionNoticeCode != null ? sectionNoticeCode.hashCode() : 0)) * 31;
        NoticeSeverity noticeSeverity = this.severity;
        int iHashCode2 = (iHashCode + (noticeSeverity != null ? noticeSeverity.hashCode() : 0)) * 31;
        List<ViolatedRestriction> list = this.violatedRestrictions;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }
}
