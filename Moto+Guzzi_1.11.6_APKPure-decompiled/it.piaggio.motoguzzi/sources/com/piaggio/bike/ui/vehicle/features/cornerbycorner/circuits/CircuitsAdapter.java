package com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.Glide;
import com.google.android.material.card.MaterialCardView;
import com.piaggio.bike.PiaggioApplication;
import com.piaggio.bike.R;
import com.piaggio.bike.core.adapter.BaseAdapter;
import com.piaggio.bike.core.adapter.BaseViewHolder;
import com.piaggio.bike.core.extension.ViewExt__ViewExtKt;
import com.piaggio.bike.data.model.Circuit;
import com.piaggio.bike.databinding.ItemCircuitBinding;
import com.piaggio.bike.databinding.ItemCircuitTitleBinding;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CircuitsAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001:\u0003\u0011\u0012\u0013B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0014R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsAdapter;", "Lcom/piaggio/bike/core/adapter/BaseAdapter;", "", "Lcom/piaggio/bike/core/adapter/BaseViewHolder;", "itemDelegate", "Lkotlin/Function1;", "Lcom/piaggio/bike/data/model/Circuit;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "getItemViewType", "", "position", "onViewHolderFactory", "parent", "Landroid/view/ViewGroup;", "viewType", "Companion", "CircuitsSectionViewHolder", "CircuitsViewHolder", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CircuitsAdapter extends BaseAdapter<Object, BaseViewHolder<Object>> {
    public static final int ITEM_TYPE_CIRCUIT = 1;
    public static final int ITEM_TYPE_TITLE = 0;
    private final Function1<Circuit, Unit> itemDelegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CircuitsAdapter(Function1<? super Circuit, Unit> itemDelegate) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(itemDelegate, "itemDelegate");
        this.itemDelegate = itemDelegate;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        Object obj = getItems().get(position);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return !(obj instanceof String) ? 1 : 0;
    }

    @Override // com.piaggio.bike.core.adapter.BaseAdapter
    protected BaseViewHolder<Object> onViewHolderFactory(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == 0) {
            ItemCircuitTitleBinding itemCircuitTitleBindingInflate = ItemCircuitTitleBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemCircuitTitleBindingInflate, "inflate(...)");
            return new CircuitsSectionViewHolder(this, itemCircuitTitleBindingInflate);
        }
        ItemCircuitBinding itemCircuitBindingInflate = ItemCircuitBinding.inflate(layoutInflaterFrom, parent, false);
        Intrinsics.checkNotNullExpressionValue(itemCircuitBindingInflate, "inflate(...)");
        return new CircuitsViewHolder(this, itemCircuitBindingInflate);
    }

    /* JADX INFO: compiled from: CircuitsAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsAdapter$CircuitsSectionViewHolder;", "Lcom/piaggio/bike/core/adapter/BaseViewHolder;", "", "itemBinding", "Lcom/piaggio/bike/databinding/ItemCircuitTitleBinding;", "<init>", "(Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsAdapter;Lcom/piaggio/bike/databinding/ItemCircuitTitleBinding;)V", "bind", "", "position", "", "item", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class CircuitsSectionViewHolder extends BaseViewHolder<String> {
        private final ItemCircuitTitleBinding itemBinding;
        final /* synthetic */ CircuitsAdapter this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public CircuitsSectionViewHolder(CircuitsAdapter circuitsAdapter, ItemCircuitTitleBinding itemBinding) {
            Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
            this.this$0 = circuitsAdapter;
            TextView root = itemBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.itemBinding = itemBinding;
        }

        @Override // com.piaggio.bike.core.adapter.BaseViewHolder
        public void bind(int position, String item) {
            Intrinsics.checkNotNullParameter(item, "item");
            super.bind(position, item);
            this.itemBinding.tvTitle.setText(item);
        }
    }

    /* JADX INFO: compiled from: CircuitsAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsAdapter$CircuitsViewHolder;", "Lcom/piaggio/bike/core/adapter/BaseViewHolder;", "Lcom/piaggio/bike/data/model/Circuit;", "itemBinding", "Lcom/piaggio/bike/databinding/ItemCircuitBinding;", "<init>", "(Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/circuits/CircuitsAdapter;Lcom/piaggio/bike/databinding/ItemCircuitBinding;)V", "bind", "", "position", "", "item", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class CircuitsViewHolder extends BaseViewHolder<Circuit> {
        private final ItemCircuitBinding itemBinding;
        final /* synthetic */ CircuitsAdapter this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public CircuitsViewHolder(CircuitsAdapter circuitsAdapter, ItemCircuitBinding itemBinding) {
            Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
            this.this$0 = circuitsAdapter;
            MaterialCardView root = itemBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.itemBinding = itemBinding;
        }

        @Override // com.piaggio.bike.core.adapter.BaseViewHolder
        public void bind(int position, final Circuit item) {
            Drawable drawable;
            Intrinsics.checkNotNullParameter(item, "item");
            super.bind(position, item);
            this.itemBinding.tvAddress.setText(item.getName());
            Context applicationContext = PiaggioApplication.INSTANCE.getInstance().getApplicationContext();
            if (!StringsKt.contains$default((CharSequence) item.getThumbnail(), (CharSequence) "http", false, 2, (Object) null)) {
                Glide.with(this.itemBinding.ivPhoto).load(new File(applicationContext.getFilesDir(), item.getThumbnail())).into(this.itemBinding.ivPhoto);
            } else {
                Glide.with(this.itemBinding.ivPhoto).load(item.getThumbnail()).into(this.itemBinding.ivPhoto);
            }
            if (!StringsKt.contains$default((CharSequence) item.getFlag(), (CharSequence) "http", false, 2, (Object) null)) {
                Glide.with(this.itemBinding.ivFlag).load(new File(applicationContext.getFilesDir(), item.getFlag())).into(this.itemBinding.ivFlag);
            } else {
                Glide.with(this.itemBinding.ivFlag).load(item.getFlag()).into(this.itemBinding.ivFlag);
            }
            ImageView imageView = this.itemBinding.ivAction;
            if (item.getNeedUpdate()) {
                drawable = ContextCompat.getDrawable(this.itemBinding.getRoot().getContext(), R.drawable.ic_file_download_black_24dp);
            } else {
                drawable = ContextCompat.getDrawable(this.itemBinding.getRoot().getContext(), R.drawable.ic_chevron_right);
            }
            imageView.setImageDrawable(drawable);
            MaterialCardView root = this.itemBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            final CircuitsAdapter circuitsAdapter = this.this$0;
            ViewExt__ViewExtKt.singleClick$default(root, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.circuits.CircuitsAdapter$CircuitsViewHolder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CircuitsAdapter.CircuitsViewHolder.bind$lambda$0(circuitsAdapter, item, (View) obj);
                }
            }, 1, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(CircuitsAdapter circuitsAdapter, Circuit circuit, View it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            circuitsAdapter.itemDelegate.invoke(circuit);
            return Unit.INSTANCE;
        }
    }
}
