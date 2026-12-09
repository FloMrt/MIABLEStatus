package org.apache.olingo.odata2.core.batch;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.olingo.odata2.api.client.batch.BatchQueryPart;

/* JADX INFO: loaded from: classes5.dex */
public class BatchQueryPartImpl extends BatchQueryPart {
    private static final String GET = "GET";
    private String contentId;
    private Map<String, String> headers = new HashMap();
    private String method;
    private String uri;

    @Override // org.apache.olingo.odata2.api.client.batch.BatchQueryPart
    public Map<String, String> getHeaders() {
        return Collections.unmodifiableMap(this.headers);
    }

    @Override // org.apache.olingo.odata2.api.client.batch.BatchQueryPart
    public String getMethod() {
        return this.method;
    }

    @Override // org.apache.olingo.odata2.api.client.batch.BatchQueryPart
    public String getUri() {
        return this.uri;
    }

    @Override // org.apache.olingo.odata2.api.client.batch.BatchQueryPart
    public String getContentId() {
        return this.contentId;
    }

    public class BatchQueryRequestBuilderImpl extends BatchQueryPart.BatchQueryPartBuilder {
        private String contentId;
        private Map<String, String> headers = new HashMap();
        private String method;
        private String uri;

        public BatchQueryRequestBuilderImpl() {
        }

        @Override // org.apache.olingo.odata2.api.client.batch.BatchQueryPart.BatchQueryPartBuilder
        public BatchQueryPart build() {
            String str = this.method;
            if (str != null && this.uri != null) {
                BatchQueryPartImpl.this.method = str;
                BatchQueryPartImpl.this.headers = this.headers;
                BatchQueryPartImpl.this.uri = this.uri;
                BatchQueryPartImpl.this.contentId = this.contentId;
                return BatchQueryPartImpl.this;
            }
            throw new IllegalArgumentException();
        }

        @Override // org.apache.olingo.odata2.api.client.batch.BatchQueryPart.BatchQueryPartBuilder
        public BatchQueryPart.BatchQueryPartBuilder headers(Map<String, String> map) {
            this.headers = map;
            return this;
        }

        @Override // org.apache.olingo.odata2.api.client.batch.BatchQueryPart.BatchQueryPartBuilder
        public BatchQueryPart.BatchQueryPartBuilder uri(String str) {
            this.uri = str;
            return this;
        }

        @Override // org.apache.olingo.odata2.api.client.batch.BatchQueryPart.BatchQueryPartBuilder
        public BatchQueryPart.BatchQueryPartBuilder method(String str) {
            if (str != null && str.matches("GET")) {
                this.method = str;
                return this;
            }
            throw new IllegalArgumentException();
        }

        @Override // org.apache.olingo.odata2.api.client.batch.BatchQueryPart.BatchQueryPartBuilder
        public BatchQueryPart.BatchQueryPartBuilder contentId(String str) {
            this.contentId = str;
            return this;
        }
    }
}
