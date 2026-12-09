package javax.ws.rs.container;

/* JADX INFO: loaded from: classes3.dex */
public interface CompletionCallback {
    void onComplete();

    void onError(Throwable th);
}
