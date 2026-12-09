package org.apache.olingo.odata2.api.batch;

import java.util.List;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.api.rt.RuntimeDelegate;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BatchResponsePart implements BatchParserResult {
    public abstract List<ODataResponse> getResponses();

    public abstract boolean isChangeSet();

    public static BatchResponsePartBuilder responses(List<ODataResponse> list) {
        return newBuilder().responses(list);
    }

    public static BatchResponsePartBuilder changeSet(boolean z) {
        return newBuilder().changeSet(z);
    }

    public static BatchResponsePartBuilder newBuilder() {
        return BatchResponsePartBuilder.newInstance();
    }

    public static abstract class BatchResponsePartBuilder {
        public abstract BatchResponsePart build();

        public abstract BatchResponsePartBuilder changeSet(boolean z);

        public abstract BatchResponsePartBuilder responses(List<ODataResponse> list);

        /* JADX INFO: Access modifiers changed from: private */
        public static BatchResponsePartBuilder newInstance() {
            return RuntimeDelegate.createBatchResponsePartBuilder();
        }
    }
}
