package com.gigya.android.sdk.push;

import android.R;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.gigya.android.sdk.GigyaLogger;
import com.gigya.android.sdk.utils.DeviceUtils;
import java.security.SecureRandom;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class GigyaNotificationManager implements IGigyaNotificationManager {
    private static final String LOG_TAG = "GigyaNotificationManager";
    private SecureRandom random = new SecureRandom();

    @Override // com.gigya.android.sdk.push.IGigyaNotificationManager
    public void createNotificationChannelIfNeeded(Context context, String str, String str2, String str3) {
        NotificationChannel notificationChannel = new NotificationChannel(str3, str, 4);
        notificationChannel.setDescription(str2);
        ((NotificationManager) context.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
    }

    @Override // com.gigya.android.sdk.push.IGigyaNotificationManager
    public void notifyWith(Context context, String str, String str2, String str3) {
        GigyaLogger.debug(LOG_TAG, "notifyWith: title = " + str + ", body = " + str2 + ", channelId = " + str3);
        NotificationCompat.Builder autoCancel = new NotificationCompat.Builder(context, str3).setSmallIcon(R.drawable.ic_dialog_info).setContentTitle(str).setContentText(str2).setPriority(0).setAutoCancel(true);
        autoCancel.setTimeoutAfter(TimeUnit.SECONDS.toMillis(3L));
        NotificationManagerCompat.from(context).notify(this.random.nextInt(), autoCancel.build());
    }

    @Override // com.gigya.android.sdk.push.IGigyaNotificationManager
    public String getDeviceInfo(String str) {
        String manufacturer = DeviceUtils.getManufacturer();
        String str2 = "{ \"platform\": \"android\", \"os\": \"" + DeviceUtils.getOsVersion() + "\", \"man\": \"" + manufacturer + "\", \"pushToken\": \"" + str + "\" }";
        GigyaLogger.debug(LOG_TAG, "getDeviceInfo: " + str2);
        return str2;
    }
}
