package javax.ws.rs;

import java.util.Date;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.RuntimeDelegate;

/* JADX INFO: loaded from: classes4.dex */
public class ServiceUnavailableException extends ServerErrorException {
    private static final long serialVersionUID = 3821068205617492633L;

    public ServiceUnavailableException() {
        super(Response.status(Response.Status.SERVICE_UNAVAILABLE).build());
    }

    public ServiceUnavailableException(Long l) {
        super(Response.status(Response.Status.SERVICE_UNAVAILABLE).header("Retry-After", l).build());
    }

    public ServiceUnavailableException(Date date) {
        super(Response.status(Response.Status.SERVICE_UNAVAILABLE).header("Retry-After", date).build());
    }

    public ServiceUnavailableException(Response response) throws IllegalArgumentException {
        super(validate(response, Response.Status.SERVICE_UNAVAILABLE));
    }

    public ServiceUnavailableException(Date date, Throwable th) {
        super(Response.status(Response.Status.SERVICE_UNAVAILABLE).header("Retry-After", date).build(), th);
    }

    public ServiceUnavailableException(Long l, Throwable th) {
        super(Response.status(Response.Status.SERVICE_UNAVAILABLE).header("Retry-After", l).build(), th);
    }

    public ServiceUnavailableException(Response response, Throwable th) throws IllegalArgumentException {
        super(validate(response, Response.Status.UNAUTHORIZED), th);
    }

    public boolean hasRetryAfter() {
        return getResponse().getHeaders().containsKey("Retry-After");
    }

    public Date getRetryTime(Date date) {
        String headerString = getResponse().getHeaderString("Retry-After");
        if (headerString == null) {
            return null;
        }
        try {
            long j = Long.parseLong(headerString);
            Long lValueOf = Long.valueOf(j);
            long time = date.getTime();
            lValueOf.getClass();
            return new Date(time + (j * 1000));
        } catch (NumberFormatException unused) {
            return (Date) RuntimeDelegate.getInstance().createHeaderDelegate(Date.class).fromString(headerString);
        }
    }
}
