package com.piaggio.bike.core.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.piaggio.bike.core.extension.CoroutinesExt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdapterBuilder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004:\u0001\u001cBn\u0012\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0002\b\b\u00120\u0010\t\u001a,\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020\f0\n\u0012\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\n¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0013\u001a\u00120\u0014R\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0017H\u0016R\u001f\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0002\b\bX\u0082\u0004¢\u0006\u0002\n\u0000R8\u0010\t\u001a,\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\r\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\nX\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/piaggio/bike/core/adapter/TemplateAdapter;", "Data", "VB", "Landroidx/viewbinding/ViewBinding;", "Lcom/piaggio/bike/core/adapter/BaseListAdapter;", "onCreate", "Lkotlin/Function1;", "Landroid/view/ViewGroup;", "Lkotlin/ExtensionFunctionType;", "onBind", "Lkotlin/Function2;", "Lcom/piaggio/bike/core/adapter/RowView;", "", "compare", "", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "getCompare", "()Lkotlin/jvm/functions/Function2;", "onCreateViewHolder", "Lcom/piaggio/bike/core/adapter/TemplateAdapter$TemplateViewHolder;", "parent", "viewType", "", "onBindViewHolder", "holder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "position", "TemplateViewHolder", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class TemplateAdapter<Data, VB extends ViewBinding> extends BaseListAdapter<Data> {
    private final Function2<Data, Data, Boolean> compare;
    private final Function2<RowView<Data, VB>, TemplateAdapter<Data, VB>, Unit> onBind;
    private final Function1<ViewGroup, VB> onCreate;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(Object obj, Object obj2) {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TemplateAdapter(Function1<? super ViewGroup, ? extends VB> onCreate, Function2<? super RowView<Data, VB>, ? super TemplateAdapter<Data, VB>, Unit> onBind, Function2<? super Data, ? super Data, Boolean> compare) {
        super(compare);
        Intrinsics.checkNotNullParameter(onCreate, "onCreate");
        Intrinsics.checkNotNullParameter(onBind, "onBind");
        Intrinsics.checkNotNullParameter(compare, "compare");
        this.onCreate = onCreate;
        this.onBind = onBind;
        this.compare = compare;
    }

    public /* synthetic */ TemplateAdapter(Function1 function1, Function2 function2, Function2 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function2, (i & 4) != 0 ? new Function2() { // from class: com.piaggio.bike.core.adapter.TemplateAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(TemplateAdapter._init_$lambda$0(obj, obj2));
            }
        } : function3);
    }

    @Override // com.piaggio.bike.core.adapter.BaseListAdapter
    protected Function2<Data, Data, Boolean> getCompare() {
        return this.compare;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public TemplateAdapter<Data, VB>.TemplateViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new TemplateViewHolder(this, this.onCreate.invoke(parent));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((TemplateViewHolder) holder).bind(position);
    }

    /* JADX INFO: compiled from: AdapterBuilder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00010\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00028\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0016\u0010\u0002\u001a\u00028\u0001X\u0094\u0004¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/core/adapter/TemplateAdapter$TemplateViewHolder;", "Lcom/piaggio/bike/core/adapter/BaseBindingViewHolder;", "binding", "<init>", "(Lcom/piaggio/bike/core/adapter/TemplateAdapter;Landroidx/viewbinding/ViewBinding;)V", "getBinding", "()Landroidx/viewbinding/ViewBinding;", "Landroidx/viewbinding/ViewBinding;", "bind", "", "position", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class TemplateViewHolder extends BaseBindingViewHolder<VB> {
        private final VB binding;
        final /* synthetic */ TemplateAdapter<Data, VB> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TemplateViewHolder(TemplateAdapter templateAdapter, VB binding) {
            super(binding);
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = templateAdapter;
            this.binding = binding;
        }

        @Override // com.piaggio.bike.core.adapter.BaseBindingViewHolder
        protected VB getBinding() {
            return this.binding;
        }

        public final void bind(final int position) {
            final TemplateAdapter<Data, VB> templateAdapter = this.this$0;
            CoroutinesExt.mainThread(new Function0() { // from class: com.piaggio.bike.core.adapter.TemplateAdapter$TemplateViewHolder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TemplateAdapter.TemplateViewHolder.bind$lambda$0(templateAdapter, this, position);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(TemplateAdapter templateAdapter, TemplateViewHolder templateViewHolder, int i) {
            templateAdapter.onBind.invoke(new RowView(new Pair(templateViewHolder.getBinding(), templateAdapter.get(i)), new Triple(templateViewHolder.itemView, Integer.valueOf(i), Integer.valueOf(templateAdapter.getItemCount()))), templateAdapter);
            return Unit.INSTANCE;
        }
    }
}
