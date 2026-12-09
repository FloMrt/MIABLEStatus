package com.piaggio.bike.ui.findmybike;

import android.content.Context;
import android.content.DialogInterface;
import android.location.Location;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.appdoit.utils.intent.IntentUtils;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.onesignal.location.internal.common.LocationConstants;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.databinding.FragmentFindMyVespaBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FindMyBikeFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\"B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\tH\u0016J\r\u0010\u0017\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0018J\u0010\u0010\u0019\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010\u001c\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u000fJ\u0018\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/piaggio/bike/ui/findmybike/FindMyBikeFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentFindMyVespaBinding;", "Lcom/google/android/gms/maps/OnMapReadyCallback;", "<init>", "()V", "mapFragment", "Lcom/google/android/gms/maps/SupportMapFragment;", "mGoogleMap", "Lcom/google/android/gms/maps/GoogleMap;", "mFusedLocationProviderClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "presenter", "Lcom/piaggio/bike/ui/findmybike/FindMyBikePresenter;", "myCoordLocation", "Lcom/google/android/gms/maps/model/LatLng;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "onMapReady", "googleMap", "setupViews", "setupViews$app_motoguzziRelease", "setupDateTimeView", "dateTimeFormatted", "", "setupMap", "vehicleLastPosition", "showNavigationDialog", "latitude", "", "longitude", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FindMyBikeFragment extends BaseViewBindingFragment<FragmentFindMyVespaBinding> implements OnMapReadyCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private FusedLocationProviderClient mFusedLocationProviderClient;
    private GoogleMap mGoogleMap;
    private SupportMapFragment mapFragment;
    private LatLng myCoordLocation;
    private FindMyBikePresenter presenter;

    @JvmStatic
    public static final FindMyBikeFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNavigationDialog$lambda$1(DialogInterface dialogInterface, int i) {
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.findmybike.FindMyBikeFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: FindMyBikeFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentFindMyVespaBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentFindMyVespaBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentFindMyVespaBinding;", 0);
        }

        public final FragmentFindMyVespaBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentFindMyVespaBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentFindMyVespaBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public FindMyBikeFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: FindMyBikeFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/findmybike/FindMyBikeFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/findmybike/FindMyBikeFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final FindMyBikeFragment newInstance() {
            return new FindMyBikeFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.presenter = new FindMyBikePresenter(this);
        this.mFusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(requireContext());
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        FindMyBikePresenter findMyBikePresenter = this.presenter;
        if (findMyBikePresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            findMyBikePresenter = null;
        }
        findMyBikePresenter.start$app_motoguzziRelease();
    }

    @Override // com.google.android.gms.maps.OnMapReadyCallback
    public void onMapReady(GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, "googleMap");
        this.mGoogleMap = googleMap;
        googleMap.getUiSettings().setMapToolbarEnabled(false);
        if (ContextCompat.checkSelfPermission(requireContext().getApplicationContext(), LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING) == 0) {
            googleMap.setMyLocationEnabled(true);
            googleMap.getUiSettings().setMyLocationButtonEnabled(true);
        }
        googleMap.setOnMarkerClickListener(new GoogleMap.OnMarkerClickListener() { // from class: com.piaggio.bike.ui.findmybike.FindMyBikeFragment$$ExternalSyntheticLambda2
            @Override // com.google.android.gms.maps.GoogleMap.OnMarkerClickListener
            public final boolean onMarkerClick(Marker marker) {
                return FindMyBikeFragment.onMapReady$lambda$0(this.f$0, marker);
            }
        });
        FindMyBikePresenter findMyBikePresenter = this.presenter;
        if (findMyBikePresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            findMyBikePresenter = null;
        }
        findMyBikePresenter.onMapReady$app_motoguzziRelease();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onMapReady$lambda$0(FindMyBikeFragment findMyBikeFragment, Marker marker) {
        Intrinsics.checkNotNullParameter(marker, "marker");
        findMyBikeFragment.showNavigationDialog(marker.getPosition().latitude, marker.getPosition().longitude);
        return true;
    }

    public final void setupViews$app_motoguzziRelease() {
        if (this.mapFragment == null) {
            SupportMapFragment supportMapFragmentNewInstance = SupportMapFragment.newInstance();
            getChildFragmentManager().beginTransaction().replace(R.id.container, supportMapFragmentNewInstance).commit();
            supportMapFragmentNewInstance.getMapAsync(this);
            this.mapFragment = supportMapFragmentNewInstance;
        }
        getViewBinding().findMyVespaSavedPositionDate.setVisibility(8);
    }

    public final void setupDateTimeView(String dateTimeFormatted) {
        getViewBinding().findMyVespaSavedPositionDate.setVisibility(0);
        getViewBinding().findMyVespaSavedPositionDate.setText(dateTimeFormatted);
    }

    public final void setupMap(final LatLng vehicleLastPosition) {
        Task<Location> lastLocation;
        if (vehicleLastPosition == null || ContextCompat.checkSelfPermission(requireContext().getApplicationContext(), LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING) != 0) {
            return;
        }
        MarkerOptions markerOptions = new MarkerOptions();
        markerOptions.position(vehicleLastPosition);
        markerOptions.icon(BitmapDescriptorFactory.fromResource(R.drawable.ic_find_my_bike_pin));
        markerOptions.title(getString(R.string.find_my_vespa_marker_title));
        GoogleMap googleMap = this.mGoogleMap;
        if (googleMap != null) {
            googleMap.clear();
        }
        GoogleMap googleMap2 = this.mGoogleMap;
        if (googleMap2 != null) {
            googleMap2.animateCamera(CameraUpdateFactory.newLatLngZoom(vehicleLastPosition, 14.0f));
        }
        FusedLocationProviderClient fusedLocationProviderClient = this.mFusedLocationProviderClient;
        if (fusedLocationProviderClient != null && (lastLocation = fusedLocationProviderClient.getLastLocation()) != null) {
            final Function1 function1 = new Function1() { // from class: com.piaggio.bike.ui.findmybike.FindMyBikeFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FindMyBikeFragment.setupMap$lambda$0(this.f$0, vehicleLastPosition, (Location) obj);
                }
            };
            lastLocation.addOnSuccessListener(new OnSuccessListener() { // from class: com.piaggio.bike.ui.findmybike.FindMyBikeFragment$$ExternalSyntheticLambda4
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    function1.invoke(obj);
                }
            });
        }
        GoogleMap googleMap3 = this.mGoogleMap;
        if (googleMap3 != null) {
            googleMap3.addMarker(markerOptions);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupMap$lambda$0(FindMyBikeFragment findMyBikeFragment, LatLng latLng, Location location) {
        if (location != null) {
            findMyBikeFragment.myCoordLocation = new LatLng(location.getLatitude(), location.getLongitude());
            LatLngBounds.Builder builder = LatLngBounds.builder();
            if (builder != null) {
                builder.include(latLng);
                LatLng latLng2 = findMyBikeFragment.myCoordLocation;
                if (latLng2 != null) {
                    builder.include(latLng2);
                }
                LatLngBounds latLngBoundsBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(latLngBoundsBuild, "build(...)");
                GoogleMap googleMap = findMyBikeFragment.mGoogleMap;
                if (googleMap != null) {
                    googleMap.animateCamera(CameraUpdateFactory.newLatLngBounds(latLngBoundsBuild, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION));
                }
            } else {
                GoogleMap googleMap2 = findMyBikeFragment.mGoogleMap;
                if (googleMap2 != null) {
                    googleMap2.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, 14.0f));
                }
            }
        } else {
            GoogleMap googleMap3 = findMyBikeFragment.mGoogleMap;
            if (googleMap3 != null) {
                googleMap3.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, 14.0f));
            }
        }
        return Unit.INSTANCE;
    }

    private final void showNavigationDialog(final double latitude, final double longitude) {
        new MaterialAlertDialogBuilder(requireContext()).setTitle(R.string.find_my_vespa_marker_popup_title).setMessage(R.string.find_my_vespa_marker_popup_subtitle).setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.findmybike.FindMyBikeFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                FindMyBikeFragment.showNavigationDialog$lambda$0(this.f$0, latitude, longitude, dialogInterface, i);
            }
        }).setNegativeButton(R.string.no, new DialogInterface.OnClickListener() { // from class: com.piaggio.bike.ui.findmybike.FindMyBikeFragment$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                FindMyBikeFragment.showNavigationDialog$lambda$1(dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNavigationDialog$lambda$0(FindMyBikeFragment findMyBikeFragment, double d, double d2, DialogInterface dialogInterface, int i) {
        IntentUtils intentUtils = IntentUtils.INSTANCE;
        Context contextRequireContext = findMyBikeFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        intentUtils.openDirections(contextRequireContext, d, d2);
    }
}
