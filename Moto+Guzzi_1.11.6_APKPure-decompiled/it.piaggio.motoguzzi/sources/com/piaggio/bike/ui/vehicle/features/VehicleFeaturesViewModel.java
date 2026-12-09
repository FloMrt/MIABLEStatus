package com.piaggio.bike.ui.vehicle.features;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.piaggio.bike.base.BaseViewModel;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: compiled from: VehicleFeaturesViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006J\u000e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000fJ\u0016\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u000fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/VehicleFeaturesViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "<init>", "()V", "_intendedVehicleStatus", "Landroidx/lifecycle/MutableLiveData;", "", "intendedVehicleStatus", "Landroidx/lifecycle/LiveData;", "getIntendedVehicleStatus", "()Landroidx/lifecycle/LiveData;", "_currentVehicleStatus", "currentVehicleStatus", "getCurrentVehicleStatus", "_inProgress", "", "inProgress", "getInProgress", "updateIntendedVehicleStatus", "", "status", "updateCurrentVehicleStatus", "setInProgress", "isInProgress", "updateIntendedStatusForFeature", "featureBit", "unlocked", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleFeaturesViewModel extends BaseViewModel {
    private final MutableLiveData<Integer> _currentVehicleStatus;
    private final MutableLiveData<Boolean> _inProgress;
    private final MutableLiveData<Integer> _intendedVehicleStatus;
    private final LiveData<Integer> currentVehicleStatus;
    private final LiveData<Boolean> inProgress;
    private final LiveData<Integer> intendedVehicleStatus;

    @Inject
    public VehicleFeaturesViewModel() {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this._intendedVehicleStatus = mutableLiveData;
        this.intendedVehicleStatus = mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this._currentVehicleStatus = mutableLiveData2;
        this.currentVehicleStatus = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this._inProgress = mutableLiveData3;
        this.inProgress = mutableLiveData3;
    }

    public final LiveData<Integer> getIntendedVehicleStatus() {
        return this.intendedVehicleStatus;
    }

    public final LiveData<Integer> getCurrentVehicleStatus() {
        return this.currentVehicleStatus;
    }

    public final LiveData<Boolean> getInProgress() {
        return this.inProgress;
    }

    public final void updateIntendedVehicleStatus(int status) {
        this._intendedVehicleStatus.setValue(Integer.valueOf(status));
    }

    public final void updateCurrentVehicleStatus(int status) {
        this._currentVehicleStatus.setValue(Integer.valueOf(status));
    }

    public final void setInProgress(boolean isInProgress) {
        this._inProgress.setValue(Boolean.valueOf(isInProgress));
    }

    public final void updateIntendedStatusForFeature(int featureBit, boolean unlocked) {
        Integer value = this._intendedVehicleStatus.getValue();
        int iIntValue = value != null ? value.intValue() : 0;
        this._intendedVehicleStatus.setValue(Integer.valueOf(unlocked ? (1 << featureBit) | iIntValue : (~(1 << featureBit)) & iIntValue));
    }
}
