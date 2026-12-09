package com.piaggio.bike.ui.service;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import com.appdoit.utils.resources.XRResourcesUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.data.entities.ServiceProgram;
import com.piaggio.bike.data.model.Dealer;
import com.piaggio.bike.database.entities.Service;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.databinding.FragmentServiceBinding;
import com.piaggio.bike.databinding.FragmentServiceListItemBinding;
import com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorActivity;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: ServiceFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000256B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\"\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0017J/\u0010\u001c\u001a\u00020\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!H\u0000¢\u0006\u0002\b$J\u001a\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u001f2\b\u0010'\u001a\u0004\u0018\u00010#H\u0002J\u0015\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020\"H\u0000¢\u0006\u0002\b*J\u0015\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u0018H\u0000¢\u0006\u0002\b-J\u001d\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\"2\u0006\u00100\u001a\u00020\"H\u0000¢\u0006\u0002\b1J\u0017\u00102\u001a\u00020\r2\b\u00103\u001a\u0004\u0018\u00010\"H\u0000¢\u0006\u0002\b4R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/piaggio/bike/ui/service/ServiceFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentServiceBinding;", "<init>", "()V", "mListener", "Lcom/piaggio/bike/ui/service/ServiceFragment$Listener;", "presenter", "Lcom/piaggio/bike/ui/service/ServicePresenter;", "serviceExecutionServiceDateFormatter", "Ljava/text/DateFormat;", "kotlin.jvm.PlatformType", "onViewCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onAttach", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "updateList", "serviceProgramList", "", "Lcom/piaggio/bike/data/entities/ServiceProgram;", "serviceStatus", "", "", "Lcom/piaggio/bike/database/entities/Service;", "updateList$app_motoguzziRelease", "addServiceItemView", "serviceProgram", "service", "updateVehicleData", "vehicleName", "updateVehicleData$app_motoguzziRelease", "updateOperationsCount", "count", "updateOperationsCount$app_motoguzziRelease", "updateFavouriteDealer", "dealerName", "dealerAddress", "updateFavouriteDealer$app_motoguzziRelease", "updateNextService", "nextService", "updateNextService$app_motoguzziRelease", "Listener", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ServiceFragment extends BaseViewBindingFragment<FragmentServiceBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String KEY_VEHICLE = "vehicle";
    private Listener mListener;
    private ServicePresenter presenter;
    private final DateFormat serviceExecutionServiceDateFormatter;

    /* JADX INFO: compiled from: ServiceFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/service/ServiceFragment$Listener;", "", "onServiceClick", "", "serviceProgram", "Lcom/piaggio/bike/data/entities/ServiceProgram;", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Listener {
        void onServiceClick(ServiceProgram serviceProgram, Vehicle vehicle);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.service.ServiceFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: ServiceFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentServiceBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentServiceBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentServiceBinding;", 0);
        }

        public final FragmentServiceBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentServiceBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentServiceBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public ServiceFragment() {
        super(AnonymousClass1.INSTANCE);
        this.serviceExecutionServiceDateFormatter = DateFormat.getDateInstance(2);
    }

    /* JADX INFO: compiled from: ServiceFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/service/ServiceFragment$Companion;", "", "<init>", "()V", "KEY_VEHICLE", "", "newInstance", "Lcom/piaggio/bike/ui/service/ServiceFragment;", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ServiceFragment newInstance(Vehicle vehicle) {
            Intrinsics.checkNotNullParameter(vehicle, "vehicle");
            Bundle bundle = new Bundle();
            bundle.putSerializable("vehicle", vehicle);
            ServiceFragment serviceFragment = new ServiceFragment();
            serviceFragment.setArguments(bundle);
            return serviceFragment;
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("vehicle") : null;
        Vehicle vehicle = serializable instanceof Vehicle ? (Vehicle) serializable : null;
        if (vehicle == null) {
            throw new IllegalArgumentException("Argument for key vehicle cannot be null");
        }
        ServicePresenter servicePresenter = new ServicePresenter(this, vehicle);
        this.presenter = servicePresenter;
        servicePresenter.start();
        FirebaseAnalytics firebaseAnalytics = getFirebaseAnalytics();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        PiaggioAnalyticsKt.setScreen(firebaseAnalytics, fragmentActivityRequireActivity, "services");
        getViewBinding().serviceServicesAddFavouriteGarage.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.service.ServiceFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ServiceFragment.onViewCreated$lambda$0(this.f$0, view2);
            }
        });
        getViewBinding().serviceServicesFavouriteGarage.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.service.ServiceFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ServiceFragment.onViewCreated$lambda$1(this.f$0, view2);
            }
        });
        Drawable drawable = AppCompatResources.getDrawable(requireContext(), R.drawable.ic_favourite_gray);
        Intrinsics.checkNotNull(drawable);
        DrawableCompat.setTint(drawable, ContextCompat.getColor(requireContext(), R.color.appColorAccent));
        getViewBinding().serviceServicesFavouriteGarage.serviceItemLeftIcon.setImageDrawable(drawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(ServiceFragment serviceFragment, View view) {
        DealerLocatorActivity.INSTANCE.startForResultSetPreferredDealer(serviceFragment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(ServiceFragment serviceFragment, View view) {
        DealerLocatorActivity.INSTANCE.startForResultSetPreferredDealer(serviceFragment);
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ServicePresenter servicePresenter = this.presenter;
        if (servicePresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            servicePresenter = null;
        }
        servicePresenter.stop();
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Listener listener = context instanceof Listener ? (Listener) context : null;
        if (listener != null) {
            this.mListener = listener;
            return;
        }
        throw new IllegalStateException("Activity " + context + " must implement " + Listener.class.getName());
    }

    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 44523 && resultCode == -1) {
            ServicePresenter servicePresenter = null;
            Serializable serializableExtra = data != null ? data.getSerializableExtra(DealerLocatorActivity.RESULT_EXTRA_DEALER) : null;
            Dealer dealer = serializableExtra instanceof Dealer ? (Dealer) serializableExtra : null;
            if (dealer != null) {
                ServicePresenter servicePresenter2 = this.presenter;
                if (servicePresenter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                } else {
                    servicePresenter = servicePresenter2;
                }
                servicePresenter.setDealerAsFavourite(dealer);
            }
        }
    }

    public final void updateList$app_motoguzziRelease(List<ServiceProgram> serviceProgramList, Map<String, Service> serviceStatus) {
        Intrinsics.checkNotNullParameter(serviceProgramList, "serviceProgramList");
        Intrinsics.checkNotNullParameter(serviceStatus, "serviceStatus");
        getViewBinding().serviceServicesContainer.removeAllViews();
        for (ServiceProgram serviceProgram : serviceProgramList) {
            addServiceItemView(serviceProgram, serviceStatus.get(serviceProgram.getId()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x00cb  */
    private final void addServiceItemView(final ServiceProgram serviceProgram, Service service) {
        String stringResourceByName;
        FragmentServiceListItemBinding fragmentServiceListItemBindingInflate = FragmentServiceListItemBinding.inflate(getLayoutInflater(), getViewBinding().serviceServicesContainer, false);
        fragmentServiceListItemBindingInflate.serviceItemLeftIcon.setImageResource(R.drawable.ic_maintenance);
        if (service != null) {
            String strValueOf = String.valueOf(service.getOperationsAsSet().size());
            fragmentServiceListItemBindingInflate.serviceItemRightIcon.setImageResource(R.drawable.ic_checkmark_grey);
            fragmentServiceListItemBindingInflate.serviceItemInfo.setText(getString(R.string.service_service_plan_done_interventions, strValueOf, String.valueOf(serviceProgram.getInterventionList().size())));
            fragmentServiceListItemBindingInflate.serviceItemDescription.setText(this.serviceExecutionServiceDateFormatter.format(Long.valueOf(service.getDate())));
        } else {
            fragmentServiceListItemBindingInflate.serviceItemInfo.setText(getString(R.string.service_service_plan_todo_interventions, String.valueOf(serviceProgram.getInterventionList().size())));
            fragmentServiceListItemBindingInflate.serviceItemDescription.setText(getString(R.string.service_service_plan_not_executed));
        }
        Double doubleOrNull = StringsKt.toDoubleOrNull(serviceProgram.getTitle());
        if (doubleOrNull != null) {
            stringResourceByName = ((int) DataManager.INSTANCE.getVehicleDataManager().distanceFromMetricToCurrentUnit(doubleOrNull.doubleValue())) + " " + DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol();
            if (stringResourceByName == null) {
                XRResourcesUtils xRResourcesUtils = XRResourcesUtils.INSTANCE;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                stringResourceByName = xRResourcesUtils.getStringResourceByName(contextRequireContext, serviceProgram.getId(), serviceProgram.getId());
            }
        } else {
            XRResourcesUtils xRResourcesUtils2 = XRResourcesUtils.INSTANCE;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            stringResourceByName = xRResourcesUtils2.getStringResourceByName(contextRequireContext2, serviceProgram.getId(), serviceProgram.getId());
        }
        fragmentServiceListItemBindingInflate.serviceItemTitle.setText(stringResourceByName);
        fragmentServiceListItemBindingInflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.service.ServiceFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ServiceFragment.addServiceItemView$lambda$0$2(this.f$0, serviceProgram, view);
            }
        });
        getViewBinding().serviceServicesContainer.addView(fragmentServiceListItemBindingInflate.getRoot());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addServiceItemView$lambda$0$2(ServiceFragment serviceFragment, ServiceProgram serviceProgram, View view) {
        Listener listener = serviceFragment.mListener;
        ServicePresenter servicePresenter = null;
        if (listener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mListener");
            listener = null;
        }
        ServicePresenter servicePresenter2 = serviceFragment.presenter;
        if (servicePresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        } else {
            servicePresenter = servicePresenter2;
        }
        listener.onServiceClick(serviceProgram, servicePresenter.getVehicle());
    }

    public final void updateVehicleData$app_motoguzziRelease(String vehicleName) {
        Intrinsics.checkNotNullParameter(vehicleName, "vehicleName");
        getViewBinding().serviceVehicleName.setText(vehicleName);
    }

    public final void updateOperationsCount$app_motoguzziRelease(int count) {
        getViewBinding().serviceInterventionsCount.setText(String.valueOf(count));
    }

    public final void updateFavouriteDealer$app_motoguzziRelease(String dealerName, String dealerAddress) {
        Intrinsics.checkNotNullParameter(dealerName, "dealerName");
        Intrinsics.checkNotNullParameter(dealerAddress, "dealerAddress");
        getViewBinding().serviceServicesFavouriteGarage.getRoot().setVisibility(0);
        getViewBinding().serviceServicesAddFavouriteGarage.setVisibility(8);
        getViewBinding().serviceServicesFavouriteGarage.serviceItemTitle.setText(dealerName);
        getViewBinding().serviceServicesFavouriteGarage.serviceItemDescription.setText(dealerAddress);
    }

    public final void updateNextService$app_motoguzziRelease(String nextService) {
        if (nextService != null) {
            getViewBinding().serviceNextService.setText(nextService);
        } else {
            getViewBinding().serviceNextServiceBox.setVisibility(8);
            getViewBinding().serviceBoxSeparator.setVisibility(8);
        }
    }
}
