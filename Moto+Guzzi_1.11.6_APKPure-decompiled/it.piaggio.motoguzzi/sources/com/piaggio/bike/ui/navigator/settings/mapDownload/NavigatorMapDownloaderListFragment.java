package com.piaggio.bike.ui.navigator.settings.mapDownload;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.appdoit.utils.network.NetworkUtilsKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.snackbar.Snackbar;
import com.hella.pmp3lib.BLE;
import com.here.sdk.maploader.DeletedRegionsCallback;
import com.here.sdk.maploader.DownloadRegionsStatusListener;
import com.here.sdk.maploader.MapLoaderError;
import com.here.sdk.maploader.RegionId;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.databinding.FragmentNavigatorMapListDownloadBinding;
import com.piaggio.bike.ui.commons.DialogsKt;
import com.piaggio.bike.ui.commons.dialog.MessageDialogKt;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import it.dtales.aprilia.navigator.OfflineMapManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: NavigatorMapDownloaderListFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0015H\u0002J\b\u0010\u001d\u001a\u00020\u0015H\u0016J\u001e\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\n2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0!H\u0002J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\nH\u0002J\b\u0010$\u001a\u00020\u0015H\u0002J\u0010\u0010%\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\nH\u0002J\b\u0010&\u001a\u00020\u0015H\u0002J\u0010\u0010'\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\nH\u0002J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\nH\u0002J\b\u0010)\u001a\u00020*H\u0002J\"\u0010+\u001a\u00020\u00152\b\u0010,\u001a\u0004\u0018\u00010-2\u000e\u0010.\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010/H\u0016J\u0018\u00101\u001a\u00020\u00152\u0006\u00102\u001a\u0002002\u0006\u00103\u001a\u000204H\u0016J\u0012\u00105\u001a\u00020\u00152\b\u00106\u001a\u0004\u0018\u00010-H\u0016J\"\u00107\u001a\u00020\u00152\b\u0010,\u001a\u0004\u0018\u00010-2\u000e\u0010.\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010/H\u0016J\b\u00108\u001a\u00020\u0015H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/piaggio/bike/ui/navigator/settings/mapDownload/NavigatorMapDownloaderListFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentNavigatorMapListDownloadBinding;", "Lcom/here/sdk/maploader/DownloadRegionsStatusListener;", "Lcom/here/sdk/maploader/DeletedRegionsCallback;", "<init>", "()V", "TAG", "", "currentMapPackage", "Lit/dtales/aprilia/navigator/OfflineMapManager$MapPackage;", "offlineMapManager", "Lit/dtales/aprilia/navigator/OfflineMapManager;", "getOfflineMapManager", "()Lit/dtales/aprilia/navigator/OfflineMapManager;", "setOfflineMapManager", "(Lit/dtales/aprilia/navigator/OfflineMapManager;)V", "downloadSnackbar", "Lcom/google/android/material/snackbar/Snackbar;", "actionFun", "Lkotlin/Function1;", "", "selectFun", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "initUIElements", "onBackPressedFragment", "refreshListView", "rootPackage", "list", "", "installMapPackage", "mapPackage", "refreshCurrentList", "startInstallMapPackage", "interruptCurrentOperation", "askForUninstallMapPackage", "uninstallMapPackage", "isOperationInProgress", "", "onDownloadRegionsComplete", "error", "Lcom/here/sdk/maploader/MapLoaderError;", "regionIDs", "", "Lcom/here/sdk/maploader/RegionId;", "onProgress", "id", "progress", "", "onPause", "p0", "onCompleted", "onDestroy", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class NavigatorMapDownloaderListFragment extends Hilt_NavigatorMapDownloaderListFragment<FragmentNavigatorMapListDownloadBinding> implements DownloadRegionsStatusListener, DeletedRegionsCallback {
    private final String TAG;
    private final Function1<OfflineMapManager.MapPackage, Unit> actionFun;
    private OfflineMapManager.MapPackage currentMapPackage;
    private Snackbar downloadSnackbar;

    @Inject
    public OfflineMapManager offlineMapManager;
    private final Function1<OfflineMapManager.MapPackage, Unit> selectFun;

    /* JADX INFO: compiled from: NavigatorMapDownloaderListFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OfflineMapManager.PackageInstallationState.values().length];
            try {
                iArr[OfflineMapManager.PackageInstallationState.INSTALLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OfflineMapManager.PackageInstallationState.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OfflineMapManager.PackageInstallationState.NOT_INSTALLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OfflineMapManager.PackageInstallationState.PARTIAL_INSTALLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[MapLoaderError.values().length];
            try {
                iArr2[MapLoaderError.OPERATION_CANCELLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[MapLoaderError.OFFLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[MapLoaderError.TIME_OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uninstallMapPackage$lambda$0(View view) {
    }

    @Override // com.here.sdk.maploader.DownloadRegionsStatusListener
    public void onPause(MapLoaderError p0) {
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderListFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorMapDownloaderListFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentNavigatorMapListDownloadBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentNavigatorMapListDownloadBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentNavigatorMapListDownloadBinding;", 0);
        }

        public final FragmentNavigatorMapListDownloadBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentNavigatorMapListDownloadBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentNavigatorMapListDownloadBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public NavigatorMapDownloaderListFragment() {
        super(AnonymousClass1.INSTANCE);
        this.TAG = "[DEBUG NMDLF]";
        this.actionFun = new Function1() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderListFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigatorMapDownloaderListFragment.actionFun$lambda$0(this.f$0, (OfflineMapManager.MapPackage) obj);
            }
        };
        this.selectFun = new Function1() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderListFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigatorMapDownloaderListFragment.selectFun$lambda$0(this.f$0, (OfflineMapManager.MapPackage) obj);
            }
        };
    }

    public final OfflineMapManager getOfflineMapManager() {
        OfflineMapManager offlineMapManager = this.offlineMapManager;
        if (offlineMapManager != null) {
            return offlineMapManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("offlineMapManager");
        return null;
    }

    public final void setOfflineMapManager(OfflineMapManager offlineMapManager) {
        Intrinsics.checkNotNullParameter(offlineMapManager, "<set-?>");
        this.offlineMapManager = offlineMapManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit actionFun$lambda$0(NavigatorMapDownloaderListFragment navigatorMapDownloaderListFragment, OfflineMapManager.MapPackage mapPackage) {
        OfflineMapManager.PackageInstallationState installationState = mapPackage.getInstallationState();
        int i = installationState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[installationState.ordinal()];
        if (i == 1) {
            navigatorMapDownloaderListFragment.askForUninstallMapPackage(mapPackage);
        } else if (i == 3 || i == 4) {
            navigatorMapDownloaderListFragment.installMapPackage(mapPackage);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit selectFun$lambda$0(NavigatorMapDownloaderListFragment navigatorMapDownloaderListFragment, OfflineMapManager.MapPackage mapPackage) {
        OfflineMapManager.MapPackage mapPackage2 = navigatorMapDownloaderListFragment.currentMapPackage;
        if (Intrinsics.areEqual(mapPackage2 != null ? mapPackage2.getId() : null, mapPackage.getId())) {
            return Unit.INSTANCE;
        }
        List<OfflineMapManager.MapPackage> children = mapPackage.getChildren();
        if ((children.isEmpty() ? null : children) != null) {
            navigatorMapDownloaderListFragment.currentMapPackage = mapPackage;
            navigatorMapDownloaderListFragment.refreshListView(mapPackage, mapPackage.getChildren());
            ((FragmentNavigatorMapListDownloadBinding) navigatorMapDownloaderListFragment.getViewBinding()).mapDownloadBackLabel.setText(mapPackage.getName());
            ((FragmentNavigatorMapListDownloadBinding) navigatorMapDownloaderListFragment.getViewBinding()).mapDownloadBackButton.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setShouldOverrideOnBackPressed(true);
        ((FragmentNavigatorMapListDownloadBinding) getViewBinding()).mapDownloadRecyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
        ((FragmentNavigatorMapListDownloadBinding) getViewBinding()).mapDownloadRecyclerView.addItemDecoration(new DividerItemDecoration(view.getContext(), 1));
        ((FragmentNavigatorMapListDownloadBinding) getViewBinding()).mapDownloadRecyclerView.setAdapter(new MapRecyclerViewAdapter(null, new ArrayList(), this.actionFun, this.selectFun));
        if (getOfflineMapManager().getIsManagerSetup()) {
            this.currentMapPackage = getOfflineMapManager().getRootMapPackage();
            initUIElements();
        } else {
            showWaitDialog();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new C05121(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderListFragment$onViewCreated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigatorMapDownloaderListFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderListFragment$onViewCreated$1", f = "NavigatorMapDownloaderListFragment.kt", i = {}, l = {BLE.Interfaces.BLEOperationCallback.EVENT_ID_TRIP_DATA_B4}, m = "invokeSuspend", n = {}, nl = {107}, s = {}, v = 2)
    static final class C05121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05121(Continuation<? super C05121> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NavigatorMapDownloaderListFragment.this.new C05121(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05121) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (NavigatorMapDownloaderListFragment.this.getOfflineMapManager().setupOfflineMapManager(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BaseFragment.dismissWaitDialog$default(NavigatorMapDownloaderListFragment.this, 0L, 1, null);
            NavigatorMapDownloaderListFragment navigatorMapDownloaderListFragment = NavigatorMapDownloaderListFragment.this;
            navigatorMapDownloaderListFragment.currentMapPackage = navigatorMapDownloaderListFragment.getOfflineMapManager().getRootMapPackage();
            NavigatorMapDownloaderListFragment.this.initUIElements();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void initUIElements() {
        OfflineMapManager.MapPackage rootMapPackage = getOfflineMapManager().getRootMapPackage();
        if (rootMapPackage != null) {
            ((FragmentNavigatorMapListDownloadBinding) getViewBinding()).mapDownloadBackLabel.setText(rootMapPackage.getName());
            ((FragmentNavigatorMapListDownloadBinding) getViewBinding()).mapDownloadBackButton.setVisibility(8);
            refreshListView(rootMapPackage, rootMapPackage.getChildren());
        }
        ((FragmentNavigatorMapListDownloadBinding) getViewBinding()).mapDownloadBackButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderListFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorMapDownloaderListFragment.initUIElements$lambda$1(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void initUIElements$lambda$1(NavigatorMapDownloaderListFragment navigatorMapDownloaderListFragment, View view) {
        OfflineMapManager.MapPackage mapPackage = navigatorMapDownloaderListFragment.currentMapPackage;
        if (mapPackage != null) {
            if (mapPackage.getParentId() != null) {
                OfflineMapManager.MapPackage mapPackageFindMapPackageById = navigatorMapDownloaderListFragment.getOfflineMapManager().findMapPackageById(mapPackage.getParentId());
                navigatorMapDownloaderListFragment.currentMapPackage = mapPackageFindMapPackageById;
                if (mapPackageFindMapPackageById != null) {
                    navigatorMapDownloaderListFragment.refreshListView(mapPackageFindMapPackageById, mapPackageFindMapPackageById.getChildren());
                    ((FragmentNavigatorMapListDownloadBinding) navigatorMapDownloaderListFragment.getViewBinding()).mapDownloadBackLabel.setText(mapPackageFindMapPackageById.getName());
                    return;
                }
                return;
            }
            if (mapPackage.getPackageName() != null) {
                OfflineMapManager.MapPackage rootMapPackage = navigatorMapDownloaderListFragment.getOfflineMapManager().getRootMapPackage();
                navigatorMapDownloaderListFragment.currentMapPackage = rootMapPackage;
                if (rootMapPackage != null) {
                    navigatorMapDownloaderListFragment.refreshListView(rootMapPackage, rootMapPackage.getChildren());
                    ((FragmentNavigatorMapListDownloadBinding) navigatorMapDownloaderListFragment.getViewBinding()).mapDownloadBackLabel.setText(rootMapPackage.getName());
                    ((FragmentNavigatorMapListDownloadBinding) navigatorMapDownloaderListFragment.getViewBinding()).mapDownloadBackButton.setVisibility(8);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseFragment
    public void onBackPressedFragment() {
        if (isOperationInProgress()) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            DialogsKt.showToast$default(contextRequireContext, R.string.map_downloader_downloader_busy_before_exit, 0, 2, (Object) null);
            return;
        }
        if (((FragmentNavigatorMapListDownloadBinding) getViewBinding()).mapDownloadBackButton.getVisibility() == 0) {
            OfflineMapManager.MapPackage mapPackage = this.currentMapPackage;
            if (mapPackage != null) {
                if (mapPackage.getParentId() != null) {
                    OfflineMapManager.MapPackage mapPackageFindMapPackageById = getOfflineMapManager().findMapPackageById(mapPackage.getParentId());
                    this.currentMapPackage = mapPackageFindMapPackageById;
                    if (mapPackageFindMapPackageById != null) {
                        refreshListView(mapPackageFindMapPackageById, mapPackageFindMapPackageById.getChildren());
                        ((FragmentNavigatorMapListDownloadBinding) getViewBinding()).mapDownloadBackLabel.setText(mapPackageFindMapPackageById.getName());
                        return;
                    }
                    return;
                }
                if (mapPackage.getPackageName() != null) {
                    OfflineMapManager.MapPackage rootMapPackage = getOfflineMapManager().getRootMapPackage();
                    this.currentMapPackage = rootMapPackage;
                    if (rootMapPackage != null) {
                        refreshListView(rootMapPackage, rootMapPackage.getChildren());
                        ((FragmentNavigatorMapListDownloadBinding) getViewBinding()).mapDownloadBackLabel.setText(rootMapPackage.getName());
                        ((FragmentNavigatorMapListDownloadBinding) getViewBinding()).mapDownloadBackButton.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        setShouldOverrideOnBackPressed(false);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.piaggio.bike.base.BaseActivity");
        ((BaseActivity) fragmentActivityRequireActivity).setShouldOverrideOnBackPressed(true);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity2, "null cannot be cast to non-null type com.piaggio.bike.base.BaseActivity");
        ActivityExtensionKt.replaceFragment$default((BaseActivity) fragmentActivityRequireActivity2, R.id.container, new NavigatorMapDownloaderFragment(), null, 0, 0, 0, 0, false, 252, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void refreshListView(OfflineMapManager.MapPackage rootPackage, List<OfflineMapManager.MapPackage> list) {
        List<OfflineMapManager.MapPackage> mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.sortedWith(list, new Comparator() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderListFragment$refreshListView$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((OfflineMapManager.MapPackage) t).getName(), ((OfflineMapManager.MapPackage) t2).getName());
            }
        }));
        if (Intrinsics.areEqual(rootPackage, getOfflineMapManager().getRootMapPackage())) {
            rootPackage = null;
        }
        RecyclerView.Adapter adapter = ((FragmentNavigatorMapListDownloadBinding) getViewBinding()).mapDownloadRecyclerView.getAdapter();
        MapRecyclerViewAdapter mapRecyclerViewAdapter = adapter instanceof MapRecyclerViewAdapter ? (MapRecyclerViewAdapter) adapter : null;
        if (mapRecyclerViewAdapter != null) {
            mapRecyclerViewAdapter.updateData(rootPackage, mutableList);
        }
    }

    private final void installMapPackage(final OfflineMapManager.MapPackage mapPackage) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (!NetworkUtilsKt.isMobileNetwork(contextRequireContext)) {
            startInstallMapPackage(mapPackage);
            return;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        MessageDialogKt.createMessageDialog$default(fragmentActivityRequireActivity, R.string.map_downloader_download_with_mobile_data_alert_message, new Function0() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderListFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigatorMapDownloaderListFragment.installMapPackage$lambda$0(this.f$0, mapPackage);
            }
        }, (Function0) null, 8, (Object) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit installMapPackage$lambda$0(NavigatorMapDownloaderListFragment navigatorMapDownloaderListFragment, OfflineMapManager.MapPackage mapPackage) {
        navigatorMapDownloaderListFragment.startInstallMapPackage(mapPackage);
        return Unit.INSTANCE;
    }

    private final void refreshCurrentList() {
        RegionId id;
        OfflineMapManager.MapPackage mapPackageFindMapPackageById;
        List<OfflineMapManager.MapPackage> children;
        OfflineMapManager.MapPackage mapPackage = this.currentMapPackage;
        if (mapPackage == null || (id = mapPackage.getId()) == null || (mapPackageFindMapPackageById = getOfflineMapManager().findMapPackageById(id)) == null || (children = mapPackageFindMapPackageById.getChildren()) == null) {
            return;
        }
        refreshListView(mapPackageFindMapPackageById, children);
    }

    private final void startInstallMapPackage(OfflineMapManager.MapPackage mapPackage) {
        Log.d("[DEBUG]", "startInstallMapPackage: " + mapPackage.getName() + " id: " + mapPackage.getId());
        if (getOfflineMapManager().downloadMap(mapPackage, this)) {
            Snackbar action = Snackbar.make(requireView(), R.string.map_downloader_download_start, -2).setAction(R.string.cancel, new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderListFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.interruptCurrentOperation();
                }
            });
            this.downloadSnackbar = action;
            if (action != null) {
                action.show();
                return;
            }
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DialogsKt.showToast$default(contextRequireContext, R.string.map_downloader_downloader_busy, 0, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void interruptCurrentOperation() {
        getOfflineMapManager().cancelCurrentOperation();
        Snackbar snackbar = this.downloadSnackbar;
        if (snackbar != null) {
            snackbar.setText(R.string.map_downloader_operation_interrupting);
        }
    }

    private final void askForUninstallMapPackage(final OfflineMapManager.MapPackage mapPackage) {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        MessageDialogKt.createMessageDialog(fragmentActivityRequireActivity, "", getString(R.string.map_downloader_uninstall_alert_message), (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderListFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigatorMapDownloaderListFragment.askForUninstallMapPackage$lambda$0(this.f$0, mapPackage);
            }
        }, (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderListFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit askForUninstallMapPackage$lambda$0(NavigatorMapDownloaderListFragment navigatorMapDownloaderListFragment, OfflineMapManager.MapPackage mapPackage) {
        navigatorMapDownloaderListFragment.uninstallMapPackage(mapPackage);
        return Unit.INSTANCE;
    }

    private final void uninstallMapPackage(OfflineMapManager.MapPackage mapPackage) {
        Log.d(this.TAG, "uninstall map package");
        getOfflineMapManager().deleteMap(mapPackage, this);
        Snackbar action = Snackbar.make(requireView(), R.string.map_downloader_uninstall_start, -2).setAction(R.string.cancel, new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderListFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorMapDownloaderListFragment.uninstallMapPackage$lambda$0(view);
            }
        });
        this.downloadSnackbar = action;
        if (action != null) {
            action.show();
        }
    }

    private final boolean isOperationInProgress() {
        Snackbar snackbar = this.downloadSnackbar;
        if (snackbar != null) {
            return snackbar.isShownOrQueued();
        }
        return false;
    }

    @Override // com.here.sdk.maploader.DownloadRegionsStatusListener
    public void onDownloadRegionsComplete(MapLoaderError error, List<RegionId> regionIDs) {
        Log.d(this.TAG, "onDownloadRegionsComplete");
        Snackbar snackbar = this.downloadSnackbar;
        if (snackbar != null) {
            snackbar.dismiss();
        }
        if (error == null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            DialogsKt.showToast$default(contextRequireContext, R.string.map_downloader_install_complete, 0, 2, (Object) null);
        } else {
            int i = WhenMappings.$EnumSwitchMapping$1[error.ordinal()];
            if (i == 1) {
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                DialogsKt.showToast$default(contextRequireContext2, R.string.map_downloader_operation_interrupted, 0, 2, (Object) null);
            } else if (i == 2 || i == 3) {
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                DialogsKt.showToast$default(contextRequireContext3, R.string.error_network_no_connectivity, 0, 2, (Object) null);
            } else {
                Context contextRequireContext4 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                DialogsKt.showToast$default(contextRequireContext4, R.string.error_generic_unknown_retry, 0, 2, (Object) null);
            }
        }
        getOfflineMapManager().updateInstalledRegions();
        getOfflineMapManager().createRootMapPackage();
        getOfflineMapManager().getMapDownloaderTasks().clear();
        refreshCurrentList();
    }

    @Override // com.here.sdk.maploader.DownloadRegionsStatusListener
    public void onProgress(RegionId id, int progress) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (progress < 100) {
            Snackbar snackbar = this.downloadSnackbar;
            if (snackbar != null) {
                snackbar.setText(getString(R.string.map_downloader_donwload_progress, Integer.valueOf(progress)));
                return;
            }
            return;
        }
        Snackbar snackbar2 = this.downloadSnackbar;
        if (snackbar2 != null) {
            snackbar2.setText(R.string.map_downloader_install_in_progress);
        }
    }

    @Override // com.here.sdk.maploader.DeletedRegionsCallback
    public void onCompleted(MapLoaderError error, List<RegionId> regionIDs) {
        Snackbar snackbar = this.downloadSnackbar;
        if (snackbar != null) {
            snackbar.dismiss();
        }
        if (error == null) {
            getOfflineMapManager().clearMapCache();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            DialogsKt.showToast$default(contextRequireContext, R.string.map_downloader_uninstall_complete, 0, 2, (Object) null);
            if (regionIDs != null) {
                getOfflineMapManager().updateInstalledRegions();
                getOfflineMapManager().createRootMapPackage();
                refreshCurrentList();
                return;
            }
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$1[error.ordinal()];
        if (i == 1) {
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            DialogsKt.showToast$default(contextRequireContext2, R.string.map_downloader_operation_interrupted, 0, 2, (Object) null);
        } else if (i == 2 || i == 3) {
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            DialogsKt.showToast$default(contextRequireContext3, R.string.error_network_no_connectivity, 0, 2, (Object) null);
        } else {
            Context contextRequireContext4 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
            DialogsKt.showToast$default(contextRequireContext4, R.string.error_generic_unknown_retry, 0, 2, (Object) null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (getOfflineMapManager().getIsManagerSetup()) {
            getOfflineMapManager().cancelCurrentOperation();
        }
    }
}
