package org.apache.olingo.odata2.api.client.batch;

import java.util.Map;
import org.apache.olingo.odata2.api.rt.RuntimeDelegate;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BatchQueryPart implements BatchPart {
    public abstract String getContentId();

    public abstract Map<String, String> getHeaders();

    public abstract String getMethod();

    public abstract String getUri();

    public static BatchQueryPartBuilder headers(Map<String, String> map) {
        return newBuilder().headers(map);
    }

    public static BatchQueryPartBuilder uri(String str) {
        return newBuilder().uri(str);
    }

    public static BatchQueryPartBuilder method(String str) {
        return newBuilder().method(str);
    }

    public static BatchQueryPartBuilder contentId(String str) {
        return newBuilder().contentId(str);
    }

    public static BatchQueryPartBuilder newBuilder() {
        return BatchQueryPartBuilder.newInstance();
    }

    public static abstract class BatchQueryPartBuilder {
        public abstract BatchQueryPart build();

        public abstract BatchQueryPartBuilder contentId(String str);

        public abstract BatchQueryPartBuilder headers(Map<String, String> map);

        public abstract BatchQueryPartBuilder method(String str);

        public abstract BatchQueryPartBuilder uri(String str);

        protected BatchQueryPartBuilder() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static BatchQueryPartBuilder newInstance() {
            return RuntimeDelegate.createBatchQueryPartBuilder();
        }
    }
}
