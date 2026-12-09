package com.piaggio.bike.database.entities;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReminderWithVehicle.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/database/entities/ReminderWithVehicle;", "", "<init>", "()V", "reminder", "Lcom/piaggio/bike/database/entities/Reminder;", "getReminder", "()Lcom/piaggio/bike/database/entities/Reminder;", "setReminder", "(Lcom/piaggio/bike/database/entities/Reminder;)V", "vehicleName", "", "getVehicleName", "()Ljava/lang/String;", "setVehicleName", "(Ljava/lang/String;)V", "database_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReminderWithVehicle {
    public Reminder reminder;
    public String vehicleName;

    public final Reminder getReminder() {
        Reminder reminder = this.reminder;
        if (reminder != null) {
            return reminder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reminder");
        return null;
    }

    public final void setReminder(Reminder reminder) {
        Intrinsics.checkNotNullParameter(reminder, "<set-?>");
        this.reminder = reminder;
    }

    public final String getVehicleName() {
        String str = this.vehicleName;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vehicleName");
        return null;
    }

    public final void setVehicleName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vehicleName = str;
    }
}
