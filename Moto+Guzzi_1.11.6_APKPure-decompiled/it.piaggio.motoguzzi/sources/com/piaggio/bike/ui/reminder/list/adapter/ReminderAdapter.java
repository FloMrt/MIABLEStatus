package com.piaggio.bike.ui.reminder.list.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.piaggio.bike.R;
import com.piaggio.bike.ui.reminder.adapters.BaseItem;
import com.piaggio.bike.ui.reminder.adapters.Header;
import com.piaggio.bike.ui.reminder.adapters.Item;
import com.piaggio.bike.ui.reminder.adapters.ItemEmpty;
import com.piaggio.bike.ui.reminder.adapters.ItemLock;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReminderAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB\u001f\u0012\u0016\b\u0002\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\rH\u0016J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\rH\u0016J\u0014\u0010\u0015\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0016J\b\u0010\u0019\u001a\u00020\rH\u0016J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\rH\u0002R\u001c\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00050\nj\b\u0012\u0004\u0012\u00020\u0005`\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/piaggio/bike/ui/reminder/list/adapter/ReminderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/piaggio/bike/ui/reminder/list/adapter/ReminderViewHolder;", "mListener", "Lkotlin/Function1;", "Lcom/piaggio/bike/ui/reminder/adapters/BaseItem;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "mValues", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "mOnClickListener", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "updateData", "data", "", "getItemViewType", "getItemCount", "getItem", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReminderAdapter extends RecyclerView.Adapter<ReminderViewHolder> {
    public static final int TYPE_EMPTY = 3;
    public static final int TYPE_HEADER = 1;
    public static final int TYPE_ITEM = 2;
    private final Function1<BaseItem, Unit> mListener;
    private final Function1<Integer, Unit> mOnClickListener;
    private ArrayList<BaseItem> mValues;

    /* JADX WARN: Multi-variable type inference failed */
    public ReminderAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReminderAdapter(Function1<? super BaseItem, Unit> function1) {
        this.mListener = function1;
        this.mValues = new ArrayList<>();
        this.mOnClickListener = new Function1() { // from class: com.piaggio.bike.ui.reminder.list.adapter.ReminderAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReminderAdapter.mOnClickListener$lambda$0(this.f$0, ((Integer) obj).intValue());
            }
        };
    }

    public /* synthetic */ ReminderAdapter(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mOnClickListener$lambda$0(ReminderAdapter reminderAdapter, int i) {
        Function1<BaseItem, Unit> function1;
        BaseItem baseItem = (BaseItem) CollectionsKt.getOrNull(reminderAdapter.mValues, i);
        if (baseItem != null && (function1 = reminderAdapter.mListener) != null) {
            function1.invoke(baseItem);
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ReminderViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.fragment_reminder_list_header, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new ReminderViewHolder.Header(viewInflate);
        }
        if (viewType == 2) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.fragment_reminder_list_item, parent, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new ReminderViewHolder.Item(viewInflate2, this.mOnClickListener);
        }
        if (viewType == 3) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.fragment_reminder_list_empty_item, parent, false);
            Intrinsics.checkNotNull(viewInflate3);
            return new ReminderViewHolder.Empty(viewInflate3);
        }
        throw new RuntimeException("unhandled viewType " + viewType);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ReminderViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        BaseItem item = getItem(position);
        if (item instanceof Header) {
            ReminderViewHolder.Header header = holder instanceof ReminderViewHolder.Header ? (ReminderViewHolder.Header) holder : null;
            if (header != null) {
                header.bindData((Header) item);
                return;
            }
            return;
        }
        if (item instanceof Item) {
            ReminderViewHolder.Item item2 = holder instanceof ReminderViewHolder.Item ? (ReminderViewHolder.Item) holder : null;
            if (item2 != null) {
                item2.bindItem((Item) item);
                return;
            }
            return;
        }
        if (item instanceof ItemLock) {
            ReminderViewHolder.Item item3 = holder instanceof ReminderViewHolder.Item ? (ReminderViewHolder.Item) holder : null;
            if (item3 != null) {
                item3.bindItemLock((ItemLock) item);
                return;
            }
            return;
        }
        if (item instanceof ItemEmpty) {
            ReminderViewHolder.Empty empty = holder instanceof ReminderViewHolder.Empty ? (ReminderViewHolder.Empty) holder : null;
            if (empty != null) {
                empty.bindData((ItemEmpty) item);
            }
        }
    }

    public final void updateData(List<? extends BaseItem> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.mValues.clear();
        this.mValues.addAll(data);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        BaseItem item = getItem(position);
        if (item instanceof Header) {
            return 1;
        }
        if ((item instanceof Item) || (item instanceof ItemLock)) {
            return 2;
        }
        if (item instanceof ItemEmpty) {
            return 3;
        }
        throw new RuntimeException("unhandled viewType for position " + position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mValues.size();
    }

    private final BaseItem getItem(int position) {
        BaseItem baseItem = this.mValues.get(position);
        Intrinsics.checkNotNullExpressionValue(baseItem, "get(...)");
        return baseItem;
    }
}
