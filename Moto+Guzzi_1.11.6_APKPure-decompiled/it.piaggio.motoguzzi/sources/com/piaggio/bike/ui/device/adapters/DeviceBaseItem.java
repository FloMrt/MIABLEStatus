package com.piaggio.bike.ui.device.adapters;

import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceBaseItem.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/device/adapters/DeviceBaseItem;", "", "type", "", "getType", "()I", "name", "", "getName", "()Ljava/lang/String;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeviceBaseItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    String getName();

    int getType();

    /* JADX INFO: compiled from: DeviceBaseItem.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/device/adapters/DeviceBaseItem$Companion;", "", "<init>", "()V", "TYPE_DEVICE", "", "getTYPE_DEVICE", "()I", "TYPE_HEADER", "getTYPE_HEADER", "TYPE_EMPTY", "getTYPE_EMPTY", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final int TYPE_DEVICE = 860;
        private static final int TYPE_HEADER = 861;
        private static final int TYPE_EMPTY = 862;

        private Companion() {
        }

        public final int getTYPE_DEVICE() {
            return TYPE_DEVICE;
        }

        public final int getTYPE_HEADER() {
            return TYPE_HEADER;
        }

        public final int getTYPE_EMPTY() {
            return TYPE_EMPTY;
        }
    }
}
