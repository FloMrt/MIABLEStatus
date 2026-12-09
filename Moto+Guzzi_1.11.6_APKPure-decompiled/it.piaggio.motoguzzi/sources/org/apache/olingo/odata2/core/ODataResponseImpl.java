package org.apache.olingo.odata2.core;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import org.apache.olingo.odata2.api.commons.HttpStatusCodes;
import org.apache.olingo.odata2.api.processor.ODataResponse;

/* JADX INFO: loaded from: classes5.dex */
public class ODataResponseImpl extends ODataResponse {
    private Object entity;
    private HashMap<String, String> headers;
    private HttpStatusCodes status;

    @Override // org.apache.olingo.odata2.api.processor.ODataResponse
    public HttpStatusCodes getStatus() {
        return this.status;
    }

    @Override // org.apache.olingo.odata2.api.processor.ODataResponse
    public Object getEntity() {
        return this.entity;
    }

    @Override // org.apache.olingo.odata2.api.processor.ODataResponse
    public void close() throws IOException {
        Object obj = this.entity;
        if (obj == null || !(obj instanceof Closeable)) {
            return;
        }
        ((Closeable) obj).close();
    }

    @Override // org.apache.olingo.odata2.api.processor.ODataResponse
    public String getHeader(String str) {
        return this.headers.get(str);
    }

    @Override // org.apache.olingo.odata2.api.processor.ODataResponse
    public Set<String> getHeaderNames() {
        return this.headers.keySet();
    }

    @Override // org.apache.olingo.odata2.api.processor.ODataResponse
    public String getIdLiteral() {
        return this.headers.get("Location");
    }

    @Override // org.apache.olingo.odata2.api.processor.ODataResponse
    public String getETag() {
        return this.headers.get("ETag");
    }

    @Override // org.apache.olingo.odata2.api.processor.ODataResponse
    public String getContentHeader() {
        return this.headers.get("Content-Type");
    }

    @Override // org.apache.olingo.odata2.api.processor.ODataResponse
    public boolean containsHeader(String str) {
        Iterator<String> it2 = this.headers.keySet().iterator();
        while (it2.hasNext()) {
            if (it2.next().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public class ODataResponseBuilderImpl extends ODataResponse.ODataResponseBuilder {
        private Object entity;
        private HashMap<String, String> headers = new HashMap<>();
        private HttpStatusCodes status;

        public ODataResponseBuilderImpl() {
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataResponse.ODataResponseBuilder
        public ODataResponse build() {
            ODataResponseImpl.this.status = this.status;
            ODataResponseImpl.this.entity = this.entity;
            ODataResponseImpl.this.headers = this.headers;
            return ODataResponseImpl.this;
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataResponse.ODataResponseBuilder
        public ODataResponse.ODataResponseBuilder status(HttpStatusCodes httpStatusCodes) {
            this.status = httpStatusCodes;
            return this;
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataResponse.ODataResponseBuilder
        public ODataResponse.ODataResponseBuilder entity(Object obj) {
            this.entity = obj;
            return this;
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataResponse.ODataResponseBuilder
        public ODataResponse.ODataResponseBuilder header(String str, String str2) {
            if (str2 == null) {
                this.headers.remove(str);
                return this;
            }
            this.headers.put(str, str2);
            return this;
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataResponse.ODataResponseBuilder
        public ODataResponse.ODataResponseBuilder idLiteral(String str) {
            return header("Location", str);
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataResponse.ODataResponseBuilder
        public ODataResponse.ODataResponseBuilder eTag(String str) {
            return header("ETag", str);
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataResponse.ODataResponseBuilder
        public ODataResponse.ODataResponseBuilder contentHeader(String str) {
            return header("Content-Type", str);
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataResponse.ODataResponseBuilder
        protected ODataResponse.ODataResponseBuilder fromResponse(ODataResponse oDataResponse) {
            this.status = oDataResponse.getStatus();
            this.entity = oDataResponse.getEntity();
            this.headers = new HashMap<>();
            for (String str : oDataResponse.getHeaderNames()) {
                this.headers.put(str, oDataResponse.getHeader(str));
            }
            return this;
        }
    }
}
