package com.piaggio.bike.ui.sos;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.android.material.appbar.AppBarLayout;
import com.here.posclient.PositionEstimate;
import com.piaggio.bike.R;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.databinding.ActivitySosBinding;
import com.piaggio.bike.ui.home.HomeActivity;
import com.piaggio.bike.ui.sos.fallevent.SosFallEventFragment;
import com.piaggio.bike.ui.sos.model.SosEvent;
import com.piaggio.bike.ui.sos.receivedevent.SosReceivedEventFragment;
import com.piaggio.bike.ui.sos.sentevent.SosSentEventFragment;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: SosEventActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0014J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0012\u0010\u000e\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010\u000f\u001a\u00020\u0006H\u0014¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/sos/SosEventActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivitySosBinding;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", SDKConstants.PARAM_INTENT, "Landroid/content/Intent;", "bindView", "onBackPressedActivity", "handleIntent", "onDestroy", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class SosEventActivity extends Hilt_SosEventActivity<ActivitySosBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String EXTRA_NOTIFICATION_TYPE = "EXTRA_SOS_NOTIFICATION_TYPE";
    private static final String EXTRA_SCREEN_TYPE = "EXTRA_SCREEN_TYPE";
    private static final String EXTRA_SOS_ERROR = "EXTRA_SOS_ERROR";
    private static final String EXTRA_SOS_EVENT = "EXTRA_SOS_EVENT";
    private static final int SCREEN_PENDING_SENT_EVENT = 4445;
    private static final int SCREEN_RECEIVING_EVENT = 3434;
    private static final int SCREEN_SAFE_EVENT = 5454;
    private static final int SCREEN_SENDING_EVENT = 2424;
    private static final int SCREEN_SEND_FAIL_EVENT = 2425;
    private static final int SCREEN_SENT_EVENT = 4444;

    @JvmStatic
    public static final Intent createSosReceivingEventIntent(Context context, SosEvent sosEvent) {
        return INSTANCE.createSosReceivingEventIntent(context, sosEvent);
    }

    @JvmStatic
    public static final Intent createSosSafeEventIntent(Context context, SosEvent sosEvent, String str) {
        return INSTANCE.createSosSafeEventIntent(context, sosEvent, str);
    }

    @JvmStatic
    public static final Intent createSosSendFailEventIntent(Context context, Throwable th) {
        return INSTANCE.createSosSendFailEventIntent(context, th);
    }

    @JvmStatic
    public static final Intent createSosSendingEventIntent(Context context) {
        return INSTANCE.createSosSendingEventIntent(context);
    }

    @JvmStatic
    public static final Intent createSosSentEventIntent(Context context) {
        return INSTANCE.createSosSentEventIntent(context);
    }

    @JvmStatic
    public static final void startSosPendingSentEventScreen(Context context, SosEvent sosEvent) {
        INSTANCE.startSosPendingSentEventScreen(context, sosEvent);
    }

    @JvmStatic
    public static final void startSosReceivingEventScreen(Context context, SosEvent sosEvent) {
        INSTANCE.startSosReceivingEventScreen(context, sosEvent);
    }

    @JvmStatic
    public static final void startSosSendingEventScreen(Context context) {
        INSTANCE.startSosSendingEventScreen(context);
    }

    @JvmStatic
    public static final void startSosSentEventScreen(Context context) {
        INSTANCE.startSosSentEventScreen(context);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.SosEventActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosEventActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivitySosBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivitySosBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivitySosBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivitySosBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivitySosBinding.inflate(p0);
        }
    }

    public SosEventActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: SosEventActivity.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0012\u0010\u0019\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\u0012\u0010\u001a\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\u001a\u0010\u001b\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001c\u001a\u00020\u001dH\u0007J\u001a\u0010\u001e\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001c\u001a\u00020\u001dH\u0007J$\u0010\u001f\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0007J\u001a\u0010!\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001c\u001a\u00020\u001dH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/piaggio/bike/ui/sos/SosEventActivity$Companion;", "", "<init>", "()V", SosEventActivity.EXTRA_SCREEN_TYPE, "", SosEventActivity.EXTRA_SOS_EVENT, SosEventActivity.EXTRA_SOS_ERROR, "EXTRA_NOTIFICATION_TYPE", "SCREEN_SENDING_EVENT", "", "SCREEN_SEND_FAIL_EVENT", "SCREEN_RECEIVING_EVENT", "SCREEN_SENT_EVENT", "SCREEN_PENDING_SENT_EVENT", "SCREEN_SAFE_EVENT", "startSosSendingEventScreen", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "createSosSendingEventIntent", "Landroid/content/Intent;", "createSosSendFailEventIntent", "throwable", "", "startSosSentEventScreen", "createSosSentEventIntent", "startSosReceivingEventScreen", "sosEvent", "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "createSosReceivingEventIntent", "createSosSafeEventIntent", "sosNotificationType", "startSosPendingSentEventScreen", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void startSosSendingEventScreen(Context context) {
            Intent intent = new Intent(context, (Class<?>) SosEventActivity.class);
            intent.addFlags(PositionEstimate.Value.GNSS_QUALITY);
            intent.putExtra(SosEventActivity.EXTRA_SCREEN_TYPE, SosEventActivity.SCREEN_SENDING_EVENT);
            if (context != null) {
                context.startActivity(intent);
            }
        }

        @JvmStatic
        public final Intent createSosSendingEventIntent(Context context) {
            Intent intent = new Intent(context, (Class<?>) SosEventActivity.class);
            intent.putExtra(SosEventActivity.EXTRA_SCREEN_TYPE, SosEventActivity.SCREEN_SENDING_EVENT);
            return intent;
        }

        @JvmStatic
        public final Intent createSosSendFailEventIntent(Context context, Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Intent intent = new Intent(context, (Class<?>) SosEventActivity.class);
            intent.putExtra(SosEventActivity.EXTRA_SCREEN_TYPE, SosEventActivity.SCREEN_SEND_FAIL_EVENT);
            intent.putExtra(SosEventActivity.EXTRA_SOS_ERROR, throwable);
            return intent;
        }

        @JvmStatic
        public final void startSosSentEventScreen(Context context) {
            Intent intent = new Intent(context, (Class<?>) SosEventActivity.class);
            intent.putExtra(SosEventActivity.EXTRA_SCREEN_TYPE, SosEventActivity.SCREEN_SENT_EVENT);
            if (context != null) {
                context.startActivity(intent);
            }
        }

        @JvmStatic
        public final Intent createSosSentEventIntent(Context context) {
            Intent intent = new Intent(context, (Class<?>) SosEventActivity.class);
            intent.putExtra(SosEventActivity.EXTRA_SCREEN_TYPE, SosEventActivity.SCREEN_SENT_EVENT);
            return intent;
        }

        @JvmStatic
        public final void startSosReceivingEventScreen(Context context, SosEvent sosEvent) {
            Intrinsics.checkNotNullParameter(sosEvent, "sosEvent");
            Intent intent = new Intent(context, (Class<?>) SosEventActivity.class);
            intent.putExtra(SosEventActivity.EXTRA_SCREEN_TYPE, SosEventActivity.SCREEN_RECEIVING_EVENT);
            intent.putExtra(SosEventActivity.EXTRA_SOS_EVENT, sosEvent);
            if (context != null) {
                context.startActivity(intent);
            }
        }

        @JvmStatic
        public final Intent createSosReceivingEventIntent(Context context, SosEvent sosEvent) {
            Intrinsics.checkNotNullParameter(sosEvent, "sosEvent");
            Intent intent = new Intent(context, (Class<?>) SosEventActivity.class);
            intent.putExtra(SosEventActivity.EXTRA_SCREEN_TYPE, SosEventActivity.SCREEN_RECEIVING_EVENT);
            intent.putExtra(SosEventActivity.EXTRA_SOS_EVENT, sosEvent);
            return intent;
        }

        @JvmStatic
        public final Intent createSosSafeEventIntent(Context context, SosEvent sosEvent, String sosNotificationType) {
            Intrinsics.checkNotNullParameter(sosEvent, "sosEvent");
            Intent intent = new Intent(context, (Class<?>) SosEventActivity.class);
            intent.putExtra(SosEventActivity.EXTRA_SCREEN_TYPE, SosEventActivity.SCREEN_SAFE_EVENT);
            intent.putExtra(SosEventActivity.EXTRA_SOS_EVENT, sosEvent);
            intent.putExtra(SosEventActivity.EXTRA_NOTIFICATION_TYPE, sosNotificationType);
            return intent;
        }

        @JvmStatic
        public final void startSosPendingSentEventScreen(Context context, SosEvent sosEvent) {
            Intrinsics.checkNotNullParameter(sosEvent, "sosEvent");
            Intent intent = new Intent(context, (Class<?>) SosEventActivity.class);
            intent.putExtra(SosEventActivity.EXTRA_SCREEN_TYPE, SosEventActivity.SCREEN_PENDING_SENT_EVENT);
            intent.putExtra(SosEventActivity.EXTRA_SOS_EVENT, sosEvent);
            if (context != null) {
                context.startActivity(intent);
            }
        }
    }

    @Override // com.piaggio.bike.ui.sos.Hilt_SosEventActivity, com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        PiaggioAnalyticsKt.setScreen(getFirebaseAnalytics(), this, "sos_event");
        setShouldOverrideOnBackPressed(true);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        handleIntent(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void bindView() {
        super.bindView();
        AppBarLayout root = ((ActivitySosBinding) getViewBinding()).toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(8);
        handleIntent(getIntent());
    }

    @Override // com.piaggio.bike.base.BaseActivity
    public void onBackPressedActivity() {
        if (!isTaskRoot()) {
            getOnBackPressedDispatcher().onBackPressed();
            finish();
        } else {
            Intent intent = new Intent(this, (Class<?>) HomeActivity.class);
            intent.addFlags(67108864);
            startActivity(intent);
            finish();
        }
    }

    private final void handleIntent(Intent intent) {
        Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra(EXTRA_SCREEN_TYPE, 0)) : null;
        if (numValueOf != null && numValueOf.intValue() == SCREEN_SENDING_EVENT) {
            List<Fragment> fragments = getSupportFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            if (((Fragment) CollectionsKt.lastOrNull((List) fragments)) instanceof SosFallEventFragment) {
                return;
            }
            ActivityExtensionKt.replaceFragment$default(this, R.id.sos_mainContainer, SosFallEventFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, false, 252, null);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == SCREEN_SEND_FAIL_EVENT) {
            Serializable serializableExtra = intent.getSerializableExtra(EXTRA_SOS_ERROR);
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type kotlin.Throwable");
            ActivityExtensionKt.replaceFragment$default(this, R.id.sos_mainContainer, SosFallEventFragment.INSTANCE.newInstance((Throwable) serializableExtra), null, 0, 0, 0, 0, false, 252, null);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == SCREEN_RECEIVING_EVENT) {
            ActivityExtensionKt.replaceFragment$default(this, R.id.sos_mainContainer, SosReceivedEventFragment.INSTANCE.newInstance((SosEvent) intent.getParcelableExtra(EXTRA_SOS_EVENT)), null, 0, 0, 0, 0, false, 252, null);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == SCREEN_SENT_EVENT) {
            ActivityExtensionKt.replaceFragment$default(this, R.id.sos_mainContainer, SosSentEventFragment.INSTANCE.newInstance(), null, 0, 0, 0, 0, false, 252, null);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == SCREEN_PENDING_SENT_EVENT) {
            ActivityExtensionKt.replaceFragment$default(this, R.id.sos_mainContainer, SosSentEventFragment.INSTANCE.newInstance((SosEvent) intent.getParcelableExtra(EXTRA_SOS_EVENT)), null, 0, 0, 0, 0, false, 252, null);
        } else if (numValueOf != null && numValueOf.intValue() == SCREEN_SAFE_EVENT) {
            ActivityExtensionKt.replaceFragment$default(this, R.id.sos_mainContainer, SosReceivedEventFragment.INSTANCE.newInstance((SosEvent) intent.getParcelableExtra(EXTRA_SOS_EVENT), intent.getStringExtra(EXTRA_NOTIFICATION_TYPE)), null, 0, 0, 0, 0, false, 252, null);
        } else {
            finish();
        }
    }

    @Override // com.piaggio.bike.ui.sos.Hilt_SosEventActivity, com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        setShouldOverrideOnBackPressed(false);
    }
}
