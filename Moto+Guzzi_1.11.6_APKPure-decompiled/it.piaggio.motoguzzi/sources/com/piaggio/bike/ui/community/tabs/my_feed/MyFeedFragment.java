package com.piaggio.bike.ui.community.tabs.my_feed;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.appdoit.utils.image.XRImageUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.databinding.FragmentCommunityMyFeedBinding;
import com.piaggio.bike.databinding.ViewCommunityPhotoItemBinding;
import com.piaggio.bike.ui.commons.dialog.MessageDialogKt;
import com.piaggio.bike.ui.community.CommunityPost;
import com.piaggio.bike.ui.community.photo.PhotoActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyFeedFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001d\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u001a\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0017\u001a\u00020\nH\u0002J\u0006\u0010\u0018\u001a\u00020\nJ\u001b\u0010\u0019\u001a\u00020\n2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u001bH\u0000¢\u0006\u0002\b\u001cR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/piaggio/bike/ui/community/tabs/my_feed/MyFeedFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentCommunityMyFeedBinding;", "<init>", "()V", "presenter", "Lcom/piaggio/bike/ui/community/tabs/my_feed/MyFeedPresenter;", "adapter", "Lcom/piaggio/bike/ui/community/tabs/my_feed/MyFeedFragment$FeedRecyclerViewAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "onResume", "deleteItem", "item", "Lcom/piaggio/bike/ui/community/CommunityPost;", "position", "", "shareItem", "onTakePicture", "setupViews", "updateList", "list", "", "updateList$app_motoguzziRelease", "Companion", "FeedRecyclerViewAdapter", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyFeedFragment extends BaseViewBindingFragment<FragmentCommunityMyFeedBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FeedRecyclerViewAdapter adapter;
    private MyFeedPresenter presenter;

    @JvmStatic
    public static final MyFeedFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.community.tabs.my_feed.MyFeedFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: MyFeedFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentCommunityMyFeedBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentCommunityMyFeedBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentCommunityMyFeedBinding;", 0);
        }

        public final FragmentCommunityMyFeedBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentCommunityMyFeedBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentCommunityMyFeedBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public MyFeedFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: MyFeedFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/community/tabs/my_feed/MyFeedFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/community/tabs/my_feed/MyFeedFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final MyFeedFragment newInstance() {
            return new MyFeedFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.presenter = new MyFeedPresenter(this);
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        MyFeedPresenter myFeedPresenter = this.presenter;
        if (myFeedPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            myFeedPresenter = null;
        }
        myFeedPresenter.start();
        getViewBinding().myFeedTakePictureButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.community.tabs.my_feed.MyFeedFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.onTakePicture();
            }
        });
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        MyFeedPresenter myFeedPresenter = this.presenter;
        if (myFeedPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            myFeedPresenter = null;
        }
        myFeedPresenter.onResume();
    }

    private final void deleteItem(CommunityPost item, final int position) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MessageDialogKt.createMessageDialog(contextRequireContext, R.string.fun_photo_delete_item_title_alert, R.string.fun_photo_delete_item_message_alert, (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.ui.community.tabs.my_feed.MyFeedFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MyFeedFragment.deleteItem$lambda$0(this.f$0, position);
            }
        }, (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.ui.community.tabs.my_feed.MyFeedFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit deleteItem$lambda$0(MyFeedFragment myFeedFragment, int i) {
        MyFeedPresenter myFeedPresenter = myFeedFragment.presenter;
        if (myFeedPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            myFeedPresenter = null;
        }
        myFeedPresenter.deletePost(i);
        return Unit.INSTANCE;
    }

    private final void shareItem(CommunityPost item) {
        MyFeedPresenter myFeedPresenter = this.presenter;
        if (myFeedPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            myFeedPresenter = null;
        }
        myFeedPresenter.sharePost(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTakePicture() {
        PhotoActivity.Companion companion = PhotoActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext);
    }

    public final void setupViews() {
        this.adapter = new FeedRecyclerViewAdapter(null, new Function1() { // from class: com.piaggio.bike.ui.community.tabs.my_feed.MyFeedFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyFeedFragment.setupViews$lambda$0(this.f$0, (CommunityPost) obj);
            }
        }, new Function2() { // from class: com.piaggio.bike.ui.community.tabs.my_feed.MyFeedFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MyFeedFragment.setupViews$lambda$1(this.f$0, (CommunityPost) obj, ((Integer) obj2).intValue());
            }
        }, 1, null);
        getViewBinding().myFeedRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        getViewBinding().myFeedRecyclerView.setAdapter(this.adapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViews$lambda$0(MyFeedFragment myFeedFragment, CommunityPost it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        myFeedFragment.shareItem(it2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViews$lambda$1(MyFeedFragment myFeedFragment, CommunityPost item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        myFeedFragment.deleteItem(item, i);
        return Unit.INSTANCE;
    }

    public final void updateList$app_motoguzziRelease(List<CommunityPost> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        RecyclerView.Adapter adapter = getViewBinding().myFeedRecyclerView.getAdapter();
        FeedRecyclerViewAdapter feedRecyclerViewAdapter = adapter instanceof FeedRecyclerViewAdapter ? (FeedRecyclerViewAdapter) adapter : null;
        if (feedRecyclerViewAdapter != null) {
            feedRecyclerViewAdapter.updateData(list);
        }
        getViewBinding().emptyView.setVisibility(!list.isEmpty() ? 8 : 0);
    }

    /* JADX INFO: compiled from: MyFeedFragment.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001 Br\u0012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007\u00126\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000eH\u0016J\u001c\u0010\u0019\u001a\u00020\u000b2\n\u0010\u001a\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u001b\u001a\u00020\u000eH\u0016J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0014\u0010\u001e\u001a\u00020\u000b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R)\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n \u0014*\u0004\u0018\u00010\u00130\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/piaggio/bike/ui/community/tabs/my_feed/MyFeedFragment$FeedRecyclerViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/piaggio/bike/ui/community/tabs/my_feed/MyFeedFragment$FeedRecyclerViewAdapter$ViewHolder;", "mValues", "", "Lcom/piaggio/bike/ui/community/CommunityPost;", "onShareItem", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "post", "", "onDeleteItem", "Lkotlin/Function2;", "", "position", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "TAG", "", "kotlin.jvm.PlatformType", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "getItemCount", "getItemId", "", "updateData", "data", "ViewHolder", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FeedRecyclerViewAdapter extends RecyclerView.Adapter<ViewHolder> {
        private final String TAG;
        private List<CommunityPost> mValues;
        private final Function2<CommunityPost, Integer, Unit> onDeleteItem;
        private final Function1<CommunityPost, Unit> onShareItem;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int position) {
            return position;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public FeedRecyclerViewAdapter(List<CommunityPost> mValues, Function1<? super CommunityPost, Unit> onShareItem, Function2<? super CommunityPost, ? super Integer, Unit> onDeleteItem) {
            Intrinsics.checkNotNullParameter(mValues, "mValues");
            Intrinsics.checkNotNullParameter(onShareItem, "onShareItem");
            Intrinsics.checkNotNullParameter(onDeleteItem, "onDeleteItem");
            this.mValues = mValues;
            this.onShareItem = onShareItem;
            this.onDeleteItem = onDeleteItem;
            this.TAG = FeedRecyclerViewAdapter.class.getName();
            setHasStableIds(true);
        }

        public /* synthetic */ FeedRecyclerViewAdapter(ArrayList arrayList, Function1 function1, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new ArrayList() : arrayList, function1, function2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            ViewCommunityPhotoItemBinding viewCommunityPhotoItemBindingInflate = ViewCommunityPhotoItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCommunityPhotoItemBindingInflate, "inflate(...)");
            return new ViewHolder(this, viewCommunityPhotoItemBindingInflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            CommunityPost communityPost = this.mValues.get(position);
            holder.getFeedImage().setImageBitmap(XRImageUtils.INSTANCE.decodeSampledBitmapFromPath(communityPost.getImage(), 800));
            Log.d(this.TAG, "item " + communityPost.getImage());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.mValues.size();
        }

        public final void updateData(List<CommunityPost> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.mValues = data;
            notifyDataSetChanged();
        }

        /* JADX INFO: compiled from: MyFeedFragment.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/community/tabs/my_feed/MyFeedFragment$FeedRecyclerViewAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/piaggio/bike/databinding/ViewCommunityPhotoItemBinding;", "<init>", "(Lcom/piaggio/bike/ui/community/tabs/my_feed/MyFeedFragment$FeedRecyclerViewAdapter;Lcom/piaggio/bike/databinding/ViewCommunityPhotoItemBinding;)V", "feedImage", "Landroid/widget/ImageView;", "getFeedImage", "()Landroid/widget/ImageView;", "feedDate", "Landroid/widget/TextView;", "getFeedDate", "()Landroid/widget/TextView;", "feedActionButton", "Landroid/widget/ImageButton;", "getFeedActionButton", "()Landroid/widget/ImageButton;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public final class ViewHolder extends RecyclerView.ViewHolder {
            private final ImageButton feedActionButton;
            private final TextView feedDate;
            private final ImageView feedImage;
            final /* synthetic */ FeedRecyclerViewAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolder(final FeedRecyclerViewAdapter feedRecyclerViewAdapter, ViewCommunityPhotoItemBinding itemBinding) {
                super(itemBinding.getRoot());
                Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
                this.this$0 = feedRecyclerViewAdapter;
                ImageView feedPhoto = itemBinding.feedPhoto;
                Intrinsics.checkNotNullExpressionValue(feedPhoto, "feedPhoto");
                this.feedImage = feedPhoto;
                TextView feedDate = itemBinding.feedDate;
                Intrinsics.checkNotNullExpressionValue(feedDate, "feedDate");
                this.feedDate = feedDate;
                ImageButton feedAction = itemBinding.feedAction;
                Intrinsics.checkNotNullExpressionValue(feedAction, "feedAction");
                this.feedActionButton = feedAction;
                feedAction.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.community.tabs.my_feed.MyFeedFragment$FeedRecyclerViewAdapter$ViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MyFeedFragment.FeedRecyclerViewAdapter.ViewHolder._init_$lambda$0(this.f$0, feedRecyclerViewAdapter, view);
                    }
                });
            }

            public final ImageView getFeedImage() {
                return this.feedImage;
            }

            public final TextView getFeedDate() {
                return this.feedDate;
            }

            public final ImageButton getFeedActionButton() {
                return this.feedActionButton;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void _init_$lambda$0(final ViewHolder viewHolder, final FeedRecyclerViewAdapter feedRecyclerViewAdapter, View view) {
                PopupMenu popupMenu = new PopupMenu(viewHolder.itemView.getContext(), view);
                popupMenu.getMenuInflater().inflate(R.menu.fragment_my_feed_item_menu, popupMenu.getMenu());
                popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: com.piaggio.bike.ui.community.tabs.my_feed.MyFeedFragment$FeedRecyclerViewAdapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        return MyFeedFragment.FeedRecyclerViewAdapter.ViewHolder.lambda$0$0(feedRecyclerViewAdapter, viewHolder, menuItem);
                    }
                });
                popupMenu.show();
            }

            static final boolean lambda$0$0(FeedRecyclerViewAdapter feedRecyclerViewAdapter, ViewHolder viewHolder, MenuItem menuItem) {
                CommunityPost communityPost = (CommunityPost) CollectionsKt.getOrNull(feedRecyclerViewAdapter.mValues, viewHolder.getLayoutPosition());
                if (communityPost == null) {
                    return true;
                }
                int itemId = menuItem.getItemId();
                if (itemId == R.id.actionShare) {
                    feedRecyclerViewAdapter.onShareItem.invoke(communityPost);
                    return true;
                }
                if (itemId != R.id.actionDelete) {
                    return true;
                }
                feedRecyclerViewAdapter.onDeleteItem.invoke(communityPost, Integer.valueOf(viewHolder.getLayoutPosition()));
                return true;
            }
        }
    }
}
