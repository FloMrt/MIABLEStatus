package com.piaggio.bike.ui.navigator.main.searchview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.appdoit.utils.device.XRDisplayUtils;
import com.appdoit.utils.view.recyclerView.XRRecyclerViewSimpleItemClickListener;
import it.dtales.aprilia.navigator.places.model.SavedRoute;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: NavigatorSearchResultView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0014\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u0016J\u001a\u0010\u0017\u001a\u00020\u00122\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010J\u001a\u0010\u0018\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00120\u0010R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/searchview/NavigatorSearchResultView;", "Landroidx/recyclerview/widget/RecyclerView;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "searchResults", "Ljava/util/ArrayList;", "Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$IRow;", "searchAdapter", "Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter;", "onDeleteRouteListener", "Lkotlin/Function1;", "Lit/dtales/aprilia/navigator/places/model/SavedRoute;", "", "onClickItemListener", "setData", "totalResults", "", "setOnDeleteRouteListener", "setOnClickItemListener", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigatorSearchResultView extends RecyclerView {
    private Function1<? super SearchRecyclerViewAdapter.IRow, Unit> onClickItemListener;
    private Function1<? super SavedRoute, Unit> onDeleteRouteListener;
    private final SearchRecyclerViewAdapter searchAdapter;
    private ArrayList<SearchRecyclerViewAdapter.IRow> searchResults;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigatorSearchResultView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigatorSearchResultView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigatorSearchResultView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.searchResults = new ArrayList<>();
        SearchRecyclerViewAdapter searchRecyclerViewAdapter = new SearchRecyclerViewAdapter();
        this.searchAdapter = searchRecyclerViewAdapter;
        setAdapter(searchRecyclerViewAdapter);
        setLayoutManager(new LinearLayoutManager(context));
        setOnTouchListener(new View.OnTouchListener() { // from class: com.piaggio.bike.ui.navigator.main.searchview.NavigatorSearchResultView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return NavigatorSearchResultView._init_$lambda$0(view, motionEvent);
            }
        });
        new ItemTouchHelper(new SwipeToDeleteCallback() { // from class: com.piaggio.bike.ui.navigator.main.searchview.NavigatorSearchResultView$swipeToDeleteCallback$1
            @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
            public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
                Object obj = this.this$0.searchResults.get(bindingAdapterPosition);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.piaggio.bike.ui.navigator.main.searchview.SearchRecyclerViewAdapter.SavedRouteRow");
                SearchRecyclerViewAdapter.SavedRouteRow savedRouteRow = (SearchRecyclerViewAdapter.SavedRouteRow) obj;
                this.this$0.searchResults.remove(bindingAdapterPosition);
                this.this$0.searchAdapter.removeSavedRoute(bindingAdapterPosition);
                Function1 function1 = this.this$0.onDeleteRouteListener;
                if (function1 != null) {
                    function1.invoke(savedRouteRow.getSavedRoute());
                }
            }
        }).attachToRecyclerView(this);
        addOnItemTouchListener(new XRRecyclerViewSimpleItemClickListener() { // from class: com.piaggio.bike.ui.navigator.main.searchview.NavigatorSearchResultView.2
            @Override // com.appdoit.utils.view.recyclerView.XRRecyclerViewSimpleItemClickListener, com.appdoit.utils.view.recyclerView.XRRecyclerViewItemClickListener
            public boolean onItemClick(RecyclerView recyclerView, View view, int position) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(view, "view");
                Object obj = NavigatorSearchResultView.this.searchResults.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                SearchRecyclerViewAdapter.IRow iRow = (SearchRecyclerViewAdapter.IRow) obj;
                Function1 function1 = NavigatorSearchResultView.this.onClickItemListener;
                if (function1 == null) {
                    return true;
                }
                function1.invoke(iRow);
                return true;
            }
        });
    }

    public /* synthetic */ NavigatorSearchResultView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 1) {
            return false;
        }
        XRDisplayUtils xRDisplayUtils = XRDisplayUtils.INSTANCE;
        Intrinsics.checkNotNull(view);
        xRDisplayUtils.hideSoftInput(view);
        return false;
    }

    public final void setData(List<? extends SearchRecyclerViewAdapter.IRow> totalResults) {
        Intrinsics.checkNotNullParameter(totalResults, "totalResults");
        this.searchResults.clear();
        this.searchResults.addAll(totalResults);
        this.searchAdapter.refresh(totalResults);
    }

    public final void setOnDeleteRouteListener(Function1<? super SavedRoute, Unit> onDeleteRouteListener) {
        Intrinsics.checkNotNullParameter(onDeleteRouteListener, "onDeleteRouteListener");
        this.onDeleteRouteListener = onDeleteRouteListener;
    }

    public final void setOnClickItemListener(Function1<? super SearchRecyclerViewAdapter.IRow, Unit> onClickItemListener) {
        Intrinsics.checkNotNullParameter(onClickItemListener, "onClickItemListener");
        this.onClickItemListener = onClickItemListener;
    }
}
