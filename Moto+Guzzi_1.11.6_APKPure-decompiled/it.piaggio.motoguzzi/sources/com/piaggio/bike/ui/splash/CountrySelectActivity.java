package com.piaggio.bike.ui.splash;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import com.facebook.appevents.UserDataStore;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseViewBindingActivity;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.data.authentication.AuthenticationManager;
import com.piaggio.bike.data.entities.Country;
import com.piaggio.bike.databinding.ActivityCountrySelectBinding;
import com.piaggio.bike.ui.home.HomeActivity;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: CountrySelectActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u000bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/splash/CountrySelectActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityCountrySelectBinding;", "Lcom/piaggio/bike/ui/splash/CountrySelectFragment$Delegate;", "<init>", "()V", "bindView", "", "onCountrySelected", UserDataStore.COUNTRY, "Lcom/piaggio/bike/data/entities/Country;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CountrySelectActivity extends BaseViewBindingActivity<ActivityCountrySelectBinding> implements CountrySelectFragment.Delegate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final void start(Context context) {
        INSTANCE.start(context);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.splash.CountrySelectActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: CountrySelectActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityCountrySelectBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityCountrySelectBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityCountrySelectBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityCountrySelectBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityCountrySelectBinding.inflate(p0);
        }
    }

    public CountrySelectActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: CountrySelectActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/splash/CountrySelectActivity$Companion;", "", "<init>", "()V", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void start(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) CountrySelectActivity.class));
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void bindView() {
        super.bindView();
        ActivityExtensionKt.replaceFragment$default(this, R.id.main_container, CountrySelectFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, false, 252, null);
    }

    @Override // com.piaggio.bike.ui.splash.CountrySelectFragment.Delegate
    public void onCountrySelected(Country country) {
        if (country != null) {
            DataManager.INSTANCE.setCountry(country);
            if (Intrinsics.areEqual(country.getCode(), "zh")) {
                AuthenticationManager.INSTANCE.insertChineseUser("ChinaUserId");
            }
            if (!DataManager.INSTANCE.isChineseUser() && DataManager.INSTANCE.getFirebaseTrackLater()) {
                CountrySelectActivity countrySelectActivity = this;
                PiaggioAnalyticsKt.setScreen(getFirebaseAnalytics(), countrySelectActivity, "tutorial");
                PiaggioAnalyticsKt.setScreen(getFirebaseAnalytics(), countrySelectActivity, "country_selection");
                DataManager.INSTANCE.setFirebaseTrackLater(false);
            }
            startActivity(new Intent(this, (Class<?>) HomeActivity.class));
            finish();
        }
    }
}
