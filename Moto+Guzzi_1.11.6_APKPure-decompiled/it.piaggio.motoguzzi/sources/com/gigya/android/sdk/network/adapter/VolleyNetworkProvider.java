package com.gigya.android.sdk.network.adapter;

import android.content.Context;
import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.NoConnectionError;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.Volley;
import com.gigya.android.sdk.GigyaLogger;
import com.gigya.android.sdk.api.GigyaApiHttpRequest;
import com.gigya.android.sdk.api.GigyaApiRequest;
import com.gigya.android.sdk.api.IApiRequestFactory;
import com.gigya.android.sdk.network.GigyaError;
import com.gigya.android.sdk.utils.UrlUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import org.apache.olingo.odata2.core.commons.ContentType;

/* JADX INFO: loaded from: classes3.dex */
public class VolleyNetworkProvider extends NetworkProvider {
    private static final String LOG_TAG = "VolleyNetworkProvider";
    private Queue<HttpVolleyTask> _blockedQueue;
    private RequestQueue _requestQueue;

    VolleyNetworkProvider(IApiRequestFactory iApiRequestFactory, Context context) {
        super(iApiRequestFactory);
        this._blockedQueue = new ConcurrentLinkedQueue();
        this._requestQueue = Volley.newRequestQueue(context);
        VolleyLog.DEBUG = GigyaLogger.isDebug();
    }

    public static boolean isAvailable() {
        try {
            Class.forName("com.android.volley.toolbox.Volley");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.gigya.android.sdk.network.adapter.NetworkProvider
    public void addToQueue(GigyaApiRequest gigyaApiRequest, IRestAdapterCallback iRestAdapterCallback) {
        this._requestQueue.getCache().clear();
        if (this._blocked) {
            GigyaLogger.debug(LOG_TAG, "addToQueue: is blocked. adding to blocked queued - " + gigyaApiRequest.getApi());
            this._blockedQueue.add(new HttpVolleyTask(gigyaApiRequest, iRestAdapterCallback));
            return;
        }
        if (!this._blockedQueue.isEmpty()) {
            GigyaLogger.debug(LOG_TAG, "addToQueue: blockedQueue is empty releasing it - " + gigyaApiRequest.getApi());
            release();
        }
        GigyaLogger.debug(LOG_TAG, "addToQueue: adding to queue - " + gigyaApiRequest.getApi());
        this._requestFactory.sign(gigyaApiRequest);
        this._requestQueue.add(createRequest(gigyaApiRequest, iRestAdapterCallback, true));
    }

    @Override // com.gigya.android.sdk.network.adapter.NetworkProvider
    public void addToQueueUnsigned(GigyaApiRequest gigyaApiRequest, IRestAdapterCallback iRestAdapterCallback) {
        this._requestQueue.add(createRequest(gigyaApiRequest, iRestAdapterCallback, false));
    }

    @Override // com.gigya.android.sdk.network.adapter.NetworkProvider
    public void sendBlocking(GigyaApiRequest gigyaApiRequest, IRestAdapterCallback iRestAdapterCallback) {
        GigyaLogger.debug(LOG_TAG, "sendBlocking: " + gigyaApiRequest.getApi());
        this._requestQueue.getCache().clear();
        this._requestFactory.sign(gigyaApiRequest);
        this._requestQueue.add(createRequest(gigyaApiRequest, iRestAdapterCallback, true));
        this._blocked = true;
    }

    @Override // com.gigya.android.sdk.network.adapter.NetworkProvider
    public void release() {
        super.release();
        if (this._blockedQueue.isEmpty()) {
            return;
        }
        while (!this._blockedQueue.isEmpty()) {
            HttpVolleyTask httpVolleyTaskPoll = this._blockedQueue.poll();
            this._requestFactory.sign(httpVolleyTaskPoll.getRequest());
            VolleyNetworkRequest volleyNetworkRequestCreateRequest = createRequest(httpVolleyTaskPoll.getRequest(), httpVolleyTaskPoll.getNetworkCallbacks(), true);
            GigyaLogger.debug(LOG_TAG, "release: polled request  - " + volleyNetworkRequestCreateRequest.getUrl());
            this._requestQueue.add(volleyNetworkRequestCreateRequest);
        }
    }

    @Override // com.gigya.android.sdk.network.adapter.NetworkProvider
    public void cancel(String str) {
        if (str == null) {
            this._requestQueue.cancelAll(new RequestQueue.RequestFilter() { // from class: com.gigya.android.sdk.network.adapter.VolleyNetworkProvider.1
                public boolean apply(Request<?> request) {
                    return true;
                }
            });
            this._blockedQueue.clear();
            return;
        }
        this._requestQueue.cancelAll(str);
        if (this._blockedQueue.isEmpty()) {
            return;
        }
        Iterator<HttpVolleyTask> it2 = this._blockedQueue.iterator();
        while (it2.hasNext()) {
            if (it2.next().request.getTag().equals(str)) {
                it2.remove();
            }
        }
    }

    private static class HttpVolleyTask {
        private final IRestAdapterCallback networkCallbacks;
        private GigyaApiRequest request;

        private HttpVolleyTask(GigyaApiRequest gigyaApiRequest, IRestAdapterCallback iRestAdapterCallback) {
            this.request = gigyaApiRequest;
            this.networkCallbacks = iRestAdapterCallback;
        }

        public GigyaApiRequest getRequest() {
            return this.request;
        }

        public void setRequest(GigyaApiRequest gigyaApiRequest) {
            this.request = gigyaApiRequest;
        }

        public IRestAdapterCallback getNetworkCallbacks() {
            return this.networkCallbacks;
        }
    }

    private VolleyNetworkRequest createRequest(GigyaApiRequest gigyaApiRequest, final IRestAdapterCallback iRestAdapterCallback, boolean z) {
        final GigyaApiHttpRequest gigyaApiHttpRequestSign = z ? this._requestFactory.sign(gigyaApiRequest) : this._requestFactory.unsigned(gigyaApiRequest);
        return new VolleyNetworkRequest(gigyaApiRequest.getMethod().intValue(), gigyaApiHttpRequestSign.getUrl(), new Response.Listener<VolleyResponsePair>() { // from class: com.gigya.android.sdk.network.adapter.VolleyNetworkProvider.2
            public void onResponse(VolleyResponsePair volleyResponsePair) {
                GigyaLogger.debug("GigyaApiResponse", "ApiService: " + gigyaApiHttpRequestSign.getUrl() + "\n" + volleyResponsePair);
                IRestAdapterCallback iRestAdapterCallback2 = iRestAdapterCallback;
                if (iRestAdapterCallback2 != null) {
                    iRestAdapterCallback2.onResponse(volleyResponsePair.res, volleyResponsePair.date);
                }
            }
        }, new Response.ErrorListener() { // from class: com.gigya.android.sdk.network.adapter.VolleyNetworkProvider.3
            public void onErrorResponse(VolleyError volleyError) {
                if (volleyError instanceof NoConnectionError) {
                    GigyaError gigyaError = new GigyaError(400106, "User is not connected to the required network or to any network", null);
                    GigyaLogger.debug("GigyaApiResponse", "No network error");
                    IRestAdapterCallback iRestAdapterCallback2 = iRestAdapterCallback;
                    if (iRestAdapterCallback2 != null) {
                        iRestAdapterCallback2.onError(gigyaError);
                        return;
                    }
                    return;
                }
                GigyaError gigyaError2 = new GigyaError(volleyError.networkResponse != null ? volleyError.networkResponse.statusCode : 0, volleyError.getLocalizedMessage() == null ? "" : volleyError.getLocalizedMessage(), null);
                GigyaLogger.debug("GigyaApiResponse", "GigyaApiResponse: Error ApiService: " + gigyaApiHttpRequestSign.getUrl() + "\n" + gigyaError2.toString());
                IRestAdapterCallback iRestAdapterCallback3 = iRestAdapterCallback;
                if (iRestAdapterCallback3 != null) {
                    iRestAdapterCallback3.onError(gigyaError2);
                }
            }
        }, gigyaApiHttpRequestSign.getEncodedParams(), gigyaApiHttpRequestSign.getHeaders(), gigyaApiRequest.getTag());
    }

    private static class VolleyNetworkRequest extends Request<VolleyResponsePair> {
        private String _body;
        Map<String, String> _headers;
        private Response.Listener<VolleyResponsePair> _listener;
        private final Object _lock;

        VolleyNetworkRequest(int i, String str, Response.Listener<VolleyResponsePair> listener, Response.ErrorListener errorListener, String str2, Map<String, String> map, String str3) {
            super(i, str, errorListener);
            this._lock = new Object();
            setTag(str3);
            this._body = str2;
            this._headers = map;
            this._listener = listener;
            setShouldCache(false);
            setRetryPolicy(new DefaultRetryPolicy((int) TimeUnit.SECONDS.toMillis(30L), 0, 1.0f));
        }

        public Map<String, String> getHeaders() {
            HashMap map = new HashMap();
            map.put("Accept-Encoding", "gzip, deflate");
            map.put("connection", "close");
            Map<String, String> map2 = this._headers;
            if (map2 != null) {
                map.putAll(map2);
            }
            return map;
        }

        public byte[] getBody() throws AuthFailureError {
            String str = this._body;
            if (str != null) {
                return str.getBytes();
            }
            return super.getBody();
        }

        public void cancel() {
            super.cancel();
            synchronized (this._lock) {
                this._listener = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void deliverResponse(VolleyResponsePair volleyResponsePair) {
            Response.Listener<VolleyResponsePair> listener;
            synchronized (this._lock) {
                listener = this._listener;
            }
            if (listener != null) {
                listener.onResponse(volleyResponsePair);
            }
        }

        protected Response<VolleyResponsePair> parseNetworkResponse(NetworkResponse networkResponse) {
            String str;
            try {
                String str2 = (String) networkResponse.headers.get("Date");
                String str3 = (String) networkResponse.headers.get("Content-Encoding");
                if (str3 != null && str3.equals("gzip")) {
                    str = UrlUtils.gzipDecode(networkResponse.data);
                } else {
                    str = new String(networkResponse.data, HttpHeaderParser.parseCharset(networkResponse.headers, ContentType.CHARSET_UTF_8));
                }
                return Response.success(new VolleyResponsePair(str, str2), HttpHeaderParser.parseCacheHeaders(networkResponse));
            } catch (Exception e) {
                return Response.error(new ParseError(e));
            }
        }
    }

    static class VolleyResponsePair {
        private final String date;
        private final String res;

        VolleyResponsePair(String str, String str2) {
            this.res = str;
            this.date = str2;
        }
    }
}
