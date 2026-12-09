package com.piaggio.bike.ui.device.adapters;

import com.dquid.dquidpmp2.btrouter.event.InquiryEntry;
import com.onesignal.notifications.internal.bundle.impl.NotificationBundleProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.olingo.odata2.core.ep.util.FormatXml;

/* JADX INFO: compiled from: DeviceItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\u0014\u0010 \u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\"H\u0096\u0082\u0004J\n\u0010#\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\"\u0010\u0014\u001a\u0004\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001a\u0010\u001e\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001b¨\u0006$"}, d2 = {"Lcom/piaggio/bike/ui/device/adapters/DeviceItem;", "Lcom/piaggio/bike/ui/device/adapters/DeviceBaseItem;", "name", "", "tableRow", "", "<init>", "(Ljava/lang/String;I)V", FormatXml.ATOM_ENTRY, "Lcom/dquid/dquidpmp2/btrouter/event/InquiryEntry;", "(Lcom/dquid/dquidpmp2/btrouter/event/InquiryEntry;)V", "getName", "()Ljava/lang/String;", "type", "getType", "()I", "text", "getText", "getTableRow", "value", "inquiryEntry", "getInquiryEntry", "()Lcom/dquid/dquidpmp2/btrouter/event/InquiryEntry;", "isConnected", "", "()Z", "setConnected", "(Z)V", "isPaired", "setPaired", "isOther", "setOther", "equals", NotificationBundleProcessor.PUSH_MINIFIED_BUTTONS_LIST, "", "hashCode", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeviceItem implements DeviceBaseItem {
    private InquiryEntry inquiryEntry;
    private boolean isConnected;
    private boolean isOther;
    private boolean isPaired;
    private final int tableRow;
    private final String text;
    private final int type;

    @Override // com.piaggio.bike.ui.device.adapters.DeviceBaseItem
    /* JADX INFO: renamed from: getName, reason: from getter */
    public String getText() {
        return this.text;
    }

    @Override // com.piaggio.bike.ui.device.adapters.DeviceBaseItem
    public int getType() {
        return this.type;
    }

    public final String getText() {
        return this.text;
    }

    public final int getTableRow() {
        return this.tableRow;
    }

    public final InquiryEntry getInquiryEntry() {
        return this.inquiryEntry;
    }

    /* JADX INFO: renamed from: isConnected, reason: from getter */
    public final boolean getIsConnected() {
        return this.isConnected;
    }

    public final void setConnected(boolean z) {
        this.isConnected = z;
    }

    /* JADX INFO: renamed from: isPaired, reason: from getter */
    public final boolean getIsPaired() {
        return this.isPaired;
    }

    public final void setPaired(boolean z) {
        this.isPaired = z;
    }

    /* JADX INFO: renamed from: isOther, reason: from getter */
    public final boolean getIsOther() {
        return this.isOther;
    }

    public final void setOther(boolean z) {
        this.isOther = z;
    }

    public DeviceItem(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.type = DeviceBaseItem.INSTANCE.getTYPE_DEVICE();
        this.text = name;
        this.tableRow = i;
        this.inquiryEntry = null;
    }

    public DeviceItem(InquiryEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.type = DeviceBaseItem.INSTANCE.getTYPE_DEVICE();
        this.inquiryEntry = entry;
        String friendlyName = entry.getFriendlyName();
        Intrinsics.checkNotNullExpressionValue(friendlyName, "getFriendlyName(...)");
        this.text = friendlyName;
        this.tableRow = entry.getEntryNumber();
    }

    public boolean equals(Object o) {
        DeviceItem deviceItem = o instanceof DeviceItem ? (DeviceItem) o : null;
        return deviceItem != null && this.tableRow == deviceItem.tableRow;
    }

    public int hashCode() {
        return (((super.hashCode() * 31) + this.text.hashCode()) * 31) + this.tableRow;
    }
}
