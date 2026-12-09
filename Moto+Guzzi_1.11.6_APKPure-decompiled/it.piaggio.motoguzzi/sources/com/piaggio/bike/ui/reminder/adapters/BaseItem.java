package com.piaggio.bike.ui.reminder.adapters;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;

/* JADX INFO: compiled from: BaseItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0006R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/reminder/adapters/BaseItem;", "", "type", "Lcom/piaggio/bike/ui/reminder/adapters/BaseItem$Type;", "getType", "()Lcom/piaggio/bike/ui/reminder/adapters/BaseItem$Type;", XmlMetadataConstants.EDM_TYPE, "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BaseItem {

    /* JADX INFO: compiled from: BaseItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/piaggio/bike/ui/reminder/adapters/BaseItem$Type;", "", "<init>", "(Ljava/lang/String;I)V", "HEADER", "ITEM", "EMPTY", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        HEADER,
        ITEM,
        EMPTY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    Type getType();
}
