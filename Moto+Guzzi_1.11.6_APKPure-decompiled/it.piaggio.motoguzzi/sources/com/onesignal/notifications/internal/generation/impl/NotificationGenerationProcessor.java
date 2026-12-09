package com.onesignal.notifications.internal.generation.impl;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.firebase.messaging.Constants;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.JSONObjectExtensionsKt;
import com.onesignal.core.internal.application.IApplicationService;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.core.internal.database.impl.OneSignalDbContract;
import com.onesignal.core.internal.time.ITime;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.notifications.BuildConfig;
import com.onesignal.notifications.internal.Notification;
import com.onesignal.notifications.internal.NotificationReceivedEvent;
import com.onesignal.notifications.internal.NotificationWillDisplayEvent;
import com.onesignal.notifications.internal.common.NotificationConstants;
import com.onesignal.notifications.internal.common.NotificationFormatHelper;
import com.onesignal.notifications.internal.common.NotificationGenerationJob;
import com.onesignal.notifications.internal.data.INotificationRepository;
import com.onesignal.notifications.internal.display.INotificationDisplayer;
import com.onesignal.notifications.internal.generation.INotificationGenerationProcessor;
import com.onesignal.notifications.internal.lifecycle.INotificationLifecycleService;
import com.onesignal.notifications.internal.summary.INotificationSummaryManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import org.apache.commons.jexl2.parser.ParserConstants;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u0019\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0019\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001eJ)\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010#J\u0019\u0010$\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001dH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001eJ+\u0010%\u001a\u0004\u0018\u00010\u00152\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010#J9\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00152\u0006\u0010.\u001a\u00020/H\u0096@ø\u0001\u0000¢\u0006\u0002\u00100J!\u00101\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0002\u00103J\u0010\u00104\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u001dH\u0002J\u0010\u00105\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00066"}, d2 = {"Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationProcessor;", "Lcom/onesignal/notifications/internal/generation/INotificationGenerationProcessor;", "_applicationService", "Lcom/onesignal/core/internal/application/IApplicationService;", "_notificationDisplayer", "Lcom/onesignal/notifications/internal/display/INotificationDisplayer;", "_configModelStore", "Lcom/onesignal/core/internal/config/ConfigModelStore;", "_dataController", "Lcom/onesignal/notifications/internal/data/INotificationRepository;", "_notificationSummaryManager", "Lcom/onesignal/notifications/internal/summary/INotificationSummaryManager;", "_lifecycleService", "Lcom/onesignal/notifications/internal/lifecycle/INotificationLifecycleService;", "_time", "Lcom/onesignal/core/internal/time/ITime;", "(Lcom/onesignal/core/internal/application/IApplicationService;Lcom/onesignal/notifications/internal/display/INotificationDisplayer;Lcom/onesignal/core/internal/config/ConfigModelStore;Lcom/onesignal/notifications/internal/data/INotificationRepository;Lcom/onesignal/notifications/internal/summary/INotificationSummaryManager;Lcom/onesignal/notifications/internal/lifecycle/INotificationLifecycleService;Lcom/onesignal/core/internal/time/ITime;)V", "getCustomJSONObject", "Lorg/json/JSONObject;", "jsonObject", "isDuplicateNotification", "", OneSignalDbContract.NotificationTable.TABLE_NAME, "Lcom/onesignal/notifications/internal/Notification;", "(Lcom/onesignal/notifications/internal/Notification;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isNotificationWithinTTL", "markNotificationAsDismissed", "", "notifiJob", "Lcom/onesignal/notifications/internal/common/NotificationGenerationJob;", "(Lcom/onesignal/notifications/internal/common/NotificationGenerationJob;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postProcessNotification", "notificationJob", "wasOpened", "wasDisplayed", "(Lcom/onesignal/notifications/internal/common/NotificationGenerationJob;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processCollapseKey", "processHandlerResponse", "wantsToDisplay", "isRestoring", "processNotificationData", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", NotificationConstants.BUNDLE_KEY_ANDROID_NOTIFICATION_ID, "", "jsonPayload", "timestamp", "", "(Landroid/content/Context;ILorg/json/JSONObject;ZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveNotification", OneSignalDbContract.NotificationTable.COLUMN_NAME_OPENED, "(Lcom/onesignal/notifications/internal/common/NotificationGenerationJob;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldDisplayNotification", "shouldFireForegroundHandlers", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NotificationGenerationProcessor implements INotificationGenerationProcessor {
    private final IApplicationService _applicationService;
    private final ConfigModelStore _configModelStore;
    private final INotificationRepository _dataController;
    private final INotificationLifecycleService _lifecycleService;
    private final INotificationDisplayer _notificationDisplayer;
    private final INotificationSummaryManager _notificationSummaryManager;
    private final ITime _time;

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor$markNotificationAsDismissed$1, reason: invalid class name */
    /* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor", f = "NotificationGenerationProcessor.kt", i = {0, 0}, l = {302, 305}, m = "markNotificationAsDismissed", n = {"this", "notifiJob"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationGenerationProcessor.this.markNotificationAsDismissed(null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor$postProcessNotification$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor", f = "NotificationGenerationProcessor.kt", i = {0, 0, 0}, l = {228, 232, 236}, m = "postProcessNotification", n = {"this", "notificationJob", "wasDisplayed"}, s = {"L$0", "L$1", "Z$0"})
    static final class C02981 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C02981(Continuation<? super C02981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationGenerationProcessor.this.postProcessNotification(null, false, false, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor$processCollapseKey$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor", f = "NotificationGenerationProcessor.kt", i = {0}, l = {TypedValues.AttributesType.TYPE_EASING}, m = "processCollapseKey", n = {"notificationJob"}, s = {"L$0"})
    static final class C02991 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C02991(Continuation<? super C02991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationGenerationProcessor.this.processCollapseKey(null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor$processHandlerResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor", f = "NotificationGenerationProcessor.kt", i = {0, 0}, l = {169, 187, 192}, m = "processHandlerResponse", n = {"this", "notificationJob"}, s = {"L$0", "L$1"})
    static final class C03001 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C03001(Continuation<? super C03001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationGenerationProcessor.this.processHandlerResponse(null, false, false, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor$processNotificationData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor", f = "NotificationGenerationProcessor.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 7}, l = {49, ParserConstants.LETTER, 72, 93, 104, 127, 134, 140, 146}, m = "processNotificationData", n = {"this", JexlScriptEngine.CONTEXT_KEY, "jsonPayload", NotificationConstants.BUNDLE_KEY_ANDROID_NOTIFICATION_ID, "isRestoring", "timestamp", "this", JexlScriptEngine.CONTEXT_KEY, "jsonPayload", OneSignalDbContract.NotificationTable.TABLE_NAME, "isRestoring", "timestamp", "this", OneSignalDbContract.NotificationTable.TABLE_NAME, "notificationJob", "wantsToDisplay", "isRestoring", "didDisplay", "this", OneSignalDbContract.NotificationTable.TABLE_NAME, "notificationJob", "wantsToDisplay", "isRestoring", "didDisplay", "this", "notificationJob", "wantsToDisplay", "isRestoring", "didDisplay", "this", "notificationJob", "isRestoring", "didDisplay", "this", "notificationJob", "isRestoring", "isRestoring"}, s = {"L$0", "L$1", "L$2", "I$0", "Z$0", "J$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "J$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1", "Z$0", "I$0", "L$0", "L$1", "Z$0", "Z$0"})
    static final class C03011 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C03011(Continuation<? super C03011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationGenerationProcessor.this.processNotificationData(null, 0, null, false, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor$saveNotification$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor", f = "NotificationGenerationProcessor.kt", i = {}, l = {277}, m = "saveNotification", n = {}, s = {})
    static final class C03021 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C03021(Continuation<? super C03021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationGenerationProcessor.this.saveNotification(null, false, this);
        }
    }

    public NotificationGenerationProcessor(IApplicationService _applicationService, INotificationDisplayer _notificationDisplayer, ConfigModelStore _configModelStore, INotificationRepository _dataController, INotificationSummaryManager _notificationSummaryManager, INotificationLifecycleService _lifecycleService, ITime _time) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_notificationDisplayer, "_notificationDisplayer");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_dataController, "_dataController");
        Intrinsics.checkNotNullParameter(_notificationSummaryManager, "_notificationSummaryManager");
        Intrinsics.checkNotNullParameter(_lifecycleService, "_lifecycleService");
        Intrinsics.checkNotNullParameter(_time, "_time");
        this._applicationService = _applicationService;
        this._notificationDisplayer = _notificationDisplayer;
        this._configModelStore = _configModelStore;
        this._dataController = _dataController;
        this._notificationSummaryManager = _notificationSummaryManager;
        this._lifecycleService = _lifecycleService;
        this._time = _time;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02da  */
    /* JADX WARN: Code duplicated, block: B:122:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:125:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:127:0x0303  */
    /* JADX WARN: Code duplicated, block: B:128:0x0308  */
    /* JADX WARN: Code duplicated, block: B:131:0x0310 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x0313  */
    /* JADX WARN: Code duplicated, block: B:137:0x0329 A[DONT_INVERT, PHI: r0
      0x0329: PHI (r0v70 boolean) = (r0v67 boolean), (r0v67 boolean), (r0v75 boolean) binds: [B:130:0x030e, B:135:0x0326, B:13:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:138:0x032b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0343  */
    /* JADX WARN: Code duplicated, block: B:145:0x0346  */
    /* JADX WARN: Code duplicated, block: B:39:0x0128  */
    /* JADX WARN: Code duplicated, block: B:41:0x012b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0134  */
    /* JADX WARN: Code duplicated, block: B:46:0x014a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0157  */
    /* JADX WARN: Code duplicated, block: B:51:0x015a  */
    /* JADX WARN: Code duplicated, block: B:52:0x015e A[PHI: r0 r2 r5 r13 r14 r15
      0x015e: PHI (r0v5 long) = (r0v2 long), (r0v20 long) binds: [B:42:0x0132, B:51:0x015a] A[DONT_GENERATE, DONT_INLINE]
      0x015e: PHI (r2v9 com.onesignal.notifications.internal.Notification) = (r2v7 com.onesignal.notifications.internal.Notification), (r2v13 com.onesignal.notifications.internal.Notification) binds: [B:42:0x0132, B:51:0x015a] A[DONT_GENERATE, DONT_INLINE]
      0x015e: PHI (r5v5 boolean) = (r5v3 boolean), (r5v6 boolean) binds: [B:42:0x0132, B:51:0x015a] A[DONT_GENERATE, DONT_INLINE]
      0x015e: PHI (r13v6 org.json.JSONObject) = (r13v2 org.json.JSONObject), (r13v15 org.json.JSONObject) binds: [B:42:0x0132, B:51:0x015a] A[DONT_GENERATE, DONT_INLINE]
      0x015e: PHI (r14v6 android.content.Context) = (r14v2 android.content.Context), (r14v11 android.content.Context) binds: [B:42:0x0132, B:51:0x015a] A[DONT_GENERATE, DONT_INLINE]
      0x015e: PHI (r15v5 com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor) = 
      (r15v1 com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor)
      (r15v14 com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor)
     binds: [B:42:0x0132, B:51:0x015a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0212  */
    /* JADX WARN: Code duplicated, block: B:83:0x021a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0220  */
    /* JADX WARN: Code duplicated, block: B:87:0x0226  */
    /* JADX WARN: Code duplicated, block: B:95:0x0268  */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x02c6, code lost:
    
        if (r2 == r4) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x033d, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(100, r3) == r4) goto L140;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v32 */
    @Override // com.onesignal.notifications.internal.generation.INotificationGenerationProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object processNotificationData(Context context, int i, JSONObject jSONObject, boolean z, long j, Continuation<? super Unit> continuation) {
        C03011 c03011;
        int i2;
        NotificationGenerationProcessor notificationGenerationProcessor;
        Context context2;
        boolean z2;
        JSONObject jSONObject2;
        long j2;
        Notification notification;
        Object objIsDuplicateNotification;
        NotificationGenerationProcessor notificationGenerationProcessor2;
        Context context3;
        JSONObject jSONObject3;
        Notification notification2;
        NotificationGenerationJob notificationGenerationJob;
        Ref.BooleanRef booleanRef;
        Ref.BooleanRef booleanRef2;
        NotificationGenerationProcessor notificationGenerationProcessor3;
        Notification notification3;
        NotificationGenerationJob notificationGenerationJob2;
        int i3;
        int i4;
        Notification notification4;
        NotificationGenerationProcessor notificationGenerationProcessor4;
        AnonymousClass2 anonymousClass2;
        int i5;
        boolean z3;
        Ref.BooleanRef booleanRef3;
        boolean z4;
        NotificationGenerationJob notificationGenerationJob3;
        Notification notification5;
        NotificationGenerationProcessor notificationGenerationProcessor5;
        int i6;
        Boolean bool;
        boolean zBooleanValue;
        boolean z5;
        NotificationGenerationProcessor notificationGenerationProcessor6;
        int i7;
        boolean z6;
        NotificationGenerationJob notificationGenerationJob4;
        NotificationGenerationProcessor notificationGenerationProcessor7;
        Ref.BooleanRef booleanRef4;
        boolean z7;
        Ref.BooleanRef booleanRef5;
        NotificationGenerationProcessor notificationGenerationProcessor8;
        AnonymousClass3 anonymousClass3;
        int i8;
        NotificationGenerationProcessor notificationGenerationProcessor9;
        ?? BooleanValue;
        NotificationGenerationJob notificationGenerationJob5;
        NotificationGenerationProcessor notificationGenerationProcessor10;
        int i9;
        boolean z8;
        if (continuation instanceof C03011) {
            c03011 = (C03011) continuation;
            if ((c03011.label & Integer.MIN_VALUE) != 0) {
                c03011.label -= Integer.MIN_VALUE;
            } else {
                c03011 = new C03011(continuation);
            }
        } else {
            c03011 = new C03011(continuation);
        }
        Object objCanReceiveNotification = c03011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c03011.label) {
            case 0:
                ResultKt.throwOnFailure(objCanReceiveNotification);
                INotificationLifecycleService iNotificationLifecycleService = this._lifecycleService;
                c03011.L$0 = this;
                c03011.L$1 = context;
                c03011.L$2 = jSONObject;
                i2 = i;
                c03011.I$0 = i2;
                c03011.Z$0 = z;
                c03011.J$0 = j;
                c03011.label = 1;
                objCanReceiveNotification = iNotificationLifecycleService.canReceiveNotification(jSONObject, c03011);
                if (objCanReceiveNotification != coroutine_suspended) {
                    notificationGenerationProcessor = this;
                    context2 = context;
                    z2 = z;
                    jSONObject2 = jSONObject;
                    j2 = j;
                    if (!((Boolean) objCanReceiveNotification).booleanValue()) {
                        return Unit.INSTANCE;
                    }
                    notification = new Notification(null, jSONObject2, i2, notificationGenerationProcessor._time);
                    if (!z2) {
                        c03011.L$0 = notificationGenerationProcessor;
                        c03011.L$1 = context2;
                        c03011.L$2 = jSONObject2;
                        c03011.L$3 = notification;
                        c03011.Z$0 = z2;
                        c03011.J$0 = j2;
                        c03011.label = 2;
                        objIsDuplicateNotification = notificationGenerationProcessor.isDuplicateNotification(notification, c03011);
                        if (objIsDuplicateNotification != coroutine_suspended) {
                            notificationGenerationProcessor2 = notificationGenerationProcessor;
                            context3 = context2;
                            jSONObject3 = jSONObject2;
                            notification2 = notification;
                            objCanReceiveNotification = objIsDuplicateNotification;
                            if (((Boolean) objCanReceiveNotification).booleanValue()) {
                                return Unit.INSTANCE;
                            }
                            notification = notification2;
                            jSONObject2 = jSONObject3;
                            context2 = context3;
                            notificationGenerationProcessor = notificationGenerationProcessor2;
                            notificationGenerationJob = new NotificationGenerationJob(notification, jSONObject2);
                            notificationGenerationJob.setShownTimeStamp(Boxing.boxLong(j2));
                            notificationGenerationJob.setRestoring(z2);
                            booleanRef = new Ref.BooleanRef();
                            booleanRef.element = true;
                            Logging.info$default("Fire remoteNotificationReceived", null, 2, null);
                            try {
                                notification4 = notification;
                                notificationGenerationProcessor4 = notificationGenerationProcessor;
                                try {
                                    notificationGenerationProcessor3 = notificationGenerationProcessor4;
                                    booleanRef2 = booleanRef;
                                    notification3 = notification4;
                                    try {
                                        anonymousClass2 = notificationGenerationProcessor4.new AnonymousClass2(new NotificationReceivedEvent(context2, notification), booleanRef, notification4, null);
                                        c03011.L$0 = notificationGenerationProcessor3;
                                        c03011.L$1 = notification3;
                                        c03011.L$2 = notificationGenerationJob;
                                        c03011.L$3 = booleanRef2;
                                        c03011.Z$0 = z2;
                                        c03011.I$0 = 0;
                                        c03011.label = 3;
                                        if (TimeoutKt.withTimeout(30000L, anonymousClass2, c03011) != coroutine_suspended) {
                                            notificationGenerationJob2 = notificationGenerationJob;
                                            i5 = 0;
                                            z3 = z2;
                                            booleanRef3 = booleanRef2;
                                            boolean z9 = booleanRef3.element;
                                            c03011.L$0 = notificationGenerationProcessor3;
                                            c03011.L$1 = notification3;
                                            c03011.L$2 = notificationGenerationJob2;
                                            c03011.L$3 = booleanRef3;
                                            c03011.Z$0 = z3;
                                            c03011.I$0 = i5 == true ? 1 : 0;
                                            c03011.label = 4;
                                            objCanReceiveNotification = notificationGenerationProcessor3.processHandlerResponse(notificationGenerationJob2, z9, z3, c03011);
                                            if (objCanReceiveNotification != coroutine_suspended) {
                                                z4 = z3;
                                                notificationGenerationJob3 = notificationGenerationJob2;
                                                notification5 = notification3;
                                                notificationGenerationProcessor5 = notificationGenerationProcessor3;
                                                i6 = i5;
                                                bool = (Boolean) objCanReceiveNotification;
                                                if (bool == null) {
                                                    return Unit.INSTANCE;
                                                }
                                                zBooleanValue = bool.booleanValue();
                                                if (zBooleanValue) {
                                                    if (notificationGenerationProcessor5.shouldFireForegroundHandlers(notificationGenerationJob3)) {
                                                        Logging.info$default("Fire notificationWillShowInForegroundHandler", null, 2, null);
                                                        booleanRef3.element = true;
                                                        try {
                                                            booleanRef5 = booleanRef3;
                                                            notificationGenerationProcessor8 = notificationGenerationProcessor5;
                                                            try {
                                                                notificationGenerationProcessor7 = notificationGenerationProcessor8;
                                                                try {
                                                                    anonymousClass3 = notificationGenerationProcessor8.new AnonymousClass3(new NotificationWillDisplayEvent(notificationGenerationJob3.getNotification()), booleanRef5, notification5, null);
                                                                    c03011.L$0 = notificationGenerationProcessor7;
                                                                    c03011.L$1 = notificationGenerationJob3;
                                                                    c03011.L$2 = booleanRef3;
                                                                    c03011.L$3 = null;
                                                                    c03011.Z$0 = z4;
                                                                    c03011.I$0 = i6;
                                                                    c03011.label = 5;
                                                                    if (TimeoutKt.withTimeout(30000L, anonymousClass3, c03011) != coroutine_suspended) {
                                                                        boolean z10 = z4;
                                                                        booleanRef4 = booleanRef3;
                                                                        z7 = z10;
                                                                        i8 = i6;
                                                                        int i10 = i8;
                                                                        z6 = z7;
                                                                        Ref.BooleanRef booleanRef6 = booleanRef4;
                                                                        notificationGenerationJob4 = notificationGenerationJob3;
                                                                        notificationGenerationProcessor9 = notificationGenerationProcessor7;
                                                                        boolean z11 = booleanRef6.element;
                                                                        c03011.L$0 = notificationGenerationProcessor9;
                                                                        c03011.L$1 = notificationGenerationJob4;
                                                                        c03011.L$2 = null;
                                                                        c03011.L$3 = null;
                                                                        c03011.Z$0 = z6;
                                                                        c03011.I$0 = i10;
                                                                        c03011.label = 6;
                                                                        objCanReceiveNotification = notificationGenerationProcessor9.processHandlerResponse(notificationGenerationJob4, z11, z6, c03011);
                                                                        i9 = i10;
                                                                    }
                                                                } catch (TimeoutCancellationException e) {
                                                                    e = e;
                                                                    boolean z12 = z4;
                                                                    booleanRef4 = booleanRef3;
                                                                    z7 = z12;
                                                                    Logging.info("notificationWillShowInForegroundHandler timed out, continuing with wantsToDisplay=" + booleanRef4.element + '.', e);
                                                                    i8 = i6;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    boolean z13 = z4;
                                                                    booleanRef4 = booleanRef3;
                                                                    z7 = z13;
                                                                    Logging.error("notificationWillShowInForegroundHandler threw an exception. Displaying normal OneSignal notification.", th);
                                                                    i8 = i6;
                                                                }
                                                            } catch (TimeoutCancellationException e2) {
                                                                e = e2;
                                                                notificationGenerationProcessor7 = notificationGenerationProcessor8;
                                                                booleanRef3 = booleanRef5;
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                notificationGenerationProcessor7 = notificationGenerationProcessor8;
                                                                booleanRef3 = booleanRef5;
                                                            }
                                                        } catch (TimeoutCancellationException e3) {
                                                            e = e3;
                                                            notificationGenerationProcessor7 = notificationGenerationProcessor5;
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            notificationGenerationProcessor7 = notificationGenerationProcessor5;
                                                        }
                                                    } else {
                                                        notificationGenerationProcessor6 = notificationGenerationProcessor5;
                                                        i7 = i6;
                                                        z6 = z4;
                                                        notificationGenerationJob4 = notificationGenerationJob3;
                                                        if (zBooleanValue) {
                                                            INotificationDisplayer iNotificationDisplayer = notificationGenerationProcessor6._notificationDisplayer;
                                                            c03011.L$0 = notificationGenerationProcessor6;
                                                            c03011.L$1 = notificationGenerationJob4;
                                                            c03011.L$2 = null;
                                                            c03011.L$3 = null;
                                                            c03011.Z$0 = z6;
                                                            c03011.label = 7;
                                                            objCanReceiveNotification = iNotificationDisplayer.displayNotification(notificationGenerationJob4, c03011);
                                                            if (objCanReceiveNotification != coroutine_suspended) {
                                                                z5 = z6;
                                                                notificationGenerationJob5 = notificationGenerationJob4;
                                                                notificationGenerationProcessor10 = notificationGenerationProcessor6;
                                                                notificationGenerationJob3 = notificationGenerationJob5;
                                                                BooleanValue = ((Boolean) objCanReceiveNotification).booleanValue();
                                                                notificationGenerationProcessor5 = notificationGenerationProcessor10;
                                                                if (notificationGenerationJob3.getIsRestoring()) {
                                                                    z8 = BooleanValue != 0;
                                                                    c03011.L$0 = null;
                                                                    c03011.L$1 = null;
                                                                    c03011.L$2 = null;
                                                                    c03011.L$3 = null;
                                                                    c03011.Z$0 = z5;
                                                                    c03011.label = 8;
                                                                    if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                                                        if (!z5) {
                                                                            return Unit.INSTANCE;
                                                                        }
                                                                        c03011.L$0 = null;
                                                                        c03011.L$1 = null;
                                                                        c03011.L$2 = null;
                                                                        c03011.L$3 = null;
                                                                        c03011.label = 9;
                                                                    }
                                                                } else {
                                                                    if (!z5) {
                                                                        return Unit.INSTANCE;
                                                                    }
                                                                    c03011.L$0 = null;
                                                                    c03011.L$1 = null;
                                                                    c03011.L$2 = null;
                                                                    c03011.L$3 = null;
                                                                    c03011.label = 9;
                                                                }
                                                            }
                                                        } else {
                                                            z5 = z6;
                                                            BooleanValue = i7;
                                                            notificationGenerationJob3 = notificationGenerationJob4;
                                                            notificationGenerationProcessor5 = notificationGenerationProcessor6;
                                                            if (notificationGenerationJob3.getIsRestoring()) {
                                                                if (BooleanValue != 0) {
                                                                }
                                                                c03011.L$0 = null;
                                                                c03011.L$1 = null;
                                                                c03011.L$2 = null;
                                                                c03011.L$3 = null;
                                                                c03011.Z$0 = z5;
                                                                c03011.label = 8;
                                                                if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                                                    if (!z5) {
                                                                        return Unit.INSTANCE;
                                                                    }
                                                                    c03011.L$0 = null;
                                                                    c03011.L$1 = null;
                                                                    c03011.L$2 = null;
                                                                    c03011.L$3 = null;
                                                                    c03011.label = 9;
                                                                }
                                                            } else {
                                                                if (!z5) {
                                                                    return Unit.INSTANCE;
                                                                }
                                                                c03011.L$0 = null;
                                                                c03011.L$1 = null;
                                                                c03011.L$2 = null;
                                                                c03011.L$3 = null;
                                                                c03011.label = 9;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    z5 = z4;
                                                    BooleanValue = i6;
                                                    if (notificationGenerationJob3.getIsRestoring()) {
                                                        if (BooleanValue != 0) {
                                                        }
                                                        c03011.L$0 = null;
                                                        c03011.L$1 = null;
                                                        c03011.L$2 = null;
                                                        c03011.L$3 = null;
                                                        c03011.Z$0 = z5;
                                                        c03011.label = 8;
                                                        if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                                            if (!z5) {
                                                                return Unit.INSTANCE;
                                                            }
                                                            c03011.L$0 = null;
                                                            c03011.L$1 = null;
                                                            c03011.L$2 = null;
                                                            c03011.L$3 = null;
                                                            c03011.label = 9;
                                                        }
                                                    } else {
                                                        if (!z5) {
                                                            return Unit.INSTANCE;
                                                        }
                                                        c03011.L$0 = null;
                                                        c03011.L$1 = null;
                                                        c03011.L$2 = null;
                                                        c03011.L$3 = null;
                                                        c03011.label = 9;
                                                    }
                                                }
                                            }
                                        }
                                    } catch (TimeoutCancellationException e4) {
                                        e = e4;
                                        notificationGenerationJob2 = notificationGenerationJob;
                                        i4 = 0;
                                        Logging.error("remoteNotificationReceived timed out, continuing with wantsToDisplay=" + booleanRef2.element + '.', e);
                                        i5 = i4;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        notificationGenerationJob2 = notificationGenerationJob;
                                        i3 = 0;
                                        Logging.error("remoteNotificationReceived threw an exception. Displaying normal OneSignal notification.", th);
                                        i5 = i3;
                                    }
                                } catch (TimeoutCancellationException e5) {
                                    e = e5;
                                    notificationGenerationProcessor3 = notificationGenerationProcessor4;
                                    booleanRef2 = booleanRef;
                                    notification3 = notification4;
                                } catch (Throwable th5) {
                                    th = th5;
                                    notificationGenerationProcessor3 = notificationGenerationProcessor4;
                                    booleanRef2 = booleanRef;
                                    notification3 = notification4;
                                }
                            } catch (TimeoutCancellationException e6) {
                                e = e6;
                                booleanRef2 = booleanRef;
                                notificationGenerationProcessor3 = notificationGenerationProcessor;
                                notification3 = notification;
                            } catch (Throwable th6) {
                                th = th6;
                                booleanRef2 = booleanRef;
                                notificationGenerationProcessor3 = notificationGenerationProcessor;
                                notification3 = notification;
                            }
                        }
                    } else {
                        notificationGenerationJob = new NotificationGenerationJob(notification, jSONObject2);
                        notificationGenerationJob.setShownTimeStamp(Boxing.boxLong(j2));
                        notificationGenerationJob.setRestoring(z2);
                        booleanRef = new Ref.BooleanRef();
                        booleanRef.element = true;
                        Logging.info$default("Fire remoteNotificationReceived", null, 2, null);
                        notification4 = notification;
                        notificationGenerationProcessor4 = notificationGenerationProcessor;
                        notificationGenerationProcessor3 = notificationGenerationProcessor4;
                        booleanRef2 = booleanRef;
                        notification3 = notification4;
                        anonymousClass2 = notificationGenerationProcessor4.new AnonymousClass2(new NotificationReceivedEvent(context2, notification), booleanRef, notification4, null);
                        c03011.L$0 = notificationGenerationProcessor3;
                        c03011.L$1 = notification3;
                        c03011.L$2 = notificationGenerationJob;
                        c03011.L$3 = booleanRef2;
                        c03011.Z$0 = z2;
                        c03011.I$0 = 0;
                        c03011.label = 3;
                        if (TimeoutKt.withTimeout(30000L, anonymousClass2, c03011) != coroutine_suspended) {
                            notificationGenerationJob2 = notificationGenerationJob;
                            i5 = 0;
                            z3 = z2;
                            booleanRef3 = booleanRef2;
                            boolean z14 = booleanRef3.element;
                            c03011.L$0 = notificationGenerationProcessor3;
                            c03011.L$1 = notification3;
                            c03011.L$2 = notificationGenerationJob2;
                            c03011.L$3 = booleanRef3;
                            c03011.Z$0 = z3;
                            c03011.I$0 = i5 == true ? 1 : 0;
                            c03011.label = 4;
                            objCanReceiveNotification = notificationGenerationProcessor3.processHandlerResponse(notificationGenerationJob2, z14, z3, c03011);
                            if (objCanReceiveNotification != coroutine_suspended) {
                                z4 = z3;
                                notificationGenerationJob3 = notificationGenerationJob2;
                                notification5 = notification3;
                                notificationGenerationProcessor5 = notificationGenerationProcessor3;
                                i6 = i5;
                                bool = (Boolean) objCanReceiveNotification;
                                if (bool == null) {
                                    return Unit.INSTANCE;
                                }
                                zBooleanValue = bool.booleanValue();
                                if (zBooleanValue) {
                                    if (notificationGenerationProcessor5.shouldFireForegroundHandlers(notificationGenerationJob3)) {
                                        Logging.info$default("Fire notificationWillShowInForegroundHandler", null, 2, null);
                                        booleanRef3.element = true;
                                        booleanRef5 = booleanRef3;
                                        notificationGenerationProcessor8 = notificationGenerationProcessor5;
                                        notificationGenerationProcessor7 = notificationGenerationProcessor8;
                                        anonymousClass3 = notificationGenerationProcessor8.new AnonymousClass3(new NotificationWillDisplayEvent(notificationGenerationJob3.getNotification()), booleanRef5, notification5, null);
                                        c03011.L$0 = notificationGenerationProcessor7;
                                        c03011.L$1 = notificationGenerationJob3;
                                        c03011.L$2 = booleanRef3;
                                        c03011.L$3 = null;
                                        c03011.Z$0 = z4;
                                        c03011.I$0 = i6;
                                        c03011.label = 5;
                                        if (TimeoutKt.withTimeout(30000L, anonymousClass3, c03011) != coroutine_suspended) {
                                            boolean z15 = z4;
                                            booleanRef4 = booleanRef3;
                                            z7 = z15;
                                            i8 = i6;
                                            int i11 = i8;
                                            z6 = z7;
                                            Ref.BooleanRef booleanRef7 = booleanRef4;
                                            notificationGenerationJob4 = notificationGenerationJob3;
                                            notificationGenerationProcessor9 = notificationGenerationProcessor7;
                                            boolean z16 = booleanRef7.element;
                                            c03011.L$0 = notificationGenerationProcessor9;
                                            c03011.L$1 = notificationGenerationJob4;
                                            c03011.L$2 = null;
                                            c03011.L$3 = null;
                                            c03011.Z$0 = z6;
                                            c03011.I$0 = i11;
                                            c03011.label = 6;
                                            objCanReceiveNotification = notificationGenerationProcessor9.processHandlerResponse(notificationGenerationJob4, z16, z6, c03011);
                                            i9 = i11;
                                        }
                                    } else {
                                        notificationGenerationProcessor6 = notificationGenerationProcessor5;
                                        i7 = i6;
                                        z6 = z4;
                                        notificationGenerationJob4 = notificationGenerationJob3;
                                        if (zBooleanValue) {
                                            INotificationDisplayer iNotificationDisplayer2 = notificationGenerationProcessor6._notificationDisplayer;
                                            c03011.L$0 = notificationGenerationProcessor6;
                                            c03011.L$1 = notificationGenerationJob4;
                                            c03011.L$2 = null;
                                            c03011.L$3 = null;
                                            c03011.Z$0 = z6;
                                            c03011.label = 7;
                                            objCanReceiveNotification = iNotificationDisplayer2.displayNotification(notificationGenerationJob4, c03011);
                                            if (objCanReceiveNotification != coroutine_suspended) {
                                                z5 = z6;
                                                notificationGenerationJob5 = notificationGenerationJob4;
                                                notificationGenerationProcessor10 = notificationGenerationProcessor6;
                                                notificationGenerationJob3 = notificationGenerationJob5;
                                                BooleanValue = ((Boolean) objCanReceiveNotification).booleanValue();
                                                notificationGenerationProcessor5 = notificationGenerationProcessor10;
                                                if (notificationGenerationJob3.getIsRestoring()) {
                                                    if (BooleanValue != 0) {
                                                    }
                                                    c03011.L$0 = null;
                                                    c03011.L$1 = null;
                                                    c03011.L$2 = null;
                                                    c03011.L$3 = null;
                                                    c03011.Z$0 = z5;
                                                    c03011.label = 8;
                                                    if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                                        if (!z5) {
                                                            return Unit.INSTANCE;
                                                        }
                                                        c03011.L$0 = null;
                                                        c03011.L$1 = null;
                                                        c03011.L$2 = null;
                                                        c03011.L$3 = null;
                                                        c03011.label = 9;
                                                    }
                                                } else {
                                                    if (!z5) {
                                                        return Unit.INSTANCE;
                                                    }
                                                    c03011.L$0 = null;
                                                    c03011.L$1 = null;
                                                    c03011.L$2 = null;
                                                    c03011.L$3 = null;
                                                    c03011.label = 9;
                                                }
                                            }
                                        } else {
                                            z5 = z6;
                                            BooleanValue = i7;
                                            notificationGenerationJob3 = notificationGenerationJob4;
                                            notificationGenerationProcessor5 = notificationGenerationProcessor6;
                                            if (notificationGenerationJob3.getIsRestoring()) {
                                                if (BooleanValue != 0) {
                                                }
                                                c03011.L$0 = null;
                                                c03011.L$1 = null;
                                                c03011.L$2 = null;
                                                c03011.L$3 = null;
                                                c03011.Z$0 = z5;
                                                c03011.label = 8;
                                                if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                                    if (!z5) {
                                                        return Unit.INSTANCE;
                                                    }
                                                    c03011.L$0 = null;
                                                    c03011.L$1 = null;
                                                    c03011.L$2 = null;
                                                    c03011.L$3 = null;
                                                    c03011.label = 9;
                                                }
                                            } else {
                                                if (!z5) {
                                                    return Unit.INSTANCE;
                                                }
                                                c03011.L$0 = null;
                                                c03011.L$1 = null;
                                                c03011.L$2 = null;
                                                c03011.L$3 = null;
                                                c03011.label = 9;
                                            }
                                        }
                                    }
                                } else {
                                    z5 = z4;
                                    BooleanValue = i6;
                                    if (notificationGenerationJob3.getIsRestoring()) {
                                        if (BooleanValue != 0) {
                                        }
                                        c03011.L$0 = null;
                                        c03011.L$1 = null;
                                        c03011.L$2 = null;
                                        c03011.L$3 = null;
                                        c03011.Z$0 = z5;
                                        c03011.label = 8;
                                        if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                            if (!z5) {
                                                return Unit.INSTANCE;
                                            }
                                            c03011.L$0 = null;
                                            c03011.L$1 = null;
                                            c03011.L$2 = null;
                                            c03011.L$3 = null;
                                            c03011.label = 9;
                                        }
                                    } else {
                                        if (!z5) {
                                            return Unit.INSTANCE;
                                        }
                                        c03011.L$0 = null;
                                        c03011.L$1 = null;
                                        c03011.L$2 = null;
                                        c03011.L$3 = null;
                                        c03011.label = 9;
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 1:
                j2 = c03011.J$0;
                z2 = c03011.Z$0;
                i2 = c03011.I$0;
                jSONObject2 = (JSONObject) c03011.L$2;
                context2 = (Context) c03011.L$1;
                notificationGenerationProcessor = (NotificationGenerationProcessor) c03011.L$0;
                ResultKt.throwOnFailure(objCanReceiveNotification);
                if (!((Boolean) objCanReceiveNotification).booleanValue()) {
                    return Unit.INSTANCE;
                }
                notification = new Notification(null, jSONObject2, i2, notificationGenerationProcessor._time);
                if (!z2) {
                    c03011.L$0 = notificationGenerationProcessor;
                    c03011.L$1 = context2;
                    c03011.L$2 = jSONObject2;
                    c03011.L$3 = notification;
                    c03011.Z$0 = z2;
                    c03011.J$0 = j2;
                    c03011.label = 2;
                    objIsDuplicateNotification = notificationGenerationProcessor.isDuplicateNotification(notification, c03011);
                    if (objIsDuplicateNotification != coroutine_suspended) {
                        notificationGenerationProcessor2 = notificationGenerationProcessor;
                        context3 = context2;
                        jSONObject3 = jSONObject2;
                        notification2 = notification;
                        objCanReceiveNotification = objIsDuplicateNotification;
                        if (((Boolean) objCanReceiveNotification).booleanValue()) {
                            return Unit.INSTANCE;
                        }
                        notification = notification2;
                        jSONObject2 = jSONObject3;
                        context2 = context3;
                        notificationGenerationProcessor = notificationGenerationProcessor2;
                        notificationGenerationJob = new NotificationGenerationJob(notification, jSONObject2);
                        notificationGenerationJob.setShownTimeStamp(Boxing.boxLong(j2));
                        notificationGenerationJob.setRestoring(z2);
                        booleanRef = new Ref.BooleanRef();
                        booleanRef.element = true;
                        Logging.info$default("Fire remoteNotificationReceived", null, 2, null);
                        notification4 = notification;
                        notificationGenerationProcessor4 = notificationGenerationProcessor;
                        notificationGenerationProcessor3 = notificationGenerationProcessor4;
                        booleanRef2 = booleanRef;
                        notification3 = notification4;
                        anonymousClass2 = notificationGenerationProcessor4.new AnonymousClass2(new NotificationReceivedEvent(context2, notification), booleanRef, notification4, null);
                        c03011.L$0 = notificationGenerationProcessor3;
                        c03011.L$1 = notification3;
                        c03011.L$2 = notificationGenerationJob;
                        c03011.L$3 = booleanRef2;
                        c03011.Z$0 = z2;
                        c03011.I$0 = 0;
                        c03011.label = 3;
                        if (TimeoutKt.withTimeout(30000L, anonymousClass2, c03011) != coroutine_suspended) {
                            notificationGenerationJob2 = notificationGenerationJob;
                            i5 = 0;
                            z3 = z2;
                            booleanRef3 = booleanRef2;
                            boolean z17 = booleanRef3.element;
                            c03011.L$0 = notificationGenerationProcessor3;
                            c03011.L$1 = notification3;
                            c03011.L$2 = notificationGenerationJob2;
                            c03011.L$3 = booleanRef3;
                            c03011.Z$0 = z3;
                            c03011.I$0 = i5 == true ? 1 : 0;
                            c03011.label = 4;
                            objCanReceiveNotification = notificationGenerationProcessor3.processHandlerResponse(notificationGenerationJob2, z17, z3, c03011);
                            if (objCanReceiveNotification != coroutine_suspended) {
                                z4 = z3;
                                notificationGenerationJob3 = notificationGenerationJob2;
                                notification5 = notification3;
                                notificationGenerationProcessor5 = notificationGenerationProcessor3;
                                i6 = i5;
                                bool = (Boolean) objCanReceiveNotification;
                                if (bool == null) {
                                    return Unit.INSTANCE;
                                }
                                zBooleanValue = bool.booleanValue();
                                if (zBooleanValue) {
                                    if (notificationGenerationProcessor5.shouldFireForegroundHandlers(notificationGenerationJob3)) {
                                        Logging.info$default("Fire notificationWillShowInForegroundHandler", null, 2, null);
                                        booleanRef3.element = true;
                                        booleanRef5 = booleanRef3;
                                        notificationGenerationProcessor8 = notificationGenerationProcessor5;
                                        notificationGenerationProcessor7 = notificationGenerationProcessor8;
                                        anonymousClass3 = notificationGenerationProcessor8.new AnonymousClass3(new NotificationWillDisplayEvent(notificationGenerationJob3.getNotification()), booleanRef5, notification5, null);
                                        c03011.L$0 = notificationGenerationProcessor7;
                                        c03011.L$1 = notificationGenerationJob3;
                                        c03011.L$2 = booleanRef3;
                                        c03011.L$3 = null;
                                        c03011.Z$0 = z4;
                                        c03011.I$0 = i6;
                                        c03011.label = 5;
                                        if (TimeoutKt.withTimeout(30000L, anonymousClass3, c03011) != coroutine_suspended) {
                                            boolean z18 = z4;
                                            booleanRef4 = booleanRef3;
                                            z7 = z18;
                                            i8 = i6;
                                            int i12 = i8;
                                            z6 = z7;
                                            Ref.BooleanRef booleanRef8 = booleanRef4;
                                            notificationGenerationJob4 = notificationGenerationJob3;
                                            notificationGenerationProcessor9 = notificationGenerationProcessor7;
                                            boolean z19 = booleanRef8.element;
                                            c03011.L$0 = notificationGenerationProcessor9;
                                            c03011.L$1 = notificationGenerationJob4;
                                            c03011.L$2 = null;
                                            c03011.L$3 = null;
                                            c03011.Z$0 = z6;
                                            c03011.I$0 = i12;
                                            c03011.label = 6;
                                            objCanReceiveNotification = notificationGenerationProcessor9.processHandlerResponse(notificationGenerationJob4, z19, z6, c03011);
                                            i9 = i12;
                                        }
                                    } else {
                                        notificationGenerationProcessor6 = notificationGenerationProcessor5;
                                        i7 = i6;
                                        z6 = z4;
                                        notificationGenerationJob4 = notificationGenerationJob3;
                                        if (zBooleanValue) {
                                            INotificationDisplayer iNotificationDisplayer3 = notificationGenerationProcessor6._notificationDisplayer;
                                            c03011.L$0 = notificationGenerationProcessor6;
                                            c03011.L$1 = notificationGenerationJob4;
                                            c03011.L$2 = null;
                                            c03011.L$3 = null;
                                            c03011.Z$0 = z6;
                                            c03011.label = 7;
                                            objCanReceiveNotification = iNotificationDisplayer3.displayNotification(notificationGenerationJob4, c03011);
                                            if (objCanReceiveNotification != coroutine_suspended) {
                                                z5 = z6;
                                                notificationGenerationJob5 = notificationGenerationJob4;
                                                notificationGenerationProcessor10 = notificationGenerationProcessor6;
                                                notificationGenerationJob3 = notificationGenerationJob5;
                                                BooleanValue = ((Boolean) objCanReceiveNotification).booleanValue();
                                                notificationGenerationProcessor5 = notificationGenerationProcessor10;
                                                if (notificationGenerationJob3.getIsRestoring()) {
                                                    if (BooleanValue != 0) {
                                                    }
                                                    c03011.L$0 = null;
                                                    c03011.L$1 = null;
                                                    c03011.L$2 = null;
                                                    c03011.L$3 = null;
                                                    c03011.Z$0 = z5;
                                                    c03011.label = 8;
                                                    if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                                        if (!z5) {
                                                            return Unit.INSTANCE;
                                                        }
                                                        c03011.L$0 = null;
                                                        c03011.L$1 = null;
                                                        c03011.L$2 = null;
                                                        c03011.L$3 = null;
                                                        c03011.label = 9;
                                                    }
                                                } else {
                                                    if (!z5) {
                                                        return Unit.INSTANCE;
                                                    }
                                                    c03011.L$0 = null;
                                                    c03011.L$1 = null;
                                                    c03011.L$2 = null;
                                                    c03011.L$3 = null;
                                                    c03011.label = 9;
                                                }
                                            }
                                        } else {
                                            z5 = z6;
                                            BooleanValue = i7;
                                            notificationGenerationJob3 = notificationGenerationJob4;
                                            notificationGenerationProcessor5 = notificationGenerationProcessor6;
                                            if (notificationGenerationJob3.getIsRestoring()) {
                                                if (BooleanValue != 0) {
                                                }
                                                c03011.L$0 = null;
                                                c03011.L$1 = null;
                                                c03011.L$2 = null;
                                                c03011.L$3 = null;
                                                c03011.Z$0 = z5;
                                                c03011.label = 8;
                                                if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                                    if (!z5) {
                                                        return Unit.INSTANCE;
                                                    }
                                                    c03011.L$0 = null;
                                                    c03011.L$1 = null;
                                                    c03011.L$2 = null;
                                                    c03011.L$3 = null;
                                                    c03011.label = 9;
                                                }
                                            } else {
                                                if (!z5) {
                                                    return Unit.INSTANCE;
                                                }
                                                c03011.L$0 = null;
                                                c03011.L$1 = null;
                                                c03011.L$2 = null;
                                                c03011.L$3 = null;
                                                c03011.label = 9;
                                            }
                                        }
                                    }
                                } else {
                                    z5 = z4;
                                    BooleanValue = i6;
                                    if (notificationGenerationJob3.getIsRestoring()) {
                                        if (BooleanValue != 0) {
                                        }
                                        c03011.L$0 = null;
                                        c03011.L$1 = null;
                                        c03011.L$2 = null;
                                        c03011.L$3 = null;
                                        c03011.Z$0 = z5;
                                        c03011.label = 8;
                                        if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                            if (!z5) {
                                                return Unit.INSTANCE;
                                            }
                                            c03011.L$0 = null;
                                            c03011.L$1 = null;
                                            c03011.L$2 = null;
                                            c03011.L$3 = null;
                                            c03011.label = 9;
                                        }
                                    } else {
                                        if (!z5) {
                                            return Unit.INSTANCE;
                                        }
                                        c03011.L$0 = null;
                                        c03011.L$1 = null;
                                        c03011.L$2 = null;
                                        c03011.L$3 = null;
                                        c03011.label = 9;
                                    }
                                }
                            }
                        }
                    }
                    break;
                } else {
                    notificationGenerationJob = new NotificationGenerationJob(notification, jSONObject2);
                    notificationGenerationJob.setShownTimeStamp(Boxing.boxLong(j2));
                    notificationGenerationJob.setRestoring(z2);
                    booleanRef = new Ref.BooleanRef();
                    booleanRef.element = true;
                    Logging.info$default("Fire remoteNotificationReceived", null, 2, null);
                    notification4 = notification;
                    notificationGenerationProcessor4 = notificationGenerationProcessor;
                    notificationGenerationProcessor3 = notificationGenerationProcessor4;
                    booleanRef2 = booleanRef;
                    notification3 = notification4;
                    anonymousClass2 = notificationGenerationProcessor4.new AnonymousClass2(new NotificationReceivedEvent(context2, notification), booleanRef, notification4, null);
                    c03011.L$0 = notificationGenerationProcessor3;
                    c03011.L$1 = notification3;
                    c03011.L$2 = notificationGenerationJob;
                    c03011.L$3 = booleanRef2;
                    c03011.Z$0 = z2;
                    c03011.I$0 = 0;
                    c03011.label = 3;
                    if (TimeoutKt.withTimeout(30000L, anonymousClass2, c03011) != coroutine_suspended) {
                        notificationGenerationJob2 = notificationGenerationJob;
                        i5 = 0;
                        z3 = z2;
                        booleanRef3 = booleanRef2;
                        boolean z110 = booleanRef3.element;
                        c03011.L$0 = notificationGenerationProcessor3;
                        c03011.L$1 = notification3;
                        c03011.L$2 = notificationGenerationJob2;
                        c03011.L$3 = booleanRef3;
                        c03011.Z$0 = z3;
                        c03011.I$0 = i5 == true ? 1 : 0;
                        c03011.label = 4;
                        objCanReceiveNotification = notificationGenerationProcessor3.processHandlerResponse(notificationGenerationJob2, z110, z3, c03011);
                        if (objCanReceiveNotification != coroutine_suspended) {
                            z4 = z3;
                            notificationGenerationJob3 = notificationGenerationJob2;
                            notification5 = notification3;
                            notificationGenerationProcessor5 = notificationGenerationProcessor3;
                            i6 = i5;
                            bool = (Boolean) objCanReceiveNotification;
                            if (bool == null) {
                                return Unit.INSTANCE;
                            }
                            zBooleanValue = bool.booleanValue();
                            if (zBooleanValue) {
                                if (notificationGenerationProcessor5.shouldFireForegroundHandlers(notificationGenerationJob3)) {
                                    Logging.info$default("Fire notificationWillShowInForegroundHandler", null, 2, null);
                                    booleanRef3.element = true;
                                    booleanRef5 = booleanRef3;
                                    notificationGenerationProcessor8 = notificationGenerationProcessor5;
                                    notificationGenerationProcessor7 = notificationGenerationProcessor8;
                                    anonymousClass3 = notificationGenerationProcessor8.new AnonymousClass3(new NotificationWillDisplayEvent(notificationGenerationJob3.getNotification()), booleanRef5, notification5, null);
                                    c03011.L$0 = notificationGenerationProcessor7;
                                    c03011.L$1 = notificationGenerationJob3;
                                    c03011.L$2 = booleanRef3;
                                    c03011.L$3 = null;
                                    c03011.Z$0 = z4;
                                    c03011.I$0 = i6;
                                    c03011.label = 5;
                                    if (TimeoutKt.withTimeout(30000L, anonymousClass3, c03011) != coroutine_suspended) {
                                        boolean z111 = z4;
                                        booleanRef4 = booleanRef3;
                                        z7 = z111;
                                        i8 = i6;
                                        int i13 = i8;
                                        z6 = z7;
                                        Ref.BooleanRef booleanRef9 = booleanRef4;
                                        notificationGenerationJob4 = notificationGenerationJob3;
                                        notificationGenerationProcessor9 = notificationGenerationProcessor7;
                                        boolean z112 = booleanRef9.element;
                                        c03011.L$0 = notificationGenerationProcessor9;
                                        c03011.L$1 = notificationGenerationJob4;
                                        c03011.L$2 = null;
                                        c03011.L$3 = null;
                                        c03011.Z$0 = z6;
                                        c03011.I$0 = i13;
                                        c03011.label = 6;
                                        objCanReceiveNotification = notificationGenerationProcessor9.processHandlerResponse(notificationGenerationJob4, z112, z6, c03011);
                                        i9 = i13;
                                    }
                                } else {
                                    notificationGenerationProcessor6 = notificationGenerationProcessor5;
                                    i7 = i6;
                                    z6 = z4;
                                    notificationGenerationJob4 = notificationGenerationJob3;
                                    if (zBooleanValue) {
                                        INotificationDisplayer iNotificationDisplayer4 = notificationGenerationProcessor6._notificationDisplayer;
                                        c03011.L$0 = notificationGenerationProcessor6;
                                        c03011.L$1 = notificationGenerationJob4;
                                        c03011.L$2 = null;
                                        c03011.L$3 = null;
                                        c03011.Z$0 = z6;
                                        c03011.label = 7;
                                        objCanReceiveNotification = iNotificationDisplayer4.displayNotification(notificationGenerationJob4, c03011);
                                        if (objCanReceiveNotification != coroutine_suspended) {
                                            z5 = z6;
                                            notificationGenerationJob5 = notificationGenerationJob4;
                                            notificationGenerationProcessor10 = notificationGenerationProcessor6;
                                            notificationGenerationJob3 = notificationGenerationJob5;
                                            BooleanValue = ((Boolean) objCanReceiveNotification).booleanValue();
                                            notificationGenerationProcessor5 = notificationGenerationProcessor10;
                                            if (notificationGenerationJob3.getIsRestoring()) {
                                                if (BooleanValue != 0) {
                                                }
                                                c03011.L$0 = null;
                                                c03011.L$1 = null;
                                                c03011.L$2 = null;
                                                c03011.L$3 = null;
                                                c03011.Z$0 = z5;
                                                c03011.label = 8;
                                                if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                                    if (!z5) {
                                                        return Unit.INSTANCE;
                                                    }
                                                    c03011.L$0 = null;
                                                    c03011.L$1 = null;
                                                    c03011.L$2 = null;
                                                    c03011.L$3 = null;
                                                    c03011.label = 9;
                                                }
                                            } else {
                                                if (!z5) {
                                                    return Unit.INSTANCE;
                                                }
                                                c03011.L$0 = null;
                                                c03011.L$1 = null;
                                                c03011.L$2 = null;
                                                c03011.L$3 = null;
                                                c03011.label = 9;
                                            }
                                        }
                                    } else {
                                        z5 = z6;
                                        BooleanValue = i7;
                                        notificationGenerationJob3 = notificationGenerationJob4;
                                        notificationGenerationProcessor5 = notificationGenerationProcessor6;
                                        if (notificationGenerationJob3.getIsRestoring()) {
                                            if (BooleanValue != 0) {
                                            }
                                            c03011.L$0 = null;
                                            c03011.L$1 = null;
                                            c03011.L$2 = null;
                                            c03011.L$3 = null;
                                            c03011.Z$0 = z5;
                                            c03011.label = 8;
                                            if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                                if (!z5) {
                                                    return Unit.INSTANCE;
                                                }
                                                c03011.L$0 = null;
                                                c03011.L$1 = null;
                                                c03011.L$2 = null;
                                                c03011.L$3 = null;
                                                c03011.label = 9;
                                            }
                                        } else {
                                            if (!z5) {
                                                return Unit.INSTANCE;
                                            }
                                            c03011.L$0 = null;
                                            c03011.L$1 = null;
                                            c03011.L$2 = null;
                                            c03011.L$3 = null;
                                            c03011.label = 9;
                                        }
                                    }
                                }
                            } else {
                                z5 = z4;
                                BooleanValue = i6;
                                if (notificationGenerationJob3.getIsRestoring()) {
                                    if (BooleanValue != 0) {
                                    }
                                    c03011.L$0 = null;
                                    c03011.L$1 = null;
                                    c03011.L$2 = null;
                                    c03011.L$3 = null;
                                    c03011.Z$0 = z5;
                                    c03011.label = 8;
                                    if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                        if (!z5) {
                                            return Unit.INSTANCE;
                                        }
                                        c03011.L$0 = null;
                                        c03011.L$1 = null;
                                        c03011.L$2 = null;
                                        c03011.L$3 = null;
                                        c03011.label = 9;
                                    }
                                } else {
                                    if (!z5) {
                                        return Unit.INSTANCE;
                                    }
                                    c03011.L$0 = null;
                                    c03011.L$1 = null;
                                    c03011.L$2 = null;
                                    c03011.L$3 = null;
                                    c03011.label = 9;
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 2:
                j2 = c03011.J$0;
                z2 = c03011.Z$0;
                notification2 = (Notification) c03011.L$3;
                jSONObject3 = (JSONObject) c03011.L$2;
                context3 = (Context) c03011.L$1;
                notificationGenerationProcessor2 = (NotificationGenerationProcessor) c03011.L$0;
                ResultKt.throwOnFailure(objCanReceiveNotification);
                if (((Boolean) objCanReceiveNotification).booleanValue()) {
                    return Unit.INSTANCE;
                }
                notification = notification2;
                jSONObject2 = jSONObject3;
                context2 = context3;
                notificationGenerationProcessor = notificationGenerationProcessor2;
                notificationGenerationJob = new NotificationGenerationJob(notification, jSONObject2);
                notificationGenerationJob.setShownTimeStamp(Boxing.boxLong(j2));
                notificationGenerationJob.setRestoring(z2);
                booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                Logging.info$default("Fire remoteNotificationReceived", null, 2, null);
                notification4 = notification;
                notificationGenerationProcessor4 = notificationGenerationProcessor;
                notificationGenerationProcessor3 = notificationGenerationProcessor4;
                booleanRef2 = booleanRef;
                notification3 = notification4;
                anonymousClass2 = notificationGenerationProcessor4.new AnonymousClass2(new NotificationReceivedEvent(context2, notification), booleanRef, notification4, null);
                c03011.L$0 = notificationGenerationProcessor3;
                c03011.L$1 = notification3;
                c03011.L$2 = notificationGenerationJob;
                c03011.L$3 = booleanRef2;
                c03011.Z$0 = z2;
                c03011.I$0 = 0;
                c03011.label = 3;
                if (TimeoutKt.withTimeout(30000L, anonymousClass2, c03011) != coroutine_suspended) {
                    notificationGenerationJob2 = notificationGenerationJob;
                    i5 = 0;
                    z3 = z2;
                    booleanRef3 = booleanRef2;
                    boolean z113 = booleanRef3.element;
                    c03011.L$0 = notificationGenerationProcessor3;
                    c03011.L$1 = notification3;
                    c03011.L$2 = notificationGenerationJob2;
                    c03011.L$3 = booleanRef3;
                    c03011.Z$0 = z3;
                    c03011.I$0 = i5 == true ? 1 : 0;
                    c03011.label = 4;
                    objCanReceiveNotification = notificationGenerationProcessor3.processHandlerResponse(notificationGenerationJob2, z113, z3, c03011);
                    if (objCanReceiveNotification != coroutine_suspended) {
                        z4 = z3;
                        notificationGenerationJob3 = notificationGenerationJob2;
                        notification5 = notification3;
                        notificationGenerationProcessor5 = notificationGenerationProcessor3;
                        i6 = i5;
                        bool = (Boolean) objCanReceiveNotification;
                        if (bool == null) {
                            return Unit.INSTANCE;
                        }
                        zBooleanValue = bool.booleanValue();
                        if (zBooleanValue) {
                            if (notificationGenerationProcessor5.shouldFireForegroundHandlers(notificationGenerationJob3)) {
                                Logging.info$default("Fire notificationWillShowInForegroundHandler", null, 2, null);
                                booleanRef3.element = true;
                                booleanRef5 = booleanRef3;
                                notificationGenerationProcessor8 = notificationGenerationProcessor5;
                                notificationGenerationProcessor7 = notificationGenerationProcessor8;
                                anonymousClass3 = notificationGenerationProcessor8.new AnonymousClass3(new NotificationWillDisplayEvent(notificationGenerationJob3.getNotification()), booleanRef5, notification5, null);
                                c03011.L$0 = notificationGenerationProcessor7;
                                c03011.L$1 = notificationGenerationJob3;
                                c03011.L$2 = booleanRef3;
                                c03011.L$3 = null;
                                c03011.Z$0 = z4;
                                c03011.I$0 = i6;
                                c03011.label = 5;
                                if (TimeoutKt.withTimeout(30000L, anonymousClass3, c03011) != coroutine_suspended) {
                                    boolean z114 = z4;
                                    booleanRef4 = booleanRef3;
                                    z7 = z114;
                                    i8 = i6;
                                    int i14 = i8;
                                    z6 = z7;
                                    Ref.BooleanRef booleanRef10 = booleanRef4;
                                    notificationGenerationJob4 = notificationGenerationJob3;
                                    notificationGenerationProcessor9 = notificationGenerationProcessor7;
                                    boolean z115 = booleanRef10.element;
                                    c03011.L$0 = notificationGenerationProcessor9;
                                    c03011.L$1 = notificationGenerationJob4;
                                    c03011.L$2 = null;
                                    c03011.L$3 = null;
                                    c03011.Z$0 = z6;
                                    c03011.I$0 = i14;
                                    c03011.label = 6;
                                    objCanReceiveNotification = notificationGenerationProcessor9.processHandlerResponse(notificationGenerationJob4, z115, z6, c03011);
                                    i9 = i14;
                                }
                            } else {
                                notificationGenerationProcessor6 = notificationGenerationProcessor5;
                                i7 = i6;
                                z6 = z4;
                                notificationGenerationJob4 = notificationGenerationJob3;
                                if (zBooleanValue) {
                                    INotificationDisplayer iNotificationDisplayer5 = notificationGenerationProcessor6._notificationDisplayer;
                                    c03011.L$0 = notificationGenerationProcessor6;
                                    c03011.L$1 = notificationGenerationJob4;
                                    c03011.L$2 = null;
                                    c03011.L$3 = null;
                                    c03011.Z$0 = z6;
                                    c03011.label = 7;
                                    objCanReceiveNotification = iNotificationDisplayer5.displayNotification(notificationGenerationJob4, c03011);
                                    if (objCanReceiveNotification != coroutine_suspended) {
                                        z5 = z6;
                                        notificationGenerationJob5 = notificationGenerationJob4;
                                        notificationGenerationProcessor10 = notificationGenerationProcessor6;
                                        notificationGenerationJob3 = notificationGenerationJob5;
                                        BooleanValue = ((Boolean) objCanReceiveNotification).booleanValue();
                                        notificationGenerationProcessor5 = notificationGenerationProcessor10;
                                        if (notificationGenerationJob3.getIsRestoring()) {
                                            if (BooleanValue != 0) {
                                            }
                                            c03011.L$0 = null;
                                            c03011.L$1 = null;
                                            c03011.L$2 = null;
                                            c03011.L$3 = null;
                                            c03011.Z$0 = z5;
                                            c03011.label = 8;
                                            if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                                if (!z5) {
                                                    return Unit.INSTANCE;
                                                }
                                                c03011.L$0 = null;
                                                c03011.L$1 = null;
                                                c03011.L$2 = null;
                                                c03011.L$3 = null;
                                                c03011.label = 9;
                                            }
                                        } else {
                                            if (!z5) {
                                                return Unit.INSTANCE;
                                            }
                                            c03011.L$0 = null;
                                            c03011.L$1 = null;
                                            c03011.L$2 = null;
                                            c03011.L$3 = null;
                                            c03011.label = 9;
                                        }
                                    }
                                } else {
                                    z5 = z6;
                                    BooleanValue = i7;
                                    notificationGenerationJob3 = notificationGenerationJob4;
                                    notificationGenerationProcessor5 = notificationGenerationProcessor6;
                                    if (notificationGenerationJob3.getIsRestoring()) {
                                        if (BooleanValue != 0) {
                                        }
                                        c03011.L$0 = null;
                                        c03011.L$1 = null;
                                        c03011.L$2 = null;
                                        c03011.L$3 = null;
                                        c03011.Z$0 = z5;
                                        c03011.label = 8;
                                        if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                            if (!z5) {
                                                return Unit.INSTANCE;
                                            }
                                            c03011.L$0 = null;
                                            c03011.L$1 = null;
                                            c03011.L$2 = null;
                                            c03011.L$3 = null;
                                            c03011.label = 9;
                                        }
                                    } else {
                                        if (!z5) {
                                            return Unit.INSTANCE;
                                        }
                                        c03011.L$0 = null;
                                        c03011.L$1 = null;
                                        c03011.L$2 = null;
                                        c03011.L$3 = null;
                                        c03011.label = 9;
                                    }
                                }
                            }
                        } else {
                            z5 = z4;
                            BooleanValue = i6;
                            if (notificationGenerationJob3.getIsRestoring()) {
                                if (BooleanValue != 0) {
                                }
                                c03011.L$0 = null;
                                c03011.L$1 = null;
                                c03011.L$2 = null;
                                c03011.L$3 = null;
                                c03011.Z$0 = z5;
                                c03011.label = 8;
                                if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                    if (!z5) {
                                        return Unit.INSTANCE;
                                    }
                                    c03011.L$0 = null;
                                    c03011.L$1 = null;
                                    c03011.L$2 = null;
                                    c03011.L$3 = null;
                                    c03011.label = 9;
                                }
                            } else {
                                if (!z5) {
                                    return Unit.INSTANCE;
                                }
                                c03011.L$0 = null;
                                c03011.L$1 = null;
                                c03011.L$2 = null;
                                c03011.L$3 = null;
                                c03011.label = 9;
                            }
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 3:
                int i15 = c03011.I$0;
                z2 = c03011.Z$0;
                booleanRef2 = (Ref.BooleanRef) c03011.L$3;
                notificationGenerationJob2 = (NotificationGenerationJob) c03011.L$2;
                notification3 = (Notification) c03011.L$1;
                NotificationGenerationProcessor notificationGenerationProcessor11 = (NotificationGenerationProcessor) c03011.L$0;
                try {
                    ResultKt.throwOnFailure(objCanReceiveNotification);
                    notificationGenerationProcessor3 = notificationGenerationProcessor11;
                    i5 = i15;
                } catch (TimeoutCancellationException e7) {
                    e = e7;
                    notificationGenerationProcessor3 = notificationGenerationProcessor11;
                    i4 = i15;
                    Logging.error("remoteNotificationReceived timed out, continuing with wantsToDisplay=" + booleanRef2.element + '.', e);
                    i5 = i4;
                } catch (Throwable th7) {
                    th = th7;
                    notificationGenerationProcessor3 = notificationGenerationProcessor11;
                    i3 = i15;
                    Logging.error("remoteNotificationReceived threw an exception. Displaying normal OneSignal notification.", th);
                    i5 = i3;
                }
                z3 = z2;
                booleanRef3 = booleanRef2;
                boolean z116 = booleanRef3.element;
                c03011.L$0 = notificationGenerationProcessor3;
                c03011.L$1 = notification3;
                c03011.L$2 = notificationGenerationJob2;
                c03011.L$3 = booleanRef3;
                c03011.Z$0 = z3;
                c03011.I$0 = i5 == true ? 1 : 0;
                c03011.label = 4;
                objCanReceiveNotification = notificationGenerationProcessor3.processHandlerResponse(notificationGenerationJob2, z116, z3, c03011);
                if (objCanReceiveNotification != coroutine_suspended) {
                    z4 = z3;
                    notificationGenerationJob3 = notificationGenerationJob2;
                    notification5 = notification3;
                    notificationGenerationProcessor5 = notificationGenerationProcessor3;
                    i6 = i5;
                    bool = (Boolean) objCanReceiveNotification;
                    if (bool == null) {
                        return Unit.INSTANCE;
                    }
                    zBooleanValue = bool.booleanValue();
                    if (zBooleanValue) {
                        if (notificationGenerationProcessor5.shouldFireForegroundHandlers(notificationGenerationJob3)) {
                            Logging.info$default("Fire notificationWillShowInForegroundHandler", null, 2, null);
                            booleanRef3.element = true;
                            booleanRef5 = booleanRef3;
                            notificationGenerationProcessor8 = notificationGenerationProcessor5;
                            notificationGenerationProcessor7 = notificationGenerationProcessor8;
                            anonymousClass3 = notificationGenerationProcessor8.new AnonymousClass3(new NotificationWillDisplayEvent(notificationGenerationJob3.getNotification()), booleanRef5, notification5, null);
                            c03011.L$0 = notificationGenerationProcessor7;
                            c03011.L$1 = notificationGenerationJob3;
                            c03011.L$2 = booleanRef3;
                            c03011.L$3 = null;
                            c03011.Z$0 = z4;
                            c03011.I$0 = i6;
                            c03011.label = 5;
                            if (TimeoutKt.withTimeout(30000L, anonymousClass3, c03011) != coroutine_suspended) {
                                boolean z117 = z4;
                                booleanRef4 = booleanRef3;
                                z7 = z117;
                                i8 = i6;
                                int i16 = i8;
                                z6 = z7;
                                Ref.BooleanRef booleanRef11 = booleanRef4;
                                notificationGenerationJob4 = notificationGenerationJob3;
                                notificationGenerationProcessor9 = notificationGenerationProcessor7;
                                boolean z118 = booleanRef11.element;
                                c03011.L$0 = notificationGenerationProcessor9;
                                c03011.L$1 = notificationGenerationJob4;
                                c03011.L$2 = null;
                                c03011.L$3 = null;
                                c03011.Z$0 = z6;
                                c03011.I$0 = i16;
                                c03011.label = 6;
                                objCanReceiveNotification = notificationGenerationProcessor9.processHandlerResponse(notificationGenerationJob4, z118, z6, c03011);
                                i9 = i16;
                            }
                        } else {
                            notificationGenerationProcessor6 = notificationGenerationProcessor5;
                            i7 = i6;
                            z6 = z4;
                            notificationGenerationJob4 = notificationGenerationJob3;
                            if (zBooleanValue) {
                                INotificationDisplayer iNotificationDisplayer6 = notificationGenerationProcessor6._notificationDisplayer;
                                c03011.L$0 = notificationGenerationProcessor6;
                                c03011.L$1 = notificationGenerationJob4;
                                c03011.L$2 = null;
                                c03011.L$3 = null;
                                c03011.Z$0 = z6;
                                c03011.label = 7;
                                objCanReceiveNotification = iNotificationDisplayer6.displayNotification(notificationGenerationJob4, c03011);
                                if (objCanReceiveNotification != coroutine_suspended) {
                                    z5 = z6;
                                    notificationGenerationJob5 = notificationGenerationJob4;
                                    notificationGenerationProcessor10 = notificationGenerationProcessor6;
                                    notificationGenerationJob3 = notificationGenerationJob5;
                                    BooleanValue = ((Boolean) objCanReceiveNotification).booleanValue();
                                    notificationGenerationProcessor5 = notificationGenerationProcessor10;
                                    if (notificationGenerationJob3.getIsRestoring()) {
                                        if (BooleanValue != 0) {
                                        }
                                        c03011.L$0 = null;
                                        c03011.L$1 = null;
                                        c03011.L$2 = null;
                                        c03011.L$3 = null;
                                        c03011.Z$0 = z5;
                                        c03011.label = 8;
                                        if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                            if (!z5) {
                                                return Unit.INSTANCE;
                                            }
                                            c03011.L$0 = null;
                                            c03011.L$1 = null;
                                            c03011.L$2 = null;
                                            c03011.L$3 = null;
                                            c03011.label = 9;
                                        }
                                    } else {
                                        if (!z5) {
                                            return Unit.INSTANCE;
                                        }
                                        c03011.L$0 = null;
                                        c03011.L$1 = null;
                                        c03011.L$2 = null;
                                        c03011.L$3 = null;
                                        c03011.label = 9;
                                    }
                                }
                            } else {
                                z5 = z6;
                                BooleanValue = i7;
                                notificationGenerationJob3 = notificationGenerationJob4;
                                notificationGenerationProcessor5 = notificationGenerationProcessor6;
                                if (notificationGenerationJob3.getIsRestoring()) {
                                    if (BooleanValue != 0) {
                                    }
                                    c03011.L$0 = null;
                                    c03011.L$1 = null;
                                    c03011.L$2 = null;
                                    c03011.L$3 = null;
                                    c03011.Z$0 = z5;
                                    c03011.label = 8;
                                    if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                        if (!z5) {
                                            return Unit.INSTANCE;
                                        }
                                        c03011.L$0 = null;
                                        c03011.L$1 = null;
                                        c03011.L$2 = null;
                                        c03011.L$3 = null;
                                        c03011.label = 9;
                                    }
                                } else {
                                    if (!z5) {
                                        return Unit.INSTANCE;
                                    }
                                    c03011.L$0 = null;
                                    c03011.L$1 = null;
                                    c03011.L$2 = null;
                                    c03011.L$3 = null;
                                    c03011.label = 9;
                                }
                            }
                        }
                    } else {
                        z5 = z4;
                        BooleanValue = i6;
                        if (notificationGenerationJob3.getIsRestoring()) {
                            if (BooleanValue != 0) {
                            }
                            c03011.L$0 = null;
                            c03011.L$1 = null;
                            c03011.L$2 = null;
                            c03011.L$3 = null;
                            c03011.Z$0 = z5;
                            c03011.label = 8;
                            if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                if (!z5) {
                                    return Unit.INSTANCE;
                                }
                                c03011.L$0 = null;
                                c03011.L$1 = null;
                                c03011.L$2 = null;
                                c03011.L$3 = null;
                                c03011.label = 9;
                            }
                        } else {
                            if (!z5) {
                                return Unit.INSTANCE;
                            }
                            c03011.L$0 = null;
                            c03011.L$1 = null;
                            c03011.L$2 = null;
                            c03011.L$3 = null;
                            c03011.label = 9;
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 4:
                int i17 = c03011.I$0;
                boolean z20 = c03011.Z$0;
                booleanRef3 = (Ref.BooleanRef) c03011.L$3;
                NotificationGenerationJob notificationGenerationJob6 = (NotificationGenerationJob) c03011.L$2;
                notification5 = (Notification) c03011.L$1;
                notificationGenerationProcessor5 = (NotificationGenerationProcessor) c03011.L$0;
                ResultKt.throwOnFailure(objCanReceiveNotification);
                z4 = z20;
                notificationGenerationJob3 = notificationGenerationJob6;
                i6 = i17;
                bool = (Boolean) objCanReceiveNotification;
                if (bool == null) {
                    return Unit.INSTANCE;
                }
                zBooleanValue = bool.booleanValue();
                if (zBooleanValue) {
                    if (notificationGenerationProcessor5.shouldFireForegroundHandlers(notificationGenerationJob3)) {
                        Logging.info$default("Fire notificationWillShowInForegroundHandler", null, 2, null);
                        booleanRef3.element = true;
                        booleanRef5 = booleanRef3;
                        notificationGenerationProcessor8 = notificationGenerationProcessor5;
                        notificationGenerationProcessor7 = notificationGenerationProcessor8;
                        anonymousClass3 = notificationGenerationProcessor8.new AnonymousClass3(new NotificationWillDisplayEvent(notificationGenerationJob3.getNotification()), booleanRef5, notification5, null);
                        c03011.L$0 = notificationGenerationProcessor7;
                        c03011.L$1 = notificationGenerationJob3;
                        c03011.L$2 = booleanRef3;
                        c03011.L$3 = null;
                        c03011.Z$0 = z4;
                        c03011.I$0 = i6;
                        c03011.label = 5;
                        if (TimeoutKt.withTimeout(30000L, anonymousClass3, c03011) != coroutine_suspended) {
                            boolean z119 = z4;
                            booleanRef4 = booleanRef3;
                            z7 = z119;
                            i8 = i6;
                            int i18 = i8;
                            z6 = z7;
                            Ref.BooleanRef booleanRef12 = booleanRef4;
                            notificationGenerationJob4 = notificationGenerationJob3;
                            notificationGenerationProcessor9 = notificationGenerationProcessor7;
                            boolean z1110 = booleanRef12.element;
                            c03011.L$0 = notificationGenerationProcessor9;
                            c03011.L$1 = notificationGenerationJob4;
                            c03011.L$2 = null;
                            c03011.L$3 = null;
                            c03011.Z$0 = z6;
                            c03011.I$0 = i18;
                            c03011.label = 6;
                            objCanReceiveNotification = notificationGenerationProcessor9.processHandlerResponse(notificationGenerationJob4, z1110, z6, c03011);
                            i9 = i18;
                        }
                    } else {
                        notificationGenerationProcessor6 = notificationGenerationProcessor5;
                        i7 = i6;
                        z6 = z4;
                        notificationGenerationJob4 = notificationGenerationJob3;
                        if (zBooleanValue) {
                            INotificationDisplayer iNotificationDisplayer7 = notificationGenerationProcessor6._notificationDisplayer;
                            c03011.L$0 = notificationGenerationProcessor6;
                            c03011.L$1 = notificationGenerationJob4;
                            c03011.L$2 = null;
                            c03011.L$3 = null;
                            c03011.Z$0 = z6;
                            c03011.label = 7;
                            objCanReceiveNotification = iNotificationDisplayer7.displayNotification(notificationGenerationJob4, c03011);
                            if (objCanReceiveNotification != coroutine_suspended) {
                                z5 = z6;
                                notificationGenerationJob5 = notificationGenerationJob4;
                                notificationGenerationProcessor10 = notificationGenerationProcessor6;
                                notificationGenerationJob3 = notificationGenerationJob5;
                                BooleanValue = ((Boolean) objCanReceiveNotification).booleanValue();
                                notificationGenerationProcessor5 = notificationGenerationProcessor10;
                                if (notificationGenerationJob3.getIsRestoring()) {
                                    if (BooleanValue != 0) {
                                    }
                                    c03011.L$0 = null;
                                    c03011.L$1 = null;
                                    c03011.L$2 = null;
                                    c03011.L$3 = null;
                                    c03011.Z$0 = z5;
                                    c03011.label = 8;
                                    if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                        if (!z5) {
                                            return Unit.INSTANCE;
                                        }
                                        c03011.L$0 = null;
                                        c03011.L$1 = null;
                                        c03011.L$2 = null;
                                        c03011.L$3 = null;
                                        c03011.label = 9;
                                    }
                                } else {
                                    if (!z5) {
                                        return Unit.INSTANCE;
                                    }
                                    c03011.L$0 = null;
                                    c03011.L$1 = null;
                                    c03011.L$2 = null;
                                    c03011.L$3 = null;
                                    c03011.label = 9;
                                }
                            }
                        } else {
                            z5 = z6;
                            BooleanValue = i7;
                            notificationGenerationJob3 = notificationGenerationJob4;
                            notificationGenerationProcessor5 = notificationGenerationProcessor6;
                            if (notificationGenerationJob3.getIsRestoring()) {
                                if (BooleanValue != 0) {
                                }
                                c03011.L$0 = null;
                                c03011.L$1 = null;
                                c03011.L$2 = null;
                                c03011.L$3 = null;
                                c03011.Z$0 = z5;
                                c03011.label = 8;
                                if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                    if (!z5) {
                                        return Unit.INSTANCE;
                                    }
                                    c03011.L$0 = null;
                                    c03011.L$1 = null;
                                    c03011.L$2 = null;
                                    c03011.L$3 = null;
                                    c03011.label = 9;
                                }
                            } else {
                                if (!z5) {
                                    return Unit.INSTANCE;
                                }
                                c03011.L$0 = null;
                                c03011.L$1 = null;
                                c03011.L$2 = null;
                                c03011.L$3 = null;
                                c03011.label = 9;
                            }
                        }
                    }
                    break;
                } else {
                    z5 = z4;
                    BooleanValue = i6;
                    if (notificationGenerationJob3.getIsRestoring()) {
                        if (BooleanValue != 0) {
                        }
                        c03011.L$0 = null;
                        c03011.L$1 = null;
                        c03011.L$2 = null;
                        c03011.L$3 = null;
                        c03011.Z$0 = z5;
                        c03011.label = 8;
                        if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                            if (!z5) {
                                return Unit.INSTANCE;
                            }
                            c03011.L$0 = null;
                            c03011.L$1 = null;
                            c03011.L$2 = null;
                            c03011.L$3 = null;
                            c03011.label = 9;
                        }
                    } else {
                        if (!z5) {
                            return Unit.INSTANCE;
                        }
                        c03011.L$0 = null;
                        c03011.L$1 = null;
                        c03011.L$2 = null;
                        c03011.L$3 = null;
                        c03011.label = 9;
                    }
                    break;
                }
                return coroutine_suspended;
            case 5:
                i6 = c03011.I$0;
                z7 = c03011.Z$0;
                booleanRef4 = (Ref.BooleanRef) c03011.L$2;
                notificationGenerationJob3 = (NotificationGenerationJob) c03011.L$1;
                notificationGenerationProcessor7 = (NotificationGenerationProcessor) c03011.L$0;
                try {
                    ResultKt.throwOnFailure(objCanReceiveNotification);
                    i8 = i6;
                } catch (TimeoutCancellationException e8) {
                    e = e8;
                    Logging.info("notificationWillShowInForegroundHandler timed out, continuing with wantsToDisplay=" + booleanRef4.element + '.', e);
                    i8 = i6;
                } catch (Throwable th8) {
                    th = th8;
                    Logging.error("notificationWillShowInForegroundHandler threw an exception. Displaying normal OneSignal notification.", th);
                    i8 = i6;
                }
                int i19 = i8;
                z6 = z7;
                Ref.BooleanRef booleanRef13 = booleanRef4;
                notificationGenerationJob4 = notificationGenerationJob3;
                notificationGenerationProcessor9 = notificationGenerationProcessor7;
                boolean z1111 = booleanRef13.element;
                c03011.L$0 = notificationGenerationProcessor9;
                c03011.L$1 = notificationGenerationJob4;
                c03011.L$2 = null;
                c03011.L$3 = null;
                c03011.Z$0 = z6;
                c03011.I$0 = i19;
                c03011.label = 6;
                objCanReceiveNotification = notificationGenerationProcessor9.processHandlerResponse(notificationGenerationJob4, z1111, z6, c03011);
                i9 = i19;
                break;
            case 6:
                int i20 = c03011.I$0;
                z6 = c03011.Z$0;
                notificationGenerationJob4 = (NotificationGenerationJob) c03011.L$1;
                notificationGenerationProcessor9 = (NotificationGenerationProcessor) c03011.L$0;
                ResultKt.throwOnFailure(objCanReceiveNotification);
                i9 = i20;
                Boolean bool2 = (Boolean) objCanReceiveNotification;
                if (bool2 == null) {
                    return Unit.INSTANCE;
                }
                boolean zBooleanValue2 = bool2.booleanValue();
                i7 = i9;
                zBooleanValue = zBooleanValue2;
                notificationGenerationProcessor6 = notificationGenerationProcessor9;
                if (zBooleanValue) {
                    INotificationDisplayer iNotificationDisplayer8 = notificationGenerationProcessor6._notificationDisplayer;
                    c03011.L$0 = notificationGenerationProcessor6;
                    c03011.L$1 = notificationGenerationJob4;
                    c03011.L$2 = null;
                    c03011.L$3 = null;
                    c03011.Z$0 = z6;
                    c03011.label = 7;
                    objCanReceiveNotification = iNotificationDisplayer8.displayNotification(notificationGenerationJob4, c03011);
                    if (objCanReceiveNotification != coroutine_suspended) {
                        z5 = z6;
                        notificationGenerationJob5 = notificationGenerationJob4;
                        notificationGenerationProcessor10 = notificationGenerationProcessor6;
                        notificationGenerationJob3 = notificationGenerationJob5;
                        BooleanValue = ((Boolean) objCanReceiveNotification).booleanValue();
                        notificationGenerationProcessor5 = notificationGenerationProcessor10;
                        if (notificationGenerationJob3.getIsRestoring()) {
                            if (BooleanValue != 0) {
                            }
                            c03011.L$0 = null;
                            c03011.L$1 = null;
                            c03011.L$2 = null;
                            c03011.L$3 = null;
                            c03011.Z$0 = z5;
                            c03011.label = 8;
                            if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                                if (!z5) {
                                    return Unit.INSTANCE;
                                }
                                c03011.L$0 = null;
                                c03011.L$1 = null;
                                c03011.L$2 = null;
                                c03011.L$3 = null;
                                c03011.label = 9;
                            }
                        } else {
                            if (!z5) {
                                return Unit.INSTANCE;
                            }
                            c03011.L$0 = null;
                            c03011.L$1 = null;
                            c03011.L$2 = null;
                            c03011.L$3 = null;
                            c03011.label = 9;
                        }
                    }
                    break;
                } else {
                    z5 = z6;
                    BooleanValue = i7;
                    notificationGenerationJob3 = notificationGenerationJob4;
                    notificationGenerationProcessor5 = notificationGenerationProcessor6;
                    if (notificationGenerationJob3.getIsRestoring()) {
                        if (BooleanValue != 0) {
                        }
                        c03011.L$0 = null;
                        c03011.L$1 = null;
                        c03011.L$2 = null;
                        c03011.L$3 = null;
                        c03011.Z$0 = z5;
                        c03011.label = 8;
                        if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                            if (!z5) {
                                return Unit.INSTANCE;
                            }
                            c03011.L$0 = null;
                            c03011.L$1 = null;
                            c03011.L$2 = null;
                            c03011.L$3 = null;
                            c03011.label = 9;
                        }
                    } else {
                        if (!z5) {
                            return Unit.INSTANCE;
                        }
                        c03011.L$0 = null;
                        c03011.L$1 = null;
                        c03011.L$2 = null;
                        c03011.L$3 = null;
                        c03011.label = 9;
                    }
                    break;
                }
                return coroutine_suspended;
            case 7:
                z5 = c03011.Z$0;
                notificationGenerationJob5 = (NotificationGenerationJob) c03011.L$1;
                notificationGenerationProcessor10 = (NotificationGenerationProcessor) c03011.L$0;
                ResultKt.throwOnFailure(objCanReceiveNotification);
                notificationGenerationJob3 = notificationGenerationJob5;
                BooleanValue = ((Boolean) objCanReceiveNotification).booleanValue();
                notificationGenerationProcessor5 = notificationGenerationProcessor10;
                if (notificationGenerationJob3.getIsRestoring()) {
                    if (BooleanValue != 0) {
                    }
                    c03011.L$0 = null;
                    c03011.L$1 = null;
                    c03011.L$2 = null;
                    c03011.L$3 = null;
                    c03011.Z$0 = z5;
                    c03011.label = 8;
                    if (notificationGenerationProcessor5.postProcessNotification(notificationGenerationJob3, false, z8, c03011) != coroutine_suspended) {
                        if (!z5) {
                            return Unit.INSTANCE;
                        }
                        c03011.L$0 = null;
                        c03011.L$1 = null;
                        c03011.L$2 = null;
                        c03011.L$3 = null;
                        c03011.label = 9;
                    }
                    break;
                } else {
                    if (!z5) {
                        return Unit.INSTANCE;
                    }
                    c03011.L$0 = null;
                    c03011.L$1 = null;
                    c03011.L$2 = null;
                    c03011.L$3 = null;
                    c03011.label = 9;
                    break;
                }
                return coroutine_suspended;
            case 8:
                z5 = c03011.Z$0;
                ResultKt.throwOnFailure(objCanReceiveNotification);
                if (!z5) {
                    return Unit.INSTANCE;
                }
                c03011.L$0 = null;
                c03011.L$1 = null;
                c03011.L$2 = null;
                c03011.L$3 = null;
                c03011.label = 9;
                break;
                break;
            case 9:
                ResultKt.throwOnFailure(objCanReceiveNotification);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor$processNotificationData$2, reason: invalid class name */
    /* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor$processNotificationData$2", f = "NotificationGenerationProcessor.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Notification $notification;
        final /* synthetic */ NotificationReceivedEvent $notificationReceivedEvent;
        final /* synthetic */ Ref.BooleanRef $wantsToDisplay;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(NotificationReceivedEvent notificationReceivedEvent, Ref.BooleanRef booleanRef, Notification notification, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$notificationReceivedEvent = notificationReceivedEvent;
            this.$wantsToDisplay = booleanRef;
            this.$notification = notification;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotificationGenerationProcessor.this.new AnonymousClass2(this.$notificationReceivedEvent, this.$wantsToDisplay, this.$notification, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor$processNotificationData$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
        @DebugMetadata(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor$processNotificationData$2$1", f = "NotificationGenerationProcessor.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Notification $notification;
            final /* synthetic */ NotificationReceivedEvent $notificationReceivedEvent;
            final /* synthetic */ Ref.BooleanRef $wantsToDisplay;
            int label;
            final /* synthetic */ NotificationGenerationProcessor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(NotificationGenerationProcessor notificationGenerationProcessor, NotificationReceivedEvent notificationReceivedEvent, Ref.BooleanRef booleanRef, Notification notification, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = notificationGenerationProcessor;
                this.$notificationReceivedEvent = notificationReceivedEvent;
                this.$wantsToDisplay = booleanRef;
                this.$notification = notification;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$notificationReceivedEvent, this.$wantsToDisplay, this.$notification, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0._lifecycleService.externalRemoteNotificationReceived(this.$notificationReceivedEvent);
                    if (this.$notificationReceivedEvent.getIsPreventDefault()) {
                        this.$wantsToDisplay.element = false;
                        this.label = 1;
                        if (this.$notification.getDisplayWaiter().waitForWake(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$wantsToDisplay.element = true;
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new AnonymousClass1(NotificationGenerationProcessor.this, this.$notificationReceivedEvent, this.$wantsToDisplay, this.$notification, null), 2, null).join(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor$processNotificationData$3, reason: invalid class name */
    /* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor$processNotificationData$3", f = "NotificationGenerationProcessor.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Notification $notification;
        final /* synthetic */ NotificationWillDisplayEvent $notificationWillDisplayEvent;
        final /* synthetic */ Ref.BooleanRef $wantsToDisplay;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(NotificationWillDisplayEvent notificationWillDisplayEvent, Ref.BooleanRef booleanRef, Notification notification, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$notificationWillDisplayEvent = notificationWillDisplayEvent;
            this.$wantsToDisplay = booleanRef;
            this.$notification = notification;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotificationGenerationProcessor.this.new AnonymousClass3(this.$notificationWillDisplayEvent, this.$wantsToDisplay, this.$notification, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor$processNotificationData$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
        @DebugMetadata(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor$processNotificationData$3$1", f = "NotificationGenerationProcessor.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Notification $notification;
            final /* synthetic */ NotificationWillDisplayEvent $notificationWillDisplayEvent;
            final /* synthetic */ Ref.BooleanRef $wantsToDisplay;
            int label;
            final /* synthetic */ NotificationGenerationProcessor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(NotificationGenerationProcessor notificationGenerationProcessor, NotificationWillDisplayEvent notificationWillDisplayEvent, Ref.BooleanRef booleanRef, Notification notification, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = notificationGenerationProcessor;
                this.$notificationWillDisplayEvent = notificationWillDisplayEvent;
                this.$wantsToDisplay = booleanRef;
                this.$notification = notification;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$notificationWillDisplayEvent, this.$wantsToDisplay, this.$notification, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0._lifecycleService.externalNotificationWillShowInForeground(this.$notificationWillDisplayEvent);
                    if (this.$notificationWillDisplayEvent.getIsPreventDefault()) {
                        this.$wantsToDisplay.element = false;
                        this.label = 1;
                        if (this.$notification.getDisplayWaiter().waitForWake(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$wantsToDisplay.element = true;
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new AnonymousClass1(NotificationGenerationProcessor.this, this.$notificationWillDisplayEvent, this.$wantsToDisplay, this.$notification, null), 2, null).join(this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x0091  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0070, code lost:
    
        if (processCollapseKey(r8, r0) == r1) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object processHandlerResponse(NotificationGenerationJob notificationGenerationJob, boolean z, boolean z2, Continuation<? super Boolean> continuation) {
        C03001 c03001;
        if (continuation instanceof C03001) {
            c03001 = (C03001) continuation;
            if ((c03001.label & Integer.MIN_VALUE) != 0) {
                c03001.label -= Integer.MIN_VALUE;
            } else {
                c03001 = new C03001(continuation);
            }
        } else {
            c03001 = new C03001(continuation);
        }
        Object obj = c03001.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03001.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (z) {
                boolean zIsStringNotEmpty = AndroidUtils.INSTANCE.isStringNotEmpty(notificationGenerationJob.getNotification().getBody());
                boolean zIsNotificationWithinTTL = isNotificationWithinTTL(notificationGenerationJob.getNotification());
                if (zIsStringNotEmpty && zIsNotificationWithinTTL) {
                    c03001.L$0 = this;
                    c03001.L$1 = notificationGenerationJob;
                    c03001.label = 1;
                } else if (z2) {
                    c03001.label = 2;
                    if (markNotificationAsDismissed(notificationGenerationJob, c03001) == coroutine_suspended) {
                        return null;
                    }
                } else {
                    notificationGenerationJob.setNotificationToDisplay(false);
                    c03001.label = 3;
                    if (postProcessNotification(notificationGenerationJob, true, false, c03001) == coroutine_suspended) {
                        return null;
                    }
                }
            } else if (z2) {
                c03001.label = 2;
                if (markNotificationAsDismissed(notificationGenerationJob, c03001) == coroutine_suspended) {
                    return null;
                }
            } else {
                notificationGenerationJob.setNotificationToDisplay(false);
                c03001.label = 3;
                if (postProcessNotification(notificationGenerationJob, true, false, c03001) == coroutine_suspended) {
                    return null;
                }
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i == 2 || i == 3) {
                ResultKt.throwOnFailure(obj);
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        notificationGenerationJob = (NotificationGenerationJob) c03001.L$1;
        this = (NotificationGenerationProcessor) c03001.L$0;
        ResultKt.throwOnFailure(obj);
        if (this.shouldDisplayNotification(notificationGenerationJob)) {
            notificationGenerationJob.setNotificationToDisplay(true);
            return Boxing.boxBoolean(true);
        }
        return Boxing.boxBoolean(false);
    }

    private final boolean isNotificationWithinTTL(Notification notification) {
        if (this._configModelStore.getModel().getRestoreTTLFilter()) {
            return notification.getSentTime() + ((long) notification.getTtl()) > this._time.getCurrentTimeMillis() / ((long) 1000);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object isDuplicateNotification(Notification notification, Continuation<? super Boolean> continuation) {
        return this._dataController.doesNotificationExist(notification.getNotificationId(), continuation);
    }

    private final boolean shouldDisplayNotification(NotificationGenerationJob notificationJob) {
        return notificationJob.hasExtender() || AndroidUtils.INSTANCE.isStringNotEmpty(notificationJob.getJsonPayload().optString("alert"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (r6.markNotificationAsDismissed(r7, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007c, code lost:
    
        if (r6.notificationReceived(r7, r0) == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object postProcessNotification(NotificationGenerationJob notificationGenerationJob, boolean z, boolean z2, Continuation<? super Unit> continuation) {
        C02981 c02981;
        if (continuation instanceof C02981) {
            c02981 = (C02981) continuation;
            if ((c02981.label & Integer.MIN_VALUE) != 0) {
                c02981.label -= Integer.MIN_VALUE;
            } else {
                c02981 = new C02981(continuation);
            }
        } else {
            c02981 = new C02981(continuation);
        }
        Object obj = c02981.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c02981.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c02981.L$0 = this;
            c02981.L$1 = notificationGenerationJob;
            c02981.Z$0 = z2;
            c02981.label = 1;
            if (saveNotification(notificationGenerationJob, z, c02981) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i == 3) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z2 = c02981.Z$0;
        notificationGenerationJob = (NotificationGenerationJob) c02981.L$1;
        this = (NotificationGenerationProcessor) c02981.L$0;
        ResultKt.throwOnFailure(obj);
        if (!z2) {
            c02981.L$0 = null;
            c02981.L$1 = null;
            c02981.label = 2;
        } else {
            INotificationLifecycleService iNotificationLifecycleService = this._lifecycleService;
            c02981.L$0 = null;
            c02981.L$1 = null;
            c02981.label = 3;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object saveNotification(NotificationGenerationJob notificationGenerationJob, boolean z, Continuation<? super Unit> continuation) {
        C03021 c03021;
        String strOptString;
        if (continuation instanceof C03021) {
            c03021 = (C03021) continuation;
            if ((c03021.label & Integer.MIN_VALUE) != 0) {
                c03021.label -= Integer.MIN_VALUE;
            } else {
                c03021 = new C03021(continuation);
            }
        } else {
            c03021 = new C03021(continuation);
        }
        Object obj = c03021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03021.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Logging.debug$default("Saving Notification job: " + notificationGenerationJob, null, 2, null);
                JSONObject jsonPayload = notificationGenerationJob.getJsonPayload();
                JSONObject customJSONObject = getCustomJSONObject(jsonPayload);
                if (jsonPayload.has(Constants.MessagePayloadKeys.COLLAPSE_KEY) && !Intrinsics.areEqual("do_not_collapse", jsonPayload.optString(Constants.MessagePayloadKeys.COLLAPSE_KEY))) {
                    strOptString = jsonPayload.optString(Constants.MessagePayloadKeys.COLLAPSE_KEY);
                } else {
                    strOptString = null;
                }
                long jOptLong = (jsonPayload.optLong("google.sent_time", this._time.getCurrentTimeMillis()) / 1000) + ((long) jsonPayload.optInt("google.ttl", 259200));
                INotificationRepository iNotificationRepository = this._dataController;
                String strOptString2 = customJSONObject.optString("i");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "customJSON.optString(\"i\")");
                String strSafeString = JSONObjectExtensionsKt.safeString(jsonPayload, "grp");
                boolean isNotificationToDisplay = notificationGenerationJob.getIsNotificationToDisplay();
                int androidId = notificationGenerationJob.getAndroidId();
                String strValueOf = notificationGenerationJob.getTitle() != null ? String.valueOf(notificationGenerationJob.getTitle()) : null;
                String strValueOf2 = notificationGenerationJob.getBody() != null ? String.valueOf(notificationGenerationJob.getBody()) : null;
                String string = jsonPayload.toString();
                Intrinsics.checkNotNullExpressionValue(string, "jsonPayload.toString()");
                c03021.label = 1;
                if (iNotificationRepository.createNotification(strOptString2, strSafeString, strOptString, isNotificationToDisplay, z, androidId, strValueOf, strValueOf2, jOptLong, string, c03021) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008b, code lost:
    
        if (r6.updatePossibleDependentSummaryOnDismiss(r7, r0) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object markNotificationAsDismissed(NotificationGenerationJob notificationGenerationJob, Continuation<? super Unit> continuation) {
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
        Object objMarkAsDismissed = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objMarkAsDismissed);
            if (!notificationGenerationJob.getIsNotificationToDisplay()) {
                return Unit.INSTANCE;
            }
            Logging.debug$default("Marking restored or disabled notifications as dismissed: " + notificationGenerationJob, null, 2, null);
            INotificationRepository iNotificationRepository = this._dataController;
            int androidId = notificationGenerationJob.getAndroidId();
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = notificationGenerationJob;
            anonymousClass1.label = 1;
            objMarkAsDismissed = iNotificationRepository.markAsDismissed(androidId, anonymousClass1);
            if (objMarkAsDismissed != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            notificationGenerationJob = (NotificationGenerationJob) anonymousClass1.L$1;
            this = (NotificationGenerationProcessor) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objMarkAsDismissed);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objMarkAsDismissed);
        }
        return Unit.INSTANCE;
        if (!((Boolean) objMarkAsDismissed).booleanValue()) {
            return Unit.INSTANCE;
        }
        INotificationSummaryManager iNotificationSummaryManager = this._notificationSummaryManager;
        int androidId2 = notificationGenerationJob.getAndroidId();
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object processCollapseKey(NotificationGenerationJob notificationGenerationJob, Continuation<? super Unit> continuation) {
        C02991 c02991;
        if (continuation instanceof C02991) {
            c02991 = (C02991) continuation;
            if ((c02991.label & Integer.MIN_VALUE) != 0) {
                c02991.label -= Integer.MIN_VALUE;
            } else {
                c02991 = new C02991(continuation);
            }
        } else {
            c02991 = new C02991(continuation);
        }
        Object androidIdFromCollapseKey = c02991.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c02991.label;
        if (i == 0) {
            ResultKt.throwOnFailure(androidIdFromCollapseKey);
            if (notificationGenerationJob.getIsRestoring()) {
                return Unit.INSTANCE;
            }
            if (!notificationGenerationJob.getJsonPayload().has(Constants.MessagePayloadKeys.COLLAPSE_KEY) || Intrinsics.areEqual("do_not_collapse", notificationGenerationJob.getJsonPayload().optString(Constants.MessagePayloadKeys.COLLAPSE_KEY))) {
                return Unit.INSTANCE;
            }
            String collapseId = notificationGenerationJob.getJsonPayload().optString(Constants.MessagePayloadKeys.COLLAPSE_KEY);
            INotificationRepository iNotificationRepository = this._dataController;
            Intrinsics.checkNotNullExpressionValue(collapseId, "collapseId");
            c02991.L$0 = notificationGenerationJob;
            c02991.label = 1;
            androidIdFromCollapseKey = iNotificationRepository.getAndroidIdFromCollapseKey(collapseId, c02991);
            if (androidIdFromCollapseKey == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            notificationGenerationJob = (NotificationGenerationJob) c02991.L$0;
            ResultKt.throwOnFailure(androidIdFromCollapseKey);
        }
        Integer num = (Integer) androidIdFromCollapseKey;
        if (num != null) {
            notificationGenerationJob.getNotification().setAndroidNotificationId(num.intValue());
        }
        return Unit.INSTANCE;
    }

    public final JSONObject getCustomJSONObject(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        return new JSONObject(jsonObject.optString(NotificationFormatHelper.PAYLOAD_OS_ROOT_CUSTOM));
    }

    private final boolean shouldFireForegroundHandlers(NotificationGenerationJob notificationJob) {
        if (!this._applicationService.isInForeground()) {
            Logging.info$default("App is in background, show notification", null, 2, null);
            return false;
        }
        if (!notificationJob.getIsRestoring()) {
            return true;
        }
        Logging.info$default("Not firing notificationWillShowInForegroundHandler for restored notifications", null, 2, null);
        return false;
    }
}
