package com.piaggio.bike.core.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.core.adapter.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u000f\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00020\u0004B\u0019\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u0010\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00028\u00012\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u001aJ+\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00028\u00012\u0006\u0010\u0019\u001a\u00020\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016¢\u0006\u0002\u0010\u001eJ\u001d\u0010\u001f\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H$¢\u0006\u0002\u0010\u0015J\u001d\u0010 \u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00028\u00012\u0006\u0010\u0019\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u001aJ\b\u0010!\u001a\u00020\u0014H\u0016J\u0015\u0010\"\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020\u00172\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016J\u0016\u0010%\u001a\u00020\u00172\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016J\u001e\u0010%\u001a\u00020\u00172\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010&\u001a\u00020\u0014H\u0016J\u0015\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010)J\b\u0010*\u001a\u00020\u0017H\u0016J\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00028\u00000\nj\b\u0012\u0004\u0012\u00028\u0000`\u000bR*\u0010\t\u001a\u0012\u0012\u0004\u0012\u00028\u00000\nj\b\u0012\u0004\u0012\u00028\u0000`\u000bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006,"}, d2 = {"Lcom/piaggio/bike/core/adapter/BaseAdapter;", "Data", "ViewHolder", "Lcom/piaggio/bike/core/adapter/BaseViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "listOfItem", "", "<init>", "(Ljava/util/List;)V", FirebaseAnalytics.Param.ITEMS, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getItems", "()Ljava/util/ArrayList;", "setItems", "(Ljava/util/ArrayList;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "(Landroid/view/ViewGroup;I)Lcom/piaggio/bike/core/adapter/BaseViewHolder;", "onBindViewHolder", "", "holder", "position", "(Lcom/piaggio/bike/core/adapter/BaseViewHolder;I)V", "payloads", "", "", "(Lcom/piaggio/bike/core/adapter/BaseViewHolder;ILjava/util/List;)V", "onViewHolderFactory", "bindAction", "getItemCount", "onViewRecycled", "(Lcom/piaggio/bike/core/adapter/BaseViewHolder;)V", "refresh", "update", "insertPosition", "remove", "item", "(Ljava/lang/Object;)V", "clear", "getData", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseAdapter<Data, ViewHolder extends BaseViewHolder<Data>> extends RecyclerView.Adapter<ViewHolder> {
    private ArrayList<Data> items;

    /* JADX WARN: Multi-variable type inference failed */
    public BaseAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public void bindAction(ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    protected abstract ViewHolder onViewHolderFactory(ViewGroup parent, int viewType);

    public BaseAdapter(List<? extends Data> list) {
        ArrayList<Data> arrayList = new ArrayList<>();
        this.items = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
    }

    public /* synthetic */ BaseAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((BaseViewHolder) viewHolder, i, (List<Object>) list);
    }

    protected final ArrayList<Data> getItems() {
        return this.items;
    }

    protected final void setItems(ArrayList<Data> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.items = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return (ViewHolder) onViewHolderFactory(parent, viewType);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (position > this.items.size()) {
            ArrayList<Data> arrayList = this.items;
            holder.bind(position, arrayList.get(position % arrayList.size()));
        } else {
            holder.bind(position, this.items.get(position));
        }
        bindAction(holder, position);
    }

    public void onBindViewHolder(ViewHolder holder, int position, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!payloads.isEmpty()) {
            holder.bindWithPayload(position, this.items.get(position), payloads);
        } else {
            super.onBindViewHolder(holder, position, payloads);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.recycle();
    }

    public void refresh(List<? extends Data> listOfItem) {
        Intrinsics.checkNotNullParameter(listOfItem, "listOfItem");
        this.items.clear();
        this.items.addAll(listOfItem);
        notifyDataSetChanged();
    }

    public void update(List<? extends Data> listOfItem) {
        Intrinsics.checkNotNullParameter(listOfItem, "listOfItem");
        int itemCount = getItemCount();
        this.items.addAll(listOfItem);
        if (listOfItem.size() == 1) {
            notifyItemInserted(itemCount);
        } else {
            notifyItemRangeInserted(itemCount, listOfItem.size());
        }
    }

    public void update(List<? extends Data> listOfItem, int insertPosition) {
        Intrinsics.checkNotNullParameter(listOfItem, "listOfItem");
        if (insertPosition <= getItemCount()) {
            this.items.addAll(insertPosition, listOfItem);
            if (listOfItem.size() == 1) {
                notifyItemInserted(insertPosition);
            } else {
                notifyItemRangeInserted(insertPosition, listOfItem.size());
            }
        }
    }

    public void remove(Data item) {
        int iIndexOf = this.items.indexOf(item);
        if (iIndexOf != -1) {
            this.items.remove(item);
            notifyItemRemoved(iIndexOf);
        }
    }

    public void clear() {
        this.items.clear();
        notifyDataSetChanged();
    }

    public final ArrayList<Data> getData() {
        return this.items;
    }
}
