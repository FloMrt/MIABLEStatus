package javax.ws.rs;

import java.net.URI;
import javax.ws.rs.core.Response;

/* JADX INFO: loaded from: classes4.dex */
public class RedirectionException extends WebApplicationException {
    private static final long serialVersionUID = -2584325408291098012L;

    public RedirectionException(Response.Status status, URI uri) throws IllegalArgumentException {
        super((Throwable) null, validate(Response.status(status).location(uri).build(), Response.Status.Family.REDIRECTION));
    }

    public RedirectionException(int i, URI uri) throws IllegalArgumentException {
        super((Throwable) null, validate(Response.status(i).location(uri).build(), Response.Status.Family.REDIRECTION));
    }

    public RedirectionException(Response response) throws IllegalArgumentException {
        super((Throwable) null, validate(response, Response.Status.Family.REDIRECTION));
    }

    public URI getLocation() {
        return getResponse().getLocation();
    }
}
