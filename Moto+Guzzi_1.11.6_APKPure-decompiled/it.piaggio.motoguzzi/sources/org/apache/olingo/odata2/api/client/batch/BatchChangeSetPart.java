package org.apache.olingo.odata2.api.client.batch;

import java.util.Map;
import org.apache.olingo.odata2.api.rt.RuntimeDelegate;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BatchChangeSetPart {
    public abstract Object getBody();

    public abstract byte[] getBodyAsBytes();

    public abstract String getContentId();

    public abstract Map<String, String> getHeaders();

    public abstract String getMethod();

    public abstract String getUri();

    public static BatchChangeSetPartBuilder headers(Map<String, String> map) {
        return newBuilder().headers(map);
    }

    public static BatchChangeSetPartBuilder body(String str) {
        return newBuilder().body(str);
    }

    public static BatchChangeSetPartBuilder body(byte[] bArr) {
        return newBuilder().body(bArr);
    }

    public static BatchChangeSetPartBuilder uri(String str) {
        return newBuilder().uri(str);
    }

    public static BatchChangeSetPartBuilder method(String str) {
        return newBuilder().method(str);
    }

    public static BatchChangeSetPartBuilder contentId(String str) {
        return newBuilder().contentId(str);
    }

    public static BatchChangeSetPartBuilder newBuilder() {
        return BatchChangeSetPartBuilder.newInstance();
    }

    public static abstract class BatchChangeSetPartBuilder {
        public abstract BatchChangeSetPartBuilder body(String str);

        public abstract BatchChangeSetPartBuilder body(byte[] bArr);

        public abstract BatchChangeSetPart build();

        public abstract BatchChangeSetPartBuilder contentId(String str);

        public abstract BatchChangeSetPartBuilder headers(Map<String, String> map);

        public abstract BatchChangeSetPartBuilder method(String str);

        public abstract BatchChangeSetPartBuilder uri(String str);

        protected BatchChangeSetPartBuilder() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static BatchChangeSetPartBuilder newInstance() {
            return RuntimeDelegate.createBatchChangeSetPartBuilder();
        }
    }
}
