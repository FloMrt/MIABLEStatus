package javax.ws.rs;

/* JADX INFO: loaded from: classes4.dex */
public class MessageProcessingException extends RuntimeException {
    private static final long serialVersionUID = 1867031673462562629L;

    public MessageProcessingException(Throwable th) {
        super(th);
    }

    public MessageProcessingException(String str, Throwable th) {
        super(str, th);
    }

    public MessageProcessingException(String str) {
        super(str);
    }
}
