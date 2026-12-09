package com.piaggio.bike.utils.manager;

import android.app.Application;
import androidx.core.app.NotificationManagerCompat;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.olingo.odata2.api.edm.Edm;
import timber.log.Timber;

/* JADX INFO: compiled from: AppInitializeManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/utils/manager/FcmInitializer;", "", Edm.PREFIX_APP, "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "run", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class FcmInitializer {
    private final Application app;

    public FcmInitializer(Application app) {
        Intrinsics.checkNotNullParameter(app, "app");
        this.app = app;
    }

    public final void run() {
        if (NotificationManagerCompat.from(this.app).areNotificationsEnabled()) {
            FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new OnCompleteListener() { // from class: com.piaggio.bike.utils.manager.FcmInitializer$$ExternalSyntheticLambda0
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    FcmInitializer.run$lambda$0(task);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void run$lambda$0(Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.isSuccessful()) {
            Timber.INSTANCE.w(task.getException(), "getInstanceId failed", new Object[0]);
            return;
        }
        String str = (String) task.getResult();
        Timber.INSTANCE.d("Firebase Token: " + str, new Object[0]);
        PersistentPreferences.INSTANCE.setFirebaseDeviceToken(str);
    }
}
