package com.piaggio.bike.ui.vehicle.configuration;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.service.VehicleService;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.databinding.ActivityVehicleDetailBinding;
import com.piaggio.bike.ui.service.ServiceActivity;
import com.piaggio.bike.ui.vehicle.configuration.vehicleselection.VehicleSelectionFragment;
import com.piaggio.bike.ui.vehicle.pairing.discover.ConnectionPairingFragment;
import com.piaggio.bike.ui.vehicle.pairing.save.ConnectionVehicleSaveFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: VehicleDetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001\u001cB\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\u001a\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0013\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0014\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0019H\u0016¨\u0006\u001d"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/VehicleDetailActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityVehicleDetailBinding;", "Lcom/piaggio/bike/ui/vehicle/configuration/VehicleDetailFragment$Listener;", "Lcom/piaggio/bike/ui/vehicle/configuration/vehicleselection/VehicleSelectionFragment$OnFragmentInterface;", "Lcom/piaggio/bike/ui/vehicle/configuration/VehicleAddNameFragment$Delegate;", "Lcom/piaggio/bike/ui/vehicle/pairing/discover/ConnectionPairingFragment$OnFragmentInterface;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onSaveVehicle", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "vehiclePhotoUri", "Landroid/net/Uri;", "onDeleteVehicle", "onGoToVehicleService", "onVehicleSelected", "vehicleModel", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "onSaveVehicleName", "vehicleName", "", "onVehicleFound", VehicleService.EXTRA_VEHICLE_SERIAL, "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class VehicleDetailActivity extends Hilt_VehicleDetailActivity<ActivityVehicleDetailBinding> implements VehicleDetailFragment.Listener, VehicleSelectionFragment.OnFragmentInterface, VehicleAddNameFragment.Delegate, ConnectionPairingFragment.OnFragmentInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EXTRA_KEY_VEHICLE = "vehicle";

    @JvmStatic
    public static final void start(Context context) {
        INSTANCE.start(context);
    }

    @JvmStatic
    public static final void start(Context context, Vehicle vehicle) {
        INSTANCE.start(context, vehicle);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.configuration.VehicleDetailActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: VehicleDetailActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityVehicleDetailBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityVehicleDetailBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityVehicleDetailBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityVehicleDetailBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityVehicleDetailBinding.inflate(p0);
        }
    }

    public VehicleDetailActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: VehicleDetailActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/VehicleDetailActivity$Companion;", "", "<init>", "()V", "EXTRA_KEY_VEHICLE", "", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void start(Context context, Vehicle vehicle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) VehicleDetailActivity.class);
            Bundle bundle = new Bundle();
            bundle.putSerializable("vehicle", vehicle);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }

        @JvmStatic
        public final void start(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) VehicleDetailActivity.class));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.vehicle.configuration.Hilt_VehicleDetailActivity, com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Bundle extras;
        super.onCreate(savedInstanceState);
        VehicleDetailActivity vehicleDetailActivity = this;
        AppBarLayout root = ((ActivityVehicleDetailBinding) getViewBinding()).toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseActivity.spacingWithStatusBar$default(vehicleDetailActivity, root, false, 2, null);
        FrameLayout mainContainer = ((ActivityVehicleDetailBinding) getViewBinding()).mainContainer;
        Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
        BaseActivity.spacingWithNavigationBar$default(vehicleDetailActivity, mainContainer, false, 2, null);
        setSupportActionBar(((ActivityVehicleDetailBinding) getViewBinding()).toolbarLayout.toolbar);
        enableHomeAsUpNavigation(true);
        Intent intent = getIntent();
        Serializable serializable = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.getSerializable("vehicle");
        Vehicle vehicle = serializable instanceof Vehicle ? (Vehicle) serializable : null;
        if (savedInstanceState == null) {
            if (vehicle != null) {
                ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, VehicleDetailFragment.INSTANCE.newInstance(vehicle), null, 0, 0, 0, 0, false, 252, null);
            } else {
                ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, VehicleSelectionFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, false, 252, null);
            }
        }
    }

    @Override // com.piaggio.bike.ui.vehicle.configuration.VehicleDetailFragment.Listener
    public void onSaveVehicle(Vehicle vehicle, Uri vehiclePhotoUri) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        BaseActivity.showWaitDialog$default(this, 0, false, null, null, false, 31, null);
        DataManager.INSTANCE.insertOrUpdateVehicle(vehicle, vehiclePhotoUri);
        dismissWaitDialog();
        finish();
    }

    @Override // com.piaggio.bike.ui.vehicle.configuration.VehicleDetailFragment.Listener
    public void onDeleteVehicle(Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        BaseActivity.showWaitDialog$default(this, 0, false, null, null, false, 31, null);
        DataManager.INSTANCE.deleteVehicle(vehicle);
        dismissWaitDialog();
        finish();
    }

    @Override // com.piaggio.bike.ui.vehicle.configuration.VehicleDetailFragment.Listener
    public void onGoToVehicleService(Vehicle vehicle) {
        if (vehicle != null) {
            ServiceActivity.INSTANCE.start(this, vehicle);
        }
    }

    @Override // com.piaggio.bike.ui.vehicle.configuration.vehicleselection.VehicleSelectionFragment.OnFragmentInterface
    public void onVehicleSelected(VehicleModel vehicleModel) {
        if (vehicleModel == null) {
            ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, VehicleAddNameFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, false, 252, null);
        } else if (Intrinsics.areEqual((Object) vehicleModel.isPMP3(), (Object) true)) {
            ActivityExtensionKt.replaceFragmentWithAnimation$default(this, R.id.mainContainer, VehicleTutorialFragment.Companion.newInstance$default(VehicleTutorialFragment.INSTANCE, vehicleModel, R.id.mainContainer, false, 4, null), null, false, 12, null);
        } else {
            ActivityExtensionKt.replaceFragmentWithAnimation$default(this, R.id.mainContainer, ConnectionPairingFragment.Companion.newInstance$default(ConnectionPairingFragment.INSTANCE, vehicleModel, R.id.mainContainer, false, 4, null), null, false, 12, null);
        }
    }

    @Override // com.piaggio.bike.ui.vehicle.configuration.VehicleAddNameFragment.Delegate
    public void onSaveVehicleName(String vehicleName) {
        Intrinsics.checkNotNullParameter(vehicleName, "vehicleName");
        ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, VehicleDetailFragment.INSTANCE.newInstance(vehicleName), null, 0, 0, 0, 0, false, 252, null);
    }

    @Override // com.piaggio.bike.ui.vehicle.pairing.discover.ConnectionPairingFragment.OnFragmentInterface
    public void onVehicleFound(VehicleModel vehicleModel, String serial) {
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        Intrinsics.checkNotNullParameter(serial, "serial");
        ActivityExtensionKt.replaceFragmentWithAnimation$default(this, R.id.mainContainer, ConnectionVehicleSaveFragment.INSTANCE.newInstance(vehicleModel, serial), null, false, 12, null);
    }
}
