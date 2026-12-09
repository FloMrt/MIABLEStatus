package com.piaggio.bike.ui.vehicle.livetracking;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageButton;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.appdoit.utils.view.viewpager.ViewPagerIndicator;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.VehicleDataMotoguzzi;
import com.piaggio.bike.data.VehicleDataRs660;
import com.piaggio.bike.data.VehicleDataV100Stelvio;
import com.piaggio.bike.data.VehicleDataV7;
import com.piaggio.bike.data.VehicleDataV85Euro5Plus;
import com.piaggio.bike.data.events.VehicleManagerEvent;
import com.piaggio.bike.data.vehicle.BaseVehicleData;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.databinding.FragmentVehicleLiveTrackingBinding;
import com.piaggio.bike.ui.vehicle.livetracking.adapters.TrackerInfoViewPagerAdapter;
import com.piaggio.bike.ui.vehicle.livetracking.adapters.TrackerInfoViewPagerAdapter85tt2024;
import com.piaggio.bike.ui.vehicle.livetracking.adapters.TrackerInfoViewPagerAdapterV7;
import com.piaggio.bike.ui.vehicle.livetracking.adapters.TrackerQuadrantViewPagerAdapter;
import com.piaggio.bike.ui.vehicle.livetracking.adapters.TrackerQuadrantViewPagerAdapterV100;
import com.piaggio.bike.ui.vehicle.livetracking.adapters.TrackerQuadrantViewPagerAdapterV7;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: LiveTrackingFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001e\u001f B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\b\u0010\u0018\u001a\u00020\u0011H\u0016J\b\u0010\u0019\u001a\u00020\u0011H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0016J\u0010\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001dH\u0007R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006!"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/livetracking/LiveTrackingFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentVehicleLiveTrackingBinding;", "<init>", "()V", "adapterQuadrant", "Landroidx/viewpager/widget/PagerAdapter;", "adapterInfo", "associatedVehicleModel", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "smartRangeEnabled", "", "getSmartRangeEnabled", "()Z", "setSmartRangeEnabled", "(Z)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "onStart", "onStop", "onResume", "onPause", "onDataReceived", NotificationCompat.CATEGORY_EVENT, "Lcom/piaggio/bike/data/events/VehicleManagerEvent$OnLowLatencyDataUpdated;", "QuadrantType", "InfoType", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LiveTrackingFragment extends BaseViewBindingFragment<FragmentVehicleLiveTrackingBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private PagerAdapter adapterInfo;
    private PagerAdapter adapterQuadrant;
    private VehicleModel associatedVehicleModel;
    private boolean smartRangeEnabled;

    /* JADX INFO: compiled from: LiveTrackingFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/livetracking/LiveTrackingFragment$InfoType;", "", "<init>", "(Ljava/lang/String;I)V", "TRIP_DISTANCE", "AVG_SPEED", "TRIP_EVALUATION", "BATTERY_VOLTAGE", "TRIP_AVG_FUEL_CONSUMPTION", "RESIDUAL_RANGE", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum InfoType {
        TRIP_DISTANCE,
        AVG_SPEED,
        TRIP_EVALUATION,
        BATTERY_VOLTAGE,
        TRIP_AVG_FUEL_CONSUMPTION,
        RESIDUAL_RANGE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<InfoType> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: LiveTrackingFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/livetracking/LiveTrackingFragment$QuadrantType;", "", "<init>", "(Ljava/lang/String;I)V", "RPM", "SPEED", "GG", "POWER", "FUEL_CONSUMPTION", "ACCELERATION", "SLIPPING", "HALF_NEEDLE", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum QuadrantType {
        RPM,
        SPEED,
        GG,
        POWER,
        FUEL_CONSUMPTION,
        ACCELERATION,
        SLIPPING,
        HALF_NEEDLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<QuadrantType> getEntries() {
            return $ENTRIES;
        }
    }

    @JvmStatic
    public static final LiveTrackingFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: LiveTrackingFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentVehicleLiveTrackingBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentVehicleLiveTrackingBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentVehicleLiveTrackingBinding;", 0);
        }

        public final FragmentVehicleLiveTrackingBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentVehicleLiveTrackingBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentVehicleLiveTrackingBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public LiveTrackingFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    public final boolean getSmartRangeEnabled() {
        return this.smartRangeEnabled;
    }

    public final void setSmartRangeEnabled(boolean z) {
        this.smartRangeEnabled = z;
    }

    /* JADX INFO: compiled from: LiveTrackingFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/livetracking/LiveTrackingFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/vehicle/livetracking/LiveTrackingFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final LiveTrackingFragment newInstance() {
            return new LiveTrackingFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:90:0x0213  */
    /* JADX WARN: Code duplicated, block: B:91:0x021a  */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x00b7, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V9_EURO5) == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00bf, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V9_EURO4) == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00c7, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_MG_V100) == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00cf, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_STONE) == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00d7, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_EURO4) == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00df, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_MG_V100_STELVIO) == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0109, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_SPECIAL) == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0111, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_STONE_E5) == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0115, code lost:
    
        r1 = new com.piaggio.bike.ui.vehicle.livetracking.adapters.TrackerQuadrantViewPagerAdapterV7(new com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingFragment.QuadrantType[]{com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingFragment.QuadrantType.POWER, com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingFragment.QuadrantType.FUEL_CONSUMPTION, com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingFragment.QuadrantType.ACCELERATION, com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingFragment.QuadrantType.RPM});
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0133, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_MG_V85_2023) == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0137, code lost:
    
        r1 = new com.piaggio.bike.ui.vehicle.livetracking.adapters.TrackerQuadrantViewPagerAdapterV100(kotlin.collections.CollectionsKt.mutableListOf(com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingFragment.QuadrantType.POWER, com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingFragment.QuadrantType.FUEL_CONSUMPTION, com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingFragment.QuadrantType.ACCELERATION, com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingFragment.QuadrantType.SLIPPING, com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingFragment.QuadrantType.GG, com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingFragment.QuadrantType.HALF_NEEDLE));
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01a4, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V9_EURO5) == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01ac, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V9_EURO4) == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01b4, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_MG_V100) == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01bc, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_STONE) == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01c4, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_EURO4) == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01cc, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_MG_V100_STELVIO) == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01e2, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_SPECIAL) == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01e9, code lost:
    
        if (r1.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_STONE_E5) == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01ec, code lost:
    
        r1 = new com.piaggio.bike.ui.vehicle.livetracking.adapters.TrackerInfoViewPagerAdapterV7();
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle savedInstanceState) {
        TrackerInfoViewPagerAdapter85tt2024 trackerInfoViewPagerAdapter85tt2024;
        PagerAdapter pagerAdapter;
        PagerAdapter pagerAdapter2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LiveTrackingFragment liveTrackingFragment = this;
        ImageButton closeButton = getViewBinding().closeButton;
        Intrinsics.checkNotNullExpressionValue(closeButton, "closeButton");
        BaseFragment.spacingWithStatusBar$default(liveTrackingFragment, closeButton, true, 0, 4, null);
        ViewPager vehicleLiveTrackingQuadrantPager = getViewBinding().vehicleLiveTrackingQuadrantPager;
        Intrinsics.checkNotNullExpressionValue(vehicleLiveTrackingQuadrantPager, "vehicleLiveTrackingQuadrantPager");
        BaseFragment.spacingWithStatusBar$default(liveTrackingFragment, vehicleLiveTrackingQuadrantPager, true, 0, 4, null);
        ViewPagerIndicator vehicleLiveTrackingQuadrantPagerIndicator = getViewBinding().vehicleLiveTrackingQuadrantPagerIndicator;
        Intrinsics.checkNotNullExpressionValue(vehicleLiveTrackingQuadrantPagerIndicator, "vehicleLiveTrackingQuadrantPagerIndicator");
        BaseFragment.spacingWithStatusBar$default(liveTrackingFragment, vehicleLiveTrackingQuadrantPagerIndicator, true, 0, 4, null);
        ViewPager vehicleLiveTrackingInfoPager = getViewBinding().vehicleLiveTrackingInfoPager;
        Intrinsics.checkNotNullExpressionValue(vehicleLiveTrackingInfoPager, "vehicleLiveTrackingInfoPager");
        BaseFragment.spacingWithNavigationBar$default(liveTrackingFragment, vehicleLiveTrackingInfoPager, false, 2, null);
        getViewBinding().vehicleLiveTrackingQuadrantPagerIndicator.setupWithViewPager(getViewBinding().vehicleLiveTrackingQuadrantPager, true);
        VehicleModel vehicleModel = this.associatedVehicleModel;
        String modelId = vehicleModel != null ? vehicleModel.getModelId() : null;
        if (modelId != null) {
            switch (modelId.hashCode()) {
                case -2009301808:
                    break;
                case -2001189240:
                    break;
                case -1989745413:
                    break;
                case -1076321842:
                    if (modelId.equals(VehicleModel.ID_MG_V85)) {
                        TrackerQuadrantViewPagerAdapter trackerQuadrantViewPagerAdapter = new TrackerQuadrantViewPagerAdapter(new QuadrantType[]{QuadrantType.POWER, QuadrantType.FUEL_CONSUMPTION, QuadrantType.ACCELERATION, QuadrantType.SLIPPING});
                        this.adapterQuadrant = trackerQuadrantViewPagerAdapter;
                        getViewBinding().vehicleLiveTrackingQuadrantPagerIndicator.setupWithViewPager(getViewBinding().vehicleLiveTrackingQuadrantPager, true);
                        ViewPager viewPager = getViewBinding().vehicleLiveTrackingQuadrantPager;
                        viewPager.setOffscreenPageLimit(1);
                        PagerAdapter pagerAdapter3 = this.adapterQuadrant;
                        if (pagerAdapter3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapterQuadrant");
                            pagerAdapter3 = null;
                        }
                        viewPager.setAdapter(pagerAdapter3);
                        VehicleModel vehicleModel2 = this.associatedVehicleModel;
                        String modelId2 = vehicleModel2 != null ? vehicleModel2.getModelId() : null;
                        if (modelId2 != null) {
                            switch (modelId2.hashCode()) {
                                case -2009301808:
                                    if (modelId2.equals(VehicleModel.ID_MG_V85_2023)) {
                                        trackerInfoViewPagerAdapter85tt2024 = new TrackerInfoViewPagerAdapter85tt2024();
                                        this.adapterInfo = trackerInfoViewPagerAdapter85tt2024;
                                        ViewPager viewPager2 = getViewBinding().vehicleLiveTrackingInfoPager;
                                        viewPager2.setOffscreenPageLimit(1);
                                        pagerAdapter = this.adapterInfo;
                                        if (pagerAdapter == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("adapterInfo");
                                            pagerAdapter2 = null;
                                        } else {
                                            pagerAdapter2 = pagerAdapter;
                                        }
                                        viewPager2.setAdapter(pagerAdapter2);
                                        getViewBinding().closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingFragment$$ExternalSyntheticLambda0
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view2) {
                                                LiveTrackingFragment.onViewCreated$lambda$2(this.f$0, view2);
                                            }
                                        });
                                        return;
                                    }
                                    break;
                                case -2001189240:
                                    break;
                                case -1989745413:
                                    break;
                                case -1076321842:
                                    if (modelId2.equals(VehicleModel.ID_MG_V85)) {
                                        trackerInfoViewPagerAdapter85tt2024 = new TrackerInfoViewPagerAdapter();
                                        this.adapterInfo = trackerInfoViewPagerAdapter85tt2024;
                                        ViewPager viewPager3 = getViewBinding().vehicleLiveTrackingInfoPager;
                                        viewPager3.setOffscreenPageLimit(1);
                                        pagerAdapter = this.adapterInfo;
                                        if (pagerAdapter == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("adapterInfo");
                                            pagerAdapter2 = null;
                                        } else {
                                            pagerAdapter2 = pagerAdapter;
                                        }
                                        viewPager3.setAdapter(pagerAdapter2);
                                        getViewBinding().closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingFragment$$ExternalSyntheticLambda0
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view2) {
                                                LiveTrackingFragment.onViewCreated$lambda$2(this.f$0, view2);
                                            }
                                        });
                                        return;
                                    }
                                    break;
                                case -1041036848:
                                    break;
                                case -417072215:
                                    break;
                                case -404175577:
                                    break;
                                case 3563963:
                                    break;
                                case 1357935147:
                                    break;
                                case 1357935148:
                                    break;
                            }
                        }
                        VehicleModel vehicleModel3 = this.associatedVehicleModel;
                        throw new IllegalStateException("Unhandled vehicle " + (vehicleModel3 != null ? vehicleModel3.getModelId() : null));
                    }
                    break;
                case -1041036848:
                    break;
                case -417072215:
                    break;
                case -404175577:
                    break;
                case 3563963:
                    break;
                case 1357935147:
                    break;
                case 1357935148:
                    break;
            }
        }
        VehicleModel vehicleModel4 = this.associatedVehicleModel;
        throw new IllegalStateException("Unhandled vehicle " + (vehicleModel4 != null ? vehicleModel4.getModelId() : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(LiveTrackingFragment liveTrackingFragment, View view) {
        FragmentActivity activity = liveTrackingFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        EventBus.getDefault().unregister(this);
        super.onStop();
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.addFlags(128);
        }
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.clearFlags(128);
        }
        super.onPause();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDataReceived(VehicleManagerEvent.OnLowLatencyDataUpdated event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BaseVehicleData vehicleData = event.getVehicleData();
        PagerAdapter pagerAdapter = null;
        if (vehicleData instanceof VehicleDataMotoguzzi) {
            PagerAdapter pagerAdapter2 = this.adapterQuadrant;
            if (pagerAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterQuadrant");
                pagerAdapter2 = null;
            }
            ((TrackerQuadrantViewPagerAdapter) pagerAdapter2).notifyUpdate(DataManager.INSTANCE.getVehicleDataManager(), (VehicleDataMotoguzzi) event.getVehicleData());
            PagerAdapter pagerAdapter3 = this.adapterInfo;
            if (pagerAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterInfo");
            } else {
                pagerAdapter = pagerAdapter3;
            }
            ((TrackerInfoViewPagerAdapter) pagerAdapter).notifyUpdate(DataManager.INSTANCE.getVehicleDataManager(), (VehicleDataMotoguzzi) event.getVehicleData());
            return;
        }
        if (vehicleData instanceof VehicleDataV7) {
            PagerAdapter pagerAdapter4 = this.adapterQuadrant;
            if (pagerAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterQuadrant");
                pagerAdapter4 = null;
            }
            ((TrackerQuadrantViewPagerAdapterV7) pagerAdapter4).notifyUpdate(DataManager.INSTANCE.getVehicleDataManager(), (VehicleDataV7) event.getVehicleData());
            PagerAdapter pagerAdapter5 = this.adapterInfo;
            if (pagerAdapter5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterInfo");
            } else {
                pagerAdapter = pagerAdapter5;
            }
            ((TrackerInfoViewPagerAdapterV7) pagerAdapter).notifyUpdate(DataManager.INSTANCE.getVehicleDataManager(), (VehicleDataV7) event.getVehicleData());
            return;
        }
        if (vehicleData instanceof VehicleDataRs660) {
            PagerAdapter pagerAdapter6 = this.adapterQuadrant;
            if (pagerAdapter6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterQuadrant");
                pagerAdapter6 = null;
            }
            ((TrackerQuadrantViewPagerAdapterV100) pagerAdapter6).notifyUpdate(DataManager.INSTANCE.getVehicleDataManager(), (VehicleDataRs660) event.getVehicleData());
            PagerAdapter pagerAdapter7 = this.adapterInfo;
            if (pagerAdapter7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterInfo");
            } else {
                pagerAdapter = pagerAdapter7;
            }
            ((TrackerInfoViewPagerAdapterV7) pagerAdapter).notifyUpdate(DataManager.INSTANCE.getVehicleDataManager(), (VehicleDataRs660) event.getVehicleData());
            return;
        }
        if (vehicleData instanceof VehicleDataV100Stelvio) {
            PagerAdapter pagerAdapter8 = this.adapterQuadrant;
            if (pagerAdapter8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterQuadrant");
                pagerAdapter8 = null;
            }
            ((TrackerQuadrantViewPagerAdapterV100) pagerAdapter8).notifyUpdate(DataManager.INSTANCE.getVehicleDataManager(), (VehicleDataV100Stelvio) event.getVehicleData());
            PagerAdapter pagerAdapter9 = this.adapterInfo;
            if (pagerAdapter9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterInfo");
            } else {
                pagerAdapter = pagerAdapter9;
            }
            ((TrackerInfoViewPagerAdapterV7) pagerAdapter).notifyUpdate(DataManager.INSTANCE.getVehicleDataManager(), (VehicleDataV100Stelvio) event.getVehicleData());
            return;
        }
        if (vehicleData instanceof VehicleDataV85Euro5Plus) {
            int iRoundToInt = MathKt.roundToInt(((VehicleDataV85Euro5Plus) event.getVehicleData()).getRollAngle());
            if (iRoundToInt > 60 || iRoundToInt < -60) {
                PagerAdapter pagerAdapter10 = this.adapterQuadrant;
                if (pagerAdapter10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterQuadrant");
                    pagerAdapter10 = null;
                }
                if (((TrackerQuadrantViewPagerAdapterV100) pagerAdapter10).getCount() == 6) {
                    PagerAdapter pagerAdapter11 = this.adapterQuadrant;
                    if (pagerAdapter11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapterQuadrant");
                        pagerAdapter11 = null;
                    }
                    ViewPager viewPager = getViewBinding().vehicleLiveTrackingQuadrantPager;
                    Intrinsics.checkNotNull(viewPager, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((TrackerQuadrantViewPagerAdapterV100) pagerAdapter11).destroyLeanAngleItem(viewPager);
                    PagerAdapter pagerAdapter12 = this.adapterQuadrant;
                    if (pagerAdapter12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapterQuadrant");
                        pagerAdapter12 = null;
                    }
                    ((TrackerQuadrantViewPagerAdapterV100) pagerAdapter12).notifyDataSetChanged();
                }
            }
            PagerAdapter pagerAdapter13 = this.adapterQuadrant;
            if (pagerAdapter13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterQuadrant");
                pagerAdapter13 = null;
            }
            ((TrackerQuadrantViewPagerAdapterV100) pagerAdapter13).notifyUpdate(DataManager.INSTANCE.getVehicleDataManager(), (VehicleDataV85Euro5Plus) event.getVehicleData());
            PagerAdapter pagerAdapter14 = this.adapterInfo;
            if (pagerAdapter14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterInfo");
            } else {
                pagerAdapter = pagerAdapter14;
            }
            ((TrackerInfoViewPagerAdapter85tt2024) pagerAdapter).notifyUpdate(DataManager.INSTANCE.getVehicleDataManager(), (VehicleDataV85Euro5Plus) event.getVehicleData());
        }
    }
}
