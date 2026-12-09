package com.piaggio.bike.ui.maps.dealerlocator;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.google.android.material.appbar.AppBarLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.data.model.Dealer;
import com.piaggio.bike.databinding.ActivityPoiBinding;
import com.piaggio.bike.ui.maps.detail.MapDetailFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: DealerLocatorActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001\u000fB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityPoiBinding;", "Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorFragment$MapInterface;", "Lcom/piaggio/bike/ui/maps/detail/MapDetailFragment$FragmentInterface;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "openDetails", DealerLocatorActivity.RESULT_EXTRA_DEALER, "Lcom/piaggio/bike/data/model/Dealer;", "onAddToFavourites", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class DealerLocatorActivity extends Hilt_DealerLocatorActivity<ActivityPoiBinding> implements DealerLocatorFragment.MapInterface, MapDetailFragment.FragmentInterface {
    private static final String ACTION_SELECT_DEALER = "selectDealer";
    private static final String ACTION_SET_FAVOURITE_DEALER = "setFavouriteDealer";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int REQUEST_CODE = 44523;
    public static final String RESULT_EXTRA_DEALER = "dealer";

    @JvmStatic
    public static final void start(Context context) {
        INSTANCE.start(context);
    }

    @JvmStatic
    public static final void startForResultSelectDealer(Fragment fragment) {
        INSTANCE.startForResultSelectDealer(fragment);
    }

    @JvmStatic
    public static final void startForResultSetPreferredDealer(Fragment fragment) {
        INSTANCE.startForResultSetPreferredDealer(fragment);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: DealerLocatorActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityPoiBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityPoiBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityPoiBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityPoiBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityPoiBinding.inflate(p0);
        }
    }

    public DealerLocatorActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: DealerLocatorActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/maps/dealerlocator/DealerLocatorActivity$Companion;", "", "<init>", "()V", "REQUEST_CODE", "", "RESULT_EXTRA_DEALER", "", "ACTION_SET_FAVOURITE_DEALER", "ACTION_SELECT_DEALER", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "startForResultSetPreferredDealer", "fragment", "Landroidx/fragment/app/Fragment;", "startForResultSelectDealer", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void start(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) DealerLocatorActivity.class));
        }

        @JvmStatic
        public final void startForResultSetPreferredDealer(Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intent intent = new Intent(fragment.requireContext(), (Class<?>) DealerLocatorActivity.class);
            intent.setAction(DealerLocatorActivity.ACTION_SET_FAVOURITE_DEALER);
            fragment.startActivityForResult(intent, DealerLocatorActivity.REQUEST_CODE);
        }

        @JvmStatic
        public final void startForResultSelectDealer(Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intent intent = new Intent(fragment.requireContext(), (Class<?>) DealerLocatorActivity.class);
            intent.setAction(DealerLocatorActivity.ACTION_SELECT_DEALER);
            fragment.startActivityForResult(intent, DealerLocatorActivity.REQUEST_CODE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.maps.dealerlocator.Hilt_DealerLocatorActivity, com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DealerLocatorActivity dealerLocatorActivity = this;
        AppBarLayout root = ((ActivityPoiBinding) getViewBinding()).toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseActivity.spacingWithStatusBar$default(dealerLocatorActivity, root, false, 2, null);
        FrameLayout mainContainer = ((ActivityPoiBinding) getViewBinding()).mainContainer;
        Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
        BaseActivity.spacingWithNavigationBar$default(dealerLocatorActivity, mainContainer, false, 2, null);
        setSupportActionBar(((ActivityPoiBinding) getViewBinding()).toolbarLayout.toolbar);
        enableHomeAsUpNavigation(true);
        if (savedInstanceState == null) {
            ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, DealerLocatorFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, false, 252, null);
        }
    }

    @Override // com.piaggio.bike.ui.maps.dealerlocator.DealerLocatorFragment.MapInterface
    public void openDetails(Dealer dealer) {
        Intrinsics.checkNotNullParameter(dealer, "dealer");
        String action = getIntent().getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -737561760) {
                if (iHashCode == 1597051445 && action.equals(ACTION_SELECT_DEALER)) {
                    ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, MapDetailFragment.INSTANCE.newInstance(dealer, MapDetailFragment.Mode.SELECT_DEALER), null, 0, 0, 0, 0, true, 124, null);
                    return;
                }
            } else if (action.equals(ACTION_SET_FAVOURITE_DEALER)) {
                ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, MapDetailFragment.INSTANCE.newInstance(dealer, MapDetailFragment.Mode.SET_FAVOURITE_DEALER), null, 0, 0, 0, 0, true, 124, null);
                return;
            }
        }
        ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, MapDetailFragment.Companion.newInstance$default(MapDetailFragment.INSTANCE, dealer, null, 2, null), null, 0, 0, 0, 0, true, 124, null);
    }

    @Override // com.piaggio.bike.ui.maps.detail.MapDetailFragment.FragmentInterface
    public void onAddToFavourites(Dealer dealer) {
        Intrinsics.checkNotNullParameter(dealer, "dealer");
        Intent intent = new Intent();
        intent.putExtra(RESULT_EXTRA_DEALER, dealer);
        Unit unit = Unit.INSTANCE;
        setResult(-1, intent);
        finish();
    }
}
