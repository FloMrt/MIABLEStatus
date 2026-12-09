package com.onesignal.core.internal.http.impl;

import android.net.TrafficStats;
import com.gigya.android.sdk.ui.Presenter;
import com.hella.pmp3lib.BLE;
import com.onesignal.common.JSONUtils;
import com.onesignal.common.OneSignalWrapper;
import com.onesignal.core.internal.http.HttpResponse;
import com.onesignal.core.internal.preferences.IPreferencesService;
import com.onesignal.core.internal.preferences.PreferenceOneSignalKeys;
import com.onesignal.core.internal.preferences.PreferenceStores;
import com.onesignal.debug.internal.logging.Logging;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.Scanner;
import javax.ws.rs.HttpMethod;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.io.IOUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: HttpClient.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.onesignal.core.internal.http.impl.HttpClient$makeRequestIODispatcher$job$1", f = "HttpClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class HttpClient$makeRequestIODispatcher$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ JSONObject $jsonBody;
    final /* synthetic */ String $method;
    final /* synthetic */ Ref.ObjectRef<HttpResponse> $retVal;
    final /* synthetic */ int $timeout;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ HttpClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpClient$makeRequestIODispatcher$job$1(HttpClient httpClient, String str, int i, JSONObject jSONObject, String str2, String str3, Ref.ObjectRef<HttpResponse> objectRef, Continuation<? super HttpClient$makeRequestIODispatcher$job$1> continuation) {
        super(2, continuation);
        this.this$0 = httpClient;
        this.$url = str;
        this.$timeout = i;
        this.$jsonBody = jSONObject;
        this.$method = str2;
        this.$cacheKey = str3;
        this.$retVal = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HttpClient$makeRequestIODispatcher$job$1(this.this$0, this.$url, this.$timeout, this.$jsonBody, this.$method, this.$cacheKey, this.$retVal, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HttpClient$makeRequestIODispatcher$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0339 A[Catch: all -> 0x0361, TryCatch #0 {all -> 0x0361, blocks: (B:99:0x0318, B:101:0x031c, B:104:0x0321, B:106:0x0352, B:105:0x0339), top: B:117:0x0318 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:105:0x0339, please report this as an issue */
    /* JADX WARN: Type inference failed for: r11v13, types: [T, com.onesignal.core.internal.http.HttpResponse] */
    /* JADX WARN: Type inference failed for: r11v15, types: [T, com.onesignal.core.internal.http.HttpResponse] */
    /* JADX WARN: Type inference failed for: r11v18, types: [T, com.onesignal.core.internal.http.HttpResponse] */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, com.onesignal.core.internal.http.HttpResponse] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int responseCode;
        HttpURLConnection httpURLConnectionNewHttpURLConnection;
        String str;
        String next;
        String headerField;
        String str2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            TrafficStats.setThreadStatsTag(Presenter.Consts.JS_TIMEOUT);
            try {
                httpURLConnectionNewHttpURLConnection = this.this$0._connectionFactory.newHttpURLConnection(this.$url);
                try {
                    httpURLConnectionNewHttpURLConnection.setUseCaches(false);
                    httpURLConnectionNewHttpURLConnection.setConnectTimeout(this.$timeout);
                    httpURLConnectionNewHttpURLConnection.setReadTimeout(this.$timeout);
                    httpURLConnectionNewHttpURLConnection.setRequestProperty("SDK-Version", "onesignal/android/050107");
                    if (OneSignalWrapper.getSdkType() != null && OneSignalWrapper.getSdkVersion() != null) {
                        httpURLConnectionNewHttpURLConnection.setRequestProperty("SDK-Wrapper", "onesignal/" + OneSignalWrapper.getSdkType() + IOUtils.DIR_SEPARATOR_UNIX + OneSignalWrapper.getSdkVersion());
                    }
                    httpURLConnectionNewHttpURLConnection.setRequestProperty("Accept", "application/vnd.onesignal.v1+json");
                    String pushSubscriptionId = this.this$0._configModelStore.getModel().getPushSubscriptionId();
                    if (pushSubscriptionId != null && pushSubscriptionId.length() > 0) {
                        httpURLConnectionNewHttpURLConnection.setRequestProperty("OneSignal-Subscription-Id", pushSubscriptionId);
                    }
                    if (this.$jsonBody != null) {
                        httpURLConnectionNewHttpURLConnection.setDoInput(true);
                    }
                    if (this.$method != null) {
                        httpURLConnectionNewHttpURLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                        httpURLConnectionNewHttpURLConnection.setRequestMethod(this.$method);
                        httpURLConnectionNewHttpURLConnection.setDoOutput(true);
                    }
                    JSONObject jSONObject = this.$jsonBody;
                    int i = 32;
                    String str3 = HttpMethod.GET;
                    if (jSONObject != null) {
                        String unescapedEUIDString = JSONUtils.INSTANCE.toUnescapedEUIDString(this.$jsonBody);
                        StringBuilder sb = new StringBuilder("HttpClient: ");
                        String str4 = this.$method;
                        if (str4 == null) {
                            str4 = HttpMethod.GET;
                        }
                        sb.append(str4);
                        sb.append(' ');
                        sb.append(this.$url);
                        sb.append(" - ");
                        sb.append(unescapedEUIDString);
                        Logging.debug$default(sb.toString(), null, 2, null);
                        Charset charsetForName = Charset.forName("UTF-8");
                        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(charsetName)");
                        byte[] bytes = unescapedEUIDString.getBytes(charsetForName);
                        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                        httpURLConnectionNewHttpURLConnection.setFixedLengthStreamingMode(bytes.length);
                        httpURLConnectionNewHttpURLConnection.getOutputStream().write(bytes);
                    } else {
                        StringBuilder sb2 = new StringBuilder("HttpClient: ");
                        String str5 = this.$method;
                        if (str5 == null) {
                            str5 = HttpMethod.GET;
                        }
                        sb2.append(str5);
                        sb2.append(' ');
                        sb2.append(this.$url);
                        Logging.debug$default(sb2.toString(), null, 2, null);
                    }
                    if (this.$cacheKey != null) {
                        String string$default = IPreferencesService.DefaultImpls.getString$default(this.this$0._prefs, PreferenceStores.ONESIGNAL, PreferenceOneSignalKeys.PREFS_OS_ETAG_PREFIX + this.$cacheKey, null, 4, null);
                        if (string$default != null) {
                            httpURLConnectionNewHttpURLConnection.setRequestProperty("if-none-match", string$default);
                            Logging.debug$default("HttpClient: Adding header if-none-match: " + string$default, null, 2, null);
                        }
                    }
                    responseCode = httpURLConnectionNewHttpURLConnection.getResponseCode();
                    try {
                        if (responseCode == 304) {
                            try {
                                String string$default2 = IPreferencesService.DefaultImpls.getString$default(this.this$0._prefs, PreferenceStores.ONESIGNAL, PreferenceOneSignalKeys.PREFS_OS_HTTP_CACHE_PREFIX + this.$cacheKey, null, 4, null);
                                StringBuilder sb3 = new StringBuilder("HttpClient: ");
                                String str6 = this.$method;
                                if (str6 != null) {
                                    str3 = str6;
                                }
                                sb3.append(str3);
                                sb3.append(' ');
                                sb3.append(this.$url);
                                sb3.append(" - Using Cached response due to 304: ");
                                sb3.append(string$default2);
                                Logging.debug$default(sb3.toString(), null, 2, null);
                                i = responseCode;
                                this.$retVal.element = new HttpResponse(i, string$default2, null, 4, null);
                            } catch (Throwable th) {
                                th = th;
                                if (!(th instanceof ConnectException)) {
                                    str = null;
                                    Logging.info$default("HttpClient: Could not send last request, device is offline. Throwable: " + th.getClass().getName(), null, 2, null);
                                } else {
                                    str = null;
                                    Logging.info$default("HttpClient: Could not send last request, device is offline. Throwable: " + th.getClass().getName(), null, 2, null);
                                }
                                this.$retVal.element = new HttpResponse(responseCode, str, th);
                                return Unit.INSTANCE;
                            }
                        } else {
                            try {
                                switch (responseCode) {
                                    case 200:
                                    case 201:
                                    case BLE.Interfaces.BLEOperationCallback.EVENT_ID_RUNTIME_DATA /* 202 */:
                                        Scanner scanner = new Scanner(httpURLConnectionNewHttpURLConnection.getInputStream(), "UTF-8");
                                        next = scanner.useDelimiter("\\A").hasNext() ? scanner.next() : "";
                                        scanner.close();
                                        StringBuilder sb4 = new StringBuilder("HttpClient: ");
                                        String str7 = this.$method;
                                        if (str7 != null) {
                                            str3 = str7;
                                        }
                                        sb4.append(str3);
                                        sb4.append(' ');
                                        sb4.append(this.$url);
                                        sb4.append(" - STATUS: ");
                                        sb4.append(responseCode);
                                        sb4.append(" JSON: ");
                                        sb4.append(next);
                                        Logging.debug$default(sb4.toString(), null, 2, null);
                                        if (this.$cacheKey != null && (headerField = httpURLConnectionNewHttpURLConnection.getHeaderField("etag")) != null) {
                                            Logging.debug$default("HttpClient: Response has etag of " + headerField + " so caching the response.", null, 2, null);
                                            this.this$0._prefs.saveString(PreferenceStores.ONESIGNAL, PreferenceOneSignalKeys.PREFS_OS_ETAG_PREFIX + this.$cacheKey, headerField);
                                            this.this$0._prefs.saveString(PreferenceStores.ONESIGNAL, PreferenceOneSignalKeys.PREFS_OS_HTTP_CACHE_PREFIX + this.$cacheKey, next);
                                        }
                                        i = responseCode;
                                        this.$retVal.element = new HttpResponse(i, next, null, 4, null);
                                        break;
                                    default:
                                        StringBuilder sb5 = new StringBuilder("HttpClient: ");
                                        String str8 = this.$method;
                                        if (str8 != null) {
                                            str3 = str8;
                                        }
                                        sb5.append(str3);
                                        sb5.append(' ');
                                        sb5.append(this.$url);
                                        sb5.append(" - FAILED STATUS: ");
                                        sb5.append(responseCode);
                                        Logging.debug$default(sb5.toString(), null, 2, null);
                                        InputStream errorStream = httpURLConnectionNewHttpURLConnection.getErrorStream();
                                        if (errorStream == null) {
                                            errorStream = httpURLConnectionNewHttpURLConnection.getInputStream();
                                        }
                                        if (errorStream != null) {
                                            Scanner scanner2 = new Scanner(errorStream, "UTF-8");
                                            next = scanner2.useDelimiter("\\A").hasNext() ? scanner2.next() : "";
                                            scanner2.close();
                                            Logging.warn$default("HttpClient: " + this.$method + " RECEIVED JSON: " + next, null, 2, null);
                                            str2 = next;
                                        } else {
                                            Logging.warn$default("HttpClient: " + this.$method + " HTTP Code: " + responseCode + " No response body!", null, 2, null);
                                            str2 = null;
                                        }
                                        i = responseCode;
                                        this.$retVal.element = new HttpResponse(i, str2, null, 4, null);
                                        break;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    if (!(th instanceof ConnectException) || (th instanceof UnknownHostException)) {
                                        str = null;
                                        Logging.info$default("HttpClient: Could not send last request, device is offline. Throwable: " + th.getClass().getName(), null, 2, null);
                                    } else {
                                        Logging.warn("HttpClient: " + this.$method + " Error thrown from network stack. ", th);
                                        str = null;
                                    }
                                    this.$retVal.element = new HttpResponse(responseCode, str, th);
                                    return Unit.INSTANCE;
                                } finally {
                                    if (httpURLConnectionNewHttpURLConnection != null) {
                                        httpURLConnectionNewHttpURLConnection.disconnect();
                                    }
                                }
                            }
                        }
                        if (httpURLConnectionNewHttpURLConnection != null) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        responseCode = i;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    responseCode = -1;
                }
            } catch (Throwable th5) {
                th = th5;
                responseCode = -1;
                httpURLConnectionNewHttpURLConnection = null;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
