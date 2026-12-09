package com.onesignal.notifications.internal.open.impl;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.NotificationManagerCompat;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.here.posclient.analytics.TrackerEvent;
import com.onesignal.common.JSONUtils;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.core.internal.database.impl.OneSignalDbContract;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.notifications.BuildConfig;
import com.onesignal.notifications.internal.common.NotificationConstants;
import com.onesignal.notifications.internal.common.NotificationFormatHelper;
import com.onesignal.notifications.internal.common.NotificationHelper;
import com.onesignal.notifications.internal.data.INotificationRepository;
import com.onesignal.notifications.internal.lifecycle.INotificationLifecycleService;
import com.onesignal.notifications.internal.open.INotificationOpenedProcessor;
import com.onesignal.notifications.internal.summary.INotificationSummaryManager;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.apache.olingo.odata2.core.ep.util.FormatXml;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NotificationOpenedProcessor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ!\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J#\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0003J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J)\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001aH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J!\u0010 \u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010!J!\u0010\"\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010!J/\u0010#\u001a\u0004\u0018\u00010$2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010%R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"}, d2 = {"Lcom/onesignal/notifications/internal/open/impl/NotificationOpenedProcessor;", "Lcom/onesignal/notifications/internal/open/INotificationOpenedProcessor;", "_summaryManager", "Lcom/onesignal/notifications/internal/summary/INotificationSummaryManager;", "_dataController", "Lcom/onesignal/notifications/internal/data/INotificationRepository;", "_configModelStore", "Lcom/onesignal/core/internal/config/ConfigModelStore;", "_lifecycleService", "Lcom/onesignal/notifications/internal/lifecycle/INotificationLifecycleService;", "(Lcom/onesignal/notifications/internal/summary/INotificationSummaryManager;Lcom/onesignal/notifications/internal/data/INotificationRepository;Lcom/onesignal/core/internal/config/ConfigModelStore;Lcom/onesignal/notifications/internal/lifecycle/INotificationLifecycleService;)V", "addChildNotifications", "", "dataArray", "Lorg/json/JSONArray;", "summaryGroup", "", "(Lorg/json/JSONArray;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearStatusBarNotifications", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleDismissFromActionButtonPress", SDKConstants.PARAM_INTENT, "Landroid/content/Intent;", "isOneSignalIntent", "", "markNotificationsConsumed", OneSignalDbContract.NotificationTable.COLUMN_NAME_DISMISSED, "(Landroid/content/Context;Landroid/content/Intent;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newContentValuesWithConsumed", "Landroid/content/ContentValues;", "processFromContext", "(Landroid/content/Context;Landroid/content/Intent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processIntent", "processToOpenIntent", "Lcom/onesignal/notifications/internal/open/impl/NotificationIntentExtras;", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NotificationOpenedProcessor implements INotificationOpenedProcessor {
    private final ConfigModelStore _configModelStore;
    private final INotificationRepository _dataController;
    private final INotificationLifecycleService _lifecycleService;
    private final INotificationSummaryManager _summaryManager;

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.open.impl.NotificationOpenedProcessor$addChildNotifications$1, reason: invalid class name */
    /* JADX INFO: compiled from: NotificationOpenedProcessor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.internal.open.impl.NotificationOpenedProcessor", f = "NotificationOpenedProcessor.kt", i = {0}, l = {181}, m = "addChildNotifications", n = {"dataArray"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationOpenedProcessor.this.addChildNotifications(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.open.impl.NotificationOpenedProcessor$markNotificationsConsumed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationOpenedProcessor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.internal.open.impl.NotificationOpenedProcessor", f = "NotificationOpenedProcessor.kt", i = {0, 0, 0, 0}, l = {193, 194}, m = "markNotificationsConsumed", n = {"this", SDKConstants.PARAM_INTENT, "summaryGroup", OneSignalDbContract.NotificationTable.COLUMN_NAME_DISMISSED}, s = {"L$0", "L$1", "L$2", "Z$0"})
    static final class C03121 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C03121(Continuation<? super C03121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationOpenedProcessor.this.markNotificationsConsumed(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.open.impl.NotificationOpenedProcessor$processIntent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationOpenedProcessor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.internal.open.impl.NotificationOpenedProcessor", f = "NotificationOpenedProcessor.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 114, 120, TrackerEvent.PositioningOfflineOutdoor}, m = "processIntent", n = {"this", JexlScriptEngine.CONTEXT_KEY, SDKConstants.PARAM_INTENT, "summaryGroup", OneSignalDbContract.NotificationTable.COLUMN_NAME_DISMISSED, "this", JexlScriptEngine.CONTEXT_KEY, SDKConstants.PARAM_INTENT, "summaryGroup", "intentExtras", OneSignalDbContract.NotificationTable.COLUMN_NAME_DISMISSED, "this", JexlScriptEngine.CONTEXT_KEY, SDKConstants.PARAM_INTENT, "intentExtras", OneSignalDbContract.NotificationTable.COLUMN_NAME_DISMISSED}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0"})
    static final class C03131 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C03131(Continuation<? super C03131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationOpenedProcessor.this.processIntent(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.open.impl.NotificationOpenedProcessor$processToOpenIntent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationOpenedProcessor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.internal.open.impl.NotificationOpenedProcessor", f = "NotificationOpenedProcessor.kt", i = {0, 0, 0, 0, 1, 1}, l = {152, 171}, m = "processToOpenIntent", n = {"this", SDKConstants.PARAM_INTENT, "summaryGroup", "jsonData", "dataArray", "jsonData"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
    static final class C03141 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C03141(Continuation<? super C03141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationOpenedProcessor.this.processToOpenIntent(null, null, null, this);
        }
    }

    public NotificationOpenedProcessor(INotificationSummaryManager _summaryManager, INotificationRepository _dataController, ConfigModelStore _configModelStore, INotificationLifecycleService _lifecycleService) {
        Intrinsics.checkNotNullParameter(_summaryManager, "_summaryManager");
        Intrinsics.checkNotNullParameter(_dataController, "_dataController");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_lifecycleService, "_lifecycleService");
        this._summaryManager = _summaryManager;
        this._dataController = _dataController;
        this._configModelStore = _configModelStore;
        this._lifecycleService = _lifecycleService;
    }

    @Override // com.onesignal.notifications.internal.open.INotificationOpenedProcessor
    public Object processFromContext(Context context, Intent intent, Continuation<? super Unit> continuation) {
        if (!isOneSignalIntent(intent)) {
            return Unit.INSTANCE;
        }
        handleDismissFromActionButtonPress(context, intent);
        Object objProcessIntent = processIntent(context, intent, continuation);
        return objProcessIntent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objProcessIntent : Unit.INSTANCE;
    }

    private final boolean isOneSignalIntent(Intent intent) {
        return intent.hasExtra(NotificationConstants.BUNDLE_KEY_ONESIGNAL_DATA) || intent.hasExtra(FormatXml.ATOM_SUMMARY) || intent.hasExtra(NotificationConstants.BUNDLE_KEY_ANDROID_NOTIFICATION_ID);
    }

    private final void handleDismissFromActionButtonPress(Context context, Intent intent) {
        if (intent.getBooleanExtra("action_button", false)) {
            Intrinsics.checkNotNull(context);
            NotificationManagerCompat.from(context).cancel(intent.getIntExtra(NotificationConstants.BUNDLE_KEY_ANDROID_NOTIFICATION_ID, 0));
            if (Build.VERSION.SDK_INT < 31) {
                context.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:42:0x0102 A[PHI: r2 r5 r8 r10 r11
      0x0102: PHI (r2v8 android.content.Intent) = (r2v6 android.content.Intent), (r2v6 android.content.Intent), (r2v10 android.content.Intent) binds: [B:34:0x00da, B:36:0x00e2, B:41:0x00ff] A[DONT_GENERATE, DONT_INLINE]
      0x0102: PHI (r5v8 android.content.Context) = (r5v7 android.content.Context), (r5v7 android.content.Context), (r5v10 android.content.Context) binds: [B:34:0x00da, B:36:0x00e2, B:41:0x00ff] A[DONT_GENERATE, DONT_INLINE]
      0x0102: PHI (r8v7 com.onesignal.notifications.internal.open.impl.NotificationOpenedProcessor) = 
      (r8v6 com.onesignal.notifications.internal.open.impl.NotificationOpenedProcessor)
      (r8v6 com.onesignal.notifications.internal.open.impl.NotificationOpenedProcessor)
      (r8v8 com.onesignal.notifications.internal.open.impl.NotificationOpenedProcessor)
     binds: [B:34:0x00da, B:36:0x00e2, B:41:0x00ff] A[DONT_GENERATE, DONT_INLINE]
      0x0102: PHI (r10v6 boolean) = (r10v5 boolean), (r10v5 boolean), (r10v13 boolean) binds: [B:34:0x00da, B:36:0x00e2, B:41:0x00ff] A[DONT_GENERATE, DONT_INLINE]
      0x0102: PHI (r11v5 com.onesignal.notifications.internal.open.impl.NotificationIntentExtras) = 
      (r11v4 com.onesignal.notifications.internal.open.impl.NotificationIntentExtras)
      (r11v4 com.onesignal.notifications.internal.open.impl.NotificationIntentExtras)
      (r11v9 com.onesignal.notifications.internal.open.impl.NotificationIntentExtras)
     binds: [B:34:0x00da, B:36:0x00e2, B:41:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x0121  */
    /* JADX WARN: Code duplicated, block: B:46:0x0138  */
    /* JADX WARN: Code duplicated, block: B:48:0x013c  */
    /* JADX WARN: Code duplicated, block: B:49:0x014e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b1, code lost:
    
        if (r5 == r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0176, code lost:
    
        if (r8._lifecycleService.notificationOpened((android.app.Activity) r5, r12, r11, r0) == r1) goto L51;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x0102, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x0121, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x013c, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object processIntent(Context context, Intent intent, Continuation<? super Unit> continuation) {
        C03131 c03131;
        String stringExtra;
        boolean booleanExtra;
        NotificationIntentExtras notificationIntentExtras;
        Object objProcessToOpenIntent;
        Context context2;
        NotificationIntentExtras notificationIntentExtras2;
        NotificationOpenedProcessor notificationOpenedProcessor;
        boolean z;
        Intent intent2;
        String str;
        String stringExtra2;
        Intent intent3;
        Context context3;
        NotificationOpenedProcessor notificationOpenedProcessor2;
        if (continuation instanceof C03131) {
            c03131 = (C03131) continuation;
            if ((c03131.label & Integer.MIN_VALUE) != 0) {
                c03131.label -= Integer.MIN_VALUE;
            } else {
                c03131 = new C03131(continuation);
            }
        } else {
            c03131 = new C03131(continuation);
        }
        Object obj = c03131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03131.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            stringExtra = intent.getStringExtra(FormatXml.ATOM_SUMMARY);
            booleanExtra = intent.getBooleanExtra(OneSignalDbContract.NotificationTable.COLUMN_NAME_DISMISSED, false);
            if (!booleanExtra) {
                c03131.L$0 = this;
                c03131.L$1 = context;
                c03131.L$2 = intent;
                c03131.L$3 = stringExtra;
                c03131.Z$0 = booleanExtra;
                c03131.label = 1;
                objProcessToOpenIntent = processToOpenIntent(context, intent, stringExtra, c03131);
            } else {
                notificationIntentExtras = null;
                c03131.L$0 = this;
                c03131.L$1 = context;
                c03131.L$2 = intent;
                c03131.L$3 = stringExtra;
                c03131.L$4 = notificationIntentExtras;
                c03131.Z$0 = booleanExtra;
                c03131.label = 2;
                if (this.markNotificationsConsumed(context, intent, booleanExtra, c03131) != coroutine_suspended) {
                    NotificationIntentExtras notificationIntentExtras3 = notificationIntentExtras;
                    context2 = context;
                    notificationIntentExtras2 = notificationIntentExtras3;
                    notificationOpenedProcessor = this;
                    z = booleanExtra;
                    intent2 = intent;
                    str = stringExtra;
                    if (str != null) {
                        Logging.debug$default("processIntent from context: " + context2 + " and intent: " + intent2, null, 2, null);
                        if (intent2.getExtras() != null) {
                            Logging.debug$default("processIntent intent extras: " + intent2.getExtras(), null, 2, null);
                        }
                        if (!z) {
                            if (!(context2 instanceof Activity)) {
                                Logging.error$default("NotificationOpenedProcessor processIntent from an non Activity context: " + context2, null, 2, null);
                            } else {
                                Intrinsics.checkNotNull(notificationIntentExtras2);
                                JSONArray dataArray = notificationIntentExtras2.getDataArray();
                                String oSNotificationIdFromJson = NotificationFormatHelper.INSTANCE.getOSNotificationIdFromJson(notificationIntentExtras2.getJsonData());
                                Intrinsics.checkNotNull(oSNotificationIdFromJson);
                                c03131.L$0 = null;
                                c03131.L$1 = null;
                                c03131.L$2 = null;
                                c03131.L$3 = null;
                                c03131.L$4 = null;
                                c03131.label = 4;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    Logging.debug$default("processIntent from context: " + context2 + " and intent: " + intent2, null, 2, null);
                    if (intent2.getExtras() != null) {
                        Logging.debug$default("processIntent intent extras: " + intent2.getExtras(), null, 2, null);
                    }
                    if (!z) {
                        if (!(context2 instanceof Activity)) {
                            Logging.error$default("NotificationOpenedProcessor processIntent from an non Activity context: " + context2, null, 2, null);
                        } else {
                            Intrinsics.checkNotNull(notificationIntentExtras2);
                            JSONArray dataArray2 = notificationIntentExtras2.getDataArray();
                            String oSNotificationIdFromJson2 = NotificationFormatHelper.INSTANCE.getOSNotificationIdFromJson(notificationIntentExtras2.getJsonData());
                            Intrinsics.checkNotNull(oSNotificationIdFromJson2);
                            c03131.L$0 = null;
                            c03131.L$1 = null;
                            c03131.L$2 = null;
                            c03131.L$3 = null;
                            c03131.L$4 = null;
                            c03131.label = 4;
                        }
                    }
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            boolean z2 = c03131.Z$0;
            String str2 = (String) c03131.L$3;
            intent = (Intent) c03131.L$2;
            Context context4 = (Context) c03131.L$1;
            NotificationOpenedProcessor notificationOpenedProcessor3 = (NotificationOpenedProcessor) c03131.L$0;
            ResultKt.throwOnFailure(obj);
            booleanExtra = z2;
            this = notificationOpenedProcessor3;
            objProcessToOpenIntent = obj;
            stringExtra = str2;
            context = context4;
        } else {
            if (i == 2) {
                z = c03131.Z$0;
                notificationIntentExtras2 = (NotificationIntentExtras) c03131.L$4;
                str = (String) c03131.L$3;
                intent2 = (Intent) c03131.L$2;
                context2 = (Context) c03131.L$1;
                notificationOpenedProcessor = (NotificationOpenedProcessor) c03131.L$0;
                ResultKt.throwOnFailure(obj);
                if (str != null && (stringExtra2 = intent2.getStringExtra("grp")) != null) {
                    INotificationSummaryManager iNotificationSummaryManager = notificationOpenedProcessor._summaryManager;
                    c03131.L$0 = notificationOpenedProcessor;
                    c03131.L$1 = context2;
                    c03131.L$2 = intent2;
                    c03131.L$3 = notificationIntentExtras2;
                    c03131.L$4 = null;
                    c03131.Z$0 = z;
                    c03131.label = 3;
                    if (iNotificationSummaryManager.updateSummaryNotificationAfterChildRemoved(stringExtra2, z, c03131) != coroutine_suspended) {
                        intent3 = intent2;
                        context3 = context2;
                        notificationOpenedProcessor2 = notificationOpenedProcessor;
                        context2 = context3;
                        notificationOpenedProcessor = notificationOpenedProcessor2;
                        intent2 = intent3;
                        Logging.debug$default("processIntent from context: " + context2 + " and intent: " + intent2, null, 2, null);
                        if (intent2.getExtras() != null) {
                            Logging.debug$default("processIntent intent extras: " + intent2.getExtras(), null, 2, null);
                        }
                        if (!z) {
                            if (!(context2 instanceof Activity)) {
                                Logging.error$default("NotificationOpenedProcessor processIntent from an non Activity context: " + context2, null, 2, null);
                            } else {
                                Intrinsics.checkNotNull(notificationIntentExtras2);
                                JSONArray dataArray3 = notificationIntentExtras2.getDataArray();
                                String oSNotificationIdFromJson3 = NotificationFormatHelper.INSTANCE.getOSNotificationIdFromJson(notificationIntentExtras2.getJsonData());
                                Intrinsics.checkNotNull(oSNotificationIdFromJson3);
                                c03131.L$0 = null;
                                c03131.L$1 = null;
                                c03131.L$2 = null;
                                c03131.L$3 = null;
                                c03131.L$4 = null;
                                c03131.label = 4;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                } else {
                    Logging.debug$default("processIntent from context: " + context2 + " and intent: " + intent2, null, 2, null);
                    if (intent2.getExtras() != null) {
                        Logging.debug$default("processIntent intent extras: " + intent2.getExtras(), null, 2, null);
                    }
                    if (!z) {
                        if (!(context2 instanceof Activity)) {
                            Logging.error$default("NotificationOpenedProcessor processIntent from an non Activity context: " + context2, null, 2, null);
                        } else {
                            Intrinsics.checkNotNull(notificationIntentExtras2);
                            JSONArray dataArray4 = notificationIntentExtras2.getDataArray();
                            String oSNotificationIdFromJson4 = NotificationFormatHelper.INSTANCE.getOSNotificationIdFromJson(notificationIntentExtras2.getJsonData());
                            Intrinsics.checkNotNull(oSNotificationIdFromJson4);
                            c03131.L$0 = null;
                            c03131.L$1 = null;
                            c03131.L$2 = null;
                            c03131.L$3 = null;
                            c03131.L$4 = null;
                            c03131.label = 4;
                        }
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            if (i == 3) {
                z = c03131.Z$0;
                notificationIntentExtras2 = (NotificationIntentExtras) c03131.L$3;
                intent3 = (Intent) c03131.L$2;
                context3 = (Context) c03131.L$1;
                notificationOpenedProcessor2 = (NotificationOpenedProcessor) c03131.L$0;
                ResultKt.throwOnFailure(obj);
                context2 = context3;
                notificationOpenedProcessor = notificationOpenedProcessor2;
                intent2 = intent3;
                Logging.debug$default("processIntent from context: " + context2 + " and intent: " + intent2, null, 2, null);
                if (intent2.getExtras() != null) {
                    Logging.debug$default("processIntent intent extras: " + intent2.getExtras(), null, 2, null);
                }
                if (!z) {
                    if (!(context2 instanceof Activity)) {
                        Logging.error$default("NotificationOpenedProcessor processIntent from an non Activity context: " + context2, null, 2, null);
                    } else {
                        Intrinsics.checkNotNull(notificationIntentExtras2);
                        JSONArray dataArray5 = notificationIntentExtras2.getDataArray();
                        String oSNotificationIdFromJson5 = NotificationFormatHelper.INSTANCE.getOSNotificationIdFromJson(notificationIntentExtras2.getJsonData());
                        Intrinsics.checkNotNull(oSNotificationIdFromJson5);
                        c03131.L$0 = null;
                        c03131.L$1 = null;
                        c03131.L$2 = null;
                        c03131.L$3 = null;
                        c03131.L$4 = null;
                        c03131.label = 4;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        notificationIntentExtras = (NotificationIntentExtras) objProcessToOpenIntent;
        if (notificationIntentExtras == null) {
            return Unit.INSTANCE;
        }
        c03131.L$0 = this;
        c03131.L$1 = context;
        c03131.L$2 = intent;
        c03131.L$3 = stringExtra;
        c03131.L$4 = notificationIntentExtras;
        c03131.Z$0 = booleanExtra;
        c03131.label = 2;
        if (this.markNotificationsConsumed(context, intent, booleanExtra, c03131) != coroutine_suspended) {
            NotificationIntentExtras notificationIntentExtras4 = notificationIntentExtras;
            context2 = context;
            notificationIntentExtras2 = notificationIntentExtras4;
            notificationOpenedProcessor = this;
            z = booleanExtra;
            intent2 = intent;
            str = stringExtra;
            if (str != null) {
                Logging.debug$default("processIntent from context: " + context2 + " and intent: " + intent2, null, 2, null);
                if (intent2.getExtras() != null) {
                    Logging.debug$default("processIntent intent extras: " + intent2.getExtras(), null, 2, null);
                }
                if (!z) {
                    if (!(context2 instanceof Activity)) {
                        Logging.error$default("NotificationOpenedProcessor processIntent from an non Activity context: " + context2, null, 2, null);
                    } else {
                        Intrinsics.checkNotNull(notificationIntentExtras2);
                        JSONArray dataArray6 = notificationIntentExtras2.getDataArray();
                        String oSNotificationIdFromJson6 = NotificationFormatHelper.INSTANCE.getOSNotificationIdFromJson(notificationIntentExtras2.getJsonData());
                        Intrinsics.checkNotNull(oSNotificationIdFromJson6);
                        c03131.L$0 = null;
                        c03131.L$1 = null;
                        c03131.L$2 = null;
                        c03131.L$3 = null;
                        c03131.L$4 = null;
                        c03131.label = 4;
                    }
                }
                return Unit.INSTANCE;
            }
            Logging.debug$default("processIntent from context: " + context2 + " and intent: " + intent2, null, 2, null);
            if (intent2.getExtras() != null) {
                Logging.debug$default("processIntent intent extras: " + intent2.getExtras(), null, 2, null);
            }
            if (!z) {
                if (!(context2 instanceof Activity)) {
                    Logging.error$default("NotificationOpenedProcessor processIntent from an non Activity context: " + context2, null, 2, null);
                } else {
                    Intrinsics.checkNotNull(notificationIntentExtras2);
                    JSONArray dataArray7 = notificationIntentExtras2.getDataArray();
                    String oSNotificationIdFromJson7 = NotificationFormatHelper.INSTANCE.getOSNotificationIdFromJson(notificationIntentExtras2.getJsonData());
                    Intrinsics.checkNotNull(oSNotificationIdFromJson7);
                    c03131.L$0 = null;
                    c03131.L$1 = null;
                    c03131.L$2 = null;
                    c03131.L$3 = null;
                    c03131.L$4 = null;
                    c03131.label = 4;
                }
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e7, code lost:
    
        if (r12.addChildNotifications(r11, r13, r2) == r3) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object processToOpenIntent(Context context, Intent intent, String str, Continuation<? super NotificationIntentExtras> continuation) {
        C03141 c03141;
        JSONObject jSONObject;
        NotificationOpenedProcessor notificationOpenedProcessor;
        JSONObject jSONObject2;
        Intent intent2;
        JSONArray jSONArrayWrapInJsonArray;
        if (continuation instanceof C03141) {
            c03141 = (C03141) continuation;
            if ((c03141.label & Integer.MIN_VALUE) != 0) {
                c03141.label -= Integer.MIN_VALUE;
            } else {
                c03141 = new C03141(continuation);
            }
        } else {
            c03141 = new C03141(continuation);
        }
        Object obj = c03141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03141.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                jSONObject = new JSONObject(intent.getStringExtra(NotificationConstants.BUNDLE_KEY_ONESIGNAL_DATA));
                try {
                    if (!(context instanceof Activity)) {
                        Logging.error$default("NotificationOpenedProcessor processIntent from an non Activity context: " + context, null, 2, null);
                        intent2 = intent;
                        notificationOpenedProcessor = this;
                        jSONObject2 = jSONObject;
                        jSONObject2.put(NotificationConstants.BUNDLE_KEY_ANDROID_NOTIFICATION_ID, intent2.getIntExtra(NotificationConstants.BUNDLE_KEY_ANDROID_NOTIFICATION_ID, 0));
                        intent2.putExtra(NotificationConstants.BUNDLE_KEY_ONESIGNAL_DATA, jSONObject2.toString());
                        jSONArrayWrapInJsonArray = JSONUtils.INSTANCE.wrapInJsonArray(new JSONObject(intent2.getStringExtra(NotificationConstants.BUNDLE_KEY_ONESIGNAL_DATA)));
                        if (str != null) {
                            Intrinsics.checkNotNull(jSONArrayWrapInJsonArray);
                            c03141.L$0 = jSONArrayWrapInJsonArray;
                            c03141.L$1 = jSONObject2;
                            c03141.L$2 = null;
                            c03141.L$3 = null;
                            c03141.label = 2;
                        }
                        Intrinsics.checkNotNull(jSONArrayWrapInJsonArray);
                        Intrinsics.checkNotNull(jSONObject2);
                        return new NotificationIntentExtras(jSONArrayWrapInJsonArray, jSONObject2);
                    }
                    c03141.L$0 = this;
                    c03141.L$1 = intent;
                    c03141.L$2 = str;
                    c03141.L$3 = jSONObject;
                    c03141.label = 1;
                    Object objCanOpenNotification = this._lifecycleService.canOpenNotification((Activity) context, jSONObject, c03141);
                    if (objCanOpenNotification != coroutine_suspended) {
                        notificationOpenedProcessor = this;
                        jSONObject2 = jSONObject;
                        obj = objCanOpenNotification;
                        intent2 = intent;
                    }
                } catch (JSONException e) {
                    e = e;
                    e.printStackTrace();
                    notificationOpenedProcessor = this;
                    jSONObject2 = jSONObject;
                    jSONArrayWrapInJsonArray = null;
                }
            } catch (JSONException e2) {
                e = e2;
                jSONObject = null;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            jSONObject2 = (JSONObject) c03141.L$3;
            str = (String) c03141.L$2;
            intent2 = (Intent) c03141.L$1;
            notificationOpenedProcessor = (NotificationOpenedProcessor) c03141.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (JSONException e3) {
                e = e3;
                jSONObject = jSONObject2;
                this = notificationOpenedProcessor;
                e.printStackTrace();
                notificationOpenedProcessor = this;
                jSONObject2 = jSONObject;
                jSONArrayWrapInJsonArray = null;
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jSONObject2 = (JSONObject) c03141.L$1;
            jSONArrayWrapInJsonArray = (JSONArray) c03141.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Intrinsics.checkNotNull(jSONArrayWrapInJsonArray);
        Intrinsics.checkNotNull(jSONObject2);
        return new NotificationIntentExtras(jSONArrayWrapInJsonArray, jSONObject2);
        if (!((Boolean) obj).booleanValue()) {
            return null;
        }
        jSONObject2.put(NotificationConstants.BUNDLE_KEY_ANDROID_NOTIFICATION_ID, intent2.getIntExtra(NotificationConstants.BUNDLE_KEY_ANDROID_NOTIFICATION_ID, 0));
        intent2.putExtra(NotificationConstants.BUNDLE_KEY_ONESIGNAL_DATA, jSONObject2.toString());
        jSONArrayWrapInJsonArray = JSONUtils.INSTANCE.wrapInJsonArray(new JSONObject(intent2.getStringExtra(NotificationConstants.BUNDLE_KEY_ONESIGNAL_DATA)));
        if (str != null) {
            Intrinsics.checkNotNull(jSONArrayWrapInJsonArray);
            c03141.L$0 = jSONArrayWrapInJsonArray;
            c03141.L$1 = jSONObject2;
            c03141.L$2 = null;
            c03141.L$3 = null;
            c03141.label = 2;
        }
        Intrinsics.checkNotNull(jSONArrayWrapInJsonArray);
        Intrinsics.checkNotNull(jSONObject2);
        return new NotificationIntentExtras(jSONArrayWrapInJsonArray, jSONObject2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object addChildNotifications(JSONArray jSONArray, String str, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objListNotificationsForGroup = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objListNotificationsForGroup);
            INotificationRepository iNotificationRepository = this._dataController;
            anonymousClass1.L$0 = jSONArray;
            anonymousClass1.label = 1;
            objListNotificationsForGroup = iNotificationRepository.listNotificationsForGroup(str, anonymousClass1);
            if (objListNotificationsForGroup == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jSONArray = (JSONArray) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objListNotificationsForGroup);
        }
        Iterator it2 = ((List) objListNotificationsForGroup).iterator();
        while (it2.hasNext()) {
            jSONArray.put(new JSONObject(((INotificationRepository.NotificationData) it2.next()).getFullData()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x008b, code lost:
    
        if (r1.markAsConsumed(r8, r10, r4, r5, r6) == r0) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object markNotificationsConsumed(Context context, Intent intent, boolean z, Continuation<? super Unit> continuation) {
        C03121 c03121;
        String str;
        if (continuation instanceof C03121) {
            c03121 = (C03121) continuation;
            if ((c03121.label & Integer.MIN_VALUE) != 0) {
                c03121.label -= Integer.MIN_VALUE;
            } else {
                c03121 = new C03121(continuation);
            }
        } else {
            c03121 = new C03121(continuation);
        }
        C03121 c03122 = c03121;
        Object obj = c03122.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03122.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String stringExtra = intent.getStringExtra(FormatXml.ATOM_SUMMARY);
            c03122.L$0 = this;
            c03122.L$1 = intent;
            c03122.L$2 = stringExtra;
            c03122.Z$0 = z;
            c03122.label = 1;
            if (clearStatusBarNotifications(context, stringExtra, c03122) != coroutine_suspended) {
                str = stringExtra;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            z = c03122.Z$0;
            String str2 = (String) c03122.L$2;
            intent = (Intent) c03122.L$1;
            NotificationOpenedProcessor notificationOpenedProcessor = (NotificationOpenedProcessor) c03122.L$0;
            ResultKt.throwOnFailure(obj);
            str = str2;
            this = notificationOpenedProcessor;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        INotificationRepository iNotificationRepository = this._dataController;
        int intExtra = intent.getIntExtra(NotificationConstants.BUNDLE_KEY_ANDROID_NOTIFICATION_ID, 0);
        boolean clearGroupOnSummaryClick = this._configModelStore.getModel().getClearGroupOnSummaryClick();
        c03122.L$0 = null;
        c03122.L$1 = null;
        c03122.L$2 = null;
        c03122.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object clearStatusBarNotifications(Context context, String str, Continuation<? super Unit> continuation) {
        if (str != null) {
            Object objClearNotificationOnSummaryClick = this._summaryManager.clearNotificationOnSummaryClick(str, continuation);
            return objClearNotificationOnSummaryClick == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objClearNotificationOnSummaryClick : Unit.INSTANCE;
        }
        if (NotificationHelper.INSTANCE.getGrouplessNotifsCount(context) < 1) {
            NotificationHelper.INSTANCE.getNotificationManager(context).cancel(NotificationHelper.GROUPLESS_SUMMARY_ID);
        }
        return Unit.INSTANCE;
    }

    private final ContentValues newContentValuesWithConsumed(Intent intent) {
        ContentValues contentValues = new ContentValues();
        if (intent.getBooleanExtra(OneSignalDbContract.NotificationTable.COLUMN_NAME_DISMISSED, false)) {
            contentValues.put(OneSignalDbContract.NotificationTable.COLUMN_NAME_DISMISSED, (Integer) 1);
            return contentValues;
        }
        contentValues.put(OneSignalDbContract.NotificationTable.COLUMN_NAME_OPENED, (Integer) 1);
        return contentValues;
    }
}
