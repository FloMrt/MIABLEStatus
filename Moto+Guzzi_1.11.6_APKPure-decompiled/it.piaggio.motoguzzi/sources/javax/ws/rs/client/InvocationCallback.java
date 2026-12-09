package javax.ws.rs.client;

/* JADX INFO: loaded from: classes3.dex */
public interface InvocationCallback<RESPONSE> {
    void completed(RESPONSE response);

    void failed(ClientException clientException);
}
