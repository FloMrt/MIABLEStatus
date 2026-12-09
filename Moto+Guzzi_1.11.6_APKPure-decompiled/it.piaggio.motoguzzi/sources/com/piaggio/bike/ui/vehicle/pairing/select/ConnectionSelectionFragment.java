package com.piaggio.bike.ui.vehicle.pairing.select;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.databinding.FragmentVehiclePairingSelectionBinding;
import com.piaggio.bike.databinding.FragmentVehiclePairingSelectionItemBinding;
import com.piaggio.bike.ui.vehicle.pairing.PairingActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: ConnectionSelectionFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\"#$%B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\fH\u0016J\r\u0010\u0016\u001a\u00020\fH\u0000¢\u0006\u0002\b\u0017J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002J\b\u0010\u001f\u001a\u00020\fH\u0014J\b\u0010 \u001a\u00020\fH\u0014J\b\u0010!\u001a\u00020\fH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00060\bR\u00020\u0000X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/pairing/select/ConnectionSelectionFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentVehiclePairingSelectionBinding;", "<init>", "()V", "presenter", "Lcom/piaggio/bike/ui/vehicle/pairing/select/ConnectionSelectionPresenter;", "adapter", "Lcom/piaggio/bike/ui/vehicle/pairing/select/ConnectionSelectionFragment$VehicleSelectionAdapter;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/piaggio/bike/ui/vehicle/pairing/select/ConnectionSelectionFragment$OnFragmentInterface;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "onAttach", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "onDetach", "setupViews", "setupViews$app_motoguzziRelease", "setupConfirmButton", "itemClicked", "", "mVehicleModelSelected", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "onVehicleSelected", "vehicle", "onAllPMP3PermissionsRequested", "onAllPMP2PermissionsRequested", "onNotificationAccessGranted", "OnFragmentInterface", "VehicleSelectionInterface", "Companion", "VehicleSelectionAdapter", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ConnectionSelectionFragment extends BaseViewBindingFragment<FragmentVehiclePairingSelectionBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private VehicleSelectionAdapter adapter;
    private OnFragmentInterface listener;
    private VehicleModel mVehicleModelSelected;
    private ConnectionSelectionPresenter presenter;

    /* JADX INFO: compiled from: ConnectionSelectionFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/pairing/select/ConnectionSelectionFragment$OnFragmentInterface;", "", "onVehicleSelected", "", "vehicleModel", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnFragmentInterface {
        void onVehicleSelected(VehicleModel vehicleModel);
    }

    /* JADX INFO: compiled from: ConnectionSelectionFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/pairing/select/ConnectionSelectionFragment$VehicleSelectionInterface;", "", "onItemSelected", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface VehicleSelectionInterface {
        void onItemSelected();
    }

    @JvmStatic
    public static final ConnectionSelectionFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.pairing.select.ConnectionSelectionFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConnectionSelectionFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentVehiclePairingSelectionBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentVehiclePairingSelectionBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentVehiclePairingSelectionBinding;", 0);
        }

        public final FragmentVehiclePairingSelectionBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentVehiclePairingSelectionBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentVehiclePairingSelectionBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public ConnectionSelectionFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: ConnectionSelectionFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/pairing/select/ConnectionSelectionFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/vehicle/pairing/select/ConnectionSelectionFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final ConnectionSelectionFragment newInstance() {
            return new ConnectionSelectionFragment();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.adapter = new VehicleSelectionAdapter(this, DataManager.INSTANCE.getVehicleModelList(), new VehicleSelectionInterface() { // from class: com.piaggio.bike.ui.vehicle.pairing.select.ConnectionSelectionFragment$onCreate$vehicleSelectionInterface$1
            @Override // com.piaggio.bike.ui.vehicle.pairing.select.ConnectionSelectionFragment.VehicleSelectionInterface
            public void onItemSelected() {
                this.this$0.setupConfirmButton(true);
            }
        });
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.presenter = new ConnectionSelectionPresenter(this);
        FragmentActivity activity = getActivity();
        ConnectionSelectionPresenter connectionSelectionPresenter = null;
        PairingActivity pairingActivity = activity instanceof PairingActivity ? (PairingActivity) activity : null;
        if (pairingActivity != null) {
            pairingActivity.showToolbar(false);
        }
        getViewBinding().imbClose.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.pairing.select.ConnectionSelectionFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConnectionSelectionFragment.onViewCreated$lambda$0(this.f$0, view2);
            }
        });
        ConnectionSelectionPresenter connectionSelectionPresenter2 = this.presenter;
        if (connectionSelectionPresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        } else {
            connectionSelectionPresenter = connectionSelectionPresenter2;
        }
        connectionSelectionPresenter.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(ConnectionSelectionFragment connectionSelectionFragment, View view) {
        FragmentActivity activity = connectionSelectionFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof OnFragmentInterface) {
            this.listener = (OnFragmentInterface) context;
            return;
        }
        throw new RuntimeException(context + " must implement " + OnFragmentInterface.class.getName());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.listener = null;
    }

    public final void setupViews$app_motoguzziRelease() {
        getViewBinding().recyclerView.addItemDecoration(new DividerItemDecoration(requireContext(), 1));
        RecyclerView recyclerView = getViewBinding().recyclerView;
        VehicleSelectionAdapter vehicleSelectionAdapter = this.adapter;
        if (vehicleSelectionAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            vehicleSelectionAdapter = null;
        }
        recyclerView.setAdapter(vehicleSelectionAdapter);
        getViewBinding().vehiclePairingSaveButtonSave.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.pairing.select.ConnectionSelectionFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConnectionSelectionFragment.setupViews$lambda$0(this.f$0, view);
            }
        });
        setupConfirmButton(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$0(ConnectionSelectionFragment connectionSelectionFragment, View view) {
        VehicleSelectionAdapter vehicleSelectionAdapter = connectionSelectionFragment.adapter;
        if (vehicleSelectionAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            vehicleSelectionAdapter = null;
        }
        VehicleModel selectedItem = vehicleSelectionAdapter.getSelectedItem();
        if (selectedItem != null) {
            connectionSelectionFragment.onVehicleSelected(selectedItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupConfirmButton(boolean itemClicked) {
        if (itemClicked) {
            getViewBinding().vehiclePairingSaveButtonSave.setEnabled(true);
            getViewBinding().vehiclePairingSaveButtonSave.setClickable(true);
        } else {
            getViewBinding().vehiclePairingSaveButtonSave.setEnabled(false);
            getViewBinding().vehiclePairingSaveButtonSave.setClickable(false);
        }
    }

    private final void onVehicleSelected(VehicleModel vehicle) {
        this.mVehicleModelSelected = vehicle;
        BaseFragment.requestAllPermissions$default(this, vehicle.getDashboardModel(), null, 2, null);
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
        if (vehicleModel == null || (onFragmentInterface = this.listener) == null) {
            return;
        }
        onFragmentInterface.onVehicleSelected(vehicleModel);
    }

    @Override // com.piaggio.bike.base.BaseFragment
    protected void onNotificationAccessGranted() {
        OnFragmentInterface onFragmentInterface;
        super.onNotificationAccessGranted();
        VehicleModel vehicleModel = this.mVehicleModelSelected;
        if (vehicleModel == null || (onFragmentInterface = this.listener) == null) {
            return;
        }
        onFragmentInterface.onVehicleSelected(vehicleModel);
    }

    /* JADX INFO: compiled from: ConnectionSelectionFragment.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u0019B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J \u0010\u0013\u001a\u00020\u00142\u000e\u0010\u0015\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0016J\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/pairing/select/ConnectionSelectionFragment$VehicleSelectionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/piaggio/bike/ui/vehicle/pairing/select/ConnectionSelectionFragment$VehicleSelectionAdapter$ViewHolder;", "Lcom/piaggio/bike/ui/vehicle/pairing/select/ConnectionSelectionFragment;", "mValues", "", "Lcom/piaggio/bike/data/vehicle/VehicleModel;", "mVehicleSelectionInterface", "Lcom/piaggio/bike/ui/vehicle/pairing/select/ConnectionSelectionFragment$VehicleSelectionInterface;", "<init>", "(Lcom/piaggio/bike/ui/vehicle/pairing/select/ConnectionSelectionFragment;Ljava/util/List;Lcom/piaggio/bike/ui/vehicle/pairing/select/ConnectionSelectionFragment$VehicleSelectionInterface;)V", "mOnClickListener", "Landroid/view/View$OnClickListener;", "mSelectedItemPosition", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "position", "getItemCount", "getSelectedItem", "ViewHolder", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class VehicleSelectionAdapter extends RecyclerView.Adapter<ViewHolder> {
        private final View.OnClickListener mOnClickListener;
        private int mSelectedItemPosition;
        private final List<VehicleModel> mValues;
        private final VehicleSelectionInterface mVehicleSelectionInterface;
        final /* synthetic */ ConnectionSelectionFragment this$0;

        public VehicleSelectionAdapter(ConnectionSelectionFragment connectionSelectionFragment, List<VehicleModel> mValues, VehicleSelectionInterface mVehicleSelectionInterface) {
            Intrinsics.checkNotNullParameter(mValues, "mValues");
            Intrinsics.checkNotNullParameter(mVehicleSelectionInterface, "mVehicleSelectionInterface");
            this.this$0 = connectionSelectionFragment;
            this.mValues = mValues;
            this.mVehicleSelectionInterface = mVehicleSelectionInterface;
            this.mSelectedItemPosition = -1;
            this.mOnClickListener = new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.pairing.select.ConnectionSelectionFragment$VehicleSelectionAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ConnectionSelectionFragment.VehicleSelectionAdapter._init_$lambda$0(this.f$0, view);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(VehicleSelectionAdapter vehicleSelectionAdapter, View view) {
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) tag).intValue();
            int i = vehicleSelectionAdapter.mSelectedItemPosition;
            if (i != -1) {
                vehicleSelectionAdapter.notifyItemChanged(i);
            }
            vehicleSelectionAdapter.mSelectedItemPosition = iIntValue;
            vehicleSelectionAdapter.notifyItemChanged(iIntValue);
            vehicleSelectionAdapter.mVehicleSelectionInterface.onItemSelected();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            FragmentVehiclePairingSelectionItemBinding fragmentVehiclePairingSelectionItemBindingInflate = FragmentVehiclePairingSelectionItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(fragmentVehiclePairingSelectionItemBindingInflate, "inflate(...)");
            return new ViewHolder(this, fragmentVehiclePairingSelectionItemBindingInflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.getItemBinding().title.setText(this.mValues.get(position).toString());
            if (this.mSelectedItemPosition == position) {
                holder.getItemBinding().selectedIcon.setVisibility(0);
            } else {
                holder.getItemBinding().selectedIcon.setVisibility(8);
            }
            View view = holder.itemView;
            view.setTag(Integer.valueOf(position));
            view.setOnClickListener(this.mOnClickListener);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.mValues.size();
        }

        public final VehicleModel getSelectedItem() {
            return (VehicleModel) CollectionsKt.getOrNull(this.mValues, this.mSelectedItemPosition);
        }

        /* JADX INFO: compiled from: ConnectionSelectionFragment.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/pairing/select/ConnectionSelectionFragment$VehicleSelectionAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/piaggio/bike/databinding/FragmentVehiclePairingSelectionItemBinding;", "<init>", "(Lcom/piaggio/bike/ui/vehicle/pairing/select/ConnectionSelectionFragment$VehicleSelectionAdapter;Lcom/piaggio/bike/databinding/FragmentVehiclePairingSelectionItemBinding;)V", "getItemBinding", "()Lcom/piaggio/bike/databinding/FragmentVehiclePairingSelectionItemBinding;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public final class ViewHolder extends RecyclerView.ViewHolder {
            private final FragmentVehiclePairingSelectionItemBinding itemBinding;
            final /* synthetic */ VehicleSelectionAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolder(VehicleSelectionAdapter vehicleSelectionAdapter, FragmentVehiclePairingSelectionItemBinding itemBinding) {
                super(itemBinding.getRoot());
                Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
                this.this$0 = vehicleSelectionAdapter;
                this.itemBinding = itemBinding;
            }

            public final FragmentVehiclePairingSelectionItemBinding getItemBinding() {
                return this.itemBinding;
            }
        }
    }
}
