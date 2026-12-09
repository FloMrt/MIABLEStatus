package com.piaggio.bike.connection.event;

import com.dquid.dquidpmp2.btrouter.event.InquiryEnd;
import com.dquid.dquidpmp2.btrouter.event.InquiryEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;

/* JADX INFO: compiled from: InquiryEvent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/connection/event/InquiryEvent;", "", "<init>", "()V", "Entry", XmlMetadataConstants.EDM_ASSOCIATION_END, "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InquiryEvent {

    /* JADX INFO: compiled from: InquiryEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/InquiryEvent$Entry;", "", "inquiryEntry", "Lcom/dquid/dquidpmp2/btrouter/event/InquiryEntry;", "<init>", "(Lcom/dquid/dquidpmp2/btrouter/event/InquiryEntry;)V", "getInquiryEntry", "()Lcom/dquid/dquidpmp2/btrouter/event/InquiryEntry;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Entry {
        private final InquiryEntry inquiryEntry;

        public Entry(InquiryEntry inquiryEntry) {
            Intrinsics.checkNotNullParameter(inquiryEntry, "inquiryEntry");
            this.inquiryEntry = inquiryEntry;
        }

        public final InquiryEntry getInquiryEntry() {
            return this.inquiryEntry;
        }
    }

    /* JADX INFO: compiled from: InquiryEvent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/connection/event/InquiryEvent$End;", "", "inquiryEnd", "Lcom/dquid/dquidpmp2/btrouter/event/InquiryEnd;", "<init>", "(Lcom/dquid/dquidpmp2/btrouter/event/InquiryEnd;)V", "getInquiryEnd", "()Lcom/dquid/dquidpmp2/btrouter/event/InquiryEnd;", "connection_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class End {
        private final InquiryEnd inquiryEnd;

        public End(InquiryEnd inquiryEnd) {
            Intrinsics.checkNotNullParameter(inquiryEnd, "inquiryEnd");
            this.inquiryEnd = inquiryEnd;
        }

        public final InquiryEnd getInquiryEnd() {
            return this.inquiryEnd;
        }
    }
}
