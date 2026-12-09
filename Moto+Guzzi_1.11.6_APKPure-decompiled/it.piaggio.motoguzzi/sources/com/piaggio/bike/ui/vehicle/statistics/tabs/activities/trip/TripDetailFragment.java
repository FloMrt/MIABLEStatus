package com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleKt;
import com.appdoit.utils.UtilsKt;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.charts.ScatterChart;
import com.github.mikephil.charting.components.MarkerView;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.ScatterData;
import com.github.mikephil.charting.data.ScatterDataSet;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartGestureListener;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.github.mikephil.charting.utils.MPPointF;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.material.tabs.TabLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.database.entities.Activity;
import com.piaggio.bike.databinding.FragmentTripDetailBinding;
import com.piaggio.bike.ui.commons.dialog.MessageDialogKt;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TripDetailFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 U2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002TUB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u0019H\u0016J\u0018\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u0019H\u0016J\b\u0010'\u001a\u00020\u0019H\u0016J\b\u0010(\u001a\u00020\u0019H\u0016J\b\u0010)\u001a\u00020\u0019H\u0016J\u0010\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u000bH\u0016J\u0012\u0010,\u001a\u00020\u00192\b\u0010+\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010-\u001a\u00020\u0019H\u0002J\b\u0010.\u001a\u00020\u0019H\u0002J\b\u0010/\u001a\u00020\u0019H\u0002J\u0014\u00100\u001a\u00020\u00192\f\u00101\u001a\b\u0012\u0004\u0012\u00020302J\u0016\u00104\u001a\u00020\u00192\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000206J\u0016\u00108\u001a\u00020\u00192\u0006\u00109\u001a\u0002062\u0006\u0010:\u001a\u000206J\u0016\u0010;\u001a\u00020\u00192\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?J\u000e\u0010B\u001a\u00020\u00192\u0006\u0010C\u001a\u00020DJ;\u0010E\u001a\u00020\u00192\u0006\u0010F\u001a\u0002032\u0006\u0010G\u001a\u0002062\f\u0010H\u001a\b\u0012\u0004\u0012\u00020I022\u0006\u0010J\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020\u000fH\u0000¢\u0006\u0002\bLJ\u0006\u0010M\u001a\u00020\u0019J\u0006\u0010N\u001a\u00020\u0019J\b\u0010O\u001a\u00020\u0019H\u0002J\b\u0010P\u001a\u00020\u0019H\u0002J\u0006\u0010Q\u001a\u00020\u0019J;\u0010R\u001a\u00020\u00192\u0006\u0010F\u001a\u0002032\u0006\u0010G\u001a\u0002062\f\u0010H\u001a\b\u0012\u0004\u0012\u00020I022\u0006\u0010J\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020\u000fH\u0000¢\u0006\u0002\bSR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0012X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010@\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripDetailFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentTripDetailBinding;", "Lcom/google/android/gms/maps/OnMapReadyCallback;", "<init>", "()V", "presenter", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripDetailPresenter;", "mMapFragment", "Lcom/google/android/gms/maps/SupportMapFragment;", "mGoogleMap", "Lcom/google/android/gms/maps/GoogleMap;", "isZoomX", "", "mScaleX", "", "mScaleY", "selectedPoint", "Lkotlin/Pair;", "prevTabPosition", "", "levels", "invisiblePoint", "drawCirclesThreshold", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "onDestroyView", "onCreateOptionsMenu", "menu", "Landroid/view/Menu;", "inflater", "Landroid/view/MenuInflater;", "onOptionsItemSelected", "item", "Landroid/view/MenuItem;", "onResume", "onPause", "onStart", "onStop", "onMapReady", "googleMap", "setupMap", "askForTripDeleting", "showProgressBar", "dismissProgressBar", "onChartListReady", "chartList", "", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripDetailFragment$ChartType;", "updateXAndYValues", "xValue", "", "yValue", "updateXAndYLabels", "xLabel", "yLabel", "drawMapPolyline", "polylineOptions", "Lcom/google/android/gms/maps/model/PolylineOptions;", "latLngBounds", "Lcom/google/android/gms/maps/model/LatLngBounds;", "mapMarker", "Lcom/google/android/gms/maps/model/Marker;", "moveMapMarker", "markerOptions", "Lcom/google/android/gms/maps/model/MarkerOptions;", "setupChart", "chartType", "legendYUnit", "entryList", "Lcom/github/mikephil/charting/data/Entry;", "minYValue", "maxYValue", "setupChart$app_motoguzziRelease", "createNotSelectedPoint", "createNotSelectedPointScatteredChart", "setupZoomAxis", "setupZoomAxisScatteredChart", "onDataLoaded", "setupScatteredChart", "setupScatteredChart$app_motoguzziRelease", "ChartType", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TripDetailFragment extends BaseViewBindingFragment<FragmentTripDetailBinding> implements OnMapReadyCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String EXTRA_KEY_ACTIVITY = "activity";
    private final int drawCirclesThreshold;
    private Pair<Float, Float> invisiblePoint;
    private boolean isZoomX;
    private Pair<Float, Float> levels;
    private GoogleMap mGoogleMap;
    private SupportMapFragment mMapFragment;
    private float mScaleX;
    private float mScaleY;
    private Marker mapMarker;
    private TripDetailPresenter presenter;
    private int prevTabPosition;
    private Pair<Float, Float> selectedPoint;

    @JvmStatic
    public static final TripDetailFragment newInstance(Activity activity) {
        return INSTANCE.newInstance(activity);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripDetailFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: TripDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentTripDetailBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentTripDetailBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentTripDetailBinding;", 0);
        }

        public final FragmentTripDetailBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentTripDetailBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentTripDetailBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public TripDetailFragment() {
        super(AnonymousClass1.INSTANCE);
        this.isZoomX = true;
        this.mScaleX = 1.0f;
        this.mScaleY = 1.0f;
        this.drawCirclesThreshold = 240;
    }

    /* JADX INFO: compiled from: TripDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006\""}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripDetailFragment$ChartType;", "", "titleIdRes", "", "<init>", "(Ljava/lang/String;II)V", "getTitleIdRes", "()I", "DISTANCE", "SPEED", "ENERGY", "RPM", "RECOVERED_ENERGY", "INSTANT_FUEL_CONS", "INSTANT_ENERGY_CONS", "AVG_FUEL_CONS", "AVG_ENERGY_CONS", "ALTITUDE", "GAS_OPENING", "ACCELERATION", "CURRENT", "TRACTION_STATUS", "SOC", "GEAR", "ENGINE_TEMP", "WHEEL_SLIP", "MODE", "BRAKE_LEVEL", "POWER", "GG", "TRACTION_LEVEL", "BRAKE_PRESSURE_FRONT", "ROLL", "AIR_TEMP", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ChartType {
        DISTANCE(R.string.trip_detail_graph_title_distance),
        SPEED(R.string.trip_detail_graph_title_speed),
        ENERGY(R.string.trip_detail_graph_title_energy),
        RPM(R.string.trip_detail_graph_title_rpm),
        RECOVERED_ENERGY(R.string.trip_detail_graph_title_recovered_energy),
        INSTANT_FUEL_CONS(R.string.trip_detail_graph_title_instant_fuel_cons),
        INSTANT_ENERGY_CONS(R.string.trip_detail_graph_title_instant_energy_cons),
        AVG_FUEL_CONS(R.string.trip_detail_graph_title_avg_fuel_cons),
        AVG_ENERGY_CONS(R.string.trip_detail_graph_title_avg_energy_cons),
        ALTITUDE(R.string.trip_detail_graph_title_altitude),
        GAS_OPENING(R.string.trip_detail_graph_title_gas_opening),
        ACCELERATION(R.string.trip_detail_graph_title_acceleration),
        CURRENT(R.string.trip_detail_graph_title_current),
        TRACTION_STATUS(R.string.trip_detail_graph_title_traction_status),
        SOC(R.string.trip_detail_graph_title_soc),
        GEAR(R.string.trip_detail_graph_title_gear),
        ENGINE_TEMP(R.string.trip_detail_graph_title_engine_temp),
        WHEEL_SLIP(R.string.trip_detail_graph_title_wheel_slip),
        MODE(R.string.trip_detail_graph_title_mode),
        BRAKE_LEVEL(R.string.trip_detail_graph_title_brake_level),
        POWER(R.string.trip_detail_graph_title_power),
        GG(R.string.trip_detail_graph_title_gg),
        TRACTION_LEVEL(R.string.trip_detail_graph_title_traction),
        BRAKE_PRESSURE_FRONT(R.string.trip_detail_graph_title_brake_pressure),
        ROLL(R.string.trip_detail_graph_title_lean_angle),
        AIR_TEMP(R.string.trip_detail_graph_title_air_temp);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int titleIdRes;

        public static EnumEntries<ChartType> getEntries() {
            return $ENTRIES;
        }

        ChartType(int i) {
            this.titleIdRes = i;
        }

        public final int getTitleIdRes() {
            return this.titleIdRes;
        }
    }

    /* JADX INFO: compiled from: TripDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripDetailFragment$Companion;", "", "<init>", "()V", "EXTRA_KEY_ACTIVITY", "", "newInstance", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripDetailFragment;", "activity", "Lcom/piaggio/bike/database/entities/Activity;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final TripDetailFragment newInstance(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            TripDetailFragment tripDetailFragment = new TripDetailFragment();
            tripDetailFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(TripDetailFragment.EXTRA_KEY_ACTIVITY, activity)));
            return tripDetailFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setHasOptionsMenu(true);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(EXTRA_KEY_ACTIVITY) : null;
        Activity activity = serializable instanceof Activity ? (Activity) serializable : null;
        if (activity == null) {
            throw new IllegalArgumentException("activity cannot be null");
        }
        this.presenter = new TripDetailPresenter(this, activity);
        this.selectedPoint = new Pair<>(Float.valueOf(-1.0f), Float.valueOf(-1.0f));
        this.invisiblePoint = new Pair<>(Float.valueOf(0.0f), Float.valueOf(0.0f));
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        TripDetailPresenter tripDetailPresenter = this.presenter;
        if (tripDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            tripDetailPresenter = null;
        }
        tripDetailPresenter.start();
        getViewBinding().tripDetailChart.setOnChartValueSelectedListener(new OnChartValueSelectedListener() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripDetailFragment.bindView.1
            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onNothingSelected() {
            }

            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onValueSelected(Entry e, Highlight h) {
                TripDetailPresenter tripDetailPresenter2 = TripDetailFragment.this.presenter;
                TripDetailPresenter tripDetailPresenter3 = null;
                if (tripDetailPresenter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                    tripDetailPresenter2 = null;
                }
                TripDetailPresenter tripDetailPresenter4 = TripDetailFragment.this.presenter;
                if (tripDetailPresenter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                } else {
                    tripDetailPresenter3 = tripDetailPresenter4;
                }
                tripDetailPresenter2.onDataEntrySelected(e, tripDetailPresenter3.getCurrentChartType());
                TripDetailFragment.this.selectedPoint = new Pair(Float.valueOf(e != null ? e.getX() : 0.0f), Float.valueOf(e != null ? e.getY() : 0.0f));
            }
        });
        getViewBinding().tripDetailChart.setNoDataText(getString(R.string.statistics_no_chart_data_available));
        getViewBinding().tripDetailScatterChart.setOnChartValueSelectedListener(new OnChartValueSelectedListener() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripDetailFragment.bindView.2
            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onNothingSelected() {
            }

            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onValueSelected(Entry e, Highlight h) {
                TripDetailPresenter tripDetailPresenter2 = TripDetailFragment.this.presenter;
                TripDetailPresenter tripDetailPresenter3 = null;
                if (tripDetailPresenter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                    tripDetailPresenter2 = null;
                }
                TripDetailPresenter tripDetailPresenter4 = TripDetailFragment.this.presenter;
                if (tripDetailPresenter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                } else {
                    tripDetailPresenter3 = tripDetailPresenter4;
                }
                tripDetailPresenter2.onDataEntrySelected(e, tripDetailPresenter3.getCurrentChartType());
                TripDetailFragment.this.selectedPoint = new Pair(Float.valueOf(h != null ? h.getX() : 0.0f), Float.valueOf(h != null ? h.getY() : 0.0f));
            }
        });
        getViewBinding().tripDetailScatterChart.setNoDataText(getString(R.string.statistics_no_chart_data_available));
        showProgressBar();
        SupportMapFragment supportMapFragmentNewInstance = SupportMapFragment.newInstance();
        getChildFragmentManager().beginTransaction().replace(R.id.tripDetailMap, supportMapFragmentNewInstance).commit();
        supportMapFragmentNewInstance.getMapAsync(this);
        this.mMapFragment = supportMapFragmentNewInstance;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        TripDetailPresenter tripDetailPresenter = this.presenter;
        if (tripDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            tripDetailPresenter = null;
        }
        tripDetailPresenter.stop();
        SupportMapFragment supportMapFragment = this.mMapFragment;
        if (supportMapFragment != null) {
            supportMapFragment.onDestroyView();
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateOptionsMenu(menu, inflater);
        inflater.inflate(R.menu.fragment_trip_detail_menu, menu);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == R.id.actionDelete) {
            askForTripDeleting();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        SupportMapFragment supportMapFragment = this.mMapFragment;
        if (supportMapFragment != null) {
            supportMapFragment.onResume();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        SupportMapFragment supportMapFragment = this.mMapFragment;
        if (supportMapFragment != null) {
            supportMapFragment.onPause();
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        SupportMapFragment supportMapFragment = this.mMapFragment;
        if (supportMapFragment != null) {
            supportMapFragment.onStart();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        SupportMapFragment supportMapFragment = this.mMapFragment;
        if (supportMapFragment != null) {
            supportMapFragment.onStop();
        }
        super.onStop();
    }

    @Override // com.google.android.gms.maps.OnMapReadyCallback
    public void onMapReady(final GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, "googleMap");
        this.mGoogleMap = googleMap;
        googleMap.setOnMapLoadedCallback(new GoogleMap.OnMapLoadedCallback() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripDetailFragment$$ExternalSyntheticLambda0
            @Override // com.google.android.gms.maps.GoogleMap.OnMapLoadedCallback
            public final void onMapLoaded() {
                TripDetailFragment.onMapReady$lambda$0(this.f$0, googleMap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMapReady$lambda$0(TripDetailFragment tripDetailFragment, GoogleMap googleMap) {
        tripDetailFragment.setupMap(googleMap);
        TripDetailPresenter tripDetailPresenter = tripDetailFragment.presenter;
        if (tripDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            tripDetailPresenter = null;
        }
        tripDetailPresenter.onMapReady();
    }

    private final void setupMap(GoogleMap googleMap) {
        if (googleMap != null) {
            googleMap.getUiSettings().setTiltGesturesEnabled(true);
            googleMap.getUiSettings().setMapToolbarEnabled(true);
            googleMap.getUiSettings().setRotateGesturesEnabled(true);
        }
    }

    private final void askForTripDeleting() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MessageDialogKt.createMessageDialog(contextRequireContext, R.string.trip_detail_delete_alert_title, R.string.trip_detail_delete_alert_message, (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripDetailFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TripDetailFragment.askForTripDeleting$lambda$0(this.f$0);
            }
        }, (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripDetailFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit askForTripDeleting$lambda$0(TripDetailFragment tripDetailFragment) {
        TripDetailPresenter tripDetailPresenter = tripDetailFragment.presenter;
        if (tripDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            tripDetailPresenter = null;
        }
        tripDetailPresenter.onDeleteTrip();
        return Unit.INSTANCE;
    }

    private final void showProgressBar() {
        getViewBinding().waitProgressBar.setVisibility(0);
    }

    private final void dismissProgressBar() {
        getViewBinding().waitProgressBar.setVisibility(8);
    }

    public final void onChartListReady(List<? extends ChartType> chartList) {
        Intrinsics.checkNotNullParameter(chartList, "chartList");
        for (ChartType chartType : chartList) {
            TabLayout tabLayout = getViewBinding().tripTabLayout;
            tabLayout.addTab(tabLayout.newTab().setText(chartType.getTitleIdRes()));
        }
        getViewBinding().tripTabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripDetailFragment.onChartListReady.2
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab != null) {
                    int position = tab.getPosition();
                    TripDetailFragment tripDetailFragment = TripDetailFragment.this;
                    TripDetailPresenter tripDetailPresenter = tripDetailFragment.presenter;
                    if (tripDetailPresenter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("presenter");
                        tripDetailPresenter = null;
                    }
                    tripDetailPresenter.selectGraphAt(position, tripDetailFragment.prevTabPosition, tripDetailFragment.mScaleX, tripDetailFragment.mScaleY);
                    tripDetailFragment.prevTabPosition = position;
                }
            }
        });
    }

    public final void updateXAndYValues(String xValue, String yValue) {
        Intrinsics.checkNotNullParameter(xValue, "xValue");
        Intrinsics.checkNotNullParameter(yValue, "yValue");
        getViewBinding().tripDetailXValue.setText(xValue);
        getViewBinding().tripDetailYValue.setText(yValue);
    }

    public final void updateXAndYLabels(String xLabel, String yLabel) {
        Intrinsics.checkNotNullParameter(xLabel, "xLabel");
        Intrinsics.checkNotNullParameter(yLabel, "yLabel");
        getViewBinding().tripDetailXLabel.setText(xLabel);
        getViewBinding().tripDetailYLabel.setText(yLabel);
    }

    public final void drawMapPolyline(PolylineOptions polylineOptions, LatLngBounds latLngBounds) {
        Intrinsics.checkNotNullParameter(polylineOptions, "polylineOptions");
        Intrinsics.checkNotNullParameter(latLngBounds, "latLngBounds");
        GoogleMap googleMap = this.mGoogleMap;
        if (googleMap != null) {
            googleMap.addPolyline(polylineOptions);
        }
        GoogleMap googleMap2 = this.mGoogleMap;
        if (googleMap2 != null) {
            googleMap2.moveCamera(CameraUpdateFactory.newLatLngBounds(latLngBounds, 48));
        }
        if (!DataManager.INSTANCE.isChineseUser()) {
            getViewBinding().tripNoDataMapAvailablePlaceholder.setVisibility(8);
            getViewBinding().tripDetailNoGPSTrackingLabel.setVisibility(8);
        } else {
            getViewBinding().tripDetailNoGPSTrackingLabel.setVisibility(0);
        }
    }

    public final void moveMapMarker(MarkerOptions markerOptions) {
        Intrinsics.checkNotNullParameter(markerOptions, "markerOptions");
        GoogleMap googleMap = this.mGoogleMap;
        if (googleMap != null) {
            Marker marker = this.mapMarker;
            if (marker != null) {
                marker.remove();
            }
            this.mapMarker = googleMap.addMarker(markerOptions);
            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(markerOptions.getPosition(), googleMap.getCameraPosition().zoom));
        }
    }

    public final void setupChart$app_motoguzziRelease(ChartType chartType, String legendYUnit, List<? extends Entry> entryList, float minYValue, float maxYValue) {
        Intrinsics.checkNotNullParameter(chartType, "chartType");
        Intrinsics.checkNotNullParameter(legendYUnit, "legendYUnit");
        Intrinsics.checkNotNullParameter(entryList, "entryList");
        getViewBinding().tripDetailChart.setVisibility(0);
        getViewBinding().tripDetailScatterChart.setVisibility(8);
        if (!entryList.isEmpty()) {
            getViewBinding().legendX.setText("sec.");
            getViewBinding().legendY.setText(legendYUnit);
            TripDetailPresenter tripDetailPresenter = this.presenter;
            Pair<Float, Float> pair = null;
            if (tripDetailPresenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                tripDetailPresenter = null;
            }
            this.levels = tripDetailPresenter.getZoomLevels(chartType);
            final LineDataSet lineDataSet = new LineDataSet(entryList, null);
            int color = ContextCompat.getColor(requireContext(), R.color.black);
            lineDataSet.setColor(color);
            lineDataSet.setAxisDependency(YAxis.AxisDependency.LEFT);
            lineDataSet.setHighlightEnabled(true);
            lineDataSet.setDrawVerticalHighlightIndicator(true);
            lineDataSet.setDrawHorizontalHighlightIndicator(false);
            lineDataSet.setCircleColorHole(-1);
            lineDataSet.setLineWidth(2.0f);
            lineDataSet.setHighLightColor(color);
            lineDataSet.setCircleColors(CollectionsKt.arrayListOf(Integer.valueOf(color)));
            lineDataSet.setCircleRadius(4.0f);
            lineDataSet.setCircleHoleRadius(3.0f);
            lineDataSet.setDrawValues(false);
            lineDataSet.setMode(LineDataSet.Mode.LINEAR);
            LineChart lineChart = getViewBinding().tripDetailChart;
            getViewBinding().tripDetailChart.setData(new LineData(lineDataSet));
            LineChart lineChart2 = getViewBinding().tripDetailChart;
            MarkerView markerView = new MarkerView(requireContext(), R.layout.view_chart_marker_view);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            float fDpToPx = UtilsKt.dpToPx(contextRequireContext, -7.5f);
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            markerView.setOffset(new MPPointF(fDpToPx, UtilsKt.dpToPx(contextRequireContext2, -7.5f)));
            lineChart2.setMarker(markerView);
            Pair<Float, Float> pair2 = this.levels;
            if (pair2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("levels");
                pair2 = null;
            }
            this.mScaleX = pair2.getFirst().floatValue();
            Pair<Float, Float> pair3 = this.levels;
            if (pair3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("levels");
            } else {
                pair = pair3;
            }
            this.mScaleY = pair.getSecond().floatValue();
            lineDataSet.setDrawCircles(((int) getViewBinding().tripDetailChart.getVisibleXRange()) <= this.drawCirclesThreshold);
            lineDataSet.setDrawCircleHole(((int) getViewBinding().tripDetailChart.getVisibleXRange()) <= this.drawCirclesThreshold);
            getViewBinding().tripDetailChart.setDoubleTapToZoomEnabled(false);
            getViewBinding().tripDetailChart.setPinchZoom(true);
            getViewBinding().tripDetailChart.getAxisLeft().setEnabled(true);
            getViewBinding().tripDetailChart.getAxisLeft().setAxisMinimum(minYValue);
            getViewBinding().tripDetailChart.getAxisLeft().setAxisMaximum(maxYValue);
            getViewBinding().tripDetailChart.getAxisRight().setEnabled(false);
            getViewBinding().tripDetailChart.getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);
            getViewBinding().tripDetailChart.getXAxis().setDrawGridLines(false);
            getViewBinding().tripDetailChart.getDescription().setEnabled(false);
            getViewBinding().tripDetailChart.setAutoScaleMinMaxEnabled(true);
            getViewBinding().tripDetailChart.setDragEnabled(true);
            getViewBinding().tripDetailChart.getLegend().setEnabled(false);
            setupZoomAxis();
            getViewBinding().tripDetailChart.setOnChartGestureListener(new OnChartGestureListener() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripDetailFragment$setupChart$1$2
                @Override // com.github.mikephil.charting.listener.OnChartGestureListener
                public void onChartDoubleTapped(MotionEvent me2) {
                }

                @Override // com.github.mikephil.charting.listener.OnChartGestureListener
                public void onChartFling(MotionEvent me1, MotionEvent me2, float velocityX, float velocityY) {
                }

                @Override // com.github.mikephil.charting.listener.OnChartGestureListener
                public void onChartGestureEnd(MotionEvent me2, ChartTouchListener.ChartGesture lastPerformedGesture) {
                }

                @Override // com.github.mikephil.charting.listener.OnChartGestureListener
                public void onChartGestureStart(MotionEvent me2, ChartTouchListener.ChartGesture lastPerformedGesture) {
                }

                @Override // com.github.mikephil.charting.listener.OnChartGestureListener
                public void onChartLongPressed(MotionEvent me2) {
                }

                @Override // com.github.mikephil.charting.listener.OnChartGestureListener
                public void onChartSingleTapped(MotionEvent me2) {
                }

                @Override // com.github.mikephil.charting.listener.OnChartGestureListener
                public void onChartScale(MotionEvent me2, float scaleX, float scaleY) {
                    TripDetailFragment tripDetailFragment = this.this$0;
                    tripDetailFragment.mScaleX = tripDetailFragment.getViewBinding().tripDetailChart.getScaleX();
                    TripDetailFragment tripDetailFragment2 = this.this$0;
                    tripDetailFragment2.mScaleY = tripDetailFragment2.getViewBinding().tripDetailChart.getScaleY();
                    boolean z = ((int) this.this$0.getViewBinding().tripDetailChart.getVisibleXRange()) <= this.this$0.drawCirclesThreshold;
                    this.this$0.getViewBinding().tripDetailChart.setDrawMarkers(!z);
                    lineDataSet.setDrawCircles(z);
                    lineDataSet.setDrawCircleHole(z);
                    this.this$0.createNotSelectedPoint();
                }

                @Override // com.github.mikephil.charting.listener.OnChartGestureListener
                public void onChartTranslate(MotionEvent me2, float dX, float dY) {
                    this.this$0.createNotSelectedPoint();
                }
            });
            getViewBinding().graphAxisZoomIcon.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripDetailFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TripDetailFragment.setupChart$lambda$1$1(this.f$0, view);
                }
            });
            getViewBinding().graphResetZoomIcon.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripDetailFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TripDetailFragment.setupChart$lambda$1$2(this.f$0, lineDataSet, view);
                }
            });
            getViewBinding().tripDetailChart.invalidate();
            return;
        }
        getViewBinding().tripDetailChart.setNoDataText(getString(R.string.statistics_no_chart_data_available));
        getViewBinding().tripDetailChart.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupChart$lambda$1$1(TripDetailFragment tripDetailFragment, View view) {
        if (tripDetailFragment.isZoomX) {
            tripDetailFragment.getViewBinding().graphAxisZoomIcon.setImageResource(R.drawable.ic_zoom_y);
            tripDetailFragment.isZoomX = false;
        } else {
            tripDetailFragment.getViewBinding().graphAxisZoomIcon.setImageResource(R.drawable.ic_zoom_x);
            tripDetailFragment.isZoomX = true;
        }
        tripDetailFragment.getViewBinding().tripDetailChart.setScaleXEnabled(tripDetailFragment.isZoomX);
        tripDetailFragment.getViewBinding().tripDetailChart.setScaleYEnabled(!tripDetailFragment.isZoomX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupChart$lambda$1$2(TripDetailFragment tripDetailFragment, LineDataSet lineDataSet, View view) {
        if (tripDetailFragment.getViewBinding().tripDetailChart.isFullyZoomedOut()) {
            return;
        }
        TripDetailPresenter tripDetailPresenter = tripDetailFragment.presenter;
        if (tripDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            tripDetailPresenter = null;
        }
        tripDetailPresenter.resetZoomLevels();
        tripDetailFragment.getViewBinding().tripDetailChart.fitScreen();
        tripDetailFragment.getViewBinding().tripDetailChart.setDrawMarkers(true);
        lineDataSet.setDrawCircleHole(false);
        lineDataSet.setDrawCircles(false);
        tripDetailFragment.mScaleX = 1.0f;
        tripDetailFragment.mScaleY = 1.0f;
    }

    public final void createNotSelectedPoint() {
        float highestVisibleX = ((getViewBinding().tripDetailChart.getHighestVisibleX() - getViewBinding().tripDetailChart.getLowestVisibleX()) / 2) + getViewBinding().tripDetailChart.getLowestVisibleX();
        double d = getViewBinding().tripDetailChart.getValuesByTouchPoint(getViewBinding().tripDetailChart.getViewPortHandler().contentLeft(), getViewBinding().tripDetailChart.getViewPortHandler().contentTop(), YAxis.AxisDependency.LEFT).y;
        double d2 = getViewBinding().tripDetailChart.getValuesByTouchPoint(getViewBinding().tripDetailChart.getViewPortHandler().contentLeft(), getViewBinding().tripDetailChart.getViewPortHandler().contentBottom(), YAxis.AxisDependency.LEFT).y;
        this.invisiblePoint = new Pair<>(Float.valueOf(highestVisibleX), Float.valueOf((float) (((d - d2) / ((double) 2)) + d2)));
    }

    public final void createNotSelectedPointScatteredChart() {
        float highestVisibleX = ((getViewBinding().tripDetailScatterChart.getHighestVisibleX() - getViewBinding().tripDetailScatterChart.getLowestVisibleX()) / 2) + getViewBinding().tripDetailScatterChart.getLowestVisibleX();
        double d = getViewBinding().tripDetailScatterChart.getValuesByTouchPoint(getViewBinding().tripDetailScatterChart.getViewPortHandler().contentLeft(), getViewBinding().tripDetailScatterChart.getViewPortHandler().contentTop(), YAxis.AxisDependency.LEFT).y;
        double d2 = getViewBinding().tripDetailScatterChart.getValuesByTouchPoint(getViewBinding().tripDetailScatterChart.getViewPortHandler().contentLeft(), getViewBinding().tripDetailScatterChart.getViewPortHandler().contentBottom(), YAxis.AxisDependency.LEFT).y;
        this.invisiblePoint = new Pair<>(Float.valueOf(highestVisibleX), Float.valueOf((float) (((d - d2) / ((double) 2)) + d2)));
    }

    private final void setupZoomAxis() {
        getViewBinding().tripDetailChart.fitScreen();
        getViewBinding().tripDetailChart.clearFocus();
        getViewBinding().tripDetailChart.clearAnimation();
        getViewBinding().tripDetailChart.clearAllViewportJobs();
        getViewBinding().tripDetailChart.resetZoom();
        getViewBinding().tripDetailChart.resetViewPortOffsets();
        getViewBinding().tripDetailChart.setScaleXEnabled(this.isZoomX);
        getViewBinding().tripDetailChart.setScaleYEnabled(!this.isZoomX);
        getViewBinding().graphAxisZoomIcon.setImageResource(this.isZoomX ? R.drawable.ic_zoom_x : R.drawable.ic_zoom_y);
        Pair<Float, Float> pair = this.selectedPoint;
        Pair<Float, Float> pair2 = null;
        if (pair == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedPoint");
            pair = null;
        }
        if (pair.getFirst().floatValue() > -1.0f) {
            Pair<Float, Float> pair3 = this.selectedPoint;
            if (pair3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectedPoint");
                pair3 = null;
            }
            if (pair3.getSecond().floatValue() > -1.0f) {
                LineChart lineChart = getViewBinding().tripDetailChart;
                Pair<Float, Float> pair4 = this.selectedPoint;
                if (pair4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedPoint");
                    pair4 = null;
                }
                lineChart.centerViewToY(pair4.getSecond().floatValue(), YAxis.AxisDependency.LEFT);
                LineChart lineChart2 = getViewBinding().tripDetailChart;
                float f = this.mScaleX;
                float f2 = this.mScaleY;
                Pair<Float, Float> pair5 = this.selectedPoint;
                if (pair5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedPoint");
                    pair5 = null;
                }
                float fFloatValue = pair5.getFirst().floatValue();
                Pair<Float, Float> pair6 = this.selectedPoint;
                if (pair6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedPoint");
                } else {
                    pair2 = pair6;
                }
                lineChart2.zoom(f, f2, fFloatValue, pair2.getSecond().floatValue(), YAxis.AxisDependency.LEFT);
                return;
            }
        }
        LineChart lineChart3 = getViewBinding().tripDetailChart;
        Pair<Float, Float> pair7 = this.invisiblePoint;
        if (pair7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invisiblePoint");
            pair7 = null;
        }
        lineChart3.centerViewToY(pair7.getSecond().floatValue(), YAxis.AxisDependency.LEFT);
        LineChart lineChart4 = getViewBinding().tripDetailChart;
        float f3 = this.mScaleX;
        float f4 = this.mScaleY;
        Pair<Float, Float> pair8 = this.invisiblePoint;
        if (pair8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invisiblePoint");
            pair8 = null;
        }
        float fFloatValue2 = pair8.getFirst().floatValue();
        Pair<Float, Float> pair9 = this.invisiblePoint;
        if (pair9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invisiblePoint");
        } else {
            pair2 = pair9;
        }
        lineChart4.zoom(f3, f4, fFloatValue2, pair2.getSecond().floatValue(), YAxis.AxisDependency.LEFT);
    }

    private final void setupZoomAxisScatteredChart() {
        getViewBinding().tripDetailScatterChart.fitScreen();
        getViewBinding().tripDetailScatterChart.clearFocus();
        getViewBinding().tripDetailScatterChart.clearAnimation();
        getViewBinding().tripDetailScatterChart.clearAllViewportJobs();
        getViewBinding().tripDetailScatterChart.resetZoom();
        getViewBinding().tripDetailScatterChart.resetViewPortOffsets();
        getViewBinding().tripDetailScatterChart.setScaleXEnabled(this.isZoomX);
        getViewBinding().tripDetailScatterChart.setScaleYEnabled(!this.isZoomX);
        getViewBinding().graphAxisZoomIcon.setImageResource(this.isZoomX ? R.drawable.ic_zoom_x : R.drawable.ic_zoom_y);
        Pair<Float, Float> pair = this.selectedPoint;
        Pair<Float, Float> pair2 = null;
        if (pair == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedPoint");
            pair = null;
        }
        if (pair.getFirst().floatValue() > -1.0f) {
            Pair<Float, Float> pair3 = this.selectedPoint;
            if (pair3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectedPoint");
                pair3 = null;
            }
            if (pair3.getSecond().floatValue() > -1.0f) {
                ScatterChart scatterChart = getViewBinding().tripDetailScatterChart;
                Pair<Float, Float> pair4 = this.selectedPoint;
                if (pair4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedPoint");
                    pair4 = null;
                }
                scatterChart.centerViewToY(pair4.getSecond().floatValue(), YAxis.AxisDependency.LEFT);
                ScatterChart scatterChart2 = getViewBinding().tripDetailScatterChart;
                float f = this.mScaleX;
                float f2 = this.mScaleY;
                Pair<Float, Float> pair5 = this.selectedPoint;
                if (pair5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedPoint");
                    pair5 = null;
                }
                float fFloatValue = pair5.getFirst().floatValue();
                Pair<Float, Float> pair6 = this.selectedPoint;
                if (pair6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectedPoint");
                } else {
                    pair2 = pair6;
                }
                scatterChart2.zoom(f, f2, fFloatValue, pair2.getSecond().floatValue(), YAxis.AxisDependency.LEFT);
                return;
            }
        }
        ScatterChart scatterChart3 = getViewBinding().tripDetailScatterChart;
        Pair<Float, Float> pair7 = this.invisiblePoint;
        if (pair7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invisiblePoint");
            pair7 = null;
        }
        scatterChart3.centerViewToY(pair7.getSecond().floatValue(), YAxis.AxisDependency.LEFT);
        ScatterChart scatterChart4 = getViewBinding().tripDetailScatterChart;
        float f3 = this.mScaleX;
        float f4 = this.mScaleY;
        Pair<Float, Float> pair8 = this.invisiblePoint;
        if (pair8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invisiblePoint");
            pair8 = null;
        }
        float fFloatValue2 = pair8.getFirst().floatValue();
        Pair<Float, Float> pair9 = this.invisiblePoint;
        if (pair9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invisiblePoint");
        } else {
            pair2 = pair9;
        }
        scatterChart4.zoom(f3, f4, fFloatValue2, pair2.getSecond().floatValue(), YAxis.AxisDependency.LEFT);
    }

    public final void onDataLoaded() {
        dismissProgressBar();
    }

    public final void setupScatteredChart$app_motoguzziRelease(ChartType chartType, String legendYUnit, List<? extends Entry> entryList, float minYValue, float maxYValue) {
        Intrinsics.checkNotNullParameter(chartType, "chartType");
        Intrinsics.checkNotNullParameter(legendYUnit, "legendYUnit");
        Intrinsics.checkNotNullParameter(entryList, "entryList");
        getViewBinding().tripDetailChart.setVisibility(8);
        getViewBinding().tripDetailScatterChart.setVisibility(0);
        if (!entryList.isEmpty()) {
            String str = legendYUnit;
            getViewBinding().legendX.setText(str);
            getViewBinding().legendY.setText(str);
            TripDetailPresenter tripDetailPresenter = this.presenter;
            Pair<Float, Float> pair = null;
            if (tripDetailPresenter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                tripDetailPresenter = null;
            }
            this.levels = tripDetailPresenter.getZoomLevels(chartType);
            ScatterDataSet scatterDataSet = new ScatterDataSet(entryList, null);
            int color = ContextCompat.getColor(requireContext(), R.color.appColorPrimary);
            scatterDataSet.setColor(color);
            scatterDataSet.setHighlightEnabled(true);
            scatterDataSet.setDrawVerticalHighlightIndicator(true);
            scatterDataSet.setDrawHorizontalHighlightIndicator(true);
            scatterDataSet.setHighLightColor(color);
            scatterDataSet.setDrawValues(false);
            ScatterChart scatterChart = getViewBinding().tripDetailScatterChart;
            scatterChart.setData(new ScatterData(scatterDataSet));
            MarkerView markerView = new MarkerView(requireContext(), R.layout.view_chart_marker_view);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            float fDpToPx = UtilsKt.dpToPx(contextRequireContext, -7.5f);
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            markerView.setOffset(new MPPointF(fDpToPx, UtilsKt.dpToPx(contextRequireContext2, -7.5f)));
            scatterChart.setMarker(markerView);
            Pair<Float, Float> pair2 = this.levels;
            if (pair2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("levels");
                pair2 = null;
            }
            this.mScaleX = pair2.getFirst().floatValue();
            Pair<Float, Float> pair3 = this.levels;
            if (pair3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("levels");
            } else {
                pair = pair3;
            }
            this.mScaleY = pair.getSecond().floatValue();
            scatterChart.setDoubleTapToZoomEnabled(false);
            scatterChart.setPinchZoom(true);
            scatterChart.getAxisLeft().setEnabled(true);
            scatterChart.getAxisLeft().setAxisMinimum(minYValue);
            scatterChart.getAxisLeft().setAxisMaximum(maxYValue);
            scatterChart.getAxisRight().setEnabled(false);
            scatterChart.getXAxis().setAxisMinimum(-1.5f);
            scatterChart.getXAxis().setAxisMaximum(1.5f);
            scatterChart.getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);
            scatterChart.getXAxis().setDrawGridLines(false);
            scatterChart.getDescription().setEnabled(false);
            scatterChart.setAutoScaleMinMaxEnabled(true);
            scatterChart.setDragEnabled(true);
            scatterChart.getLegend().setEnabled(false);
            setupZoomAxisScatteredChart();
            scatterChart.setOnChartGestureListener(new OnChartGestureListener() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripDetailFragment$setupScatteredChart$1$2
                @Override // com.github.mikephil.charting.listener.OnChartGestureListener
                public void onChartDoubleTapped(MotionEvent me2) {
                }

                @Override // com.github.mikephil.charting.listener.OnChartGestureListener
                public void onChartFling(MotionEvent me1, MotionEvent me2, float velocityX, float velocityY) {
                }

                @Override // com.github.mikephil.charting.listener.OnChartGestureListener
                public void onChartGestureEnd(MotionEvent me2, ChartTouchListener.ChartGesture lastPerformedGesture) {
                }

                @Override // com.github.mikephil.charting.listener.OnChartGestureListener
                public void onChartGestureStart(MotionEvent me2, ChartTouchListener.ChartGesture lastPerformedGesture) {
                }

                @Override // com.github.mikephil.charting.listener.OnChartGestureListener
                public void onChartLongPressed(MotionEvent me2) {
                }

                @Override // com.github.mikephil.charting.listener.OnChartGestureListener
                public void onChartSingleTapped(MotionEvent me2) {
                }

                @Override // com.github.mikephil.charting.listener.OnChartGestureListener
                public void onChartScale(MotionEvent me2, float scaleX, float scaleY) {
                    TripDetailFragment tripDetailFragment = this.this$0;
                    tripDetailFragment.mScaleX = tripDetailFragment.getViewBinding().tripDetailScatterChart.getScaleX();
                    TripDetailFragment tripDetailFragment2 = this.this$0;
                    tripDetailFragment2.mScaleY = tripDetailFragment2.getViewBinding().tripDetailScatterChart.getScaleY();
                    this.this$0.getViewBinding().tripDetailScatterChart.setDrawMarkers(!(((int) this.this$0.getViewBinding().tripDetailScatterChart.getVisibleXRange()) <= this.this$0.drawCirclesThreshold));
                    this.this$0.createNotSelectedPointScatteredChart();
                }

                @Override // com.github.mikephil.charting.listener.OnChartGestureListener
                public void onChartTranslate(MotionEvent me2, float dX, float dY) {
                    this.this$0.createNotSelectedPointScatteredChart();
                }
            });
            getViewBinding().graphAxisZoomIcon.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripDetailFragment$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TripDetailFragment.setupScatteredChart$lambda$1$1(this.f$0, view);
                }
            });
            getViewBinding().graphResetZoomIcon.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripDetailFragment$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TripDetailFragment.setupScatteredChart$lambda$1$2(this.f$0, view);
                }
            });
            scatterChart.invalidate();
            return;
        }
        getViewBinding().tripDetailScatterChart.setNoDataText(getString(R.string.statistics_no_chart_data_available));
        getViewBinding().tripDetailScatterChart.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupScatteredChart$lambda$1$1(TripDetailFragment tripDetailFragment, View view) {
        boolean z;
        if (tripDetailFragment.isZoomX) {
            tripDetailFragment.getViewBinding().graphAxisZoomIcon.setImageResource(R.drawable.ic_zoom_y);
            z = false;
        } else {
            tripDetailFragment.getViewBinding().graphAxisZoomIcon.setImageResource(R.drawable.ic_zoom_x);
            z = true;
        }
        tripDetailFragment.isZoomX = z;
        tripDetailFragment.getViewBinding().tripDetailScatterChart.setScaleXEnabled(tripDetailFragment.isZoomX);
        tripDetailFragment.getViewBinding().tripDetailScatterChart.setScaleYEnabled(!tripDetailFragment.isZoomX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupScatteredChart$lambda$1$2(TripDetailFragment tripDetailFragment, View view) {
        if (tripDetailFragment.getViewBinding().tripDetailScatterChart.isFullyZoomedOut()) {
            return;
        }
        TripDetailPresenter tripDetailPresenter = tripDetailFragment.presenter;
        if (tripDetailPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            tripDetailPresenter = null;
        }
        tripDetailPresenter.resetZoomLevels();
        tripDetailFragment.getViewBinding().tripDetailScatterChart.fitScreen();
        tripDetailFragment.getViewBinding().tripDetailScatterChart.setDrawMarkers(true);
        tripDetailFragment.mScaleX = 1.0f;
        tripDetailFragment.mScaleY = 1.0f;
    }
}
