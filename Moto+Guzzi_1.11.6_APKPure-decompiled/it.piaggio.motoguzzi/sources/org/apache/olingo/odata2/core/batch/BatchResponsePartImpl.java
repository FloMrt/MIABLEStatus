package org.apache.olingo.odata2.core.batch;

import java.util.List;
import org.apache.olingo.odata2.api.batch.BatchResponsePart;
import org.apache.olingo.odata2.api.processor.ODataResponse;

/* JADX INFO: loaded from: classes5.dex */
public class BatchResponsePartImpl extends BatchResponsePart {
    private boolean isChangeSet;
    private List<ODataResponse> responses;

    @Override // org.apache.olingo.odata2.api.batch.BatchResponsePart
    public List<ODataResponse> getResponses() {
        return this.responses;
    }

    @Override // org.apache.olingo.odata2.api.batch.BatchResponsePart
    public boolean isChangeSet() {
        return this.isChangeSet;
    }

    public class BatchResponsePartBuilderImpl extends BatchResponsePart.BatchResponsePartBuilder {
        private boolean isChangeSet;
        private List<ODataResponse> responses;

        public BatchResponsePartBuilderImpl() {
        }

        @Override // org.apache.olingo.odata2.api.batch.BatchResponsePart.BatchResponsePartBuilder
        public BatchResponsePart build() {
            BatchResponsePartImpl.this.responses = this.responses;
            BatchResponsePartImpl.this.isChangeSet = this.isChangeSet;
            return BatchResponsePartImpl.this;
        }

        @Override // org.apache.olingo.odata2.api.batch.BatchResponsePart.BatchResponsePartBuilder
        public BatchResponsePart.BatchResponsePartBuilder responses(List<ODataResponse> list) {
            this.responses = list;
            return this;
        }

        @Override // org.apache.olingo.odata2.api.batch.BatchResponsePart.BatchResponsePartBuilder
        public BatchResponsePart.BatchResponsePartBuilder changeSet(boolean z) {
            this.isChangeSet = z;
            return this;
        }
    }
}
