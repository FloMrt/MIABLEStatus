package com.piaggio.bike.ui.vehicle.configuration.vehicleselection;

import com.piaggio.bike.base.BaseFragmentPresenter;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.VehicleModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleSelectionPresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nJ\u0006\u0010\u000f\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/vehicleselection/VehicleSelectionPresenter;", "Lcom/piaggio/bike/base/BaseFragmentPresenter;", "mView", "Lcom/piaggio/bike/ui/vehicle/configuration/vehicleselection/VehicleSelectionView;", "<init>", "(Lcom/piaggio/bike/ui/vehicle/configuration/vehicleselection/VehicleSelectionView;)V", "mVehicleModelList", "", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "mSelectedItemPosition", "", "init", "", "onClickItem", "newSelectedPosition", "onSubmit", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleSelectionPresenter extends BaseFragmentPresenter {
    private int mSelectedItemPosition;
    private List<VehicleModel> mVehicleModelList;
    private final VehicleSelectionView mView;

    public VehicleSelectionPresenter(VehicleSelectionView mView) {
        Intrinsics.checkNotNullParameter(mView, "mView");
        this.mView = mView;
        this.mSelectedItemPosition = -1;
    }

    public final void init() {
        List<VehicleModel> vehicleModelList = DataManager.INSTANCE.getVehicleModelList();
        this.mVehicleModelList = vehicleModelList;
        VehicleSelectionView vehicleSelectionView = this.mView;
        if (vehicleModelList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVehicleModelList");
            vehicleModelList = null;
        }
        vehicleSelectionView.showVehicleModels(vehicleModelList);
    }

    public final void onClickItem(int newSelectedPosition) {
        int i = this.mSelectedItemPosition;
        this.mSelectedItemPosition = newSelectedPosition;
        this.mView.updateSelectedItem(i, newSelectedPosition);
    }

    public final void onSubmit() {
        List<VehicleModel> list = this.mVehicleModelList;
        if (list != null) {
            List<VehicleModel> list2 = null;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVehicleModelList");
                list = null;
            }
            int size = list.size();
            int i = this.mSelectedItemPosition;
            if (i < 0 || i >= size) {
                return;
            }
            List<VehicleModel> list3 = this.mVehicleModelList;
            if (list3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVehicleModelList");
            } else {
                list2 = list3;
            }
            this.mView.onSubmit(list2.get(this.mSelectedItemPosition));
        }
    }
}
