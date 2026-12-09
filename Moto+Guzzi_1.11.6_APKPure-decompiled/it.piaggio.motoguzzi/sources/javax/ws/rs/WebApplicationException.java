package javax.ws.rs;

import javax.ws.rs.core.Response;

/* JADX INFO: loaded from: classes4.dex */
public class WebApplicationException extends RuntimeException {
    private static final long serialVersionUID = 8273970399584007146L;
    private final Response response;

    public WebApplicationException() {
        this((Throwable) null, Response.Status.INTERNAL_SERVER_ERROR);
    }

    public WebApplicationException(Response response) {
        this((Throwable) null, response);
    }

    public WebApplicationException(int i) {
        this((Throwable) null, i);
    }

    public WebApplicationException(Response.Status status) throws IllegalArgumentException {
        this((Throwable) null, status);
    }

    public WebApplicationException(Throwable th) {
        this(th, Response.Status.INTERNAL_SERVER_ERROR);
    }

    public WebApplicationException(Throwable th, Response response) {
        super(th);
        if (response == null) {
            this.response = Response.serverError().build();
        } else {
            this.response = response;
        }
    }

    public WebApplicationException(Throwable th, int i) {
        this(th, Response.status(i).build());
    }

    public WebApplicationException(Throwable th, Response.Status status) throws IllegalArgumentException {
        this(th, Response.status(status).build());
    }

    public final Response getResponse() {
        return this.response;
    }

    static Response validate(Response response, Response.Status status) throws IllegalArgumentException {
        if (status.getStatusCode() == response.getStatus()) {
            return response;
        }
        throw new IllegalArgumentException(String.format("Invalid response status code. Expected [%d], was [%d].", Integer.valueOf(status.getStatusCode()), Integer.valueOf(response.getStatus())));
    }

    static Response validate(Response response, Response.Status.Family family) throws IllegalArgumentException {
        if (response.getStatusInfo().getFamily() == family) {
            return response;
        }
        throw new IllegalArgumentException(String.format("Status code of the supplied response [%d] is not from the required status code family \"%s\".", Integer.valueOf(response.getStatus()), family));
    }
}
