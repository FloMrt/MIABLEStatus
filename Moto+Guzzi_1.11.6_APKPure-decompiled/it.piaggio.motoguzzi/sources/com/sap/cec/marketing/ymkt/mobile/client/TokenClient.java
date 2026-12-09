package com.sap.cec.marketing.ymkt.mobile.client;

import android.util.Base64;
import android.util.Log;
import com.facebook.internal.security.CertificateUtil;
import com.sap.cec.marketing.ymkt.mobile.configuration.model.Configuration;
import com.sap.cec.marketing.ymkt.mobile.exceptions.CSRFTokenException;
import com.sap.cec.marketing.ymkt.mobile.responsehandler.ResponseHandler;
import com.sap.cec.marketing.ymkt.mobile.util.SSLManagerUtil;
import java.io.IOException;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.util.EntityUtils;

/* JADX INFO: loaded from: classes4.dex */
public class TokenClient {
    public static TokenClient tokenClient;

    private TokenClient() {
    }

    public static TokenClient getInstance() {
        return InstanceHolder.tokenClient;
    }

    static class InstanceHolder {
        private static TokenClient tokenClient = new TokenClient();

        InstanceHolder() {
        }
    }

    public ResponseHandler fetchCSRFToken(Configuration configuration) {
        SSLManagerUtil.byPassSecureSocketLayer();
        ResponseHandler responseHandler = new ResponseHandler();
        HttpClient httpClient = configuration.getHttpClient().getHttpClient();
        String token = configuration.getSourceSystem().getUrls().getToken();
        String authenticationToken = getAuthenticationToken(configuration.getSourceSystem().getAuth().getUsername(), configuration.getSourceSystem().getAuth().getPassword());
        HttpGet httpGet = new HttpGet(token);
        httpGet.setHeader("Authorization", "Basic " + authenticationToken);
        httpGet.setHeader("X-CSRF-TOKEN", "fetch");
        try {
            HttpResponse httpResponseExecute = httpClient.execute(httpGet);
            if (httpResponseExecute.getFirstHeader("x-csrf-token") == null) {
                throw new CSRFTokenException("CSRF Token Retrieval Failed. Kindly verify credentials and corresponding communication arrangements");
            }
            responseHandler.setResponseBody(EntityUtils.toString(httpResponseExecute.getEntity()));
            for (Header header : httpResponseExecute.getAllHeaders()) {
                responseHandler.getResponseHeaders().put(header.getName(), header.getValue());
            }
            responseHandler.setResponseStatus(httpResponseExecute.getStatusLine().getStatusCode());
            return responseHandler;
        } catch (IOException e) {
            Log.e("FetchCSRFToken", "Fetch CSRF Token request failed");
            e.printStackTrace();
            return responseHandler;
        }
    }

    public ResponseHandler fetchCSRFTokenForOfferDiscovery(Configuration configuration, String str) {
        HttpResponse httpResponseExecute;
        SSLManagerUtil.byPassSecureSocketLayer();
        ResponseHandler responseHandler = new ResponseHandler();
        HttpClient httpClient = configuration.getHttpClient().getHttpClient();
        String authenticationToken = getAuthenticationToken(configuration.getSourceSystem().getAuth().getUsername(), configuration.getSourceSystem().getAuth().getPassword());
        HttpGet httpGet = new HttpGet(str);
        httpGet.setHeader("Authorization", "Basic " + authenticationToken);
        httpGet.setHeader("X-CSRF-TOKEN", "fetch");
        try {
            httpResponseExecute = httpClient.execute(httpGet);
        } catch (IOException e) {
            Log.e("Cause", e.getCause().toString());
            Log.e("Message", e.getMessage());
            httpResponseExecute = null;
        }
        try {
            responseHandler.setResponseBody(EntityUtils.toString(httpResponseExecute.getEntity()));
        } catch (IOException e2) {
            Log.e("IOException", e2.getStackTrace().toString());
        }
        for (Header header : httpResponseExecute.getAllHeaders()) {
            responseHandler.getResponseHeaders().put(header.getName(), header.getValue());
        }
        responseHandler.setResponseStatus(httpResponseExecute.getStatusLine().getStatusCode());
        return responseHandler;
    }

    public static String getAuthenticationToken(String str, String str2) {
        return Base64.encodeToString((str + CertificateUtil.DELIMITER + str2).getBytes(), 2);
    }
}
