package com.piaggio.bike.ui.splash;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.splashscreen.SplashScreen;
import androidx.core.splashscreen.SplashScreenViewProvider;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.gigya.android.sdk.network.GigyaError;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.authentication.AuthenticationManager;
import com.piaggio.bike.data.authentication.GigyaManager;
import com.piaggio.bike.data.hds.HDSManager;
import com.piaggio.bike.data.notification.AppNotificationManager;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.data.remote.entity.exception.HDSException;
import com.piaggio.bike.data.sos.model.SosNotification;
import com.piaggio.bike.ui.home.HomeActivity;
import com.piaggio.bike.ui.sos.SosContactActivity;
import com.piaggio.bike.ui.tutorial.TutorialActivity;
import com.piaggio.bike.utils.extension.FlowExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import timber.log.Timber;

/* JADX INFO: compiled from: SplashActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\rH\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/piaggio/bike/ui/splash/SplashActivity;", "Landroidx/fragment/app/FragmentActivity;", "<init>", "()V", "splashScreen", "Landroidx/core/splashscreen/SplashScreen;", "hdsManager", "Lcom/piaggio/bike/data/hds/HDSManager;", "getHdsManager", "()Lcom/piaggio/bike/data/hds/HDSManager;", "setHdsManager", "(Lcom/piaggio/bike/data/hds/HDSManager;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "trackNotifications", SDKConstants.PARAM_INTENT, "Landroid/content/Intent;", "createNotificationViewedInteraction", "checkDuplicateAppInstance", "", "authenticateAccount", "findUserSession", "Lkotlinx/coroutines/flow/Flow;", "routeToNextActivity", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class SplashActivity extends Hilt_SplashActivity {

    @Inject
    public HDSManager hdsManager;
    private SplashScreen splashScreen;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$0() {
        return true;
    }

    public final HDSManager getHdsManager() {
        HDSManager hDSManager = this.hdsManager;
        if (hDSManager != null) {
            return hDSManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hdsManager");
        return null;
    }

    public final void setHdsManager(HDSManager hDSManager) {
        Intrinsics.checkNotNullParameter(hDSManager, "<set-?>");
        this.hdsManager = hDSManager;
    }

    @Override // com.piaggio.bike.ui.splash.Hilt_SplashActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        this.splashScreen = SplashScreen.INSTANCE.installSplashScreen(this);
        super.onCreate(savedInstanceState);
        SplashScreen splashScreen = this.splashScreen;
        if (splashScreen == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splashScreen");
            splashScreen = null;
        }
        splashScreen.setKeepOnScreenCondition(new SplashScreen.KeepOnScreenCondition() { // from class: com.piaggio.bike.ui.splash.SplashActivity$$ExternalSyntheticLambda1
            @Override // androidx.core.splashscreen.SplashScreen.KeepOnScreenCondition
            public final boolean shouldKeepOnScreen() {
                return SplashActivity.onCreate$lambda$0();
            }
        });
        PersistentPreferences.INSTANCE.setPostponeShowingLicenseWarningDialog(false);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (checkDuplicateAppInstance(intent)) {
            Timber.INSTANCE.w("Avoid to duplicate app instance: calling finish()...", new Object[0]);
            finish();
            return;
        }
        Intent intent2 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
        trackNotifications(intent2);
        Intent intent3 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent3, "getIntent(...)");
        authenticateAccount(intent3);
    }

    private final void trackNotifications(Intent intent) {
        String str;
        boolean booleanExtra = intent.getBooleanExtra(AppNotificationManager.EXTRA_FROM_NOTIFICATION_SERVICE, false);
        String stringExtra = intent.getStringExtra(AppNotificationManager.EXTRA_TRACKING_URL);
        Timber.INSTANCE.d("Intent extra fromNotification: " + booleanExtra, new Object[0]);
        Timber.INSTANCE.d("Intent extra trackingUrl: " + stringExtra, new Object[0]);
        if (!booleanExtra || (str = stringExtra) == null || str.length() == 0) {
            return;
        }
        createNotificationViewedInteraction();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.splash.SplashActivity$createNotificationViewedInteraction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SplashActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.splash.SplashActivity$createNotificationViewedInteraction$1", f = "SplashActivity.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, nl = {107}, s = {}, v = 2)
    static final class C05321 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05321(Continuation<? super C05321> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SplashActivity.this.new C05321(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05321) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.m2928catch(SplashActivity.this.getHdsManager().createNotificationViewedInteraction(), new C00851(null)).collect(new FlowCollector() { // from class: com.piaggio.bike.ui.splash.SplashActivity.createNotificationViewedInteraction.1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        if (z) {
                            Timber.INSTANCE.d("API40 create NotificationViewedInteraction success", new Object[0]);
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.piaggio.bike.ui.splash.SplashActivity$createNotificationViewedInteraction$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SplashActivity.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "throwable", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.piaggio.bike.ui.splash.SplashActivity$createNotificationViewedInteraction$1$1", f = "SplashActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C00851 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;

            C00851(Continuation<? super C00851> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super Boolean> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                C00851 c00851 = new C00851(continuation);
                c00851.L$0 = th;
                return c00851.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (th instanceof HDSException) {
                    Timber.INSTANCE.e("API40 create NotificationViewedInteraction failed with " + ((HDSException) th).getCode() + " : " + th.getMessage(), new Object[0]);
                } else {
                    Timber.INSTANCE.e("API40 create NotificationViewedInteraction with error: " + th.getMessage(), new Object[0]);
                }
                return Unit.INSTANCE;
            }
        }
    }

    private final void createNotificationViewedInteraction() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new C05321(null), 3, null);
    }

    private final boolean checkDuplicateAppInstance(Intent intent) {
        String action;
        boolean booleanExtra = intent.getBooleanExtra(AppNotificationManager.EXTRA_FROM_NOTIFICATION_SERVICE, false);
        Timber.INSTANCE.d("isTaskRoot: " + isTaskRoot(), new Object[0]);
        Timber.INSTANCE.d("Intent action: " + intent.getAction(), new Object[0]);
        Timber.INSTANCE.d("Intent extra fromNotification: " + booleanExtra, new Object[0]);
        return !isTaskRoot() && ((intent.hasCategory("android.intent.category.LAUNCHER") && (action = intent.getAction()) != null && action.equals("android.intent.action.MAIN")) || booleanExtra || Intrinsics.areEqual(intent.getAction(), "OPEN_NOTIFICATION"));
    }

    private final void authenticateAccount(Intent intent) {
        Timber.INSTANCE.d("[SS] authenticteAccount", new Object[0]);
        FlowKt.launchIn(FlowKt.m2928catch(FlowKt.onEach(findUserSession(), new AnonymousClass1(intent, null)), new AnonymousClass2(intent, null)), LifecycleOwnerKt.getLifecycleScope(this));
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.splash.SplashActivity$authenticateAccount$1, reason: invalid class name */
    /* JADX INFO: compiled from: SplashActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.splash.SplashActivity$authenticateAccount$1", f = "SplashActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        final /* synthetic */ Intent $intent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Intent intent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$intent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SplashActivity.this.new AnonymousClass1(this.$intent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SplashActivity.this.routeToNextActivity(this.$intent);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.splash.SplashActivity$authenticateAccount$2, reason: invalid class name */
    /* JADX INFO: compiled from: SplashActivity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "throwable", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.splash.SplashActivity$authenticateAccount$2", f = "SplashActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ Intent $intent;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Intent intent, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$intent = intent;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super Boolean> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = SplashActivity.this.new AnonymousClass2(this.$intent, continuation);
            anonymousClass2.L$0 = th;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Timber.INSTANCE.e(th);
            SplashActivity.this.routeToNextActivity(this.$intent);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.splash.SplashActivity$findUserSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SplashActivity.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.ui.splash.SplashActivity$findUserSession$1", f = "SplashActivity.kt", i = {0, 1}, l = {145, 179}, m = "invokeSuspend", n = {"$this$callbackFlow", "$this$callbackFlow"}, nl = {146, 182}, s = {"L$0", "L$0"}, v = 2)
    static final class C05331 extends SuspendLambda implements Function2<ProducerScope<? super Boolean>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C05331(Continuation<? super C05331> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C05331 c05331 = SplashActivity.this.new C05331(continuation);
            c05331.L$0 = obj;
            return c05331;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Boolean> producerScope, Continuation<? super Unit> continuation) {
            return ((C05331) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(r7.this$0.getResources().getInteger(com.piaggio.bike.R.integer.splash_duration_ms), r7) == r1) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x007d, code lost:
        
            if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, new com.piaggio.bike.ui.splash.SplashActivity$findUserSession$1$$ExternalSyntheticLambda0(), r7) == r1) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (DataManager.INSTANCE.isChineseUser()) {
                    ProducerScope producerScope2 = producerScope;
                    FlowExtensionKt.safeOffer(producerScope2, Boxing.boxBoolean(true));
                    Boxing.boxBoolean(SendChannel.DefaultImpls.close$default(producerScope2, null, 1, null));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                    this.label = 2;
                } else {
                    this.L$0 = producerScope;
                    this.label = 1;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            AuthenticationManager authenticationManager = AuthenticationManager.INSTANCE;
            final SplashActivity splashActivity = SplashActivity.this;
            authenticationManager.checkUserSession(new GigyaManager.OnUserAccountInfoResult() { // from class: com.piaggio.bike.ui.splash.SplashActivity.findUserSession.1.1
                @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
                public void onSuccess(GigyaManager.PiaggioGigyaAccount response) {
                    Long lastLoginTimestamp;
                    Timber.INSTANCE.d("[SS] User session found " + (response != null ? response.getUID() : null) + " - " + (response != null ? response.getEmails() : null), new Object[0]);
                    Timber.INSTANCE.d("[SS] Last login timestamp " + (response != null ? response.getLastLoginTimestamp() : null), new Object[0]);
                    Timber.INSTANCE.d("[SS] Current timestamp " + System.currentTimeMillis(), new Object[0]);
                    Long lValueOf = (response == null || (lastLoginTimestamp = response.getLastLoginTimestamp()) == null) ? null : Long.valueOf(System.currentTimeMillis() - lastLoginTimestamp.longValue());
                    if (lValueOf != null) {
                        if (lValueOf.longValue() >= 47335428000L) {
                            AuthenticationManager authenticationManager2 = AuthenticationManager.INSTANCE;
                            Context applicationContext = splashActivity.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            authenticationManager2.logout(applicationContext);
                            FlowExtensionKt.safeOffer(producerScope, false);
                            SendChannel.DefaultImpls.close$default(producerScope, null, 1, null);
                            return;
                        }
                        FlowExtensionKt.safeOffer(producerScope, true);
                        SendChannel.DefaultImpls.close$default(producerScope, null, 1, null);
                    }
                }

                @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
                public void onError(GigyaError response) {
                    Timber.INSTANCE.d("Error when finding user session with error " + (response != null ? response.getLocalizedMessage() : null), new Object[0]);
                    FlowExtensionKt.safeOffer(producerScope, false);
                    SendChannel.DefaultImpls.close$default(producerScope, null, 1, null);
                }

                @Override // com.piaggio.bike.data.authentication.GigyaManager.OnUserAccountInfoResult
                public void onNoValidSessionFound() {
                    Timber.INSTANCE.d("No user session found", new Object[0]);
                    FlowExtensionKt.safeOffer(producerScope, false);
                    SendChannel.DefaultImpls.close$default(producerScope, null, 1, null);
                }
            });
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.label = 2;
        }
    }

    private final Flow<Boolean> findUserSession() {
        return FlowKt.callbackFlow(new C05331(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void routeToNextActivity(Intent intent) {
        Timber.INSTANCE.d("routeToNextActivity", new Object[0]);
        SosNotification sosNotification = (SosNotification) intent.getParcelableExtra(AppNotificationManager.EXTRA_SOS_NOTIFICATION);
        if (DataManager.INSTANCE.getCountry() == null) {
            TutorialActivity.INSTANCE.start(this);
        } else if (sosNotification == null || !sosNotification.isFallEvent()) {
            if (sosNotification != null && sosNotification.isAddContact()) {
                SosContactActivity.INSTANCE.start(this);
            } else {
                HomeActivity.INSTANCE.start(this);
            }
        }
        SplashScreen splashScreen = this.splashScreen;
        if (splashScreen == null) {
            Intrinsics.throwUninitializedPropertyAccessException("splashScreen");
            splashScreen = null;
        }
        splashScreen.setOnExitAnimationListener(new SplashScreen.OnExitAnimationListener() { // from class: com.piaggio.bike.ui.splash.SplashActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.splashscreen.SplashScreen.OnExitAnimationListener
            public final void onSplashScreenExit(SplashScreenViewProvider splashScreenViewProvider) {
                SplashActivity.routeToNextActivity$lambda$0(splashScreenViewProvider);
            }
        });
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void routeToNextActivity$lambda$0(SplashScreenViewProvider it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        it2.remove();
    }
}
