package com.piaggio.bike.data.sos;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.RingtoneManager;
import androidx.core.app.NotificationCompat;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.ServerProtocol;
import com.piaggio.bike.PiaggioApplication;
import com.piaggio.bike.R;
import com.piaggio.bike.data.notification.AppNotificationManager;
import com.piaggio.bike.data.sos.exception.ReportFallException;
import com.piaggio.bike.data.sos.model.SosSendingEventState;
import com.piaggio.bike.data.worker.SOSFallReportWorker;
import com.piaggio.bike.ui.sos.SosEventActivity;
import com.piaggio.bike.ui.sos.exception.EmptyContactsException;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: SosNotificationManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J4\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000f2\b\b\u0002\u0010!\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/piaggio/bike/data/sos/SosNotificationManagerImpl;", "Lcom/piaggio/bike/data/sos/SosNotificationManager;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "sosManager", "Lcom/piaggio/bike/data/sos/SosManager;", "<init>", "(Landroid/content/Context;Lcom/piaggio/bike/data/sos/SosManager;)V", "notificationManager", "Landroid/app/NotificationManager;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "observeSosSendingEventJob", "Lkotlinx/coroutines/Job;", "sosSendingNotificationId", "", "observeSosSendingEvent", "", "clearSosSendingEventNotification", "showSosSendingEventNotification", "isSentEvent", "", "showSosSendFailedEventNotification", "throwable", "", "createNotification", "Landroid/app/Notification;", "title", "", "content", SDKConstants.PARAM_INTENT, "Landroid/content/Intent;", "requestCodePendingIntent", "flagPendingIntent", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosNotificationManagerImpl implements SosNotificationManager {
    private static final int PENDING_INTENT_REQUEST_CODE_SENDING_EVENT = 2601;
    private final Context context;
    private final NotificationManager notificationManager;
    private Job observeSosSendingEventJob;
    private CoroutineScope scope;
    private final SosManager sosManager;
    private int sosSendingNotificationId;

    @Inject
    public SosNotificationManagerImpl(@ApplicationContext Context context, SosManager sosManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sosManager, "sosManager");
        this.context = context;
        this.sosManager = sosManager;
        this.notificationManager = ContextExtensionKt.getNotificationManager(context);
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
    }

    @Override // com.piaggio.bike.data.sos.SosNotificationManager
    public void observeSosSendingEvent() {
        if (this.observeSosSendingEventJob != null) {
            return;
        }
        this.observeSosSendingEventJob = FlowKt.launchIn(FlowKt.onEach(this.sosManager.getSosSendingEventObserver(), new AnonymousClass1(null)), this.scope);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.data.sos.SosNotificationManagerImpl$observeSosSendingEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosNotificationManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", ServerProtocol.DIALOG_PARAM_STATE, "Lcom/piaggio/bike/data/sos/model/SosSendingEventState;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.sos.SosNotificationManagerImpl$observeSosSendingEvent$1", f = "SosNotificationManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<SosSendingEventState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = SosNotificationManagerImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SosSendingEventState sosSendingEventState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(sosSendingEventState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SosSendingEventState sosSendingEventState = (SosSendingEventState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (sosSendingEventState instanceof SosSendingEventState.Countdown) {
                if (((SosSendingEventState.Countdown) sosSendingEventState).getRemainingSeconds() == 29) {
                    SosNotificationManagerImpl.this.showSosSendingEventNotification(false);
                }
            } else if (sosSendingEventState instanceof SosSendingEventState.Cancelled) {
                SosNotificationManagerImpl.this.clearSosSendingEventNotification();
                Job job = SosNotificationManagerImpl.this.observeSosSendingEventJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                SosNotificationManagerImpl.this.observeSosSendingEventJob = null;
            } else if (sosSendingEventState instanceof SosSendingEventState.Sent) {
                SosNotificationManagerImpl.this.showSosSendingEventNotification(true);
                Job job2 = SosNotificationManagerImpl.this.observeSosSendingEventJob;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
                SosNotificationManagerImpl.this.observeSosSendingEventJob = null;
            } else if (sosSendingEventState instanceof SosSendingEventState.Error) {
                SosNotificationManagerImpl.this.clearSosSendingEventNotification();
                SosSendingEventState.Error error = (SosSendingEventState.Error) sosSendingEventState;
                if (error.getError() instanceof ReportFallException) {
                    WorkManager.getInstance(PiaggioApplication.INSTANCE.getInstance()).enqueueUniqueWork(SOSFallReportWorker.WORKER_NAME, ExistingWorkPolicy.REPLACE, new OneTimeWorkRequest.Builder(SOSFallReportWorker.class).setInitialDelay(30000L, TimeUnit.MILLISECONDS).setBackoffCriteria(BackoffPolicy.LINEAR, WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()).build());
                } else if (error.getError() instanceof EmptyContactsException) {
                    SosNotificationManagerImpl.this.showSosSendFailedEventNotification(error.getError());
                }
                Job job3 = SosNotificationManagerImpl.this.observeSosSendingEventJob;
                if (job3 != null) {
                    Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
                }
                SosNotificationManagerImpl.this.observeSosSendingEventJob = null;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.piaggio.bike.data.sos.SosNotificationManager
    public void clearSosSendingEventNotification() {
        int i = this.sosSendingNotificationId;
        if (i == 0) {
            return;
        }
        this.notificationManager.cancel(i);
        this.sosSendingNotificationId = 0;
    }

    @Override // com.piaggio.bike.data.sos.SosNotificationManager
    public void showSosSendingEventNotification(boolean isSentEvent) {
        String string;
        String string2;
        Intent intentCreateSosSendingEventIntent;
        if (!isSentEvent) {
            this.sosSendingNotificationId = (int) System.currentTimeMillis();
        }
        if (isSentEvent) {
            string = this.context.getString(R.string.sos_sent_event_notification_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            string2 = this.context.getString(R.string.sos_sent_event_notification_content);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            intentCreateSosSendingEventIntent = SosEventActivity.INSTANCE.createSosSentEventIntent(this.context);
        } else {
            string = this.context.getString(R.string.sos_sending_event_notification_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            string2 = this.context.getString(R.string.sos_sending_event_notification_content);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            intentCreateSosSendingEventIntent = SosEventActivity.INSTANCE.createSosSendingEventIntent(this.context);
        }
        this.notificationManager.notify(this.sosSendingNotificationId, createNotification(string, string2, intentCreateSosSendingEventIntent, PENDING_INTENT_REQUEST_CODE_SENDING_EVENT, 201326592));
    }

    @Override // com.piaggio.bike.data.sos.SosNotificationManager
    public void showSosSendFailedEventNotification(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        String string = this.context.getString(R.string.sos_sent_event_notification_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.context.getString(R.string.sos_send_alert_fail_content);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.notificationManager.notify(this.sosSendingNotificationId, createNotification(string, string2, SosEventActivity.INSTANCE.createSosSendFailEventIntent(this.context, throwable), PENDING_INTENT_REQUEST_CODE_SENDING_EVENT, 201326592));
    }

    static /* synthetic */ Notification createNotification$default(SosNotificationManagerImpl sosNotificationManagerImpl, String str, String str2, Intent intent, int i, int i2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            i2 = 67108864;
        }
        return sosNotificationManagerImpl.createNotification(str, str2, intent, i, i2);
    }

    private final Notification createNotification(String title, String content, Intent intent, int requestCodePendingIntent, int flagPendingIntent) {
        intent.setFlags(268468224);
        String str = content;
        return new NotificationCompat.Builder(this.context, AppNotificationManager.CHANNEL_ID_SOS).setSmallIcon(R.drawable.ic_stat_notify).setContentTitle(title).setContentText(str).setStyle(new NotificationCompat.BigTextStyle().bigText(str)).setContentIntent(PendingIntent.getActivity(this.context, requestCodePendingIntent, intent, flagPendingIntent)).setSound(RingtoneManager.getDefaultUri(2)).setAutoCancel(true).setPriority(2).setVisibility(1).setVibrate(new long[0]).setCategory(NotificationCompat.CATEGORY_EVENT).build();
    }
}
