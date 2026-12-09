package com.gigya.android.sdk.network.adapter;

import android.os.Handler;
import android.os.Looper;
import com.gigya.android.sdk.GigyaLogger;
import com.gigya.android.sdk.api.GigyaApiHttpRequest;
import com.gigya.android.sdk.api.GigyaApiRequest;
import com.gigya.android.sdk.api.IApiRequestFactory;
import com.gigya.android.sdk.network.GigyaError;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.zip.GZIPInputStream;
import javax.ws.rs.HttpMethod;

/* JADX INFO: loaded from: classes3.dex */
public class HttpNetworkProvider extends NetworkProvider {
    private Queue<HttpTask> _queue;

    public HttpNetworkProvider(IApiRequestFactory iApiRequestFactory) {
        super(iApiRequestFactory);
        this._queue = new ConcurrentLinkedQueue();
    }

    @Override // com.gigya.android.sdk.network.adapter.NetworkProvider
    public void addToQueue(GigyaApiRequest gigyaApiRequest, IRestAdapterCallback iRestAdapterCallback) {
        if (this._blocked) {
            this._queue.add(new HttpTask(this._requestFactory, new ExecutorAsyncTask(iRestAdapterCallback), gigyaApiRequest));
        } else {
            new ExecutorAsyncTask(iRestAdapterCallback).execute(this._requestFactory.sign(gigyaApiRequest));
        }
    }

    @Override // com.gigya.android.sdk.network.adapter.NetworkProvider
    public void addToQueueUnsigned(GigyaApiRequest gigyaApiRequest, IRestAdapterCallback iRestAdapterCallback) {
        new ExecutorAsyncTask(iRestAdapterCallback).execute(this._requestFactory.unsigned(gigyaApiRequest));
    }

    @Override // com.gigya.android.sdk.network.adapter.NetworkProvider
    public void sendBlocking(GigyaApiRequest gigyaApiRequest, IRestAdapterCallback iRestAdapterCallback) {
        this._requestFactory.sign(gigyaApiRequest);
        new ExecutorAsyncTask(iRestAdapterCallback).execute(this._requestFactory.sign(gigyaApiRequest));
        this._blocked = true;
    }

    @Override // com.gigya.android.sdk.network.adapter.NetworkProvider
    public void release() {
        super.release();
        if (this._queue.isEmpty()) {
            return;
        }
        HttpTask httpTaskPoll = this._queue.poll();
        this._requestFactory.sign(httpTaskPoll.getRequest());
        while (httpTaskPoll != null) {
            httpTaskPoll.run();
            httpTaskPoll = this._queue.poll();
        }
    }

    @Override // com.gigya.android.sdk.network.adapter.NetworkProvider
    public void cancel(String str) {
        if (str == null) {
            this._queue.clear();
        }
        if (this._queue.isEmpty()) {
            return;
        }
        Iterator<HttpTask> it2 = this._queue.iterator();
        while (it2.hasNext()) {
            if (it2.next().request.getTag().equals(str)) {
                it2.remove();
            }
        }
    }

    private static class AsyncResult {
        private int code;
        private String date;
        private String result;

        AsyncResult(int i, String str, String str2) {
            this.code = i;
            this.result = str;
            this.date = str2;
        }

        public int getCode() {
            return this.code;
        }
    }

    private static class HttpTask {
        private ExecutorAsyncTask asyncTask;
        private GigyaApiRequest request;
        private IApiRequestFactory requestFactory;

        public GigyaApiRequest getRequest() {
            return this.request;
        }

        public void setRequest(GigyaApiRequest gigyaApiRequest) {
            this.request = gigyaApiRequest;
        }

        HttpTask(IApiRequestFactory iApiRequestFactory, ExecutorAsyncTask executorAsyncTask, GigyaApiRequest gigyaApiRequest) {
            this.requestFactory = iApiRequestFactory;
            this.asyncTask = executorAsyncTask;
            this.request = gigyaApiRequest;
        }

        void run() {
            this.asyncTask.execute(this.requestFactory.sign(this.request));
        }
    }

    private static class ExecutorAsyncTask {
        private static final String LOG_TAG = "ExecutorAsyncTask";
        private final IRestAdapterCallback callback;
        private final ExecutorService executor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.gigya.android.sdk.network.adapter.HttpNetworkProvider.ExecutorAsyncTask.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                thread.setDaemon(true);
                return thread;
            }
        });
        private Handler handler;

        public ExecutorAsyncTask(IRestAdapterCallback iRestAdapterCallback) {
            this.callback = iRestAdapterCallback;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Handler getHandler() {
            if (this.handler == null) {
                synchronized (ExecutorAsyncTask.class) {
                    this.handler = new Handler(Looper.getMainLooper());
                }
            }
            return this.handler;
        }

        public void execute(final GigyaApiHttpRequest gigyaApiHttpRequest) {
            this.executor.execute(new Runnable() { // from class: com.gigya.android.sdk.network.adapter.HttpNetworkProvider.ExecutorAsyncTask.2
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    GigyaLogger.debug(ExecutorAsyncTask.LOG_TAG, "Executor: execute request with " + gigyaApiHttpRequest.getUrl());
                    final AsyncResult asyncResultDoInBackground = ExecutorAsyncTask.this.doInBackground(gigyaApiHttpRequest);
                    ExecutorAsyncTask.this.getHandler().post(new Runnable() { // from class: com.gigya.android.sdk.network.adapter.HttpNetworkProvider.ExecutorAsyncTask.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            GigyaLogger.debug(ExecutorAsyncTask.LOG_TAG, "Executor: post execute request with " + gigyaApiHttpRequest.getUrl());
                            ExecutorAsyncTask.this.onPostExecute(asyncResultDoInBackground);
                            if (ExecutorAsyncTask.this.executor != null) {
                                ExecutorAsyncTask.this.executor.shutdownNow();
                            }
                        }
                    });
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:104:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:106:0x013c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:118:? A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:58:0x010d A[Catch: all -> 0x0138, TRY_LEAVE, TryCatch #11 {all -> 0x0138, blocks: (B:56:0x0109, B:58:0x010d, B:66:0x0125), top: B:101:0x0109 }] */
        /* JADX WARN: Code duplicated, block: B:64:0x0121  */
        /* JADX WARN: Code duplicated, block: B:66:0x0125 A[Catch: all -> 0x0138, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x0138, blocks: (B:56:0x0109, B:58:0x010d, B:66:0x0125), top: B:101:0x0109 }] */
        /* JADX WARN: Code duplicated, block: B:72:0x0134  */
        /* JADX WARN: Code duplicated, block: B:80:0x0146  */
        /* JADX WARN: Code duplicated, block: B:91:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:93:0x012f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:95:0x012a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:97:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public AsyncResult doInBackground(GigyaApiHttpRequest gigyaApiHttpRequest) throws Throwable {
            BufferedReader bufferedReader;
            HttpURLConnection httpURLConnection;
            OutputStreamWriter outputStreamWriter;
            OutputStreamWriter outputStreamWriter2 = null;
            if (gigyaApiHttpRequest != null) {
                StringBuilder sb = new StringBuilder();
                try {
                    httpURLConnection = (HttpURLConnection) new URL(gigyaApiHttpRequest.getUrl()).openConnection();
                    try {
                        httpURLConnection.setUseCaches(false);
                        httpURLConnection.setConnectTimeout(30000);
                        httpURLConnection.setReadTimeout(15000);
                        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                        httpURLConnection.setRequestProperty("connection", "close");
                        if (gigyaApiHttpRequest.getHeaders() != null) {
                            for (Map.Entry<String, String> entry : gigyaApiHttpRequest.getHeaders().entrySet()) {
                                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                            }
                        }
                        httpURLConnection.setRequestMethod(gigyaApiHttpRequest.getHttpMethod().intValue() == 0 ? HttpMethod.GET : HttpMethod.POST);
                        if (gigyaApiHttpRequest.getHttpMethod().intValue() == 1) {
                            httpURLConnection.setDoOutput(true);
                            outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream());
                            try {
                                outputStreamWriter.write(gigyaApiHttpRequest.getEncodedParams());
                                outputStreamWriter.flush();
                            } catch (Exception e) {
                                e = e;
                                bufferedReader = null;
                                try {
                                    if (e instanceof UnknownHostException) {
                                        AsyncResult asyncResult = new AsyncResult(400106, null, null);
                                        if (outputStreamWriter != null) {
                                            try {
                                                outputStreamWriter.close();
                                            } catch (IOException unused) {
                                            }
                                        }
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (IOException unused2) {
                                            }
                                        }
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                        return asyncResult;
                                    }
                                    e.printStackTrace();
                                    if (outputStreamWriter != null) {
                                        try {
                                            outputStreamWriter.close();
                                        } catch (IOException unused3) {
                                        }
                                    }
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException unused4) {
                                        }
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    return null;
                                } catch (Throwable th) {
                                    th = th;
                                    outputStreamWriter2 = outputStreamWriter;
                                    if (outputStreamWriter2 != null) {
                                        try {
                                            outputStreamWriter2.close();
                                        } catch (IOException unused5) {
                                        }
                                    }
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException unused6) {
                                        }
                                    }
                                    if (httpURLConnection != null) {
                                        throw th;
                                    }
                                    httpURLConnection.disconnect();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedReader = null;
                                outputStreamWriter2 = outputStreamWriter;
                                if (outputStreamWriter2 != null) {
                                    outputStreamWriter2.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (httpURLConnection != null) {
                                    throw th;
                                }
                                httpURLConnection.disconnect();
                                throw th;
                            }
                        } else {
                            outputStreamWriter = null;
                        }
                        int responseCode = httpURLConnection.getResponseCode();
                        InputStream errorStream = responseCode >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                        if ("gzip".equals(httpURLConnection.getContentEncoding())) {
                            errorStream = new GZIPInputStream(errorStream);
                        }
                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(errorStream, "UTF-8"));
                        while (true) {
                            try {
                                String line = bufferedReader2.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb.append(line);
                            } catch (Exception e2) {
                                bufferedReader = bufferedReader2;
                                e = e2;
                                if (e instanceof UnknownHostException) {
                                    AsyncResult asyncResult2 = new AsyncResult(400106, null, null);
                                    if (outputStreamWriter != null) {
                                        outputStreamWriter.close();
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    return asyncResult2;
                                }
                                e.printStackTrace();
                                if (outputStreamWriter != null) {
                                    outputStreamWriter.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                return null;
                            } catch (Throwable th3) {
                                bufferedReader = bufferedReader2;
                                th = th3;
                                outputStreamWriter2 = outputStreamWriter;
                                if (outputStreamWriter2 != null) {
                                    outputStreamWriter2.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (httpURLConnection != null) {
                                    throw th;
                                }
                                httpURLConnection.disconnect();
                                throw th;
                            }
                        }
                        AsyncResult asyncResult3 = new AsyncResult(responseCode, sb.toString(), httpURLConnection.getHeaderField("Date"));
                        if (outputStreamWriter != null) {
                            try {
                                outputStreamWriter.close();
                            } catch (IOException unused7) {
                            }
                        }
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused8) {
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return asyncResult3;
                    } catch (Exception e3) {
                        e = e3;
                        bufferedReader = null;
                        outputStreamWriter = null;
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader = null;
                        if (outputStreamWriter2 != null) {
                            outputStreamWriter2.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (httpURLConnection != null) {
                            throw th;
                        }
                        httpURLConnection.disconnect();
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    bufferedReader = null;
                    httpURLConnection = null;
                    outputStreamWriter = null;
                } catch (Throwable th5) {
                    th = th5;
                    bufferedReader = null;
                    httpURLConnection = null;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onPostExecute(AsyncResult asyncResult) {
            IRestAdapterCallback iRestAdapterCallback = this.callback;
            if (iRestAdapterCallback == null) {
                return;
            }
            if (asyncResult == null) {
                iRestAdapterCallback.onError(GigyaError.generalError());
                return;
            }
            if (asyncResult.getCode() < 400) {
                this.callback.onResponse(asyncResult.result, asyncResult.date);
                return;
            }
            if (asyncResult.getCode() == 400106) {
                GigyaError gigyaError = new GigyaError(400106, "User is not connected to the required network or to any network", null);
                GigyaLogger.debug("GigyaApiResponse", "No network error");
                this.callback.onError(gigyaError);
            } else {
                this.callback.onError(new GigyaError(asyncResult.code, asyncResult.result, null));
            }
        }
    }
}
