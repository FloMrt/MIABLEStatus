package com.piaggio.bike.ui.vehicle.configuration.vehicleselection;

import com.piaggio.bike.data.vehicle.VehicleModel;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: VehicleSelectionView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/vehicleselection/VehicleSelectionView;", "", "showVehicleModels", "", "vehicleModelList", "", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "updateSelectedItem", "oldItemPosition", "", "newSelectedPosition", "onSubmit", "vehicleModel", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface VehicleSelectionView {
    void onSubmit(VehicleModel vehicleModel);

    void showVehicleModels(List<VehicleModel> vehicleModelList);

    void updateSelectedItem(int oldItemPosition, int newSelectedPosition);
}
