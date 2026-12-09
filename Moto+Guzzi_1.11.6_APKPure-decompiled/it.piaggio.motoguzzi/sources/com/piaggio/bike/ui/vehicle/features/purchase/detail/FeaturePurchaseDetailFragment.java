package com.piaggio.bike.ui.vehicle.features.purchase.detail;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.facebook.internal.ServerProtocol;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.model.AdvancedFeature;
import com.piaggio.bike.data.vehicle.IDashboardConnector;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.databinding.FragmentFeaturePurchaseDetailBinding;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.commons.DialogsKt;
import com.piaggio.bike.ui.vehicle.features.VehicleFeaturesActivity;
import com.piaggio.bike.ui.vehicle.features.purchase.process.FeaturePurchaseProcessFragment;
import com.piaggio.bike.utils.InAppPurchaser;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import timber.log.Timber;

/* JADX INFO: compiled from: FeaturePurchaseDetailFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0015H\u0016J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\u000e\u0010\u001f\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010 J.\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010'H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentFeaturePurchaseDetailBinding;", "<init>", "()V", "viewModel", "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailViewModel;", "getViewModel", "()Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "dateFormatter", "Ljava/text/SimpleDateFormat;", "inAppPurchaser", "Lcom/piaggio/bike/utils/InAppPurchaser;", "productDetails", "Lcom/android/billingclient/api/ProductDetails;", "incompletePurchases", "", "Lcom/android/billingclient/api/Purchase;", "bindView", "", "bindState", "onDestroyView", "renderUI", ServerProtocol.DIALOG_PARAM_STATE, "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$State;", "handleSideEffect", "effect", "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$SideEffect;", "setUpInAppBilling", "fetchProducts", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showIapErrorDialog", "billingErrorCode", "", "positiveButton", "", "positiveCallback", "Lkotlin/Function0;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class FeaturePurchaseDetailFragment extends Hilt_FeaturePurchaseDetailFragment<FragmentFeaturePurchaseDetailBinding> {
    private static final String ARG_FEATURE = "arg_feature";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final SimpleDateFormat dateFormatter;
    private InAppPurchaser inAppPurchaser;
    private final List<Purchase> incompletePurchases;
    private ProductDetails productDetails;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$fetchProducts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeaturePurchaseDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment", f = "FeaturePurchaseDetailFragment.kt", i = {0, 1}, l = {315, TypedValues.AttributesType.TYPE_EASING}, m = "fetchProducts", n = {"feature", "feature"}, nl = {TypedValues.AttributesType.TYPE_PATH_ROTATE, 319}, s = {"L$0", "L$0"}, v = 2)
    static final class C05651 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C05651(Continuation<? super C05651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FeaturePurchaseDetailFragment.this.fetchProducts(this);
        }
    }

    @JvmStatic
    public static final FeaturePurchaseDetailFragment newInstance(AdvancedFeature advancedFeature) {
        return INSTANCE.newInstance(advancedFeature);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentFeaturePurchaseDetailBinding access$getViewBinding(FeaturePurchaseDetailFragment featurePurchaseDetailFragment) {
        return (FragmentFeaturePurchaseDetailBinding) featurePurchaseDetailFragment.getViewBinding();
    }

    public static final /* synthetic */ void access$renderUI(FeaturePurchaseDetailFragment featurePurchaseDetailFragment, FeaturePurchaseDetailContract.State state) {
        featurePurchaseDetailFragment.renderUI(state);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: FeaturePurchaseDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentFeaturePurchaseDetailBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentFeaturePurchaseDetailBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentFeaturePurchaseDetailBinding;", 0);
        }

        public final FragmentFeaturePurchaseDetailBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentFeaturePurchaseDetailBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentFeaturePurchaseDetailBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public FeaturePurchaseDetailFragment() {
        super(AnonymousClass1.INSTANCE);
        final FeaturePurchaseDetailFragment featurePurchaseDetailFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return featurePurchaseDetailFragment;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(featurePurchaseDetailFragment, Reflection.getOrCreateKotlinClass(FeaturePurchaseDetailViewModel.class), new Function0<ViewModelStore>() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return FragmentViewModelLazyKt.m178viewModels$lambda1(lazy).getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$special$$inlined$viewModels$default$4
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
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$special$$inlined$viewModels$default$5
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
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? featurePurchaseDetailFragment.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        });
        this.dateFormatter = new SimpleDateFormat("dd/MM/yyyy");
        this.incompletePurchases = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FeaturePurchaseDetailViewModel getViewModel() {
        return (FeaturePurchaseDetailViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: compiled from: FeaturePurchaseDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailFragment$Companion;", "", "<init>", "()V", "ARG_FEATURE", "", "newInstance", "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailFragment;", "feature", "Lcom/piaggio/bike/data/model/AdvancedFeature;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final FeaturePurchaseDetailFragment newInstance(AdvancedFeature feature) {
            Intrinsics.checkNotNullParameter(feature, "feature");
            FeaturePurchaseDetailFragment featurePurchaseDetailFragment = new FeaturePurchaseDetailFragment();
            featurePurchaseDetailFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(FeaturePurchaseDetailFragment.ARG_FEATURE, feature)));
            return featurePurchaseDetailFragment;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        FragmentActivity activity = getActivity();
        VehicleFeaturesActivity vehicleFeaturesActivity = activity instanceof VehicleFeaturesActivity ? (VehicleFeaturesActivity) activity : null;
        if (vehicleFeaturesActivity != null) {
            vehicleFeaturesActivity.showToolbar(true);
        }
        setUpInAppBilling();
        ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).btnAction.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeaturePurchaseDetailFragment.bindView$lambda$0(this.f$0, view);
            }
        });
        FragmentKt.setFragmentResultListener(this, FeaturePurchaseProcessFragment.PROCESS_RESULT, new Function2() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FeaturePurchaseDetailFragment.bindView$lambda$1(this.f$0, (String) obj, (Bundle) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$0(FeaturePurchaseDetailFragment featurePurchaseDetailFragment, View view) {
        Object next;
        int state = featurePurchaseDetailFragment.getViewModel().getState().getValue().getFeature().getState();
        if (state == 0) {
            ProductDetails productDetails = featurePurchaseDetailFragment.productDetails;
            if (productDetails != null) {
                InAppPurchaser inAppPurchaser = featurePurchaseDetailFragment.inAppPurchaser;
                if (inAppPurchaser != null) {
                    Intrinsics.checkNotNull(productDetails);
                    inAppPurchaser.showBillingDialog(productDetails);
                    return;
                }
                return;
            }
            featurePurchaseDetailFragment.showIapErrorDialog(4, featurePurchaseDetailFragment.getString(R.string.close), new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if (state != 1) {
            if (state != 2) {
                return;
            }
            featurePurchaseDetailFragment.getViewModel().sendEvent(FeaturePurchaseDetailContract.Event.ConsumeProductSuccess.INSTANCE);
            return;
        }
        Iterator<T> it2 = featurePurchaseDetailFragment.incompletePurchases.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((Purchase) next).getProducts().contains(featurePurchaseDetailFragment.getViewModel().getState().getValue().getFeature().getId()));
        Purchase purchase = (Purchase) next;
        if (purchase != null) {
            FeaturePurchaseDetailViewModel viewModel = featurePurchaseDetailFragment.getViewModel();
            String packageName = purchase.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            String purchaseToken = purchase.getPurchaseToken();
            Intrinsics.checkNotNullExpressionValue(purchaseToken, "getPurchaseToken(...)");
            viewModel.sendEvent(new FeaturePurchaseDetailContract.Event.PurchaseSuccess(packageName, purchaseToken));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$1(FeaturePurchaseDetailFragment featurePurchaseDetailFragment, String requestKey, Bundle bundle) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        int i = bundle.getInt(FeaturePurchaseProcessFragment.PROCESS_RESULT_STATUS);
        String string = bundle.getString(FeaturePurchaseProcessFragment.PROCESS_RESULT_PURCHASE_ON);
        if (string == null) {
            string = "";
        }
        featurePurchaseDetailFragment.getViewModel().sendEvent(new FeaturePurchaseDetailContract.Event.UpdateAdvancedFeatureStatus(i, string));
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindState() {
        super.bindState();
        FeaturePurchaseDetailFragment featurePurchaseDetailFragment = this;
        FlowKt.launchIn(FlowKt.onEach(getViewModel().getState(), new C05641(null)), LifecycleOwnerKt.getLifecycleScope(featurePurchaseDetailFragment));
        FlowKt.launchIn(FlowKt.onEach(getViewModel().getSideEffect(), new AnonymousClass2(null)), LifecycleOwnerKt.getLifecycleScope(featurePurchaseDetailFragment));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$bindState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeaturePurchaseDetailFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", ServerProtocol.DIALOG_PARAM_STATE, "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$State;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$bindState$1", f = "FeaturePurchaseDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C05641 extends SuspendLambda implements Function2<FeaturePurchaseDetailContract.State, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C05641(Continuation<? super C05641> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05641 c05641 = FeaturePurchaseDetailFragment.this.new C05641(continuation);
            c05641.L$0 = obj;
            return c05641;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FeaturePurchaseDetailContract.State state, Continuation<? super Unit> continuation) {
            return ((C05641) create(state, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final FeaturePurchaseDetailContract.State state = (FeaturePurchaseDetailContract.State) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ScrollView root = FeaturePurchaseDetailFragment.access$getViewBinding(FeaturePurchaseDetailFragment.this).getRoot();
            final FeaturePurchaseDetailFragment featurePurchaseDetailFragment = FeaturePurchaseDetailFragment.this;
            root.post(new Runnable() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$bindState$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    FeaturePurchaseDetailFragment.access$renderUI(featurePurchaseDetailFragment, state);
                }
            });
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$bindState$2, reason: invalid class name */
    /* JADX INFO: compiled from: FeaturePurchaseDetailFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/piaggio/bike/ui/vehicle/features/purchase/detail/FeaturePurchaseDetailContract$SideEffect;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$bindState$2", f = "FeaturePurchaseDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<FeaturePurchaseDetailContract.SideEffect, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = FeaturePurchaseDetailFragment.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FeaturePurchaseDetailContract.SideEffect sideEffect, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(sideEffect, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FeaturePurchaseDetailContract.SideEffect sideEffect = (FeaturePurchaseDetailContract.SideEffect) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FeaturePurchaseDetailFragment.this.handleSideEffect(sideEffect);
            return Unit.INSTANCE;
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        InAppPurchaser inAppPurchaser = this.inAppPurchaser;
        if (inAppPurchaser != null) {
            inAppPurchaser.release();
        }
        super.onDestroyView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void renderUI(FeaturePurchaseDetailContract.State state) {
        Timber.INSTANCE.d("[BL] Feature Purchase Frag renderUI call with " + state, new Object[0]);
        ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvFeature.setText(state.getFeature().getName());
        ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvPrice.setText(state.getFeature().getPrice());
        ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvDescription.setText(state.getFeature().getDescription());
        if (Intrinsics.areEqual(state.getFeature().getId(), "aprilia_feature_track_pack_660")) {
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvInstructionsLink.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FeaturePurchaseDetailFragment.renderUI$lambda$0(this.f$0, view);
                }
            });
        }
        int state2 = state.getFeature().getState();
        if (state2 == 0) {
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvFeaturePurchaseStatus.setText(getString(R.string.feature_unlock_status_lock));
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).btnAction.setText(getString(R.string.feature_unlock_purchase_title_button));
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvPrice.setVisibility(0);
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvPurchasedDate.setVisibility(8);
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvAdvise.setVisibility(8);
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).btnAction.setVisibility(0);
            return;
        }
        if (state2 == 1) {
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvFeaturePurchaseStatus.setText(getString(R.string.feature_unlock_status_lock));
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).btnAction.setText(getString(R.string.feature_purchase_restore_title_button));
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvPrice.setVisibility(0);
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvPurchasedDate.setVisibility(8);
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvAdvise.setVisibility(8);
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).btnAction.setVisibility(0);
            return;
        }
        if (state2 != 2) {
            if (state2 != 3) {
                return;
            }
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvFeaturePurchaseStatus.setText(getString(R.string.feature_unlock_status_unlock));
            TextView textView = ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvPurchasedDate;
            String string = getString(R.string.feature_unlock_purchased_date);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{state.getFeature().getPurchaseOn()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvPrice.setVisibility(8);
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvPurchasedDate.setVisibility(0);
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvAdvise.setVisibility(8);
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).btnAction.setVisibility(8);
            if (Intrinsics.areEqual(state.getFeature().getId(), "aprilia_feature_track_pack_660")) {
                ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvInstructionsLink.setVisibility(0);
                return;
            } else {
                ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvInstructionsLink.setVisibility(8);
                return;
            }
        }
        ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvFeaturePurchaseStatus.setText(getString(R.string.feature_unlock_status_lock));
        ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).btnAction.setText(getString(R.string.feature_unlock_activate_title_button));
        String purchaseOn = state.getFeature().getPurchaseOn();
        if (purchaseOn == null || purchaseOn.length() == 0) {
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvPurchasedDate.setText("");
        } else {
            TextView textView2 = ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvPurchasedDate;
            String string2 = getString(R.string.feature_unlock_purchased_date);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{state.getFeature().getPurchaseOn()}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView2.setText(str2);
        }
        ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvPrice.setVisibility(8);
        ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvPurchasedDate.setVisibility(0);
        ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvAdvise.setVisibility(0);
        ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).btnAction.setVisibility(0);
        if (Intrinsics.areEqual(state.getFeature().getId(), "aprilia_feature_track_pack_660")) {
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvInstructionsLink.setVisibility(0);
        } else {
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvInstructionsLink.setVisibility(8);
        }
        IDashboardConnector dashboardConnector = DataManager.INSTANCE.getDashboardConnector();
        if (dashboardConnector != null && dashboardConnector.isConnected()) {
            MaterialButton btnAction = ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).btnAction;
            Intrinsics.checkNotNullExpressionValue(btnAction, "btnAction");
            ViewExtensionKt.enable(btnAction);
            ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvAdvise.setText(getString(R.string.feature_unlock_activate_note));
            return;
        }
        MaterialButton btnAction2 = ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).btnAction;
        Intrinsics.checkNotNullExpressionValue(btnAction2, "btnAction");
        ViewExtensionKt.disable(btnAction2);
        ((FragmentFeaturePurchaseDetailBinding) getViewBinding()).tvAdvise.setText(getString(R.string.feature_unlock_activate_note_disconnected));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderUI$lambda$0(FeaturePurchaseDetailFragment featurePurchaseDetailFragment, View view) {
        featurePurchaseDetailFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://pg-mob-app-assets.s3.us-east-2.amazonaws.com/manuals/aprilia/rs660.pdf")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSideEffect(FeaturePurchaseDetailContract.SideEffect effect) {
        Timber.INSTANCE.d("[BL] Feature Purchase Frag handle event", new Object[0]);
        if (!(effect instanceof FeaturePurchaseDetailContract.SideEffect.PurchaseFeature)) {
            throw new NoWhenBranchMatchedException();
        }
        FragmentActivity activity = getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            FeaturePurchaseDetailContract.SideEffect.PurchaseFeature purchaseFeature = (FeaturePurchaseDetailContract.SideEffect.PurchaseFeature) effect;
            ActivityExtensionKt.replaceFragmentWithAnimation$default(appCompatActivity, R.id.container, FeaturePurchaseProcessFragment.INSTANCE.newInstance(purchaseFeature.getFeature(), purchaseFeature.getPurchaseToken(), purchaseFeature.getPackageName()), null, true, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$setUpInAppBilling$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeaturePurchaseDetailFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$setUpInAppBilling$1", f = "FeaturePurchaseDetailFragment.kt", i = {1, 1}, l = {283, 285}, m = "invokeSuspend", n = {"it", "$i$a$-onSuccess-FeaturePurchaseDetailFragment$setUpInAppBilling$1$5"}, nl = {284, 286}, s = {"Z$0", "I$0"}, v = 2)
    static final class C05661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        boolean Z$0;
        int label;

        C05661(Continuation<? super C05661> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FeaturePurchaseDetailFragment.this.new C05661(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05661) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:24:0x00a4  */
        /* JADX WARN: Code duplicated, block: B:25:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:27:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:30:0x00c9  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object obj2;
            final FeaturePurchaseDetailFragment featurePurchaseDetailFragment;
            Throwable thM1376exceptionOrNullimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FeaturePurchaseDetailFragment featurePurchaseDetailFragment2 = FeaturePurchaseDetailFragment.this;
                FragmentActivity fragmentActivityRequireActivity = FeaturePurchaseDetailFragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                FragmentActivity fragmentActivity = fragmentActivityRequireActivity;
                final FeaturePurchaseDetailFragment featurePurchaseDetailFragment3 = FeaturePurchaseDetailFragment.this;
                Function2 function2 = new Function2() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$setUpInAppBilling$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return FeaturePurchaseDetailFragment.C05661.invokeSuspend$lambda$0(featurePurchaseDetailFragment3, (Purchase) obj3, ((Boolean) obj4).booleanValue());
                    }
                };
                final FeaturePurchaseDetailFragment featurePurchaseDetailFragment4 = FeaturePurchaseDetailFragment.this;
                Function0 function0 = new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$setUpInAppBilling$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FeaturePurchaseDetailFragment.C05661.invokeSuspend$lambda$1(featurePurchaseDetailFragment4);
                    }
                };
                final FeaturePurchaseDetailFragment featurePurchaseDetailFragment5 = FeaturePurchaseDetailFragment.this;
                Function1 function1 = new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$setUpInAppBilling$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return FeaturePurchaseDetailFragment.C05661.invokeSuspend$lambda$2(featurePurchaseDetailFragment5, ((Integer) obj3).intValue());
                    }
                };
                final FeaturePurchaseDetailFragment featurePurchaseDetailFragment6 = FeaturePurchaseDetailFragment.this;
                featurePurchaseDetailFragment2.inAppPurchaser = new InAppPurchaser(fragmentActivity, function2, function0, function1, new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$setUpInAppBilling$1$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FeaturePurchaseDetailFragment.C05661.invokeSuspend$lambda$3(featurePurchaseDetailFragment6);
                    }
                });
                InAppPurchaser inAppPurchaser = FeaturePurchaseDetailFragment.this.inAppPurchaser;
                Intrinsics.checkNotNull(inAppPurchaser);
                this.label = 1;
                obj = FlowKt.first(inAppPurchaser.initialize(), this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            value = obj2;
            featurePurchaseDetailFragment = FeaturePurchaseDetailFragment.this;
            thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
            if (thM1376exceptionOrNullimpl != null) {
                if (thM1376exceptionOrNullimpl instanceof InAppPurchaser.BillingServiceDisconnectedException) {
                    Context contextRequireContext = featurePurchaseDetailFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    DialogsKt.showToast$default(contextRequireContext, "Can't connect to Billing service ", 0, 2, (Object) null);
                } else if (thM1376exceptionOrNullimpl instanceof InAppPurchaser.BillingSetupFailedException) {
                    featurePurchaseDetailFragment.showIapErrorDialog(2, featurePurchaseDetailFragment.getString(R.string.retry), new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$setUpInAppBilling$1$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FeaturePurchaseDetailFragment.C05661.invokeSuspend$lambda$5$0(featurePurchaseDetailFragment);
                        }
                    });
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
            value = ((Result) obj).getValue();
            FeaturePurchaseDetailFragment featurePurchaseDetailFragment7 = FeaturePurchaseDetailFragment.this;
            if (Result.m1380isSuccessimpl(value)) {
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                this.L$0 = value;
                this.Z$0 = zBooleanValue;
                this.I$0 = 0;
                this.label = 2;
                if (featurePurchaseDetailFragment7.fetchProducts(this) != coroutine_suspended) {
                    obj2 = value;
                    value = obj2;
                }
                return coroutine_suspended;
            }
            featurePurchaseDetailFragment = FeaturePurchaseDetailFragment.this;
            thM1376exceptionOrNullimpl = Result.m1376exceptionOrNullimpl(value);
            if (thM1376exceptionOrNullimpl != null) {
                if (thM1376exceptionOrNullimpl instanceof InAppPurchaser.BillingServiceDisconnectedException) {
                    Context contextRequireContext2 = featurePurchaseDetailFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    DialogsKt.showToast$default(contextRequireContext2, "Can't connect to Billing service ", 0, 2, (Object) null);
                } else if (thM1376exceptionOrNullimpl instanceof InAppPurchaser.BillingSetupFailedException) {
                    featurePurchaseDetailFragment.showIapErrorDialog(2, featurePurchaseDetailFragment.getString(R.string.retry), new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$setUpInAppBilling$1$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FeaturePurchaseDetailFragment.C05661.invokeSuspend$lambda$5$0(featurePurchaseDetailFragment);
                        }
                    });
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(FeaturePurchaseDetailFragment featurePurchaseDetailFragment, Purchase purchase, boolean z) {
            if (z) {
                FeaturePurchaseDetailViewModel viewModel = featurePurchaseDetailFragment.getViewModel();
                String packageName = purchase.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                String purchaseToken = purchase.getPurchaseToken();
                Intrinsics.checkNotNullExpressionValue(purchaseToken, "getPurchaseToken(...)");
                viewModel.sendEvent(new FeaturePurchaseDetailContract.Event.PurchaseSuccess(packageName, purchaseToken));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(FeaturePurchaseDetailFragment featurePurchaseDetailFragment) {
            Context contextRequireContext = featurePurchaseDetailFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            DialogsKt.showToast$default(contextRequireContext, R.string.cancel, 0, 2, (Object) null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(FeaturePurchaseDetailFragment featurePurchaseDetailFragment, int i) {
            FeaturePurchaseDetailFragment.showIapErrorDialog$default(featurePurchaseDetailFragment, i, featurePurchaseDetailFragment.getString(R.string.common_ok), null, 4, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3(FeaturePurchaseDetailFragment featurePurchaseDetailFragment) throws InterruptedException {
            BuildersKt__BuildersKt.runBlocking$default(null, new FeaturePurchaseDetailFragment$setUpInAppBilling$1$4$1(featurePurchaseDetailFragment, null), 1, null);
            featurePurchaseDetailFragment.getViewModel().sendEvent(new FeaturePurchaseDetailContract.Event.UpdateAdvancedFeatureStatus(1, ""));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$5$0(FeaturePurchaseDetailFragment featurePurchaseDetailFragment) {
            featurePurchaseDetailFragment.setUpInAppBilling();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpInAppBilling() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C05661(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b3 A[PHI: r1 r8
      0x00b3: PHI (r1v16 java.util.List<com.android.billingclient.api.Purchase>) = 
      (r1v12 java.util.List<com.android.billingclient.api.Purchase>)
      (r1v31 java.util.List<com.android.billingclient.api.Purchase>)
     binds: [B:29:0x0098, B:37:0x00b1] A[DONT_GENERATE, DONT_INLINE]
      0x00b3: PHI (r8v3 kotlin.jvm.internal.Ref$ObjectRef) = (r8v1 kotlin.jvm.internal.Ref$ObjectRef), (r8v11 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:29:0x0098, B:37:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:53:0x0100  */
    /* JADX WARN: Code duplicated, block: B:57:0x0119  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[LOOP:0: B:46:0x00dc->B:62:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v24, types: [T, com.piaggio.bike.data.model.AdvancedFeature] */
    public final Object fetchProducts(Continuation<? super Unit> continuation) {
        C05651 c05651;
        Ref.ObjectRef objectRef;
        FeaturePurchaseDetailFragment featurePurchaseDetailFragment;
        ProductDetails productDetails;
        List<Purchase> list;
        InAppPurchaser inAppPurchaser;
        Object objQueryIncompletePurchase;
        List<Purchase> list2;
        Ref.ObjectRef objectRef2;
        List listEmptyList;
        Vehicle associatedVehicle;
        int iIntValue;
        boolean z;
        Integer dbs;
        List list3;
        if (continuation instanceof C05651) {
            c05651 = (C05651) continuation;
            if ((c05651.label & Integer.MIN_VALUE) != 0) {
                c05651.label -= Integer.MIN_VALUE;
            } else {
                c05651 = new C05651(continuation);
            }
        } else {
            c05651 = new C05651(continuation);
        }
        Object objQueryProduct = c05651.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c05651.label;
        Object obj = null;
        if (i == 0) {
            ResultKt.throwOnFailure(objQueryProduct);
            objectRef = new Ref.ObjectRef();
            Bundle arguments = getArguments();
            T t = arguments != null ? (AdvancedFeature) arguments.getParcelable(ARG_FEATURE) : 0;
            Intrinsics.checkNotNull(t);
            objectRef.element = t;
            InAppPurchaser inAppPurchaser2 = this.inAppPurchaser;
            if (inAppPurchaser2 == null) {
                featurePurchaseDetailFragment = this;
                productDetails = null;
                featurePurchaseDetailFragment.productDetails = productDetails;
                this.incompletePurchases.clear();
                list = this.incompletePurchases;
                inAppPurchaser = this.inAppPurchaser;
                if (inAppPurchaser != null) {
                    c05651.L$0 = objectRef;
                    c05651.L$1 = list;
                    c05651.label = 2;
                    objQueryIncompletePurchase = inAppPurchaser.queryIncompletePurchase(c05651);
                    if (objQueryIncompletePurchase != coroutine_suspended) {
                        list2 = list;
                        objQueryProduct = objQueryIncompletePurchase;
                        objectRef2 = objectRef;
                        list3 = (List) objQueryProduct;
                        if (list3 != null) {
                            listEmptyList = list3;
                        } else {
                            objectRef = objectRef2;
                            list = list2;
                            list2 = list;
                            listEmptyList = CollectionsKt.emptyList();
                            objectRef2 = objectRef;
                        }
                    }
                } else {
                    list2 = list;
                    listEmptyList = CollectionsKt.emptyList();
                    objectRef2 = objectRef;
                }
                list2.addAll(listEmptyList);
                associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
                if (associatedVehicle != null) {
                    iIntValue = 0;
                } else {
                    iIntValue = 0;
                }
                for (Object obj2 : this.incompletePurchases) {
                    if (((Purchase) obj2).getProducts().contains(((AdvancedFeature) objectRef2.element).getId())) {
                        obj = obj2;
                        break;
                    }
                }
                if (obj != null) {
                    z = true;
                } else {
                    z = false;
                }
                Timber.INSTANCE.d("[BL] Feature Purchase Detail frag existPurchaseIncomplete " + z, new Object[0]);
                objectRef2.element = AdvancedFeature.copy$default((AdvancedFeature) objectRef2.element, null, null, null, null, 0, null, z ? 1 : ((AdvancedFeature) objectRef2.element).featureStatus(iIntValue), null, null, 447, null);
                getViewModel().sendEvent(new FeaturePurchaseDetailContract.Event.SetupAdvancedFeature((AdvancedFeature) objectRef2.element));
                return Unit.INSTANCE;
            }
            String id = ((AdvancedFeature) objectRef.element).getId();
            c05651.L$0 = objectRef;
            c05651.L$1 = this;
            c05651.label = 1;
            objQueryProduct = inAppPurchaser2.queryProduct(id, "inapp", c05651);
            if (objQueryProduct != coroutine_suspended) {
                featurePurchaseDetailFragment = this;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            featurePurchaseDetailFragment = (FeaturePurchaseDetailFragment) c05651.L$1;
            objectRef = (Ref.ObjectRef) c05651.L$0;
            ResultKt.throwOnFailure(objQueryProduct);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) c05651.L$1;
            objectRef2 = (Ref.ObjectRef) c05651.L$0;
            ResultKt.throwOnFailure(objQueryProduct);
        }
        list3 = (List) objQueryProduct;
        if (list3 != null) {
            listEmptyList = list3;
        } else {
            objectRef = objectRef2;
            list = list2;
            list2 = list;
            listEmptyList = CollectionsKt.emptyList();
            objectRef2 = objectRef;
        }
        list2.addAll(listEmptyList);
        associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        if (associatedVehicle != null || (dbs = associatedVehicle.getDbs()) == null) {
            iIntValue = 0;
        } else {
            iIntValue = dbs.intValue();
        }
        while (r4.hasNext()) {
            if (((Purchase) obj2).getProducts().contains(((AdvancedFeature) objectRef2.element).getId())) {
                obj = obj2;
                break;
            }
        }
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        Timber.INSTANCE.d("[BL] Feature Purchase Detail frag existPurchaseIncomplete " + z, new Object[0]);
        objectRef2.element = AdvancedFeature.copy$default((AdvancedFeature) objectRef2.element, null, null, null, null, 0, null, z ? 1 : ((AdvancedFeature) objectRef2.element).featureStatus(iIntValue), null, null, 447, null);
        getViewModel().sendEvent(new FeaturePurchaseDetailContract.Event.SetupAdvancedFeature((AdvancedFeature) objectRef2.element));
        return Unit.INSTANCE;
        productDetails = (ProductDetails) objQueryProduct;
        featurePurchaseDetailFragment.productDetails = productDetails;
        this.incompletePurchases.clear();
        list = this.incompletePurchases;
        inAppPurchaser = this.inAppPurchaser;
        if (inAppPurchaser != null) {
            c05651.L$0 = objectRef;
            c05651.L$1 = list;
            c05651.label = 2;
            objQueryIncompletePurchase = inAppPurchaser.queryIncompletePurchase(c05651);
            if (objQueryIncompletePurchase != coroutine_suspended) {
                list2 = list;
                objQueryProduct = objQueryIncompletePurchase;
                objectRef2 = objectRef;
                list3 = (List) objQueryProduct;
                if (list3 != null) {
                    listEmptyList = list3;
                } else {
                    objectRef = objectRef2;
                    list = list2;
                    list2 = list;
                    listEmptyList = CollectionsKt.emptyList();
                    objectRef2 = objectRef;
                }
            }
            return coroutine_suspended;
        }
        list2 = list;
        listEmptyList = CollectionsKt.emptyList();
        objectRef2 = objectRef;
        list2.addAll(listEmptyList);
        associatedVehicle = DataManager.INSTANCE.getAssociatedVehicle();
        if (associatedVehicle != null) {
            iIntValue = 0;
        } else {
            iIntValue = 0;
        }
        while (r4.hasNext()) {
            if (((Purchase) obj2).getProducts().contains(((AdvancedFeature) objectRef2.element).getId())) {
                obj = obj2;
                break;
            }
        }
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        Timber.INSTANCE.d("[BL] Feature Purchase Detail frag existPurchaseIncomplete " + z, new Object[0]);
        objectRef2.element = AdvancedFeature.copy$default((AdvancedFeature) objectRef2.element, null, null, null, null, 0, null, z ? 1 : ((AdvancedFeature) objectRef2.element).featureStatus(iIntValue), null, null, 447, null);
        getViewModel().sendEvent(new FeaturePurchaseDetailContract.Event.SetupAdvancedFeature((AdvancedFeature) objectRef2.element));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void showIapErrorDialog$default(FeaturePurchaseDetailFragment featurePurchaseDetailFragment, int i, String str, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        featurePurchaseDetailFragment.showIapErrorDialog(i, str, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showIapErrorDialog(int billingErrorCode, String positiveButton, Function0<Unit> positiveCallback) {
        DialogSettings dialogSettings = new DialogSettings();
        dialogSettings.setType(DialogSettings.Type.ERROR);
        String string = getString(R.string.dialog_title_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialogSettings.setTitle(string);
        InAppPurchaser.Companion companion = InAppPurchaser.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        dialogSettings.setMessage(companion.parseBillingErrorCodeToMessage(billingErrorCode, contextRequireContext));
        if (positiveButton != null) {
            dialogSettings.setPositiveButtonLabel(positiveButton);
        }
        dialogSettings.setBoldPositiveButton(true);
        dialogSettings.setPositiveButtonCallback(positiveCallback);
        dialogSettings.setNegativeButtonLabel(getString(R.string.cancel));
        dialogSettings.setNegativeButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.purchase.detail.FeaturePurchaseDetailFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FeaturePurchaseDetailFragment.showIapErrorDialog$lambda$0$0(this.f$0);
            }
        });
        dialogSettings.setShowIcon(true);
        dialogSettings.setTitleColor(Integer.valueOf(ContextCompat.getColor(requireContext(), android.R.color.black)));
        dialogSettings.setMessageColor(Integer.valueOf(ContextCompat.getColor(requireContext(), android.R.color.black)));
        showCustomDialog(dialogSettings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showIapErrorDialog$lambda$0$0(FeaturePurchaseDetailFragment featurePurchaseDetailFragment) {
        featurePurchaseDetailFragment.requireActivity().getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }
}
