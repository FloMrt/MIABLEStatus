package com.piaggio.bike.data.featureflag;

import kotlin.Metadata;

/* JADX INFO: compiled from: NavigatorFeatureFlag.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/data/featureflag/NavigatorFeatureFlag;", "Lcom/piaggio/bike/data/featureflag/FeatureFlag;", "<init>", "()V", "isEnabled", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigatorFeatureFlag implements FeatureFlag {
    public static final NavigatorFeatureFlag INSTANCE = new NavigatorFeatureFlag();

    @Override // com.piaggio.bike.data.featureflag.FeatureFlag
    public boolean isEnabled() {
        return false;
    }

    private NavigatorFeatureFlag() {
    }
}
