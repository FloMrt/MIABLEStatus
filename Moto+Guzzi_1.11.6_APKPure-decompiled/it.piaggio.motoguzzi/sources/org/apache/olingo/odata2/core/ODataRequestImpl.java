package org.apache.olingo.odata2.core;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.olingo.odata2.api.commons.ODataHttpMethod;
import org.apache.olingo.odata2.api.processor.ODataRequest;
import org.apache.olingo.odata2.api.uri.PathInfo;
import org.apache.olingo.odata2.core.commons.ContentType;

/* JADX INFO: loaded from: classes5.dex */
public class ODataRequestImpl extends ODataRequest {
    private List<String> acceptHeaders;
    private List<Locale> acceptableLanguages;
    private Map<String, List<String>> allQueryParameters;
    private InputStream body;
    private ContentType contentType;
    private String httpMethod;
    private ODataHttpMethod method;
    private PathInfo pathInfo;
    private Map<String, String> queryParameters;
    private CaseInsensitiveMap requestHeaders = new CaseInsensitiveMap();

    @Override // org.apache.olingo.odata2.api.processor.ODataRequest
    public Map<String, String> getQueryParameters() {
        return this.queryParameters;
    }

    @Override // org.apache.olingo.odata2.api.processor.ODataRequest
    public List<String> getAcceptHeaders() {
        return this.acceptHeaders;
    }

    @Override // org.apache.olingo.odata2.api.processor.ODataRequest
    public String getContentType() {
        ContentType contentType = this.contentType;
        if (contentType == null) {
            return null;
        }
        return contentType.toContentTypeString();
    }

    @Override // org.apache.olingo.odata2.api.processor.ODataRequest
    public List<Locale> getAcceptableLanguages() {
        return this.acceptableLanguages;
    }

    @Override // org.apache.olingo.odata2.api.processor.ODataRequest
    public String getRequestHeaderValue(String str) {
        List<String> list = this.requestHeaders.get(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override // org.apache.olingo.odata2.api.processor.ODataRequest
    public Map<String, List<String>> getRequestHeaders() {
        return this.requestHeaders;
    }

    @Override // org.apache.olingo.odata2.api.processor.ODataRequest
    public InputStream getBody() {
        return this.body;
    }

    @Override // org.apache.olingo.odata2.api.processor.ODataRequest
    public ODataHttpMethod getMethod() {
        return this.method;
    }

    @Override // org.apache.olingo.odata2.api.processor.ODataRequest
    public String getHttpMethod() {
        return this.httpMethod;
    }

    @Override // org.apache.olingo.odata2.api.processor.ODataRequest
    public PathInfo getPathInfo() {
        return this.pathInfo;
    }

    @Override // org.apache.olingo.odata2.api.processor.ODataRequest
    public Map<String, List<String>> getAllQueryParameters() {
        return this.allQueryParameters;
    }

    public class ODataRequestBuilderImpl extends ODataRequest.ODataRequestBuilder {
        private List<String> acceptHeaders;
        private List<Locale> acceptableLanguages;
        private Map<String, List<String>> allQueryParameters = new HashMap();
        private InputStream body;
        private ContentType contentType;
        private String httpMethod;
        private ODataHttpMethod method;
        private PathInfo pathInfo;
        private CaseInsensitiveMap requestHeaders;

        public ODataRequestBuilderImpl() {
            this.requestHeaders = new CaseInsensitiveMap();
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataRequest.ODataRequestBuilder
        public ODataRequest build() {
            ODataRequestImpl.this.method = this.method;
            ODataRequestImpl.this.httpMethod = this.httpMethod;
            ODataRequestImpl.this.requestHeaders = this.requestHeaders;
            ODataRequestImpl.this.body = this.body;
            ODataRequestImpl.this.pathInfo = this.pathInfo;
            ODataRequestImpl.this.queryParameters = convertMultiMaptoSingleMap(this.allQueryParameters);
            ODataRequestImpl.this.allQueryParameters = this.allQueryParameters;
            ODataRequestImpl.this.acceptHeaders = this.acceptHeaders;
            ODataRequestImpl.this.contentType = this.contentType;
            ODataRequestImpl.this.acceptableLanguages = this.acceptableLanguages;
            return ODataRequestImpl.this;
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataRequest.ODataRequestBuilder
        public ODataRequest.ODataRequestBuilder requestHeaders(Map<String, List<String>> map) {
            this.requestHeaders = new CaseInsensitiveMap();
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                this.requestHeaders.put(entry.getKey(), entry.getValue());
            }
            return this;
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataRequest.ODataRequestBuilder
        public ODataRequest.ODataRequestBuilder httpMethod(String str) {
            this.httpMethod = str;
            return this;
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataRequest.ODataRequestBuilder
        public ODataRequest.ODataRequestBuilder body(InputStream inputStream) {
            this.body = inputStream;
            return this;
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataRequest.ODataRequestBuilder
        public ODataRequest.ODataRequestBuilder pathInfo(PathInfo pathInfo) {
            this.pathInfo = pathInfo;
            return this;
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataRequest.ODataRequestBuilder
        public ODataRequest.ODataRequestBuilder method(ODataHttpMethod oDataHttpMethod) {
            this.method = oDataHttpMethod;
            return this;
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataRequest.ODataRequestBuilder
        public ODataRequest.ODataRequestBuilder acceptableLanguages(List<Locale> list) {
            this.acceptableLanguages = list;
            return this;
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataRequest.ODataRequestBuilder
        public ODataRequest.ODataRequestBuilder acceptHeaders(List<String> list) {
            this.acceptHeaders = list;
            return this;
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataRequest.ODataRequestBuilder
        public ODataRequest.ODataRequestBuilder queryParameters(Map<String, String> map) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                LinkedList linkedList = new LinkedList();
                linkedList.add(entry.getValue());
                this.allQueryParameters.put(entry.getKey(), linkedList);
            }
            return this;
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataRequest.ODataRequestBuilder
        public ODataRequest.ODataRequestBuilder allQueryParameters(Map<String, List<String>> map) {
            this.allQueryParameters = new HashMap(map);
            return this;
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataRequest.ODataRequestBuilder
        public ODataRequest.ODataRequestBuilder contentType(String str) {
            this.contentType = ContentType.create(str);
            return this;
        }

        @Override // org.apache.olingo.odata2.api.processor.ODataRequest.ODataRequestBuilder
        public ODataRequest.ODataRequestBuilder fromRequest(ODataRequest oDataRequest) {
            this.pathInfo = oDataRequest.getPathInfo();
            this.method = oDataRequest.getMethod();
            this.httpMethod = oDataRequest.getHttpMethod();
            this.body = oDataRequest.getBody();
            if (oDataRequest.getContentType() != null) {
                this.contentType = ContentType.create(oDataRequest.getContentType());
            }
            this.requestHeaders = new CaseInsensitiveMap();
            for (Map.Entry<String, List<String>> entry : oDataRequest.getRequestHeaders().entrySet()) {
                this.requestHeaders.put(entry.getKey(), entry.getValue());
            }
            if (oDataRequest.getAcceptHeaders() != null) {
                this.acceptHeaders = new ArrayList();
                Iterator<String> it2 = oDataRequest.getAcceptHeaders().iterator();
                while (it2.hasNext()) {
                    this.acceptHeaders.add(it2.next());
                }
            }
            if (oDataRequest.getAcceptableLanguages() != null) {
                this.acceptableLanguages = new ArrayList();
                Iterator<Locale> it3 = oDataRequest.getAcceptableLanguages().iterator();
                while (it3.hasNext()) {
                    this.acceptableLanguages.add(it3.next());
                }
            }
            if (oDataRequest.getAllQueryParameters() != null) {
                this.allQueryParameters = new HashMap();
                Iterator<Map.Entry<String, List<String>>> it4 = oDataRequest.getAllQueryParameters().entrySet().iterator();
                while (it4.hasNext()) {
                    String key = it4.next().getKey();
                    this.allQueryParameters.put(key, oDataRequest.getAllQueryParameters().get(key));
                }
            }
            return this;
        }

        private <T, K> Map<T, K> convertMultiMaptoSingleMap(Map<T, List<K>> map) {
            HashMap map2 = new HashMap();
            for (Map.Entry<T, List<K>> entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue().get(0));
            }
            return map2;
        }
    }

    private class CaseInsensitiveMap extends HashMap<String, List<String>> {
        private static final long serialVersionUID = 1;

        private CaseInsensitiveMap() {
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public List<String> put(String str, List<String> list) {
            return (List) super.put(str.toLowerCase(), list);
        }

        public List<String> get(String str) {
            return (List) super.get((Object) str.toLowerCase());
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public List<String> get(Object obj) {
            return (List) super.get((Object) ((String) obj).toLowerCase());
        }
    }
}
