package com.piaggio.bike.ui.navigator.main.layoutstate;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.internal.ServerProtocol;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.here.sdk.routing.Maneuver;
import com.here.sdk.routing.Route;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.gpx.RouteManager;
import com.piaggio.bike.databinding.ActivityNavigatorBinding;
import com.piaggio.bike.ui.navigator.main.NavigatorActivity;
import com.piaggio.bike.ui.navigator.main.searchview.NavigatorSearchResultView;
import com.piaggio.bike.ui.navigator.main.searchview.NavigatorSearchView;
import com.piaggio.bike.ui.navigator.main.searchview.SearchRecyclerViewAdapter;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import com.yalantis.ucrop.UCrop;
import it.dtales.aprilia.navigator.ManeuverResources;
import it.dtales.aprilia.navigator.NavigationData;
import it.dtales.aprilia.navigator.NavigatorMap;
import it.dtales.aprilia.navigator.places.model.SavedRoute;
import it.dtales.aprilia.navigator.places.model.SearchResult;
import it.dtales.aprilia.navigator.routing.SmartRangeManager;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.apache.olingo.odata2.core.batch.v2.BatchLineReader;
import timber.log.Timber;

/* JADX INFO: compiled from: NavigatorLayoutState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 @2\u00020\u0001:\u0001@B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020 H\u0002J$\u0010!\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u0010(\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020)H\u0002J\u001a\u0010*\u001a\u00020\u001a2\b\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020'H\u0002J,\u0010.\u001a\u00020\u001a2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010/\u001a\u00020'2\u0006\u0010-\u001a\u00020'H\u0002J\u0010\u00100\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u000201H\u0002J\u0010\u00102\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000eH\u0002J\b\u00103\u001a\u00020\u001aH\u0002J\b\u00104\u001a\u00020\u001aH\u0002J\u0010\u00105\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000eH\u0002J\u0010\u00106\u001a\u00020\u001a2\u0006\u00107\u001a\u000208H\u0002J\u0018\u00109\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020'H\u0002J\u000e\u0010=\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000eJ\b\u0010>\u001a\u0004\u0018\u00010\u000eJ\b\u0010?\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006A"}, d2 = {"Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorLayoutState;", "", "navigatorActivity", "Lcom/piaggio/bike/ui/navigator/main/NavigatorActivity;", "routeManager", "Lcom/piaggio/bike/data/gpx/RouteManager;", "navigatorMap", "Lit/dtales/aprilia/navigator/NavigatorMap;", "viewBinding", "Lcom/piaggio/bike/databinding/ActivityNavigatorBinding;", "<init>", "(Lcom/piaggio/bike/ui/navigator/main/NavigatorActivity;Lcom/piaggio/bike/data/gpx/RouteManager;Lit/dtales/aprilia/navigator/NavigatorMap;Lcom/piaggio/bike/databinding/ActivityNavigatorBinding;)V", "_layoutState", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState;", "lifecycleScope", "Landroidx/lifecycle/LifecycleCoroutineScope;", "arrivalTimeFormatter", "Ljava/text/SimpleDateFormat;", "distanceFormatter", "Ljava/text/DecimalFormat;", "getDistanceFormatter", "()Ljava/text/DecimalFormat;", "setDistanceFormatter", "(Ljava/text/DecimalFormat;)V", "showDefaultViewLayout", "", ServerProtocol.DIALOG_PARAM_STATE, "Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState$Default;", "showInputSearchLayout", "Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState$InputSearch;", "showNavigationIdleLayout", "Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState$NavigationIdle;", "updateBottomSheetIdleLayout", "route", "Lcom/here/sdk/routing/Route;", "destinationAddress", "", "hasTollCost", "", "showNavigationRunningLayout", "Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState$NavigationRunning;", "updateNavigationTitle", "navigationData", "Lit/dtales/aprilia/navigator/NavigationData;", "isGpxRoute", "updateBottomSheetLayout", "showSkipButton", "showNavigationPausedLayout", "Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState$NavigationPaused;", "handleDrivingModeAndSheetToggle", "hideNav", "showNav", "handleDrivingModeOnly", "updateDrivingModeButtons", "mode", "Lit/dtales/aprilia/navigator/routing/SmartRangeManager$DrivingMode;", "updateBottomSheetDrivingModeButton", "button", "Lcom/google/android/material/button/MaterialButton;", "selected", "setState", "getState", "setStateForResumeLastTrip", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigatorLayoutState {
    private static final int ARRIVAL_DESTINATION_MIN_DISTANCE = 10;
    private final MutableSharedFlow<NavigatorActivityLayoutState> _layoutState;
    private SimpleDateFormat arrivalTimeFormatter;
    private DecimalFormat distanceFormatter;
    private final LifecycleCoroutineScope lifecycleScope;
    private final NavigatorActivity navigatorActivity;
    private final NavigatorMap navigatorMap;
    private final RouteManager routeManager;
    private final ActivityNavigatorBinding viewBinding;

    /* JADX INFO: compiled from: NavigatorLayoutState.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SmartRangeManager.DrivingMode.values().length];
            try {
                iArr[SmartRangeManager.DrivingMode.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SmartRangeManager.DrivingMode.SPORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SmartRangeManager.DrivingMode.ECO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public NavigatorLayoutState(NavigatorActivity navigatorActivity, RouteManager routeManager, NavigatorMap navigatorMap, ActivityNavigatorBinding viewBinding) {
        Intrinsics.checkNotNullParameter(navigatorActivity, "navigatorActivity");
        Intrinsics.checkNotNullParameter(routeManager, "routeManager");
        Intrinsics.checkNotNullParameter(navigatorMap, "navigatorMap");
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.navigatorActivity = navigatorActivity;
        this.routeManager = routeManager;
        this.navigatorMap = navigatorMap;
        this.viewBinding = viewBinding;
        MutableSharedFlow<NavigatorActivityLayoutState> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2, null);
        this._layoutState = mutableSharedFlowMutableSharedFlow$default;
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(navigatorActivity);
        this.lifecycleScope = lifecycleScope;
        this.arrivalTimeFormatter = new SimpleDateFormat("HH:mm", Locale.getDefault());
        this.distanceFormatter = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);
        FlowKt.launchIn(FlowKt.onEach(mutableSharedFlowMutableSharedFlow$default, new AnonymousClass1(null)), lifecycleScope);
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, Dispatchers.getIO(), null, new AnonymousClass2(null), 2, null);
    }

    public final DecimalFormat getDistanceFormatter() {
        return this.distanceFormatter;
    }

    public final void setDistanceFormatter(DecimalFormat decimalFormat) {
        Intrinsics.checkNotNullParameter(decimalFormat, "<set-?>");
        this.distanceFormatter = decimalFormat;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorLayoutState$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLayoutState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", ServerProtocol.DIALOG_PARAM_STATE, "Lcom/piaggio/bike/ui/navigator/main/layoutstate/NavigatorActivityLayoutState;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorLayoutState$1", f = "NavigatorLayoutState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<NavigatorActivityLayoutState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = NavigatorLayoutState.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorActivityLayoutState navigatorActivityLayoutState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(navigatorActivityLayoutState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            NavigatorActivityLayoutState navigatorActivityLayoutState = (NavigatorActivityLayoutState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (navigatorActivityLayoutState instanceof NavigatorActivityLayoutState.Default) {
                NavigatorLayoutState.this.showDefaultViewLayout((NavigatorActivityLayoutState.Default) navigatorActivityLayoutState);
            } else if (navigatorActivityLayoutState instanceof NavigatorActivityLayoutState.InputSearch) {
                NavigatorLayoutState.this.showInputSearchLayout((NavigatorActivityLayoutState.InputSearch) navigatorActivityLayoutState);
            } else if (navigatorActivityLayoutState instanceof NavigatorActivityLayoutState.NavigationIdle) {
                NavigatorLayoutState.this.showNavigationIdleLayout((NavigatorActivityLayoutState.NavigationIdle) navigatorActivityLayoutState);
            } else if (navigatorActivityLayoutState instanceof NavigatorActivityLayoutState.NavigationRunning) {
                NavigatorLayoutState.this.showNavigationRunningLayout((NavigatorActivityLayoutState.NavigationRunning) navigatorActivityLayoutState);
            } else if (navigatorActivityLayoutState instanceof NavigatorActivityLayoutState.NavigationPaused) {
                NavigatorLayoutState.this.showNavigationPausedLayout((NavigatorActivityLayoutState.NavigationPaused) navigatorActivityLayoutState);
            } else {
                throw new NoWhenBranchMatchedException();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorLayoutState$2, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorLayoutState.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorLayoutState$2", f = "NavigatorLayoutState.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, nl = {UCrop.RESULT_ERROR}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NavigatorLayoutState.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (NavigatorLayoutState.this._layoutState.emit(new NavigatorActivityLayoutState.Default(false, false, null, 7, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDefaultViewLayout(NavigatorActivityLayoutState.Default state) {
        Timber.INSTANCE.d("State = Default", new Object[0]);
        this.navigatorActivity.enableHomeAsUpNavigation(true);
        MaterialToolbar root = this.viewBinding.toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewExtensionKt.show(root);
        CardView root2 = this.viewBinding.viewMenuSettings.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        ViewExtensionKt.show(root2);
        ImageButton imbStopNavigation = this.viewBinding.imbStopNavigation;
        Intrinsics.checkNotNullExpressionValue(imbStopNavigation, "imbStopNavigation");
        ViewExtensionKt.hide(imbStopNavigation);
        RelativeLayout toolbarNavigation = this.viewBinding.toolbarNavigation;
        Intrinsics.checkNotNullExpressionValue(toolbarNavigation, "toolbarNavigation");
        ViewExtensionKt.hide(toolbarNavigation);
        NavigatorSearchView searchView = this.viewBinding.searchView;
        Intrinsics.checkNotNullExpressionValue(searchView, "searchView");
        ViewExtensionKt.show(searchView);
        LinearLayout llGpxActions = this.viewBinding.llGpxActions;
        Intrinsics.checkNotNullExpressionValue(llGpxActions, "llGpxActions");
        ViewExtensionKt.show(llGpxActions);
        ConstraintLayout waypointsContainer = this.viewBinding.waypointsContainer;
        Intrinsics.checkNotNullExpressionValue(waypointsContainer, "waypointsContainer");
        ViewExtensionKt.hide(waypointsContainer);
        NavigatorSearchResultView searchResultView = this.viewBinding.searchResultView;
        Intrinsics.checkNotNullExpressionValue(searchResultView, "searchResultView");
        ViewExtensionKt.hide(searchResultView);
        ScrollView root3 = this.viewBinding.bottomSheetNavigator.getRoot();
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
        ViewExtensionKt.hide(root3);
        MaterialButton imbUserLocation = this.viewBinding.imbUserLocation;
        Intrinsics.checkNotNullExpressionValue(imbUserLocation, "imbUserLocation");
        ViewExtensionKt.show(imbUserLocation);
        MaterialButton imbLiveTracking = this.viewBinding.imbLiveTracking;
        Intrinsics.checkNotNullExpressionValue(imbLiveTracking, "imbLiveTracking");
        imbLiveTracking.setVisibility(DataManager.INSTANCE.getVehicleDataManager().getIsConnected() ? 0 : 8);
        this.viewBinding.guidelineHorizontal.setGuidelinePercent(1.0f);
        setStateForResumeLastTrip();
        Window window = this.navigatorActivity.getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(ContextExtensionKt.getColorFromAttr$default(this.navigatorActivity, R.attr.colorPrimaryDark, null, false, 6, null));
        }
        handleDrivingModeAndSheetToggle(state);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showInputSearchLayout(NavigatorActivityLayoutState.InputSearch state) {
        Timber.Companion companion = Timber.INSTANCE;
        ArrayList<SearchRecyclerViewAdapter.IRow> searchResults = state.getSearchResults();
        companion.d("State = InputSearch with search result size = " + (searchResults != null ? Integer.valueOf(searchResults.size()) : null), new Object[0]);
        this.navigatorActivity.enableHomeAsUpNavigation(true);
        MaterialToolbar root = this.viewBinding.toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewExtensionKt.show(root);
        CardView root2 = this.viewBinding.viewMenuSettings.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        ViewExtensionKt.show(root2);
        ImageButton imbStopNavigation = this.viewBinding.imbStopNavigation;
        Intrinsics.checkNotNullExpressionValue(imbStopNavigation, "imbStopNavigation");
        ViewExtensionKt.hide(imbStopNavigation);
        RelativeLayout toolbarNavigation = this.viewBinding.toolbarNavigation;
        Intrinsics.checkNotNullExpressionValue(toolbarNavigation, "toolbarNavigation");
        ViewExtensionKt.hide(toolbarNavigation);
        NavigatorSearchView searchView = this.viewBinding.searchView;
        Intrinsics.checkNotNullExpressionValue(searchView, "searchView");
        ViewExtensionKt.show(searchView);
        LinearLayout llGpxActions = this.viewBinding.llGpxActions;
        Intrinsics.checkNotNullExpressionValue(llGpxActions, "llGpxActions");
        ViewExtensionKt.hide(llGpxActions);
        ConstraintLayout waypointsContainer = this.viewBinding.waypointsContainer;
        Intrinsics.checkNotNullExpressionValue(waypointsContainer, "waypointsContainer");
        ViewExtensionKt.hide(waypointsContainer);
        NavigatorSearchResultView searchResultView = this.viewBinding.searchResultView;
        Intrinsics.checkNotNullExpressionValue(searchResultView, "searchResultView");
        ViewExtensionKt.show(searchResultView);
        if (state.getSearchResults() != null) {
            this.viewBinding.searchResultView.setData(state.getSearchResults());
        }
        ScrollView root3 = this.viewBinding.bottomSheetNavigator.getRoot();
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
        ViewExtensionKt.hide(root3);
        this.viewBinding.guidelineHorizontal.setGuidelinePercent(1.0f);
        handleDrivingModeAndSheetToggle(state);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNavigationIdleLayout(NavigatorActivityLayoutState.NavigationIdle state) {
        Timber.INSTANCE.d("State = NavigationIdle with waypointSize = " + state.getWaypoints().size(), new Object[0]);
        this.navigatorActivity.enableHomeAsUpNavigation(true);
        MaterialToolbar root = this.viewBinding.toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewExtensionKt.show(root);
        CardView root2 = this.viewBinding.viewMenuSettings.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        ViewExtensionKt.show(root2);
        ImageButton imbStopNavigation = this.viewBinding.imbStopNavigation;
        Intrinsics.checkNotNullExpressionValue(imbStopNavigation, "imbStopNavigation");
        ViewExtensionKt.hide(imbStopNavigation);
        RelativeLayout toolbarNavigation = this.viewBinding.toolbarNavigation;
        Intrinsics.checkNotNullExpressionValue(toolbarNavigation, "toolbarNavigation");
        ViewExtensionKt.hide(toolbarNavigation);
        NavigatorSearchView searchView = this.viewBinding.searchView;
        Intrinsics.checkNotNullExpressionValue(searchView, "searchView");
        ViewExtensionKt.hide(searchView);
        this.viewBinding.searchView.setQuery("", false);
        LinearLayout llGpxActions = this.viewBinding.llGpxActions;
        Intrinsics.checkNotNullExpressionValue(llGpxActions, "llGpxActions");
        ViewExtensionKt.hide(llGpxActions);
        ConstraintLayout waypointsContainer = this.viewBinding.waypointsContainer;
        Intrinsics.checkNotNullExpressionValue(waypointsContainer, "waypointsContainer");
        ViewExtensionKt.show(waypointsContainer);
        this.viewBinding.waypointsRecyclerView.setData(state.getWaypoints());
        this.viewBinding.waypointsRecyclerView.setModifyItemEnabled(state.getCanModifyWaypoints());
        MaterialButton imbUserLocation = this.viewBinding.imbUserLocation;
        Intrinsics.checkNotNullExpressionValue(imbUserLocation, "imbUserLocation");
        ViewExtensionKt.show(imbUserLocation);
        MaterialButton imbLiveTracking = this.viewBinding.imbLiveTracking;
        Intrinsics.checkNotNullExpressionValue(imbLiveTracking, "imbLiveTracking");
        imbLiveTracking.setVisibility(DataManager.INSTANCE.getVehicleDataManager().getIsConnected() ? 0 : 8);
        NavigatorSearchResultView searchResultView = this.viewBinding.searchResultView;
        Intrinsics.checkNotNullExpressionValue(searchResultView, "searchResultView");
        ViewExtensionKt.hide(searchResultView);
        ScrollView root3 = this.viewBinding.bottomSheetNavigator.getRoot();
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
        ViewExtensionKt.show(root3);
        MaterialButton navigationInfoStartNavigation = this.viewBinding.bottomSheetNavigator.navigationInfoStartNavigation;
        Intrinsics.checkNotNullExpressionValue(navigationInfoStartNavigation, "navigationInfoStartNavigation");
        ViewExtensionKt.show(navigationInfoStartNavigation);
        MaterialButton navigationInfoStopNavigation = this.viewBinding.bottomSheetNavigator.navigationInfoStopNavigation;
        Intrinsics.checkNotNullExpressionValue(navigationInfoStopNavigation, "navigationInfoStopNavigation");
        ViewExtensionKt.hide(navigationInfoStopNavigation);
        MaterialButton navigationInfoResumeNavigation = this.viewBinding.bottomSheetNavigator.navigationInfoResumeNavigation;
        Intrinsics.checkNotNullExpressionValue(navigationInfoResumeNavigation, "navigationInfoResumeNavigation");
        ViewExtensionKt.hide(navigationInfoResumeNavigation);
        MaterialButton navigationSaveRouteButton = this.viewBinding.bottomSheetNavigator.navigationSaveRouteButton;
        Intrinsics.checkNotNullExpressionValue(navigationSaveRouteButton, "navigationSaveRouteButton");
        ViewExtensionKt.show(navigationSaveRouteButton);
        MaterialButton navigationSkipWaypointButton = this.viewBinding.bottomSheetNavigator.navigationSkipWaypointButton;
        Intrinsics.checkNotNullExpressionValue(navigationSkipWaypointButton, "navigationSkipWaypointButton");
        ViewExtensionKt.hide(navigationSkipWaypointButton);
        MaterialButton navigationSaveRouteButton2 = this.viewBinding.bottomSheetNavigator.navigationSaveRouteButton;
        Intrinsics.checkNotNullExpressionValue(navigationSaveRouteButton2, "navigationSaveRouteButton");
        navigationSaveRouteButton2.setVisibility(state.getShowSaveButton() ? 0 : 8);
        SearchResult searchResult = (SearchResult) CollectionsKt.lastOrNull((List) state.getWaypoints());
        String address = searchResult != null ? searchResult.getAddress() : null;
        updateBottomSheetIdleLayout(state.getRoute(), address != null ? address : "", state.getHasTollCost());
        this.viewBinding.guidelineHorizontal.setGuidelinePercent(0.8f);
        Window window = this.navigatorActivity.getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(ContextExtensionKt.getColorFromAttr$default(this.navigatorActivity, R.attr.colorPrimaryDark, null, false, 6, null));
        }
        handleDrivingModeOnly(state);
        if (SmartRangeManager.INSTANCE.isSmartRangeEnabled()) {
            AppCompatTextView navigationInfoEtaConsLabel = this.viewBinding.bottomSheetNavigator.navigationInfoEtaConsLabel;
            Intrinsics.checkNotNullExpressionValue(navigationInfoEtaConsLabel, "navigationInfoEtaConsLabel");
            ViewExtensionKt.show(navigationInfoEtaConsLabel);
            AppCompatTextView navigationInfoEtaConsValue = this.viewBinding.bottomSheetNavigator.navigationInfoEtaConsValue;
            Intrinsics.checkNotNullExpressionValue(navigationInfoEtaConsValue, "navigationInfoEtaConsValue");
            ViewExtensionKt.show(navigationInfoEtaConsValue);
            AppCompatTextView navigationInfoSuggestedConsLabel = this.viewBinding.bottomSheetNavigator.navigationInfoSuggestedConsLabel;
            Intrinsics.checkNotNullExpressionValue(navigationInfoSuggestedConsLabel, "navigationInfoSuggestedConsLabel");
            ViewExtensionKt.hide(navigationInfoSuggestedConsLabel);
            AppCompatTextView navigationInfoSuggestedConsValue = this.viewBinding.bottomSheetNavigator.navigationInfoSuggestedConsValue;
            Intrinsics.checkNotNullExpressionValue(navigationInfoSuggestedConsValue, "navigationInfoSuggestedConsValue");
            ViewExtensionKt.hide(navigationInfoSuggestedConsValue);
        }
    }

    private final void updateBottomSheetIdleLayout(Route route, String destinationAddress, boolean hasTollCost) {
        if (route == null) {
            Timber.INSTANCE.d("Route is null, do nothing", new Object[0]);
            return;
        }
        AppCompatTextView navigationInfoArrived = this.viewBinding.bottomSheetNavigator.navigationInfoArrived;
        Intrinsics.checkNotNullExpressionValue(navigationInfoArrived, "navigationInfoArrived");
        ViewExtensionKt.hide(navigationInfoArrived);
        this.viewBinding.bottomSheetNavigator.navigationInfoArrivalTimeValue.setText(this.arrivalTimeFormatter.format(new Date(System.currentTimeMillis() + (route.getDuration().getSeconds() * 1000))));
        TextView navigationInfoArrivalTimeValue = this.viewBinding.bottomSheetNavigator.navigationInfoArrivalTimeValue;
        Intrinsics.checkNotNullExpressionValue(navigationInfoArrivalTimeValue, "navigationInfoArrivalTimeValue");
        ViewExtensionKt.show(navigationInfoArrivalTimeValue);
        TextView navigationInfoArrivalTimeLabel = this.viewBinding.bottomSheetNavigator.navigationInfoArrivalTimeLabel;
        Intrinsics.checkNotNullExpressionValue(navigationInfoArrivalTimeLabel, "navigationInfoArrivalTimeLabel");
        ViewExtensionKt.show(navigationInfoArrivalTimeLabel);
        String str = this.distanceFormatter.format(DataManager.INSTANCE.getVehicleDataManager().distanceFromMetricToCurrentUnit(((double) (route.getLengthInMeters() / 100)) / 10.0d)) + " " + DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol();
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        this.viewBinding.bottomSheetNavigator.navigationInfoResidualDistanceValue.setText(str);
        TextView navigationInfoResidualDistanceValue = this.viewBinding.bottomSheetNavigator.navigationInfoResidualDistanceValue;
        Intrinsics.checkNotNullExpressionValue(navigationInfoResidualDistanceValue, "navigationInfoResidualDistanceValue");
        ViewExtensionKt.show(navigationInfoResidualDistanceValue);
        TextView navigationInfoResidualDistanceLabel = this.viewBinding.bottomSheetNavigator.navigationInfoResidualDistanceLabel;
        Intrinsics.checkNotNullExpressionValue(navigationInfoResidualDistanceLabel, "navigationInfoResidualDistanceLabel");
        ViewExtensionKt.show(navigationInfoResidualDistanceLabel);
        this.viewBinding.bottomSheetNavigator.navigationInfoTollRouteIndicator.setVisibility(!hasTollCost ? 8 : 0);
        if (destinationAddress != null && destinationAddress.length() > 25) {
            String str2 = destinationAddress;
            if (StringsKt.contains$default((CharSequence) str2, (CharSequence) ",", false, 2, (Object) null)) {
                destinationAddress = destinationAddress.substring(0, StringsKt.lastIndexOf$default((CharSequence) str2, ",", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(destinationAddress, "substring(...)");
            }
        }
        this.viewBinding.bottomSheetNavigator.navigationInfoDestinationAddress.setText(destinationAddress);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNavigationRunningLayout(NavigatorActivityLayoutState.NavigationRunning state) {
        Timber.INSTANCE.d("State = NavigationRunning with navigationData = " + state.getNavigationData() + " and destinationAddress = " + state.getDestinationAddress(), new Object[0]);
        this.navigatorActivity.enableHomeAsUpNavigation(false);
        MaterialToolbar root = this.viewBinding.toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(4);
        CardView root2 = this.viewBinding.viewMenuSettings.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        ViewExtensionKt.hide(root2);
        ImageButton imbStopNavigation = this.viewBinding.imbStopNavigation;
        Intrinsics.checkNotNullExpressionValue(imbStopNavigation, "imbStopNavigation");
        ViewExtensionKt.hide(imbStopNavigation);
        updateNavigationTitle(state.getNavigationData(), state.isGpx());
        NavigatorSearchView searchView = this.viewBinding.searchView;
        Intrinsics.checkNotNullExpressionValue(searchView, "searchView");
        ViewExtensionKt.hide(searchView);
        LinearLayout llGpxActions = this.viewBinding.llGpxActions;
        Intrinsics.checkNotNullExpressionValue(llGpxActions, "llGpxActions");
        ViewExtensionKt.hide(llGpxActions);
        ConstraintLayout waypointsContainer = this.viewBinding.waypointsContainer;
        Intrinsics.checkNotNullExpressionValue(waypointsContainer, "waypointsContainer");
        ViewExtensionKt.hide(waypointsContainer);
        MaterialButton imbUserLocation = this.viewBinding.imbUserLocation;
        Intrinsics.checkNotNullExpressionValue(imbUserLocation, "imbUserLocation");
        ViewExtensionKt.show(imbUserLocation);
        MaterialButton imbLiveTracking = this.viewBinding.imbLiveTracking;
        Intrinsics.checkNotNullExpressionValue(imbLiveTracking, "imbLiveTracking");
        imbLiveTracking.setVisibility(DataManager.INSTANCE.getVehicleDataManager().getIsConnected() ? 0 : 8);
        NavigatorSearchResultView searchResultView = this.viewBinding.searchResultView;
        Intrinsics.checkNotNullExpressionValue(searchResultView, "searchResultView");
        ViewExtensionKt.hide(searchResultView);
        updateBottomSheetLayout(state.getNavigationData(), state.getDestinationAddress(), state.getShowSkipButton(), state.isGpx());
        this.viewBinding.guidelineHorizontal.setGuidelinePercent(0.8f);
        Window window = this.navigatorActivity.getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(ContextCompat.getColor(this.navigatorActivity, com.piaggio.bike.R.color.navigator_maneuver_indication_container));
        }
        handleDrivingModeOnly(state);
        if (SmartRangeManager.INSTANCE.isSmartRangeEnabled()) {
            AppCompatTextView navigationInfoEtaConsLabel = this.viewBinding.bottomSheetNavigator.navigationInfoEtaConsLabel;
            Intrinsics.checkNotNullExpressionValue(navigationInfoEtaConsLabel, "navigationInfoEtaConsLabel");
            ViewExtensionKt.hide(navigationInfoEtaConsLabel);
            AppCompatTextView navigationInfoEtaConsValue = this.viewBinding.bottomSheetNavigator.navigationInfoEtaConsValue;
            Intrinsics.checkNotNullExpressionValue(navigationInfoEtaConsValue, "navigationInfoEtaConsValue");
            ViewExtensionKt.hide(navigationInfoEtaConsValue);
            AppCompatTextView navigationInfoSuggestedConsLabel = this.viewBinding.bottomSheetNavigator.navigationInfoSuggestedConsLabel;
            Intrinsics.checkNotNullExpressionValue(navigationInfoSuggestedConsLabel, "navigationInfoSuggestedConsLabel");
            ViewExtensionKt.show(navigationInfoSuggestedConsLabel);
            AppCompatTextView navigationInfoSuggestedConsValue = this.viewBinding.bottomSheetNavigator.navigationInfoSuggestedConsValue;
            Intrinsics.checkNotNullExpressionValue(navigationInfoSuggestedConsValue, "navigationInfoSuggestedConsValue");
            ViewExtensionKt.show(navigationInfoSuggestedConsValue);
        }
    }

    private final void updateNavigationTitle(NavigationData navigationData, boolean isGpxRoute) {
        String instruction;
        String strValueOf;
        RelativeLayout toolbarNavigation = this.viewBinding.toolbarNavigation;
        Intrinsics.checkNotNullExpressionValue(toolbarNavigation, "toolbarNavigation");
        ViewExtensionKt.show(toolbarNavigation);
        if (navigationData == null) {
            return;
        }
        if (navigationData.showRerouting()) {
            strValueOf = navigationData.getAddress();
        } else if (navigationData.getDistanceToNextManeuver() >= 2000) {
            strValueOf = this.navigatorActivity.getString(com.piaggio.bike.R.string.navigator_go_straight) + " " + navigationData.getAddress();
        } else if (navigationData.getNextManeuver() == null) {
            strValueOf = navigationData.getAddress();
            if (strValueOf == null) {
                strValueOf = "";
            }
        } else if (navigationData.isArriveAction() && isGpxRoute) {
            if (navigationData.getDistanceToNextManeuver() < 10) {
                strValueOf = this.navigatorActivity.getString(com.piaggio.bike.R.string.gpx_navigation_title_arrive);
            } else {
                strValueOf = this.navigatorActivity.getString(com.piaggio.bike.R.string.navigator_go_straight) + " " + navigationData.getAddress();
            }
        } else {
            Maneuver nextManeuver = navigationData.getNextManeuver();
            Intrinsics.checkNotNull(nextManeuver);
            if (navigationData.isArriveAction() && navigationData.getDistanceToNextManeuver() > 10) {
                instruction = this.navigatorActivity.getString(com.piaggio.bike.R.string.navigator_go_straight);
            } else {
                instruction = ManeuverResources.INSTANCE.getInstruction(this.navigatorActivity, nextManeuver);
            }
            if (instruction == null) {
                strValueOf = String.valueOf(navigationData.getAddress());
            } else {
                strValueOf = instruction + " " + navigationData.getAddress();
            }
        }
        if ((strValueOf != null ? strValueOf.length() : 0) > 50) {
            this.viewBinding.tvToolbarNavigationTitle.setTextSize(2, this.navigatorActivity.getResources().getDimension(com.appdoit.utils.R.dimen.text_size_dp_m) / this.navigatorActivity.getResources().getDisplayMetrics().density);
        } else {
            this.viewBinding.tvToolbarNavigationTitle.setTextSize(2, this.navigatorActivity.getResources().getDimension(com.appdoit.utils.R.dimen.text_size_dp_xl) / this.navigatorActivity.getResources().getDisplayMetrics().density);
        }
        Timber.INSTANCE.d("[Navi Title] " + strValueOf, new Object[0]);
        this.viewBinding.tvToolbarNavigationTitle.setText(strValueOf);
    }

    private final void updateBottomSheetLayout(NavigationData navigationData, String destinationAddress, boolean showSkipButton, boolean isGpxRoute) {
        String str;
        ScrollView root = this.viewBinding.bottomSheetNavigator.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewExtensionKt.show(root);
        MaterialButton navigationInfoStartNavigation = this.viewBinding.bottomSheetNavigator.navigationInfoStartNavigation;
        Intrinsics.checkNotNullExpressionValue(navigationInfoStartNavigation, "navigationInfoStartNavigation");
        ViewExtensionKt.hide(navigationInfoStartNavigation);
        MaterialButton navigationInfoStopNavigation = this.viewBinding.bottomSheetNavigator.navigationInfoStopNavigation;
        Intrinsics.checkNotNullExpressionValue(navigationInfoStopNavigation, "navigationInfoStopNavigation");
        ViewExtensionKt.show(navigationInfoStopNavigation);
        MaterialButton navigationInfoResumeNavigation = this.viewBinding.bottomSheetNavigator.navigationInfoResumeNavigation;
        Intrinsics.checkNotNullExpressionValue(navigationInfoResumeNavigation, "navigationInfoResumeNavigation");
        ViewExtensionKt.hide(navigationInfoResumeNavigation);
        MaterialButton navigationSaveRouteButton = this.viewBinding.bottomSheetNavigator.navigationSaveRouteButton;
        Intrinsics.checkNotNullExpressionValue(navigationSaveRouteButton, "navigationSaveRouteButton");
        ViewExtensionKt.hide(navigationSaveRouteButton);
        MaterialButton navigationSkipWaypointButton = this.viewBinding.bottomSheetNavigator.navigationSkipWaypointButton;
        Intrinsics.checkNotNullExpressionValue(navigationSkipWaypointButton, "navigationSkipWaypointButton");
        navigationSkipWaypointButton.setVisibility(showSkipButton ? 0 : 8);
        MaterialButton navigationSaveRouteButton2 = this.viewBinding.bottomSheetNavigator.navigationSaveRouteButton;
        Intrinsics.checkNotNullExpressionValue(navigationSaveRouteButton2, "navigationSaveRouteButton");
        ViewExtensionKt.hide(navigationSaveRouteButton2);
        if (navigationData != null) {
            if (navigationData.isArriveAction() && isGpxRoute) {
                if (navigationData.getDistanceToNextManeuver() < 5) {
                    TextView navigationInfoArrivalTimeValue = this.viewBinding.bottomSheetNavigator.navigationInfoArrivalTimeValue;
                    Intrinsics.checkNotNullExpressionValue(navigationInfoArrivalTimeValue, "navigationInfoArrivalTimeValue");
                    ViewExtensionKt.hide(navigationInfoArrivalTimeValue);
                    TextView navigationInfoResidualDistanceValue = this.viewBinding.bottomSheetNavigator.navigationInfoResidualDistanceValue;
                    Intrinsics.checkNotNullExpressionValue(navigationInfoResidualDistanceValue, "navigationInfoResidualDistanceValue");
                    ViewExtensionKt.hide(navigationInfoResidualDistanceValue);
                    AppCompatTextView navigationInfoArrived = this.viewBinding.bottomSheetNavigator.navigationInfoArrived;
                    Intrinsics.checkNotNullExpressionValue(navigationInfoArrived, "navigationInfoArrived");
                    ViewExtensionKt.show(navigationInfoArrived);
                    TextView textView = this.viewBinding.bottomSheetNavigator.navigationInfoDestinationAddress;
                    if (destinationAddress == null) {
                        destinationAddress = "";
                    }
                    textView.setText(destinationAddress);
                    return;
                }
                return;
            }
            AppCompatTextView navigationInfoArrived2 = this.viewBinding.bottomSheetNavigator.navigationInfoArrived;
            Intrinsics.checkNotNullExpressionValue(navigationInfoArrived2, "navigationInfoArrived");
            ViewExtensionKt.hide(navigationInfoArrived2);
            this.viewBinding.bottomSheetNavigator.navigationInfoArrivalTimeValue.setText(this.arrivalTimeFormatter.format(new Date(System.currentTimeMillis() + (((long) (navigationData.getTimeToArrival() * 60)) * 1000))));
            TextView navigationInfoArrivalTimeValue2 = this.viewBinding.bottomSheetNavigator.navigationInfoArrivalTimeValue;
            Intrinsics.checkNotNullExpressionValue(navigationInfoArrivalTimeValue2, "navigationInfoArrivalTimeValue");
            ViewExtensionKt.show(navigationInfoArrivalTimeValue2);
            TextView navigationInfoArrivalTimeLabel = this.viewBinding.bottomSheetNavigator.navigationInfoArrivalTimeLabel;
            Intrinsics.checkNotNullExpressionValue(navigationInfoArrivalTimeLabel, "navigationInfoArrivalTimeLabel");
            ViewExtensionKt.show(navigationInfoArrivalTimeLabel);
            int distanceToArrival = navigationData.getDistanceToArrival();
            if (distanceToArrival > 0) {
                str = this.distanceFormatter.format(DataManager.INSTANCE.getVehicleDataManager().distanceFromMetricToCurrentUnit(((double) (distanceToArrival / 100)) / 10.0d)) + " " + DataManager.INSTANCE.getVehicleDataManager().getDistanceUnit().getSymbol();
            } else {
                str = BatchLineReader.DOUBLE_DASH;
            }
            this.viewBinding.bottomSheetNavigator.navigationInfoResidualDistanceValue.setText(str);
            TextView navigationInfoResidualDistanceValue2 = this.viewBinding.bottomSheetNavigator.navigationInfoResidualDistanceValue;
            Intrinsics.checkNotNullExpressionValue(navigationInfoResidualDistanceValue2, "navigationInfoResidualDistanceValue");
            ViewExtensionKt.show(navigationInfoResidualDistanceValue2);
            TextView navigationInfoResidualDistanceLabel = this.viewBinding.bottomSheetNavigator.navigationInfoResidualDistanceLabel;
            Intrinsics.checkNotNullExpressionValue(navigationInfoResidualDistanceLabel, "navigationInfoResidualDistanceLabel");
            ViewExtensionKt.show(navigationInfoResidualDistanceLabel);
            this.viewBinding.bottomSheetNavigator.navigationInfoDestinationAddress.setText(destinationAddress);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNavigationPausedLayout(NavigatorActivityLayoutState.NavigationPaused state) {
        Timber.INSTANCE.d("State = NavigationPaused", new Object[0]);
        this.navigatorActivity.enableHomeAsUpNavigation(false);
        MaterialToolbar root = this.viewBinding.toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewExtensionKt.show(root);
        CardView root2 = this.viewBinding.viewMenuSettings.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        ViewExtensionKt.hide(root2);
        ImageButton imbStopNavigation = this.viewBinding.imbStopNavigation;
        Intrinsics.checkNotNullExpressionValue(imbStopNavigation, "imbStopNavigation");
        ViewExtensionKt.show(imbStopNavigation);
        RelativeLayout toolbarNavigation = this.viewBinding.toolbarNavigation;
        Intrinsics.checkNotNullExpressionValue(toolbarNavigation, "toolbarNavigation");
        ViewExtensionKt.hide(toolbarNavigation);
        NavigatorSearchView searchView = this.viewBinding.searchView;
        Intrinsics.checkNotNullExpressionValue(searchView, "searchView");
        ViewExtensionKt.hide(searchView);
        LinearLayout llGpxActions = this.viewBinding.llGpxActions;
        Intrinsics.checkNotNullExpressionValue(llGpxActions, "llGpxActions");
        ViewExtensionKt.hide(llGpxActions);
        ConstraintLayout waypointsContainer = this.viewBinding.waypointsContainer;
        Intrinsics.checkNotNullExpressionValue(waypointsContainer, "waypointsContainer");
        ViewExtensionKt.hide(waypointsContainer);
        MaterialButton imbUserLocation = this.viewBinding.imbUserLocation;
        Intrinsics.checkNotNullExpressionValue(imbUserLocation, "imbUserLocation");
        imbUserLocation.setVisibility(state.getShowUserLocationButton() ? 0 : 8);
        MaterialButton imbLiveTracking = this.viewBinding.imbLiveTracking;
        Intrinsics.checkNotNullExpressionValue(imbLiveTracking, "imbLiveTracking");
        imbLiveTracking.setVisibility(DataManager.INSTANCE.getVehicleDataManager().getIsConnected() ? 0 : 8);
        NavigatorSearchResultView searchResultView = this.viewBinding.searchResultView;
        Intrinsics.checkNotNullExpressionValue(searchResultView, "searchResultView");
        ViewExtensionKt.hide(searchResultView);
        ScrollView root3 = this.viewBinding.bottomSheetNavigator.getRoot();
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
        ViewExtensionKt.show(root3);
        MaterialButton navigationInfoStartNavigation = this.viewBinding.bottomSheetNavigator.navigationInfoStartNavigation;
        Intrinsics.checkNotNullExpressionValue(navigationInfoStartNavigation, "navigationInfoStartNavigation");
        ViewExtensionKt.hide(navigationInfoStartNavigation);
        MaterialButton navigationInfoStopNavigation = this.viewBinding.bottomSheetNavigator.navigationInfoStopNavigation;
        Intrinsics.checkNotNullExpressionValue(navigationInfoStopNavigation, "navigationInfoStopNavigation");
        ViewExtensionKt.hide(navigationInfoStopNavigation);
        MaterialButton navigationInfoResumeNavigation = this.viewBinding.bottomSheetNavigator.navigationInfoResumeNavigation;
        Intrinsics.checkNotNullExpressionValue(navigationInfoResumeNavigation, "navigationInfoResumeNavigation");
        ViewExtensionKt.show(navigationInfoResumeNavigation);
        MaterialButton navigationSaveRouteButton = this.viewBinding.bottomSheetNavigator.navigationSaveRouteButton;
        Intrinsics.checkNotNullExpressionValue(navigationSaveRouteButton, "navigationSaveRouteButton");
        ViewExtensionKt.hide(navigationSaveRouteButton);
        MaterialButton navigationSkipWaypointButton = this.viewBinding.bottomSheetNavigator.navigationSkipWaypointButton;
        Intrinsics.checkNotNullExpressionValue(navigationSkipWaypointButton, "navigationSkipWaypointButton");
        ViewExtensionKt.hide(navigationSkipWaypointButton);
        MaterialButton navigationSaveRouteButton2 = this.viewBinding.bottomSheetNavigator.navigationSaveRouteButton;
        Intrinsics.checkNotNullExpressionValue(navigationSaveRouteButton2, "navigationSaveRouteButton");
        ViewExtensionKt.hide(navigationSaveRouteButton2);
        updateBottomSheetIdleLayout(state.getRoute(), state.getDestinationAddress(), state.getHasTollCost());
        this.viewBinding.guidelineHorizontal.setGuidelinePercent(0.8f);
        Window window = this.navigatorActivity.getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(ContextExtensionKt.getColorFromAttr$default(this.navigatorActivity, R.attr.colorPrimaryDark, null, false, 6, null));
        }
        handleDrivingModeOnly(state);
        if (SmartRangeManager.INSTANCE.isSmartRangeEnabled()) {
            AppCompatTextView navigationInfoEtaConsLabel = this.viewBinding.bottomSheetNavigator.navigationInfoEtaConsLabel;
            Intrinsics.checkNotNullExpressionValue(navigationInfoEtaConsLabel, "navigationInfoEtaConsLabel");
            ViewExtensionKt.hide(navigationInfoEtaConsLabel);
            AppCompatTextView navigationInfoEtaConsValue = this.viewBinding.bottomSheetNavigator.navigationInfoEtaConsValue;
            Intrinsics.checkNotNullExpressionValue(navigationInfoEtaConsValue, "navigationInfoEtaConsValue");
            ViewExtensionKt.hide(navigationInfoEtaConsValue);
            AppCompatTextView navigationInfoSuggestedConsLabel = this.viewBinding.bottomSheetNavigator.navigationInfoSuggestedConsLabel;
            Intrinsics.checkNotNullExpressionValue(navigationInfoSuggestedConsLabel, "navigationInfoSuggestedConsLabel");
            ViewExtensionKt.show(navigationInfoSuggestedConsLabel);
            AppCompatTextView navigationInfoSuggestedConsValue = this.viewBinding.bottomSheetNavigator.navigationInfoSuggestedConsValue;
            Intrinsics.checkNotNullExpressionValue(navigationInfoSuggestedConsValue, "navigationInfoSuggestedConsValue");
            ViewExtensionKt.show(navigationInfoSuggestedConsValue);
        }
    }

    private final void handleDrivingModeAndSheetToggle(NavigatorActivityLayoutState state) {
        handleDrivingModeOnly(state);
        if (state.isSmartRangeEnabled()) {
            if (state.isDrivingModeSheetToggled()) {
                this.viewBinding.guidelineHorizontal.setGuidelinePercent(0.8f);
                ScrollView root = this.viewBinding.bottomSheetNavigator.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                ViewExtensionKt.show(root);
                hideNav();
                return;
            }
            ScrollView root2 = this.viewBinding.bottomSheetNavigator.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            ViewExtensionKt.hide(root2);
            this.viewBinding.guidelineHorizontal.setGuidelinePercent(1.0f);
            showNav();
        }
    }

    private final void hideNav() {
        MaterialButton navigationInfoStartNavigation = this.viewBinding.bottomSheetNavigator.navigationInfoStartNavigation;
        Intrinsics.checkNotNullExpressionValue(navigationInfoStartNavigation, "navigationInfoStartNavigation");
        ViewExtensionKt.hide(navigationInfoStartNavigation);
        MaterialButton navigationInfoStopNavigation = this.viewBinding.bottomSheetNavigator.navigationInfoStopNavigation;
        Intrinsics.checkNotNullExpressionValue(navigationInfoStopNavigation, "navigationInfoStopNavigation");
        ViewExtensionKt.hide(navigationInfoStopNavigation);
        MaterialButton navigationInfoResumeNavigation = this.viewBinding.bottomSheetNavigator.navigationInfoResumeNavigation;
        Intrinsics.checkNotNullExpressionValue(navigationInfoResumeNavigation, "navigationInfoResumeNavigation");
        ViewExtensionKt.hide(navigationInfoResumeNavigation);
        MaterialButton navigationSaveRouteButton = this.viewBinding.bottomSheetNavigator.navigationSaveRouteButton;
        Intrinsics.checkNotNullExpressionValue(navigationSaveRouteButton, "navigationSaveRouteButton");
        ViewExtensionKt.hide(navigationSaveRouteButton);
        MaterialButton navigationSkipWaypointButton = this.viewBinding.bottomSheetNavigator.navigationSkipWaypointButton;
        Intrinsics.checkNotNullExpressionValue(navigationSkipWaypointButton, "navigationSkipWaypointButton");
        ViewExtensionKt.hide(navigationSkipWaypointButton);
        MaterialButton navigationSaveRouteButton2 = this.viewBinding.bottomSheetNavigator.navigationSaveRouteButton;
        Intrinsics.checkNotNullExpressionValue(navigationSaveRouteButton2, "navigationSaveRouteButton");
        ViewExtensionKt.hide(navigationSaveRouteButton2);
        TextView navigationInfoArrivalTimeValue = this.viewBinding.bottomSheetNavigator.navigationInfoArrivalTimeValue;
        Intrinsics.checkNotNullExpressionValue(navigationInfoArrivalTimeValue, "navigationInfoArrivalTimeValue");
        ViewExtensionKt.hide(navigationInfoArrivalTimeValue);
        TextView navigationInfoResidualDistanceValue = this.viewBinding.bottomSheetNavigator.navigationInfoResidualDistanceValue;
        Intrinsics.checkNotNullExpressionValue(navigationInfoResidualDistanceValue, "navigationInfoResidualDistanceValue");
        ViewExtensionKt.hide(navigationInfoResidualDistanceValue);
        TextView navigationInfoArrivalTimeLabel = this.viewBinding.bottomSheetNavigator.navigationInfoArrivalTimeLabel;
        Intrinsics.checkNotNullExpressionValue(navigationInfoArrivalTimeLabel, "navigationInfoArrivalTimeLabel");
        ViewExtensionKt.hide(navigationInfoArrivalTimeLabel);
        TextView navigationInfoResidualDistanceLabel = this.viewBinding.bottomSheetNavigator.navigationInfoResidualDistanceLabel;
        Intrinsics.checkNotNullExpressionValue(navigationInfoResidualDistanceLabel, "navigationInfoResidualDistanceLabel");
        ViewExtensionKt.hide(navigationInfoResidualDistanceLabel);
        AppCompatTextView navigationInfoArrived = this.viewBinding.bottomSheetNavigator.navigationInfoArrived;
        Intrinsics.checkNotNullExpressionValue(navigationInfoArrived, "navigationInfoArrived");
        ViewExtensionKt.hide(navigationInfoArrived);
        AppCompatTextView navigationInfoSuggestedConsValue = this.viewBinding.bottomSheetNavigator.navigationInfoSuggestedConsValue;
        Intrinsics.checkNotNullExpressionValue(navigationInfoSuggestedConsValue, "navigationInfoSuggestedConsValue");
        ViewExtensionKt.hide(navigationInfoSuggestedConsValue);
        AppCompatTextView navigationInfoSuggestedConsLabel = this.viewBinding.bottomSheetNavigator.navigationInfoSuggestedConsLabel;
        Intrinsics.checkNotNullExpressionValue(navigationInfoSuggestedConsLabel, "navigationInfoSuggestedConsLabel");
        ViewExtensionKt.hide(navigationInfoSuggestedConsLabel);
        AppCompatTextView navigationInfoEtaConsLabel = this.viewBinding.bottomSheetNavigator.navigationInfoEtaConsLabel;
        Intrinsics.checkNotNullExpressionValue(navigationInfoEtaConsLabel, "navigationInfoEtaConsLabel");
        ViewExtensionKt.hide(navigationInfoEtaConsLabel);
        AppCompatTextView navigationInfoEtaConsValue = this.viewBinding.bottomSheetNavigator.navigationInfoEtaConsValue;
        Intrinsics.checkNotNullExpressionValue(navigationInfoEtaConsValue, "navigationInfoEtaConsValue");
        ViewExtensionKt.hide(navigationInfoEtaConsValue);
        TextView navigationInfoDestinationAddress = this.viewBinding.bottomSheetNavigator.navigationInfoDestinationAddress;
        Intrinsics.checkNotNullExpressionValue(navigationInfoDestinationAddress, "navigationInfoDestinationAddress");
        ViewExtensionKt.hide(navigationInfoDestinationAddress);
    }

    private final void showNav() {
        MaterialButton navigationInfoStartNavigation = this.viewBinding.bottomSheetNavigator.navigationInfoStartNavigation;
        Intrinsics.checkNotNullExpressionValue(navigationInfoStartNavigation, "navigationInfoStartNavigation");
        ViewExtensionKt.show(navigationInfoStartNavigation);
        MaterialButton navigationInfoStopNavigation = this.viewBinding.bottomSheetNavigator.navigationInfoStopNavigation;
        Intrinsics.checkNotNullExpressionValue(navigationInfoStopNavigation, "navigationInfoStopNavigation");
        ViewExtensionKt.show(navigationInfoStopNavigation);
        MaterialButton navigationInfoResumeNavigation = this.viewBinding.bottomSheetNavigator.navigationInfoResumeNavigation;
        Intrinsics.checkNotNullExpressionValue(navigationInfoResumeNavigation, "navigationInfoResumeNavigation");
        ViewExtensionKt.show(navigationInfoResumeNavigation);
        MaterialButton navigationSaveRouteButton = this.viewBinding.bottomSheetNavigator.navigationSaveRouteButton;
        Intrinsics.checkNotNullExpressionValue(navigationSaveRouteButton, "navigationSaveRouteButton");
        ViewExtensionKt.show(navigationSaveRouteButton);
        MaterialButton navigationSkipWaypointButton = this.viewBinding.bottomSheetNavigator.navigationSkipWaypointButton;
        Intrinsics.checkNotNullExpressionValue(navigationSkipWaypointButton, "navigationSkipWaypointButton");
        ViewExtensionKt.show(navigationSkipWaypointButton);
        MaterialButton navigationSaveRouteButton2 = this.viewBinding.bottomSheetNavigator.navigationSaveRouteButton;
        Intrinsics.checkNotNullExpressionValue(navigationSaveRouteButton2, "navigationSaveRouteButton");
        ViewExtensionKt.show(navigationSaveRouteButton2);
        TextView navigationInfoArrivalTimeValue = this.viewBinding.bottomSheetNavigator.navigationInfoArrivalTimeValue;
        Intrinsics.checkNotNullExpressionValue(navigationInfoArrivalTimeValue, "navigationInfoArrivalTimeValue");
        ViewExtensionKt.show(navigationInfoArrivalTimeValue);
        TextView navigationInfoResidualDistanceValue = this.viewBinding.bottomSheetNavigator.navigationInfoResidualDistanceValue;
        Intrinsics.checkNotNullExpressionValue(navigationInfoResidualDistanceValue, "navigationInfoResidualDistanceValue");
        ViewExtensionKt.show(navigationInfoResidualDistanceValue);
        TextView navigationInfoArrivalTimeLabel = this.viewBinding.bottomSheetNavigator.navigationInfoArrivalTimeLabel;
        Intrinsics.checkNotNullExpressionValue(navigationInfoArrivalTimeLabel, "navigationInfoArrivalTimeLabel");
        ViewExtensionKt.show(navigationInfoArrivalTimeLabel);
        TextView navigationInfoResidualDistanceLabel = this.viewBinding.bottomSheetNavigator.navigationInfoResidualDistanceLabel;
        Intrinsics.checkNotNullExpressionValue(navigationInfoResidualDistanceLabel, "navigationInfoResidualDistanceLabel");
        ViewExtensionKt.show(navigationInfoResidualDistanceLabel);
        AppCompatTextView navigationInfoArrived = this.viewBinding.bottomSheetNavigator.navigationInfoArrived;
        Intrinsics.checkNotNullExpressionValue(navigationInfoArrived, "navigationInfoArrived");
        ViewExtensionKt.show(navigationInfoArrived);
        AppCompatTextView navigationInfoSuggestedConsValue = this.viewBinding.bottomSheetNavigator.navigationInfoSuggestedConsValue;
        Intrinsics.checkNotNullExpressionValue(navigationInfoSuggestedConsValue, "navigationInfoSuggestedConsValue");
        ViewExtensionKt.show(navigationInfoSuggestedConsValue);
        AppCompatTextView navigationInfoSuggestedConsLabel = this.viewBinding.bottomSheetNavigator.navigationInfoSuggestedConsLabel;
        Intrinsics.checkNotNullExpressionValue(navigationInfoSuggestedConsLabel, "navigationInfoSuggestedConsLabel");
        ViewExtensionKt.show(navigationInfoSuggestedConsLabel);
        AppCompatTextView navigationInfoEtaConsLabel = this.viewBinding.bottomSheetNavigator.navigationInfoEtaConsLabel;
        Intrinsics.checkNotNullExpressionValue(navigationInfoEtaConsLabel, "navigationInfoEtaConsLabel");
        ViewExtensionKt.show(navigationInfoEtaConsLabel);
        AppCompatTextView navigationInfoEtaConsValue = this.viewBinding.bottomSheetNavigator.navigationInfoEtaConsValue;
        Intrinsics.checkNotNullExpressionValue(navigationInfoEtaConsValue, "navigationInfoEtaConsValue");
        ViewExtensionKt.show(navigationInfoEtaConsValue);
        TextView navigationInfoDestinationAddress = this.viewBinding.bottomSheetNavigator.navigationInfoDestinationAddress;
        Intrinsics.checkNotNullExpressionValue(navigationInfoDestinationAddress, "navigationInfoDestinationAddress");
        ViewExtensionKt.show(navigationInfoDestinationAddress);
    }

    private final void handleDrivingModeOnly(NavigatorActivityLayoutState state) {
        if (state.isSmartRangeEnabled()) {
            MaterialButton navigatorDrivingMode = this.viewBinding.navigatorDrivingMode;
            Intrinsics.checkNotNullExpressionValue(navigatorDrivingMode, "navigatorDrivingMode");
            ViewExtensionKt.show(navigatorDrivingMode);
            if (state.isDrivingModeSheetToggled()) {
                this.viewBinding.guidelineHorizontal.setGuidelinePercent(0.6f);
                AppCompatTextView navigationDrivingModeLabel = this.viewBinding.bottomSheetNavigator.navigationDrivingModeLabel;
                Intrinsics.checkNotNullExpressionValue(navigationDrivingModeLabel, "navigationDrivingModeLabel");
                ViewExtensionKt.show(navigationDrivingModeLabel);
                MaterialButton navigationDrivingModesInfoBtn = this.viewBinding.bottomSheetNavigator.navigationDrivingModesInfoBtn;
                Intrinsics.checkNotNullExpressionValue(navigationDrivingModesInfoBtn, "navigationDrivingModesInfoBtn");
                ViewExtensionKt.show(navigationDrivingModesInfoBtn);
                AppCompatTextView navigationDrivingModeDesc = this.viewBinding.bottomSheetNavigator.navigationDrivingModeDesc;
                Intrinsics.checkNotNullExpressionValue(navigationDrivingModeDesc, "navigationDrivingModeDesc");
                ViewExtensionKt.show(navigationDrivingModeDesc);
                ConstraintLayout drivingModeButtonContainer = this.viewBinding.bottomSheetNavigator.drivingModeButtonContainer;
                Intrinsics.checkNotNullExpressionValue(drivingModeButtonContainer, "drivingModeButtonContainer");
                ViewExtensionKt.show(drivingModeButtonContainer);
            } else {
                AppCompatTextView navigationDrivingModeLabel2 = this.viewBinding.bottomSheetNavigator.navigationDrivingModeLabel;
                Intrinsics.checkNotNullExpressionValue(navigationDrivingModeLabel2, "navigationDrivingModeLabel");
                ViewExtensionKt.hide(navigationDrivingModeLabel2);
                MaterialButton navigationDrivingModesInfoBtn2 = this.viewBinding.bottomSheetNavigator.navigationDrivingModesInfoBtn;
                Intrinsics.checkNotNullExpressionValue(navigationDrivingModesInfoBtn2, "navigationDrivingModesInfoBtn");
                ViewExtensionKt.hide(navigationDrivingModesInfoBtn2);
                AppCompatTextView navigationDrivingModeDesc2 = this.viewBinding.bottomSheetNavigator.navigationDrivingModeDesc;
                Intrinsics.checkNotNullExpressionValue(navigationDrivingModeDesc2, "navigationDrivingModeDesc");
                ViewExtensionKt.hide(navigationDrivingModeDesc2);
                ConstraintLayout drivingModeButtonContainer2 = this.viewBinding.bottomSheetNavigator.drivingModeButtonContainer;
                Intrinsics.checkNotNullExpressionValue(drivingModeButtonContainer2, "drivingModeButtonContainer");
                ViewExtensionKt.hide(drivingModeButtonContainer2);
            }
            updateDrivingModeButtons(state.getDrivingMode());
            return;
        }
        MaterialButton navigatorDrivingMode2 = this.viewBinding.navigatorDrivingMode;
        Intrinsics.checkNotNullExpressionValue(navigatorDrivingMode2, "navigatorDrivingMode");
        ViewExtensionKt.hide(navigatorDrivingMode2);
    }

    private final void updateDrivingModeButtons(SmartRangeManager.DrivingMode mode) {
        MaterialButton navigationDrivingModeNormal = this.viewBinding.bottomSheetNavigator.navigationDrivingModeNormal;
        Intrinsics.checkNotNullExpressionValue(navigationDrivingModeNormal, "navigationDrivingModeNormal");
        updateBottomSheetDrivingModeButton(navigationDrivingModeNormal, false);
        MaterialButton navigationDrivingModeSport = this.viewBinding.bottomSheetNavigator.navigationDrivingModeSport;
        Intrinsics.checkNotNullExpressionValue(navigationDrivingModeSport, "navigationDrivingModeSport");
        updateBottomSheetDrivingModeButton(navigationDrivingModeSport, false);
        MaterialButton navigationDrivingModeEco = this.viewBinding.bottomSheetNavigator.navigationDrivingModeEco;
        Intrinsics.checkNotNullExpressionValue(navigationDrivingModeEco, "navigationDrivingModeEco");
        updateBottomSheetDrivingModeButton(navigationDrivingModeEco, false);
        int i = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        if (i == 1) {
            this.viewBinding.navigatorDrivingMode.setIconResource(com.piaggio.bike.R.drawable.ic_riding_normal);
            MaterialButton navigationDrivingModeNormal2 = this.viewBinding.bottomSheetNavigator.navigationDrivingModeNormal;
            Intrinsics.checkNotNullExpressionValue(navigationDrivingModeNormal2, "navigationDrivingModeNormal");
            updateBottomSheetDrivingModeButton(navigationDrivingModeNormal2, true);
            return;
        }
        if (i == 2) {
            this.viewBinding.navigatorDrivingMode.setIconResource(com.piaggio.bike.R.drawable.ic_riding_sport);
            MaterialButton navigationDrivingModeSport2 = this.viewBinding.bottomSheetNavigator.navigationDrivingModeSport;
            Intrinsics.checkNotNullExpressionValue(navigationDrivingModeSport2, "navigationDrivingModeSport");
            updateBottomSheetDrivingModeButton(navigationDrivingModeSport2, true);
            return;
        }
        if (i == 3) {
            this.viewBinding.navigatorDrivingMode.setIconResource(com.piaggio.bike.R.drawable.ic_riding_eco);
            MaterialButton navigationDrivingModeEco2 = this.viewBinding.bottomSheetNavigator.navigationDrivingModeEco;
            Intrinsics.checkNotNullExpressionValue(navigationDrivingModeEco2, "navigationDrivingModeEco");
            updateBottomSheetDrivingModeButton(navigationDrivingModeEco2, true);
            return;
        }
        this.viewBinding.navigatorDrivingMode.setIconResource(com.piaggio.bike.R.drawable.ic_riding_normal);
        MaterialButton navigationDrivingModeNormal3 = this.viewBinding.bottomSheetNavigator.navigationDrivingModeNormal;
        Intrinsics.checkNotNullExpressionValue(navigationDrivingModeNormal3, "navigationDrivingModeNormal");
        updateBottomSheetDrivingModeButton(navigationDrivingModeNormal3, true);
    }

    private final void updateBottomSheetDrivingModeButton(MaterialButton button, boolean selected) {
        if (selected) {
            button.setBackgroundTintList(ContextCompat.getColorStateList(this.navigatorActivity.getBaseContext(), com.piaggio.bike.R.color.appColorAccent));
            button.setIconTint(ContextCompat.getColorStateList(this.navigatorActivity.getBaseContext(), com.piaggio.bike.R.color.white));
            button.setTextColor(Color.parseColor("#ffffff"));
        } else {
            button.setBackgroundTintList(ContextCompat.getColorStateList(this.navigatorActivity.getBaseContext(), com.piaggio.bike.R.color.white));
            button.setIconTint(ContextCompat.getColorStateList(this.navigatorActivity.getBaseContext(), com.piaggio.bike.R.color.black50));
            button.setTextColor(Color.parseColor("#000000"));
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorLayoutState$setState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigatorLayoutState.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorLayoutState$setState$1", f = "NavigatorLayoutState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C05071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ NavigatorActivityLayoutState $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05071(NavigatorActivityLayoutState navigatorActivityLayoutState, Continuation<? super C05071> continuation) {
            super(2, continuation);
            this.$state = navigatorActivityLayoutState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NavigatorLayoutState.this.new C05071(this.$state, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05071) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NavigatorLayoutState.this._layoutState.tryEmit(this.$state);
            return Unit.INSTANCE;
        }
    }

    public final void setState(NavigatorActivityLayoutState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Timber.INSTANCE.d("New state: " + state, new Object[0]);
        BuildersKt__Builders_commonKt.launch$default(this.lifecycleScope, Dispatchers.getIO(), null, new C05071(state, null), 2, null);
    }

    public final NavigatorActivityLayoutState getState() {
        return (NavigatorActivityLayoutState) CollectionsKt.firstOrNull((List) this._layoutState.getReplayCache());
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorLayoutState$setStateForResumeLastTrip$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NavigatorLayoutState.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.main.layoutstate.NavigatorLayoutState$setStateForResumeLastTrip$1", f = "NavigatorLayoutState.kt", i = {}, l = {632}, m = "invokeSuspend", n = {}, nl = {633}, s = {}, v = 2)
    static final class C05081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05081(Continuation<? super C05081> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NavigatorLayoutState.this.new C05081(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05081) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = NavigatorLayoutState.this.routeManager.getOngoingRoute(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            boolean z = obj != null;
            ArrayList<SavedRoute> navigationList = NavigatorLayoutState.this.navigatorMap.getNavigationList(NavigatorLayoutState.this.navigatorActivity);
            if (z || !navigationList.isEmpty()) {
                NavigatorLayoutState.this.viewBinding.btnResumeTrip.setEnabled(true);
                NavigatorLayoutState.this.viewBinding.btnResumeTrip.setBackgroundTintList(ColorStateList.valueOf(-1));
                NavigatorLayoutState.this.viewBinding.btnResumeTrip.setAlpha(1.0f);
            } else {
                NavigatorLayoutState.this.viewBinding.btnResumeTrip.setEnabled(false);
                NavigatorLayoutState.this.viewBinding.btnResumeTrip.setBackgroundTintList(ColorStateList.valueOf(-3355444));
                NavigatorLayoutState.this.viewBinding.btnResumeTrip.setAlpha(0.8f);
            }
            return Unit.INSTANCE;
        }
    }

    private final void setStateForResumeLastTrip() {
        BuildersKt__Builders_commonKt.launch$default(this.lifecycleScope, null, null, new C05081(null), 3, null);
    }
}
