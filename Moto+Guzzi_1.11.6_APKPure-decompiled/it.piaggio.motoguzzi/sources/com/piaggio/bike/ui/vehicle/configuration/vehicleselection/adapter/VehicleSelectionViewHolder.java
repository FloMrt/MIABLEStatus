package com.piaggio.bike.ui.vehicle.configuration.vehicleselection.adapter;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.databinding.FragmentVehiclePairingSelectionItemBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleSelectionViewHolder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u000e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/vehicleselection/adapter/VehicleSelectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/piaggio/bike/databinding/FragmentVehiclePairingSelectionItemBinding;", "onClickItemListener", "Lkotlin/Function1;", "", "", "<init>", "(Lcom/piaggio/bike/databinding/FragmentVehiclePairingSelectionItemBinding;Lkotlin/jvm/functions/Function1;)V", "bindData", "item", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "isSelected", "", "bindTitle", "title", "", "bindSelected", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleSelectionViewHolder extends RecyclerView.ViewHolder {
    private final FragmentVehiclePairingSelectionItemBinding itemBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VehicleSelectionViewHolder(FragmentVehiclePairingSelectionItemBinding itemBinding, final Function1<? super Integer, Unit> onClickItemListener) {
        super(itemBinding.getRoot());
        Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
        Intrinsics.checkNotNullParameter(onClickItemListener, "onClickItemListener");
        this.itemBinding = itemBinding;
        itemBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.configuration.vehicleselection.adapter.VehicleSelectionViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VehicleSelectionViewHolder._init_$lambda$0(onClickItemListener, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(Function1 function1, VehicleSelectionViewHolder vehicleSelectionViewHolder, View view) {
        function1.invoke(Integer.valueOf(vehicleSelectionViewHolder.getBindingAdapterPosition()));
    }

    public final void bindData(VehicleModel item, boolean isSelected) {
        Intrinsics.checkNotNullParameter(item, "item");
        bindTitle(item.toString());
        bindSelected(isSelected);
    }

    private final void bindTitle(String title) {
        this.itemBinding.title.setText(title);
    }

    public final void bindSelected(boolean isSelected) {
        ImageView selectedIcon = this.itemBinding.selectedIcon;
        Intrinsics.checkNotNullExpressionValue(selectedIcon, "selectedIcon");
        selectedIcon.setVisibility(isSelected ? 0 : 8);
    }
}
