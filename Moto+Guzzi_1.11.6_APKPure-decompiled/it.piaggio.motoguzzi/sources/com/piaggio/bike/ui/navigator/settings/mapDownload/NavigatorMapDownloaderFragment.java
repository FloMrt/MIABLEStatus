package com.piaggio.bike.ui.navigator.settings.mapDownload;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.snackbar.Snackbar;
import com.here.sdk.core.threading.TaskHandle;
import com.here.sdk.maploader.CatalogUpdateInfo;
import com.here.sdk.maploader.CatalogUpdateProgressListener;
import com.here.sdk.maploader.CatalogUpdateTask;
import com.here.sdk.maploader.CatalogsUpdateInfoCallback;
import com.here.sdk.maploader.DeletedRegionsCallback;
import com.here.sdk.maploader.DownloadableRegionsCallback;
import com.here.sdk.maploader.MapLoaderError;
import com.here.sdk.maploader.Region;
import com.here.sdk.maploader.RegionId;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.databinding.FragmentNavigatorMapDownloadBinding;
import com.piaggio.bike.ui.commons.DialogsKt;
import com.piaggio.bike.ui.commons.dialog.MessageDialogKt;
import dagger.hilt.android.AndroidEntryPoint;
import it.dtales.aprilia.navigator.OfflineMapManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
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
import timber.log.Timber;

/* JADX INFO: compiled from: NavigatorMapDownloaderFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001<B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0016H\u0002J\"\u0010\u001d\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0016J\u0018\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0016J\u0012\u0010(\u001a\u00020\u00162\b\u0010)\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010*\u001a\u00020\u00162\b\u0010)\u001a\u0004\u0018\u00010\u001fH\u0016J \u0010+\u001a\u00020\u00162\b\u0010,\u001a\u0004\u0018\u00010\u00112\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00110.H\u0002J\b\u0010/\u001a\u00020\u0016H\u0002J\b\u00100\u001a\u00020\u0016H\u0002J\u0010\u00101\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0011H\u0002J\u0010\u00105\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0011H\u0002J\b\u00108\u001a\u00020\u0016H\u0002J\b\u00109\u001a\u00020:H\u0002J\b\u0010;\u001a\u00020\u0016H\u0016R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/piaggio/bike/ui/navigator/settings/mapDownload/NavigatorMapDownloaderFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentNavigatorMapDownloadBinding;", "Lcom/here/sdk/maploader/DownloadableRegionsCallback;", "Lcom/here/sdk/maploader/CatalogUpdateProgressListener;", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "offlineMapManager", "Lit/dtales/aprilia/navigator/OfflineMapManager;", "getOfflineMapManager", "()Lit/dtales/aprilia/navigator/OfflineMapManager;", "setOfflineMapManager", "(Lit/dtales/aprilia/navigator/OfflineMapManager;)V", "currentMapPackage", "Lit/dtales/aprilia/navigator/OfflineMapManager$MapPackage;", "downloadSnackbar", "Lcom/google/android/material/snackbar/Snackbar;", "actionFun", "Lkotlin/Function1;", "", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "initUIElements", "onCompleted", "mapLoaderError", "Lcom/here/sdk/maploader/MapLoaderError;", "downloadableRegions", "", "Lcom/here/sdk/maploader/Region;", "onProgress", "regionId", "Lcom/here/sdk/maploader/RegionId;", "progress", "", "onPause", "error", "onComplete", "refreshListView", "rootMapPackage", "list", "", "refreshList", "interruptCurrentOperation", "askForUninstallMapPackage", "mapPackage", "uninstallCallback", "Lcom/here/sdk/maploader/DeletedRegionsCallback;", "uninstallMapPackage", "mapUpdateCallback", "Lcom/here/sdk/maploader/CatalogsUpdateInfoCallback;", "checkForMapUpdate", "isOperationInProgress", "", "onDestroyView", "Listener", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class NavigatorMapDownloaderFragment extends Hilt_NavigatorMapDownloaderFragment<FragmentNavigatorMapDownloadBinding> implements DownloadableRegionsCallback, CatalogUpdateProgressListener {
    private final String TAG;
    private final Function1<OfflineMapManager.MapPackage, Unit> actionFun;
    private OfflineMapManager.MapPackage currentMapPackage;
    private Snackbar downloadSnackbar;
    private final CatalogsUpdateInfoCallback mapUpdateCallback;

    @Inject
    public OfflineMapManager offlineMapManager;
    private final DeletedRegionsCallback uninstallCallback;

    /* JADX INFO: compiled from: NavigatorMapDownloaderFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/navigator/settings/mapDownload/NavigatorMapDownloaderFragment$Listener;", "", "launchDownloadMaps", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Listener {
        void launchDownloadMaps();
    }

    /* JADX INFO: compiled from: NavigatorMapDownloaderFragment.kt */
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
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[MapLoaderError.values().length];
            try {
                iArr2[MapLoaderError.REQUEST_LIMIT_REACHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[MapLoaderError.NETWORK_CONNECTION_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[MapLoaderError.OFFLINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[MapLoaderError.TIME_OUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[MapLoaderError.OPERATION_CANCELLED.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uninstallMapPackage$lambda$0(View view) {
    }

    @Override // com.here.sdk.maploader.CatalogUpdateProgressListener
    public void onPause(MapLoaderError error) {
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorMapDownloaderFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentNavigatorMapDownloadBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentNavigatorMapDownloadBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentNavigatorMapDownloadBinding;", 0);
        }

        public final FragmentNavigatorMapDownloadBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentNavigatorMapDownloadBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentNavigatorMapDownloadBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public NavigatorMapDownloaderFragment() {
        super(AnonymousClass1.INSTANCE);
        this.TAG = NavigatorMapDownloaderFragment.class.getName();
        this.actionFun = new Function1() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigatorMapDownloaderFragment.actionFun$lambda$0(this.f$0, (OfflineMapManager.MapPackage) obj);
            }
        };
        this.uninstallCallback = new DeletedRegionsCallback() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderFragment$$ExternalSyntheticLambda4
            @Override // com.here.sdk.maploader.DeletedRegionsCallback
            public final void onCompleted(MapLoaderError mapLoaderError, List list) {
                NavigatorMapDownloaderFragment.uninstallCallback$lambda$0(this.f$0, mapLoaderError, list);
            }
        };
        this.mapUpdateCallback = new CatalogsUpdateInfoCallback() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderFragment$$ExternalSyntheticLambda5
            @Override // com.here.sdk.maploader.CatalogsUpdateInfoCallback
            public final void apply(MapLoaderError mapLoaderError, List list) {
                NavigatorMapDownloaderFragment.mapUpdateCallback$lambda$0(this.f$0, mapLoaderError, list);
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
    public static final Unit actionFun$lambda$0(NavigatorMapDownloaderFragment navigatorMapDownloaderFragment, OfflineMapManager.MapPackage mapPackage) {
        OfflineMapManager.PackageInstallationState installationState = mapPackage.getInstallationState();
        if ((installationState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[installationState.ordinal()]) == 1) {
            navigatorMapDownloaderFragment.askForUninstallMapPackage(mapPackage);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((FragmentNavigatorMapDownloadBinding) getViewBinding()).mapDownloadedRecyclerView.addItemDecoration(new DividerItemDecoration(view.getContext(), 1));
        ((FragmentNavigatorMapDownloadBinding) getViewBinding()).mapDownloadedRecyclerView.setAdapter(new MapRecyclerViewAdapter(null, new ArrayList(), this.actionFun, null, 8, null));
        if (getOfflineMapManager().getIsManagerSetup()) {
            initUIElements();
        } else {
            showWaitDialog();
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C05111(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderFragment$onViewCreated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigatorMapDownloaderFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderFragment$onViewCreated$1", f = "NavigatorMapDownloaderFragment.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, nl = {80}, s = {}, v = 2)
    static final class C05111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05111(Continuation<? super C05111> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NavigatorMapDownloaderFragment.this.new C05111(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05111) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Log.d(NavigatorMapDownloaderFragment.this.TAG, "setup offline manager call");
                    this.label = 1;
                    if (NavigatorMapDownloaderFragment.this.getOfflineMapManager().setupOfflineMapManager(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                Timber.INSTANCE.e(e);
            }
            BaseFragment.dismissWaitDialog$default(NavigatorMapDownloaderFragment.this, 0L, 1, null);
            NavigatorMapDownloaderFragment.this.initUIElements();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void initUIElements() {
        ((FragmentNavigatorMapDownloadBinding) getViewBinding()).mapDownloadedDownloadMaps.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorMapDownloaderFragment.initUIElements$lambda$0(this.f$0, view);
            }
        });
        ((FragmentNavigatorMapDownloadBinding) getViewBinding()).mapDownloadedUpdateButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.checkForMapUpdate();
            }
        });
        showWaitDialog();
        getOfflineMapManager().getDownloadableRegions(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUIElements$lambda$0(NavigatorMapDownloaderFragment navigatorMapDownloaderFragment, View view) {
        KeyEventDispatcher.Component componentRequireActivity = navigatorMapDownloaderFragment.requireActivity();
        Listener listener = componentRequireActivity instanceof Listener ? (Listener) componentRequireActivity : null;
        if (listener != null) {
            listener.launchDownloadMaps();
        }
    }

    @Override // com.here.sdk.maploader.DownloadableRegionsCallback
    public void onCompleted(MapLoaderError mapLoaderError, List<Region> downloadableRegions) {
        Log.d("[DEBUG]", "on get downloadable regions completed");
        BaseFragment.dismissWaitDialog$default(this, 0L, 1, null);
        if (mapLoaderError == null) {
            if (downloadableRegions != null) {
                getOfflineMapManager().setDownloadableRegions(downloadableRegions);
                refreshList();
                return;
            }
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$1[mapLoaderError.ordinal()];
        if (i == 1) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            DialogsKt.showToast$default(contextRequireContext, R.string.map_downloader_downloader_busy, 0, 2, (Object) null);
        } else if (i == 2 || i == 3 || i == 4) {
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            DialogsKt.showToast$default(contextRequireContext2, R.string.error_network_no_connectivity, 0, 2, (Object) null);
        } else {
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            DialogsKt.showToast$default(contextRequireContext3, R.string.error_generic_unknown_retry, 0, 2, (Object) null);
        }
    }

    @Override // com.here.sdk.maploader.CatalogUpdateProgressListener
    public void onProgress(RegionId regionId, int progress) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Snackbar snackbar = this.downloadSnackbar;
        if (snackbar != null) {
            snackbar.setText(R.string.map_downloader_install_in_progress);
        }
    }

    @Override // com.here.sdk.maploader.CatalogUpdateProgressListener
    public void onComplete(MapLoaderError error) {
        Log.d("[DEBUG]", "onPerformMapDataUpdateComplete");
        Snackbar snackbar = this.downloadSnackbar;
        if (snackbar != null) {
            snackbar.dismiss();
        }
        getOfflineMapManager().setMapUpdateTask(null);
        if (error != null) {
            int i = WhenMappings.$EnumSwitchMapping$1[error.ordinal()];
            if (i == 3 || i == 4) {
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                DialogsKt.showToast$default(contextRequireContext, R.string.error_network_no_connectivity, 0, 2, (Object) null);
                return;
            } else if (i == 5) {
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                DialogsKt.showToast$default(contextRequireContext2, R.string.map_downloader_operation_interrupted, 0, 2, (Object) null);
                return;
            } else {
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                DialogsKt.showToast$default(contextRequireContext3, R.string.error_generic_unknown_retry, 0, 2, (Object) null);
                return;
            }
        }
        refreshList();
        Context contextRequireContext4 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
        DialogsKt.showToast$default(contextRequireContext4, R.string.map_downloader_update_map_complete, 0, 2, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void refreshListView(OfflineMapManager.MapPackage rootMapPackage, List<OfflineMapManager.MapPackage> list) {
        List<OfflineMapManager.MapPackage> mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.sortedWith(list, new Comparator() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderFragment$refreshListView$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((OfflineMapManager.MapPackage) t).getName(), ((OfflineMapManager.MapPackage) t2).getName());
            }
        }));
        ((FragmentNavigatorMapDownloadBinding) getViewBinding()).mapDownloadedNoMapsDownloaded.setVisibility(!mutableList.isEmpty() ? 8 : 0);
        RecyclerView.Adapter adapter = ((FragmentNavigatorMapDownloadBinding) getViewBinding()).mapDownloadedRecyclerView.getAdapter();
        MapRecyclerViewAdapter mapRecyclerViewAdapter = adapter instanceof MapRecyclerViewAdapter ? (MapRecyclerViewAdapter) adapter : null;
        if (mapRecyclerViewAdapter != null) {
            mapRecyclerViewAdapter.updateData(rootMapPackage, mutableList);
        }
    }

    private final void refreshList() {
        OfflineMapManager.MapPackage mapPackageCreateRootMapPackage = getOfflineMapManager().createRootMapPackage();
        this.currentMapPackage = mapPackageCreateRootMapPackage;
        if (mapPackageCreateRootMapPackage != null) {
            refreshListView(null, getOfflineMapManager().getInstalledMaps(mapPackageCreateRootMapPackage));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void interruptCurrentOperation() {
        TaskHandle updaterTask = getOfflineMapManager().getUpdaterTask();
        if (updaterTask != null) {
            updaterTask.cancel();
        }
        CatalogUpdateTask mapUpdateTask = getOfflineMapManager().getMapUpdateTask();
        if (mapUpdateTask != null) {
            mapUpdateTask.cancel();
        }
        Snackbar snackbar = this.downloadSnackbar;
        if (snackbar != null) {
            snackbar.setText(R.string.map_downloader_operation_interrupting);
        }
    }

    private final void askForUninstallMapPackage(final OfflineMapManager.MapPackage mapPackage) {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        MessageDialogKt.createMessageDialog(fragmentActivityRequireActivity, "", getString(R.string.map_downloader_uninstall_alert_message), (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigatorMapDownloaderFragment.askForUninstallMapPackage$lambda$0(this.f$0, mapPackage);
            }
        }, (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit askForUninstallMapPackage$lambda$0(NavigatorMapDownloaderFragment navigatorMapDownloaderFragment, OfflineMapManager.MapPackage mapPackage) {
        navigatorMapDownloaderFragment.uninstallMapPackage(mapPackage);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uninstallCallback$lambda$0(NavigatorMapDownloaderFragment navigatorMapDownloaderFragment, MapLoaderError mapLoaderError, List list) {
        Snackbar snackbar = navigatorMapDownloaderFragment.downloadSnackbar;
        if (snackbar != null) {
            snackbar.dismiss();
        }
        if (mapLoaderError == null) {
            navigatorMapDownloaderFragment.getOfflineMapManager().clearMapCache();
            Context contextRequireContext = navigatorMapDownloaderFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            DialogsKt.showToast$default(contextRequireContext, R.string.map_downloader_uninstall_complete, 0, 2, (Object) null);
            if (list != null) {
                navigatorMapDownloaderFragment.getOfflineMapManager().updateInstalledRegions();
                navigatorMapDownloaderFragment.refreshList();
                return;
            }
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$1[mapLoaderError.ordinal()];
        if (i == 3 || i == 4) {
            Context contextRequireContext2 = navigatorMapDownloaderFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            DialogsKt.showToast$default(contextRequireContext2, R.string.error_network_no_connectivity, 0, 2, (Object) null);
        } else if (i == 5) {
            Context contextRequireContext3 = navigatorMapDownloaderFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            DialogsKt.showToast$default(contextRequireContext3, R.string.map_downloader_operation_interrupted, 0, 2, (Object) null);
        } else {
            Context contextRequireContext4 = navigatorMapDownloaderFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
            DialogsKt.showToast$default(contextRequireContext4, R.string.error_generic_unknown_retry, 0, 2, (Object) null);
        }
    }

    private final void uninstallMapPackage(OfflineMapManager.MapPackage mapPackage) {
        Log.d(this.TAG, "uninstall map package");
        getOfflineMapManager().deleteMap(mapPackage, this.uninstallCallback);
        Snackbar action = Snackbar.make(requireView(), R.string.map_downloader_uninstall_start, -2).setAction(R.string.cancel, new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NavigatorMapDownloaderFragment.uninstallMapPackage$lambda$0(view);
            }
        });
        this.downloadSnackbar = action;
        if (action != null) {
            action.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mapUpdateCallback$lambda$0(NavigatorMapDownloaderFragment navigatorMapDownloaderFragment, MapLoaderError mapLoaderError, List list) {
        boolean z;
        Log.d("[DEBUG]", "onCheckForUpdateComplete");
        navigatorMapDownloaderFragment.getOfflineMapManager().setUpdaterTask(null);
        if (mapLoaderError != null) {
            int i = WhenMappings.$EnumSwitchMapping$1[mapLoaderError.ordinal()];
            if (i == 3 || i == 4) {
                Context contextRequireContext = navigatorMapDownloaderFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                DialogsKt.showToast$default(contextRequireContext, R.string.error_network_no_connectivity, 0, 2, (Object) null);
                return;
            } else if (i == 5) {
                Context contextRequireContext2 = navigatorMapDownloaderFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                DialogsKt.showToast$default(contextRequireContext2, R.string.map_downloader_operation_interrupted, 0, 2, (Object) null);
                return;
            } else {
                Context contextRequireContext3 = navigatorMapDownloaderFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                DialogsKt.showToast$default(contextRequireContext3, R.string.error_generic_unknown_retry, 0, 2, (Object) null);
                return;
            }
        }
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            Log.d("[DEBUG]", "PERFORM MAP UPDATE");
            Intrinsics.checkNotNull(list);
            Iterator it2 = list.iterator();
            loop0: while (true) {
                z = true;
                while (true) {
                    if (!it2.hasNext()) {
                        break loop0;
                    }
                    CatalogUpdateInfo catalogUpdateInfo = (CatalogUpdateInfo) it2.next();
                    if (z) {
                        OfflineMapManager offlineMapManager = navigatorMapDownloaderFragment.getOfflineMapManager();
                        Intrinsics.checkNotNull(catalogUpdateInfo);
                        if (offlineMapManager.performMapDataUpdate(catalogUpdateInfo, navigatorMapDownloaderFragment)) {
                            break;
                        }
                    }
                    z = false;
                }
            }
            if (!z) {
                Context contextRequireContext4 = navigatorMapDownloaderFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                DialogsKt.showToast$default(contextRequireContext4, R.string.map_downloader_downloader_busy, 0, 2, (Object) null);
                Snackbar snackbar = navigatorMapDownloaderFragment.downloadSnackbar;
                if (snackbar != null) {
                    snackbar.dismiss();
                    return;
                }
                return;
            }
            Snackbar snackbar2 = navigatorMapDownloaderFragment.downloadSnackbar;
            if (snackbar2 != null) {
                snackbar2.setText(R.string.map_downloader_update_map_start);
                return;
            }
            return;
        }
        Context contextRequireContext5 = navigatorMapDownloaderFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
        DialogsKt.showToast$default(contextRequireContext5, R.string.map_downloader_update_map_already_up_to_date, 0, 2, (Object) null);
        Snackbar snackbar3 = navigatorMapDownloaderFragment.downloadSnackbar;
        if (snackbar3 != null) {
            snackbar3.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkForMapUpdate() {
        Log.d("[DEBUG]", "check for map update");
        if (getOfflineMapManager().checkForUpdate(this.mapUpdateCallback)) {
            Snackbar action = Snackbar.make(requireView(), R.string.map_downloader_update_map_check, -2).setAction(R.string.cancel, new View.OnClickListener() { // from class: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderFragment$$ExternalSyntheticLambda0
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

    private final boolean isOperationInProgress() {
        Snackbar snackbar = this.downloadSnackbar;
        if (snackbar != null) {
            return snackbar.isShownOrQueued();
        }
        return false;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (getOfflineMapManager().getIsManagerSetup()) {
            getOfflineMapManager().cancelCurrentOperation();
        }
    }
}
