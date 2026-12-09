package com.piaggio.bike.data.local;

import com.piaggio.bike.data.model.NavigatorLicense;
import com.piaggio.bike.database.entities.NavigatorLicenseEntity;
import com.piaggio.bike.database.entities.Reminder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: NavigatorLicenseLocalDataSource.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0012\u0010\u0006\u001a\u00020\u0007*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\b"}, d2 = {"toDomain", "Lcom/piaggio/bike/data/model/NavigatorLicense;", "Lcom/piaggio/bike/database/entities/NavigatorLicenseEntity;", "toLocalEntity", "userId", "", "toReminderEntity", "Lcom/piaggio/bike/database/entities/Reminder;", "app_motoguzziRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class NavigatorLicenseLocalDataSourceKt {
    public static final NavigatorLicense toDomain(NavigatorLicenseEntity navigatorLicenseEntity) {
        Intrinsics.checkNotNullParameter(navigatorLicenseEntity, "<this>");
        return new NavigatorLicense(navigatorLicenseEntity.get_id(), navigatorLicenseEntity.getVid(), Long.valueOf(navigatorLicenseEntity.getTs()), Long.valueOf(navigatorLicenseEntity.getExp()), navigatorLicenseEntity.getBrand(), navigatorLicenseEntity.getModel(), NavigatorLicense.Status.INSTANCE.convertFromValue(navigatorLicenseEntity.getStatus()));
    }

    public static final NavigatorLicenseEntity toLocalEntity(NavigatorLicense navigatorLicense, String userId) {
        Intrinsics.checkNotNullParameter(navigatorLicense, "<this>");
        Intrinsics.checkNotNullParameter(userId, "userId");
        String str = navigatorLicense.get_id();
        String vid = navigatorLicense.getVid();
        Intrinsics.checkNotNull(vid);
        Long ts = navigatorLicense.getTs();
        Intrinsics.checkNotNull(ts);
        long jLongValue = ts.longValue();
        Long exp = navigatorLicense.getExp();
        Intrinsics.checkNotNull(exp);
        long jLongValue2 = exp.longValue();
        String brand = navigatorLicense.getBrand();
        Intrinsics.checkNotNull(brand);
        String model = navigatorLicense.getModel();
        Intrinsics.checkNotNull(model);
        return new NavigatorLicenseEntity(str, userId, vid, jLongValue, jLongValue2, brand, model, navigatorLicense.getStatus().getValue());
    }

    public static final Reminder toReminderEntity(NavigatorLicense navigatorLicense, String userId) {
        Intrinsics.checkNotNullParameter(navigatorLicense, "<this>");
        Intrinsics.checkNotNullParameter(userId, "userId");
        String hexString = navigatorLicense.get_id();
        if (hexString == null) {
            hexString = Util.toHexString(System.currentTimeMillis());
        }
        String vid = navigatorLicense.getVid();
        Intrinsics.checkNotNull(vid);
        Reminder reminder = new Reminder(hexString, vid, userId, Reminder.Type.NAVIGATOR_LICENSE);
        reminder.setDueDate(navigatorLicense.getExp());
        reminder.setName("navigator_reminder_title");
        reminder.setDone(navigatorLicense.isExpired());
        return reminder;
    }
}
