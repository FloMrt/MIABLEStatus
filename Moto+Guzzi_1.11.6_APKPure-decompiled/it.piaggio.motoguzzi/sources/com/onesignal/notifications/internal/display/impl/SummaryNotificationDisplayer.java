package com.onesignal.notifications.internal.display.impl;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.onesignal.common.JSONObjectExtensionsKt;
import com.onesignal.core.internal.application.IApplicationService;
import com.onesignal.notifications.BuildConfig;
import com.onesignal.notifications.internal.common.NotificationConstants;
import com.onesignal.notifications.internal.common.NotificationGenerationJob;
import com.onesignal.notifications.internal.common.NotificationHelper;
import com.onesignal.notifications.internal.data.INotificationRepository;
import com.onesignal.notifications.internal.display.INotificationDisplayBuilder;
import com.onesignal.notifications.internal.display.ISummaryNotificationDisplayer;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.olingo.odata2.core.ep.util.FormatXml;
import org.json.JSONObject;

/* JADX INFO: compiled from: SummaryNotificationDisplayer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ(\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J2\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0010H\u0016J1\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0010H\u0097@ø\u0001\u0000¢\u0006\u0002\u0010\"J\u001a\u0010#\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J+\u0010%\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010\u0019\u001a\u0004\u0018\u00010&2\u0006\u0010!\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010'J\u0019\u0010(\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, d2 = {"Lcom/onesignal/notifications/internal/display/impl/SummaryNotificationDisplayer;", "Lcom/onesignal/notifications/internal/display/ISummaryNotificationDisplayer;", "_applicationService", "Lcom/onesignal/core/internal/application/IApplicationService;", "_dataController", "Lcom/onesignal/notifications/internal/data/INotificationRepository;", "_notificationDisplayBuilder", "Lcom/onesignal/notifications/internal/display/INotificationDisplayBuilder;", "(Lcom/onesignal/core/internal/application/IApplicationService;Lcom/onesignal/notifications/internal/data/INotificationRepository;Lcom/onesignal/notifications/internal/display/INotificationDisplayBuilder;)V", "currentContext", "Landroid/content/Context;", "getCurrentContext", "()Landroid/content/Context;", "createBaseSummaryIntent", "Landroid/content/Intent;", "summaryNotificationId", "", "intentGenerator", "Lcom/onesignal/notifications/internal/display/impl/IntentGeneratorForAttachingToNotifications;", "fcmJson", "Lorg/json/JSONObject;", "group", "", "createGenericPendingIntentsForGroup", "", "notifBuilder", "Landroidx/core/app/NotificationCompat$Builder;", "gcmBundle", "notificationId", "createGrouplessSummaryNotification", "notificationJob", "Lcom/onesignal/notifications/internal/common/NotificationGenerationJob;", "grouplessNotifCount", "groupAlertBehavior", "(Lcom/onesignal/notifications/internal/common/NotificationGenerationJob;Lcom/onesignal/notifications/internal/display/impl/IntentGeneratorForAttachingToNotifications;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createSingleNotificationBeforeSummaryBuilder", "Landroid/app/Notification;", "createSummaryNotification", "Lcom/onesignal/notifications/internal/display/impl/NotificationDisplayBuilder$OneSignalNotificationBuilder;", "(Lcom/onesignal/notifications/internal/common/NotificationGenerationJob;Lcom/onesignal/notifications/internal/display/impl/NotificationDisplayBuilder$OneSignalNotificationBuilder;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSummaryNotification", "(Lcom/onesignal/notifications/internal/common/NotificationGenerationJob;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SummaryNotificationDisplayer implements ISummaryNotificationDisplayer {
    private final IApplicationService _applicationService;
    private final INotificationRepository _dataController;
    private final INotificationDisplayBuilder _notificationDisplayBuilder;

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.display.impl.SummaryNotificationDisplayer$createGrouplessSummaryNotification$1, reason: invalid class name */
    /* JADX INFO: compiled from: SummaryNotificationDisplayer.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.internal.display.impl.SummaryNotificationDisplayer", f = "SummaryNotificationDisplayer.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {267}, m = "createGrouplessSummaryNotification", n = {"this", "notificationJob", "intentGenerator", "fcmJson", "random", "group", "summaryMessage", "grouplessNotifCount", "groupAlertBehavior", "summaryNotificationId"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SummaryNotificationDisplayer.this.createGrouplessSummaryNotification(null, null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.display.impl.SummaryNotificationDisplayer$createSummaryNotification$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SummaryNotificationDisplayer.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.internal.display.impl.SummaryNotificationDisplayer", f = "SummaryNotificationDisplayer.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {111, 116, 119}, m = "createSummaryNotification", n = {"this", "notificationJob", "notifBuilder", "fcmJson", "intentGenerator", "group", "random", "summaryDeleteIntent", "groupAlertBehavior", "updateSummary", "this", "notificationJob", "notifBuilder", "fcmJson", "intentGenerator", "group", "random", "summaryDeleteIntent", "summaryNotificationId", "groupAlertBehavior", "updateSummary", "this", "notificationJob", "notifBuilder", "fcmJson", "intentGenerator", "group", "random", "summaryDeleteIntent", "summaryNotificationId", "groupAlertBehavior", "updateSummary"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "Z$0"})
    static final class C02971 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C02971(Continuation<? super C02971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SummaryNotificationDisplayer.this.createSummaryNotification(null, null, 0, this);
        }
    }

    public SummaryNotificationDisplayer(IApplicationService _applicationService, INotificationRepository _dataController, INotificationDisplayBuilder _notificationDisplayBuilder) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_dataController, "_dataController");
        Intrinsics.checkNotNullParameter(_notificationDisplayBuilder, "_notificationDisplayBuilder");
        this._applicationService = _applicationService;
        this._dataController = _dataController;
        this._notificationDisplayBuilder = _notificationDisplayBuilder;
    }

    private final Context getCurrentContext() {
        return this._applicationService.getAppContext();
    }

    @Override // com.onesignal.notifications.internal.display.ISummaryNotificationDisplayer
    public void createGenericPendingIntentsForGroup(NotificationCompat.Builder notifBuilder, IntentGeneratorForAttachingToNotifications intentGenerator, JSONObject gcmBundle, String group, int notificationId) {
        Intrinsics.checkNotNullParameter(intentGenerator, "intentGenerator");
        Intrinsics.checkNotNullParameter(gcmBundle, "gcmBundle");
        Intrinsics.checkNotNullParameter(group, "group");
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt();
        Intent intentPutExtra = intentGenerator.getNewBaseIntent(notificationId).putExtra(NotificationConstants.BUNDLE_KEY_ONESIGNAL_DATA, gcmBundle.toString()).putExtra("grp", group);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "intentGenerator.getNewBa…)).putExtra(\"grp\", group)");
        PendingIntent newActionPendingIntent = intentGenerator.getNewActionPendingIntent(iNextInt, intentPutExtra);
        Intrinsics.checkNotNull(notifBuilder);
        notifBuilder.setContentIntent(newActionPendingIntent);
        INotificationDisplayBuilder iNotificationDisplayBuilder = this._notificationDisplayBuilder;
        int iNextInt2 = secureRandom.nextInt();
        Intent intentPutExtra2 = this._notificationDisplayBuilder.getNewBaseDismissIntent(notificationId).putExtra("grp", group);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra2, "_notificationDisplayBuil…d).putExtra(\"grp\", group)");
        notifBuilder.setDeleteIntent(iNotificationDisplayBuilder.getNewDismissActionPendingIntent(iNextInt2, intentPutExtra2));
        notifBuilder.setGroup(group);
        try {
            notifBuilder.setGroupAlertBehavior(this._notificationDisplayBuilder.getGroupAlertBehavior());
        } catch (Throwable unused) {
        }
    }

    @Override // com.onesignal.notifications.internal.display.ISummaryNotificationDisplayer
    public Notification createSingleNotificationBeforeSummaryBuilder(NotificationGenerationJob notificationJob, NotificationCompat.Builder notifBuilder) {
        Intrinsics.checkNotNullParameter(notificationJob, "notificationJob");
        Intrinsics.checkNotNull(notifBuilder);
        Notification notificationBuild = notifBuilder.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "notifBuilder!!.build()");
        return notificationBuild;
    }

    @Override // com.onesignal.notifications.internal.display.ISummaryNotificationDisplayer
    public Object updateSummaryNotification(NotificationGenerationJob notificationGenerationJob, Continuation<? super Unit> continuation) {
        Object objCreateSummaryNotification = createSummaryNotification(notificationGenerationJob, null, this._notificationDisplayBuilder.getGroupAlertBehavior(), continuation);
        return objCreateSummaryNotification == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCreateSummaryNotification : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0268 A[EDGE_INSN: B:115:0x0268->B:55:0x0268 BREAK  A[LOOP:0: B:35:0x01df->B:54:0x025e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x025e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:39:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:41:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x0202  */
    /* JADX WARN: Code duplicated, block: B:46:0x020b  */
    /* JADX WARN: Code duplicated, block: B:49:0x023e  */
    /* JADX WARN: Code duplicated, block: B:50:0x024f  */
    /* JADX WARN: Code duplicated, block: B:53:0x025a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0289  */
    /* JADX WARN: Code duplicated, block: B:59:0x0294 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x020b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x02cd, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.onesignal.notifications.internal.display.ISummaryNotificationDisplayer
    public Object createSummaryNotification(NotificationGenerationJob notificationGenerationJob, NotificationDisplayBuilder.OneSignalNotificationBuilder oneSignalNotificationBuilder, int i, Continuation<? super Unit> continuation) {
        C02971 c02971;
        IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications;
        String group;
        PendingIntent newDismissActionPendingIntent;
        NotificationGenerationJob notificationGenerationJob2;
        NotificationDisplayBuilder.OneSignalNotificationBuilder oneSignalNotificationBuilder2;
        JSONObject jSONObject;
        int i2;
        SummaryNotificationDisplayer summaryNotificationDisplayer;
        boolean z;
        SecureRandom secureRandom;
        Integer num;
        SecureRandom secureRandom2;
        NotificationGenerationJob notificationGenerationJob3;
        IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications2;
        JSONObject jSONObject2;
        PendingIntent pendingIntent;
        String group2;
        IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications3;
        NotificationDisplayBuilder.OneSignalNotificationBuilder oneSignalNotificationBuilder3;
        boolean z2;
        Integer num2;
        String str;
        SummaryNotificationDisplayer summaryNotificationDisplayer2;
        JSONObject jSONObject3;
        boolean z3;
        Object objListNotificationsForGroup;
        int i3;
        Integer num3;
        SummaryNotificationDisplayer summaryNotificationDisplayer3;
        NotificationGenerationJob notificationGenerationJob4;
        JSONObject jSONObject4;
        String group3;
        IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications4;
        boolean z4;
        ArrayList arrayList;
        Iterator it2;
        String fullData;
        boolean zHasNext;
        Iterator it3;
        String str2;
        Integer num4;
        PendingIntent newActionPendingIntent;
        Notification notificationBuild;
        String strReplace$default;
        String str3;
        String string;
        INotificationRepository.NotificationData notificationData;
        SecureRandom secureRandom3;
        String title;
        SpannableString spannableString;
        String str4;
        if (continuation instanceof C02971) {
            c02971 = (C02971) continuation;
            if ((c02971.label & Integer.MIN_VALUE) != 0) {
                c02971.label -= Integer.MIN_VALUE;
            } else {
                c02971 = new C02971(continuation);
            }
        } else {
            c02971 = new C02971(continuation);
        }
        Object obj = c02971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c02971.label;
        String str5 = null;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean isRestoring = notificationGenerationJob.getIsRestoring();
            JSONObject jsonPayload = notificationGenerationJob.getJsonPayload();
            Intrinsics.checkNotNull(jsonPayload);
            Context currentContext = getCurrentContext();
            Intrinsics.checkNotNull(currentContext);
            intentGeneratorForAttachingToNotifications = new IntentGeneratorForAttachingToNotifications(currentContext);
            group = jsonPayload.optString("grp", null);
            SecureRandom secureRandom4 = new SecureRandom();
            INotificationDisplayBuilder iNotificationDisplayBuilder = this._notificationDisplayBuilder;
            int iNextInt = secureRandom4.nextInt();
            Intent intentPutExtra = this._notificationDisplayBuilder.getNewBaseDismissIntent(0).putExtra(FormatXml.ATOM_SUMMARY, group);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "_notificationDisplayBuil…utExtra(\"summary\", group)");
            newDismissActionPendingIntent = iNotificationDisplayBuilder.getNewDismissActionPendingIntent(iNextInt, intentPutExtra);
            INotificationRepository iNotificationRepository = this._dataController;
            Intrinsics.checkNotNullExpressionValue(group, "group");
            c02971.L$0 = this;
            notificationGenerationJob2 = notificationGenerationJob;
            c02971.L$1 = notificationGenerationJob2;
            oneSignalNotificationBuilder2 = oneSignalNotificationBuilder;
            c02971.L$2 = oneSignalNotificationBuilder2;
            c02971.L$3 = jsonPayload;
            c02971.L$4 = intentGeneratorForAttachingToNotifications;
            c02971.L$5 = group;
            c02971.L$6 = secureRandom4;
            c02971.L$7 = newDismissActionPendingIntent;
            c02971.I$0 = i;
            c02971.Z$0 = isRestoring;
            c02971.label = 1;
            Object androidIdForGroup = iNotificationRepository.getAndroidIdForGroup(group, true, c02971);
            if (androidIdForGroup != coroutine_suspended) {
                jSONObject = jsonPayload;
                i2 = i;
                summaryNotificationDisplayer = this;
                z = isRestoring;
                obj = androidIdForGroup;
                secureRandom = secureRandom4;
            }
            return coroutine_suspended;
        }
        if (i4 == 1) {
            boolean z5 = c02971.Z$0;
            i2 = c02971.I$0;
            PendingIntent pendingIntent2 = (PendingIntent) c02971.L$7;
            SecureRandom secureRandom5 = (SecureRandom) c02971.L$6;
            String str6 = (String) c02971.L$5;
            IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications5 = (IntentGeneratorForAttachingToNotifications) c02971.L$4;
            JSONObject jSONObject5 = (JSONObject) c02971.L$3;
            NotificationDisplayBuilder.OneSignalNotificationBuilder oneSignalNotificationBuilder4 = (NotificationDisplayBuilder.OneSignalNotificationBuilder) c02971.L$2;
            NotificationGenerationJob notificationGenerationJob5 = (NotificationGenerationJob) c02971.L$1;
            summaryNotificationDisplayer = (SummaryNotificationDisplayer) c02971.L$0;
            ResultKt.throwOnFailure(obj);
            newDismissActionPendingIntent = pendingIntent2;
            intentGeneratorForAttachingToNotifications = intentGeneratorForAttachingToNotifications5;
            oneSignalNotificationBuilder2 = oneSignalNotificationBuilder4;
            notificationGenerationJob2 = notificationGenerationJob5;
            jSONObject = jSONObject5;
            secureRandom = secureRandom5;
            group = str6;
            z = z5;
        } else {
            if (i4 == 2) {
                boolean z6 = c02971.Z$0;
                i2 = c02971.I$0;
                num2 = (Integer) c02971.L$8;
                newDismissActionPendingIntent = (PendingIntent) c02971.L$7;
                secureRandom = (SecureRandom) c02971.L$6;
                str = (String) c02971.L$5;
                intentGeneratorForAttachingToNotifications3 = (IntentGeneratorForAttachingToNotifications) c02971.L$4;
                jSONObject3 = (JSONObject) c02971.L$3;
                oneSignalNotificationBuilder3 = (NotificationDisplayBuilder.OneSignalNotificationBuilder) c02971.L$2;
                notificationGenerationJob3 = (NotificationGenerationJob) c02971.L$1;
                summaryNotificationDisplayer2 = (SummaryNotificationDisplayer) c02971.L$0;
                ResultKt.throwOnFailure(obj);
                str5 = null;
                z2 = z6;
                num = num2;
                secureRandom2 = secureRandom;
                intentGeneratorForAttachingToNotifications2 = intentGeneratorForAttachingToNotifications3;
                oneSignalNotificationBuilder2 = oneSignalNotificationBuilder3;
                pendingIntent = newDismissActionPendingIntent;
                group2 = str;
                jSONObject2 = jSONObject3;
                summaryNotificationDisplayer = summaryNotificationDisplayer2;
                z3 = z2;
                INotificationRepository iNotificationRepository2 = summaryNotificationDisplayer._dataController;
                Intrinsics.checkNotNullExpressionValue(group2, "group");
                c02971.L$0 = summaryNotificationDisplayer;
                c02971.L$1 = notificationGenerationJob3;
                c02971.L$2 = oneSignalNotificationBuilder2;
                c02971.L$3 = jSONObject2;
                c02971.L$4 = intentGeneratorForAttachingToNotifications2;
                c02971.L$5 = group2;
                c02971.L$6 = secureRandom2;
                c02971.L$7 = pendingIntent;
                c02971.L$8 = num;
                c02971.I$0 = i2;
                c02971.Z$0 = z3;
                c02971.label = 3;
                objListNotificationsForGroup = iNotificationRepository2.listNotificationsForGroup(group2, c02971);
                if (objListNotificationsForGroup != coroutine_suspended) {
                    i3 = i2;
                    num3 = num;
                    obj = objListNotificationsForGroup;
                    summaryNotificationDisplayer3 = summaryNotificationDisplayer;
                    notificationGenerationJob4 = notificationGenerationJob3;
                    jSONObject4 = jSONObject2;
                    group3 = group2;
                    intentGeneratorForAttachingToNotifications4 = intentGeneratorForAttachingToNotifications2;
                    z4 = z3;
                }
                return coroutine_suspended;
            }
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z7 = c02971.Z$0;
            i3 = c02971.I$0;
            num3 = (Integer) c02971.L$8;
            pendingIntent = (PendingIntent) c02971.L$7;
            secureRandom2 = (SecureRandom) c02971.L$6;
            String str7 = (String) c02971.L$5;
            IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications6 = (IntentGeneratorForAttachingToNotifications) c02971.L$4;
            JSONObject jSONObject6 = (JSONObject) c02971.L$3;
            oneSignalNotificationBuilder2 = (NotificationDisplayBuilder.OneSignalNotificationBuilder) c02971.L$2;
            notificationGenerationJob4 = (NotificationGenerationJob) c02971.L$1;
            summaryNotificationDisplayer3 = (SummaryNotificationDisplayer) c02971.L$0;
            ResultKt.throwOnFailure(obj);
            str5 = null;
            intentGeneratorForAttachingToNotifications4 = intentGeneratorForAttachingToNotifications6;
            jSONObject4 = jSONObject6;
            group3 = str7;
            z4 = z7;
        }
        arrayList = new ArrayList();
        it2 = ((List) obj).iterator();
        fullData = str5;
        while (true) {
            zHasNext = it2.hasNext();
            it3 = it2;
            str2 = "";
            if (!zHasNext) {
                break;
            }
            notificationData = (INotificationRepository.NotificationData) it3.next();
            Integer num5 = num3;
            if (z4 == 0) {
                secureRandom3 = secureRandom2;
                if (notificationData.getAndroidId() == notificationGenerationJob4.getAndroidId()) {
                    arrayList = arrayList;
                }
                it2 = it3;
                num3 = num5;
                secureRandom2 = secureRandom3;
                arrayList = arrayList;
            } else {
                secureRandom3 = secureRandom2;
            }
            title = notificationData.getTitle();
            if (title != null) {
                str2 = title + ' ';
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            str4 = str2;
            sb.append(notificationData.getMessage());
            spannableString = new SpannableString(sb.toString());
            if (str4.length() > 0) {
                spannableString.setSpan(new StyleSpan(1), 0, str4.length(), 0);
            }
            arrayList.add(spannableString);
            if (fullData == null) {
                fullData = notificationData.getFullData();
            }
            it2 = it3;
            num3 = num5;
            secureRandom2 = secureRandom3;
            arrayList = arrayList;
        }
        num4 = num3;
        ArrayList arrayList2 = arrayList;
        int iNextInt2 = secureRandom2.nextInt();
        Intrinsics.checkNotNull(num4);
        int iIntValue = num4.intValue();
        Intrinsics.checkNotNullExpressionValue(group3, "group");
        newActionPendingIntent = intentGeneratorForAttachingToNotifications4.getNewActionPendingIntent(iNextInt2, summaryNotificationDisplayer3.createBaseSummaryIntent(iIntValue, intentGeneratorForAttachingToNotifications4, jSONObject4, group3));
        if ((z4 != 0 || arrayList2.size() <= 1) && (z4 != 0 || arrayList2.size() <= 0)) {
            Intrinsics.checkNotNull(oneSignalNotificationBuilder2);
            NotificationCompat.Builder compatBuilder = oneSignalNotificationBuilder2.getCompatBuilder();
            Intrinsics.checkNotNull(compatBuilder);
            compatBuilder.mActions.clear();
            summaryNotificationDisplayer3._notificationDisplayBuilder.addNotificationActionButtons(jSONObject4, intentGeneratorForAttachingToNotifications4, compatBuilder, num4.intValue(), group3);
            compatBuilder.setContentIntent(newActionPendingIntent).setDeleteIntent(pendingIntent).setOnlyAlertOnce(z4).setAutoCancel(false).setGroup(group3).setGroupSummary(true);
            try {
                compatBuilder.setGroupAlertBehavior(i3);
            } catch (Throwable unused) {
            }
            notificationBuild = compatBuilder.build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild, "summaryBuilder.build()");
            summaryNotificationDisplayer3._notificationDisplayBuilder.addXiaomiSettings(oneSignalNotificationBuilder2, notificationBuild);
        } else {
            ArrayList arrayList3 = arrayList2;
            int size = arrayList3.size() + (!z4);
            String strSafeString = JSONObjectExtensionsKt.safeString(jSONObject4, "grp_msg");
            if (strSafeString != null) {
                strReplace$default = StringsKt.replace$default(strSafeString, "$[notif_count]", "" + size, false, 4, (Object) null);
                if (strReplace$default == null) {
                    strReplace$default = size + " new messages";
                }
            } else {
                strReplace$default = size + " new messages";
            }
            NotificationCompat.Builder compatBuilder2 = summaryNotificationDisplayer3._notificationDisplayBuilder.getBaseOneSignalNotificationBuilder(notificationGenerationJob4).getCompatBuilder();
            if (z4 != 0) {
                summaryNotificationDisplayer3._notificationDisplayBuilder.removeNotifyOptions(compatBuilder2);
            } else {
                if (notificationGenerationJob4.getOverriddenSound() != null) {
                    Intrinsics.checkNotNull(compatBuilder2);
                    compatBuilder2.setSound(notificationGenerationJob4.getOverriddenSound());
                }
                if (notificationGenerationJob4.getOverriddenFlags() != null) {
                    Intrinsics.checkNotNull(compatBuilder2);
                    Integer overriddenFlags = notificationGenerationJob4.getOverriddenFlags();
                    Intrinsics.checkNotNull(overriddenFlags);
                    compatBuilder2.setDefaults(overriddenFlags.intValue());
                }
            }
            Intrinsics.checkNotNull(compatBuilder2);
            NotificationCompat.Builder deleteIntent = compatBuilder2.setContentIntent(newActionPendingIntent).setDeleteIntent(pendingIntent);
            Context currentContext2 = summaryNotificationDisplayer3.getCurrentContext();
            Intrinsics.checkNotNull(currentContext2);
            PackageManager packageManager = currentContext2.getPackageManager();
            Context currentContext3 = summaryNotificationDisplayer3.getCurrentContext();
            Intrinsics.checkNotNull(currentContext3);
            String str8 = strReplace$default;
            deleteIntent.setContentTitle(packageManager.getApplicationLabel(currentContext3.getApplicationInfo())).setContentText(str8).setNumber(size).setSmallIcon(summaryNotificationDisplayer3._notificationDisplayBuilder.getDefaultSmallIconId()).setLargeIcon(summaryNotificationDisplayer3._notificationDisplayBuilder.getDefaultLargeIcon()).setOnlyAlertOnce(z4).setAutoCancel(false).setGroup(group3).setGroupSummary(true);
            try {
                compatBuilder2.setGroupAlertBehavior(i3);
            } catch (Throwable unused2) {
            }
            if (z4 == 0) {
                compatBuilder2.setTicker(str8);
            }
            NotificationCompat.InboxStyle inboxStyle = new NotificationCompat.InboxStyle();
            if (z4 == 0) {
                String strValueOf = notificationGenerationJob4.getTitle() != null ? String.valueOf(notificationGenerationJob4.getTitle()) : str5;
                if (strValueOf == null) {
                    str3 = "";
                } else {
                    str3 = strValueOf + ' ';
                }
                CharSequence body = notificationGenerationJob4.getBody();
                if (body != null && (string = body.toString()) != null) {
                    str2 = string;
                }
                SpannableString spannableString2 = new SpannableString(str3 + str2);
                if (str3.length() > 0) {
                    spannableString2.setSpan(new StyleSpan(1), 0, str3.length(), 0);
                }
                inboxStyle.addLine(spannableString2);
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                inboxStyle.addLine((SpannableString) it4.next());
            }
            inboxStyle.setBigContentTitle(str8);
            compatBuilder2.setStyle(inboxStyle);
            notificationBuild = compatBuilder2.build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild, "summaryBuilder.build()");
        }
        Context currentContext4 = summaryNotificationDisplayer3.getCurrentContext();
        Intrinsics.checkNotNull(currentContext4);
        NotificationManagerCompat.from(currentContext4).notify(num4.intValue(), notificationBuild);
        return Unit.INSTANCE;
        num = (Integer) obj;
        if (num == null) {
            Integer numBoxInt = Boxing.boxInt(secureRandom.nextInt());
            INotificationRepository iNotificationRepository3 = summaryNotificationDisplayer._dataController;
            int iIntValue2 = numBoxInt.intValue();
            Intrinsics.checkNotNullExpressionValue(group, "group");
            c02971.L$0 = summaryNotificationDisplayer;
            c02971.L$1 = notificationGenerationJob2;
            c02971.L$2 = oneSignalNotificationBuilder2;
            c02971.L$3 = jSONObject;
            c02971.L$4 = intentGeneratorForAttachingToNotifications;
            c02971.L$5 = group;
            c02971.L$6 = secureRandom;
            c02971.L$7 = newDismissActionPendingIntent;
            c02971.L$8 = numBoxInt;
            c02971.I$0 = i2;
            c02971.Z$0 = z;
            boolean z8 = z;
            c02971.label = 2;
            if (iNotificationRepository3.createSummaryNotification(iIntValue2, group, c02971) != coroutine_suspended) {
                NotificationDisplayBuilder.OneSignalNotificationBuilder oneSignalNotificationBuilder5 = oneSignalNotificationBuilder2;
                intentGeneratorForAttachingToNotifications3 = intentGeneratorForAttachingToNotifications;
                oneSignalNotificationBuilder3 = oneSignalNotificationBuilder5;
                z2 = z8 ? 1 : 0;
                num2 = numBoxInt;
                notificationGenerationJob3 = notificationGenerationJob2;
                str = group;
                summaryNotificationDisplayer2 = summaryNotificationDisplayer;
                jSONObject3 = jSONObject;
                num = num2;
                secureRandom2 = secureRandom;
                intentGeneratorForAttachingToNotifications2 = intentGeneratorForAttachingToNotifications3;
                oneSignalNotificationBuilder2 = oneSignalNotificationBuilder3;
                pendingIntent = newDismissActionPendingIntent;
                group2 = str;
                jSONObject2 = jSONObject3;
                summaryNotificationDisplayer = summaryNotificationDisplayer2;
                z3 = z2;
                INotificationRepository iNotificationRepository4 = summaryNotificationDisplayer._dataController;
                Intrinsics.checkNotNullExpressionValue(group2, "group");
                c02971.L$0 = summaryNotificationDisplayer;
                c02971.L$1 = notificationGenerationJob3;
                c02971.L$2 = oneSignalNotificationBuilder2;
                c02971.L$3 = jSONObject2;
                c02971.L$4 = intentGeneratorForAttachingToNotifications2;
                c02971.L$5 = group2;
                c02971.L$6 = secureRandom2;
                c02971.L$7 = pendingIntent;
                c02971.L$8 = num;
                c02971.I$0 = i2;
                c02971.Z$0 = z3;
                c02971.label = 3;
                objListNotificationsForGroup = iNotificationRepository4.listNotificationsForGroup(group2, c02971);
                if (objListNotificationsForGroup != coroutine_suspended) {
                    i3 = i2;
                    num3 = num;
                    obj = objListNotificationsForGroup;
                    summaryNotificationDisplayer3 = summaryNotificationDisplayer;
                    notificationGenerationJob4 = notificationGenerationJob3;
                    jSONObject4 = jSONObject2;
                    group3 = group2;
                    intentGeneratorForAttachingToNotifications4 = intentGeneratorForAttachingToNotifications2;
                    z4 = z3;
                    arrayList = new ArrayList();
                    it2 = ((List) obj).iterator();
                    fullData = str5;
                    while (true) {
                        zHasNext = it2.hasNext();
                        it3 = it2;
                        str2 = "";
                        if (!zHasNext) {
                            break;
                            break;
                        }
                        notificationData = (INotificationRepository.NotificationData) it3.next();
                        Integer num6 = num3;
                        if (z4 == 0) {
                            secureRandom3 = secureRandom2;
                            if (notificationData.getAndroidId() == notificationGenerationJob4.getAndroidId()) {
                                arrayList = arrayList;
                            }
                            it2 = it3;
                            num3 = num6;
                            secureRandom2 = secureRandom3;
                            arrayList = arrayList;
                        } else {
                            secureRandom3 = secureRandom2;
                        }
                        title = notificationData.getTitle();
                        if (title != null) {
                            str2 = title + ' ';
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str2);
                        str4 = str2;
                        sb2.append(notificationData.getMessage());
                        spannableString = new SpannableString(sb2.toString());
                        if (str4.length() > 0) {
                            spannableString.setSpan(new StyleSpan(1), 0, str4.length(), 0);
                        }
                        arrayList.add(spannableString);
                        if (fullData == null) {
                            fullData = notificationData.getFullData();
                        }
                        it2 = it3;
                        num3 = num6;
                        secureRandom2 = secureRandom3;
                        arrayList = arrayList;
                    }
                    num4 = num3;
                    ArrayList arrayList4 = arrayList;
                    int iNextInt3 = secureRandom2.nextInt();
                    Intrinsics.checkNotNull(num4);
                    int iIntValue3 = num4.intValue();
                    Intrinsics.checkNotNullExpressionValue(group3, "group");
                    newActionPendingIntent = intentGeneratorForAttachingToNotifications4.getNewActionPendingIntent(iNextInt3, summaryNotificationDisplayer3.createBaseSummaryIntent(iIntValue3, intentGeneratorForAttachingToNotifications4, jSONObject4, group3));
                    if (z4 != 0) {
                        Intrinsics.checkNotNull(oneSignalNotificationBuilder2);
                        NotificationCompat.Builder compatBuilder3 = oneSignalNotificationBuilder2.getCompatBuilder();
                        Intrinsics.checkNotNull(compatBuilder3);
                        compatBuilder3.mActions.clear();
                        summaryNotificationDisplayer3._notificationDisplayBuilder.addNotificationActionButtons(jSONObject4, intentGeneratorForAttachingToNotifications4, compatBuilder3, num4.intValue(), group3);
                        compatBuilder3.setContentIntent(newActionPendingIntent).setDeleteIntent(pendingIntent).setOnlyAlertOnce(z4).setAutoCancel(false).setGroup(group3).setGroupSummary(true);
                        compatBuilder3.setGroupAlertBehavior(i3);
                        notificationBuild = compatBuilder3.build();
                        Intrinsics.checkNotNullExpressionValue(notificationBuild, "summaryBuilder.build()");
                        summaryNotificationDisplayer3._notificationDisplayBuilder.addXiaomiSettings(oneSignalNotificationBuilder2, notificationBuild);
                    } else {
                        Intrinsics.checkNotNull(oneSignalNotificationBuilder2);
                        NotificationCompat.Builder compatBuilder4 = oneSignalNotificationBuilder2.getCompatBuilder();
                        Intrinsics.checkNotNull(compatBuilder4);
                        compatBuilder4.mActions.clear();
                        summaryNotificationDisplayer3._notificationDisplayBuilder.addNotificationActionButtons(jSONObject4, intentGeneratorForAttachingToNotifications4, compatBuilder4, num4.intValue(), group3);
                        compatBuilder4.setContentIntent(newActionPendingIntent).setDeleteIntent(pendingIntent).setOnlyAlertOnce(z4).setAutoCancel(false).setGroup(group3).setGroupSummary(true);
                        compatBuilder4.setGroupAlertBehavior(i3);
                        notificationBuild = compatBuilder4.build();
                        Intrinsics.checkNotNullExpressionValue(notificationBuild, "summaryBuilder.build()");
                        summaryNotificationDisplayer3._notificationDisplayBuilder.addXiaomiSettings(oneSignalNotificationBuilder2, notificationBuild);
                    }
                    Context currentContext5 = summaryNotificationDisplayer3.getCurrentContext();
                    Intrinsics.checkNotNull(currentContext5);
                    NotificationManagerCompat.from(currentContext5).notify(num4.intValue(), notificationBuild);
                    return Unit.INSTANCE;
                }
            }
        } else {
            secureRandom2 = secureRandom;
            notificationGenerationJob3 = notificationGenerationJob2;
            intentGeneratorForAttachingToNotifications2 = intentGeneratorForAttachingToNotifications;
            jSONObject2 = jSONObject;
            pendingIntent = newDismissActionPendingIntent;
            group2 = group;
            z3 = z;
            INotificationRepository iNotificationRepository5 = summaryNotificationDisplayer._dataController;
            Intrinsics.checkNotNullExpressionValue(group2, "group");
            c02971.L$0 = summaryNotificationDisplayer;
            c02971.L$1 = notificationGenerationJob3;
            c02971.L$2 = oneSignalNotificationBuilder2;
            c02971.L$3 = jSONObject2;
            c02971.L$4 = intentGeneratorForAttachingToNotifications2;
            c02971.L$5 = group2;
            c02971.L$6 = secureRandom2;
            c02971.L$7 = pendingIntent;
            c02971.L$8 = num;
            c02971.I$0 = i2;
            c02971.Z$0 = z3;
            c02971.label = 3;
            objListNotificationsForGroup = iNotificationRepository5.listNotificationsForGroup(group2, c02971);
            if (objListNotificationsForGroup != coroutine_suspended) {
                i3 = i2;
                num3 = num;
                obj = objListNotificationsForGroup;
                summaryNotificationDisplayer3 = summaryNotificationDisplayer;
                notificationGenerationJob4 = notificationGenerationJob3;
                jSONObject4 = jSONObject2;
                group3 = group2;
                intentGeneratorForAttachingToNotifications4 = intentGeneratorForAttachingToNotifications2;
                z4 = z3;
                arrayList = new ArrayList();
                it2 = ((List) obj).iterator();
                fullData = str5;
                while (true) {
                    zHasNext = it2.hasNext();
                    it3 = it2;
                    str2 = "";
                    if (!zHasNext) {
                        break;
                        break;
                    }
                    notificationData = (INotificationRepository.NotificationData) it3.next();
                    Integer num7 = num3;
                    if (z4 == 0) {
                        secureRandom3 = secureRandom2;
                        if (notificationData.getAndroidId() == notificationGenerationJob4.getAndroidId()) {
                            arrayList = arrayList;
                        }
                        it2 = it3;
                        num3 = num7;
                        secureRandom2 = secureRandom3;
                        arrayList = arrayList;
                    } else {
                        secureRandom3 = secureRandom2;
                    }
                    title = notificationData.getTitle();
                    if (title != null) {
                        str2 = title + ' ';
                    }
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str2);
                    str4 = str2;
                    sb3.append(notificationData.getMessage());
                    spannableString = new SpannableString(sb3.toString());
                    if (str4.length() > 0) {
                        spannableString.setSpan(new StyleSpan(1), 0, str4.length(), 0);
                    }
                    arrayList.add(spannableString);
                    if (fullData == null) {
                        fullData = notificationData.getFullData();
                    }
                    it2 = it3;
                    num3 = num7;
                    secureRandom2 = secureRandom3;
                    arrayList = arrayList;
                }
                num4 = num3;
                ArrayList arrayList5 = arrayList;
                int iNextInt4 = secureRandom2.nextInt();
                Intrinsics.checkNotNull(num4);
                int iIntValue4 = num4.intValue();
                Intrinsics.checkNotNullExpressionValue(group3, "group");
                newActionPendingIntent = intentGeneratorForAttachingToNotifications4.getNewActionPendingIntent(iNextInt4, summaryNotificationDisplayer3.createBaseSummaryIntent(iIntValue4, intentGeneratorForAttachingToNotifications4, jSONObject4, group3));
                if (z4 != 0) {
                    Intrinsics.checkNotNull(oneSignalNotificationBuilder2);
                    NotificationCompat.Builder compatBuilder5 = oneSignalNotificationBuilder2.getCompatBuilder();
                    Intrinsics.checkNotNull(compatBuilder5);
                    compatBuilder5.mActions.clear();
                    summaryNotificationDisplayer3._notificationDisplayBuilder.addNotificationActionButtons(jSONObject4, intentGeneratorForAttachingToNotifications4, compatBuilder5, num4.intValue(), group3);
                    compatBuilder5.setContentIntent(newActionPendingIntent).setDeleteIntent(pendingIntent).setOnlyAlertOnce(z4).setAutoCancel(false).setGroup(group3).setGroupSummary(true);
                    compatBuilder5.setGroupAlertBehavior(i3);
                    notificationBuild = compatBuilder5.build();
                    Intrinsics.checkNotNullExpressionValue(notificationBuild, "summaryBuilder.build()");
                    summaryNotificationDisplayer3._notificationDisplayBuilder.addXiaomiSettings(oneSignalNotificationBuilder2, notificationBuild);
                } else {
                    Intrinsics.checkNotNull(oneSignalNotificationBuilder2);
                    NotificationCompat.Builder compatBuilder6 = oneSignalNotificationBuilder2.getCompatBuilder();
                    Intrinsics.checkNotNull(compatBuilder6);
                    compatBuilder6.mActions.clear();
                    summaryNotificationDisplayer3._notificationDisplayBuilder.addNotificationActionButtons(jSONObject4, intentGeneratorForAttachingToNotifications4, compatBuilder6, num4.intValue(), group3);
                    compatBuilder6.setContentIntent(newActionPendingIntent).setDeleteIntent(pendingIntent).setOnlyAlertOnce(z4).setAutoCancel(false).setGroup(group3).setGroupSummary(true);
                    compatBuilder6.setGroupAlertBehavior(i3);
                    notificationBuild = compatBuilder6.build();
                    Intrinsics.checkNotNullExpressionValue(notificationBuild, "summaryBuilder.build()");
                    summaryNotificationDisplayer3._notificationDisplayBuilder.addXiaomiSettings(oneSignalNotificationBuilder2, notificationBuild);
                }
                Context currentContext6 = summaryNotificationDisplayer3.getCurrentContext();
                Intrinsics.checkNotNull(currentContext6);
                NotificationManagerCompat.from(currentContext6).notify(num4.intValue(), notificationBuild);
                return Unit.INSTANCE;
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.onesignal.notifications.internal.display.ISummaryNotificationDisplayer
    public Object createGrouplessSummaryNotification(NotificationGenerationJob notificationGenerationJob, IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications, int i, int i2, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        JSONObject jsonPayload;
        String str;
        String str2;
        int i3;
        SecureRandom secureRandom;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = anonymousClass1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            jsonPayload = notificationGenerationJob.getJsonPayload();
            Intrinsics.checkNotNull(jsonPayload);
            SecureRandom secureRandom2 = new SecureRandom();
            str = i + " new messages";
            INotificationRepository iNotificationRepository = this._dataController;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = notificationGenerationJob;
            anonymousClass1.L$2 = intentGeneratorForAttachingToNotifications;
            anonymousClass1.L$3 = jsonPayload;
            anonymousClass1.L$4 = secureRandom2;
            str2 = NotificationHelper.GROUPLESS_SUMMARY_KEY;
            anonymousClass1.L$5 = NotificationHelper.GROUPLESS_SUMMARY_KEY;
            anonymousClass1.L$6 = str;
            anonymousClass1.I$0 = i;
            anonymousClass1.I$1 = i2;
            i3 = NotificationHelper.GROUPLESS_SUMMARY_ID;
            anonymousClass1.I$2 = NotificationHelper.GROUPLESS_SUMMARY_ID;
            anonymousClass1.label = 1;
            if (iNotificationRepository.createSummaryNotification(NotificationHelper.GROUPLESS_SUMMARY_ID, NotificationHelper.GROUPLESS_SUMMARY_KEY, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            secureRandom = secureRandom2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = anonymousClass1.I$2;
            i2 = anonymousClass1.I$1;
            i = anonymousClass1.I$0;
            String str3 = (String) anonymousClass1.L$6;
            String str4 = (String) anonymousClass1.L$5;
            secureRandom = (SecureRandom) anonymousClass1.L$4;
            jsonPayload = (JSONObject) anonymousClass1.L$3;
            IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications2 = (IntentGeneratorForAttachingToNotifications) anonymousClass1.L$2;
            NotificationGenerationJob notificationGenerationJob2 = (NotificationGenerationJob) anonymousClass1.L$1;
            SummaryNotificationDisplayer summaryNotificationDisplayer = (SummaryNotificationDisplayer) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            i3 = i5;
            str2 = str4;
            this = summaryNotificationDisplayer;
            intentGeneratorForAttachingToNotifications = intentGeneratorForAttachingToNotifications2;
            str = str3;
            notificationGenerationJob = notificationGenerationJob2;
        }
        PendingIntent newActionPendingIntent = intentGeneratorForAttachingToNotifications.getNewActionPendingIntent(secureRandom.nextInt(), this.createBaseSummaryIntent(i3, intentGeneratorForAttachingToNotifications, jsonPayload, str2));
        INotificationDisplayBuilder iNotificationDisplayBuilder = this._notificationDisplayBuilder;
        int iNextInt = secureRandom.nextInt();
        Intent intentPutExtra = this._notificationDisplayBuilder.getNewBaseDismissIntent(0).putExtra(FormatXml.ATOM_SUMMARY, str2);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "_notificationDisplayBuil…utExtra(\"summary\", group)");
        PendingIntent newDismissActionPendingIntent = iNotificationDisplayBuilder.getNewDismissActionPendingIntent(iNextInt, intentPutExtra);
        NotificationCompat.Builder compatBuilder = this._notificationDisplayBuilder.getBaseOneSignalNotificationBuilder(notificationGenerationJob).getCompatBuilder();
        if (notificationGenerationJob.getOverriddenSound() != null) {
            Intrinsics.checkNotNull(compatBuilder);
            compatBuilder.setSound(notificationGenerationJob.getOverriddenSound());
        }
        if (notificationGenerationJob.getOverriddenFlags() != null) {
            Intrinsics.checkNotNull(compatBuilder);
            Integer overriddenFlags = notificationGenerationJob.getOverriddenFlags();
            Intrinsics.checkNotNull(overriddenFlags);
            compatBuilder.setDefaults(overriddenFlags.intValue());
        }
        Intrinsics.checkNotNull(compatBuilder);
        NotificationCompat.Builder deleteIntent = compatBuilder.setContentIntent(newActionPendingIntent).setDeleteIntent(newDismissActionPendingIntent);
        Context currentContext = this.getCurrentContext();
        Intrinsics.checkNotNull(currentContext);
        PackageManager packageManager = currentContext.getPackageManager();
        Context currentContext2 = this.getCurrentContext();
        Intrinsics.checkNotNull(currentContext2);
        String str5 = str;
        deleteIntent.setContentTitle(packageManager.getApplicationLabel(currentContext2.getApplicationInfo())).setContentText(str5).setNumber(i).setSmallIcon(this._notificationDisplayBuilder.getDefaultSmallIconId()).setLargeIcon(this._notificationDisplayBuilder.getDefaultLargeIcon()).setOnlyAlertOnce(true).setAutoCancel(false).setGroup(str2).setGroupSummary(true);
        try {
            compatBuilder.setGroupAlertBehavior(i2);
        } catch (Throwable unused) {
        }
        NotificationCompat.InboxStyle inboxStyle = new NotificationCompat.InboxStyle();
        inboxStyle.setBigContentTitle(str5);
        compatBuilder.setStyle(inboxStyle);
        Notification notificationBuild = compatBuilder.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "summaryBuilder.build()");
        Context currentContext3 = this.getCurrentContext();
        Intrinsics.checkNotNull(currentContext3);
        NotificationManagerCompat.from(currentContext3).notify(i3, notificationBuild);
        return Unit.INSTANCE;
    }

    private final Intent createBaseSummaryIntent(int summaryNotificationId, IntentGeneratorForAttachingToNotifications intentGenerator, JSONObject fcmJson, String group) {
        Intent intentPutExtra = intentGenerator.getNewBaseIntent(summaryNotificationId).putExtra(NotificationConstants.BUNDLE_KEY_ONESIGNAL_DATA, fcmJson.toString()).putExtra(FormatXml.ATOM_SUMMARY, group);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "intentGenerator.getNewBa…utExtra(\"summary\", group)");
        return intentPutExtra;
    }
}
