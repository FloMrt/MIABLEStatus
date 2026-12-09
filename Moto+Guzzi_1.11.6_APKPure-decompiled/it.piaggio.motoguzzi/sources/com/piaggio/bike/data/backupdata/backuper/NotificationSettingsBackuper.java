package com.piaggio.bike.data.backupdata.backuper;

import com.piaggio.bike.data.backupdata.model.BackupStrategy;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.utils.manager.FileManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import timber.log.Timber;

/* JADX INFO: compiled from: NotificationSettingsBackuper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/piaggio/bike/data/backupdata/backuper/NotificationSettingsBackuper;", "Lcom/piaggio/bike/data/backupdata/backuper/Backuper;", "<init>", "()V", "isValidateToBackup", "", "backupStrategy", "Lcom/piaggio/bike/data/backupdata/model/BackupStrategy;", "backup", "", "filePath", "", "fileManager", "Lcom/piaggio/bike/utils/manager/FileManager;", "(Ljava/lang/String;Lcom/piaggio/bike/utils/manager/FileManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restore", "restoredJsonObject", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NotificationSettingsBackuper implements Backuper {
    public static final String KEY_NOTIFICATION_SETTINGS = "notificationSettings";
    private static final String KEY_NOTIFICATION_SETTINGS_BATTERY_ISSUE = "batteryIssue";
    private static final String KEY_NOTIFICATION_SETTINGS_BATTERY_TIPS = "batteryTips";
    private static final String KEY_NOTIFICATION_SETTINGS_FIND_MY_BIKE = "findMyBike";
    private static final String KEY_NOTIFICATION_SETTINGS_GENERIC_ISSUE = "genericIssue";
    private static final String KEY_NOTIFICATION_SETTINGS_LOW_FUEL = "lowFuel";
    private static final String KEY_NOTIFICATION_SETTINGS_LOW_SOC = "lowSoc";
    private static final String KEY_NOTIFICATION_SETTINGS_SERVICE_CHECKS = "serviceChecks";
    private static final String KEY_NOTIFICATION_SETTINGS_TEMPERATURE_BELOW_ZERO = "temperatureBelowZero";

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.backuper.NotificationSettingsBackuper$backup$1, reason: invalid class name */
    /* JADX INFO: compiled from: NotificationSettingsBackuper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.backuper.NotificationSettingsBackuper", f = "NotificationSettingsBackuper.kt", i = {0, 0, 0, 0, 0}, l = {42}, m = "backup", n = {"filePath", "fileManager", "$this$backup_u24lambda_u240", "data", "$i$a$-apply-NotificationSettingsBackuper$backup$2"}, nl = {43}, s = {"L$0", "L$1", "L$3", "L$4", "I$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NotificationSettingsBackuper.this.backup(null, null, this);
        }
    }

    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public boolean isValidateToBackup(BackupStrategy backupStrategy) {
        Intrinsics.checkNotNullParameter(backupStrategy, "backupStrategy");
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public Object backup(String str, FileManager fileManager, Continuation<? super Unit> continuation) throws JSONException {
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(KEY_NOTIFICATION_SETTINGS_FIND_MY_BIKE, PersistentPreferences.INSTANCE.getNotificationFindMyBikeEnabled());
            jSONObject.put(KEY_NOTIFICATION_SETTINGS_BATTERY_ISSUE, PersistentPreferences.INSTANCE.getNotificationBatteryIssueEnabled());
            jSONObject.put(KEY_NOTIFICATION_SETTINGS_BATTERY_TIPS, PersistentPreferences.INSTANCE.getNotificationBatteryTipsEnabled());
            jSONObject.put(KEY_NOTIFICATION_SETTINGS_GENERIC_ISSUE, PersistentPreferences.INSTANCE.getNotificationEngineIssueEnabled());
            jSONObject.put(KEY_NOTIFICATION_SETTINGS_SERVICE_CHECKS, PersistentPreferences.INSTANCE.getNotificationServiceCheckEnabled());
            jSONObject.put(KEY_NOTIFICATION_SETTINGS_LOW_SOC, PersistentPreferences.INSTANCE.getNotificationLowSocEnabled());
            jSONObject.put(KEY_NOTIFICATION_SETTINGS_LOW_FUEL, PersistentPreferences.INSTANCE.getNotificationLowFuelEnabled());
            jSONObject.put(KEY_NOTIFICATION_SETTINGS_TEMPERATURE_BELOW_ZERO, PersistentPreferences.INSTANCE.getNotificationLowExternalTempEnabled());
            String str2 = "\"notificationSettings\":" + jSONObject + ",";
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(fileManager);
            anonymousClass1.L$2 = jSONObject;
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jSONObject);
            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.I$0 = 0;
            anonymousClass1.label = 1;
            if (fileManager.appendDataToFile(str, str2, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = anonymousClass1.I$0;
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public Object restore(JSONObject jSONObject, Continuation<? super Unit> continuation) {
        JSONObject jSONObject2;
        try {
            jSONObject2 = jSONObject.getJSONObject(KEY_NOTIFICATION_SETTINGS);
        } catch (JSONException e) {
            Timber.INSTANCE.e(e, "Restore Notify Settings fail!", new Object[0]);
            jSONObject2 = null;
        }
        if (jSONObject2 == null) {
            Timber.INSTANCE.d("There is no notification settings to restore", new Object[0]);
            return Unit.INSTANCE;
        }
        if (jSONObject2.has(KEY_NOTIFICATION_SETTINGS_FIND_MY_BIKE)) {
            PersistentPreferences.INSTANCE.setNotificationFindMyBikeEnabled(jSONObject2.getBoolean(KEY_NOTIFICATION_SETTINGS_FIND_MY_BIKE));
        }
        if (jSONObject2.has(KEY_NOTIFICATION_SETTINGS_BATTERY_ISSUE)) {
            PersistentPreferences.INSTANCE.setNotificationBatteryIssueEnabled(jSONObject2.getBoolean(KEY_NOTIFICATION_SETTINGS_BATTERY_ISSUE));
        }
        if (jSONObject2.has(KEY_NOTIFICATION_SETTINGS_BATTERY_TIPS)) {
            PersistentPreferences.INSTANCE.setNotificationBatteryTipsEnabled(jSONObject2.getBoolean(KEY_NOTIFICATION_SETTINGS_BATTERY_TIPS));
        }
        if (jSONObject2.has(KEY_NOTIFICATION_SETTINGS_GENERIC_ISSUE)) {
            PersistentPreferences.INSTANCE.setNotificationEngineIssueEnabled(jSONObject2.getBoolean(KEY_NOTIFICATION_SETTINGS_GENERIC_ISSUE));
        }
        if (jSONObject2.has(KEY_NOTIFICATION_SETTINGS_SERVICE_CHECKS)) {
            PersistentPreferences.INSTANCE.setNotificationServiceCheckEnabled(jSONObject2.getBoolean(KEY_NOTIFICATION_SETTINGS_SERVICE_CHECKS));
        }
        if (jSONObject2.has(KEY_NOTIFICATION_SETTINGS_LOW_SOC)) {
            PersistentPreferences.INSTANCE.setNotificationLowSocEnabled(jSONObject2.getBoolean(KEY_NOTIFICATION_SETTINGS_LOW_SOC));
        }
        if (jSONObject2.has(KEY_NOTIFICATION_SETTINGS_LOW_FUEL)) {
            PersistentPreferences.INSTANCE.setNotificationLowFuelEnabled(jSONObject2.getBoolean(KEY_NOTIFICATION_SETTINGS_LOW_FUEL));
        }
        if (jSONObject2.has(KEY_NOTIFICATION_SETTINGS_TEMPERATURE_BELOW_ZERO)) {
            PersistentPreferences.INSTANCE.setNotificationLowExternalTempEnabled(jSONObject2.getBoolean(KEY_NOTIFICATION_SETTINGS_TEMPERATURE_BELOW_ZERO));
        }
        return Unit.INSTANCE;
    }
}
