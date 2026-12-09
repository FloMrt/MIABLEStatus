package com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip;

import android.util.Log;
import androidx.core.internal.view.SupportMenu;
import com.appdoit.utils.date.XRDateUtils;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragmentPresenter;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.BaseVehicleDataManager;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.data.vehicle.trip.TripCoordinate;
import com.piaggio.bike.data.vehicle.trip.TripData;
import com.piaggio.bike.data.vehicle.trip.TripPoint;
import com.piaggio.bike.database.entities.Activity;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: TripPresenter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0014J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripPresenter;", "Lcom/piaggio/bike/base/BaseFragmentPresenter;", ViewHierarchyConstants.VIEW_KEY, "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripFragment;", "activity", "Lcom/piaggio/bike/database/entities/Activity;", "<init>", "(Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripFragment;Lcom/piaggio/bike/database/entities/Activity;)V", "TAG", "", "kotlin.jvm.PlatformType", "digits1Format", "Ljava/text/DecimalFormat;", "getDigits1Format", "()Ljava/text/DecimalFormat;", "digits0Format", "getDigits0Format", "mTripDetail", "Lcom/piaggio/bike/data/vehicle/trip/TripData;", "onMapReady", "", "loadData", "getTripEvaluation", "tripEvaluation", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TripPresenter extends BaseFragmentPresenter {
    private final String TAG;
    private final Activity activity;
    private final DecimalFormat digits0Format;
    private final DecimalFormat digits1Format;
    private TripData mTripDetail;
    private final TripFragment view;

    public TripPresenter(TripFragment view, Activity activity) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.view = view;
        this.activity = activity;
        this.TAG = "TripPresenter";
        this.digits1Format = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
        this.digits0Format = new DecimalFormat(AppEventsConstants.EVENT_PARAM_VALUE_NO);
        view.getLifecycle().addObserver(getUiScope());
    }

    public final DecimalFormat getDigits1Format() {
        return this.digits1Format;
    }

    public final DecimalFormat getDigits0Format() {
        return this.digits0Format;
    }

    public final void onMapReady() {
        loadData();
    }

    public final void loadData() {
        Log.d(this.TAG, "loadData");
        BuildersKt__Builders_commonKt.launch$default(getUiScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripPresenter$loadData$1, reason: invalid class name */
    /* JADX INFO: compiled from: TripPresenter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripPresenter$loadData$1", f = "TripPresenter.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, nl = {163}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripPresenter.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getIO(), new C00981(TripPresenter.this, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            TripPresenter.this.view.onDataLoaded();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripPresenter$loadData$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: TripPresenter.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripPresenter$loadData$1$1", f = "TripPresenter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {150}, m = "invokeSuspend", n = {"tripDetail", "deltaAltitude", "latLngBounds", "polyline", "tractionControlCounter", "avgRpm", "avgGasOpening", "avgPower", "tractionControl", "maxLean", "manager", "durationMillisFormatted", "distanceFormatted", "avgSpeedFormatted", "avgGasOpeningFormatted", "avgFuelConsumptionFormatted", "avgPowerFormatted", "avgRpmFormatted", "maxLeanFormatted", FirebaseAnalytics.Param.ITEMS, "durationMillis", "distance", "avgSpeed", "energyConsumed", "energyRecovered", "avgEnergyConsumption", "avgFuelConsumption", "tripEvaluation", "tractionControlFormatted"}, nl = {161}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "J$0", "D$0", "D$1", "D$2", "D$3", "D$4", "D$5", "D$6", "I$0"}, v = 2)
        static final class C00981 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            double D$0;
            double D$1;
            double D$2;
            double D$3;
            double D$4;
            double D$5;
            double D$6;
            int I$0;
            long J$0;
            Object L$0;
            Object L$1;
            Object L$10;
            Object L$11;
            Object L$12;
            Object L$13;
            Object L$14;
            Object L$15;
            Object L$16;
            Object L$17;
            Object L$18;
            Object L$19;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            Object L$8;
            Object L$9;
            int label;
            final /* synthetic */ TripPresenter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00981(TripPresenter tripPresenter, Continuation<? super C00981> continuation) {
                super(2, continuation);
                this.this$0 = tripPresenter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00981(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00981) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i;
                double d;
                double d2;
                Collection<TripPoint> collectionValues;
                Collection<TripPoint> collectionValues2;
                List<TripPoint> list;
                Collection<TripPoint> collectionValues3;
                TripCoordinate coord;
                TripCoordinate coord2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                int i3 = 1;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    TripData tripDataLoadTripDetail = this.this$0.mTripDetail;
                    if (tripDataLoadTripDetail == null) {
                        tripDataLoadTripDetail = DataManager.INSTANCE.getVehicleDataManager().loadTripDetail(this.this$0.activity);
                    }
                    TripData tripData = tripDataLoadTripDetail;
                    this.this$0.mTripDetail = tripData;
                    Ref.DoubleRef doubleRef = new Ref.DoubleRef();
                    LatLngBounds.Builder builder = new LatLngBounds.Builder();
                    PolylineOptions polylineOptionsGeodesic = new PolylineOptions().width(20.0f).color(SupportMenu.CATEGORY_MASK).geodesic(true);
                    Intrinsics.checkNotNullExpressionValue(polylineOptionsGeodesic, "geodesic(...)");
                    Map<Double, TripPoint> tripPoints = tripData.getTripPoints();
                    if (tripPoints == null || (collectionValues3 = tripPoints.values()) == null) {
                        i = 1;
                    } else {
                        Collection<TripPoint> collection = collectionValues3;
                        TripPoint tripPoint = (TripPoint) CollectionsKt.firstOrNull(collection);
                        double altitude = (tripPoint == null || (coord2 = tripPoint.getCoord()) == null) ? 0.0d : coord2.getAltitude();
                        TripPoint tripPoint2 = (TripPoint) CollectionsKt.firstOrNull(collection);
                        double altitude2 = (tripPoint2 == null || (coord = tripPoint2.getCoord()) == null) ? 0.0d : coord.getAltitude();
                        Iterator<TripPoint> it2 = collectionValues3.iterator();
                        while (it2.hasNext()) {
                            TripPoint next = it2.next();
                            int i4 = i3;
                            Iterator<TripPoint> it3 = it2;
                            LatLng latLng = new LatLng(next.getCoord().getLatitude(), next.getCoord().getLongitude());
                            builder.include(latLng);
                            polylineOptionsGeodesic.add(latLng);
                            if (next.getCoord().getAltitude() > altitude) {
                                altitude = next.getCoord().getAltitude();
                            }
                            if (next.getCoord().getAltitude() < altitude2) {
                                altitude2 = next.getCoord().getAltitude();
                            }
                            it2 = it3;
                            i3 = i4;
                        }
                        i = i3;
                        doubleRef.element = altitude - altitude2;
                    }
                    Long endTimestamp = this.this$0.activity.getEndTimestamp();
                    long jLongValue = (endTimestamp != null ? endTimestamp.longValue() : this.this$0.activity.getUpdateTimestamp()) - this.this$0.activity.getTimestamp();
                    double updatedValue = this.this$0.activity.getUpdatedValue();
                    Long lBoxLong = Boxing.boxLong(jLongValue);
                    if (lBoxLong.longValue() <= 0) {
                        lBoxLong = null;
                    }
                    double dLongValue = lBoxLong != null ? updatedValue / (lBoxLong.longValue() / 3600000.0d) : 0.0d;
                    double tripEnergyCons = this.this$0.activity.getTripEnergyCons();
                    double tripRecoveredEnergy = this.this$0.activity.getTripRecoveredEnergy();
                    double avgTripEnergyConsumption = this.this$0.activity.getAvgTripEnergyConsumption();
                    double avgTripFuelConsumption = this.this$0.activity.getAvgTripFuelConsumption();
                    double ecoLevelTrip = this.this$0.activity.getEcoLevelTrip();
                    Integer tractionControlCounter = this.this$0.activity.getTractionControlCounter();
                    Ref.DoubleRef doubleRef2 = new Ref.DoubleRef();
                    Ref.DoubleRef doubleRef3 = new Ref.DoubleRef();
                    Ref.DoubleRef doubleRef4 = new Ref.DoubleRef();
                    Ref.IntRef intRef = new Ref.IntRef();
                    Ref.DoubleRef doubleRef5 = new Ref.DoubleRef();
                    Map<Double, TripPoint> tripPoints2 = tripData.getTripPoints();
                    if (tripPoints2 == null || (collectionValues2 = tripPoints2.values()) == null || (list = CollectionsKt.toList(collectionValues2)) == null) {
                        d = tripRecoveredEnergy;
                        d2 = avgTripEnergyConsumption;
                    } else {
                        for (TripPoint tripPoint3 : list) {
                            doubleRef3.element += tripPoint3.getTripData().getGas();
                            doubleRef4.element += tripPoint3.getTripData().getPower();
                            doubleRef2.element += tripPoint3.getTripData().getRpm();
                            intRef.element += (int) tripPoint3.getTripData().getTraction();
                            doubleRef5.element = Math.max(doubleRef5.element, Math.abs(tripPoint3.getTripData().getRoll()));
                            avgTripEnergyConsumption = avgTripEnergyConsumption;
                            tripRecoveredEnergy = tripRecoveredEnergy;
                        }
                        d = tripRecoveredEnergy;
                        d2 = avgTripEnergyConsumption;
                        int size = list.size();
                        if (size > 0) {
                            double d3 = size;
                            doubleRef3.element /= d3;
                            doubleRef4.element /= d3;
                            doubleRef2.element /= d3;
                        }
                    }
                    Log.d(this.this$0.TAG, "TRIP stats: duration: " + jLongValue + ", distance: " + updatedValue + ", avgSpeed: " + dLongValue + ", energyConsumed: " + tripEnergyCons + ", energyRecovered: " + d + ", avgGasOpening: " + doubleRef3.element + ", avgEnergyConsumption: " + d2 + ", avgPower: " + doubleRef4.element);
                    BaseVehicleDataManager vehicleDataManager = DataManager.INSTANCE.getVehicleDataManager();
                    String strConvertSecondsToHHMMSS = XRDateUtils.INSTANCE.convertSecondsToHHMMSS(jLongValue / ((long) 1000));
                    String str = this.this$0.getDigits1Format().format(vehicleDataManager.distanceFromMetricToCurrentUnit(this.this$0.activity.getUpdatedValue())) + " " + vehicleDataManager.getDistanceUnit().getSymbol();
                    String str2 = this.this$0.getDigits0Format().format(vehicleDataManager.speedFromMetricToCurrentUnit(dLongValue)) + " " + vehicleDataManager.getSpeedUnit().getSymbol();
                    String str3 = MathKt.roundToInt(doubleRef3.element) + "%";
                    double d4 = dLongValue;
                    String str4 = this.this$0.getDigits1Format().format(vehicleDataManager.fuelConsumptionFromMetricToCurrentUnit(avgTripFuelConsumption)) + " " + vehicleDataManager.getFuelConsumptionUnit().getSymbol();
                    String str5 = this.this$0.getDigits1Format().format(doubleRef4.element);
                    String strValueOf = String.valueOf((int) doubleRef2.element);
                    int iIntValue = tractionControlCounter != null ? tractionControlCounter.intValue() : 0;
                    String str6 = this.this$0.getDigits0Format().format(doubleRef5.element) + "°";
                    TripFragment.Item[] itemArr = new TripFragment.Item[9];
                    String string = this.this$0.view.getString(R.string.trip_detail_duration);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    int i5 = iIntValue;
                    itemArr[0] = new TripFragment.Item(string, strConvertSecondsToHHMMSS, R.drawable.ic_trip_time);
                    String string2 = this.this$0.view.getString(R.string.trip_detail_distance);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    itemArr[i] = new TripFragment.Item(string2, str, R.drawable.ic_trip_distance);
                    String string3 = this.this$0.view.getString(R.string.trip_detail_avg_speed);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    itemArr[2] = new TripFragment.Item(string3, str2, R.drawable.ic_trip_avg_speed);
                    String string4 = this.this$0.view.getString(R.string.trip_detail_avg_consumption);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    itemArr[3] = new TripFragment.Item(string4, str4, R.drawable.ic_trip_avg_consumption);
                    String string5 = this.this$0.view.getString(R.string.trip_detail_avg_rpm);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    itemArr[4] = new TripFragment.Item(string5, strValueOf, R.drawable.ic_trip_avg_rpm);
                    String string6 = this.this$0.view.getString(R.string.trip_detail_avg_gas_opening);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    itemArr[5] = new TripFragment.Item(string6, str3, R.drawable.ic_trip_avg_gas);
                    String string7 = this.this$0.view.getString(R.string.trip_detail_avg_power);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    Intrinsics.checkNotNull(str5);
                    itemArr[6] = new TripFragment.Item(string7, str5, R.drawable.ic_trip_avg_power);
                    String string8 = this.this$0.view.getString(R.string.trip_detail_trip_evaluation);
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    itemArr[7] = new TripFragment.Item(string8, this.this$0.getTripEvaluation(ecoLevelTrip), R.drawable.ic_trip_evaluation);
                    String string9 = this.this$0.view.getString(R.string.trip_detail_traction_control);
                    Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                    itemArr[8] = new TripFragment.Item(string9, String.valueOf(i5), R.drawable.ic_trip_traction_num);
                    ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(itemArr);
                    if (Intrinsics.areEqual(tripData.getVehicleModel().getModelId(), VehicleModel.ID_MG_V85_2023)) {
                        Map<Double, TripPoint> tripPoints3 = tripData.getTripPoints();
                        if (!TripDataHelpersKt.shouldHideLean((tripPoints3 == null || (collectionValues = tripPoints3.values()) == null) ? null : CollectionsKt.toList(collectionValues))) {
                            String string10 = this.this$0.view.getString(R.string.trip_detail_trip_max_lean);
                            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                            arrayListArrayListOf.add(new TripFragment.Item(string10, str6, R.drawable.ic_max_angle));
                        }
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(tripData);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(doubleRef);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(builder);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(polylineOptionsGeodesic);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(tractionControlCounter);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(doubleRef2);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(doubleRef3);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(doubleRef4);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(intRef);
                    this.L$9 = SpillingKt.nullOutSpilledVariable(doubleRef5);
                    this.L$10 = SpillingKt.nullOutSpilledVariable(vehicleDataManager);
                    this.L$11 = SpillingKt.nullOutSpilledVariable(strConvertSecondsToHHMMSS);
                    this.L$12 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$13 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$14 = SpillingKt.nullOutSpilledVariable(str3);
                    this.L$15 = SpillingKt.nullOutSpilledVariable(str4);
                    this.L$16 = SpillingKt.nullOutSpilledVariable(str5);
                    this.L$17 = SpillingKt.nullOutSpilledVariable(strValueOf);
                    this.L$18 = SpillingKt.nullOutSpilledVariable(str6);
                    this.L$19 = SpillingKt.nullOutSpilledVariable(arrayListArrayListOf);
                    this.J$0 = jLongValue;
                    this.D$0 = updatedValue;
                    this.D$1 = d4;
                    this.D$2 = tripEnergyCons;
                    this.D$3 = d;
                    this.D$4 = d2;
                    this.D$5 = avgTripFuelConsumption;
                    this.D$6 = ecoLevelTrip;
                    this.I$0 = i5;
                    this.label = i;
                    if (BuildersKt.withContext(this.this$0.getUiScope().getCoroutineContext(), new AnonymousClass3(this.this$0, arrayListArrayListOf, tripData, polylineOptionsGeodesic, builder, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripPresenter$loadData$1$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: TripPresenter.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
            @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripPresenter$loadData$1$1$3", f = "TripPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
            static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ ArrayList<TripFragment.Item> $items;
                final /* synthetic */ LatLngBounds.Builder $latLngBounds;
                final /* synthetic */ PolylineOptions $polyline;
                final /* synthetic */ TripData $tripDetail;
                int label;
                final /* synthetic */ TripPresenter this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass3(TripPresenter tripPresenter, ArrayList<TripFragment.Item> arrayList, TripData tripData, PolylineOptions polylineOptions, LatLngBounds.Builder builder, Continuation<? super AnonymousClass3> continuation) {
                    super(2, continuation);
                    this.this$0 = tripPresenter;
                    this.$items = arrayList;
                    this.$tripDetail = tripData;
                    this.$polyline = polylineOptions;
                    this.$latLngBounds = builder;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass3(this.this$0, this.$items, this.$tripDetail, this.$polyline, this.$latLngBounds, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.view.drawItems(this.$items);
                        Map<Double, TripPoint> tripPoints = this.$tripDetail.getTripPoints();
                        boolean z = false;
                        if ((tripPoints != null ? tripPoints.size() : 0) > 1) {
                            TripFragment tripFragment = this.this$0.view;
                            PolylineOptions polylineOptions = this.$polyline;
                            LatLngBounds latLngBoundsBuild = this.$latLngBounds.build();
                            Intrinsics.checkNotNullExpressionValue(latLngBoundsBuild, "build(...)");
                            tripFragment.drawMapPolyline(polylineOptions, latLngBoundsBuild);
                        } else {
                            z = true;
                        }
                        this.this$0.view.showNoDataLabel(z);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTripEvaluation(double tripEvaluation) {
        if (0.0d <= tripEvaluation && tripEvaluation <= 1.0d) {
            String string = this.view.getString(R.string.trip_detail_aggregate_trip_evaluation_value_0);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (2.0d <= tripEvaluation && tripEvaluation <= 3.0d) {
            String string2 = this.view.getString(R.string.trip_detail_aggregate_trip_evaluation_value_1);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (4.0d <= tripEvaluation && tripEvaluation <= 5.0d) {
            String string3 = this.view.getString(R.string.trip_detail_aggregate_trip_evaluation_value_2);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (6.0d <= tripEvaluation && tripEvaluation <= 7.0d) {
            String string4 = this.view.getString(R.string.trip_detail_aggregate_trip_evaluation_value_3);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        return "-";
    }
}
