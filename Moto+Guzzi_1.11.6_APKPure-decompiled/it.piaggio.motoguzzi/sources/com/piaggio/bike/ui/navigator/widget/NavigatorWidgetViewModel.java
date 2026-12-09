package com.piaggio.bike.ui.navigator.widget;

import androidx.lifecycle.ViewModelKt;
import com.piaggio.bike.base.BaseViewModel;
import com.piaggio.bike.data.featureflag.NavigatorLicenseFeatureFlag;
import com.piaggio.bike.data.manager.NavigatorLicenseManager;
import com.piaggio.bike.data.model.NavigatorLicense;
import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: NavigatorWidgetViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/navigator/widget/NavigatorWidgetViewModel;", "Lcom/piaggio/bike/base/BaseViewModel;", "navigatorLicenseManager", "Lcom/piaggio/bike/data/manager/NavigatorLicenseManager;", "<init>", "(Lcom/piaggio/bike/data/manager/NavigatorLicenseManager;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/piaggio/bike/ui/navigator/widget/NavigatorWidgetViewModel$UiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "UiState", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigatorWidgetViewModel extends BaseViewModel {
    private final MutableStateFlow<UiState> _uiState;
    private final StateFlow<UiState> uiState;

    /* JADX WARN: Multi-variable type inference failed */
    @Inject
    public NavigatorWidgetViewModel(NavigatorLicenseManager navigatorLicenseManager) {
        Intrinsics.checkNotNullParameter(navigatorLicenseManager, "navigatorLicenseManager");
        MutableStateFlow<UiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new UiState(null, 1, 0 == true ? 1 : 0));
        this._uiState = MutableStateFlow;
        this.uiState = FlowKt.asStateFlow(MutableStateFlow);
        String vid = NavigatorLicenseFeatureFlag.INSTANCE.getInstance().getVid();
        Intrinsics.checkNotNull(vid);
        FlowKt.launchIn(FlowKt.onEach(navigatorLicenseManager.getNavigatorLicenseObserver(vid), new AnonymousClass1(null)), ViewModelKt.getViewModelScope(this));
    }

    public final StateFlow<UiState> getUiState() {
        return this.uiState;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.widget.NavigatorWidgetViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorWidgetViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.navigator.widget.NavigatorWidgetViewModel$1", f = "NavigatorWidgetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<NavigatorLicense, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = NavigatorWidgetViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(NavigatorLicense navigatorLicense, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(navigatorLicense, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            NavigatorLicense navigatorLicense = (NavigatorLicense) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                NavigatorWidgetViewModel.this._uiState.setValue(((UiState) NavigatorWidgetViewModel.this._uiState.getValue()).copy(navigatorLicense));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: compiled from: NavigatorWidgetViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/navigator/widget/NavigatorWidgetViewModel$UiState;", "", "navigatorLicense", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "<init>", "(Lcom/piaggio/bike/data/model/NavigatorLicense;)V", "getNavigatorLicense", "()Lcom/piaggio/bike/data/model/NavigatorLicense;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UiState {
        private final NavigatorLicense navigatorLicense;

        /* JADX WARN: Multi-variable type inference failed */
        public UiState() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ UiState copy$default(UiState uiState, NavigatorLicense navigatorLicense, int i, Object obj) {
            if ((i & 1) != 0) {
                navigatorLicense = uiState.navigatorLicense;
            }
            return uiState.copy(navigatorLicense);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final NavigatorLicense getNavigatorLicense() {
            return this.navigatorLicense;
        }

        public final UiState copy(NavigatorLicense navigatorLicense) {
            return new UiState(navigatorLicense);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UiState) && Intrinsics.areEqual(this.navigatorLicense, ((UiState) other).navigatorLicense);
        }

        public int hashCode() {
            NavigatorLicense navigatorLicense = this.navigatorLicense;
            if (navigatorLicense == null) {
                return 0;
            }
            return navigatorLicense.hashCode();
        }

        public String toString() {
            return "UiState(navigatorLicense=" + this.navigatorLicense + Constants.CLOSER;
        }

        public UiState(NavigatorLicense navigatorLicense) {
            this.navigatorLicense = navigatorLicense;
        }

        public /* synthetic */ UiState(NavigatorLicense navigatorLicense, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : navigatorLicense);
        }

        public final NavigatorLicense getNavigatorLicense() {
            return this.navigatorLicense;
        }
    }
}
