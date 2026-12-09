package com.piaggio.bike.ui.navigator.purchase;

import androidx.exifinterface.media.ExifInterface;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.piaggio.bike.data.entities.ServiceProgram;
import com.piaggio.bike.data.model.NavigatorLicense;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", ServiceProgram.Intervention.REPLACING, ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.piaggio.bike.ui.navigator.purchase.NavigatorPurchaseViewModel$handleClickPaymentAction$$inlined$flatMapLatest$1", f = "NavigatorPurchaseViewModel.kt", i = {0, 0}, l = {189}, m = "invokeSuspend", n = {"$this$transformLatest", "it"}, nl = {-1}, s = {"L$0", "L$1"}, v = 2)
public final class NavigatorPurchaseViewModel$handleClickPaymentAction$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super Object>, Pair<? extends NavigatorPurchaseViewModel.UiState, ? extends String>, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavigatorPurchaseViewModel.UiAction.ClickPayment $action$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ NavigatorPurchaseViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigatorPurchaseViewModel$handleClickPaymentAction$$inlined$flatMapLatest$1(Continuation continuation, NavigatorPurchaseViewModel navigatorPurchaseViewModel, NavigatorPurchaseViewModel.UiAction.ClickPayment clickPayment) {
        super(3, continuation);
        this.this$0 = navigatorPurchaseViewModel;
        this.$action$inlined = clickPayment;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Object> flowCollector, Pair<? extends NavigatorPurchaseViewModel.UiState, ? extends String> pair, Continuation<? super Unit> continuation) {
        NavigatorPurchaseViewModel$handleClickPaymentAction$$inlined$flatMapLatest$1 navigatorPurchaseViewModel$handleClickPaymentAction$$inlined$flatMapLatest$1 = new NavigatorPurchaseViewModel$handleClickPaymentAction$$inlined$flatMapLatest$1(continuation, this.this$0, this.$action$inlined);
        navigatorPurchaseViewModel$handleClickPaymentAction$$inlined$flatMapLatest$1.L$0 = flowCollector;
        navigatorPurchaseViewModel$handleClickPaymentAction$$inlined$flatMapLatest$1.L$1 = pair;
        return navigatorPurchaseViewModel$handleClickPaymentAction$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object obj2 = this.L$1;
            NavigatorPurchaseViewModel$handleClickPaymentAction$$inlined$flatMapLatest$1 navigatorPurchaseViewModel$handleClickPaymentAction$$inlined$flatMapLatest$1 = this;
            NavigatorPurchaseViewModel.UiState uiState = (NavigatorPurchaseViewModel.UiState) ((Pair) obj2).component1();
            if (uiState.getIncompletePurchase() != null) {
                ProductDetails productDetails = uiState.getProductDetails();
                Intrinsics.checkNotNull(productDetails);
                String productId = productDetails.getProductId();
                Intrinsics.checkNotNullExpressionValue(productId, "getProductId(...)");
                Purchase incompletePurchase = uiState.getIncompletePurchase();
                NavigatorPurchaseViewModel navigatorPurchaseViewModel = this.this$0;
                NavigatorLicense navigatorLicense = uiState.getNavigatorLicense();
                if (navigatorLicense == null || (str = navigatorLicense.get_id()) == null) {
                    str = "";
                }
                flowFlowOf = navigatorPurchaseViewModel.renewLicense(str, this.$action$inlined.getBrand(), productId, this.$action$inlined.getPackageName(), incompletePurchase);
            } else if (uiState.getNavigatorLicense() == null || uiState.getNavigatorLicense().isNotFound()) {
                flowFlowOf = FlowKt.flowOf(NavigatorPurchaseViewModel.UiDestination.CreateLicenseConfirmDialog.INSTANCE);
            } else {
                ProductDetails productDetails2 = uiState.getProductDetails();
                Intrinsics.checkNotNull(productDetails2);
                flowFlowOf = FlowKt.flowOf(new NavigatorPurchaseViewModel.UiDestination.RenewLicenseConfirmDialog(productDetails2));
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, navigatorPurchaseViewModel$handleClickPaymentAction$$inlined$flatMapLatest$1) == coroutine_suspended) {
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
