package javax.ws.rs;

import javax.ws.rs.core.Response;

/* JADX INFO: loaded from: classes4.dex */
public class NotFoundException extends ClientErrorException {
    private static final long serialVersionUID = -6820866117511628388L;

    public NotFoundException() {
        super(Response.Status.NOT_FOUND);
    }

    public NotFoundException(Response response) throws IllegalArgumentException {
        super(validate(response, Response.Status.NOT_FOUND));
    }

    public NotFoundException(Throwable th) {
        super(Response.Status.NOT_FOUND, th);
    }

    public NotFoundException(Response response, Throwable th) throws IllegalArgumentException {
        super(validate(response, Response.Status.NOT_FOUND), th);
    }
}
