package com.piaggio.bike.ui.device.list;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dquid.dquidpmp2.btrouter.event.InquiryEntry;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.databinding.FragmentDeviceListBinding;
import com.piaggio.bike.databinding.FragmentDevicesItemBinding;
import com.piaggio.bike.ui.device.DeviceConfigurationListener;
import com.piaggio.bike.ui.device.adapters.DeviceBaseItem;
import com.piaggio.bike.ui.device.adapters.DeviceItem;
import com.piaggio.bike.ui.device.adapters.EmptyItem;
import com.piaggio.bike.ui.device.adapters.HeaderItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceListFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002./B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000e\u001a\u00020\tH\u0016J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0006\u0010\u0012\u001a\u00020\tJO\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00172\u0006\u0010\u0018\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00172\u0006\u0010\u001a\u001a\u00020\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0017H\u0000¢\u0006\u0002\b\u001cJ\r\u0010\u001d\u001a\u00020\tH\u0000¢\u0006\u0002\b\u001eJ\r\u0010\u001f\u001a\u00020\tH\u0000¢\u0006\u0002\b J\u0014\u0010!\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u0017J\u0016\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\u0016\u0010'\u001a\u00020\t2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\u000e\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020\tJ\u0006\u0010,\u001a\u00020\tJ\u0006\u0010-\u001a\u00020\tR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/piaggio/bike/ui/device/list/DeviceListFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentDeviceListBinding;", "Lcom/piaggio/bike/ui/device/list/OnDeviceClickListener;", "<init>", "()V", "presenter", "Lcom/piaggio/bike/ui/device/list/DeviceListPresenter;", "onViewCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onDeviceClick", DeviceRequestsHelper.DEVICE_INFO_DEVICE, "Lcom/piaggio/bike/ui/device/adapters/DeviceItem;", "onRetryFailed", "updateList", "connectedHeader", "Lcom/piaggio/bike/ui/device/adapters/HeaderItem;", "connected", "", "pairedHeader", "paired", "otherHeader", "other", "updateList$app_motoguzziRelease", "showInquiringAlert", "showInquiringAlert$app_motoguzziRelease", "dismissInquiringAlert", "dismissInquiringAlert$app_motoguzziRelease", "updateOtherDevices", "openConnectedDevice", "name", "", "tableRow", "", "openPairedDevice", "openOtherDevice", "inquiryEntry", "Lcom/dquid/dquidpmp2/btrouter/event/InquiryEntry;", "showProgressbar", "hideProgressbar", "onDisconnection", "Companion", "DeviceItemRecyclerViewAdapter", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeviceListFragment extends BaseViewBindingFragment<FragmentDeviceListBinding> implements OnDeviceClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private DeviceListPresenter presenter;

    @JvmStatic
    public static final DeviceListFragment newInstance() {
        return INSTANCE.newInstance();
    }

    public final void onDisconnection() {
    }

    public final void updateOtherDevices(List<DeviceItem> other) {
        Intrinsics.checkNotNullParameter(other, "other");
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.device.list.DeviceListFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceListFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentDeviceListBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentDeviceListBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentDeviceListBinding;", 0);
        }

        public final FragmentDeviceListBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentDeviceListBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentDeviceListBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public DeviceListFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: DeviceListFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/device/list/DeviceListFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/device/list/DeviceListFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final DeviceListFragment newInstance() {
            return new DeviceListFragment();
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.presenter = new DeviceListPresenter(this);
        getViewBinding().deviceConfigListRV.setLayoutManager(new LinearLayoutManager(requireContext()));
        DeviceListPresenter deviceListPresenter = this.presenter;
        DeviceListPresenter deviceListPresenter2 = null;
        if (deviceListPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            deviceListPresenter = null;
        }
        deviceListPresenter.registerEvents();
        DeviceListPresenter deviceListPresenter3 = this.presenter;
        if (deviceListPresenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        } else {
            deviceListPresenter2 = deviceListPresenter3;
        }
        deviceListPresenter2.start();
        FirebaseAnalytics firebaseAnalytics = getFirebaseAnalytics();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        PiaggioAnalyticsKt.setScreen(firebaseAnalytics, fragmentActivityRequireActivity, "devices");
        getViewBinding().searchDevices.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.device.list.DeviceListFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DeviceListFragment.onViewCreated$lambda$0(this.f$0, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(DeviceListFragment deviceListFragment, View view) {
        DeviceListPresenter deviceListPresenter = deviceListFragment.presenter;
        if (deviceListPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            deviceListPresenter = null;
        }
        deviceListPresenter.onSearchClick();
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        DeviceListPresenter deviceListPresenter = this.presenter;
        DeviceListPresenter deviceListPresenter2 = null;
        if (deviceListPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            deviceListPresenter = null;
        }
        deviceListPresenter.unregisterEvents();
        DeviceListPresenter deviceListPresenter3 = this.presenter;
        if (deviceListPresenter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        } else {
            deviceListPresenter2 = deviceListPresenter3;
        }
        deviceListPresenter2.stop();
        super.onDestroyView();
    }

    @Override // com.piaggio.bike.ui.device.list.OnDeviceClickListener
    public void onDeviceClick(DeviceItem device) {
        Intrinsics.checkNotNullParameter(device, "device");
        DeviceListPresenter deviceListPresenter = null;
        if (device.getIsConnected()) {
            DeviceListPresenter deviceListPresenter2 = this.presenter;
            if (deviceListPresenter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                deviceListPresenter2 = null;
            }
            deviceListPresenter2.onConnectedDeviceClick(device);
        }
        if (device.getIsPaired()) {
            DeviceListPresenter deviceListPresenter3 = this.presenter;
            if (deviceListPresenter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                deviceListPresenter3 = null;
            }
            deviceListPresenter3.onPairedDeviceClick(device);
        }
        if (device.getIsOther()) {
            DeviceListPresenter deviceListPresenter4 = this.presenter;
            if (deviceListPresenter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                deviceListPresenter = deviceListPresenter4;
            }
            deviceListPresenter.onOtherDeviceClick(device);
        }
    }

    public final void onRetryFailed() {
        if (isAdded()) {
            Toast.makeText(getContext(), getString(R.string.device_config_command_retry_timeout), 0).show();
            hideProgressbar();
        }
    }

    public final void updateList$app_motoguzziRelease(HeaderItem connectedHeader, List<DeviceItem> connected, HeaderItem pairedHeader, List<DeviceItem> paired, HeaderItem otherHeader, List<DeviceItem> other) {
        Intrinsics.checkNotNullParameter(connectedHeader, "connectedHeader");
        Intrinsics.checkNotNullParameter(connected, "connected");
        Intrinsics.checkNotNullParameter(pairedHeader, "pairedHeader");
        Intrinsics.checkNotNullParameter(paired, "paired");
        Intrinsics.checkNotNullParameter(otherHeader, "otherHeader");
        Intrinsics.checkNotNullParameter(other, "other");
        ArrayList arrayList = new ArrayList();
        arrayList.add(connectedHeader);
        List<DeviceItem> list = connected;
        if (list.isEmpty()) {
            arrayList.add(new EmptyItem(""));
        } else {
            arrayList.addAll(list);
        }
        arrayList.add(pairedHeader);
        List<DeviceItem> list2 = paired;
        if (list2.isEmpty()) {
            arrayList.add(new EmptyItem(""));
        } else {
            arrayList.addAll(list2);
        }
        arrayList.add(otherHeader);
        List<DeviceItem> list3 = other;
        if (list3.isEmpty()) {
            arrayList.add(new EmptyItem(""));
        } else {
            arrayList.addAll(list3);
        }
        getViewBinding().deviceConfigListRV.setAdapter(new DeviceItemRecyclerViewAdapter(arrayList, this));
    }

    public final void showInquiringAlert$app_motoguzziRelease() {
        showWaitDialog();
    }

    public final void dismissInquiringAlert$app_motoguzziRelease() {
        BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
    }

    public final void openConnectedDevice(String name, int tableRow) {
        Intrinsics.checkNotNullParameter(name, "name");
        KeyEventDispatcher.Component activity = getActivity();
        DeviceConfigurationListener deviceConfigurationListener = activity instanceof DeviceConfigurationListener ? (DeviceConfigurationListener) activity : null;
        if (deviceConfigurationListener != null) {
            deviceConfigurationListener.openAssociatedDevice(name, tableRow);
        }
    }

    public final void openPairedDevice(String name, int tableRow) {
        Intrinsics.checkNotNullParameter(name, "name");
        KeyEventDispatcher.Component activity = getActivity();
        DeviceConfigurationListener deviceConfigurationListener = activity instanceof DeviceConfigurationListener ? (DeviceConfigurationListener) activity : null;
        if (deviceConfigurationListener != null) {
            deviceConfigurationListener.openAssociatedDevice(name, tableRow);
        }
    }

    public final void openOtherDevice(InquiryEntry inquiryEntry) {
        Intrinsics.checkNotNullParameter(inquiryEntry, "inquiryEntry");
        KeyEventDispatcher.Component activity = getActivity();
        DeviceConfigurationListener deviceConfigurationListener = activity instanceof DeviceConfigurationListener ? (DeviceConfigurationListener) activity : null;
        if (deviceConfigurationListener != null) {
            deviceConfigurationListener.openNotAssociatedDevice(inquiryEntry);
        }
    }

    public final void showProgressbar() {
        getViewBinding().deviceConfigListProgress.setVisibility(0);
    }

    public final void hideProgressbar() {
        getViewBinding().deviceConfigListProgress.setVisibility(8);
    }

    /* JADX INFO: compiled from: DeviceListFragment.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0016B!\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001c\u0010\u0011\u001a\u00020\u00122\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/piaggio/bike/ui/device/list/DeviceListFragment$DeviceItemRecyclerViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/piaggio/bike/ui/device/list/DeviceListFragment$DeviceItemRecyclerViewAdapter$ViewHolder;", "mValues", "", "Lcom/piaggio/bike/ui/device/adapters/DeviceBaseItem;", "mListener", "Lcom/piaggio/bike/ui/device/list/OnDeviceClickListener;", "<init>", "(Ljava/util/List;Lcom/piaggio/bike/ui/device/list/OnDeviceClickListener;)V", "mOnClickListener", "Landroid/view/View$OnClickListener;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "getItemCount", "ViewHolder", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DeviceItemRecyclerViewAdapter extends RecyclerView.Adapter<ViewHolder> {
        private final OnDeviceClickListener mListener;
        private final View.OnClickListener mOnClickListener;
        private final List<DeviceBaseItem> mValues;

        /* JADX WARN: Multi-variable type inference failed */
        public DeviceItemRecyclerViewAdapter(List<? extends DeviceBaseItem> mValues, OnDeviceClickListener onDeviceClickListener) {
            Intrinsics.checkNotNullParameter(mValues, "mValues");
            this.mValues = mValues;
            this.mListener = onDeviceClickListener;
            this.mOnClickListener = new View.OnClickListener() { // from class: com.piaggio.bike.ui.device.list.DeviceListFragment$DeviceItemRecyclerViewAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DeviceListFragment.DeviceItemRecyclerViewAdapter.mOnClickListener$lambda$0(this.f$0, view);
                }
            };
        }

        public /* synthetic */ DeviceItemRecyclerViewAdapter(List list, OnDeviceClickListener onDeviceClickListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i & 2) != 0 ? null : onDeviceClickListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void mOnClickListener$lambda$0(DeviceItemRecyclerViewAdapter deviceItemRecyclerViewAdapter, View view) {
            OnDeviceClickListener onDeviceClickListener;
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
            Object orNull = CollectionsKt.getOrNull(deviceItemRecyclerViewAdapter.mValues, ((Integer) tag).intValue());
            DeviceItem deviceItem = orNull instanceof DeviceItem ? (DeviceItem) orNull : null;
            if (deviceItem == null || (onDeviceClickListener = deviceItemRecyclerViewAdapter.mListener) == null) {
                return;
            }
            onDeviceClickListener.onDeviceClick(deviceItem);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            FragmentDevicesItemBinding fragmentDevicesItemBindingInflate = FragmentDevicesItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(fragmentDevicesItemBindingInflate, "inflate(...)");
            return new ViewHolder(this, fragmentDevicesItemBindingInflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            DeviceBaseItem deviceBaseItem = this.mValues.get(position);
            holder.getMTitleView().setText(deviceBaseItem.getText());
            View view = holder.itemView;
            view.setTag(Integer.valueOf(position));
            view.setOnClickListener(this.mOnClickListener);
            if (deviceBaseItem.getType() == DeviceBaseItem.INSTANCE.getTYPE_HEADER()) {
                holder.getMTitleView().setTextColor(ContextCompat.getColor(holder.getMTitleView().getContext(), R.color.devices_list_title));
                holder.getMDevicesContainer().setBackgroundColor(ContextCompat.getColor(holder.getMDevicesContainer().getContext(), R.color.devices_list_background));
            }
            if (deviceBaseItem.getType() == DeviceBaseItem.INSTANCE.getTYPE_EMPTY()) {
                holder.getMTitleView().setText(holder.getMTitleView().getContext().getText(R.string.device_config_list_no_devices_found));
                holder.getMTitleView().setTextColor(ContextCompat.getColor(holder.getMTitleView().getContext(), R.color.devices_list_title));
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.mValues.size();
        }

        /* JADX INFO: compiled from: DeviceListFragment.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/device/list/DeviceListFragment$DeviceItemRecyclerViewAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "mView", "Lcom/piaggio/bike/databinding/FragmentDevicesItemBinding;", "<init>", "(Lcom/piaggio/bike/ui/device/list/DeviceListFragment$DeviceItemRecyclerViewAdapter;Lcom/piaggio/bike/databinding/FragmentDevicesItemBinding;)V", "getMView", "()Lcom/piaggio/bike/databinding/FragmentDevicesItemBinding;", "mTitleView", "Landroid/widget/TextView;", "getMTitleView", "()Landroid/widget/TextView;", "mSelectedIcon", "Landroid/view/View;", "getMSelectedIcon", "()Landroid/view/View;", "mDevicesContainer", "getMDevicesContainer", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public final class ViewHolder extends RecyclerView.ViewHolder {
            private final View mDevicesContainer;
            private final View mSelectedIcon;
            private final TextView mTitleView;
            private final FragmentDevicesItemBinding mView;
            final /* synthetic */ DeviceItemRecyclerViewAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolder(DeviceItemRecyclerViewAdapter deviceItemRecyclerViewAdapter, FragmentDevicesItemBinding mView) {
                super(mView.getRoot());
                Intrinsics.checkNotNullParameter(mView, "mView");
                this.this$0 = deviceItemRecyclerViewAdapter;
                this.mView = mView;
                TextView title = mView.title;
                Intrinsics.checkNotNullExpressionValue(title, "title");
                this.mTitleView = title;
                ImageView selectedIcon = mView.selectedIcon;
                Intrinsics.checkNotNullExpressionValue(selectedIcon, "selectedIcon");
                this.mSelectedIcon = selectedIcon;
                RelativeLayout devicesContainer = mView.devicesContainer;
                Intrinsics.checkNotNullExpressionValue(devicesContainer, "devicesContainer");
                this.mDevicesContainer = devicesContainer;
            }

            public final FragmentDevicesItemBinding getMView() {
                return this.mView;
            }

            public final TextView getMTitleView() {
                return this.mTitleView;
            }

            public final View getMSelectedIcon() {
                return this.mSelectedIcon;
            }

            public final View getMDevicesContainer() {
                return this.mDevicesContainer;
            }
        }
    }
}
