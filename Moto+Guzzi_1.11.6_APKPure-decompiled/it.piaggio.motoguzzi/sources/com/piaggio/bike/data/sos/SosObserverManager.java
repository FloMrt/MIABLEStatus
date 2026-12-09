package com.piaggio.bike.data.sos;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.events.VehicleManagerEvent;
import com.piaggio.bike.data.featureflag.SosFeatureFlag;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.ui.sos.SosEventActivity;
import com.piaggio.bike.utils.ShakeDetector;
import com.piaggio.bike.utils.extension.FlowExtensionKt;
import dagger.Lazy;
import dagger.hilt.android.qualifiers.ApplicationContext;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import timber.log.Timber;

/* JADX INFO: compiled from: SosObserverManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B=\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0016\u001a\u00020\u0011J\u0006\u0010\u0017\u001a\u00020\u0011J\b\u0010\u0018\u001a\u00020\u0011H\u0002J\u0015\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0011H\u0002¢\u0006\u0002\u0010\u001bJ\u0006\u0010\u001c\u001a\u00020\u0011J\u000e\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020\u0011H\u0002J\u0010\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020#H\u0007J\b\u0010$\u001a\u00020\u0011H\u0007J\b\u0010%\u001a\u00020\u0011H\u0007J\b\u0010&\u001a\u00020\u0011H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006'"}, d2 = {"Lcom/piaggio/bike/data/sos/SosObserverManager;", "Landroidx/lifecycle/LifecycleObserver;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "sosManager", "Ldagger/Lazy;", "Lcom/piaggio/bike/data/sos/SosManager;", "sosSoundAlertManager", "Lcom/piaggio/bike/data/sos/SosSoundAlertManager;", "sosNotificationManager", "Lcom/piaggio/bike/data/sos/SosNotificationManager;", "<init>", "(Landroid/content/Context;Ldagger/Lazy;Ldagger/Lazy;Ldagger/Lazy;)V", "shakeDetector", "Lcom/piaggio/bike/utils/ShakeDetector;", "triggerSosChannel", "Lkotlinx/coroutines/channels/Channel;", "", "value", "", "isAppForegrounded", "()Z", "initialize", "destroy", "observeSosEvents", "triggerSos", "unit", "(Lkotlin/Unit;)V", "clearSosSendingEventNotification", "ignoreSosReceivingEvent", "senderEmail", "", "initShakeDetector", "onVehicleFall", NotificationCompat.CATEGORY_EVENT, "Lcom/piaggio/bike/data/events/VehicleManagerEvent$OnVehicleFall;", "onAppForegrounded", "onAppBackgrounded", "onAppResumed", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosObserverManager implements LifecycleObserver {
    private final Context context;
    private boolean isAppForegrounded;
    private ShakeDetector shakeDetector;
    private final Lazy<SosManager> sosManager;
    private final Lazy<SosNotificationManager> sosNotificationManager;
    private final Lazy<SosSoundAlertManager> sosSoundAlertManager;
    private Channel<Unit> triggerSosChannel;

    @Inject
    public SosObserverManager(@ApplicationContext Context context, Lazy<SosManager> sosManager, Lazy<SosSoundAlertManager> sosSoundAlertManager, Lazy<SosNotificationManager> sosNotificationManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sosManager, "sosManager");
        Intrinsics.checkNotNullParameter(sosSoundAlertManager, "sosSoundAlertManager");
        Intrinsics.checkNotNullParameter(sosNotificationManager, "sosNotificationManager");
        this.context = context;
        this.sosManager = sosManager;
        this.sosSoundAlertManager = sosSoundAlertManager;
        this.sosNotificationManager = sosNotificationManager;
        this.triggerSosChannel = ChannelKt.Channel$default(1, BufferOverflow.DROP_OLDEST, null, 4, null);
    }

    /* JADX INFO: renamed from: isAppForegrounded, reason: from getter */
    public final boolean getIsAppForegrounded() {
        return this.isAppForegrounded;
    }

    public final void initialize() {
        EventBus.getDefault().register(this);
        observeSosEvents();
        ProcessLifecycleOwner.INSTANCE.get().getLifecycle().addObserver(this);
    }

    public final void destroy() {
        EventBus.getDefault().unregister(this);
    }

    private final void observeSosEvents() {
        FlowKt.launchIn(FlowKt.onEach(FlowKt.debounce(FlowKt.receiveAsFlow(this.triggerSosChannel), 3000L), new C04421(this)), CoroutineScopeKt.MainScope());
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosObserverManager$observeSosEvents$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosObserverManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C04421 extends AdaptedFunctionReference implements Function2<Unit, Continuation<? super Unit>, Object>, SuspendFunction {
        C04421(Object obj) {
            super(2, obj, SosObserverManager.class, "triggerSos", "triggerSos(Lkotlin/Unit;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
            return SosObserverManager.observeSosEvents$triggerSos((SosObserverManager) this.receiver, unit, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object observeSosEvents$triggerSos(SosObserverManager sosObserverManager, Unit unit, Continuation continuation) {
        sosObserverManager.triggerSos(unit);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosObserverManager$triggerSos$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SosObserverManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.sos.SosObserverManager$triggerSos$1", f = "SosObserverManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C04431(Continuation<? super C04431> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SosObserverManager.this.new C04431(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C04431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Timber.INSTANCE.d("Trigger sos event in foreground: " + SosObserverManager.this.getIsAppForegrounded(), new Object[0]);
            ((SosSoundAlertManager) SosObserverManager.this.sosSoundAlertManager.get()).observeSosSendingEvent();
            ((SosManager) SosObserverManager.this.sosManager.get()).startTimerSendingEvent();
            ((SosManager) SosObserverManager.this.sosManager.get()).getConnectionsInternal();
            if (SosObserverManager.this.getIsAppForegrounded()) {
                SosEventActivity.INSTANCE.startSosSendingEventScreen(SosObserverManager.this.context);
            } else {
                ((SosNotificationManager) SosObserverManager.this.sosNotificationManager.get()).observeSosSendingEvent();
            }
            return Unit.INSTANCE;
        }
    }

    private final void triggerSos(Unit unit) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new C04431(null), 3, null);
    }

    public final void clearSosSendingEventNotification() {
        this.sosNotificationManager.get().clearSosSendingEventNotification();
    }

    public final void ignoreSosReceivingEvent(String senderEmail) {
        Intrinsics.checkNotNullParameter(senderEmail, "senderEmail");
        FlowKt.launchIn(FlowKt.flowOn(this.sosManager.get().ignoreReceivingEvent(senderEmail), Dispatchers.getIO()), CoroutineScopeKt.MainScope());
    }

    private final void initShakeDetector() {
        ShakeDetector shakeDetector = new ShakeDetector(this.context);
        this.shakeDetector = shakeDetector;
        shakeDetector.setOnShakeListener(new ShakeDetector.OnShakeListener() { // from class: com.piaggio.bike.data.sos.SosObserverManager.initShakeDetector.1
            @Override // com.piaggio.bike.utils.ShakeDetector.OnShakeListener
            public void onShake(int count) {
                if (SosFeatureFlag.INSTANCE.getInstance().isEnabled()) {
                    FlowExtensionKt.safeOffer(SosObserverManager.this.triggerSosChannel, Unit.INSTANCE);
                }
            }
        });
        ShakeDetector shakeDetector2 = this.shakeDetector;
        if (shakeDetector2 != null) {
            shakeDetector2.startListen();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVehicleFall(VehicleManagerEvent.OnVehicleFall event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Timber.Companion forest = Timber.INSTANCE;
        VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
        forest.d("[TILT] fall detection " + (associatedVehicleModel != null ? associatedVehicleModel.getFallDetection() : null), new Object[0]);
        VehicleModel associatedVehicleModel2 = DataManager.INSTANCE.getAssociatedVehicleModel();
        if (associatedVehicleModel2 != null ? Intrinsics.areEqual((Object) associatedVehicleModel2.getFallDetection(), (Object) true) : false) {
            triggerSos(Unit.INSTANCE);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onAppForegrounded() {
        this.isAppForegrounded = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onAppBackgrounded() {
        this.isAppForegrounded = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onAppResumed() {
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }
}
