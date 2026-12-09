package com.onesignal.common.modeling;

import com.onesignal.core.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: IModelStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/onesignal/common/modeling/ModelChangeTags;", "", "()V", ModelChangeTags.HYDRATE, "", ModelChangeTags.NORMAL, ModelChangeTags.NO_PROPOGATE, BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ModelChangeTags {
    public static final String HYDRATE = "HYDRATE";
    public static final ModelChangeTags INSTANCE = new ModelChangeTags();
    public static final String NORMAL = "NORMAL";
    public static final String NO_PROPOGATE = "NO_PROPOGATE";

    private ModelChangeTags() {
    }
}
