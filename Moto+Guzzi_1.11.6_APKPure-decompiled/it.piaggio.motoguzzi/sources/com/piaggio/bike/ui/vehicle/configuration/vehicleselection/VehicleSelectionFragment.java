package com.piaggio.bike.ui.vehicle.configuration.vehicleselection;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.databinding.FragmentVehicleListSelectionBinding;
import com.piaggio.bike.ui.vehicle.configuration.vehicleselection.adapter.VehicleSelectionAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: VehicleSelectionFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002&'B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000fH\u0002J\b\u0010\u0015\u001a\u00020\u000fH\u0002J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u000fH\u0016J\u0016\u0010\u001a\u001a\u00020\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0016J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\rH\u0016J\b\u0010#\u001a\u00020\u000fH\u0014J\b\u0010$\u001a\u00020\u000fH\u0014J\b\u0010%\u001a\u00020\u000fH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/vehicleselection/VehicleSelectionFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentVehicleListSelectionBinding;", "Lcom/piaggio/bike/ui/vehicle/configuration/vehicleselection/VehicleSelectionView;", "<init>", "()V", "mPresenter", "Lcom/piaggio/bike/ui/vehicle/configuration/vehicleselection/VehicleSelectionPresenter;", "mAdapter", "Lcom/piaggio/bike/ui/vehicle/configuration/vehicleselection/adapter/VehicleSelectionAdapter;", "mOnFragmentListener", "Lcom/piaggio/bike/ui/vehicle/configuration/vehicleselection/VehicleSelectionFragment$OnFragmentInterface;", "mVehicleModelSelected", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "onViewCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "initView", "initData", "onAttach", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "onDetach", "showVehicleModels", "vehicleModelList", "", "updateSelectedItem", "oldItemPosition", "", "newSelectedPosition", "onSubmit", "vehicleModel", "onAllPMP3PermissionsRequested", "onAllPMP2PermissionsRequested", "onNotificationAccessGranted", "Companion", "OnFragmentInterface", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleSelectionFragment extends BaseViewBindingFragment<FragmentVehicleListSelectionBinding> implements VehicleSelectionView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private VehicleSelectionAdapter mAdapter;
    private OnFragmentInterface mOnFragmentListener;
    private VehicleSelectionPresenter mPresenter;
    private VehicleModel mVehicleModelSelected;

    /* JADX INFO: compiled from: VehicleSelectionFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/vehicleselection/VehicleSelectionFragment$OnFragmentInterface;", "", "onVehicleSelected", "", "vehicleModel", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnFragmentInterface {
        void onVehicleSelected(VehicleModel vehicleModel);
    }

    @JvmStatic
    public static final VehicleSelectionFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.configuration.vehicleselection.VehicleSelectionFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: VehicleSelectionFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentVehicleListSelectionBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentVehicleListSelectionBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentVehicleListSelectionBinding;", 0);
        }

        public final FragmentVehicleListSelectionBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentVehicleListSelectionBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentVehicleListSelectionBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public VehicleSelectionFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: VehicleSelectionFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/configuration/vehicleselection/VehicleSelectionFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/vehicle/configuration/vehicleselection/VehicleSelectionFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final VehicleSelectionFragment newInstance() {
            return new VehicleSelectionFragment();
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.mPresenter = new VehicleSelectionPresenter(this);
        initView();
        initData();
    }

    private final void initView() {
        RecyclerView recyclerView = getViewBinding().recyclerView;
        VehicleSelectionAdapter vehicleSelectionAdapter = new VehicleSelectionAdapter(new Function1() { // from class: com.piaggio.bike.ui.vehicle.configuration.vehicleselection.VehicleSelectionFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VehicleSelectionFragment.initView$lambda$0$0(this.f$0, ((Integer) obj).intValue());
            }
        });
        this.mAdapter = vehicleSelectionAdapter;
        recyclerView.setAdapter(vehicleSelectionAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.addItemDecoration(new DividerItemDecoration(recyclerView.getContext(), 1));
        getViewBinding().vehiclePairingSaveButtonSave.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.configuration.vehicleselection.VehicleSelectionFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VehicleSelectionFragment.initView$lambda$1(this.f$0, view);
            }
        });
        getViewBinding().vehiclePairingVehicleNotInList.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.configuration.vehicleselection.VehicleSelectionFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VehicleSelectionFragment.initView$lambda$2(this.f$0, view);
            }
        });
        getViewBinding().vehiclePairingSaveButtonSave.setEnabled(false);
        getViewBinding().vehiclePairingSaveButtonSave.setClickable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$0$0(VehicleSelectionFragment vehicleSelectionFragment, int i) {
        VehicleSelectionPresenter vehicleSelectionPresenter = vehicleSelectionFragment.mPresenter;
        if (vehicleSelectionPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            vehicleSelectionPresenter = null;
        }
        vehicleSelectionPresenter.onClickItem(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(VehicleSelectionFragment vehicleSelectionFragment, View view) {
        VehicleSelectionPresenter vehicleSelectionPresenter = vehicleSelectionFragment.mPresenter;
        if (vehicleSelectionPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            vehicleSelectionPresenter = null;
        }
        vehicleSelectionPresenter.onSubmit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(VehicleSelectionFragment vehicleSelectionFragment, View view) {
        OnFragmentInterface onFragmentInterface = vehicleSelectionFragment.mOnFragmentListener;
        if (onFragmentInterface != null) {
            onFragmentInterface.onVehicleSelected(null);
        }
    }

    private final void initData() {
        VehicleSelectionPresenter vehicleSelectionPresenter = this.mPresenter;
        if (vehicleSelectionPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            vehicleSelectionPresenter = null;
        }
        vehicleSelectionPresenter.init();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof OnFragmentInterface) {
            this.mOnFragmentListener = (OnFragmentInterface) context;
            return;
        }
        throw new RuntimeException(context + " must implement " + OnFragmentInterface.class.getName());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.mOnFragmentListener = null;
    }

    @Override // com.piaggio.bike.ui.vehicle.configuration.vehicleselection.VehicleSelectionView
    public void showVehicleModels(List<VehicleModel> vehicleModelList) {
        Intrinsics.checkNotNullParameter(vehicleModelList, "vehicleModelList");
        VehicleSelectionAdapter vehicleSelectionAdapter = this.mAdapter;
        if (vehicleSelectionAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            vehicleSelectionAdapter = null;
        }
        vehicleSelectionAdapter.addAll(vehicleModelList);
    }

    @Override // com.piaggio.bike.ui.vehicle.configuration.vehicleselection.VehicleSelectionView
    public void updateSelectedItem(int oldItemPosition, int newSelectedPosition) {
        VehicleSelectionAdapter vehicleSelectionAdapter = this.mAdapter;
        VehicleSelectionAdapter vehicleSelectionAdapter2 = null;
        if (vehicleSelectionAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            vehicleSelectionAdapter = null;
        }
        vehicleSelectionAdapter.setSelectedItemPosition(newSelectedPosition);
        if (oldItemPosition != -1) {
            VehicleSelectionAdapter vehicleSelectionAdapter3 = this.mAdapter;
            if (vehicleSelectionAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                vehicleSelectionAdapter3 = null;
            }
            vehicleSelectionAdapter3.notifyItemChanged(oldItemPosition, 111);
        }
        if (newSelectedPosition != -1) {
            VehicleSelectionAdapter vehicleSelectionAdapter4 = this.mAdapter;
            if (vehicleSelectionAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                vehicleSelectionAdapter2 = vehicleSelectionAdapter4;
            }
            vehicleSelectionAdapter2.notifyItemChanged(newSelectedPosition, 111);
        }
        getViewBinding().vehiclePairingSaveButtonSave.setEnabled(true);
        getViewBinding().vehiclePairingSaveButtonSave.setClickable(true);
    }

    @Override // com.piaggio.bike.ui.vehicle.configuration.vehicleselection.VehicleSelectionView
    public void onSubmit(VehicleModel vehicleModel) {
        Intrinsics.checkNotNullParameter(vehicleModel, "vehicleModel");
        this.mVehicleModelSelected = vehicleModel;
        BaseFragment.requestAllPermissions$default(this, vehicleModel.getDashboardModel(), null, 2, null);
    }

    @Override // com.piaggio.bike.base.BaseFragment
    protected void onAllPMP3PermissionsRequested() {
        super.onAllPMP3PermissionsRequested();
        tryDisplayNotificationAccessMessage();
    }

    @Override // com.piaggio.bike.base.BaseFragment
    protected void onAllPMP2PermissionsRequested() {
        OnFragmentInterface onFragmentInterface;
        super.onAllPMP2PermissionsRequested();
        VehicleModel vehicleModel = this.mVehicleModelSelected;
        if (vehicleModel == null || (onFragmentInterface = this.mOnFragmentListener) == null) {
            return;
        }
        onFragmentInterface.onVehicleSelected(vehicleModel);
    }

    @Override // com.piaggio.bike.base.BaseFragment
    protected void onNotificationAccessGranted() {
        OnFragmentInterface onFragmentInterface;
        super.onNotificationAccessGranted();
        VehicleModel vehicleModel = this.mVehicleModelSelected;
        if (vehicleModel == null || (onFragmentInterface = this.mOnFragmentListener) == null) {
            return;
        }
        onFragmentInterface.onVehicleSelected(vehicleModel);
    }
}
