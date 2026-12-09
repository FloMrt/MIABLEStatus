package com.piaggio.bike.data.sos.model;

import androidx.core.app.NotificationCompat;
import com.facebook.internal.AnalyticsEvents;
import com.piaggio.bike.ui.sos.model.SosEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SosSendingEventState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/data/sos/model/SosSendingEventState;", "", "<init>", "()V", "Idle", "Countdown", AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_CANCELLED, "Sending", "Sent", "Error", "Lcom/piaggio/bike/data/sos/model/SosSendingEventState$Cancelled;", "Lcom/piaggio/bike/data/sos/model/SosSendingEventState$Countdown;", "Lcom/piaggio/bike/data/sos/model/SosSendingEventState$Error;", "Lcom/piaggio/bike/data/sos/model/SosSendingEventState$Idle;", "Lcom/piaggio/bike/data/sos/model/SosSendingEventState$Sending;", "Lcom/piaggio/bike/data/sos/model/SosSendingEventState$Sent;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SosSendingEventState {
    public /* synthetic */ SosSendingEventState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SosSendingEventState() {
    }

    /* JADX INFO: compiled from: SosSendingEventState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/data/sos/model/SosSendingEventState$Idle;", "Lcom/piaggio/bike/data/sos/model/SosSendingEventState;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Idle extends SosSendingEventState {
        public static final Idle INSTANCE = new Idle();

        private Idle() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SosSendingEventState.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/sos/model/SosSendingEventState$Countdown;", "Lcom/piaggio/bike/data/sos/model/SosSendingEventState;", "remainingSeconds", "", "<init>", "(I)V", "getRemainingSeconds", "()I", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Countdown extends SosSendingEventState {
        private final int remainingSeconds;

        public Countdown(int i) {
            super(null);
            this.remainingSeconds = i;
        }

        public final int getRemainingSeconds() {
            return this.remainingSeconds;
        }
    }

    /* JADX INFO: compiled from: SosSendingEventState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/data/sos/model/SosSendingEventState$Cancelled;", "Lcom/piaggio/bike/data/sos/model/SosSendingEventState;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Cancelled extends SosSendingEventState {
        public static final Cancelled INSTANCE = new Cancelled();

        private Cancelled() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SosSendingEventState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/piaggio/bike/data/sos/model/SosSendingEventState$Sending;", "Lcom/piaggio/bike/data/sos/model/SosSendingEventState;", "<init>", "()V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Sending extends SosSendingEventState {
        public static final Sending INSTANCE = new Sending();

        private Sending() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: SosSendingEventState.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/sos/model/SosSendingEventState$Sent;", "Lcom/piaggio/bike/data/sos/model/SosSendingEventState;", NotificationCompat.CATEGORY_EVENT, "Lcom/piaggio/bike/ui/sos/model/SosEvent;", "<init>", "(Lcom/piaggio/bike/ui/sos/model/SosEvent;)V", "getEvent", "()Lcom/piaggio/bike/ui/sos/model/SosEvent;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Sent extends SosSendingEventState {
        private final SosEvent event;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Sent(SosEvent event) {
            super(null);
            Intrinsics.checkNotNullParameter(event, "event");
            this.event = event;
        }

        public final SosEvent getEvent() {
            return this.event;
        }
    }

    /* JADX INFO: compiled from: SosSendingEventState.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/data/sos/model/SosSendingEventState$Error;", "Lcom/piaggio/bike/data/sos/model/SosSendingEventState;", "error", "", "<init>", "(Ljava/lang/Throwable;)V", "getError", "()Ljava/lang/Throwable;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Error extends SosSendingEventState {
        private final Throwable error;

        /* JADX WARN: Multi-variable type inference failed */
        public Error() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Error(Throwable th) {
            super(null);
            this.error = th;
        }

        public /* synthetic */ Error(Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : th);
        }

        public final Throwable getError() {
            return this.error;
        }
    }
}
