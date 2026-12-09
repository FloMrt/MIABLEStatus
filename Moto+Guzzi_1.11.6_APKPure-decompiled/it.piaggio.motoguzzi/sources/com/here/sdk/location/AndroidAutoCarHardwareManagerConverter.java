package com.here.sdk.location;

import androidx.car.app.hardware.CarHardwareManager;

/* JADX INFO: loaded from: classes4.dex */
final class AndroidAutoCarHardwareManagerConverter {
    AndroidAutoCarHardwareManagerConverter() {
    }

    private static class AndroidAutoCarHardwareManagerHolderImpl implements AndroidAutoCarHardwareManagerHolder {
        private final CarHardwareManager mManager;

        AndroidAutoCarHardwareManagerHolderImpl(CarHardwareManager carHardwareManager) {
            this.mManager = carHardwareManager;
        }

        CarHardwareManager carHardwareManager() {
            return this.mManager;
        }
    }

    static CarHardwareManager convertFromInternal(AndroidAutoCarHardwareManager androidAutoCarHardwareManager) {
        return ((AndroidAutoCarHardwareManagerHolderImpl) androidAutoCarHardwareManager.managerHolder).carHardwareManager();
    }

    static AndroidAutoCarHardwareManager convertToInternal(CarHardwareManager carHardwareManager) {
        return new AndroidAutoCarHardwareManager(new AndroidAutoCarHardwareManagerHolderImpl(carHardwareManager));
    }
}
