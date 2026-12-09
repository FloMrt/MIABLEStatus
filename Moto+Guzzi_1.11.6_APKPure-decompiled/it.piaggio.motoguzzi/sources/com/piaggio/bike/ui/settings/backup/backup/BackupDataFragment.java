package com.piaggio.bike.ui.settings.backup.backup;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.base.IndicatorState;
import com.piaggio.bike.core.extension.ViewExt__ViewExtKt;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.backupdata.exception.StorageFullException;
import com.piaggio.bike.data.backupdata.model.BackupStrategy;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.databinding.FragmentBackupDataBinding;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.settings.backup.backup.contracts.SaveDataFile;
import com.piaggio.bike.ui.settings.backup.backup.contracts.ShareBackupDataFile;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import timber.log.Timber;

/* JADX INFO: compiled from: BackupDataFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0012H\u0016J\b\u0010\u0018\u001a\u00020\u0012H\u0016J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bH\u0014J\u0010\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010 \u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010!\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\"H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00100\u00100\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentBackupDataBinding;", "<init>", "()V", "viewModel", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "sharingBackupDataLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Lcom/piaggio/bike/ui/settings/backup/backup/contracts/ShareBackupDataFile$Input;", "kotlin.jvm.PlatformType", "saveLocallyBackupDataLauncher", "Ljava/io/File;", "onFragmentCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "bindState", "onErrorState", "error", "Lcom/piaggio/bike/base/IndicatorState$Error;", "showBackUpOption", "destination", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiDestination$Sharing;", "showSharingDialog", "showDirectoryPicker", "showBackupSuccessfullyDialog", "Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiDestination$BackupSuccessfullyDialog;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class BackupDataFragment extends Hilt_BackupDataFragment<FragmentBackupDataBinding> {
    private final ActivityResultLauncher<File> saveLocallyBackupDataLauncher;
    private final ActivityResultLauncher<ShareBackupDataFile.Input> sharingBackupDataLauncher;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: BackupDataFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentBackupDataBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentBackupDataBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentBackupDataBinding;", 0);
        }

        public final FragmentBackupDataBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentBackupDataBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentBackupDataBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public BackupDataFragment() {
        super(AnonymousClass1.INSTANCE);
        final BackupDataFragment backupDataFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return backupDataFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(backupDataFragment, Reflection.getOrCreateKotlinClass(BackupDataViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? backupDataFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        ActivityResultLauncher<ShareBackupDataFile.Input> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ShareBackupDataFile(), new ActivityResultCallback() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$$ExternalSyntheticLambda6
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                BackupDataFragment.sharingBackupDataLauncher$lambda$0(this.f$0, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.sharingBackupDataLauncher = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher<File> activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new SaveDataFile(null, 1, null), new ActivityResultCallback() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$$ExternalSyntheticLambda7
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                BackupDataFragment.saveLocallyBackupDataLauncher$lambda$0(this.f$0, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.saveLocallyBackupDataLauncher = activityResultLauncherRegisterForActivityResult2;
    }

    private final BackupDataViewModel getViewModel() {
        return (BackupDataViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sharingBackupDataLauncher$lambda$0(BackupDataFragment backupDataFragment, Boolean isSuccess) {
        Intrinsics.checkNotNullParameter(isSuccess, "isSuccess");
        if (isSuccess.booleanValue()) {
            backupDataFragment.getViewModel().action(BackupDataViewModel.UiAction.BackupComplete.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveLocallyBackupDataLauncher$lambda$0(BackupDataFragment backupDataFragment, Boolean isSuccess) {
        Intrinsics.checkNotNullParameter(isSuccess, "isSuccess");
        if (isSuccess.booleanValue()) {
            backupDataFragment.getViewModel().action(BackupDataViewModel.UiAction.BackupComplete.INSTANCE);
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void onFragmentCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onFragmentCreated(view, savedInstanceState);
        bindIndicatorEvent(getViewModel());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        TextView tvBackup = ((FragmentBackupDataBinding) getViewBinding()).tvBackup;
        Intrinsics.checkNotNullExpressionValue(tvBackup, "tvBackup");
        ViewExt__ViewExtKt.singleClick$default(tvBackup, false, new Function1() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BackupDataFragment.bindView$lambda$0(this.f$0, (View) obj);
            }
        }, 1, null);
        LinearLayout layoutAll = ((FragmentBackupDataBinding) getViewBinding()).layoutAll;
        Intrinsics.checkNotNullExpressionValue(layoutAll, "layoutAll");
        ViewExt__ViewExtKt.singleClick$default(layoutAll, false, new Function1() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BackupDataFragment.bindView$lambda$1(this.f$0, (View) obj);
            }
        }, 1, null);
        LinearLayout layoutGarage = ((FragmentBackupDataBinding) getViewBinding()).layoutGarage;
        Intrinsics.checkNotNullExpressionValue(layoutGarage, "layoutGarage");
        ViewExt__ViewExtKt.singleClick$default(layoutGarage, false, new Function1() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BackupDataFragment.bindView$lambda$2(this.f$0, (View) obj);
            }
        }, 1, null);
        LinearLayout layoutHistoryTrips = ((FragmentBackupDataBinding) getViewBinding()).layoutHistoryTrips;
        Intrinsics.checkNotNullExpressionValue(layoutHistoryTrips, "layoutHistoryTrips");
        ViewExt__ViewExtKt.singleClick$default(layoutHistoryTrips, false, new Function1() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BackupDataFragment.bindView$lambda$3(this.f$0, (View) obj);
            }
        }, 1, null);
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (Intrinsics.areEqual(associatedVehicleModel != null ? associatedVehicleModel.getModelId() : null, "rs_440")) {
            LinearLayout layoutCxcSettings = ((FragmentBackupDataBinding) getViewBinding()).layoutCxcSettings;
            Intrinsics.checkNotNullExpressionValue(layoutCxcSettings, "layoutCxcSettings");
            ViewExt__ViewExtKt.singleClick$default(layoutCxcSettings, false, new Function1() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BackupDataFragment.bindView$lambda$4(this.f$0, (View) obj);
                }
            }, 1, null);
            LinearLayout layoutCxcLaptime = ((FragmentBackupDataBinding) getViewBinding()).layoutCxcLaptime;
            Intrinsics.checkNotNullExpressionValue(layoutCxcLaptime, "layoutCxcLaptime");
            ViewExt__ViewExtKt.singleClick$default(layoutCxcLaptime, false, new Function1() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BackupDataFragment.bindView$lambda$5(this.f$0, (View) obj);
                }
            }, 1, null);
            ((FragmentBackupDataBinding) getViewBinding()).layoutCxcSettings.setVisibility(0);
            ((FragmentBackupDataBinding) getViewBinding()).layoutCxcLaptime.setVisibility(0);
            ((FragmentBackupDataBinding) getViewBinding()).layoutCxcSettings.setActivated(true);
            ((FragmentBackupDataBinding) getViewBinding()).layoutCxcLaptime.setActivated(true);
        } else {
            ((FragmentBackupDataBinding) getViewBinding()).layoutCxcSettings.setVisibility(8);
            ((FragmentBackupDataBinding) getViewBinding()).layoutCxcLaptime.setVisibility(8);
            ((FragmentBackupDataBinding) getViewBinding()).layoutCxcSettings.setActivated(false);
            ((FragmentBackupDataBinding) getViewBinding()).layoutCxcLaptime.setActivated(false);
        }
        ((FragmentBackupDataBinding) getViewBinding()).imvAllChecked.setActivated(true);
        ((FragmentBackupDataBinding) getViewBinding()).imvGarageChecked.setActivated(true);
        ((FragmentBackupDataBinding) getViewBinding()).imvHistoryTripsChecked.setActivated(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit bindView$lambda$0(BackupDataFragment backupDataFragment, View it2) {
        BackupStrategy.All all;
        Intrinsics.checkNotNullParameter(it2, "it");
        boolean zIsActivated = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvGarageChecked.isActivated();
        boolean zIsActivated2 = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvHistoryTripsChecked.isActivated();
        if (zIsActivated && !zIsActivated2) {
            all = BackupStrategy.GarageOnly.INSTANCE;
        } else {
            all = BackupStrategy.All.INSTANCE;
        }
        backupDataFragment.getViewModel().action(new BackupDataViewModel.UiAction.ClickBackup(true, all));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit bindView$lambda$1(BackupDataFragment backupDataFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvAllChecked.isActivated()) {
            ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvAllChecked.setActivated(false);
            ImageView imvAllChecked = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvAllChecked;
            Intrinsics.checkNotNullExpressionValue(imvAllChecked, "imvAllChecked");
            ViewExtensionKt.hide(imvAllChecked);
            ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvGarageChecked.setActivated(false);
            ImageView imvGarageChecked = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvGarageChecked;
            Intrinsics.checkNotNullExpressionValue(imvGarageChecked, "imvGarageChecked");
            ViewExtensionKt.hide(imvGarageChecked);
            ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvHistoryTripsChecked.setActivated(false);
            ImageView imvHistoryTripsChecked = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvHistoryTripsChecked;
            Intrinsics.checkNotNullExpressionValue(imvHistoryTripsChecked, "imvHistoryTripsChecked");
            ViewExtensionKt.hide(imvHistoryTripsChecked);
            TextView tvBackup = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).tvBackup;
            Intrinsics.checkNotNullExpressionValue(tvBackup, "tvBackup");
            ViewExtensionKt.disable(tvBackup);
        } else {
            ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvAllChecked.setActivated(true);
            ImageView imvAllChecked2 = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvAllChecked;
            Intrinsics.checkNotNullExpressionValue(imvAllChecked2, "imvAllChecked");
            ViewExtensionKt.show(imvAllChecked2);
            ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvGarageChecked.setActivated(true);
            ImageView imvGarageChecked2 = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvGarageChecked;
            Intrinsics.checkNotNullExpressionValue(imvGarageChecked2, "imvGarageChecked");
            ViewExtensionKt.show(imvGarageChecked2);
            ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvHistoryTripsChecked.setActivated(true);
            ImageView imvHistoryTripsChecked2 = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvHistoryTripsChecked;
            Intrinsics.checkNotNullExpressionValue(imvHistoryTripsChecked2, "imvHistoryTripsChecked");
            ViewExtensionKt.show(imvHistoryTripsChecked2);
            TextView tvBackup2 = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).tvBackup;
            Intrinsics.checkNotNullExpressionValue(tvBackup2, "tvBackup");
            ViewExtensionKt.enable(tvBackup2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit bindView$lambda$2(BackupDataFragment backupDataFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvGarageChecked.isActivated()) {
            ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvAllChecked.setActivated(false);
            ImageView imvAllChecked = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvAllChecked;
            Intrinsics.checkNotNullExpressionValue(imvAllChecked, "imvAllChecked");
            ViewExtensionKt.hide(imvAllChecked);
            ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvGarageChecked.setActivated(false);
            ImageView imvGarageChecked = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvGarageChecked;
            Intrinsics.checkNotNullExpressionValue(imvGarageChecked, "imvGarageChecked");
            ViewExtensionKt.hide(imvGarageChecked);
            ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvHistoryTripsChecked.setActivated(false);
            ImageView imvHistoryTripsChecked = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvHistoryTripsChecked;
            Intrinsics.checkNotNullExpressionValue(imvHistoryTripsChecked, "imvHistoryTripsChecked");
            ViewExtensionKt.hide(imvHistoryTripsChecked);
            TextView tvBackup = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).tvBackup;
            Intrinsics.checkNotNullExpressionValue(tvBackup, "tvBackup");
            ViewExtensionKt.disable(tvBackup);
        } else {
            ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvGarageChecked.setActivated(true);
            ImageView imvGarageChecked2 = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvGarageChecked;
            Intrinsics.checkNotNullExpressionValue(imvGarageChecked2, "imvGarageChecked");
            ViewExtensionKt.show(imvGarageChecked2);
            TextView tvBackup2 = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).tvBackup;
            Intrinsics.checkNotNullExpressionValue(tvBackup2, "tvBackup");
            ViewExtensionKt.enable(tvBackup2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit bindView$lambda$3(BackupDataFragment backupDataFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvHistoryTripsChecked.isActivated()) {
            ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvAllChecked.setActivated(false);
            ImageView imvAllChecked = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvAllChecked;
            Intrinsics.checkNotNullExpressionValue(imvAllChecked, "imvAllChecked");
            ViewExtensionKt.hide(imvAllChecked);
            ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvHistoryTripsChecked.setActivated(false);
            ImageView imvHistoryTripsChecked = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvHistoryTripsChecked;
            Intrinsics.checkNotNullExpressionValue(imvHistoryTripsChecked, "imvHistoryTripsChecked");
            ViewExtensionKt.hide(imvHistoryTripsChecked);
        } else {
            ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvGarageChecked.setActivated(true);
            ImageView imvGarageChecked = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvGarageChecked;
            Intrinsics.checkNotNullExpressionValue(imvGarageChecked, "imvGarageChecked");
            ViewExtensionKt.show(imvGarageChecked);
            ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvHistoryTripsChecked.setActivated(true);
            ImageView imvHistoryTripsChecked2 = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvHistoryTripsChecked;
            Intrinsics.checkNotNullExpressionValue(imvHistoryTripsChecked2, "imvHistoryTripsChecked");
            ViewExtensionKt.show(imvHistoryTripsChecked2);
            TextView tvBackup = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).tvBackup;
            Intrinsics.checkNotNullExpressionValue(tvBackup, "tvBackup");
            ViewExtensionKt.enable(tvBackup);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit bindView$lambda$4(BackupDataFragment backupDataFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvCxcSettingsChecked.isActivated()) {
            ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvCxcSettingsChecked.setActivated(false);
            ImageView imvCxcSettingsChecked = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvCxcSettingsChecked;
            Intrinsics.checkNotNullExpressionValue(imvCxcSettingsChecked, "imvCxcSettingsChecked");
            ViewExtensionKt.hide(imvCxcSettingsChecked);
        } else {
            ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvCxcSettingsChecked.setActivated(true);
            ImageView imvCxcSettingsChecked2 = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).imvCxcSettingsChecked;
            Intrinsics.checkNotNullExpressionValue(imvCxcSettingsChecked2, "imvCxcSettingsChecked");
            ViewExtensionKt.show(imvCxcSettingsChecked2);
            TextView tvBackup = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).tvBackup;
            Intrinsics.checkNotNullExpressionValue(tvBackup, "tvBackup");
            ViewExtensionKt.enable(tvBackup);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit bindView$lambda$5(BackupDataFragment backupDataFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).layoutCxcLaptime.isActivated()) {
            ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).layoutCxcLaptime.setActivated(false);
            LinearLayout layoutCxcLaptime = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).layoutCxcLaptime;
            Intrinsics.checkNotNullExpressionValue(layoutCxcLaptime, "layoutCxcLaptime");
            ViewExtensionKt.hide(layoutCxcLaptime);
        } else {
            ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).layoutCxcLaptime.setActivated(true);
            LinearLayout layoutCxcLaptime2 = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).layoutCxcLaptime;
            Intrinsics.checkNotNullExpressionValue(layoutCxcLaptime2, "layoutCxcLaptime");
            ViewExtensionKt.show(layoutCxcLaptime2);
            TextView tvBackup = ((FragmentBackupDataBinding) backupDataFragment.getViewBinding()).tvBackup;
            Intrinsics.checkNotNullExpressionValue(tvBackup, "tvBackup");
            ViewExtensionKt.enable(tvBackup);
        }
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        final SharedFlow<BackupDataViewModel.UiDestination> uiDestination = getViewModel().getUiDestination();
        BackupDataFragment backupDataFragment = this;
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$bindState$$inlined$filterIsInstance$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$bindState$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$bindState$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$bindState$$inlined$filterIsInstance$1$2", f = "BackupDataFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (obj instanceof BackupDataViewModel.UiDestination.Sharing) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = anonymousClass1.I$0;
                        Object obj3 = anonymousClass1.L$2;
                        Object obj4 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        }, new C05131(this)), LifecycleOwnerKt.getLifecycleScope(backupDataFragment));
        final SharedFlow<BackupDataViewModel.UiDestination> uiDestination2 = getViewModel().getUiDestination();
        FlowKt.launchIn(FlowKt.onEach(new Flow<Object>() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$bindState$$inlined$filterIsInstance$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                Object objCollect = uiDestination2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$bindState$$inlined$filterIsInstance$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$bindState$$inlined$filterIsInstance$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
                @DebugMetadata(c = "com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$bindState$$inlined$filterIsInstance$2$2", f = "BackupDataFragment.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, nl = {52}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (obj instanceof BackupDataViewModel.UiDestination.BackupSuccessfullyDialog) {
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = anonymousClass1.I$0;
                        Object obj3 = anonymousClass1.L$2;
                        Object obj4 = anonymousClass1.L$0;
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        }, new AnonymousClass2(this)), LifecycleOwnerKt.getLifecycleScope(backupDataFragment));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$bindState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupDataFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C05131 extends AdaptedFunctionReference implements Function2<BackupDataViewModel.UiDestination.Sharing, Continuation<? super Unit>, Object>, SuspendFunction {
        C05131(Object obj) {
            super(2, obj, BackupDataFragment.class, "showBackUpOption", "showBackUpOption(Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiDestination$Sharing;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(BackupDataViewModel.UiDestination.Sharing sharing, Continuation<? super Unit> continuation) {
            return BackupDataFragment.bindState$showBackUpOption((BackupDataFragment) this.receiver, sharing, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showBackUpOption(BackupDataFragment backupDataFragment, BackupDataViewModel.UiDestination.Sharing sharing, Continuation continuation) {
        backupDataFragment.showBackUpOption(sharing);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: BackupDataFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2<BackupDataViewModel.UiDestination.BackupSuccessfullyDialog, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, BackupDataFragment.class, "showBackupSuccessfullyDialog", "showBackupSuccessfullyDialog(Lcom/piaggio/bike/ui/settings/backup/backup/BackupDataViewModel$UiDestination$BackupSuccessfullyDialog;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(BackupDataViewModel.UiDestination.BackupSuccessfullyDialog backupSuccessfullyDialog, Continuation<? super Unit> continuation) {
            return BackupDataFragment.bindState$showBackupSuccessfullyDialog((BackupDataFragment) this.receiver, backupSuccessfullyDialog, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object bindState$showBackupSuccessfullyDialog(BackupDataFragment backupDataFragment, BackupDataViewModel.UiDestination.BackupSuccessfullyDialog backupSuccessfullyDialog, Continuation continuation) {
        backupDataFragment.showBackupSuccessfullyDialog(backupSuccessfullyDialog);
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    protected void onErrorState(IndicatorState.Error error) {
        String string;
        Intrinsics.checkNotNullParameter(error, "error");
        BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
        if (error.getThrowable() instanceof StorageFullException) {
            String string2 = getString(R.string.settings_backup_error_storage_full_title);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = getString(R.string.settings_backup_error_storage_full_message);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            BaseViewBindingFragment.showErrorDialog$default(this, string2, string3, null, 4, null);
            return;
        }
        Timber.INSTANCE.e(error.getThrowable());
        Throwable throwable = error.getThrowable();
        if (throwable == null || (string = throwable.getLocalizedMessage()) == null) {
            string = getString(R.string.settings_backup_error_common);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        String string4 = getString(R.string.dialog_title_error);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        BaseViewBindingFragment.showErrorDialog$default(this, string4, string, null, 4, null);
    }

    private final void showBackUpOption(final BackupDataViewModel.UiDestination.Sharing destination) {
        BackupOptionDialog.INSTANCE.newInstance(new Function1() { // from class: com.piaggio.bike.ui.settings.backup.backup.BackupDataFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BackupDataFragment.showBackUpOption$lambda$0(this.f$0, destination, (BackupOptionDialog.Option) obj);
            }
        }).show(getParentFragmentManager(), (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showBackUpOption$lambda$0(BackupDataFragment backupDataFragment, BackupDataViewModel.UiDestination.Sharing sharing, BackupOptionDialog.Option option) {
        Intrinsics.checkNotNullParameter(option, "option");
        if (Intrinsics.areEqual(option, BackupOptionDialog.Option.SaveLocal.INSTANCE)) {
            backupDataFragment.showDirectoryPicker(sharing);
        } else {
            if (!Intrinsics.areEqual(option, BackupOptionDialog.Option.Share.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            backupDataFragment.showSharingDialog(sharing);
        }
        return Unit.INSTANCE;
    }

    private final void showSharingDialog(BackupDataViewModel.UiDestination.Sharing destination) {
        Uri uriForFile = FileProvider.getUriForFile(requireContext(), "it.piaggio.motoguzzi.backupfileprovider", destination.getBackupDataFile());
        String name = destination.getBackupDataFile().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Intrinsics.checkNotNull(uriForFile);
        this.sharingBackupDataLauncher.launch(new ShareBackupDataFile.Input(name, uriForFile));
    }

    private final void showDirectoryPicker(BackupDataViewModel.UiDestination.Sharing destination) {
        long length = destination.getBackupDataFile().length();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (length >= ContextExtensionKt.getAvailableBytes(contextRequireContext)) {
            String string = getString(R.string.settings_backup_error_storage_full_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R.string.settings_backup_error_storage_full_message);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            BaseViewBindingFragment.showErrorDialog$default(this, string, string2, null, 4, null);
            return;
        }
        this.saveLocallyBackupDataLauncher.launch(destination.getBackupDataFile());
    }

    private final void showBackupSuccessfullyDialog(BackupDataViewModel.UiDestination.BackupSuccessfullyDialog destination) {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.INFO);
        String string = getString(R.string.settings_backup_successfully_dialog_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        String string2 = getString(R.string.settings_backup_successfully_dialog_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        dialogSettings.setMessage(string2);
        String string3 = getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        dialogSettings.setPositiveButtonLabel(string3);
        dialogSettings.setShowIcon(true);
        dialogSettings.setTitleColor(Integer.valueOf(ContextCompat.getColor(requireContext(), android.R.color.black)));
        dialogSettings.setMessageColor(Integer.valueOf(ContextCompat.getColor(requireContext(), android.R.color.black)));
        showCustomDialog(dialogSettings);
    }
}
