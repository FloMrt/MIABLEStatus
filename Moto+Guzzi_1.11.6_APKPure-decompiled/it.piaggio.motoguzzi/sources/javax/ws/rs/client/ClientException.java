package javax.ws.rs.client;

/* JADX INFO: loaded from: classes3.dex */
public class ClientException extends RuntimeException {
    private static final long serialVersionUID = -4232431597816056514L;

    public ClientException(Throwable th) {
        super(th);
    }

    public ClientException(String str, Throwable th) {
        super(str, th);
    }

    public ClientException(String str) {
        super(str);
    }
}
