package com.piaggio.bike.data.backupdata.backuper;

import android.content.Context;
import android.os.Build;
import com.piaggio.bike.BuildConfig;
import com.piaggio.bike.R;
import com.piaggio.bike.data.backupdata.model.BackupStrategy;
import com.piaggio.bike.utils.manager.FileManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: VersionInfoBackuper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/data/backupdata/backuper/VersionInfoBackuper;", "Lcom/piaggio/bike/data/backupdata/backuper/Backuper;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "isValidateToBackup", "", "backupStrategy", "Lcom/piaggio/bike/data/backupdata/model/BackupStrategy;", "backup", "", "filePath", "", "fileManager", "Lcom/piaggio/bike/utils/manager/FileManager;", "(Ljava/lang/String;Lcom/piaggio/bike/utils/manager/FileManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restore", "restoredJsonObject", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VersionInfoBackuper implements Backuper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_APP_NAME = "appName";
    private static final String KEY_APP_VERSION = "appVersion";
    private static final String KEY_PLATFORM = "platform";
    private static final String KEY_PLATFORM_VERSION = "platformVersion";
    public static final String KEY_VERSION_INFO = "versionInfo";
    private static final String PLATFORM_ANDROID = "Android";
    private final Context context;

    /* JADX INFO: renamed from: com.piaggio.bike.data.backupdata.backuper.VersionInfoBackuper$backup$1, reason: invalid class name */
    /* JADX INFO: compiled from: VersionInfoBackuper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.piaggio.bike.data.backupdata.backuper.VersionInfoBackuper", f = "VersionInfoBackuper.kt", i = {0, 0, 0, 0, 0}, l = {45}, m = "backup", n = {"filePath", "fileManager", "$this$backup_u24lambda_u240", "data", "$i$a$-apply-VersionInfoBackuper$backup$2"}, nl = {46}, s = {"L$0", "L$1", "L$3", "L$4", "I$0"}, v = 2)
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
            return VersionInfoBackuper.this.backup(null, null, this);
        }
    }

    @JvmStatic
    public static final boolean isFromAndroid(JSONObject jSONObject) {
        return INSTANCE.isFromAndroid(jSONObject);
    }

    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public boolean isValidateToBackup(BackupStrategy backupStrategy) {
        Intrinsics.checkNotNullParameter(backupStrategy, "backupStrategy");
        return true;
    }

    public VersionInfoBackuper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: compiled from: VersionInfoBackuper.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/piaggio/bike/data/backupdata/backuper/VersionInfoBackuper$Companion;", "", "<init>", "()V", "KEY_VERSION_INFO", "", "KEY_PLATFORM", "KEY_PLATFORM_VERSION", "KEY_APP_NAME", "KEY_APP_VERSION", "PLATFORM_ANDROID", "isFromAndroid", "", "jsonObject", "Lorg/json/JSONObject;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final boolean isFromAndroid(JSONObject jsonObject) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            return jsonObject.has(VersionInfoBackuper.KEY_VERSION_INFO) && jsonObject.getJSONObject(VersionInfoBackuper.KEY_VERSION_INFO).has(VersionInfoBackuper.KEY_PLATFORM) && Intrinsics.areEqual(jsonObject.getJSONObject(VersionInfoBackuper.KEY_VERSION_INFO).getString(VersionInfoBackuper.KEY_PLATFORM), VersionInfoBackuper.PLATFORM_ANDROID);
        }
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
            jSONObject.put(KEY_PLATFORM, PLATFORM_ANDROID);
            jSONObject.put(KEY_PLATFORM_VERSION, String.valueOf(Build.VERSION.SDK_INT));
            jSONObject.put(KEY_APP_NAME, this.context.getString(R.string.brand));
            jSONObject.put(KEY_APP_VERSION, BuildConfig.VERSION_NAME);
            String str2 = "\"versionInfo\":" + jSONObject;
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
        return Unit.INSTANCE;
    }
}
