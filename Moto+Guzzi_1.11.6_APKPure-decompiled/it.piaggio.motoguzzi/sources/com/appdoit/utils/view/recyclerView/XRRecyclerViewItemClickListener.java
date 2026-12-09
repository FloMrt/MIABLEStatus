package com.appdoit.utils.view.recyclerView;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: XRRecyclerViewItemClickListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\fH\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J \u0010\u0013\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H&J \u0010\u0017\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H&R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/appdoit/utils/view/recyclerView/XRRecyclerViewItemClickListener;", "Landroidx/recyclerview/widget/RecyclerView$OnItemTouchListener;", "<init>", "()V", "mGestureDetector", "Landroid/view/GestureDetector;", "longPressHandling", "", "onInterceptTouchEvent", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "e", "Landroid/view/MotionEvent;", "onTouchEvent", "", ViewHierarchyConstants.VIEW_KEY, "motionEvent", "onRequestDisallowInterceptTouchEvent", "disallowIntercept", "onItemClick", "Landroid/view/View;", "position", "", "onItemLongClick", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class XRRecyclerViewItemClickListener implements RecyclerView.OnItemTouchListener {
    private boolean longPressHandling;
    private GestureDetector mGestureDetector;

    public abstract boolean onItemClick(RecyclerView recyclerView, View view, int position);

    public abstract boolean onItemLongClick(RecyclerView recyclerView, View view, int position);

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean disallowIntercept) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public boolean onInterceptTouchEvent(final RecyclerView recyclerView, MotionEvent e) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.mGestureDetector == null) {
            this.mGestureDetector = new GestureDetector(recyclerView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.appdoit.utils.view.recyclerView.XRRecyclerViewItemClickListener.onInterceptTouchEvent.1
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onSingleTapUp(MotionEvent ev) {
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    View viewFindChildViewUnder = recyclerView.findChildViewUnder(ev.getX(), ev.getY());
                    if (viewFindChildViewUnder == null) {
                        return false;
                    }
                    return this.onItemClick(recyclerView, viewFindChildViewUnder, recyclerView.getChildAdapterPosition(viewFindChildViewUnder));
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public void onLongPress(MotionEvent ev) {
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    View viewFindChildViewUnder = recyclerView.findChildViewUnder(ev.getX(), ev.getY());
                    if (viewFindChildViewUnder != null) {
                        int childAdapterPosition = recyclerView.getChildAdapterPosition(viewFindChildViewUnder);
                        XRRecyclerViewItemClickListener xRRecyclerViewItemClickListener = this;
                        xRRecyclerViewItemClickListener.longPressHandling = xRRecyclerViewItemClickListener.onItemLongClick(recyclerView, viewFindChildViewUnder, childAdapterPosition);
                    }
                }

                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public boolean onDown(MotionEvent ev) {
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    this.longPressHandling = false;
                    return super.onDown(ev);
                }
            });
        }
        GestureDetector gestureDetector = this.mGestureDetector;
        Intrinsics.checkNotNull(gestureDetector);
        return gestureDetector.onTouchEvent(e) || this.longPressHandling;
    }
}
