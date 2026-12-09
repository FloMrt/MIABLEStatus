package com.piaggio.bike.ui.sos.request.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.ListAdapter;
import com.piaggio.bike.R;
import com.piaggio.bike.ui.sos.contact.adapter.SosContactDiffResult;
import com.piaggio.bike.ui.sos.model.SosConnection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SosRequestAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BO\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016J\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0006H\u0016R\u001c\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/piaggio/bike/ui/sos/request/adapter/SosRequestAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/piaggio/bike/ui/sos/model/SosConnection;", "Lcom/piaggio/bike/ui/sos/request/adapter/SosRequestViewHolder;", "onClickAcceptListener", "Lkotlin/Function1;", "", "", "onClickDenyListener", "onClickDeleteListener", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosRequestAdapter extends ListAdapter<SosConnection, SosRequestViewHolder> {
    private final Function1<Integer, Unit> onClickAcceptListener;
    private final Function1<Integer, Unit> onClickDeleteListener;
    private final Function1<Integer, Unit> onClickDenyListener;

    public SosRequestAdapter() {
        this(null, null, null, 7, null);
    }

    public /* synthetic */ SosRequestAdapter(Function1 function1, Function1 function2, Function1 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function1, (i & 2) != 0 ? null : function2, (i & 4) != 0 ? null : function3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SosRequestAdapter(Function1<? super Integer, Unit> function1, Function1<? super Integer, Unit> function2, Function1<? super Integer, Unit> function3) {
        super(SosContactDiffResult.INSTANCE);
        this.onClickAcceptListener = function1;
        this.onClickDenyListener = function2;
        this.onClickDeleteListener = function3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public SosRequestViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_sos_request, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new SosRequestViewHolder(viewInflate, this.onClickAcceptListener, this.onClickDenyListener, this.onClickDeleteListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(SosRequestViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SosConnection item = getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        holder.bindData(item);
    }
}
