package com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.BundleKt;
import com.appdoit.utils.UtilsKt;
import com.appdoit.utils.network.NetworkUtilsKt;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.PolylineOptions;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.database.entities.Activity;
import com.piaggio.bike.databinding.FragmentTripBinding;
import com.piaggio.bike.databinding.FragmentTripListItemBinding;
import com.piaggio.bike.ui.commons.DialogsKt;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: TripFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0003*+,B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\rH\u0016J\u0012\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0002J\b\u0010\u0013\u001a\u00020\u000fH\u0016J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u000fH\u0016J\b\u0010\u0018\u001a\u00020\u000fH\u0016J\b\u0010\u0019\u001a\u00020\u000fH\u0016J\b\u0010\u001a\u001a\u00020\u000fH\u0016J\b\u0010\u001b\u001a\u00020\u000fH\u0016J\b\u0010\u001c\u001a\u00020\u000fH\u0002J\b\u0010\u001d\u001a\u00020\u000fH\u0002J\u0016\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"J\u0014\u0010#\u001a\u00020\u000f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%J\u0006\u0010'\u001a\u00020\u000fJ\u000e\u0010(\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020)R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentTripBinding;", "Lcom/google/android/gms/maps/OnMapReadyCallback;", "<init>", "()V", "mListener", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripFragment$Listener;", "presenter", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripPresenter;", "mMapFragment", "Lcom/google/android/gms/maps/SupportMapFragment;", "mGoogleMap", "Lcom/google/android/gms/maps/GoogleMap;", "bindView", "", "onMapReady", "googleMap", "setupMap", "onDestroyView", "onAttach", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "onDetach", "onResume", "onPause", "onStart", "onStop", "showProgressBar", "dismissProgressBar", "drawMapPolyline", "polylineOptions", "Lcom/google/android/gms/maps/model/PolylineOptions;", "latLngBounds", "Lcom/google/android/gms/maps/model/LatLngBounds;", "drawItems", "itemList", "", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripFragment$Item;", "onDataLoaded", "showNoDataLabel", "", "Listener", "Companion", "Item", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TripFragment extends BaseViewBindingFragment<FragmentTripBinding> implements OnMapReadyCallback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String EXTRA_KEY_ACTIVITY = "activity";
    private GoogleMap mGoogleMap;
    private Listener mListener;
    private SupportMapFragment mMapFragment;
    private TripPresenter presenter;

    /* JADX INFO: compiled from: TripFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripFragment$Listener;", "", "onOpenTripDetail", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Listener {
        void onOpenTripDetail();
    }

    @JvmStatic
    public static final TripFragment newInstance(Activity activity) {
        return INSTANCE.newInstance(activity);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: TripFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentTripBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentTripBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentTripBinding;", 0);
        }

        public final FragmentTripBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentTripBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentTripBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public TripFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: TripFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripFragment$Companion;", "", "<init>", "()V", "EXTRA_KEY_ACTIVITY", "", "newInstance", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripFragment;", TripFragment.EXTRA_KEY_ACTIVITY, "Lcom/piaggio/bike/database/entities/Activity;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final TripFragment newInstance(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            TripFragment tripFragment = new TripFragment();
            tripFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(TripFragment.EXTRA_KEY_ACTIVITY, activity)));
            return tripFragment;
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        Bundle arguments = getArguments();
        TripPresenter tripPresenter = null;
        Serializable serializable = arguments != null ? arguments.getSerializable(EXTRA_KEY_ACTIVITY) : null;
        Activity activity = serializable instanceof Activity ? (Activity) serializable : null;
        if (activity == null) {
            throw new IllegalArgumentException("activity cannot be null");
        }
        this.presenter = new TripPresenter(this, activity);
        getViewBinding().tripDetailButton.setVisibility(8);
        getViewBinding().tripDetailButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TripFragment.bindView$lambda$0(this.f$0, view);
            }
        });
        showProgressBar();
        SupportMapFragment supportMapFragmentNewInstance = SupportMapFragment.newInstance();
        getChildFragmentManager().beginTransaction().replace(R.id.tripMap, supportMapFragmentNewInstance).commit();
        this.mMapFragment = supportMapFragmentNewInstance;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (NetworkUtilsKt.hasConnectivity(contextRequireContext)) {
            SupportMapFragment supportMapFragment = this.mMapFragment;
            if (supportMapFragment != null) {
                supportMapFragment.getMapAsync(this);
                return;
            }
            return;
        }
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        DialogsKt.showToast$default(contextRequireContext2, R.string.error_network_no_connectivity, 0, 2, (Object) null);
        TripPresenter tripPresenter2 = this.presenter;
        if (tripPresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        } else {
            tripPresenter = tripPresenter2;
        }
        tripPresenter.onMapReady();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$0(TripFragment tripFragment, View view) {
        Listener listener = tripFragment.mListener;
        if (listener != null) {
            listener.onOpenTripDetail();
        }
    }

    @Override // com.google.android.gms.maps.OnMapReadyCallback
    public void onMapReady(final GoogleMap googleMap) {
        Intrinsics.checkNotNullParameter(googleMap, "googleMap");
        this.mGoogleMap = googleMap;
        googleMap.setOnMapLoadedCallback(new GoogleMap.OnMapLoadedCallback() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.activities.trip.TripFragment$$ExternalSyntheticLambda0
            @Override // com.google.android.gms.maps.GoogleMap.OnMapLoadedCallback
            public final void onMapLoaded() {
                this.f$0.setupMap(googleMap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupMap(GoogleMap googleMap) {
        if (googleMap != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            googleMap.setPadding(0, 0, 0, (int) UtilsKt.dpToPx(contextRequireContext, 18));
            googleMap.getUiSettings().setTiltGesturesEnabled(true);
            googleMap.getUiSettings().setMapToolbarEnabled(true);
            googleMap.getUiSettings().setRotateGesturesEnabled(true);
        }
        TripPresenter tripPresenter = this.presenter;
        if (tripPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            tripPresenter = null;
        }
        tripPresenter.onMapReady();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        SupportMapFragment supportMapFragment = this.mMapFragment;
        if (supportMapFragment != null) {
            supportMapFragment.onDestroyView();
        }
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.mListener = context instanceof Listener ? (Listener) context : null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        this.mListener = null;
        super.onDetach();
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

    private final void showProgressBar() {
        getViewBinding().waitProgressBar.setVisibility(0);
    }

    private final void dismissProgressBar() {
        getViewBinding().waitProgressBar.setVisibility(8);
    }

    public final void drawMapPolyline(PolylineOptions polylineOptions, LatLngBounds latLngBounds) {
        Intrinsics.checkNotNullParameter(polylineOptions, "polylineOptions");
        Intrinsics.checkNotNullParameter(latLngBounds, "latLngBounds");
        GoogleMap googleMap = this.mGoogleMap;
        if (googleMap != null) {
            googleMap.addPolyline(polylineOptions);
            googleMap.moveCamera(CameraUpdateFactory.newLatLngBounds(latLngBounds, 48));
            getViewBinding().tripDetailButton.setVisibility(0);
        }
    }

    public final void drawItems(List<Item> itemList) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        getViewBinding().tripItemsContainer.removeAllViews();
        for (Item item : itemList) {
            LayoutInflater layoutInflater = getLayoutInflater();
            View view = getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            FragmentTripListItemBinding fragmentTripListItemBindingInflate = FragmentTripListItemBinding.inflate(layoutInflater, (ViewGroup) view, false);
            Intrinsics.checkNotNullExpressionValue(fragmentTripListItemBindingInflate, "inflate(...)");
            fragmentTripListItemBindingInflate.tripItemIcon.setImageResource(item.getIconResId());
            fragmentTripListItemBindingInflate.tripItemTitle.setText(item.getTitle());
            fragmentTripListItemBindingInflate.tripItemDescription.setText(item.getDescription());
            getViewBinding().tripItemsContainer.addView(fragmentTripListItemBindingInflate.getRoot());
        }
    }

    public final void onDataLoaded() {
        dismissProgressBar();
    }

    public final void showNoDataLabel(boolean showNoDataLabel) {
        getViewBinding().tripNoDataLabel.setVisibility(showNoDataLabel ? 0 : 8);
        if (!DataManager.INSTANCE.isChineseUser()) {
            getViewBinding().tripNoDataMapAvailablePlaceholder.setVisibility(showNoDataLabel ? 0 : 8);
            getViewBinding().tripNoGPSTrackingLabel.setVisibility(8);
        } else {
            getViewBinding().tripNoDataMapAvailablePlaceholder.setVisibility(0);
            getViewBinding().tripNoGPSTrackingLabel.setVisibility(0);
            getViewBinding().tripNoDataLabel.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: TripFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/activities/trip/TripFragment$Item;", "", "title", "", "description", "iconResId", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getIconResId", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Item {
        private final String description;
        private final int iconResId;
        private final String title;

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = item.title;
            }
            if ((i2 & 2) != 0) {
                str2 = item.description;
            }
            if ((i2 & 4) != 0) {
                i = item.iconResId;
            }
            return item.copy(str, str2, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getIconResId() {
            return this.iconResId;
        }

        public final Item copy(String title, String description, int iconResId) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            return new Item(title, description, iconResId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.title, item.title) && Intrinsics.areEqual(this.description, item.description) && this.iconResId == item.iconResId;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.iconResId);
        }

        public String toString() {
            return "Item(title=" + this.title + ", description=" + this.description + ", iconResId=" + this.iconResId + Constants.CLOSER;
        }

        public Item(String title, String description, int i) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            this.title = title;
            this.description = description;
            this.iconResId = i;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getIconResId() {
            return this.iconResId;
        }
    }
}
