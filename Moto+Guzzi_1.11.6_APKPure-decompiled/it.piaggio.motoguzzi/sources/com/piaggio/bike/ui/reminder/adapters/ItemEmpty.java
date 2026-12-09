package com.piaggio.bike.ui.reminder.adapters;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemEmpty.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/reminder/adapters/ItemEmpty;", "Lcom/piaggio/bike/ui/reminder/adapters/BaseItem;", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "type", "Lcom/piaggio/bike/ui/reminder/adapters/BaseItem$Type;", "getType", "()Lcom/piaggio/bike/ui/reminder/adapters/BaseItem$Type;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItemEmpty implements BaseItem {
    private final String name;
    private final BaseItem.Type type;

    public ItemEmpty(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.type = BaseItem.Type.EMPTY;
    }

    public final String getName() {
        return this.name;
    }

    @Override // com.piaggio.bike.ui.reminder.adapters.BaseItem
    public BaseItem.Type getType() {
        return this.type;
    }
}
