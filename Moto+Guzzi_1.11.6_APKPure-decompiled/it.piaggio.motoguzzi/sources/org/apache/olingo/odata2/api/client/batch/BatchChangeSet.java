package org.apache.olingo.odata2.api.client.batch;

import java.util.List;
import org.apache.olingo.odata2.api.rt.RuntimeDelegate;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BatchChangeSet implements BatchPart {
    public abstract void add(BatchChangeSetPart batchChangeSetPart);

    public abstract List<BatchChangeSetPart> getChangeSetParts();

    public static BatchChangeSetBuilder newBuilder() {
        return BatchChangeSetBuilder.newInstance();
    }

    public static abstract class BatchChangeSetBuilder {
        public abstract BatchChangeSet build();

        protected BatchChangeSetBuilder() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static BatchChangeSetBuilder newInstance() {
            return RuntimeDelegate.createBatchChangeSetBuilder();
        }
    }
}
