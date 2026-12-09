package com.piaggio.bike.ui.vehicle.configuration;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.internal.ServerProtocol;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.entities.TutorialItem;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.databinding.FragmentVehicleTutorialBinding;
import com.piaggio.bike.ui.vehicle.pairing.discover.ConnectionPairingFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleTutorialFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u001c\u001dB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\u001a\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0007H\u0002J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\tH\u0016J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\tH\u0016J \u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\tH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/VehicleTutorialFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentVehicleTutorialBinding;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "<init>", "()V", "mVehicleModel", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "containerId", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "goToConnectionPairing", "vehicleModel", "onPageSelected", "position", "onPageScrollStateChanged", ServerProtocol.DIALOG_PARAM_STATE, "onPageScrolled", "positionOffset", "", "positionOffsetPixels", "Companion", "TutorialPagerAdapter", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleTutorialFragment extends BaseViewBindingFragment<FragmentVehicleTutorialBinding> implements ViewPager.OnPageChangeListener {
    private static final String ARG_SHOW_CLOSE = "arg_show_close";
    private static final String ARG_VEHICLE_TUTORIAL_FROM_SCREEN = "vehicleTutorialFromScreen";
    private static final String ARG_VEHICLE_TUTORIAL_MODEL_NAME = "vehicleTutorialModelName";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private int containerId;
    private VehicleModel mVehicleModel;

    @JvmStatic
    public static final VehicleTutorialFragment newInstance(VehicleModel vehicleModel, int i, boolean z) {
        return INSTANCE.newInstance(vehicleModel, i, z);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.configuration.VehicleTutorialFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: VehicleTutorialFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentVehicleTutorialBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentVehicleTutorialBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentVehicleTutorialBinding;", 0);
        }

        public final FragmentVehicleTutorialBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentVehicleTutorialBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentVehicleTutorialBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public VehicleTutorialFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: VehicleTutorialFragment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/VehicleTutorialFragment$Companion;", "", "<init>", "()V", "ARG_VEHICLE_TUTORIAL_MODEL_NAME", "", "ARG_VEHICLE_TUTORIAL_FROM_SCREEN", "ARG_SHOW_CLOSE", "newInstance", "Lcom/piaggio/bike/ui/vehicle/configuration/VehicleTutorialFragment;", "vehicleModel", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "container", "", "showCloseButton", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ VehicleTutorialFragment newInstance$default(Companion companion, VehicleModel vehicleModel, int i, boolean z, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                z = false;
            }
            return companion.newInstance(vehicleModel, i, z);
        }

        @JvmStatic
        public final VehicleTutorialFragment newInstance(VehicleModel vehicleModel, int container, boolean showCloseButton) {
            Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
            VehicleTutorialFragment vehicleTutorialFragment = new VehicleTutorialFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(VehicleTutorialFragment.ARG_VEHICLE_TUTORIAL_MODEL_NAME, vehicleModel);
            bundle.putInt(VehicleTutorialFragment.ARG_VEHICLE_TUTORIAL_FROM_SCREEN, container);
            bundle.putBoolean(VehicleTutorialFragment.ARG_SHOW_CLOSE, showCloseButton);
            vehicleTutorialFragment.setArguments(bundle);
            return vehicleTutorialFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mVehicleModel = (VehicleModel) arguments.getParcelable(ARG_VEHICLE_TUTORIAL_MODEL_NAME);
            this.containerId = arguments.getInt(ARG_VEHICLE_TUTORIAL_FROM_SCREEN);
        }
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ImageButton imageButton = getViewBinding().btnTutorialCloseButton;
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean(ARG_SHOW_CLOSE)) {
            getViewBinding().btnTutorialCloseButton.setVisibility(0);
        }
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.configuration.VehicleTutorialFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VehicleTutorialFragment.onViewCreated$lambda$0$0(this.f$0, view2);
            }
        });
        ViewPager viewPager = getViewBinding().vpTutorial;
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        viewPager.setAdapter(new TutorialPagerAdapter(this, parentFragmentManager));
        getViewBinding().vehicleTutorialPagerIndicator.setupWithViewPager(viewPager);
        getViewBinding().btnTutorialNextButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.configuration.VehicleTutorialFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VehicleTutorialFragment.onViewCreated$lambda$2(this.f$0, view2);
            }
        });
        getViewBinding().btnTutorialPrevButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.configuration.VehicleTutorialFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VehicleTutorialFragment.onViewCreated$lambda$3(this.f$0, view2);
            }
        });
        getViewBinding().vpTutorial.addOnPageChangeListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0$0(VehicleTutorialFragment vehicleTutorialFragment, View view) {
        FragmentActivity activity = vehicleTutorialFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(VehicleTutorialFragment vehicleTutorialFragment, View view) {
        PagerAdapter adapter = vehicleTutorialFragment.getViewBinding().vpTutorial.getAdapter();
        if (adapter != null) {
            if (vehicleTutorialFragment.getViewBinding().vpTutorial.getCurrentItem() == adapter.getCount() - 1) {
                VehicleModel vehicleModel = vehicleTutorialFragment.mVehicleModel;
                if (vehicleModel != null) {
                    vehicleTutorialFragment.goToConnectionPairing(vehicleModel);
                    return;
                }
                return;
            }
            vehicleTutorialFragment.getViewBinding().vpTutorial.setCurrentItem(vehicleTutorialFragment.getViewBinding().vpTutorial.getCurrentItem() + 1, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(VehicleTutorialFragment vehicleTutorialFragment, View view) {
        if (vehicleTutorialFragment.getViewBinding().vpTutorial.getAdapter() == null || vehicleTutorialFragment.getViewBinding().vpTutorial.getCurrentItem() <= 0) {
            return;
        }
        vehicleTutorialFragment.getViewBinding().vpTutorial.setCurrentItem(vehicleTutorialFragment.getViewBinding().vpTutorial.getCurrentItem() - 1, true);
    }

    private final void goToConnectionPairing(VehicleModel vehicleModel) {
        int i = this.containerId;
        if (i == R.id.mainContainer) {
            ConnectionPairingFragment connectionPairingFragmentNewInstance$default = ConnectionPairingFragment.Companion.newInstance$default(ConnectionPairingFragment.INSTANCE, vehicleModel, R.id.mainContainer, false, 4, null);
            getParentFragmentManager().beginTransaction().replace(R.id.mainContainer, connectionPairingFragmentNewInstance$default, connectionPairingFragmentNewInstance$default.getClass().getName()).commitNow();
        } else if (i == R.id.container) {
            ConnectionPairingFragment connectionPairingFragmentNewInstance = ConnectionPairingFragment.INSTANCE.newInstance(vehicleModel, R.id.container, true);
            getParentFragmentManager().beginTransaction().replace(R.id.container, connectionPairingFragmentNewInstance, connectionPairingFragmentNewInstance.getClass().getName()).commit();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        if (getViewBinding().vpTutorial.getAdapter() != null) {
            getViewBinding().btnTutorialPrevButton.setVisibility(position == 0 ? 4 : 0);
        }
    }

    /* JADX INFO: compiled from: VehicleTutorialFragment.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\nH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/VehicleTutorialFragment$TutorialPagerAdapter;", "Landroidx/fragment/app/FragmentPagerAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "<init>", "(Lcom/piaggio/bike/ui/vehicle/configuration/VehicleTutorialFragment;Landroidx/fragment/app/FragmentManager;)V", "tutorialPages", "", "Lcom/piaggio/bike/data/entities/TutorialItem;", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "getPageTitle", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class TutorialPagerAdapter extends FragmentPagerAdapter {
        final /* synthetic */ VehicleTutorialFragment this$0;
        private final List<TutorialItem> tutorialPages;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TutorialPagerAdapter(VehicleTutorialFragment vehicleTutorialFragment, FragmentManager fragmentManager) {
            super(fragmentManager);
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            this.this$0 = vehicleTutorialFragment;
            this.tutorialPages = DataManager.INSTANCE.getTutorialVehicleItemList();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.tutorialPages.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int position) {
            return VehicleTutorialItemFragment.INSTANCE.newInstance(this.tutorialPages.get(position), position);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int position) {
            return "";
        }
    }
}
