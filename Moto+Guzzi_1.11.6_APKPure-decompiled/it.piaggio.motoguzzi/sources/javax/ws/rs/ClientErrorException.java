package javax.ws.rs;

import javax.ws.rs.core.Response;

/* JADX INFO: loaded from: classes4.dex */
public class ClientErrorException extends WebApplicationException {
    private static final long serialVersionUID = -4101970664444907990L;

    public ClientErrorException(Response.Status status) throws IllegalArgumentException {
        super((Throwable) null, validate(Response.status(status).build(), Response.Status.Family.CLIENT_ERROR));
    }

    public ClientErrorException(int i) throws IllegalArgumentException {
        super((Throwable) null, validate(Response.status(i).build(), Response.Status.Family.CLIENT_ERROR));
    }

    public ClientErrorException(Response response) throws IllegalArgumentException {
        super((Throwable) null, validate(response, Response.Status.Family.CLIENT_ERROR));
    }

    public ClientErrorException(Response.Status status, Throwable th) throws IllegalArgumentException {
        super(th, validate(Response.status(status).build(), Response.Status.Family.CLIENT_ERROR));
    }

    public ClientErrorException(int i, Throwable th) throws IllegalArgumentException {
        super(th, validate(Response.status(i).build(), Response.Status.Family.CLIENT_ERROR));
    }

    public ClientErrorException(Response response, Throwable th) throws IllegalArgumentException {
        super(th, validate(response, Response.Status.Family.CLIENT_ERROR));
    }
}
