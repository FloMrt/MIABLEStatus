package com.piaggio.bike.data.backupdata;

import android.net.Uri;
import com.piaggio.bike.data.backupdata.model.BackupStrategy;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: BackupDataManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/data/backupdata/BackupDataManager;", "", "backupData", "Ljava/io/File;", "encryptionEnabled", "", "backupStrategy", "Lcom/piaggio/bike/data/backupdata/model/BackupStrategy;", "(ZLcom/piaggio/bike/data/backupdata/model/BackupStrategy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreData", "", "uri", "Landroid/net/Uri;", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BackupDataManager {
    Object backupData(boolean z, BackupStrategy backupStrategy, Continuation<? super File> continuation);

    Object restoreData(Uri uri, Continuation<? super Unit> continuation);
}
