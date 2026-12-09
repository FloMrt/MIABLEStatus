package javax.ws.rs;

import javax.ws.rs.core.Response;

/* JADX INFO: loaded from: classes4.dex */
public class BadRequestException extends ClientErrorException {
    private static final long serialVersionUID = 7264647684649480265L;

    public BadRequestException() {
        super(Response.Status.BAD_REQUEST);
    }

    public BadRequestException(Response response) throws IllegalArgumentException {
        super(validate(response, Response.Status.BAD_REQUEST));
    }

    public BadRequestException(Throwable th) {
        super(Response.Status.BAD_REQUEST, th);
    }

    public BadRequestException(Response response, Throwable th) throws IllegalArgumentException {
        super(validate(response, Response.Status.BAD_REQUEST), th);
    }
}
