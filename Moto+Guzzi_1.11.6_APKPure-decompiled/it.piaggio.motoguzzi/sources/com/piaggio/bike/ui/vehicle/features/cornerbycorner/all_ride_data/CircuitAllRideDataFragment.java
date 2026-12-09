package com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.FlowExtKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.piaggio.bike.R;
import com.piaggio.bike.connection.pmp4.PMP4Utils;
import com.piaggio.bike.core.adapter.AdapterBuilderKt;
import com.piaggio.bike.core.adapter.RowView;
import com.piaggio.bike.core.adapter.TemplateAdapter;
import com.piaggio.bike.core.extension.ViewExt__ViewExtKt;
import com.piaggio.bike.data.model.TelemetryFile;
import com.piaggio.bike.databinding.FragmentCxcAllRideDataBinding;
import com.piaggio.bike.databinding.ItemCircuitShareBinding;
import com.piaggio.bike.databinding.ViewCircuitDetailUploadBinding;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerContract;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerViewModel;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.file_upload.CXCFileUploadFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import dagger.hilt.android.AndroidEntryPoint;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: CircuitAllRideDataFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentCxcAllRideDataBinding;", "<init>", "()V", "viewModel", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "activityViewModel", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerViewModel;", "getActivityViewModel", "()Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/CornerByCornerViewModel;", "activityViewModel$delegate", "telemetryFilesAdapter", "Lcom/piaggio/bike/core/adapter/TemplateAdapter;", "Lcom/piaggio/bike/data/model/TelemetryFile;", "Lcom/piaggio/bike/databinding/ItemCircuitShareBinding;", "dateFormatter", "Ljava/text/SimpleDateFormat;", "bindView", "", "bindState", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class CircuitAllRideDataFragment extends Hilt_CircuitAllRideDataFragment<FragmentCxcAllRideDataBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: activityViewModel$delegate, reason: from kotlin metadata */
    private final Lazy activityViewModel;
    private final SimpleDateFormat dateFormatter;
    private TemplateAdapter<TelemetryFile, ItemCircuitShareBinding> telemetryFilesAdapter;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @JvmStatic
    public static final CircuitAllRideDataFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: CircuitAllRideDataFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentCxcAllRideDataBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentCxcAllRideDataBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentCxcAllRideDataBinding;", 0);
        }

        public final FragmentCxcAllRideDataBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentCxcAllRideDataBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentCxcAllRideDataBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public CircuitAllRideDataFragment() {
        super(AnonymousClass1.INSTANCE);
        final CircuitAllRideDataFragment circuitAllRideDataFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return circuitAllRideDataFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStoreOwner invoke() {
                return (ViewModelStoreOwner) function0.invoke();
            }
        });
        final Function0 function1 = null;
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(circuitAllRideDataFragment, Reflection.getOrCreateKotlinClass(CircuitAllRideDataViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function2 = function1;
                if (function2 != null && (creationExtras = (CreationExtras) function2.invoke()) != null) {
                    return creationExtras;
                }
                ViewModelStoreOwner viewModelStoreOwnerM178viewModels$lambda1 = FragmentViewModelLazyKt.m178viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM178viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM178viewModels$lambda1 : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory;
                ViewModelStoreOwner viewModelStoreOwnerM178viewModels$lambda1 = FragmentViewModelLazyKt.m178viewModels$lambda1(lazy);
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM178viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM178viewModels$lambda1 : null;
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? circuitAllRideDataFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.activityViewModel = FragmentViewModelLazyKt.createViewModelLazy(circuitAllRideDataFragment, Reflection.getOrCreateKotlinClass(CornerByCornerViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return circuitAllRideDataFragment.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function2 = function1;
                return (function2 == null || (creationExtras = (CreationExtras) function2.invoke()) == null) ? circuitAllRideDataFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return circuitAllRideDataFragment.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
        this.dateFormatter = new SimpleDateFormat("MMMM dd, yyyy 'at' hh:mm a", Locale.getDefault());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CircuitAllRideDataViewModel getViewModel() {
        return (CircuitAllRideDataViewModel) this.viewModel.getValue();
    }

    private final CornerByCornerViewModel getActivityViewModel() {
        return (CornerByCornerViewModel) this.activityViewModel.getValue();
    }

    /* JADX INFO: compiled from: CircuitAllRideDataFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/all_ride_data/CircuitAllRideDataFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final CircuitAllRideDataFragment newInstance() {
            return new CircuitAllRideDataFragment();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity");
        CornerByCornerActivity.setToolbarTitle$default((CornerByCornerActivity) activity, getString(R.string.cxc_all_ride_data), false, null, 6, null);
        getViewModel().sendEvent(CircuitAllRideDataContract.Event.FetchAllTelemetryFiles.INSTANCE);
        getActivityViewModel().sendEvent(CornerByCornerContract.Event.ShowCircuitUpload.INSTANCE);
        ConstraintLayout root = ((FragmentCxcAllRideDataBinding) getViewBinding()).layoutUpload.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        spacingWithNavigationBar(root, true);
        ViewCircuitDetailUploadBinding viewCircuitDetailUploadBinding = ((FragmentCxcAllRideDataBinding) getViewBinding()).layoutUpload;
        this.telemetryFilesAdapter = AdapterBuilderKt.adapterOf$default(new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitAllRideDataFragment.bindView$lambda$0$0((ViewGroup) obj);
            }
        }, new Function2() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CircuitAllRideDataFragment.bindView$lambda$0$1(this.f$0, (RowView) obj, (TemplateAdapter) obj2);
            }
        }, null, 4, null);
        RecyclerView recyclerView = viewCircuitDetailUploadBinding.rvTelemetryFiles;
        TemplateAdapter<TelemetryFile, ItemCircuitShareBinding> templateAdapter = this.telemetryFilesAdapter;
        if (templateAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("telemetryFilesAdapter");
            templateAdapter = null;
        }
        recyclerView.setAdapter(templateAdapter);
        ImageView ivDelete = viewCircuitDetailUploadBinding.ivDelete;
        Intrinsics.checkNotNullExpressionValue(ivDelete, "ivDelete");
        ViewExt__ViewExtKt.singleClick$default(ivDelete, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitAllRideDataFragment.bindView$lambda$0$2(this.f$0, (View) obj);
            }
        }, 1, null);
        ImageView ivExport = viewCircuitDetailUploadBinding.ivExport;
        Intrinsics.checkNotNullExpressionValue(ivExport, "ivExport");
        ViewExt__ViewExtKt.singleClick$default(ivExport, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CircuitAllRideDataFragment.bindView$lambda$0$3(this.f$0, (View) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit bindView$lambda$0$1(final CircuitAllRideDataFragment circuitAllRideDataFragment, RowView rowView, final TemplateAdapter adapter) {
        String lapTime;
        boolean z;
        Intrinsics.checkNotNullParameter(rowView, "rowView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Pair row = rowView.getRow();
        ItemCircuitShareBinding itemCircuitShareBinding = (ItemCircuitShareBinding) row.component1();
        final TelemetryFile telemetryFile = (TelemetryFile) row.component2();
        TextView textView = itemCircuitShareBinding.tvName;
        String settingName = telemetryFile.getSettingName();
        if (settingName == null || StringsKt.isBlank(settingName)) {
            lapTime = PMP4Utils.INSTANCE.formatLapTime(telemetryFile.getLapTime());
        } else {
            lapTime = PMP4Utils.INSTANCE.formatLapTime(telemetryFile.getLapTime()) + " (" + telemetryFile.getSettingName() + Constants.CLOSER;
        }
        textView.setText(lapTime);
        itemCircuitShareBinding.tvTime.setText(circuitAllRideDataFragment.dateFormatter.format(Long.valueOf(telemetryFile.getDate())));
        itemCircuitShareBinding.cbFileName.setChecked(telemetryFile.isSelected());
        Iterable currentList = adapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        Iterable iterable = currentList;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it2 = iterable.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                if (((TelemetryFile) it2.next()).isSelected()) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        ConstraintLayout clFileActions = ((FragmentCxcAllRideDataBinding) circuitAllRideDataFragment.getViewBinding()).layoutUpload.clFileActions;
        Intrinsics.checkNotNullExpressionValue(clFileActions, "clFileActions");
        clFileActions.setVisibility(z ? 0 : 8);
        itemCircuitShareBinding.cbFileName.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CircuitAllRideDataFragment.bindView$lambda$0$1$2(adapter, telemetryFile, circuitAllRideDataFragment, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void bindView$lambda$0$1$2(TemplateAdapter templateAdapter, TelemetryFile telemetryFile, CircuitAllRideDataFragment circuitAllRideDataFragment, View view) {
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.google.android.material.checkbox.MaterialCheckBox");
        boolean z = true;
        if (((MaterialCheckBox) view).isChecked()) {
            Iterable<TelemetryFile> currentList = templateAdapter.getCurrentList();
            Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
            for (TelemetryFile telemetryFile2 : currentList) {
                if (!Intrinsics.areEqual(telemetryFile2.getId(), telemetryFile.getId()) && telemetryFile2.isSelected()) {
                    telemetryFile2.setSelected(false);
                    templateAdapter.notifyItemChanged(templateAdapter.getCurrentList().indexOf(telemetryFile2));
                }
            }
            telemetryFile.setSelected(true);
        } else {
            telemetryFile.setSelected(false);
        }
        templateAdapter.notifyItemChanged(templateAdapter.getCurrentList().indexOf(telemetryFile));
        Iterable currentList2 = templateAdapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList2, "getCurrentList(...)");
        Iterable iterable = currentList2;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it2 = iterable.iterator();
            do {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
            } while (!((TelemetryFile) it2.next()).isSelected());
        } else {
            z = false;
            break;
        }
        ConstraintLayout clFileActions = ((FragmentCxcAllRideDataBinding) circuitAllRideDataFragment.getViewBinding()).layoutUpload.clFileActions;
        Intrinsics.checkNotNullExpressionValue(clFileActions, "clFileActions");
        clFileActions.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$0$2(final CircuitAllRideDataFragment circuitAllRideDataFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.WARNING);
        String string = circuitAllRideDataFragment.getString(R.string.dialog_title_confirm);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = circuitAllRideDataFragment.getString(R.string.cxc_confirm_message_delete_telemetry_files);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        dialogSettings.setNegativeButtonLabel(circuitAllRideDataFragment.getString(R.string.cancel));
        String string3 = circuitAllRideDataFragment.getString(R.string.cxc_settings_delete);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setPositiveButtonColor(Integer.valueOf(ContextCompat.getColor(circuitAllRideDataFragment.requireContext(), R.color.pomegranate)));
        dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CircuitAllRideDataFragment.bindView$lambda$0$2$0$0(this.f$0);
            }
        });
        circuitAllRideDataFragment.showCustomDialog(dialogSettings);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$0$2$0$0(CircuitAllRideDataFragment circuitAllRideDataFragment) {
        TemplateAdapter<TelemetryFile, ItemCircuitShareBinding> templateAdapter = circuitAllRideDataFragment.telemetryFilesAdapter;
        if (templateAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("telemetryFilesAdapter");
            templateAdapter = null;
        }
        List<TelemetryFile> currentList = templateAdapter.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        for (TelemetryFile telemetryFile : currentList) {
            if (telemetryFile.isSelected()) {
                CircuitAllRideDataViewModel viewModel = circuitAllRideDataFragment.getViewModel();
                Intrinsics.checkNotNull(telemetryFile);
                viewModel.sendEvent(new CircuitAllRideDataContract.Event.DeleteCircuitTelemetryFile(telemetryFile));
                return Unit.INSTANCE;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$0$3(CircuitAllRideDataFragment circuitAllRideDataFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        FragmentActivity activity = circuitAllRideDataFragment.getActivity();
        TemplateAdapter<TelemetryFile, ItemCircuitShareBinding> templateAdapter = null;
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            int i = R.id.container;
            CXCFileUploadFragment.Companion companion = CXCFileUploadFragment.INSTANCE;
            TemplateAdapter<TelemetryFile, ItemCircuitShareBinding> templateAdapter2 = circuitAllRideDataFragment.telemetryFilesAdapter;
            if (templateAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("telemetryFilesAdapter");
            } else {
                templateAdapter = templateAdapter2;
            }
            List<TelemetryFile> currentList = templateAdapter.getCurrentList();
            Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : currentList) {
                if (((TelemetryFile) obj).isSelected()) {
                    arrayList.add(obj);
                }
            }
            ActivityExtensionKt.replaceFragmentWithAnimation$default(appCompatActivity, i, companion.newInstance(arrayList), null, true, 4, null);
        }
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        super.bindState();
        CircuitAllRideDataFragment circuitAllRideDataFragment = this;
        FragmentKt.setFragmentResultListener(circuitAllRideDataFragment, CXCFileUploadFragment.POPBACK_FILE_UPLOAD, new Function2() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.all_ride_data.CircuitAllRideDataFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CircuitAllRideDataFragment.bindState$lambda$0(this.f$0, (String) obj, (Bundle) obj2);
            }
        });
        StateFlow<CircuitAllRideDataContract.State> state = getViewModel().getState();
        Lifecycle.State state2 = Lifecycle.State.RESUMED;
        LifecycleOwner viewLifecycleOwner = circuitAllRideDataFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FlowKt.launchIn(FlowKt.onEach(FlowExtKt.flowWithLifecycle(state, viewLifecycleOwner.getLifecycle(), state2), new CircuitAllRideDataFragment$bindState$$inlined$collectInFragment$default$1(null, this)), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
        Flow<CircuitAllRideDataContract.SideEffect> sideEffect = getViewModel().getSideEffect();
        Lifecycle.State state3 = Lifecycle.State.RESUMED;
        LifecycleOwner viewLifecycleOwner2 = circuitAllRideDataFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        FlowKt.launchIn(FlowKt.onEach(FlowExtKt.flowWithLifecycle(sideEffect, viewLifecycleOwner2.getLifecycle(), state3), new CircuitAllRideDataFragment$bindState$$inlined$collectInFragment$default$2(null, this)), LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit bindState$lambda$0(CircuitAllRideDataFragment circuitAllRideDataFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (bundle.getBoolean(CXCFileUploadFragment.POPBACK_ARG_CANCEL_UPLOAD)) {
            Iterator<T> it2 = circuitAllRideDataFragment.getViewModel().getState().getValue().getTelemetryFiles().iterator();
            while (it2.hasNext()) {
                ((TelemetryFile) it2.next()).setSelected(false);
                ConstraintLayout clFileActions = ((FragmentCxcAllRideDataBinding) circuitAllRideDataFragment.getViewBinding()).layoutUpload.clFileActions;
                Intrinsics.checkNotNullExpressionValue(clFileActions, "clFileActions");
                clFileActions.setVisibility(8);
            }
            TemplateAdapter<TelemetryFile, ItemCircuitShareBinding> templateAdapter = circuitAllRideDataFragment.telemetryFilesAdapter;
            if (templateAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("telemetryFilesAdapter");
                templateAdapter = null;
            }
            templateAdapter.submitList(circuitAllRideDataFragment.getViewModel().getState().getValue().getTelemetryFiles());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ItemCircuitShareBinding bindView$lambda$0$0(ViewGroup adapterOf) {
        Intrinsics.checkNotNullParameter(adapterOf, "$this$adapterOf");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(adapterOf.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        ItemCircuitShareBinding itemCircuitShareBindingInflate = ItemCircuitShareBinding.inflate(layoutInflaterFrom, adapterOf, false);
        Intrinsics.checkNotNull(itemCircuitShareBindingInflate);
        return itemCircuitShareBindingInflate;
    }
}
