package com.piaggio.bike.ui.device.adapters;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HeaderItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/piaggio/bike/ui/device/adapters/HeaderItem;", "Lcom/piaggio/bike/ui/device/adapters/DeviceBaseItem;", "text", "", "<init>", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "type", "", "getType", "()I", "name", "getName", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HeaderItem implements DeviceBaseItem {
    private final String text;

    public HeaderItem(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
    }

    public final String getText() {
        return this.text;
    }

    @Override // com.piaggio.bike.ui.device.adapters.DeviceBaseItem
    public int getType() {
        return DeviceBaseItem.INSTANCE.getTYPE_HEADER();
    }

    @Override // com.piaggio.bike.ui.device.adapters.DeviceBaseItem
    /* JADX INFO: renamed from: getName, reason: from getter */
    public String getText() {
        return this.text;
    }
}
