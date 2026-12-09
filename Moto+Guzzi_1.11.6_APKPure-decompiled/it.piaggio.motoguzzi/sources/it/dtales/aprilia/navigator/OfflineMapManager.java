package it.dtales.aprilia.navigator;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.here.sdk.core.LanguageCode;
import com.here.sdk.core.engine.SDKNativeEngine;
import com.here.sdk.core.threading.TaskHandle;
import com.here.sdk.maploader.CatalogUpdateInfo;
import com.here.sdk.maploader.CatalogUpdateProgressListener;
import com.here.sdk.maploader.CatalogUpdateTask;
import com.here.sdk.maploader.CatalogsUpdateInfoCallback;
import com.here.sdk.maploader.DeletedRegionsCallback;
import com.here.sdk.maploader.DownloadRegionsStatusListener;
import com.here.sdk.maploader.DownloadableRegionsCallback;
import com.here.sdk.maploader.InstalledRegion;
import com.here.sdk.maploader.InstalledRegionStatus;
import com.here.sdk.maploader.MapDownloader;
import com.here.sdk.maploader.MapDownloaderConstructionCallback;
import com.here.sdk.maploader.MapDownloaderTask;
import com.here.sdk.maploader.MapLoaderError;
import com.here.sdk.maploader.MapLoaderException;
import com.here.sdk.maploader.MapUpdater;
import com.here.sdk.maploader.MapUpdaterConstructionCallback;
import com.here.sdk.maploader.Region;
import com.here.sdk.maploader.RegionId;
import com.here.sdk.maploader.SDKCache;
import com.here.sdk.maploader.SDKCacheCallback;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import org.apache.commons.jexl2.parser.ParserConstants;
import timber.log.Timber;

/* JADX INFO: compiled from: OfflineMapManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 Y2\u00020\u0001:\u0003XYZB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00101\u001a\u000202H\u0086@¢\u0006\u0002\u00103J\u0016\u00104\u001a\u00020(2\u0006\u00105\u001a\u000206H\u0082@¢\u0006\u0002\u00107J\u0016\u00108\u001a\u00020*2\u0006\u00105\u001a\u000206H\u0082@¢\u0006\u0002\u00107J\b\u00109\u001a\u000202H\u0002J\u000e\u0010\u0007\u001a\u0002022\u0006\u0010:\u001a\u00020;J\u0006\u0010<\u001a\u000202J\u0006\u0010=\u001a\u00020\fJ$\u0010>\u001a\u00020\f2\u0006\u0010?\u001a\u00020\u00062\b\u0010@\u001a\u0004\u0018\u00010%2\b\u0010A\u001a\u0004\u0018\u00010BH\u0002J\u0014\u0010C\u001a\b\u0012\u0004\u0012\u00020\f0D2\u0006\u0010E\u001a\u00020\fJ\u000e\u0010F\u001a\u00020.2\u0006\u0010G\u001a\u00020HJ\u0016\u0010I\u001a\u00020.2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020MJ\u0012\u0010N\u001a\u0004\u0018\u00010\f2\b\u0010O\u001a\u0004\u0018\u00010%J\u0016\u0010P\u001a\u00020.2\u0006\u0010Q\u001a\u00020\f2\u0006\u0010R\u001a\u00020SJ\u0016\u0010T\u001a\u0002022\u0006\u0010Q\u001a\u00020\f2\u0006\u0010R\u001a\u00020UJ\u0006\u0010V\u001a\u000202J\u0006\u0010W\u001a\u000202R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u000e¢\u0006\u0004\n\u0002\u0010&R\u000e\u0010'\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020.@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u00100¨\u0006["}, d2 = {"Lit/dtales/aprilia/navigator/OfflineMapManager;", "", "<init>", "()V", "downloadableRegions", "", "Lcom/here/sdk/maploader/Region;", "getDownloadableRegions", "()Ljava/util/List;", "setDownloadableRegions", "(Ljava/util/List;)V", "rootMapPackage", "Lit/dtales/aprilia/navigator/OfflineMapManager$MapPackage;", "getRootMapPackage", "()Lit/dtales/aprilia/navigator/OfflineMapManager$MapPackage;", "setRootMapPackage", "(Lit/dtales/aprilia/navigator/OfflineMapManager$MapPackage;)V", "installedRegions", "getInstalledRegions", "setInstalledRegions", "mapDownloaderTasks", "Lcom/here/sdk/maploader/MapDownloaderTask;", "getMapDownloaderTasks", "updaterTask", "Lcom/here/sdk/core/threading/TaskHandle;", "getUpdaterTask", "()Lcom/here/sdk/core/threading/TaskHandle;", "setUpdaterTask", "(Lcom/here/sdk/core/threading/TaskHandle;)V", "mapUpdateTask", "Lcom/here/sdk/maploader/CatalogUpdateTask;", "getMapUpdateTask", "()Lcom/here/sdk/maploader/CatalogUpdateTask;", "setMapUpdateTask", "(Lcom/here/sdk/maploader/CatalogUpdateTask;)V", "installedRegionIDs", "", "Lcom/here/sdk/maploader/RegionId;", "[Lcom/here/sdk/maploader/RegionId;", "mapDownloader", "Lcom/here/sdk/maploader/MapDownloader;", "mapUpdater", "Lcom/here/sdk/maploader/MapUpdater;", "mapCache", "Lcom/here/sdk/maploader/SDKCache;", "value", "", "isManagerSetup", "()Z", "setupOfflineMapManager", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadMapDownloader", "sdkNativeEngine", "Lcom/here/sdk/core/engine/SDKNativeEngine;", "(Lcom/here/sdk/core/engine/SDKNativeEngine;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadMapUpdater", "getInstalledRegionIDs", "delegate", "Lcom/here/sdk/maploader/DownloadableRegionsCallback;", "updateInstalledRegions", "createRootMapPackage", "createMapPackageFromRegion", "region", "parentRegionId", "parentRegionName", "", "getInstalledMaps", "", "rootPackage", "checkForUpdate", "cb", "Lcom/here/sdk/maploader/CatalogsUpdateInfoCallback;", "performMapDataUpdate", "catalogUpdateInfo", "Lcom/here/sdk/maploader/CatalogUpdateInfo;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/here/sdk/maploader/CatalogUpdateProgressListener;", "findMapPackageById", "id", "downloadMap", "mapPackage", "statusListener", "Lcom/here/sdk/maploader/DownloadRegionsStatusListener;", "deleteMap", "Lcom/here/sdk/maploader/DeletedRegionsCallback;", "clearMapCache", "cancelCurrentOperation", "PackageInstallationState", "Companion", "MapPackage", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OfflineMapManager {
    private static final String TAG = "[DEBUG OMM]";
    private boolean isManagerSetup;
    private SDKCache mapCache;
    private MapDownloader mapDownloader;
    private CatalogUpdateTask mapUpdateTask;
    private MapUpdater mapUpdater;
    private MapPackage rootMapPackage;
    private TaskHandle updaterTask;
    private List<Region> downloadableRegions = new ArrayList();
    private List<Region> installedRegions = new ArrayList();
    private final List<MapDownloaderTask> mapDownloaderTasks = new ArrayList();
    private RegionId[] installedRegionIDs = new RegionId[0];

    /* JADX INFO: compiled from: OfflineMapManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lit/dtales/aprilia/navigator/OfflineMapManager$PackageInstallationState;", "", "<init>", "(Ljava/lang/String;I)V", "INSTALLED", "PENDING", "PARTIAL_INSTALLED", "NOT_INSTALLED", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum PackageInstallationState {
        INSTALLED,
        PENDING,
        PARTIAL_INSTALLED,
        NOT_INSTALLED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<PackageInstallationState> getEntries() {
            return $ENTRIES;
        }
    }

    @Inject
    public OfflineMapManager() {
    }

    public final List<Region> getDownloadableRegions() {
        return this.downloadableRegions;
    }

    public final void setDownloadableRegions(List<Region> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.downloadableRegions = list;
    }

    public final MapPackage getRootMapPackage() {
        return this.rootMapPackage;
    }

    public final void setRootMapPackage(MapPackage mapPackage) {
        this.rootMapPackage = mapPackage;
    }

    public final List<Region> getInstalledRegions() {
        return this.installedRegions;
    }

    public final void setInstalledRegions(List<Region> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.installedRegions = list;
    }

    public final List<MapDownloaderTask> getMapDownloaderTasks() {
        return this.mapDownloaderTasks;
    }

    public final TaskHandle getUpdaterTask() {
        return this.updaterTask;
    }

    public final void setUpdaterTask(TaskHandle taskHandle) {
        this.updaterTask = taskHandle;
    }

    public final CatalogUpdateTask getMapUpdateTask() {
        return this.mapUpdateTask;
    }

    public final void setMapUpdateTask(CatalogUpdateTask catalogUpdateTask) {
        this.mapUpdateTask = catalogUpdateTask;
    }

    /* JADX INFO: renamed from: isManagerSetup, reason: from getter */
    public final boolean getIsManagerSetup() {
        return this.isManagerSetup;
    }

    /* JADX INFO: renamed from: it.dtales.aprilia.navigator.OfflineMapManager$setupOfflineMapManager$2, reason: invalid class name */
    /* JADX INFO: compiled from: OfflineMapManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "it.dtales.aprilia.navigator.OfflineMapManager$setupOfflineMapManager$2", f = "OfflineMapManager.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {ParserConstants.LETTER, ParserConstants.DIGIT}, m = "invokeSuspend", n = {"$this$coroutineScope", "sdkNativeEngine", "downloader", "updater", "$this$coroutineScope", "sdkNativeEngine", "downloader", "updater"}, nl = {ParserConstants.DIGIT, ParserConstants.REGISTER}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = OfflineMapManager.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Deferred deferredAsync$default;
            OfflineMapManager offlineMapManager;
            SDKNativeEngine sDKNativeEngine;
            Deferred deferred;
            OfflineMapManager offlineMapManager2;
            SDKNativeEngine sDKNativeEngine2;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    offlineMapManager = (OfflineMapManager) this.L$4;
                    deferredAsync$default = (Deferred) this.L$3;
                    deferred = (Deferred) this.L$2;
                    sDKNativeEngine = (SDKNativeEngine) this.L$1;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    offlineMapManager2 = (OfflineMapManager) this.L$4;
                    sDKNativeEngine2 = (SDKNativeEngine) this.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                offlineMapManager2.mapUpdater = (MapUpdater) obj;
                OfflineMapManager offlineMapManager3 = OfflineMapManager.this;
                SDKCache sDKCacheFromEngine = SDKCache.fromEngine(sDKNativeEngine2);
                Intrinsics.checkNotNullExpressionValue(sDKCacheFromEngine, "fromEngine(...)");
                offlineMapManager3.mapCache = sDKCacheFromEngine;
                OfflineMapManager.this.getInstalledRegionIDs();
                OfflineMapManager.this.isManagerSetup = true;
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            SDKNativeEngine sharedInstance = SDKNativeEngine.getSharedInstance();
            if (sharedInstance != null) {
                Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new OfflineMapManager$setupOfflineMapManager$2$downloader$1(OfflineMapManager.this, sharedInstance, null), 3, null);
                deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new OfflineMapManager$setupOfflineMapManager$2$updater$1(OfflineMapManager.this, sharedInstance, null), 3, null);
                offlineMapManager = OfflineMapManager.this;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = sharedInstance;
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default2);
                this.L$3 = deferredAsync$default;
                this.L$4 = offlineMapManager;
                this.label = 1;
                Object objAwait = deferredAsync$default2.await(this);
                if (objAwait != coroutine_suspended) {
                    sDKNativeEngine = sharedInstance;
                    obj = objAwait;
                    deferred = deferredAsync$default2;
                }
                return coroutine_suspended;
            }
            throw new RuntimeException("SDKNativeEngine not initialized.");
            offlineMapManager.mapDownloader = (MapDownloader) obj;
            OfflineMapManager offlineMapManager4 = OfflineMapManager.this;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = sDKNativeEngine;
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred);
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
            this.L$4 = offlineMapManager4;
            this.label = 2;
            Object objAwait2 = deferredAsync$default.await(this);
            if (objAwait2 != coroutine_suspended) {
                offlineMapManager2 = offlineMapManager4;
                obj = objAwait2;
                sDKNativeEngine2 = sDKNativeEngine;
                offlineMapManager2.mapUpdater = (MapUpdater) obj;
                OfflineMapManager offlineMapManager5 = OfflineMapManager.this;
                SDKCache sDKCacheFromEngine2 = SDKCache.fromEngine(sDKNativeEngine2);
                Intrinsics.checkNotNullExpressionValue(sDKCacheFromEngine2, "fromEngine(...)");
                offlineMapManager5.mapCache = sDKCacheFromEngine2;
                OfflineMapManager.this.getInstalledRegionIDs();
                OfflineMapManager.this.isManagerSetup = true;
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }

    public final Object setupOfflineMapManager(Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadMapDownloader(SDKNativeEngine sDKNativeEngine, Continuation<? super MapDownloader> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        final SafeContinuation safeContinuation2 = safeContinuation;
        MapDownloader.fromEngineAsync(sDKNativeEngine, new MapDownloaderConstructionCallback() { // from class: it.dtales.aprilia.navigator.OfflineMapManager$loadMapDownloader$2$1
            @Override // com.here.sdk.maploader.MapDownloaderConstructionCallback
            public final void onMapDownloaderConstructedCompleted(MapDownloader downloader) {
                Intrinsics.checkNotNullParameter(downloader, "downloader");
                Continuation<MapDownloader> continuation2 = safeContinuation2;
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m1373constructorimpl(downloader));
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadMapUpdater(SDKNativeEngine sDKNativeEngine, Continuation<? super MapUpdater> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        final SafeContinuation safeContinuation2 = safeContinuation;
        MapUpdater.fromEngineAsync(sDKNativeEngine, new MapUpdaterConstructionCallback() { // from class: it.dtales.aprilia.navigator.OfflineMapManager$loadMapUpdater$2$1
            @Override // com.here.sdk.maploader.MapUpdaterConstructionCallback
            public final void onMapUpdaterConstructe(MapUpdater updater) {
                Intrinsics.checkNotNullParameter(updater, "updater");
                Continuation<MapUpdater> continuation2 = safeContinuation2;
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m1373constructorimpl(updater));
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getInstalledRegionIDs() {
        InstalledRegion[] installedRegionArr = new InstalledRegion[0];
        try {
            MapDownloader mapDownloader = this.mapDownloader;
            if (mapDownloader == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapDownloader");
                mapDownloader = null;
            }
            List<InstalledRegion> installedRegions = mapDownloader.getInstalledRegions();
            Intrinsics.checkNotNullExpressionValue(installedRegions, "getInstalledRegions(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : installedRegions) {
                if (((InstalledRegion) obj).status == InstalledRegionStatus.INSTALLED) {
                    arrayList.add(obj);
                }
            }
            installedRegionArr = (InstalledRegion[]) arrayList.toArray(new InstalledRegion[0]);
        } catch (MapLoaderException e) {
            Timber.INSTANCE.e(e, "Failed to get installed map regions: " + e.getMessage(), new Object[0]);
        }
        ArrayList arrayList2 = new ArrayList(installedRegionArr.length);
        for (InstalledRegion installedRegion : installedRegionArr) {
            arrayList2.add(installedRegion.regionId);
        }
        this.installedRegionIDs = (RegionId[]) arrayList2.toArray(new RegionId[0]);
    }

    public final void getDownloadableRegions(DownloadableRegionsCallback delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        LanguageCodeConverter languageCodeConverter = LanguageCodeConverter.INSTANCE;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        LanguageCode languageCode = languageCodeConverter.getLanguageCode(locale);
        MapDownloader mapDownloader = this.mapDownloader;
        if (mapDownloader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDownloader");
            mapDownloader = null;
        }
        mapDownloader.getDownloadableRegions(languageCode, delegate);
    }

    public final void updateInstalledRegions() {
        getInstalledRegionIDs();
        Iterator<Region> it2 = this.downloadableRegions.iterator();
        while (it2.hasNext()) {
            List<Region> list = it2.next().childRegions;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (ArraysKt.contains(this.installedRegionIDs, ((Region) obj).regionId)) {
                        arrayList.add(obj);
                    }
                }
                this.installedRegions.addAll(arrayList);
                Iterator<Region> it3 = list.iterator();
                while (it3.hasNext()) {
                    List<Region> list2 = it3.next().childRegions;
                    if (list2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : list2) {
                            if (ArraysKt.contains(this.installedRegionIDs, ((Region) obj2).regionId)) {
                                arrayList2.add(obj2);
                            }
                        }
                        this.installedRegions.addAll(arrayList2);
                    }
                }
            }
            CollectionsKt.sortWith(this.installedRegions, new Comparator() { // from class: it.dtales.aprilia.navigator.OfflineMapManager$updateInstalledRegions$$inlined$compareBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((Region) t).name, ((Region) t2).name);
                }
            });
        }
    }

    public final MapPackage createRootMapPackage() {
        MapPackage mapPackage = new MapPackage("World Map");
        List<Region> list = this.downloadableRegions;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(createMapPackageFromRegion((Region) it2.next(), null, null));
        }
        mapPackage.setChildren(arrayList);
        List<MapPackage> children = mapPackage.getChildren();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(children, 10));
        Iterator<T> it3 = children.iterator();
        while (it3.hasNext()) {
            arrayList2.add(Long.valueOf(((MapPackage) it3.next()).getSizeOnNetworkInBytes()));
        }
        Iterator it4 = arrayList2.iterator();
        if (!it4.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it4.next();
        while (it4.hasNext()) {
            next = Long.valueOf(((Number) next).longValue() + ((Number) it4.next()).longValue());
        }
        mapPackage.setSizeOnNetworkInBytes(((Number) next).longValue());
        List<MapPackage> children2 = mapPackage.getChildren();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(children2, 10));
        Iterator<T> it5 = children2.iterator();
        while (it5.hasNext()) {
            arrayList3.add(Long.valueOf(((MapPackage) it5.next()).getSizeOnDiskInBytes()));
        }
        Iterator it6 = arrayList3.iterator();
        if (!it6.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next2 = it6.next();
        while (it6.hasNext()) {
            next2 = Long.valueOf(((Number) next2).longValue() + ((Number) it6.next()).longValue());
        }
        mapPackage.setSizeOnDiskInBytes(((Number) next2).longValue());
        this.rootMapPackage = mapPackage;
        return mapPackage;
    }

    private final MapPackage createMapPackageFromRegion(Region region, RegionId parentRegionId, String parentRegionName) {
        PackageInstallationState packageInstallationState;
        PackageInstallationState packageInstallationState2;
        String name = region.name;
        Intrinsics.checkNotNullExpressionValue(name, "name");
        MapPackage mapPackage = new MapPackage(name);
        mapPackage.setId(region.regionId);
        mapPackage.setSizeOnDiskInBytes(region.sizeOnDiskInBytes);
        mapPackage.setSizeOnNetworkInBytes(region.sizeOnNetworkInBytes);
        mapPackage.setParentId(parentRegionId);
        mapPackage.setParentName(parentRegionName);
        if (region.childRegions == null) {
            if (ArraysKt.contains(this.installedRegionIDs, region.regionId)) {
                packageInstallationState2 = PackageInstallationState.INSTALLED;
            } else {
                packageInstallationState2 = PackageInstallationState.NOT_INSTALLED;
            }
            mapPackage.setInstallationState(packageInstallationState2);
            return mapPackage;
        }
        List<Region> list = region.childRegions;
        Intrinsics.checkNotNull(list);
        Iterator<Region> it2 = list.iterator();
        int i = 0;
        while (it2.hasNext()) {
            if (ArraysKt.contains(this.installedRegionIDs, it2.next().regionId)) {
                i++;
            }
        }
        if (i == 0) {
            packageInstallationState = PackageInstallationState.NOT_INSTALLED;
        } else {
            List<Region> list2 = region.childRegions;
            Intrinsics.checkNotNull(list2);
            packageInstallationState = i == list2.size() ? PackageInstallationState.INSTALLED : PackageInstallationState.PARTIAL_INSTALLED;
        }
        mapPackage.setInstallationState(packageInstallationState);
        List<Region> list3 = region.childRegions;
        Intrinsics.checkNotNull(list3);
        List<Region> list4 = list3;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        for (Region region2 : list4) {
            Intrinsics.checkNotNull(region2);
            arrayList.add(createMapPackageFromRegion(region2, region.regionId, region.name));
        }
        mapPackage.setChildren(arrayList);
        return mapPackage;
    }

    public final List<MapPackage> getInstalledMaps(MapPackage rootPackage) {
        Intrinsics.checkNotNullParameter(rootPackage, "rootPackage");
        ArrayList arrayList = new ArrayList();
        for (MapPackage mapPackage : rootPackage.getChildren()) {
            if (!mapPackage.getChildren().isEmpty()) {
                arrayList.addAll(getInstalledMaps(mapPackage));
            } else if (mapPackage.getInstallationState() != PackageInstallationState.NOT_INSTALLED) {
                arrayList.add(mapPackage);
            }
        }
        return arrayList;
    }

    public final boolean checkForUpdate(CatalogsUpdateInfoCallback cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        TaskHandle taskHandle = this.updaterTask;
        if (taskHandle != null && !taskHandle.isFinished() && !taskHandle.isCancelled()) {
            return false;
        }
        MapUpdater mapUpdater = this.mapUpdater;
        if (mapUpdater == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapUpdater");
            mapUpdater = null;
        }
        this.updaterTask = mapUpdater.retrieveCatalogsUpdateInfo(cb);
        return true;
    }

    public final boolean performMapDataUpdate(CatalogUpdateInfo catalogUpdateInfo, CatalogUpdateProgressListener listener) {
        Intrinsics.checkNotNullParameter(catalogUpdateInfo, "catalogUpdateInfo");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.mapUpdateTask != null) {
            return false;
        }
        MapUpdater mapUpdater = this.mapUpdater;
        if (mapUpdater == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapUpdater");
            mapUpdater = null;
        }
        this.mapUpdateTask = mapUpdater.updateCatalog(catalogUpdateInfo, listener);
        return true;
    }

    public final MapPackage findMapPackageById(RegionId id) {
        Object next;
        Object next2;
        Object next3;
        if (id == null) {
            return this.rootMapPackage;
        }
        MapPackage mapPackage = this.rootMapPackage;
        if (mapPackage != null) {
            Iterator<T> it2 = mapPackage.getChildren().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((MapPackage) next).getId(), id));
            MapPackage mapPackage2 = (MapPackage) next;
            if (mapPackage2 != null) {
                return mapPackage2;
            }
            for (MapPackage mapPackage3 : mapPackage.getChildren()) {
                Iterator<T> it3 = mapPackage3.getChildren().iterator();
                do {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                } while (!Intrinsics.areEqual(((MapPackage) next2).getId(), id));
                MapPackage mapPackage4 = (MapPackage) next2;
                if (mapPackage4 != null) {
                    return mapPackage4;
                }
                Iterator<MapPackage> it4 = mapPackage3.getChildren().iterator();
                while (it4.hasNext()) {
                    Iterator<T> it5 = it4.next().getChildren().iterator();
                    do {
                        if (!it5.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it5.next();
                    } while (!Intrinsics.areEqual(((MapPackage) next3).getId(), id));
                    MapPackage mapPackage5 = (MapPackage) next3;
                    if (mapPackage5 != null) {
                        return mapPackage5;
                    }
                }
            }
        }
        return null;
    }

    public final boolean downloadMap(MapPackage mapPackage, DownloadRegionsStatusListener statusListener) {
        Intrinsics.checkNotNullParameter(mapPackage, "mapPackage");
        Intrinsics.checkNotNullParameter(statusListener, "statusListener");
        if (!this.mapDownloaderTasks.isEmpty()) {
            return false;
        }
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(mapPackage.getId());
        MapDownloader mapDownloader = this.mapDownloader;
        if (mapDownloader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDownloader");
            mapDownloader = null;
        }
        MapDownloaderTask mapDownloaderTaskDownloadRegions = mapDownloader.downloadRegions(arrayListArrayListOf, statusListener);
        Intrinsics.checkNotNullExpressionValue(mapDownloaderTaskDownloadRegions, "downloadRegions(...)");
        this.mapDownloaderTasks.add(mapDownloaderTaskDownloadRegions);
        return true;
    }

    public final void deleteMap(MapPackage mapPackage, DeletedRegionsCallback statusListener) {
        Intrinsics.checkNotNullParameter(mapPackage, "mapPackage");
        Intrinsics.checkNotNullParameter(statusListener, "statusListener");
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(mapPackage.getId());
        MapDownloader mapDownloader = this.mapDownloader;
        if (mapDownloader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDownloader");
            mapDownloader = null;
        }
        mapDownloader.deleteRegions(arrayListArrayListOf, statusListener);
    }

    public final void clearMapCache() {
        SDKCache sDKCache = this.mapCache;
        if (sDKCache == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapCache");
            sDKCache = null;
        }
        sDKCache.clearCache(new SDKCacheCallback() { // from class: it.dtales.aprilia.navigator.OfflineMapManager$$ExternalSyntheticLambda0
            @Override // com.here.sdk.maploader.SDKCacheCallback
            public final void onCompleted(MapLoaderError mapLoaderError) {
                OfflineMapManager.clearMapCache$lambda$0(mapLoaderError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearMapCache$lambda$0(MapLoaderError mapLoaderError) {
        if (mapLoaderError != null) {
            Timber.INSTANCE.e(mapLoaderError.name(), new Object[0]);
        }
    }

    public final void cancelCurrentOperation() {
        Iterator<T> it2 = this.mapDownloaderTasks.iterator();
        while (it2.hasNext()) {
            ((MapDownloaderTask) it2.next()).cancel();
        }
    }

    /* JADX INFO: compiled from: OfflineMapManager.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u0013\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00101\u001a\u000202HÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0007\"\u0004\b\n\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\u001c\u0010&\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010\u0010R\u001c\u0010)\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0007\"\u0004\b+\u0010\u0005¨\u00064"}, d2 = {"Lit/dtales/aprilia/navigator/OfflineMapManager$MapPackage;", "", "packageName", "", "<init>", "(Ljava/lang/String;)V", "getPackageName", "()Ljava/lang/String;", "name", "getName", "setName", "id", "Lcom/here/sdk/maploader/RegionId;", "getId", "()Lcom/here/sdk/maploader/RegionId;", "setId", "(Lcom/here/sdk/maploader/RegionId;)V", "children", "", "getChildren", "()Ljava/util/List;", "setChildren", "(Ljava/util/List;)V", "installationState", "Lit/dtales/aprilia/navigator/OfflineMapManager$PackageInstallationState;", "getInstallationState", "()Lit/dtales/aprilia/navigator/OfflineMapManager$PackageInstallationState;", "setInstallationState", "(Lit/dtales/aprilia/navigator/OfflineMapManager$PackageInstallationState;)V", "sizeOnDiskInBytes", "", "getSizeOnDiskInBytes", "()J", "setSizeOnDiskInBytes", "(J)V", "sizeOnNetworkInBytes", "getSizeOnNetworkInBytes", "setSizeOnNetworkInBytes", "parentId", "getParentId", "setParentId", "parentName", "getParentName", "setParentName", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "navigator_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class MapPackage {
        private List<MapPackage> children;
        private RegionId id;
        private PackageInstallationState installationState;
        private String name;
        private final String packageName;
        private RegionId parentId;
        private String parentName;
        private long sizeOnDiskInBytes;
        private long sizeOnNetworkInBytes;

        public static /* synthetic */ MapPackage copy$default(MapPackage mapPackage, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mapPackage.packageName;
            }
            return mapPackage.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        public final MapPackage copy(String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return new MapPackage(packageName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MapPackage) && Intrinsics.areEqual(this.packageName, ((MapPackage) other).packageName);
        }

        public int hashCode() {
            return this.packageName.hashCode();
        }

        public String toString() {
            return "MapPackage(packageName=" + this.packageName + Constants.CLOSER;
        }

        public MapPackage(String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            this.packageName = packageName;
            this.name = packageName;
            this.children = new ArrayList();
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final String getName() {
            return this.name;
        }

        public final void setName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.name = str;
        }

        public final RegionId getId() {
            return this.id;
        }

        public final void setId(RegionId regionId) {
            this.id = regionId;
        }

        public final List<MapPackage> getChildren() {
            return this.children;
        }

        public final void setChildren(List<MapPackage> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.children = list;
        }

        public final PackageInstallationState getInstallationState() {
            return this.installationState;
        }

        public final void setInstallationState(PackageInstallationState packageInstallationState) {
            this.installationState = packageInstallationState;
        }

        public final long getSizeOnDiskInBytes() {
            return this.sizeOnDiskInBytes;
        }

        public final void setSizeOnDiskInBytes(long j) {
            this.sizeOnDiskInBytes = j;
        }

        public final long getSizeOnNetworkInBytes() {
            return this.sizeOnNetworkInBytes;
        }

        public final void setSizeOnNetworkInBytes(long j) {
            this.sizeOnNetworkInBytes = j;
        }

        public final RegionId getParentId() {
            return this.parentId;
        }

        public final void setParentId(RegionId regionId) {
            this.parentId = regionId;
        }

        public final String getParentName() {
            return this.parentName;
        }

        public final void setParentName(String str) {
            this.parentName = str;
        }
    }
}
