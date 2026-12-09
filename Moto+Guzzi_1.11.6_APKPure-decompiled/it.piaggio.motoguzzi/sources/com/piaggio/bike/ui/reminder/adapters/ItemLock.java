package com.piaggio.bike.ui.reminder.adapters;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemLock.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000f\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/piaggio/bike/ui/reminder/adapters/ItemLock;", "Lcom/piaggio/bike/ui/reminder/adapters/BaseItem;", "iconResId", "", "title", "", "description", "dueDescription", "expired", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getIconResId", "()I", "getTitle", "()Ljava/lang/String;", "getDescription", "getDueDescription", "setDueDescription", "(Ljava/lang/String;)V", "getExpired", "()Z", "type", "Lcom/piaggio/bike/ui/reminder/adapters/BaseItem$Type;", "getType", "()Lcom/piaggio/bike/ui/reminder/adapters/BaseItem$Type;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ItemLock implements BaseItem {
    private final String description;
    private String dueDescription;
    private final boolean expired;
    private final int iconResId;
    private final String title;
    private final BaseItem.Type type;

    public ItemLock(int i, String title, String description, String dueDescription, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(dueDescription, "dueDescription");
        this.iconResId = i;
        this.title = title;
        this.description = description;
        this.dueDescription = dueDescription;
        this.expired = z;
        this.type = BaseItem.Type.ITEM;
    }

    public final int getIconResId() {
        return this.iconResId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDueDescription() {
        return this.dueDescription;
    }

    public final void setDueDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dueDescription = str;
    }

    public final boolean getExpired() {
        return this.expired;
    }

    @Override // com.piaggio.bike.ui.reminder.adapters.BaseItem
    public BaseItem.Type getType() {
        return this.type;
    }
}
