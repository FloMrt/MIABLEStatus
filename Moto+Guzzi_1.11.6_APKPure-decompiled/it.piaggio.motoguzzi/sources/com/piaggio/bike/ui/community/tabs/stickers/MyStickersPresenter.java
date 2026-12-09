package com.piaggio.bike.ui.community.tabs.stickers;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyStickersPresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/community/tabs/stickers/MyStickersPresenter;", "", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/community/tabs/stickers/MyStickersFragment;", "<init>", "(Lcom/piaggio/bike/ui/community/tabs/stickers/MyStickersFragment;)V", "start", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyStickersPresenter {
    private final MyStickersFragment view;

    public MyStickersPresenter(MyStickersFragment view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    public final void start() {
        this.view.setupViews();
    }
}
