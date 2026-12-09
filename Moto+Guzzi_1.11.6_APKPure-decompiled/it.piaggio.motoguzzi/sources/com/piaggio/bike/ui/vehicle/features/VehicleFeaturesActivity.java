package com.piaggio.bike.ui.vehicle.features;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.databinding.ActivityVehicleFeaturesBinding;
import com.piaggio.bike.ui.vehicle.features.catalog.FeatureCatalogFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: VehicleFeaturesActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016J\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/VehicleFeaturesActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityVehicleFeaturesBinding;", "<init>", "()V", "viewModel", "Lcom/piaggio/bike/ui/vehicle/features/VehicleFeaturesViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/vehicle/features/VehicleFeaturesViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onActivityCreated", "", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "showToolbar", "isShow", "", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class VehicleFeaturesActivity extends Hilt_VehicleFeaturesActivity<ActivityVehicleFeaturesBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @JvmStatic
    public static final void start(Context context) {
        INSTANCE.start(context);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.VehicleFeaturesActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: VehicleFeaturesActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityVehicleFeaturesBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityVehicleFeaturesBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityVehicleFeaturesBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityVehicleFeaturesBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityVehicleFeaturesBinding.inflate(p0);
        }
    }

    public VehicleFeaturesActivity() {
        super(AnonymousClass1.INSTANCE);
        final VehicleFeaturesActivity vehicleFeaturesActivity = this;
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(VehicleFeaturesViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.vehicle.features.VehicleFeaturesActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return vehicleFeaturesActivity.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.vehicle.features.VehicleFeaturesActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return vehicleFeaturesActivity.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.vehicle.features.VehicleFeaturesActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? vehicleFeaturesActivity.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    private final VehicleFeaturesViewModel getViewModel() {
        return (VehicleFeaturesViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: compiled from: VehicleFeaturesActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/VehicleFeaturesActivity$Companion;", "", "<init>", "()V", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void start(Context context) {
            Intent intent = new Intent(context, (Class<?>) VehicleFeaturesActivity.class);
            if (context != null) {
                context.startActivity(intent);
            }
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void onActivityCreated(Bundle savedInstanceState) {
        Integer dbs;
        super.onActivityCreated(savedInstanceState);
        if (savedInstanceState == null) {
            ActivityExtensionKt.replaceFragment$default(this, R.id.container, FeatureCatalogFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, false, 252, null);
        }
        Vehicle associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        getViewModel().updateIntendedVehicleStatus((associatedVehicle == null || (dbs = associatedVehicle.getDbs()) == null) ? 0 : dbs.intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void bindView() {
        VehicleFeaturesActivity vehicleFeaturesActivity = this;
        AppBarLayout root = ((ActivityVehicleFeaturesBinding) getViewBinding()).toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseActivity.spacingWithStatusBar$default(vehicleFeaturesActivity, root, false, 2, null);
        FrameLayout container = ((ActivityVehicleFeaturesBinding) getViewBinding()).container;
        Intrinsics.checkNotNullExpressionValue(container, "container");
        BaseActivity.spacingWithNavigationBar$default(vehicleFeaturesActivity, container, false, 2, null);
        setSupportActionBar(((ActivityVehicleFeaturesBinding) getViewBinding()).toolbarLayout.toolbar);
        enableHomeAsUpNavigation(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showToolbar(boolean isShow) {
        MaterialToolbar toolbar = ((ActivityVehicleFeaturesBinding) getViewBinding()).toolbarLayout.toolbar;
        Intrinsics.checkNotNullExpressionValue(toolbar, "toolbar");
        toolbar.setVisibility(isShow ? 0 : 8);
    }
}
