package javax.ws.rs;

import javax.ws.rs.core.Response;

/* JADX INFO: loaded from: classes4.dex */
public class NotAllowedException extends ClientErrorException {
    private static final long serialVersionUID = -586776054369626119L;

    public NotAllowedException(String... strArr) {
        super(validateAllow(Response.status(Response.Status.METHOD_NOT_ALLOWED).allow(strArr).build()));
    }

    public NotAllowedException(Response response) throws IllegalArgumentException {
        super(validateAllow(validate(response, Response.Status.METHOD_NOT_ALLOWED)));
    }

    public NotAllowedException(Throwable th, String... strArr) {
        super(validateAllow(Response.status(Response.Status.METHOD_NOT_ALLOWED).allow(strArr).build()), th);
    }

    public NotAllowedException(Response response, Throwable th) throws IllegalArgumentException {
        super(validateAllow(validate(response, Response.Status.METHOD_NOT_ALLOWED)), th);
    }

    private static Response validateAllow(Response response) throws IllegalArgumentException {
        if (response.getHeaders().containsKey("Allow")) {
            return response;
        }
        throw new IllegalArgumentException("Response does not contain required 'Allow' HTTP header.");
    }
}
