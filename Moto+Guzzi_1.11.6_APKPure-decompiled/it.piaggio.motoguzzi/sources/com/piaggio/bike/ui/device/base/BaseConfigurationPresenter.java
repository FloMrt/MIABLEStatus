package com.piaggio.bike.ui.device.base;

import android.os.CountDownTimer;
import com.facebook.login.widget.ToolTipPopup;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.IDashboardConnector;
import kotlin.Metadata;

/* JADX INFO: compiled from: BaseConfigurationPresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0015\u001a\u00020\u0016H\u0004J\b\u0010\u0017\u001a\u00020\u0016H\u0004J\b\u0010\u0018\u001a\u00020\u0016H&J\b\u0010\u0019\u001a\u00020\u0016H&R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0084D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\n\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/piaggio/bike/ui/device/base/BaseConfigurationPresenter;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "MAX_RETRIES", "", "getMAX_RETRIES", "()I", "retries", "getRetries", "setRetries", "(I)V", "MAX_TIME", "", "TICK", "configurationModeTimer", "Landroid/os/CountDownTimer;", "operationalModeTimer", "setToOperationalMode", "", "setToConfigurationMode", "afterChangingMode", "onRetryFailed", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseConfigurationPresenter {
    private CountDownTimer configurationModeTimer;
    private CountDownTimer operationalModeTimer;
    private int retries;
    private final String TAG = "BaseConfigurationPresenter";
    private final int MAX_RETRIES = 6;
    private final long MAX_TIME = ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME;
    private final long TICK = 1500;

    public abstract void afterChangingMode();

    public abstract void onRetryFailed();

    protected final int getMAX_RETRIES() {
        return this.MAX_RETRIES;
    }

    protected final int getRetries() {
        return this.retries;
    }

    protected final void setRetries(int i) {
        this.retries = i;
    }

    protected final void setToOperationalMode() {
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector != null) {
            dashboardConnector.setConfigurationMode(false);
        }
        afterChangingMode();
    }

    protected final void setToConfigurationMode() {
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector != null) {
            dashboardConnector.setConfigurationMode(true);
        }
        afterChangingMode();
    }
}
