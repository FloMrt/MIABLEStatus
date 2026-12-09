package org.apache.olingo.odata2.core.batch;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.olingo.odata2.api.client.batch.BatchChangeSet;
import org.apache.olingo.odata2.api.client.batch.BatchChangeSetPart;

/* JADX INFO: loaded from: classes5.dex */
public class BatchChangeSetImpl extends BatchChangeSet {
    private List<BatchChangeSetPart> requests = new ArrayList();

    @Override // org.apache.olingo.odata2.api.client.batch.BatchChangeSet
    public void add(BatchChangeSetPart batchChangeSetPart) {
        this.requests.add(batchChangeSetPart);
    }

    @Override // org.apache.olingo.odata2.api.client.batch.BatchChangeSet
    public List<BatchChangeSetPart> getChangeSetParts() {
        return Collections.unmodifiableList(this.requests);
    }

    public class BatchChangeSetBuilderImpl extends BatchChangeSet.BatchChangeSetBuilder {
        public BatchChangeSetBuilderImpl() {
        }

        @Override // org.apache.olingo.odata2.api.client.batch.BatchChangeSet.BatchChangeSetBuilder
        public BatchChangeSet build() {
            return BatchChangeSetImpl.this;
        }
    }
}
