package com.onesignal.notifications.internal.summary.impl;

import android.app.NotificationManager;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.onesignal.core.internal.application.IApplicationService;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.core.internal.database.impl.OneSignalDbContract;
import com.onesignal.core.internal.time.ITime;
import com.onesignal.notifications.BuildConfig;
import com.onesignal.notifications.internal.common.NotificationConstants;
import com.onesignal.notifications.internal.common.NotificationGenerationJob;
import com.onesignal.notifications.internal.common.NotificationHelper;
import com.onesignal.notifications.internal.data.INotificationRepository;
import com.onesignal.notifications.internal.display.ISummaryNotificationDisplayer;
import com.onesignal.notifications.internal.restoration.INotificationRestoreProcessor;
import com.onesignal.notifications.internal.summary.INotificationSummaryManager;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.parser.ParserConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NotificationSummaryManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J!\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J\u0019\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001cJ!\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Lcom/onesignal/notifications/internal/summary/impl/NotificationSummaryManager;", "Lcom/onesignal/notifications/internal/summary/INotificationSummaryManager;", "_applicationService", "Lcom/onesignal/core/internal/application/IApplicationService;", "_dataController", "Lcom/onesignal/notifications/internal/data/INotificationRepository;", "_summaryNotificationDisplayer", "Lcom/onesignal/notifications/internal/display/ISummaryNotificationDisplayer;", "_configModelStore", "Lcom/onesignal/core/internal/config/ConfigModelStore;", "_notificationRestoreProcessor", "Lcom/onesignal/notifications/internal/restoration/INotificationRestoreProcessor;", "_time", "Lcom/onesignal/core/internal/time/ITime;", "(Lcom/onesignal/core/internal/application/IApplicationService;Lcom/onesignal/notifications/internal/data/INotificationRepository;Lcom/onesignal/notifications/internal/display/ISummaryNotificationDisplayer;Lcom/onesignal/core/internal/config/ConfigModelStore;Lcom/onesignal/notifications/internal/restoration/INotificationRestoreProcessor;Lcom/onesignal/core/internal/time/ITime;)V", "clearNotificationOnSummaryClick", "", "group", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "internalUpdateSummaryNotificationAfterChildRemoved", OneSignalDbContract.NotificationTable.COLUMN_NAME_DISMISSED, "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreSummary", "updatePossibleDependentSummaryOnDismiss", NotificationConstants.BUNDLE_KEY_ANDROID_NOTIFICATION_ID, "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSummaryNotificationAfterChildRemoved", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NotificationSummaryManager implements INotificationSummaryManager {
    private final IApplicationService _applicationService;
    private final ConfigModelStore _configModelStore;
    private final INotificationRepository _dataController;
    private final INotificationRestoreProcessor _notificationRestoreProcessor;
    private final ISummaryNotificationDisplayer _summaryNotificationDisplayer;
    private final ITime _time;

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.summary.impl.NotificationSummaryManager$clearNotificationOnSummaryClick$1, reason: invalid class name */
    /* JADX INFO: compiled from: NotificationSummaryManager.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.internal.summary.impl.NotificationSummaryManager", f = "NotificationSummaryManager.kt", i = {0, 0, 0, 1}, l = {99, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, 118}, m = "clearNotificationOnSummaryClick", n = {"this", "group", "notificationManager", "notificationManager"}, s = {"L$0", "L$1", "L$2", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationSummaryManager.this.clearNotificationOnSummaryClick(null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.summary.impl.NotificationSummaryManager$internalUpdateSummaryNotificationAfterChildRemoved$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationSummaryManager.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.internal.summary.impl.NotificationSummaryManager", f = "NotificationSummaryManager.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {44, 48, ParserConstants.REGISTER, ConstraintLayout.LayoutParams.Table.GUIDELINE_USE_RTL, 81}, m = "internalUpdateSummaryNotificationAfterChildRemoved", n = {"this", "group", OneSignalDbContract.NotificationTable.COLUMN_NAME_DISMISSED, "this", "group", "notifications", OneSignalDbContract.NotificationTable.COLUMN_NAME_DISMISSED, "notificationsInGroup"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "Z$0", "I$0"})
    static final class C03211 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C03211(Continuation<? super C03211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationSummaryManager.this.internalUpdateSummaryNotificationAfterChildRemoved(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.summary.impl.NotificationSummaryManager$restoreSummary$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationSummaryManager.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.internal.summary.impl.NotificationSummaryManager", f = "NotificationSummaryManager.kt", i = {0, 1}, l = {88, 90}, m = "restoreSummary", n = {"this", "this"}, s = {"L$0", "L$0"})
    static final class C03221 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C03221(Continuation<? super C03221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationSummaryManager.this.restoreSummary(null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.summary.impl.NotificationSummaryManager$updatePossibleDependentSummaryOnDismiss$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NotificationSummaryManager.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.onesignal.notifications.internal.summary.impl.NotificationSummaryManager", f = "NotificationSummaryManager.kt", i = {0}, l = {25, 28}, m = "updatePossibleDependentSummaryOnDismiss", n = {"this"}, s = {"L$0"})
    static final class C03231 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C03231(Continuation<? super C03231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationSummaryManager.this.updatePossibleDependentSummaryOnDismiss(0, this);
        }
    }

    public NotificationSummaryManager(IApplicationService _applicationService, INotificationRepository _dataController, ISummaryNotificationDisplayer _summaryNotificationDisplayer, ConfigModelStore _configModelStore, INotificationRestoreProcessor _notificationRestoreProcessor, ITime _time) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_dataController, "_dataController");
        Intrinsics.checkNotNullParameter(_summaryNotificationDisplayer, "_summaryNotificationDisplayer");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_notificationRestoreProcessor, "_notificationRestoreProcessor");
        Intrinsics.checkNotNullParameter(_time, "_time");
        this._applicationService = _applicationService;
        this._dataController = _dataController;
        this._summaryNotificationDisplayer = _summaryNotificationDisplayer;
        this._configModelStore = _configModelStore;
        this._notificationRestoreProcessor = _notificationRestoreProcessor;
        this._time = _time;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
    
        if (r5.internalUpdateSummaryNotificationAfterChildRemoved(r7, true, r0) == r1) goto L23;
     */
    @Override // com.onesignal.notifications.internal.summary.INotificationSummaryManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object updatePossibleDependentSummaryOnDismiss(int i, Continuation<? super Unit> continuation) {
        C03231 c03231;
        if (continuation instanceof C03231) {
            c03231 = (C03231) continuation;
            if ((c03231.label & Integer.MIN_VALUE) != 0) {
                c03231.label -= Integer.MIN_VALUE;
            } else {
                c03231 = new C03231(continuation);
            }
        } else {
            c03231 = new C03231(continuation);
        }
        Object groupId = c03231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03231.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(groupId);
            INotificationRepository iNotificationRepository = this._dataController;
            c03231.L$0 = this;
            c03231.label = 1;
            groupId = iNotificationRepository.getGroupId(i, c03231);
            if (groupId != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = (NotificationSummaryManager) c03231.L$0;
            ResultKt.throwOnFailure(groupId);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(groupId);
        }
        return Unit.INSTANCE;
        String str = (String) groupId;
        if (str == null) {
            return Unit.INSTANCE;
        }
        c03231.L$0 = null;
        c03231.label = 2;
    }

    @Override // com.onesignal.notifications.internal.summary.INotificationSummaryManager
    public Object updateSummaryNotificationAfterChildRemoved(String str, boolean z, Continuation<? super Unit> continuation) {
        Object objInternalUpdateSummaryNotificationAfterChildRemoved = internalUpdateSummaryNotificationAfterChildRemoved(str, z, continuation);
        return objInternalUpdateSummaryNotificationAfterChildRemoved == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInternalUpdateSummaryNotificationAfterChildRemoved : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00df  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f1 A[Catch: JSONException -> 0x0126, TRY_ENTER, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0126, blocks: (B:15:0x0033, B:45:0x00f1), top: B:55:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x012e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d7, code lost:
    
        if (com.onesignal.notifications.internal.data.INotificationRepository.DefaultImpls.markAsConsumed$default(r1, r13, r11, null, false, r6, 12, null) == r0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00eb, code lost:
    
        if (r5.restoreSummary(r1, r6) == r0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0123, code lost:
    
        if (r10.updateSummaryNotification(r12, r6) == r0) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object internalUpdateSummaryNotificationAfterChildRemoved(String str, boolean z, Continuation<? super Unit> continuation) {
        C03211 c03211;
        NotificationSummaryManager notificationSummaryManager;
        int i;
        String str2;
        boolean z2;
        List list;
        Integer num;
        int iIntValue;
        if (continuation instanceof C03211) {
            c03211 = (C03211) continuation;
            if ((c03211.label & Integer.MIN_VALUE) != 0) {
                c03211.label -= Integer.MIN_VALUE;
            } else {
                c03211 = new C03211(continuation);
            }
        } else {
            c03211 = new C03211(continuation);
        }
        C03211 c03212 = c03211;
        Object objListNotificationsForGroup = c03212.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03212.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objListNotificationsForGroup);
                INotificationRepository iNotificationRepository = this._dataController;
                c03212.L$0 = this;
                c03212.L$1 = str;
                c03212.Z$0 = z;
                c03212.label = 1;
                objListNotificationsForGroup = iNotificationRepository.listNotificationsForGroup(str, c03212);
                if (objListNotificationsForGroup != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        ResultKt.throwOnFailure(objListNotificationsForGroup);
                        return Unit.INSTANCE;
                    }
                    if (i2 == 4) {
                        ResultKt.throwOnFailure(objListNotificationsForGroup);
                        return Unit.INSTANCE;
                    }
                    if (i2 == 5) {
                        ResultKt.throwOnFailure(objListNotificationsForGroup);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = c03212.I$0;
                z2 = c03212.Z$0;
                list = (List) c03212.L$2;
                str2 = (String) c03212.L$1;
                notificationSummaryManager = (NotificationSummaryManager) c03212.L$0;
                ResultKt.throwOnFailure(objListNotificationsForGroup);
                num = (Integer) objListNotificationsForGroup;
                if (num != null) {
                    return Unit.INSTANCE;
                }
                iIntValue = num.intValue();
                if (i == 0) {
                    NotificationHelper.INSTANCE.getNotificationManager(notificationSummaryManager._applicationService.getAppContext()).cancel(iIntValue);
                    INotificationRepository iNotificationRepository2 = notificationSummaryManager._dataController;
                    c03212.L$0 = null;
                    c03212.L$1 = null;
                    c03212.L$2 = null;
                    c03212.label = 3;
                } else if (i == 1) {
                    c03212.L$0 = null;
                    c03212.L$1 = null;
                    c03212.L$2 = null;
                    c03212.label = 4;
                } else {
                    INotificationRepository.NotificationData notificationData = (INotificationRepository.NotificationData) CollectionsKt.first(list);
                    NotificationGenerationJob notificationGenerationJob = new NotificationGenerationJob(new JSONObject(notificationData.getFullData()), notificationSummaryManager._time);
                    notificationGenerationJob.setRestoring(true);
                    notificationGenerationJob.setShownTimeStamp(Boxing.boxLong(notificationData.getCreatedAt()));
                    ISummaryNotificationDisplayer iSummaryNotificationDisplayer = notificationSummaryManager._summaryNotificationDisplayer;
                    c03212.L$0 = null;
                    c03212.L$1 = null;
                    c03212.L$2 = null;
                    c03212.label = 5;
                }
                return coroutine_suspended;
            }
            z = c03212.Z$0;
            str = (String) c03212.L$1;
            this = (NotificationSummaryManager) c03212.L$0;
            ResultKt.throwOnFailure(objListNotificationsForGroup);
            List list2 = (List) objListNotificationsForGroup;
            int size = list2.size();
            INotificationRepository iNotificationRepository3 = this._dataController;
            c03212.L$0 = this;
            c03212.L$1 = str;
            c03212.L$2 = list2;
            c03212.Z$0 = z;
            c03212.I$0 = size;
            c03212.label = 2;
            Object androidIdForGroup = iNotificationRepository3.getAndroidIdForGroup(str, true, c03212);
            if (androidIdForGroup != coroutine_suspended) {
                notificationSummaryManager = this;
                i = size;
                str2 = str;
                z2 = z;
                list = list2;
                objListNotificationsForGroup = androidIdForGroup;
                num = (Integer) objListNotificationsForGroup;
                if (num != null) {
                    return Unit.INSTANCE;
                }
                iIntValue = num.intValue();
                if (i == 0) {
                    NotificationHelper.INSTANCE.getNotificationManager(notificationSummaryManager._applicationService.getAppContext()).cancel(iIntValue);
                    INotificationRepository iNotificationRepository4 = notificationSummaryManager._dataController;
                    c03212.L$0 = null;
                    c03212.L$1 = null;
                    c03212.L$2 = null;
                    c03212.label = 3;
                } else if (i == 1) {
                    c03212.L$0 = null;
                    c03212.L$1 = null;
                    c03212.L$2 = null;
                    c03212.label = 4;
                } else {
                    INotificationRepository.NotificationData notificationData2 = (INotificationRepository.NotificationData) CollectionsKt.first(list);
                    NotificationGenerationJob notificationGenerationJob2 = new NotificationGenerationJob(new JSONObject(notificationData2.getFullData()), notificationSummaryManager._time);
                    notificationGenerationJob2.setRestoring(true);
                    notificationGenerationJob2.setShownTimeStamp(Boxing.boxLong(notificationData2.getCreatedAt()));
                    ISummaryNotificationDisplayer iSummaryNotificationDisplayer2 = notificationSummaryManager._summaryNotificationDisplayer;
                    c03212.L$0 = null;
                    c03212.L$1 = null;
                    c03212.L$2 = null;
                    c03212.label = 5;
                }
            }
            return coroutine_suspended;
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:29:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:? A[LOOP:0: B:21:0x005f->B:30:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        if (r12 == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object restoreSummary(String str, Continuation<? super Unit> continuation) {
        C03221 c03221;
        NotificationSummaryManager notificationSummaryManager;
        Iterator it2;
        C03221 c03222;
        INotificationRepository.NotificationData notificationData;
        INotificationRestoreProcessor iNotificationRestoreProcessor;
        if (continuation instanceof C03221) {
            c03221 = (C03221) continuation;
            if ((c03221.label & Integer.MIN_VALUE) != 0) {
                c03221.label -= Integer.MIN_VALUE;
            } else {
                c03221 = new C03221(continuation);
            }
        } else {
            c03221 = new C03221(continuation);
        }
        Object objListNotificationsForGroup = c03221.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c03221.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objListNotificationsForGroup);
            INotificationRepository iNotificationRepository = this._dataController;
            c03221.L$0 = this;
            c03221.label = 1;
            objListNotificationsForGroup = iNotificationRepository.listNotificationsForGroup(str, c03221);
        } else {
            if (i == 1) {
                this = (NotificationSummaryManager) c03221.L$0;
                ResultKt.throwOnFailure(objListNotificationsForGroup);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it2 = (Iterator) c03221.L$1;
                notificationSummaryManager = (NotificationSummaryManager) c03221.L$0;
                ResultKt.throwOnFailure(objListNotificationsForGroup);
            }
            c03222 = c03221;
            while (it2.hasNext()) {
                notificationData = (INotificationRepository.NotificationData) it2.next();
                iNotificationRestoreProcessor = notificationSummaryManager._notificationRestoreProcessor;
                c03222.L$0 = notificationSummaryManager;
                c03222.L$1 = it2;
                c03222.label = 2;
                if (INotificationRestoreProcessor.DefaultImpls.processNotification$default(iNotificationRestoreProcessor, notificationData, 0, c03222, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        notificationSummaryManager = this;
        it2 = ((List) objListNotificationsForGroup).iterator();
        c03222 = c03221;
        while (it2.hasNext()) {
            notificationData = (INotificationRepository.NotificationData) it2.next();
            iNotificationRestoreProcessor = notificationSummaryManager._notificationRestoreProcessor;
            c03222.L$0 = notificationSummaryManager;
            c03222.L$1 = it2;
            c03222.label = 2;
            if (INotificationRestoreProcessor.DefaultImpls.processNotification$default(iNotificationRestoreProcessor, notificationData, 0, c03222, 2, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00cf, code lost:
    
        if (r9.markAsDismissed(r10, r0) == r1) goto L37;
     */
    @Override // com.onesignal.notifications.internal.summary.INotificationSummaryManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object clearNotificationOnSummaryClick(String str, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        NotificationManager notificationManager;
        Object androidIdForGroup;
        NotificationManager notificationManager2;
        Integer numBoxInt;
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
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            notificationManager = NotificationHelper.INSTANCE.getNotificationManager(this._applicationService.getAppContext());
            INotificationRepository iNotificationRepository = this._dataController;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = str;
            anonymousClass1.L$2 = notificationManager;
            anonymousClass1.label = 1;
            androidIdForGroup = iNotificationRepository.getAndroidIdForGroup(str, false, anonymousClass1);
            if (androidIdForGroup != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            notificationManager2 = (NotificationManager) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            Integer num = (Integer) obj;
            notificationManager = notificationManager2;
            numBoxInt = num;
            if (numBoxInt != null) {
                notificationManager.cancel(numBoxInt.intValue());
            }
            return Unit.INSTANCE;
        }
        NotificationManager notificationManager3 = (NotificationManager) anonymousClass1.L$2;
        str = (String) anonymousClass1.L$1;
        NotificationSummaryManager notificationSummaryManager = (NotificationSummaryManager) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        notificationManager = notificationManager3;
        this = notificationSummaryManager;
        androidIdForGroup = obj;
        Integer num2 = (Integer) androidIdForGroup;
        if (num2 != null) {
            if (this._configModelStore.getModel().getClearGroupOnSummaryClick()) {
                if (Intrinsics.areEqual(str, NotificationHelper.GROUPLESS_SUMMARY_KEY)) {
                    numBoxInt = Boxing.boxInt(NotificationHelper.GROUPLESS_SUMMARY_ID);
                } else {
                    INotificationRepository iNotificationRepository2 = this._dataController;
                    anonymousClass1.L$0 = notificationManager;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 2;
                    Object androidIdForGroup2 = iNotificationRepository2.getAndroidIdForGroup(str, true, anonymousClass1);
                    if (androidIdForGroup2 != coroutine_suspended) {
                        NotificationManager notificationManager4 = notificationManager;
                        obj = androidIdForGroup2;
                        notificationManager2 = notificationManager4;
                        Integer num3 = (Integer) obj;
                        notificationManager = notificationManager2;
                        numBoxInt = num3;
                    }
                }
                if (numBoxInt != null) {
                    notificationManager.cancel(numBoxInt.intValue());
                }
            } else {
                INotificationRepository iNotificationRepository3 = this._dataController;
                int iIntValue = num2.intValue();
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 3;
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
