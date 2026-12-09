package com.piaggio.bike.ui.vehicle.pairing;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.data.service.VehicleService;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.databinding.ActivityPairingBinding;
import com.piaggio.bike.ui.vehicle.configuration.VehicleTutorialFragment;
import com.piaggio.bike.ui.vehicle.pairing.discover.ConnectionPairingFragment;
import com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSaveFragment;
import com.piaggio.bike.ui.vehicle.pairing.select.ConnectionSelectionFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairingActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\u000b\u001a\u00020\bH\u0014J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u000e\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014¨\u0006\u0015"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/pairing/PairingActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityPairingBinding;", "Lcom/piaggio/bike/ui/vehicle/pairing/select/ConnectionSelectionFragment$OnFragmentInterface;", "Lcom/piaggio/bike/ui/vehicle/pairing/discover/ConnectionPairingFragment$OnFragmentInterface;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onVehicleSelected", "vehicleModel", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "onVehicleFound", VehicleService.EXTRA_VEHICLE_SERIAL, "", "showToolbar", "isShow", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class PairingActivity extends Hilt_PairingActivity<ActivityPairingBinding> implements ConnectionSelectionFragment.OnFragmentInterface, ConnectionPairingFragment.OnFragmentInterface {

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.pairing.PairingActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: PairingActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityPairingBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityPairingBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityPairingBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityPairingBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityPairingBinding.inflate(p0);
        }
    }

    public PairingActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.vehicle.pairing.Hilt_PairingActivity, com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        overridePendingTransition(R.anim.slide_in_from_bottom, android.R.anim.fade_out);
        PairingActivity pairingActivity = this;
        AppBarLayout root = ((ActivityPairingBinding) getViewBinding()).toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseActivity.spacingWithStatusBar$default(pairingActivity, root, false, 2, null);
        FrameLayout container = ((ActivityPairingBinding) getViewBinding()).container;
        Intrinsics.checkNotNullExpressionValue(container, "container");
        BaseActivity.spacingWithNavigationBar$default(pairingActivity, container, false, 2, null);
        setSupportActionBar(((ActivityPairingBinding) getViewBinding()).toolbarLayout.toolbar);
        enableHomeAsUpNavigation(true);
        if (savedInstanceState == null) {
            ActivityExtensionKt.replaceFragment$default(this, R.id.container, ConnectionSelectionFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, false, 252, null);
        }
        PiaggioAnalyticsKt.setScreen(getFirebaseAnalytics(), this, "pairing");
    }

    @Override // com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (isFinishing()) {
            overridePendingTransition(0, R.anim.slide_out_to_bottom);
        }
    }

    @Override // com.piaggio.bike.ui.vehicle.pairing.select.ConnectionSelectionFragment.OnFragmentInterface
    public void onVehicleSelected(VehicleModel vehicleModel) {
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        if (Intrinsics.areEqual((Object) vehicleModel.isPMP3(), (Object) true)) {
            ActivityExtensionKt.replaceFragmentWithAnimation$default(this, R.id.container, VehicleTutorialFragment.INSTANCE.newInstance(vehicleModel, R.id.container, true), null, false, 12, null);
        } else {
            ActivityExtensionKt.replaceFragmentWithAnimation$default(this, R.id.container, ConnectionPairingFragment.INSTANCE.newInstance(vehicleModel, R.id.container, true), null, false, 12, null);
        }
    }

    @Override // com.piaggio.bike.ui.vehicle.pairing.discover.ConnectionPairingFragment.OnFragmentInterface
    public void onVehicleFound(VehicleModel vehicleModel, String serial) {
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        Intrinsics.checkNotNullParameter(serial, "serial");
        ActivityExtensionKt.replaceFragmentWithAnimation$default(this, R.id.container, ConnectionVehicleSaveFragment.INSTANCE.newInstance(vehicleModel, serial), null, false, 12, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showToolbar(boolean isShow) {
        MaterialToolbar toolbar = ((ActivityPairingBinding) getViewBinding()).toolbarLayout.toolbar;
        Intrinsics.checkNotNullExpressionValue(toolbar, "toolbar");
        toolbar.setVisibility(isShow ? 0 : 8);
    }
}
