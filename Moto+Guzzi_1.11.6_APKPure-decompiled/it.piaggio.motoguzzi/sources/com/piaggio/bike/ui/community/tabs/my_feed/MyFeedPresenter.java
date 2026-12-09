package com.piaggio.bike.ui.community.tabs.my_feed;

import android.content.Context;
import com.appdoit.utils.intent.IntentUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.piaggio.bike.BuildConfig;
import com.piaggio.bike.ui.community.CommunityPost;
import com.piaggio.bike.ui.community.PhotoUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.olingo.odata2.core.ep.util.FormatXml;

/* JADX INFO: compiled from: MyFeedPresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/ui/community/tabs/my_feed/MyFeedPresenter;", "", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/community/tabs/my_feed/MyFeedFragment;", "<init>", "(Lcom/piaggio/bike/ui/community/tabs/my_feed/MyFeedFragment;)V", FormatXml.ATOM_FEED, "", "Lcom/piaggio/bike/ui/community/CommunityPost;", "files", "Ljava/io/File;", "myFeed", "getMyFeed", "()Ljava/util/List;", "start", "", "onResume", "deletePost", "position", "", "sharePost", "post", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyFeedPresenter {
    private List<CommunityPost> feed;
    private List<File> files;
    private final MyFeedFragment view;

    public final void start() {
    }

    public MyFeedPresenter(MyFeedFragment view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    private final List<CommunityPost> getMyFeed() {
        PhotoUtils photoUtils = PhotoUtils.INSTANCE;
        Context contextRequireContext = this.view.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.files = ArraysKt.toMutableList(photoUtils.getFeedImages(contextRequireContext));
        ArrayList arrayList = new ArrayList();
        List<File> list = this.files;
        Intrinsics.checkNotNull(list);
        for (File file : list) {
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            arrayList.add(new CommunityPost(absolutePath, file.lastModified()));
        }
        return arrayList;
    }

    public final void onResume() {
        this.feed = getMyFeed();
        this.view.setupViews();
        MyFeedFragment myFeedFragment = this.view;
        List<CommunityPost> list = this.feed;
        Intrinsics.checkNotNull(list);
        myFeedFragment.updateList$app_motoguzziRelease(list);
    }

    public final void deletePost(int position) {
        File fileRemove;
        List<File> list = this.files;
        if (list != null && (fileRemove = list.remove(position)) != null) {
            fileRemove.delete();
        }
        List<CommunityPost> list2 = this.feed;
        if (list2 != null) {
            list2.remove(position);
        }
        MyFeedFragment myFeedFragment = this.view;
        List<CommunityPost> list3 = this.feed;
        Intrinsics.checkNotNull(list3);
        myFeedFragment.updateList$app_motoguzziRelease(list3);
    }

    public final void sharePost(CommunityPost post) {
        Intrinsics.checkNotNullParameter(post, "post");
        IntentUtils intentUtils = IntentUtils.INSTANCE;
        Context contextRequireContext = this.view.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        intentUtils.sharePhoto(contextRequireContext, BuildConfig.APPLICATION_ID, new File(post.getImage()));
    }
}
