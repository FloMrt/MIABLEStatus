package com.appdoit.utils.view.recyclerView;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: XRRecyclerViewSimpleItemClickListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J \u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/appdoit/utils/view/recyclerView/XRRecyclerViewSimpleItemClickListener;", "Lcom/appdoit/utils/view/recyclerView/XRRecyclerViewItemClickListener;", "<init>", "()V", "onItemClick", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "position", "", "onItemLongClick", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class XRRecyclerViewSimpleItemClickListener extends XRRecyclerViewItemClickListener {
    @Override // com.appdoit.utils.view.recyclerView.XRRecyclerViewItemClickListener
    public boolean onItemClick(RecyclerView recyclerView, View view, int position) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(view, "view");
        return false;
    }

    @Override // com.appdoit.utils.view.recyclerView.XRRecyclerViewItemClickListener
    public boolean onItemLongClick(RecyclerView recyclerView, View view, int position) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(view, "view");
        return false;
    }
}
