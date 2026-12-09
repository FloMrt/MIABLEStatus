package javax.ws.rs;

import java.util.Collections;
import java.util.List;
import javax.ws.rs.core.Response;

/* JADX INFO: loaded from: classes4.dex */
public class ValidationException extends WebApplicationException {
    private static final long serialVersionUID = 11660103;
    private List<? extends ValidationError> violations;

    public ValidationException() {
        this(Response.Status.INTERNAL_SERVER_ERROR, (List<? extends ValidationError>) Collections.EMPTY_LIST);
    }

    public ValidationException(int i) {
        this(i, (List<? extends ValidationError>) Collections.EMPTY_LIST);
    }

    public ValidationException(Response.Status status) throws IllegalArgumentException {
        this(status, (List<? extends ValidationError>) Collections.EMPTY_LIST);
    }

    public ValidationException(int i, List<? extends ValidationError> list) throws IllegalArgumentException {
        super(i);
        if (list == null) {
            throw new IllegalArgumentException("List of violations must not be null");
        }
        this.violations = list;
    }

    public ValidationException(Response.Status status, List<? extends ValidationError> list) throws IllegalArgumentException {
        super(status);
        if (list == null) {
            throw new IllegalArgumentException("List of violations must not be null");
        }
        this.violations = list;
    }

    public List<? extends ValidationError> getViolations() {
        return this.violations;
    }
}
