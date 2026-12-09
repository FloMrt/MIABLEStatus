package com.piaggio.bike.ui.reminder.adapters;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.piaggio.bike.R;
import com.piaggio.bike.database.entities.Reminder;
import com.piaggio.bike.utils.extension.TimeExtensionKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: Item.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u001a\u001a\u00020\u0005J\u000e\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013¨\u0006 "}, d2 = {"Lcom/piaggio/bike/ui/reminder/adapters/Item;", "Lcom/piaggio/bike/ui/reminder/adapters/BaseItem;", "reminder", "Lcom/piaggio/bike/database/entities/Reminder;", "vehicleName", "", "<init>", "(Lcom/piaggio/bike/database/entities/Reminder;Ljava/lang/String;)V", "getReminder", "()Lcom/piaggio/bike/database/entities/Reminder;", "getVehicleName", "()Ljava/lang/String;", "type", "Lcom/piaggio/bike/ui/reminder/adapters/BaseItem$Type;", "getType", "()Lcom/piaggio/bike/ui/reminder/adapters/BaseItem$Type;", "iconResId", "", "getIconResId", "()I", "reminderStatusColor", "getReminderStatusColor", "getItemTitle", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "getItemDescription", "getItemDueDescription", "getItemStatusIconColor", "getItemStatusIconVisible", "", "getItemAlpha", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class Item implements BaseItem {
    private final Reminder reminder;
    private final BaseItem.Type type;
    private final String vehicleName;

    /* JADX INFO: compiled from: Item.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Reminder.Type.values().length];
            try {
                iArr[Reminder.Type.INSURANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Reminder.Type.TAX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Reminder.Type.MAINTENANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Reminder.Type.NAVIGATOR_LICENSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Reminder.Type.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public Item(Reminder reminder, String vehicleName) {
        Intrinsics.checkNotNullParameter(reminder, "reminder");
        Intrinsics.checkNotNullParameter(vehicleName, "vehicleName");
        this.reminder = reminder;
        this.vehicleName = vehicleName;
        this.type = BaseItem.Type.ITEM;
    }

    public final Reminder getReminder() {
        return this.reminder;
    }

    public final String getVehicleName() {
        return this.vehicleName;
    }

    @Override // com.piaggio.bike.ui.reminder.adapters.BaseItem
    public BaseItem.Type getType() {
        return this.type;
    }

    public final int getIconResId() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.reminder.getType().ordinal()];
        if (i == 1) {
            return R.drawable.ic_insurance;
        }
        if (i == 2) {
            return R.drawable.ic_tax;
        }
        if (i == 3) {
            return R.drawable.ic_maintenance;
        }
        if (i == 4) {
            return R.drawable.ic_navigation;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return R.drawable.ic_other;
    }

    public final int getReminderStatusColor() {
        if (this.reminder.isExpired()) {
            return this.reminder.getDone() ? R.color.reminer_item_status_expired_done : R.color.reminer_item_status_expired;
        }
        return this.reminder.getDone() ? R.color.reminer_item_status_not_expired_done : R.color.reminer_item_status_not_expired;
    }

    public final String getItemTitle(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.reminder.getType() == Reminder.Type.NAVIGATOR_LICENSE) {
            String string = context.getString(R.string.navigator_reminder_title);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String name = this.reminder.getName();
        return name == null ? "" : name;
    }

    public final String getItemDescription(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.reminder.getType() == Reminder.Type.NAVIGATOR_LICENSE) {
            String str = String.format("%s %s", Arrays.copyOf(new Object[]{context.getString(R.string.navigator_reminder_subtitle), TimeExtensionKt.getDateText$default(this.reminder.getDueDate(), 3, 0, 2, null)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String str2 = String.format("%s %s", Arrays.copyOf(new Object[]{this.vehicleName, getItemDueDescription()}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final String getItemDueDescription() {
        if (this.reminder.getType() == Reminder.Type.NAVIGATOR_LICENSE) {
            return "";
        }
        Long dueDate = this.reminder.getDueDate();
        String dateText = dueDate != null ? TimeExtensionKt.getDateText(dueDate, 3, 3) : null;
        return dateText == null ? "" : dateText;
    }

    public final int getItemStatusIconColor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ContextCompat.getColor(context, getReminderStatusColor());
    }

    public final boolean getItemStatusIconVisible() {
        return this.reminder.getType() != Reminder.Type.NAVIGATOR_LICENSE;
    }

    public final float getItemAlpha() {
        return this.reminder.isExpired() ? 0.4f : 1.0f;
    }
}
