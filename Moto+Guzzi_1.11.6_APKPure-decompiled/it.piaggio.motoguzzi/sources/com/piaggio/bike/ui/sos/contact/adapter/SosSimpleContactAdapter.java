package com.piaggio.bike.ui.sos.contact.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.piaggio.bike.R;
import com.piaggio.bike.ui.sos.model.SosConnection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SosSimpleContactAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B)\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bH\u0016J&\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/ui/sos/contact/adapter/SosSimpleContactAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "Lcom/piaggio/bike/ui/sos/contact/adapter/SosSimpleContactViewHolder;", "showDeleteButton", "", "onClickDeleteListener", "Lkotlin/Function1;", "", "", "<init>", "(ZLkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "payloads", "", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosSimpleContactAdapter extends ListAdapter<SosConnection, SosSimpleContactViewHolder> {
    private final Function1<Integer, Unit> onClickDeleteListener;
    private final boolean showDeleteButton;

    /* JADX WARN: Multi-variable type inference failed */
    public SosSimpleContactAdapter() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public /* synthetic */ SosSimpleContactAdapter(boolean z, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? null : function1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((SosSimpleContactViewHolder) viewHolder, i, (List<Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SosSimpleContactAdapter(boolean z, Function1<? super Integer, Unit> function1) {
        super(SosContactDiffResult.INSTANCE);
        this.showDeleteButton = z;
        this.onClickDeleteListener = function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public SosSimpleContactViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_sos_simple_contact, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new SosSimpleContactViewHolder(viewInflate, this.showDeleteButton, this.onClickDeleteListener);
    }

    public void onBindViewHolder(SosSimpleContactViewHolder holder, int position, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, position);
            return;
        }
        for (Object obj : payloads) {
            if (obj instanceof Set) {
                Iterator it2 = ((Iterable) obj).iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(it2.next(), (Object) 3)) {
                        holder.bindStatus(getItem(position).getStatus());
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(SosSimpleContactViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SosConnection item = getItem(position);
        Intrinsics.checkNotNull(item);
        holder.bindData(item);
    }
}
