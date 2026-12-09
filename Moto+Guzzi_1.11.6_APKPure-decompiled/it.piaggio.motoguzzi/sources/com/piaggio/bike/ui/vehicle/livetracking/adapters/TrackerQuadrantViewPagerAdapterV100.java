package com.piaggio.bike.ui.vehicle.livetracking.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.viewpager.widget.PagerAdapter;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.piaggio.bike.R;
import com.piaggio.bike.data.VehicleDataRs660;
import com.piaggio.bike.data.VehicleDataV100Stelvio;
import com.piaggio.bike.data.VehicleDataV85Euro5Plus;
import com.piaggio.bike.data.vehicle.AccelerationUnit;
import com.piaggio.bike.data.vehicle.BaseVehicleDataManager;
import com.piaggio.bike.data.vehicle.FuelConsumptionUnit;
import com.piaggio.bike.data.vehicle.SpeedUnit;
import com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingFragment;
import com.piaggio.bike.ui.vehicle.livetracking.TrackingQuadrantBarsView;
import com.piaggio.bike.ui.vehicle.livetracking.TrackingQuadrantGGView;
import com.piaggio.bike.ui.vehicle.livetracking.TrackingQuadrantHalfNeedleView;
import com.piaggio.bike.ui.vehicle.livetracking.TrackingQuadrantView;
import com.piaggio.bike.utils.extension.NumberExtensionKt;
import com.triggertrap.seekarc.SeekArc;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.time.DurationKt;
import timber.log.Timber;

/* JADX INFO: compiled from: TrackerQuadrantViewPagerAdapterV100.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 G2\u00020\u0001:\u0001GB\u0017\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u00112\u0006\u0010\u001f\u001a\u00020 J\u001e\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\n0\u000fj\b\u0012\u0004\u0012\u00020\n`\u00112\u0006\u0010\u001f\u001a\u00020 J\u0018\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0016J \u00109\u001a\u00020:2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u0010;\u001a\u000204H\u0016J\u000e\u0010<\u001a\u00020:2\u0006\u00105\u001a\u000206J\u0018\u0010=\u001a\u0002022\u0006\u0010>\u001a\u00020/2\u0006\u0010;\u001a\u000204H\u0016J\b\u0010?\u001a\u000208H\u0016J\u0016\u0010@\u001a\u00020:2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DJ\u0016\u0010@\u001a\u00020:2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020EJ\u0016\u0010@\u001a\u00020:2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020FR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR!\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R!\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R!\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R!\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\n0\u000fj\b\u0012\u0004\u0012\u00020\n`\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R!\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\n0\u000fj\b\u0012\u0004\u0012\u00020\n`\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R!\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\n0\u000fj\b\u0012\u0004\u0012\u00020\n`\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\u001a\u0010+\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R!\u0010.\u001a\u0012\u0012\u0004\u0012\u00020/0\u000fj\b\u0012\u0004\u0012\u00020/`\u0011¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0013R\u000e\u00101\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/livetracking/adapters/TrackerQuadrantViewPagerAdapterV100;", "Landroidx/viewpager/widget/PagerAdapter;", "array", "", "Lcom/piaggio/bike/ui/vehicle/livetracking/LiveTrackingFragment$QuadrantType;", "<init>", "(Ljava/util/List;)V", "getArray", "()Ljava/util/List;", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "FUEL_CONSUMPTION_VALUES_KML", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getFUEL_CONSUMPTION_VALUES_KML", "()Ljava/util/ArrayList;", "FUEL_CONSUMPTION_VALUES_MPG_UK", "getFUEL_CONSUMPTION_VALUES_MPG_UK", "FUEL_CONSUMPTION_VALUES_MPG_US", "getFUEL_CONSUMPTION_VALUES_MPG_US", "FUEL_CONSUMPTION_LABELS_KML", "getFUEL_CONSUMPTION_LABELS_KML", "FUEL_CONSUMPTION_LABELS_MPG_UK", "getFUEL_CONSUMPTION_LABELS_MPG_UK", "FUEL_CONSUMPTION_LABELS_MPG_US", "getFUEL_CONSUMPTION_LABELS_MPG_US", "getFuelConsumptionValues", "fuelConsumptionUnit", "Lcom/piaggio/bike/data/vehicle/FuelConsumptionUnit;", "getFuelConsumptionLabels", "consumptionFormatter", "Ljava/text/DecimalFormat;", "getConsumptionFormatter", "()Ljava/text/DecimalFormat;", "setConsumptionFormatter", "(Ljava/text/DecimalFormat;)V", "slippingFormatter", "getSlippingFormatter", "setSlippingFormatter", "ggFormatter", "getGgFormatter", "setGgFormatter", "viewList", "Landroid/view/View;", "getViewList", "leanAngleIsRemoved", "", "instantiateItem", "", "container", "Landroid/view/ViewGroup;", "position", "", "destroyItem", "", "item", "destroyLeanAngleItem", "isViewFromObject", ViewHierarchyConstants.VIEW_KEY, "getCount", "notifyUpdate", "vehicleDataManager", "Lcom/piaggio/bike/data/vehicle/BaseVehicleDataManager;", "vehicleData", "Lcom/piaggio/bike/data/VehicleDataRs660;", "Lcom/piaggio/bike/data/VehicleDataV100Stelvio;", "Lcom/piaggio/bike/data/VehicleDataV85Euro5Plus;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TrackerQuadrantViewPagerAdapterV100 extends PagerAdapter {
    private static final int ACCELERATION_MAX_G = 2;
    public static final int LEAN_ANGLE_MAX = 60;
    public static final int LEAN_ANGLE_MIN = -60;
    private static final int MAX_SCALE = 10000;
    private static final int POWER_MAX_KW = 90;
    private static final int RPM_MAX = 12000;
    private static final int SLIPPING_MAX = 100;
    private static final int SPEED_MAX_KMH = 250;
    private static final int TORQUE_MAX = 100;
    private final ArrayList<String> FUEL_CONSUMPTION_LABELS_KML;
    private final ArrayList<String> FUEL_CONSUMPTION_LABELS_MPG_UK;
    private final ArrayList<String> FUEL_CONSUMPTION_LABELS_MPG_US;
    private final ArrayList<Float> FUEL_CONSUMPTION_VALUES_KML;
    private final ArrayList<Float> FUEL_CONSUMPTION_VALUES_MPG_UK;
    private final ArrayList<Float> FUEL_CONSUMPTION_VALUES_MPG_US;
    private final String TAG;
    private final List<LiveTrackingFragment.QuadrantType> array;
    private DecimalFormat consumptionFormatter;
    private DecimalFormat ggFormatter;
    private boolean leanAngleIsRemoved;
    private DecimalFormat slippingFormatter;
    private final ArrayList<View> viewList;

    /* JADX INFO: compiled from: TrackerQuadrantViewPagerAdapterV100.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[FuelConsumptionUnit.values().length];
            try {
                iArr[FuelConsumptionUnit.METRIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FuelConsumptionUnit.IMPERIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FuelConsumptionUnit.IMPERIAL_US.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[LiveTrackingFragment.QuadrantType.values().length];
            try {
                iArr2[LiveTrackingFragment.QuadrantType.SPEED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[LiveTrackingFragment.QuadrantType.RPM.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[LiveTrackingFragment.QuadrantType.POWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[LiveTrackingFragment.QuadrantType.FUEL_CONSUMPTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[LiveTrackingFragment.QuadrantType.ACCELERATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[LiveTrackingFragment.QuadrantType.SLIPPING.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[LiveTrackingFragment.QuadrantType.GG.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[LiveTrackingFragment.QuadrantType.HALF_NEEDLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[SpeedUnit.values().length];
            try {
                iArr3[SpeedUnit.METRIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[SpeedUnit.IMPERIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public TrackerQuadrantViewPagerAdapterV100(List<LiveTrackingFragment.QuadrantType> array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.array = array;
        this.TAG = "TrackerQuadrantViewPagerAdapter";
        Float fValueOf = Float.valueOf(10.0f);
        Float fValueOf2 = Float.valueOf(15.0f);
        Float fValueOf3 = Float.valueOf(20.0f);
        Float fValueOf4 = Float.valueOf(25.0f);
        Float fValueOf5 = Float.valueOf(30.0f);
        this.FUEL_CONSUMPTION_VALUES_KML = CollectionsKt.arrayListOf(fValueOf, fValueOf2, fValueOf3, fValueOf4, fValueOf5);
        Float fValueOf6 = Float.valueOf(45.0f);
        Float fValueOf7 = Float.valueOf(60.0f);
        this.FUEL_CONSUMPTION_VALUES_MPG_UK = CollectionsKt.arrayListOf(fValueOf2, fValueOf5, fValueOf6, fValueOf7, Float.valueOf(75.0f));
        this.FUEL_CONSUMPTION_VALUES_MPG_US = CollectionsKt.arrayListOf(fValueOf3, fValueOf5, Float.valueOf(40.0f), Float.valueOf(50.0f), fValueOf7);
        this.FUEL_CONSUMPTION_LABELS_KML = CollectionsKt.arrayListOf("< 10", "15-10", "20-15", "25-20", "30-25", "> 30");
        this.FUEL_CONSUMPTION_LABELS_MPG_UK = CollectionsKt.arrayListOf("< 15", "30-15", "45-30", "60-45", "75-60", "> 75");
        this.FUEL_CONSUMPTION_LABELS_MPG_US = CollectionsKt.arrayListOf("< 20", "30-20", "40-30", "50-40", "60-50", "> 60");
        this.consumptionFormatter = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
        this.slippingFormatter = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
        this.ggFormatter = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
        this.viewList = new ArrayList<>();
    }

    public final List<LiveTrackingFragment.QuadrantType> getArray() {
        return this.array;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final ArrayList<Float> getFUEL_CONSUMPTION_VALUES_KML() {
        return this.FUEL_CONSUMPTION_VALUES_KML;
    }

    public final ArrayList<Float> getFUEL_CONSUMPTION_VALUES_MPG_UK() {
        return this.FUEL_CONSUMPTION_VALUES_MPG_UK;
    }

    public final ArrayList<Float> getFUEL_CONSUMPTION_VALUES_MPG_US() {
        return this.FUEL_CONSUMPTION_VALUES_MPG_US;
    }

    public final ArrayList<String> getFUEL_CONSUMPTION_LABELS_KML() {
        return this.FUEL_CONSUMPTION_LABELS_KML;
    }

    public final ArrayList<String> getFUEL_CONSUMPTION_LABELS_MPG_UK() {
        return this.FUEL_CONSUMPTION_LABELS_MPG_UK;
    }

    public final ArrayList<String> getFUEL_CONSUMPTION_LABELS_MPG_US() {
        return this.FUEL_CONSUMPTION_LABELS_MPG_US;
    }

    public final ArrayList<Float> getFuelConsumptionValues(FuelConsumptionUnit fuelConsumptionUnit) {
        Intrinsics.checkNotNullParameter(fuelConsumptionUnit, "fuelConsumptionUnit");
        int i = WhenMappings.$EnumSwitchMapping$0[fuelConsumptionUnit.ordinal()];
        if (i == 1) {
            return this.FUEL_CONSUMPTION_VALUES_KML;
        }
        if (i == 2) {
            return this.FUEL_CONSUMPTION_VALUES_MPG_UK;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return this.FUEL_CONSUMPTION_VALUES_MPG_US;
    }

    public final ArrayList<String> getFuelConsumptionLabels(FuelConsumptionUnit fuelConsumptionUnit) {
        Intrinsics.checkNotNullParameter(fuelConsumptionUnit, "fuelConsumptionUnit");
        int i = WhenMappings.$EnumSwitchMapping$0[fuelConsumptionUnit.ordinal()];
        if (i == 1) {
            return this.FUEL_CONSUMPTION_LABELS_KML;
        }
        if (i == 2) {
            return this.FUEL_CONSUMPTION_LABELS_MPG_UK;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return this.FUEL_CONSUMPTION_LABELS_MPG_US;
    }

    public final DecimalFormat getConsumptionFormatter() {
        return this.consumptionFormatter;
    }

    public final void setConsumptionFormatter(DecimalFormat decimalFormat) {
        Intrinsics.checkNotNullParameter(decimalFormat, "<set-?>");
        this.consumptionFormatter = decimalFormat;
    }

    public final DecimalFormat getSlippingFormatter() {
        return this.slippingFormatter;
    }

    public final void setSlippingFormatter(DecimalFormat decimalFormat) {
        Intrinsics.checkNotNullParameter(decimalFormat, "<set-?>");
        this.slippingFormatter = decimalFormat;
    }

    public final DecimalFormat getGgFormatter() {
        return this.ggFormatter;
    }

    public final void setGgFormatter(DecimalFormat decimalFormat) {
        Intrinsics.checkNotNullParameter(decimalFormat, "<set-?>");
        this.ggFormatter = decimalFormat;
    }

    public final ArrayList<View> getViewList() {
        return this.viewList;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup container, int position) {
        TrackingQuadrantView trackingQuadrantView;
        Intrinsics.checkNotNullParameter(container, "container");
        switch (WhenMappings.$EnumSwitchMapping$1[this.array.get(position).ordinal()]) {
            case 1:
                Context context = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                TrackingQuadrantView trackingQuadrantView2 = new TrackingQuadrantView(context, null, 0, 6, null);
                trackingQuadrantView2.getDescription().setText(container.getContext().getString(R.string.live_tracking_quadrant_speed_label));
                trackingQuadrantView2.getSeekArc().setMax(2500000);
                trackingQuadrantView = trackingQuadrantView2;
                break;
            case 2:
                Context context2 = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                TrackingQuadrantView trackingQuadrantView3 = new TrackingQuadrantView(context2, null, 0, 6, null);
                trackingQuadrantView3.getValueUnit().setText(container.getContext().getString(R.string.live_tracking_quadrant_rpm_unit));
                trackingQuadrantView3.getDescription().setText(container.getContext().getString(R.string.live_tracking_quadrant_rpm_label));
                trackingQuadrantView3.getSeekArc().setMax(RPM_MAX);
                trackingQuadrantView = trackingQuadrantView3;
                break;
            case 3:
                Context context3 = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                TrackingQuadrantView trackingQuadrantView4 = new TrackingQuadrantView(context3, null, 0, 6, null);
                trackingQuadrantView4.getDescription().setText(container.getContext().getString(R.string.live_tracking_quadrant_power_label));
                trackingQuadrantView4.getValueUnit().setText(container.getContext().getString(R.string.live_tracking_quadrant_power_unit_kw));
                trackingQuadrantView4.getSeekArc().setMax(900000);
                trackingQuadrantView = trackingQuadrantView4;
                break;
            case 4:
                Context context4 = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                TrackingQuadrantBarsView trackingQuadrantBarsView = new TrackingQuadrantBarsView(context4, null, 0, 6, null);
                trackingQuadrantBarsView.getDescription().setText(container.getContext().getString(R.string.live_tracking_quadrant_fuel_consumption_label));
                trackingQuadrantView = trackingQuadrantBarsView;
                break;
            case 5:
                Context context5 = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                TrackingQuadrantView trackingQuadrantView5 = new TrackingQuadrantView(context5, null, 0, 6, null);
                trackingQuadrantView5.getDescription().setText(container.getContext().getString(R.string.live_tracking_quadrant_acceleration_label));
                trackingQuadrantView5.getValueUnit().setText(container.getContext().getString(R.string.live_tracking_quadrant_acceleration_unit_kw));
                trackingQuadrantView5.getSeekArc().setMax(AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH);
                trackingQuadrantView5.getSeekArc().setProgressColor(Color.parseColor("#00000000"));
                trackingQuadrantView = trackingQuadrantView5;
                break;
            case 6:
                Context context6 = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                TrackingQuadrantView trackingQuadrantView6 = new TrackingQuadrantView(context6, null, 0, 6, null);
                trackingQuadrantView6.getDescription().setText(container.getContext().getString(R.string.live_tracking_quadrant_slipping_label));
                trackingQuadrantView6.getValueUnit().setText(container.getContext().getString(R.string.live_tracking_quadrant_slipping_unit));
                trackingQuadrantView6.getSeekArc().setMax(DurationKt.NANOS_IN_MILLIS);
                trackingQuadrantView = trackingQuadrantView6;
                break;
            case 7:
                Context context7 = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                TrackingQuadrantGGView trackingQuadrantGGView = new TrackingQuadrantGGView(context7, null, 0, 6, null);
                trackingQuadrantGGView.getValueX().setText(IdManager.DEFAULT_VERSION_NAME);
                trackingQuadrantGGView.getValueY().setText(IdManager.DEFAULT_VERSION_NAME);
                trackingQuadrantGGView.getQuadrantGG().setScale(1.0f);
                trackingQuadrantGGView.getQuadrantGG().setValue(0.0f, 0.0f);
                trackingQuadrantView = trackingQuadrantGGView;
                break;
            case 8:
                Context context8 = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                TrackingQuadrantHalfNeedleView trackingQuadrantHalfNeedleView = new TrackingQuadrantHalfNeedleView(context8, null, 0, 6, null);
                trackingQuadrantHalfNeedleView.getDescription().setText("LEAN ANGLE");
                trackingQuadrantHalfNeedleView.getValueUnit().setText("DEG");
                trackingQuadrantHalfNeedleView.getSeekArc().setMax(120);
                trackingQuadrantView = trackingQuadrantHalfNeedleView;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        trackingQuadrantView.setTag(Integer.valueOf(position));
        container.addView(trackingQuadrantView);
        this.viewList.add(trackingQuadrantView);
        return trackingQuadrantView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup container, int position, Object item) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(item, "item");
        View view = (View) item;
        this.viewList.remove(view);
        if (!(item instanceof View)) {
            view = null;
        }
        container.removeView(view);
    }

    public final void destroyLeanAngleItem(ViewGroup container) {
        Object next;
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.leanAngleIsRemoved) {
            return;
        }
        Iterator<T> it2 = this.viewList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!(((View) next) instanceof TrackingQuadrantHalfNeedleView));
        View view = (View) next;
        if (view != null) {
            destroyItem(container, this.viewList.indexOf(view), (Object) view);
            List<LiveTrackingFragment.QuadrantType> list = this.array;
            list.remove(CollectionsKt.getLastIndex(list));
            this.leanAngleIsRemoved = true;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object item) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(view, item);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.array.size();
    }

    public final void notifyUpdate(BaseVehicleDataManager vehicleDataManager, VehicleDataRs660 vehicleData) {
        double d;
        Intrinsics.checkNotNullParameter(vehicleDataManager, "vehicleDataManager");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        Iterator<View> it2 = this.viewList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            View next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            View view = next;
            List<LiveTrackingFragment.QuadrantType> list = this.array;
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
            switch (WhenMappings.$EnumSwitchMapping$1[list.get(((Integer) tag).intValue()).ordinal()]) {
                case 1:
                    if ((view instanceof TrackingQuadrantView ? (TrackingQuadrantView) view : null) == null) {
                        continue;
                    } else {
                        double dSpeedFromMetricToCurrentUnit = vehicleDataManager.speedFromMetricToCurrentUnit(vehicleData.getSpeedometerKmHFiltered());
                        TrackingQuadrantView trackingQuadrantView = (TrackingQuadrantView) view;
                        SeekArc seekArc = trackingQuadrantView.getSeekArc();
                        int i = WhenMappings.$EnumSwitchMapping$2[vehicleDataManager.getSpeedUnit().ordinal()];
                        if (i == 1) {
                            d = dSpeedFromMetricToCurrentUnit;
                        } else {
                            if (i != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            d = ((double) 1.60934f) * dSpeedFromMetricToCurrentUnit;
                        }
                        seekArc.setProgress(((int) d) * 10000);
                        trackingQuadrantView.getValue().setText(String.valueOf(MathKt.roundToInt(dSpeedFromMetricToCurrentUnit)));
                        trackingQuadrantView.getValueUnit().setText(vehicleDataManager.getDistanceUnit().getSymbol());
                    }
                    break;
                case 2:
                    if ((view instanceof TrackingQuadrantView ? (TrackingQuadrantView) view : null) != null) {
                        int iRoundToInt = MathKt.roundToInt(vehicleData.getRpmFiltered());
                        TrackingQuadrantView trackingQuadrantView2 = (TrackingQuadrantView) view;
                        trackingQuadrantView2.getValue().setText(String.valueOf(iRoundToInt));
                        trackingQuadrantView2.getSeekArc().setProgress(iRoundToInt);
                    }
                    break;
                case 3:
                    if ((view instanceof TrackingQuadrantView ? (TrackingQuadrantView) view : null) != null) {
                        double powerFiltered = vehicleData.getPowerFiltered();
                        TrackingQuadrantView trackingQuadrantView3 = (TrackingQuadrantView) view;
                        trackingQuadrantView3.getValue().setText(String.valueOf(MathKt.roundToInt(powerFiltered)));
                        trackingQuadrantView3.getSeekArc().setProgress((int) (powerFiltered * ((double) 10000)));
                    }
                    break;
                case 4:
                    if ((view instanceof TrackingQuadrantBarsView ? (TrackingQuadrantBarsView) view : null) != null) {
                        double dFuelConsumptionFromMetricToCurrentUnit = vehicleDataManager.fuelConsumptionFromMetricToCurrentUnit(vehicleData.getConsumptionKmlFiltered());
                        TrackingQuadrantBarsView trackingQuadrantBarsView = (TrackingQuadrantBarsView) view;
                        trackingQuadrantBarsView.getBars().setup(getFuelConsumptionValues(vehicleDataManager.getFuelConsumptionUnit()), getFuelConsumptionLabels(vehicleDataManager.getFuelConsumptionUnit()));
                        trackingQuadrantBarsView.getBars().setValue((float) dFuelConsumptionFromMetricToCurrentUnit);
                        trackingQuadrantBarsView.getValue().setText(this.consumptionFormatter.format(dFuelConsumptionFromMetricToCurrentUnit));
                        trackingQuadrantBarsView.getValueUnit().setText(vehicleDataManager.getFuelConsumptionUnit().getSymbol());
                    }
                    break;
                case 5:
                    if ((view instanceof TrackingQuadrantView ? (TrackingQuadrantView) view : null) != null) {
                        double accelerationFiltered = vehicleData.getAccelerationFiltered();
                        TrackingQuadrantView trackingQuadrantView4 = (TrackingQuadrantView) view;
                        trackingQuadrantView4.getValue().setText(NumberExtensionKt.format(accelerationFiltered, 1));
                        trackingQuadrantView4.getSeekArc().setProgress((int) ((accelerationFiltered + ((double) 1)) * ((double) 10000)));
                    }
                    break;
                case 6:
                    if ((view instanceof TrackingQuadrantView ? (TrackingQuadrantView) view : null) != null) {
                        double slipFiltered = vehicleData.getSlipFiltered();
                        TrackingQuadrantView trackingQuadrantView5 = (TrackingQuadrantView) view;
                        trackingQuadrantView5.getValue().setText(this.slippingFormatter.format(slipFiltered));
                        trackingQuadrantView5.getSeekArc().setProgress((int) (slipFiltered * ((double) 5) * ((double) 10000)));
                    }
                    break;
                case 7:
                    if ((view instanceof TrackingQuadrantGGView ? (TrackingQuadrantGGView) view : null) != null) {
                        TrackingQuadrantGGView trackingQuadrantGGView = (TrackingQuadrantGGView) view;
                        trackingQuadrantGGView.getValueX().setText(this.ggFormatter.format(Math.abs(vehicleData.getLateralAccelerationFiltered())) + " " + AccelerationUnit.METRIC.getSymbol());
                        trackingQuadrantGGView.getValueY().setText(this.ggFormatter.format(Math.abs(vehicleData.getLongitudinalAccelerationFiltered())) + " " + AccelerationUnit.METRIC.getSymbol());
                        trackingQuadrantGGView.getValueXSign().setVisibility(vehicleData.getLateralAccelerationFiltered() < 0.0d ? 0 : 8);
                        trackingQuadrantGGView.getValueYSign().setVisibility(vehicleData.getLongitudinalAccelerationFiltered() >= 0.0d ? 8 : 0);
                        trackingQuadrantGGView.getQuadrantGG().setValue(((float) vehicleData.getLateralAccelerationFiltered()) * 0.82f, ((float) vehicleData.getLongitudinalAccelerationFiltered()) * 0.82f);
                    }
                    break;
                case 8:
                    if ((view instanceof TrackingQuadrantHalfNeedleView ? (TrackingQuadrantHalfNeedleView) view : null) != null) {
                        int iRoundToInt2 = MathKt.roundToInt(vehicleData.getRollAngleFiltered());
                        if (iRoundToInt2 < -60) {
                            iRoundToInt2 = -60;
                        }
                        if (iRoundToInt2 > 60) {
                            iRoundToInt2 = 60;
                        }
                        TrackingQuadrantHalfNeedleView trackingQuadrantHalfNeedleView = (TrackingQuadrantHalfNeedleView) view;
                        trackingQuadrantHalfNeedleView.getValue().setText(String.valueOf(Math.abs(iRoundToInt2)));
                        trackingQuadrantHalfNeedleView.getSeekArc().setProgress(iRoundToInt2 + 60);
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void notifyUpdate(BaseVehicleDataManager vehicleDataManager, VehicleDataV100Stelvio vehicleData) {
        double d;
        Intrinsics.checkNotNullParameter(vehicleDataManager, "vehicleDataManager");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        Iterator<View> it2 = this.viewList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            View next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            View view = next;
            List<LiveTrackingFragment.QuadrantType> list = this.array;
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
            switch (WhenMappings.$EnumSwitchMapping$1[list.get(((Integer) tag).intValue()).ordinal()]) {
                case 1:
                    if ((view instanceof TrackingQuadrantView ? (TrackingQuadrantView) view : null) == null) {
                        continue;
                    } else {
                        double dSpeedFromMetricToCurrentUnit = vehicleDataManager.speedFromMetricToCurrentUnit(vehicleData.getSpeedometerKmHFiltered());
                        TrackingQuadrantView trackingQuadrantView = (TrackingQuadrantView) view;
                        SeekArc seekArc = trackingQuadrantView.getSeekArc();
                        int i = WhenMappings.$EnumSwitchMapping$2[vehicleDataManager.getSpeedUnit().ordinal()];
                        if (i == 1) {
                            d = dSpeedFromMetricToCurrentUnit;
                        } else {
                            if (i != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            d = ((double) 1.60934f) * dSpeedFromMetricToCurrentUnit;
                        }
                        seekArc.setProgress(((int) d) * 10000);
                        trackingQuadrantView.getValue().setText(String.valueOf(MathKt.roundToInt(dSpeedFromMetricToCurrentUnit)));
                        trackingQuadrantView.getValueUnit().setText(vehicleDataManager.getDistanceUnit().getSymbol());
                    }
                    break;
                case 2:
                    if ((view instanceof TrackingQuadrantView ? (TrackingQuadrantView) view : null) != null) {
                        int iRoundToInt = MathKt.roundToInt(vehicleData.getRpmFiltered());
                        TrackingQuadrantView trackingQuadrantView2 = (TrackingQuadrantView) view;
                        trackingQuadrantView2.getValue().setText(String.valueOf(iRoundToInt));
                        trackingQuadrantView2.getSeekArc().setProgress(iRoundToInt);
                    }
                    break;
                case 3:
                    if ((view instanceof TrackingQuadrantView ? (TrackingQuadrantView) view : null) != null) {
                        double powerFiltered = vehicleData.getPowerFiltered();
                        TrackingQuadrantView trackingQuadrantView3 = (TrackingQuadrantView) view;
                        trackingQuadrantView3.getValue().setText(String.valueOf(MathKt.roundToInt(powerFiltered)));
                        trackingQuadrantView3.getSeekArc().setProgress((int) (powerFiltered * ((double) 10000)));
                    }
                    break;
                case 4:
                    if ((view instanceof TrackingQuadrantBarsView ? (TrackingQuadrantBarsView) view : null) != null) {
                        double dFuelConsumptionFromMetricToCurrentUnit = vehicleDataManager.fuelConsumptionFromMetricToCurrentUnit(vehicleData.getConsumptionKmlFiltered());
                        TrackingQuadrantBarsView trackingQuadrantBarsView = (TrackingQuadrantBarsView) view;
                        trackingQuadrantBarsView.getBars().setup(getFuelConsumptionValues(vehicleDataManager.getFuelConsumptionUnit()), getFuelConsumptionLabels(vehicleDataManager.getFuelConsumptionUnit()));
                        trackingQuadrantBarsView.getBars().setValue((float) dFuelConsumptionFromMetricToCurrentUnit);
                        trackingQuadrantBarsView.getValue().setText(this.consumptionFormatter.format(dFuelConsumptionFromMetricToCurrentUnit));
                        trackingQuadrantBarsView.getValueUnit().setText(vehicleDataManager.getFuelConsumptionUnit().getSymbol());
                    }
                    break;
                case 5:
                    if ((view instanceof TrackingQuadrantView ? (TrackingQuadrantView) view : null) != null) {
                        double accelerationFiltered = vehicleData.getAccelerationFiltered();
                        TrackingQuadrantView trackingQuadrantView4 = (TrackingQuadrantView) view;
                        trackingQuadrantView4.getValue().setText(NumberExtensionKt.format(accelerationFiltered, 1));
                        trackingQuadrantView4.getSeekArc().setProgress((int) ((accelerationFiltered + ((double) 1)) * ((double) 10000)));
                    }
                    break;
                case 6:
                    if ((view instanceof TrackingQuadrantView ? (TrackingQuadrantView) view : null) != null) {
                        double slipFiltered = vehicleData.getSlipFiltered();
                        TrackingQuadrantView trackingQuadrantView5 = (TrackingQuadrantView) view;
                        trackingQuadrantView5.getValue().setText(this.slippingFormatter.format(slipFiltered));
                        trackingQuadrantView5.getSeekArc().setProgress((int) (slipFiltered * ((double) 5) * ((double) 10000)));
                    }
                    break;
                case 7:
                    if ((view instanceof TrackingQuadrantGGView ? (TrackingQuadrantGGView) view : null) != null) {
                        TrackingQuadrantGGView trackingQuadrantGGView = (TrackingQuadrantGGView) view;
                        trackingQuadrantGGView.getValueX().setText(this.ggFormatter.format(Math.abs(vehicleData.getLateralAccelerationFiltered())) + " " + AccelerationUnit.METRIC.getSymbol());
                        trackingQuadrantGGView.getValueY().setText(this.ggFormatter.format(Math.abs(vehicleData.getLongitudinalAccelerationFiltered())) + " " + AccelerationUnit.METRIC.getSymbol());
                        trackingQuadrantGGView.getValueXSign().setVisibility(vehicleData.getLateralAccelerationFiltered() < 0.0d ? 0 : 8);
                        trackingQuadrantGGView.getValueYSign().setVisibility(vehicleData.getLongitudinalAccelerationFiltered() >= 0.0d ? 8 : 0);
                        trackingQuadrantGGView.getQuadrantGG().setValue(((float) vehicleData.getLateralAccelerationFiltered()) * 0.82f, ((float) vehicleData.getLongitudinalAccelerationFiltered()) * 0.82f);
                    }
                    break;
                case 8:
                    if ((view instanceof TrackingQuadrantHalfNeedleView ? (TrackingQuadrantHalfNeedleView) view : null) != null) {
                        int iRoundToInt2 = MathKt.roundToInt(vehicleData.getRollAngleFiltered());
                        if (iRoundToInt2 < -60) {
                            iRoundToInt2 = -60;
                        }
                        if (iRoundToInt2 > 60) {
                            iRoundToInt2 = 60;
                        }
                        TrackingQuadrantHalfNeedleView trackingQuadrantHalfNeedleView = (TrackingQuadrantHalfNeedleView) view;
                        trackingQuadrantHalfNeedleView.getValue().setText(String.valueOf(Math.abs(iRoundToInt2)));
                        trackingQuadrantHalfNeedleView.getSeekArc().setProgress(iRoundToInt2 + 60);
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void notifyUpdate(BaseVehicleDataManager vehicleDataManager, VehicleDataV85Euro5Plus vehicleData) {
        double d;
        Intrinsics.checkNotNullParameter(vehicleDataManager, "vehicleDataManager");
        Intrinsics.checkNotNullParameter(vehicleData, "vehicleData");
        Iterator<View> it2 = this.viewList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            View next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            View view = next;
            List<LiveTrackingFragment.QuadrantType> list = this.array;
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
            switch (WhenMappings.$EnumSwitchMapping$1[list.get(((Integer) tag).intValue()).ordinal()]) {
                case 1:
                    if ((view instanceof TrackingQuadrantView ? (TrackingQuadrantView) view : null) == null) {
                        continue;
                    } else {
                        double dSpeedFromMetricToCurrentUnit = vehicleDataManager.speedFromMetricToCurrentUnit(vehicleData.getSpeedometerKmHFiltered());
                        TrackingQuadrantView trackingQuadrantView = (TrackingQuadrantView) view;
                        SeekArc seekArc = trackingQuadrantView.getSeekArc();
                        int i = WhenMappings.$EnumSwitchMapping$2[vehicleDataManager.getSpeedUnit().ordinal()];
                        if (i == 1) {
                            d = dSpeedFromMetricToCurrentUnit;
                        } else {
                            if (i != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            d = ((double) 1.60934f) * dSpeedFromMetricToCurrentUnit;
                        }
                        seekArc.setProgress(((int) d) * 10000);
                        trackingQuadrantView.getValue().setText(String.valueOf(MathKt.roundToInt(dSpeedFromMetricToCurrentUnit)));
                        trackingQuadrantView.getValueUnit().setText(vehicleDataManager.getDistanceUnit().getSymbol());
                    }
                    break;
                case 2:
                    if ((view instanceof TrackingQuadrantView ? (TrackingQuadrantView) view : null) != null) {
                        int iRoundToInt = MathKt.roundToInt(vehicleData.getRpmFiltered());
                        TrackingQuadrantView trackingQuadrantView2 = (TrackingQuadrantView) view;
                        trackingQuadrantView2.getValue().setText(String.valueOf(iRoundToInt));
                        trackingQuadrantView2.getSeekArc().setProgress(iRoundToInt);
                    }
                    break;
                case 3:
                    if ((view instanceof TrackingQuadrantView ? (TrackingQuadrantView) view : null) != null) {
                        double powerFiltered = vehicleData.getPowerFiltered();
                        TrackingQuadrantView trackingQuadrantView3 = (TrackingQuadrantView) view;
                        trackingQuadrantView3.getValue().setText(String.valueOf(MathKt.roundToInt(powerFiltered)));
                        trackingQuadrantView3.getSeekArc().setProgress((int) (powerFiltered * ((double) 10000)));
                    }
                    break;
                case 4:
                    if ((view instanceof TrackingQuadrantBarsView ? (TrackingQuadrantBarsView) view : null) != null) {
                        double dFuelConsumptionFromMetricToCurrentUnit = vehicleDataManager.fuelConsumptionFromMetricToCurrentUnit(vehicleData.getConsumptionKmlFiltered());
                        TrackingQuadrantBarsView trackingQuadrantBarsView = (TrackingQuadrantBarsView) view;
                        trackingQuadrantBarsView.getBars().setup(getFuelConsumptionValues(vehicleDataManager.getFuelConsumptionUnit()), getFuelConsumptionLabels(vehicleDataManager.getFuelConsumptionUnit()));
                        trackingQuadrantBarsView.getBars().setValue((float) dFuelConsumptionFromMetricToCurrentUnit);
                        trackingQuadrantBarsView.getValue().setText(this.consumptionFormatter.format(dFuelConsumptionFromMetricToCurrentUnit));
                        trackingQuadrantBarsView.getValueUnit().setText(vehicleDataManager.getFuelConsumptionUnit().getSymbol());
                    }
                    break;
                case 5:
                    if ((view instanceof TrackingQuadrantView ? (TrackingQuadrantView) view : null) != null) {
                        double accelerationFiltered = vehicleData.getAccelerationFiltered();
                        TrackingQuadrantView trackingQuadrantView4 = (TrackingQuadrantView) view;
                        trackingQuadrantView4.getValue().setText(NumberExtensionKt.format(accelerationFiltered, 1));
                        trackingQuadrantView4.getSeekArc().setProgress((int) ((accelerationFiltered + ((double) 1)) * ((double) 10000)));
                    }
                    break;
                case 6:
                    if ((view instanceof TrackingQuadrantView ? (TrackingQuadrantView) view : null) != null) {
                        double slipFiltered = vehicleData.getSlipFiltered();
                        TrackingQuadrantView trackingQuadrantView5 = (TrackingQuadrantView) view;
                        trackingQuadrantView5.getValue().setText(this.slippingFormatter.format(slipFiltered));
                        trackingQuadrantView5.getSeekArc().setProgress((int) (slipFiltered * ((double) 5) * ((double) 10000)));
                    }
                    break;
                case 7:
                    if ((view instanceof TrackingQuadrantGGView ? (TrackingQuadrantGGView) view : null) != null) {
                        TrackingQuadrantGGView trackingQuadrantGGView = (TrackingQuadrantGGView) view;
                        trackingQuadrantGGView.getValueX().setText(this.ggFormatter.format(Math.abs(vehicleData.getLateralAccelerationFiltered())) + " " + AccelerationUnit.METRIC.getSymbol());
                        trackingQuadrantGGView.getValueY().setText(this.ggFormatter.format(Math.abs(vehicleData.getLongitudinalAccelerationFiltered())) + " " + AccelerationUnit.METRIC.getSymbol());
                        trackingQuadrantGGView.getValueXSign().setVisibility(vehicleData.getLateralAccelerationFiltered() < 0.0d ? 0 : 8);
                        trackingQuadrantGGView.getValueYSign().setVisibility(vehicleData.getLongitudinalAccelerationFiltered() >= 0.0d ? 8 : 0);
                        trackingQuadrantGGView.getQuadrantGG().setValue(((float) vehicleData.getLateralAccelerationFiltered()) * 0.82f, ((float) vehicleData.getLongitudinalAccelerationFiltered()) * 0.82f);
                    }
                    break;
                case 8:
                    if ((view instanceof TrackingQuadrantHalfNeedleView ? (TrackingQuadrantHalfNeedleView) view : null) != null) {
                        int iRoundToInt2 = MathKt.roundToInt(vehicleData.getRollAngleFiltered());
                        Timber.INSTANCE.d("[LA] " + iRoundToInt2 + " RAW: " + vehicleData.getRollAngleFiltered(), new Object[0]);
                        if (iRoundToInt2 < -60) {
                            iRoundToInt2 = -60;
                        }
                        if (iRoundToInt2 > 60) {
                            iRoundToInt2 = 60;
                        }
                        TrackingQuadrantHalfNeedleView trackingQuadrantHalfNeedleView = (TrackingQuadrantHalfNeedleView) view;
                        trackingQuadrantHalfNeedleView.getValue().setText(String.valueOf(Math.abs(iRoundToInt2)));
                        trackingQuadrantHalfNeedleView.getSeekArc().setProgress(iRoundToInt2 + 60);
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }
}
