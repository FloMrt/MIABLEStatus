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

/* JADX INFO: compiled from: UserSettingsBackuper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/piaggio/bike/data/backupdata/backuper/UserSettingsBackuper;", "Lcom/piaggio/bike/data/backupdata/backuper/Backuper;", "<init>", "()V", "isValidateToBackup", "", "backupStrategy", "Lcom/piaggio/bike/data/backupdata/model/BackupStrategy;", "backup", "", "filePath", "", "fileManager", "Lcom/piaggio/bike/utils/manager/FileManager;", "(Ljava/lang/String;Lcom/piaggio/bike/utils/manager/FileManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restore", "restoredJsonObject", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserSettingsBackuper implements Backuper {
    public static final String KEY_USER_SETTINGS = "userSettings";
    private static final String KEY_USER_SETTINGS_AUTO_FOLLOW_ME_ENABLED = "shouldEnableAutoFollowMe";
    private static final String KEY_USER_SETTINGS_AUTO_START_NAVIGATOR_ENABLED = "isAutostartNaviEnabled";
    private static final String KEY_USER_SETTINGS_DISTANCE_UNIT = "shouldDisplayInKm";
    private static final String KEY_USER_SETTINGS_RECORD_TRIP_DATA_ENABLED = "shouldRecordTripData";
    private static final String KEY_USER_SETTINGS_SECURE_DRIVING_ENABLED = "isSafeDrivingEnabled";
    private static final String KEY_USER_SETTINGS_SYNC_CLOCK_ENABLED = "shouldSynchronizeClock";
    private static final String KEY_USER_SETTINGS_SYNC_DATA_ENABLED = "shouldSynchronizeData";
    private static final String KEY_USER_SETTINGS_TEMPERATURE_UNIT_ENABLED = "shouldDisplayInCelsius";

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.backuper.UserSettingsBackuper$backup$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserSettingsBackuper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.backuper.UserSettingsBackuper", f = "UserSettingsBackuper.kt", i = {0, 0, 0, 0, 0}, l = {41}, m = "backup", n = {"filePath", "fileManager", "$this$backup_u24lambda_u240", "data", "$i$a$-apply-UserSettingsBackuper$backup$2"}, nl = {42}, s = {"L$0", "L$1", "L$3", "L$4", "I$0"}, v = 2)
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
            return UserSettingsBackuper.this.backup(null, null, this);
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
            jSONObject.put(KEY_USER_SETTINGS_DISTANCE_UNIT, PersistentPreferences.INSTANCE.isMetricUnitAppSetting());
            jSONObject.put(KEY_USER_SETTINGS_AUTO_START_NAVIGATOR_ENABLED, PersistentPreferences.INSTANCE.isStartStopNaviEnabled());
            jSONObject.put(KEY_USER_SETTINGS_SYNC_CLOCK_ENABLED, PersistentPreferences.INSTANCE.getClockSyncEnabled());
            jSONObject.put(KEY_USER_SETTINGS_TEMPERATURE_UNIT_ENABLED, PersistentPreferences.INSTANCE.isCelsiusUnitAppSetting());
            jSONObject.put(KEY_USER_SETTINGS_AUTO_FOLLOW_ME_ENABLED, PersistentPreferences.INSTANCE.getFollowMeEnabled());
            jSONObject.put(KEY_USER_SETTINGS_RECORD_TRIP_DATA_ENABLED, PersistentPreferences.INSTANCE.isTripRecordingEnabled());
            jSONObject.put(KEY_USER_SETTINGS_SECURE_DRIVING_ENABLED, PersistentPreferences.INSTANCE.isSecureDrivingEnabled());
            String str2 = "\"userSettings\":" + jSONObject + ",";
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
            jSONObject2 = jSONObject.getJSONObject(KEY_USER_SETTINGS);
        } catch (JSONException e) {
            Timber.INSTANCE.e(e, "Restore Settings fail!", new Object[0]);
            jSONObject2 = null;
        }
        if (jSONObject2 == null) {
            Timber.INSTANCE.d("There is no user settings to restore", new Object[0]);
            return Unit.INSTANCE;
        }
        if (jSONObject2.has(KEY_USER_SETTINGS_DISTANCE_UNIT)) {
            PersistentPreferences.INSTANCE.setMetricUnitAppSetting(jSONObject2.getBoolean(KEY_USER_SETTINGS_DISTANCE_UNIT));
        }
        if (jSONObject2.has(KEY_USER_SETTINGS_AUTO_START_NAVIGATOR_ENABLED)) {
            PersistentPreferences.INSTANCE.setStartStopNaviEnabled(jSONObject2.getBoolean(KEY_USER_SETTINGS_AUTO_START_NAVIGATOR_ENABLED));
        }
        if (jSONObject2.has(KEY_USER_SETTINGS_SYNC_CLOCK_ENABLED)) {
            PersistentPreferences.INSTANCE.setClockSyncEnabled(jSONObject2.getBoolean(KEY_USER_SETTINGS_SYNC_CLOCK_ENABLED));
        }
        if (jSONObject2.has(KEY_USER_SETTINGS_TEMPERATURE_UNIT_ENABLED)) {
            PersistentPreferences.INSTANCE.setCelsiusUnitAppSetting(jSONObject2.getBoolean(KEY_USER_SETTINGS_TEMPERATURE_UNIT_ENABLED));
        }
        if (jSONObject2.has(KEY_USER_SETTINGS_AUTO_FOLLOW_ME_ENABLED)) {
            PersistentPreferences.INSTANCE.setFollowMeEnabled(jSONObject2.getBoolean(KEY_USER_SETTINGS_AUTO_FOLLOW_ME_ENABLED));
        }
        if (jSONObject2.has(KEY_USER_SETTINGS_RECORD_TRIP_DATA_ENABLED)) {
            PersistentPreferences.INSTANCE.setTripRecordingEnabled(jSONObject2.getBoolean(KEY_USER_SETTINGS_RECORD_TRIP_DATA_ENABLED));
        }
        if (jSONObject2.has(KEY_USER_SETTINGS_SECURE_DRIVING_ENABLED)) {
            PersistentPreferences.INSTANCE.setSecureDrivingEnabled(jSONObject2.getBoolean(KEY_USER_SETTINGS_SECURE_DRIVING_ENABLED));
        }
        return Unit.INSTANCE;
    }
}
