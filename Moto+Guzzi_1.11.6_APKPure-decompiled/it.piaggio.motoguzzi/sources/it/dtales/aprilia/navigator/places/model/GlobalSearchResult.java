package it.dtales.aprilia.navigator.places.model;

import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GlobalSearchResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lit/dtales/aprilia/navigator/places/model/GlobalSearchResult;", "", "result", "", "<init>", "(Ljava/lang/String;)V", "getResult", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GlobalSearchResult {

    @SerializedName("resultType")
    private final String result;

    public static /* synthetic */ GlobalSearchResult copy$default(GlobalSearchResult globalSearchResult, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = globalSearchResult.result;
        }
        return globalSearchResult.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    public final GlobalSearchResult copy(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new GlobalSearchResult(result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GlobalSearchResult) && Intrinsics.areEqual(this.result, ((GlobalSearchResult) other).result);
    }

    public int hashCode() {
        return this.result.hashCode();
    }

    public String toString() {
        return "GlobalSearchResult(result=" + this.result + Constants.CLOSER;
    }

    public GlobalSearchResult(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.result = result;
    }

    public final String getResult() {
        return this.result;
    }
}
