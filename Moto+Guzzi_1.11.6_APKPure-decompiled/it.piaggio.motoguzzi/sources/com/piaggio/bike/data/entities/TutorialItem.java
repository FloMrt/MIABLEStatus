package com.piaggio.bike.data.entities;

import com.google.gson.annotations.SerializedName;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Pojo.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/piaggio/bike/data/entities/TutorialItem;", "Ljava/io/Serializable;", "imageAssetKey", "", "titleKey", "contentKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImageAssetKey", "()Ljava/lang/String;", "getTitleKey", "getContentKey", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TutorialItem implements Serializable {

    @SerializedName("content_key")
    private final String contentKey;

    @SerializedName("image_asset_key")
    private final String imageAssetKey;

    @SerializedName("title_key")
    private final String titleKey;

    public static /* synthetic */ TutorialItem copy$default(TutorialItem tutorialItem, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tutorialItem.imageAssetKey;
        }
        if ((i & 2) != 0) {
            str2 = tutorialItem.titleKey;
        }
        if ((i & 4) != 0) {
            str3 = tutorialItem.contentKey;
        }
        return tutorialItem.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImageAssetKey() {
        return this.imageAssetKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleKey() {
        return this.titleKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContentKey() {
        return this.contentKey;
    }

    public final TutorialItem copy(String imageAssetKey, String titleKey, String contentKey) {
        Intrinsics.checkNotNullParameter(imageAssetKey, "imageAssetKey");
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(contentKey, "contentKey");
        return new TutorialItem(imageAssetKey, titleKey, contentKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TutorialItem)) {
            return false;
        }
        TutorialItem tutorialItem = (TutorialItem) other;
        return Intrinsics.areEqual(this.imageAssetKey, tutorialItem.imageAssetKey) && Intrinsics.areEqual(this.titleKey, tutorialItem.titleKey) && Intrinsics.areEqual(this.contentKey, tutorialItem.contentKey);
    }

    public int hashCode() {
        return (((this.imageAssetKey.hashCode() * 31) + this.titleKey.hashCode()) * 31) + this.contentKey.hashCode();
    }

    public String toString() {
        return "TutorialItem(imageAssetKey=" + this.imageAssetKey + ", titleKey=" + this.titleKey + ", contentKey=" + this.contentKey + Constants.CLOSER;
    }

    public TutorialItem(String imageAssetKey, String titleKey, String contentKey) {
        Intrinsics.checkNotNullParameter(imageAssetKey, "imageAssetKey");
        Intrinsics.checkNotNullParameter(titleKey, "titleKey");
        Intrinsics.checkNotNullParameter(contentKey, "contentKey");
        this.imageAssetKey = imageAssetKey;
        this.titleKey = titleKey;
        this.contentKey = contentKey;
    }

    public final String getImageAssetKey() {
        return this.imageAssetKey;
    }

    public final String getTitleKey() {
        return this.titleKey;
    }

    public final String getContentKey() {
        return this.contentKey;
    }
}
