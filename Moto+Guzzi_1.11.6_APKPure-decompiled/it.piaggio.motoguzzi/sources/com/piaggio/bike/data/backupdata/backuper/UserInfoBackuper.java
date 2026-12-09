package com.piaggio.bike.data.backupdata.backuper;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.appdoit.utils.image.XRImageUtils;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.backupdata.model.BackupStrategy;
import com.piaggio.bike.database.AppDatabase;
import com.piaggio.bike.database.entities.User;
import com.piaggio.bike.utils.manager.FileManager;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.json.JSONException;
import org.json.JSONObject;
import timber.log.Timber;

/* JADX INFO: compiled from: UserInfoBackuper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017R\u001c\u0010\u0006\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00030\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/data/backupdata/backuper/UserInfoBackuper;", "Lcom/piaggio/bike/data/backupdata/backuper/Backuper;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "weakContext", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "isValidateToBackup", "", "backupStrategy", "Lcom/piaggio/bike/data/backupdata/model/BackupStrategy;", "backup", "", "filePath", "", "fileManager", "Lcom/piaggio/bike/utils/manager/FileManager;", "(Ljava/lang/String;Lcom/piaggio/bike/utils/manager/FileManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restore", "restoredJsonObject", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserInfoBackuper implements Backuper {
    public static final String KEY_USER_AVATAR_ANGLE = "avatarAngle";
    public static final String KEY_USER_AVATAR_DATA = "avatarData";
    public static final String KEY_USER_ID = "id";
    public static final String KEY_USER_PROFILE = "userProfile";
    private final WeakReference<Context> weakContext;

    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public boolean isValidateToBackup(BackupStrategy backupStrategy) {
        Intrinsics.checkNotNullParameter(backupStrategy, "backupStrategy");
        return true;
    }

    public UserInfoBackuper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.weakContext = new WeakReference<>(context);
    }

    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public Object backup(String str, FileManager fileManager, Continuation<? super Unit> continuation) throws JSONException, IOException {
        User currentUser;
        Context context = this.weakContext.get();
        if (context != null && (currentUser = DataManager.INSTANCE.getCurrentUser()) != null) {
            File userProfilePhotoFile = DataManager.INSTANCE.getUserProfilePhotoFile(currentUser);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", currentUser.getId());
            if (userProfilePhotoFile != null) {
                Uri uriFromFile = Uri.fromFile(userProfilePhotoFile);
                String strEncodeBitmapToBase64 = XRImageUtils.INSTANCE.encodeBitmapToBase64(XRImageUtils.createBitmapFromUri$default(XRImageUtils.INSTANCE, context, uriFromFile, null, null, 12, null));
                int imageOrientation = XRImageUtils.INSTANCE.getImageOrientation(context, uriFromFile);
                jSONObject.put(KEY_USER_AVATAR_DATA, strEncodeBitmapToBase64);
                jSONObject.put(KEY_USER_AVATAR_ANGLE, imageOrientation);
            }
            Object objAppendDataToFile = fileManager.appendDataToFile(str, "\"userProfile\":" + jSONObject + ",", continuation);
            return objAppendDataToFile == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAppendDataToFile : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.data.backupdata.backuper.Backuper
    public Object restore(JSONObject jSONObject, Continuation<? super Unit> continuation) throws JSONException {
        boolean zHas = jSONObject.has(KEY_USER_PROFILE);
        boolean zHas2 = jSONObject.getJSONObject(KEY_USER_PROFILE).has(KEY_USER_AVATAR_DATA);
        if (!zHas || !zHas2) {
            Timber.INSTANCE.d("There is no user info to restore", new Object[0]);
            return Unit.INSTANCE;
        }
        Bitmap bitmapDecodeBase64ToBitmap = XRImageUtils.INSTANCE.decodeBase64ToBitmap(jSONObject.getJSONObject(KEY_USER_PROFILE).getString(KEY_USER_AVATAR_DATA));
        if (bitmapDecodeBase64ToBitmap == null) {
            Timber.INSTANCE.d("There is no user avatar data", new Object[0]);
            return Unit.INSTANCE;
        }
        User currentUser = DataManager.INSTANCE.getCurrentUser();
        if (currentUser != null) {
            DataManager.INSTANCE.saveUserProfilePhoto(currentUser, bitmapDecodeBase64ToBitmap);
            Boxing.boxInt(AppDatabase.INSTANCE.getINSTANCE().users().update(currentUser));
        }
        return Unit.INSTANCE;
    }
}
