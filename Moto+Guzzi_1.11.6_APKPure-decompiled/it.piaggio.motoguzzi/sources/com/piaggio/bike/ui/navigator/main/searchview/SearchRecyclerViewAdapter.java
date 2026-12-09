package com.piaggio.bike.ui.navigator.main.searchview;

import android.animation.ObjectAnimator;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.databinding.FragmentNavigatorSearchItemBinding;
import it.dtales.aprilia.navigator.places.model.SavedRoute;
import it.dtales.aprilia.navigator.places.model.SearchResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SearchRecyclerViewAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\u0018\u0000 &2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0007&'()*+,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u001c\u0010\u000e\u001a\u00020\u000f2\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\rH\u0016J\u001c\u0010\u0012\u001a\u00020\u000f2\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u001c\u0010\u0015\u001a\u00020\u000f2\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0016H\u0002J\u001c\u0010\u0019\u001a\u00020\u000f2\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u001aH\u0002J\u001c\u0010\u001b\u001a\u00020\u000f2\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\rH\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\rH\u0016J\u0014\u0010 \u001a\u00020\u000f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\"J\u000e\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\rJ\u0010\u0010%\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0016R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082D¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$ViewHolder;", "<init>", "()V", "mValues", "Ljava/util/ArrayList;", "Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$IRow;", "Lkotlin/collections/ArrayList;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "onBindHeader", "row", "Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$HeaderRow;", "onBindSearchResult", "Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$SearchResultRow;", "waypointSeparator", "", "onBindSavedDestination", "Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$SavedDestinationRow;", "onBindSavedRoute", "Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$SavedRouteRow;", "getItemCount", "getItemId", "", "refresh", "data", "", "removeSavedRoute", FirebaseAnalytics.Param.INDEX, "getItemViewType", "Companion", "IRow", "HeaderRow", "SearchResultRow", "SavedRouteRow", "SavedDestinationRow", "ViewHolder", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SearchRecyclerViewAdapter extends RecyclerView.Adapter<ViewHolder> {
    public static final int TYPE_HEADER = 0;
    public static final int TYPE_SAVED_DESTINATION = 3;
    public static final int TYPE_SAVED_ROUTE = 2;
    public static final int TYPE_SEARCH_RESULT = 1;
    private final ArrayList<IRow> mValues = new ArrayList<>();
    private final String waypointSeparator;

    /* JADX INFO: compiled from: SearchRecyclerViewAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$IRow;", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface IRow {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    public SearchRecyclerViewAdapter() {
        setHasStableIds(true);
        this.waypointSeparator = " - ";
    }

    /* JADX INFO: compiled from: SearchRecyclerViewAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$HeaderRow;", "Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$IRow;", "title", "", "<init>", "(I)V", "getTitle", "()I", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class HeaderRow implements IRow {
        private final int title;

        public HeaderRow(int i) {
            this.title = i;
        }

        public final int getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: compiled from: SearchRecyclerViewAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$SearchResultRow;", "Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$IRow;", "searchResult", "Lit/dtales/aprilia/navigator/places/model/SearchResult;", "<init>", "(Lit/dtales/aprilia/navigator/places/model/SearchResult;)V", "getSearchResult", "()Lit/dtales/aprilia/navigator/places/model/SearchResult;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SearchResultRow implements IRow {
        private final SearchResult searchResult;

        public SearchResultRow(SearchResult searchResult) {
            Intrinsics.checkNotNullParameter(searchResult, "searchResult");
            this.searchResult = searchResult;
        }

        public final SearchResult getSearchResult() {
            return this.searchResult;
        }
    }

    /* JADX INFO: compiled from: SearchRecyclerViewAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$SavedRouteRow;", "Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$IRow;", "savedRoute", "Lit/dtales/aprilia/navigator/places/model/SavedRoute;", "<init>", "(Lit/dtales/aprilia/navigator/places/model/SavedRoute;)V", "getSavedRoute", "()Lit/dtales/aprilia/navigator/places/model/SavedRoute;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SavedRouteRow implements IRow {
        private final SavedRoute savedRoute;

        public SavedRouteRow(SavedRoute savedRoute) {
            Intrinsics.checkNotNullParameter(savedRoute, "savedRoute");
            this.savedRoute = savedRoute;
        }

        public final SavedRoute getSavedRoute() {
            return this.savedRoute;
        }
    }

    /* JADX INFO: compiled from: SearchRecyclerViewAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$SavedDestinationRow;", "Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$IRow;", "savedRoute", "Lit/dtales/aprilia/navigator/places/model/SavedRoute;", "<init>", "(Lit/dtales/aprilia/navigator/places/model/SavedRoute;)V", "getSavedRoute", "()Lit/dtales/aprilia/navigator/places/model/SavedRoute;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SavedDestinationRow implements IRow {
        private final SavedRoute savedRoute;

        public SavedDestinationRow(SavedRoute savedRoute) {
            Intrinsics.checkNotNullParameter(savedRoute, "savedRoute");
            this.savedRoute = savedRoute;
        }

        public final SavedRoute getSavedRoute() {
            return this.savedRoute;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FragmentNavigatorSearchItemBinding fragmentNavigatorSearchItemBindingInflate = FragmentNavigatorSearchItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(fragmentNavigatorSearchItemBindingInflate, "inflate(...)");
        return new ViewHolder(this, fragmentNavigatorSearchItemBindingInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = holder.getItemViewType();
        if (itemViewType == 0) {
            IRow iRow = this.mValues.get(position);
            Intrinsics.checkNotNull(iRow, "null cannot be cast to non-null type com.piaggio.bike.ui.navigator.main.searchview.SearchRecyclerViewAdapter.HeaderRow");
            onBindHeader(holder, (HeaderRow) iRow);
            return;
        }
        if (itemViewType == 1) {
            IRow iRow2 = this.mValues.get(position);
            Intrinsics.checkNotNull(iRow2, "null cannot be cast to non-null type com.piaggio.bike.ui.navigator.main.searchview.SearchRecyclerViewAdapter.SearchResultRow");
            onBindSearchResult(holder, (SearchResultRow) iRow2);
        } else if (itemViewType == 2) {
            IRow iRow3 = this.mValues.get(position);
            Intrinsics.checkNotNull(iRow3, "null cannot be cast to non-null type com.piaggio.bike.ui.navigator.main.searchview.SearchRecyclerViewAdapter.SavedRouteRow");
            onBindSavedRoute(holder, (SavedRouteRow) iRow3);
        } else {
            if (itemViewType == 3) {
                IRow iRow4 = this.mValues.get(position);
                Intrinsics.checkNotNull(iRow4, "null cannot be cast to non-null type com.piaggio.bike.ui.navigator.main.searchview.SearchRecyclerViewAdapter.SavedDestinationRow");
                onBindSavedDestination(holder, (SavedDestinationRow) iRow4);
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    private final void onBindHeader(ViewHolder holder, HeaderRow row) {
        holder.getMSectionTitleView().setText(row.getTitle());
        holder.getMSectionTitleView().setVisibility(0);
        holder.getMTitleView().setVisibility(8);
    }

    private final void onBindSearchResult(ViewHolder holder, SearchResultRow row) {
        holder.getMTitleView().setText(row.getSearchResult().getAddress());
        holder.getMSectionTitleView().setVisibility(8);
        holder.getMTitleView().setVisibility(0);
    }

    private final void onBindSavedDestination(ViewHolder holder, SavedDestinationRow row) {
        holder.getMTitleView().setText(CollectionsKt.joinToString$default(row.getSavedRoute().getRouteList(), this.waypointSeparator, null, null, 0, null, new Function1() { // from class: com.piaggio.bike.ui.navigator.main.searchview.SearchRecyclerViewAdapter$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchRecyclerViewAdapter.onBindSavedDestination$lambda$0((SearchResult) obj);
            }
        }, 30, null));
        holder.getMSectionTitleView().setVisibility(8);
        holder.getMTitleView().setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence onBindSavedDestination$lambda$0(SearchResult it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.getAddress();
    }

    private final void onBindSavedRoute(ViewHolder holder, SavedRouteRow row) {
        holder.getMTitleView().setText(CollectionsKt.joinToString$default(row.getSavedRoute().getRouteList(), this.waypointSeparator, null, null, 0, null, new Function1() { // from class: com.piaggio.bike.ui.navigator.main.searchview.SearchRecyclerViewAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SearchRecyclerViewAdapter.onBindSavedRoute$lambda$0((SearchResult) obj);
            }
        }, 30, null));
        holder.getMSectionTitleView().setVisibility(8);
        holder.getMTitleView().setVisibility(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(holder.itemView, "translationX", 0.0f, -100.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(1500L);
        objectAnimatorOfFloat.setStartDelay(500L);
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence onBindSavedRoute$lambda$0(SearchResult it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.getAddress();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mValues.size();
    }

    public final void refresh(List<? extends IRow> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.mValues.clear();
        List<? extends IRow> list = data;
        if (!list.isEmpty()) {
            this.mValues.addAll(list);
        }
        notifyDataSetChanged();
    }

    public final void removeSavedRoute(int index) {
        if (index < 0 || index >= this.mValues.size()) {
            return;
        }
        ArrayList<IRow> arrayList = this.mValues;
        int i = 0;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator<T> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if ((((IRow) it2.next()) instanceof SavedRouteRow) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i > 1) {
            this.mValues.remove(index);
            notifyItemRemoved(index);
        } else if (i == 1) {
            this.mValues.remove(index);
            int i2 = index - 1;
            this.mValues.remove(i2);
            notifyItemRangeRemoved(i2, 2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        IRow iRow = this.mValues.get(position);
        if (iRow instanceof HeaderRow) {
            return 0;
        }
        if (iRow instanceof SearchResultRow) {
            return 1;
        }
        if (iRow instanceof SavedRouteRow) {
            return 2;
        }
        if (iRow instanceof SavedDestinationRow) {
            return 3;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: compiled from: SearchRecyclerViewAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/piaggio/bike/databinding/FragmentNavigatorSearchItemBinding;", "<init>", "(Lcom/piaggio/bike/ui/navigator/main/searchview/SearchRecyclerViewAdapter;Lcom/piaggio/bike/databinding/FragmentNavigatorSearchItemBinding;)V", "mSectionTitleView", "Landroid/widget/TextView;", "getMSectionTitleView", "()Landroid/widget/TextView;", "mTitleView", "getMTitleView", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView mSectionTitleView;
        private final TextView mTitleView;
        final /* synthetic */ SearchRecyclerViewAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(SearchRecyclerViewAdapter searchRecyclerViewAdapter, FragmentNavigatorSearchItemBinding itemBinding) {
            super(itemBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
            this.this$0 = searchRecyclerViewAdapter;
            TextView sectionTitle = itemBinding.sectionTitle;
            Intrinsics.checkNotNullExpressionValue(sectionTitle, "sectionTitle");
            this.mSectionTitleView = sectionTitle;
            TextView title = itemBinding.title;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            this.mTitleView = title;
        }

        public final TextView getMSectionTitleView() {
            return this.mSectionTitleView;
        }

        public final TextView getMTitleView() {
            return this.mTitleView;
        }
    }
}
