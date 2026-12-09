package com.piaggio.bike.ui.community;

import android.text.format.DateUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.piaggio.bike.utils.ImageUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommunityPost.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/community/CommunityPost;", "", "image", "", "date", "", "<init>", "(Ljava/lang/String;J)V", "getImage", "()Ljava/lang/String;", "getDate", "()J", "type", "", "getType", "()I", "ShareClickListener", "ViewHolder", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CommunityPost {
    private final long date;
    private final String image;

    /* JADX INFO: compiled from: CommunityPost.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/community/CommunityPost$ShareClickListener;", "", "onShareClick", "", "pos", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface ShareClickListener {
        void onShareClick(int pos);
    }

    public final int getType() {
        return 312;
    }

    public CommunityPost(String image, long j) {
        Intrinsics.checkNotNullParameter(image, "image");
        this.image = image;
        this.date = j;
    }

    public final long getDate() {
        return this.date;
    }

    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: compiled from: CommunityPost.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\r\u0010\u0014\u001a\u00020\rH\u0000¢\u0006\u0002\b\u0015R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/ui/community/CommunityPost$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "ivPhoto", "Landroid/widget/ImageView;", "tvDate", "Landroid/widget/TextView;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/piaggio/bike/ui/community/CommunityPost$ShareClickListener;", "bindView", "", "post", "Lcom/piaggio/bike/ui/community/CommunityPost;", "payloads", "", "", "setShareClickListener", "onShareClick", "onShareClick$app_motoguzziRelease", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        private ImageView ivPhoto;
        private ShareClickListener listener;
        private TextView tvDate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }

        public final void bindView(CommunityPost post, List<? extends Object> payloads) {
            Intrinsics.checkNotNullParameter(post, "post");
            Intrinsics.checkNotNullParameter(payloads, "payloads");
            ImageView imageView = this.ivPhoto;
            if (imageView != null) {
                ImageUtils.INSTANCE.setImageWithCrop(imageView, post.getImage(), null);
            }
            TextView textView = this.tvDate;
            Intrinsics.checkNotNull(textView);
            textView.setText(DateUtils.formatDateTime(this.itemView.getContext(), post.getDate(), 32795));
        }

        public final void setShareClickListener(ShareClickListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.listener = listener;
        }

        public final void onShareClick$app_motoguzziRelease() {
            ShareClickListener shareClickListener = this.listener;
            Intrinsics.checkNotNull(shareClickListener);
            shareClickListener.onShareClick(getAdapterPosition());
        }
    }
}
