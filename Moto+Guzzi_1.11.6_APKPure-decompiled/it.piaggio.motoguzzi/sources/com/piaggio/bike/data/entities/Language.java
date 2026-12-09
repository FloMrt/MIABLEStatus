package com.piaggio.bike.data.entities;

import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Pojo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/piaggio/bike/data/entities/Language;", "Ljava/io/Serializable;", "languageCode", "", "manualUrl", "cxcManualUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLanguageCode", "()Ljava/lang/String;", "getManualUrl", "getCxcManualUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Language implements Serializable {

    @SerializedName("cxc_manual_url")
    private final String cxcManualUrl;

    @SerializedName("language_code")
    private final String languageCode;

    @SerializedName("manual_url")
    private final String manualUrl;

    public static /* synthetic */ Language copy$default(Language language, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = language.languageCode;
        }
        if ((i & 2) != 0) {
            str2 = language.manualUrl;
        }
        if ((i & 4) != 0) {
            str3 = language.cxcManualUrl;
        }
        return language.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLanguageCode() {
        return this.languageCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getManualUrl() {
        return this.manualUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCxcManualUrl() {
        return this.cxcManualUrl;
    }

    public final Language copy(String languageCode, String manualUrl, String cxcManualUrl) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        return new Language(languageCode, manualUrl, cxcManualUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Language)) {
            return false;
        }
        Language language = (Language) other;
        return Intrinsics.areEqual(this.languageCode, language.languageCode) && Intrinsics.areEqual(this.manualUrl, language.manualUrl) && Intrinsics.areEqual(this.cxcManualUrl, language.cxcManualUrl);
    }

    public int hashCode() {
        int iHashCode = this.languageCode.hashCode() * 31;
        String str = this.manualUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cxcManualUrl;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "Language(languageCode=" + this.languageCode + ", manualUrl=" + this.manualUrl + ", cxcManualUrl=" + this.cxcManualUrl + Constants.CLOSER;
    }

    public Language(String languageCode, String str, String str2) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        this.languageCode = languageCode;
        this.manualUrl = str;
        this.cxcManualUrl = str2;
    }

    public final String getLanguageCode() {
        return this.languageCode;
    }

    public final String getManualUrl() {
        return this.manualUrl;
    }

    public final String getCxcManualUrl() {
        return this.cxcManualUrl;
    }
}
