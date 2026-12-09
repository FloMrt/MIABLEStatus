package javax.ws.rs.container;

import javax.ws.rs.core.Response;

/* JADX INFO: loaded from: classes3.dex */
public interface ResumeCallback {
    void onResume(AsyncResponse asyncResponse, Throwable th);

    void onResume(AsyncResponse asyncResponse, Response response);
}
