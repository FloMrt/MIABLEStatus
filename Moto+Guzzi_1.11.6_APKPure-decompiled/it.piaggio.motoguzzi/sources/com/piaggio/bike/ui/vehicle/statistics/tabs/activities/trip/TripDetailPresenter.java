package com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip;

import android.util.Log;
import androidx.core.internal.view.SupportMenu;
import androidx.fragment.app.FragmentActivity;
import com.appdoit.utils.date.XRDateUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.github.mikephil.charting.data.Entry;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.backupdata.backuper.TripsBackuper;
import com.piaggio.bike.data.vehicle.AccelerationUnit;
import com.piaggio.bike.data.vehicle.BaseVehicleDataManager;
import com.piaggio.bike.data.vehicle.CurrentUnit;
import com.piaggio.bike.data.vehicle.PercentageUnit;
import com.piaggio.bike.data.vehicle.PowerUnit;
import com.piaggio.bike.data.vehicle.RPMUnit;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.data.vehicle.trip.TripCoordinate;
import com.piaggio.bike.data.vehicle.trip.TripData;
import com.piaggio.bike.data.vehicle.trip.TripLiveSampling;
import com.piaggio.bike.data.vehicle.trip.TripPoint;
import com.piaggio.bike.database.entities.Activity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.olingo.odata2.core.batch.v2.BatchLineReader;
import org.apache.olingo.odata2.core.ep.util.FormatXml;

/* JADX INFO: compiled from: TripDetailPresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020\"J\u0006\u0010$\u001a\u00020\"J&\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001aJ\u0018\u0010+\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\fH\u0002J\"\u0010.\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u000e2\u0006\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102H\u0002J\u0018\u00103\u001a\u00020\"2\u000e\u00104\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010\u0016H\u0002J\u0018\u00106\u001a\u00020\"2\b\u00107\u001a\u0004\u0018\u0001082\u0006\u0010,\u001a\u00020\u000eJ\u0018\u00109\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u000eH\u0002J\u0010\u0010;\u001a\u00020\"2\u0006\u0010<\u001a\u00020=H\u0002J\u0006\u0010>\u001a\u00020\"J\u0017\u0010?\u001a\u00020\u001a2\b\u0010@\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0002\u0010AJ\u0017\u0010B\u001a\u00020\u001a2\b\u0010C\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0002\u0010AR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016X\u0082.¢\u0006\u0002\n\u0000RB\u0010\u0017\u001a6\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u00190\u0018j\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u0019`\u001bX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripDetailPresenter;", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/BaseTripDetailPresenter;", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripDetailFragment;", "activity", "Lcom/piaggio/bike/database/entities/Activity;", "<init>", "(Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripDetailFragment;Lcom/piaggio/bike/database/entities/Activity;)V", "TAG", "", "kotlin.jvm.PlatformType", TripsBackuper.KEY_TRIP_DATA, "Lcom/piaggio/bike/data/vehicle/trip/TripData;", "currentChartType", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripDetailFragment$ChartType;", "getCurrentChartType", "()Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripDetailFragment$ChartType;", "setCurrentChartType", "(Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripDetailFragment$ChartType;)V", "lastDataEntryTimestampSelected", "", "chartTypeList", "", "zoomLevels", "Ljava/util/HashMap;", "Lkotlin/Pair;", "", "Lkotlin/collections/HashMap;", "chartTypeListV85", "chartTypeListV7", "chartTypeListAprilia", "chartTypeListV85Euro5Plus", "chartTypeListV85Euro5PlusNoLean", "start", "", "stop", "onMapReady", "selectGraphAt", "position", "", "prevPosition", "zoomX", "zoomY", "drawChart", "chartType", "tripDetail", "calculateValueForGraph", "data", "Lcom/piaggio/bike/data/vehicle/trip/TripLiveSampling;", "coordinate", "Lcom/piaggio/bike/data/vehicle/trip/TripCoordinate;", "drawTripOnMap", "list", "Lcom/piaggio/bike/data/vehicle/trip/TripPoint;", "onDataEntrySelected", FormatXml.ATOM_ENTRY, "Lcom/github/mikephil/charting/data/Entry;", "truncateYValue", "yValue", "moveMarkerOnMap", "coord", "Lcom/google/android/gms/maps/model/LatLng;", "onDeleteTrip", "getMaxYChartValue", "maxValue", "(Ljava/lang/Float;)F", "getMinYChartValue", "minValue", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TripDetailPresenter extends BaseTripDetailPresenter {
    private final String TAG;
    private final Activity activity;
    private List<? extends TripDetailFragment.ChartType> chartTypeList;
    private final List<TripDetailFragment.ChartType> chartTypeListAprilia;
    private final List<TripDetailFragment.ChartType> chartTypeListV7;
    private final List<TripDetailFragment.ChartType> chartTypeListV85;
    private final List<TripDetailFragment.ChartType> chartTypeListV85Euro5Plus;
    private final List<TripDetailFragment.ChartType> chartTypeListV85Euro5PlusNoLean;
    public TripDetailFragment.ChartType currentChartType;
    private double lastDataEntryTimestampSelected;
    private TripData tripData;
    private final TripDetailFragment view;
    private HashMap<TripDetailFragment.ChartType, Pair<Float, Float>> zoomLevels;

    /* JADX INFO: compiled from: TripDetailPresenter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TripDetailFragment.ChartType.values().length];
            try {
                iArr[TripDetailFragment.ChartType.DISTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TripDetailFragment.ChartType.SPEED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TripDetailFragment.ChartType.RPM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TripDetailFragment.ChartType.INSTANT_FUEL_CONS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TripDetailFragment.ChartType.INSTANT_ENERGY_CONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TripDetailFragment.ChartType.AVG_FUEL_CONS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TripDetailFragment.ChartType.AVG_ENERGY_CONS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[TripDetailFragment.ChartType.ALTITUDE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[TripDetailFragment.ChartType.GAS_OPENING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[TripDetailFragment.ChartType.ACCELERATION.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[TripDetailFragment.ChartType.CURRENT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[TripDetailFragment.ChartType.TRACTION_STATUS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[TripDetailFragment.ChartType.GEAR.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[TripDetailFragment.ChartType.ENGINE_TEMP.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[TripDetailFragment.ChartType.WHEEL_SLIP.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[TripDetailFragment.ChartType.BRAKE_LEVEL.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[TripDetailFragment.ChartType.MODE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[TripDetailFragment.ChartType.POWER.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[TripDetailFragment.ChartType.BRAKE_PRESSURE_FRONT.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[TripDetailFragment.ChartType.AIR_TEMP.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[TripDetailFragment.ChartType.ROLL.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[TripDetailFragment.ChartType.TRACTION_LEVEL.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[TripDetailFragment.ChartType.SOC.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[TripDetailFragment.ChartType.GG.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[TripDetailFragment.ChartType.ENERGY.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[TripDetailFragment.ChartType.RECOVERED_ENERGY.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final void stop() {
    }

    public TripDetailPresenter(TripDetailFragment view, Activity activity) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.view = view;
        this.activity = activity;
        this.TAG = "TripDetailPresenter";
        this.lastDataEntryTimestampSelected = -1.0d;
        this.chartTypeListV85 = CollectionsKt.arrayListOf(TripDetailFragment.ChartType.DISTANCE, TripDetailFragment.ChartType.SPEED, TripDetailFragment.ChartType.RPM, TripDetailFragment.ChartType.INSTANT_FUEL_CONS, TripDetailFragment.ChartType.AVG_FUEL_CONS, TripDetailFragment.ChartType.GAS_OPENING, TripDetailFragment.ChartType.ACCELERATION, TripDetailFragment.ChartType.TRACTION_STATUS, TripDetailFragment.ChartType.POWER, TripDetailFragment.ChartType.GEAR, TripDetailFragment.ChartType.WHEEL_SLIP);
        this.chartTypeListV7 = CollectionsKt.arrayListOf(TripDetailFragment.ChartType.DISTANCE, TripDetailFragment.ChartType.SPEED, TripDetailFragment.ChartType.RPM, TripDetailFragment.ChartType.INSTANT_FUEL_CONS, TripDetailFragment.ChartType.AVG_FUEL_CONS, TripDetailFragment.ChartType.GAS_OPENING, TripDetailFragment.ChartType.ACCELERATION, TripDetailFragment.ChartType.TRACTION_STATUS, TripDetailFragment.ChartType.POWER, TripDetailFragment.ChartType.GEAR);
        this.chartTypeListAprilia = CollectionsKt.arrayListOf(TripDetailFragment.ChartType.DISTANCE, TripDetailFragment.ChartType.SPEED, TripDetailFragment.ChartType.RPM, TripDetailFragment.ChartType.INSTANT_FUEL_CONS, TripDetailFragment.ChartType.AVG_FUEL_CONS, TripDetailFragment.ChartType.GAS_OPENING, TripDetailFragment.ChartType.ACCELERATION, TripDetailFragment.ChartType.TRACTION_STATUS, TripDetailFragment.ChartType.POWER, TripDetailFragment.ChartType.GEAR, TripDetailFragment.ChartType.TRACTION_LEVEL, TripDetailFragment.ChartType.WHEEL_SLIP, TripDetailFragment.ChartType.BRAKE_PRESSURE_FRONT, TripDetailFragment.ChartType.ROLL, TripDetailFragment.ChartType.ENGINE_TEMP, TripDetailFragment.ChartType.AIR_TEMP, TripDetailFragment.ChartType.GG);
        this.chartTypeListV85Euro5Plus = CollectionsKt.arrayListOf(TripDetailFragment.ChartType.DISTANCE, TripDetailFragment.ChartType.SPEED, TripDetailFragment.ChartType.RPM, TripDetailFragment.ChartType.INSTANT_FUEL_CONS, TripDetailFragment.ChartType.AVG_FUEL_CONS, TripDetailFragment.ChartType.GAS_OPENING, TripDetailFragment.ChartType.ACCELERATION, TripDetailFragment.ChartType.TRACTION_STATUS, TripDetailFragment.ChartType.POWER, TripDetailFragment.ChartType.GEAR, TripDetailFragment.ChartType.TRACTION_LEVEL, TripDetailFragment.ChartType.WHEEL_SLIP, TripDetailFragment.ChartType.ROLL, TripDetailFragment.ChartType.ENGINE_TEMP, TripDetailFragment.ChartType.GG);
        this.chartTypeListV85Euro5PlusNoLean = CollectionsKt.arrayListOf(TripDetailFragment.ChartType.DISTANCE, TripDetailFragment.ChartType.SPEED, TripDetailFragment.ChartType.RPM, TripDetailFragment.ChartType.INSTANT_FUEL_CONS, TripDetailFragment.ChartType.AVG_FUEL_CONS, TripDetailFragment.ChartType.GAS_OPENING, TripDetailFragment.ChartType.ACCELERATION, TripDetailFragment.ChartType.TRACTION_STATUS, TripDetailFragment.ChartType.POWER, TripDetailFragment.ChartType.GEAR, TripDetailFragment.ChartType.TRACTION_LEVEL, TripDetailFragment.ChartType.WHEEL_SLIP, TripDetailFragment.ChartType.ENGINE_TEMP, TripDetailFragment.ChartType.GG);
    }

    public final TripDetailFragment.ChartType getCurrentChartType() {
        TripDetailFragment.ChartType chartType = this.currentChartType;
        if (chartType != null) {
            return chartType;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentChartType");
        return null;
    }

    public final void setCurrentChartType(TripDetailFragment.ChartType chartType) {
        Intrinsics.checkNotNullParameter(chartType, "<set-?>");
        this.currentChartType = chartType;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:56:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00da  */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003b, code lost:
    
        if (r0.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V9_EURO4) == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        if (r0.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_MG_V100) == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        if (r0.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_STONE) == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (r0.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_EURO4) == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
    
        if (r0.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_MG_V100_STELVIO) == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        r0 = r4.chartTypeListAprilia;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0081, code lost:
    
        if (r0.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_SPECIAL) == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
    
        if (r0.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V7_STONE_E5) == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008e, code lost:
    
        r0 = r4.chartTypeListV7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0030, code lost:
    
        if (r0.equals(com.piaggio.bike.data.vehicle.VehicleModel.ID_V9_EURO5) == false) goto L60;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void start() {
        TripData tripData;
        List<TripDetailFragment.ChartType> list;
        Collection<TripPoint> collectionValues;
        TripData tripDataLoadTripDetail = DataManager.INSTANCE.getVehicleDataManager().loadTripDetail(this.activity);
        this.tripData = tripDataLoadTripDetail;
        TripData tripData2 = null;
        List<TripDetailFragment.ChartType> list2 = null;
        if (tripDataLoadTripDetail == null) {
            Intrinsics.throwUninitializedPropertyAccessException(TripsBackuper.KEY_TRIP_DATA);
            tripDataLoadTripDetail = null;
        }
        String modelId = tripDataLoadTripDetail.getVehicleModel().getModelId();
        switch (modelId.hashCode()) {
            case -2009301808:
                if (modelId.equals(VehicleModel.ID_MG_V85_2023)) {
                    TripData tripData3 = this.tripData;
                    if (tripData3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(TripsBackuper.KEY_TRIP_DATA);
                        tripData3 = null;
                    }
                    Map<Double, TripPoint> tripPoints = tripData3.getTripPoints();
                    list = TripDataHelpersKt.shouldHideLean((tripPoints == null || (collectionValues = tripPoints.values()) == null) ? null : CollectionsKt.toList(collectionValues)) ? this.chartTypeListV85Euro5PlusNoLean : this.chartTypeListV85Euro5Plus;
                    this.chartTypeList = list;
                    if (list == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("chartTypeList");
                    } else {
                        list2 = list;
                    }
                    initZoomLevels(list2);
                    return;
                }
                tripData = this.tripData;
                if (tripData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(TripsBackuper.KEY_TRIP_DATA);
                } else {
                    tripData2 = tripData;
                }
                throw new IllegalStateException("Unhandled vehicle id " + tripData2.getVehicleModel().getModelId());
            case -2001189240:
                break;
            case -1989745413:
                break;
            case -1076321842:
                if (modelId.equals(VehicleModel.ID_MG_V85)) {
                    list = this.chartTypeListV85;
                    this.chartTypeList = list;
                    if (list == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("chartTypeList");
                    } else {
                        list2 = list;
                    }
                    initZoomLevels(list2);
                    return;
                }
                tripData = this.tripData;
                if (tripData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(TripsBackuper.KEY_TRIP_DATA);
                } else {
                    tripData2 = tripData;
                }
                throw new IllegalStateException("Unhandled vehicle id " + tripData2.getVehicleModel().getModelId());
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
            default:
                tripData = this.tripData;
                if (tripData == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(TripsBackuper.KEY_TRIP_DATA);
                } else {
                    tripData2 = tripData;
                }
                throw new IllegalStateException("Unhandled vehicle id " + tripData2.getVehicleModel().getModelId());
        }
    }

    public final void onMapReady() {
        Collection<TripPoint> collectionValues;
        String str = this.TAG;
        TripData tripData = this.tripData;
        List<? extends TripDetailFragment.ChartType> list = null;
        if (tripData == null) {
            Intrinsics.throwUninitializedPropertyAccessException(TripsBackuper.KEY_TRIP_DATA);
            tripData = null;
        }
        Log.d(str, "tripDetail: vehicleModel: " + tripData.getVehicleModel().getModelId());
        TripData tripData2 = this.tripData;
        if (tripData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(TripsBackuper.KEY_TRIP_DATA);
            tripData2 = null;
        }
        Map<Double, TripPoint> tripPoints = tripData2.getTripPoints();
        drawTripOnMap((tripPoints == null || (collectionValues = tripPoints.values()) == null) ? null : CollectionsKt.toList(collectionValues));
        TripDetailFragment tripDetailFragment = this.view;
        List<? extends TripDetailFragment.ChartType> list2 = this.chartTypeList;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartTypeList");
        } else {
            list = list2;
        }
        tripDetailFragment.onChartListReady(list);
        selectGraphAt(0, 0, 1.0f, 1.0f);
        this.view.onDataLoaded();
    }

    public final void selectGraphAt(int position, int prevPosition, float zoomX, float zoomY) {
        List<? extends TripDetailFragment.ChartType> list = this.chartTypeList;
        TripData tripData = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chartTypeList");
            list = null;
        }
        TripDetailFragment.ChartType chartType = (TripDetailFragment.ChartType) CollectionsKt.getOrNull(list, position);
        if (chartType != null) {
            List<? extends TripDetailFragment.ChartType> list2 = this.chartTypeList;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chartTypeList");
                list2 = null;
            }
            List<? extends TripDetailFragment.ChartType> list3 = this.chartTypeList;
            if (list3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chartTypeList");
                list3 = null;
            }
            saveZoomLevels(list2, list3.get(prevPosition), zoomX, zoomY);
            TripData tripData2 = this.tripData;
            if (tripData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(TripsBackuper.KEY_TRIP_DATA);
            } else {
                tripData = tripData2;
            }
            drawChart(chartType, tripData);
            setCurrentChartType(chartType);
        }
    }

    private final void drawChart(TripDetailFragment.ChartType chartType, TripData tripDetail) {
        Object next;
        Object next2;
        Object obj;
        Object next3;
        Object next4;
        Object obj2;
        Log.d(this.TAG, "drawChart: " + chartType);
        if (chartType != TripDetailFragment.ChartType.GG) {
            double startingTimestamp = tripDetail.getStartingTimestamp();
            ArrayList arrayList = new ArrayList();
            Map<Double, TripPoint> tripPoints = tripDetail.getTripPoints();
            if (tripPoints != null) {
                for (Map.Entry<Double, TripPoint> entry : tripPoints.entrySet()) {
                    double dDoubleValue = entry.getKey().doubleValue();
                    TripPoint value = entry.getValue();
                    Entry entry2 = new Entry((float) ((dDoubleValue - startingTimestamp) / ((double) 1000)), calculateValueForGraph(chartType, value.getTripData(), value.getCoord()));
                    entry2.setData(Double.valueOf(dDoubleValue));
                    arrayList.add(entry2);
                }
            }
            ArrayList arrayList2 = arrayList;
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    float y = ((Entry) next).getY();
                    do {
                        Object next5 = it2.next();
                        float y2 = ((Entry) next5).getY();
                        if (Float.compare(y, y2) > 0) {
                            next = next5;
                            y = y2;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next = null;
            }
            Entry entry3 = (Entry) next;
            Iterator it3 = arrayList2.iterator();
            if (it3.hasNext()) {
                next2 = it3.next();
                if (it3.hasNext()) {
                    float y3 = ((Entry) next2).getY();
                    do {
                        Object next6 = it3.next();
                        float y4 = ((Entry) next6).getY();
                        if (Float.compare(y3, y4) < 0) {
                            next2 = next6;
                            y3 = y4;
                        }
                    } while (it3.hasNext());
                }
            } else {
                next2 = null;
            }
            Entry entry4 = (Entry) next2;
            this.view.setupChart$app_motoguzziRelease(chartType, getYUnitLegend(chartType), arrayList, getMinYChartValue(entry3 != null ? Float.valueOf(entry3.getY()) : null), getMaxYChartValue(entry4 != null ? Float.valueOf(entry4.getY()) : null));
            TripDetailFragment tripDetailFragment = this.view;
            String string = tripDetailFragment.getString(R.string.trip_detail_current_x_label);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = this.view.getString(R.string.trip_detail_current_y_label);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            tripDetailFragment.updateXAndYLabels(string, string2);
            double d = this.lastDataEntryTimestampSelected;
            if (d <= -1.0d) {
                this.view.updateXAndYValues(BatchLineReader.DOUBLE_DASH, BatchLineReader.DOUBLE_DASH);
                return;
            }
            Log.d(this.TAG, "lastDataEntryTimestampSelected: " + d);
            for (Object obj3 : arrayList2) {
                if (Intrinsics.areEqual(((Entry) obj3).getData(), Double.valueOf(this.lastDataEntryTimestampSelected))) {
                    obj = obj3;
                    onDataEntrySelected((Entry) obj, chartType);
                    return;
                }
            }
            obj = null;
            onDataEntrySelected((Entry) obj, chartType);
            return;
        }
        TripDetailFragment tripDetailFragment2 = this.view;
        String string3 = tripDetailFragment2.getString(R.string.trip_detail_current_x_label);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = this.view.getString(R.string.trip_detail_current_y_label);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        tripDetailFragment2.updateXAndYLabels(string3, string4);
        ArrayList arrayList3 = new ArrayList();
        double startingTimestamp2 = tripDetail.getStartingTimestamp();
        Map<Double, TripPoint> tripPoints2 = tripDetail.getTripPoints();
        if (tripPoints2 != null) {
            for (Map.Entry<Double, TripPoint> entry5 : tripPoints2.entrySet()) {
                double dDoubleValue2 = entry5.getKey().doubleValue();
                TripPoint value2 = entry5.getValue();
                float f = (float) ((dDoubleValue2 - startingTimestamp2) / ((double) 1000));
                GGChartEntry gGChartEntry = new GGChartEntry(f, calculateValueForGraph(chartType, value2.getTripData(), value2.getCoord()), f);
                gGChartEntry.setData(Double.valueOf(dDoubleValue2));
                arrayList3.add(gGChartEntry);
            }
        }
        ArrayList arrayList4 = arrayList3;
        List<? extends Entry> listSortedWith = CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripDetailPresenter$drawChart$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Float.valueOf(((Entry) t).getX()), Float.valueOf(((Entry) t2).getX()));
            }
        });
        List<? extends Entry> list = listSortedWith;
        Iterator it4 = list.iterator();
        if (it4.hasNext()) {
            next3 = it4.next();
            if (it4.hasNext()) {
                float y5 = ((Entry) next3).getY();
                do {
                    Object next7 = it4.next();
                    float y6 = ((Entry) next7).getY();
                    if (Float.compare(y5, y6) > 0) {
                        next3 = next7;
                        y5 = y6;
                    }
                } while (it4.hasNext());
            }
        } else {
            next3 = null;
        }
        Entry entry6 = (Entry) next3;
        Iterator it5 = list.iterator();
        if (it5.hasNext()) {
            next4 = it5.next();
            if (it5.hasNext()) {
                float y7 = ((Entry) next4).getY();
                do {
                    Object next8 = it5.next();
                    float y8 = ((Entry) next8).getY();
                    if (Float.compare(y7, y8) < 0) {
                        next4 = next8;
                        y7 = y8;
                    }
                } while (it5.hasNext());
            }
        } else {
            next4 = null;
        }
        Entry entry7 = (Entry) next4;
        this.view.setupScatteredChart$app_motoguzziRelease(chartType, getYUnitLegend(chartType), listSortedWith, getMinYChartValue(entry6 != null ? Float.valueOf(entry6.getY()) : null), getMaxYChartValue(entry7 != null ? Float.valueOf(entry7.getY()) : null));
        double d2 = this.lastDataEntryTimestampSelected;
        if (d2 <= -1.0d) {
            this.view.updateXAndYValues(BatchLineReader.DOUBLE_DASH, BatchLineReader.DOUBLE_DASH);
            return;
        }
        Log.d(this.TAG, "lastDataEntryTimestampSelected GG: " + d2);
        for (Object obj4 : arrayList4) {
            if (Intrinsics.areEqual(((Entry) obj4).getData(), Double.valueOf(this.lastDataEntryTimestampSelected))) {
                obj2 = obj4;
                onDataEntrySelected((Entry) obj2, chartType);
            }
        }
        obj2 = null;
        onDataEntrySelected((Entry) obj2, chartType);
    }

    private final float calculateValueForGraph(TripDetailFragment.ChartType chartType, TripLiveSampling data, TripCoordinate coordinate) {
        double dDistanceFromMetricToCurrentUnit;
        BaseVehicleDataManager vehicleDataManager = DataManager.INSTANCE.getVehicleDataManager();
        switch (WhenMappings.$EnumSwitchMapping$0[chartType.ordinal()]) {
            case 1:
                dDistanceFromMetricToCurrentUnit = vehicleDataManager.distanceFromMetricToCurrentUnit(data.getDistance());
                break;
            case 2:
                dDistanceFromMetricToCurrentUnit = vehicleDataManager.speedFromMetricToCurrentUnit(data.getSpeed());
                break;
            case 3:
                dDistanceFromMetricToCurrentUnit = data.getRpm();
                break;
            case 4:
                dDistanceFromMetricToCurrentUnit = vehicleDataManager.fuelConsumptionFromMetricToCurrentUnit(data.getConsumption());
                break;
            case 5:
                dDistanceFromMetricToCurrentUnit = vehicleDataManager.energyConsumptionFromMetricToCurrentUnit(data.getConsumption());
                break;
            case 6:
                dDistanceFromMetricToCurrentUnit = vehicleDataManager.fuelConsumptionFromMetricToCurrentUnit(data.getAvgConsumption());
                break;
            case 7:
                dDistanceFromMetricToCurrentUnit = vehicleDataManager.energyConsumptionFromMetricToCurrentUnit(data.getAvgConsumption());
                break;
            case 8:
                dDistanceFromMetricToCurrentUnit = vehicleDataManager.distanceFromMetricToCurrentUnit(coordinate != null ? coordinate.getAltitude() : 0.0d);
                break;
            case 9:
                dDistanceFromMetricToCurrentUnit = data.getGas();
                break;
            case 10:
                dDistanceFromMetricToCurrentUnit = data.getAcceleration();
                break;
            case 11:
                dDistanceFromMetricToCurrentUnit = data.getBatteryCurrent();
                break;
            case 12:
                dDistanceFromMetricToCurrentUnit = data.getTraction();
                break;
            case 13:
                dDistanceFromMetricToCurrentUnit = data.getGear();
                break;
            case 14:
                dDistanceFromMetricToCurrentUnit = vehicleDataManager.temperatureFromCelsiusToCurrentUnit(data.getEngineTemp());
                break;
            case 15:
                dDistanceFromMetricToCurrentUnit = data.getWheelSlip();
                break;
            case 16:
                dDistanceFromMetricToCurrentUnit = data.getBrakeLevel();
                break;
            case 17:
                dDistanceFromMetricToCurrentUnit = data.getMode();
                break;
            case 18:
                dDistanceFromMetricToCurrentUnit = data.getPower();
                break;
            case 19:
                dDistanceFromMetricToCurrentUnit = data.getBrakePressureFront();
                break;
            case 20:
                dDistanceFromMetricToCurrentUnit = data.getExternalTemp();
                break;
            case 21:
                dDistanceFromMetricToCurrentUnit = data.getRoll();
                break;
            case 22:
                dDistanceFromMetricToCurrentUnit = data.getTractionLevel();
                break;
            default:
                return 0.0f;
        }
        return (float) dDistanceFromMetricToCurrentUnit;
    }

    private final void drawTripOnMap(List<TripPoint> list) {
        if (list == null) {
            return;
        }
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        PolylineOptions polylineOptionsGeodesic = new PolylineOptions().width(20.0f).color(SupportMenu.CATEGORY_MASK).geodesic(true);
        Intrinsics.checkNotNullExpressionValue(polylineOptionsGeodesic, "geodesic(...)");
        for (TripPoint tripPoint : list) {
            LatLng latLng = new LatLng(tripPoint.getCoord().getLatitude(), tripPoint.getCoord().getLongitude());
            builder.include(latLng);
            polylineOptionsGeodesic.add(latLng);
        }
        TripDetailFragment tripDetailFragment = this.view;
        LatLngBounds latLngBoundsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(latLngBoundsBuild, "build(...)");
        tripDetailFragment.drawMapPolyline(polylineOptionsGeodesic, latLngBoundsBuild);
    }

    public final void onDataEntrySelected(Entry entry, TripDetailFragment.ChartType chartType) {
        TripPoint tripPoint;
        Intrinsics.checkNotNullParameter(chartType, "chartType");
        if (entry == null) {
            return;
        }
        Object data = entry.getData();
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Double");
        this.lastDataEntryTimestampSelected = ((Double) data).doubleValue();
        Log.d(this.TAG, "entry x: " + entry.getX() + ",  entry y: " + entry.getY());
        TripData tripData = this.tripData;
        TripCoordinate coord = null;
        if (tripData == null) {
            Intrinsics.throwUninitializedPropertyAccessException(TripsBackuper.KEY_TRIP_DATA);
            tripData = null;
        }
        Map<Double, TripPoint> tripPoints = tripData.getTripPoints();
        if (tripPoints != null && (tripPoint = tripPoints.get(Double.valueOf(this.lastDataEntryTimestampSelected))) != null) {
            coord = tripPoint.getCoord();
        }
        if (coord != null) {
            moveMarkerOnMap(new LatLng(coord.getLatitude(), coord.getLongitude()));
        }
        if (chartType == TripDetailFragment.ChartType.GG) {
            if (entry instanceof GGChartEntry) {
                GGChartEntry gGChartEntry = (GGChartEntry) entry;
                this.view.updateXAndYValues(XRDateUtils.INSTANCE.convertSecondsToHHMMSS((long) gGChartEntry.getTime()), truncateYValue(gGChartEntry.getX(), chartType) + ", " + truncateYValue(gGChartEntry.getY(), chartType));
                return;
            }
            return;
        }
        this.view.updateXAndYValues(XRDateUtils.INSTANCE.convertSecondsToHHMMSS((long) entry.getX()), truncateYValue(entry.getY(), chartType));
    }

    private final String truncateYValue(float yValue, TripDetailFragment.ChartType chartType) {
        BaseVehicleDataManager vehicleDataManager = DataManager.INSTANCE.getVehicleDataManager();
        switch (WhenMappings.$EnumSwitchMapping$0[chartType.ordinal()]) {
            case 1:
                return getDigits3Format().format(Float.valueOf(yValue)) + " " + vehicleDataManager.getDistanceUnit().getSymbol();
            case 2:
                return getDigits0Format().format(Float.valueOf(yValue)) + " " + vehicleDataManager.getSpeedUnit().getSymbol();
            case 3:
                return getDigits0Format().format(Float.valueOf(yValue)) + " " + RPMUnit.METRIC.getSymbol();
            case 4:
                return getDigits1Format().format(Float.valueOf(yValue)) + " " + vehicleDataManager.getFuelConsumptionUnit().getSymbol();
            case 5:
                String str = getDigits0Format().format(Float.valueOf(yValue));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            case 6:
                return getDigits1Format().format(Float.valueOf(yValue)) + " " + vehicleDataManager.getFuelConsumptionUnit().getSymbol();
            case 7:
                return getDigits0Format().format(Float.valueOf(yValue)) + " " + PowerUnit.METRIC.getSymbol();
            case 8:
                return getDigits0Format().format(Float.valueOf(yValue)) + " " + vehicleDataManager.getAltitudeUnit().getSymbol();
            case 9:
                return getDigits0Format().format(Float.valueOf(yValue)) + " " + PercentageUnit.METRIC.getSymbol();
            case 10:
                return yValue + " " + AccelerationUnit.METRIC.getSymbol();
            case 11:
                return getDigits1Format().format(Float.valueOf(yValue)) + " " + CurrentUnit.METRIC.getSymbol();
            case 12:
                String str2 = getDigits0Format().format(Float.valueOf(yValue));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                return str2;
            case 13:
                String str3 = getDigits0Format().format(Float.valueOf(yValue));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                return str3;
            case 14:
                String str4 = getDigits0Format().format(Float.valueOf(yValue));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                return str4;
            case 15:
                return getDigits0Format().format(Float.valueOf(yValue)) + " " + PercentageUnit.METRIC.getSymbol();
            case 16:
                String str5 = getDigits0Format().format(Float.valueOf(yValue));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                return str5;
            case 17:
                String str6 = getDigits0Format().format(Float.valueOf(yValue));
                Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                return str6;
            case 18:
                return getDigits0Format().format(Float.valueOf(yValue)) + " " + PowerUnit.METRIC.getSymbol();
            case 19:
                String str7 = getDigits0Format().format(Float.valueOf(yValue));
                Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                return str7;
            case 20:
                String str8 = getDigits0Format().format(Float.valueOf(yValue));
                Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                return str8;
            case 21:
                String str9 = getDigits0Format().format(Float.valueOf(yValue));
                Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                return str9;
            case 22:
                String str10 = getDigits0Format().format(Float.valueOf(yValue));
                Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                return str10;
            case 23:
                String str11 = getDigits0Format().format(Float.valueOf(yValue));
                Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
                return str11;
            case 24:
                return getDigits2Format().format(Float.valueOf(yValue)) + " " + AccelerationUnit.METRIC.getSymbol();
            case 25:
                String str12 = getDigits0Format().format(Float.valueOf(yValue));
                Intrinsics.checkNotNullExpressionValue(str12, "format(...)");
                return str12;
            case 26:
                String str13 = getDigits0Format().format(Float.valueOf(yValue));
                Intrinsics.checkNotNullExpressionValue(str13, "format(...)");
                return str13;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final void moveMarkerOnMap(LatLng coord) {
        TripDetailFragment tripDetailFragment = this.view;
        MarkerOptions markerOptionsPosition = new MarkerOptions().position(coord);
        Intrinsics.checkNotNullExpressionValue(markerOptionsPosition, "position(...)");
        tripDetailFragment.moveMapMarker(markerOptionsPosition);
    }

    public final void onDeleteTrip() {
        DataManager.INSTANCE.getVehicleDataManager().deleteTripDetail(this.activity);
        FragmentActivity activity = this.view.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final float getMaxYChartValue(Float maxValue) {
        if (maxValue == null) {
            return 0.0f;
        }
        maxValue.floatValue();
        if (maxValue.floatValue() < 1.2d) {
            return 1.5f;
        }
        if (maxValue.floatValue() >= 1.2d && maxValue.floatValue() < 6.0f) {
            return 6.0f;
        }
        if (maxValue.floatValue() >= 6.0f && maxValue.floatValue() < 10.0f) {
            return 15.0f;
        }
        if (maxValue.floatValue() >= 10.0f && maxValue.floatValue() < 30.0f) {
            return 35.0f;
        }
        if (maxValue.floatValue() >= 30.0f && maxValue.floatValue() < 50.0f) {
            return 55.0f;
        }
        if (maxValue.floatValue() >= 50.0f && maxValue.floatValue() < 90.0f) {
            return 95.0f;
        }
        if (maxValue.floatValue() >= 90.0f && maxValue.floatValue() < 120.0f) {
            return 125.0f;
        }
        if (maxValue.floatValue() >= 120.0f && maxValue.floatValue() < 150.0f) {
            return 155.0f;
        }
        if (maxValue.floatValue() >= 150.0f && maxValue.floatValue() < 180.0f) {
            return 185.0f;
        }
        if (maxValue.floatValue() >= 180.0f && maxValue.floatValue() < 210.0f) {
            return 215.0f;
        }
        if (maxValue.floatValue() >= 210.0f) {
            return (((int) (maxValue.floatValue() / 50)) * 50) + 55;
        }
        return 100.0f;
    }

    private final float getMinYChartValue(Float minValue) {
        if (minValue != null) {
            minValue.floatValue();
            if (minValue.floatValue() <= -1.2d) {
                return minValue.floatValue();
            }
            if (minValue.floatValue() > -1.2d && minValue.floatValue() < 0.0f) {
                return -1.5f;
            }
            minValue.floatValue();
        }
        return 0.0f;
    }
}
