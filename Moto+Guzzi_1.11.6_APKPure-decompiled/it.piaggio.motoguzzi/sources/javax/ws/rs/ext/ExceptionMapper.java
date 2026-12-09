package javax.ws.rs.ext;

import java.lang.Throwable;
import javax.ws.rs.core.Response;

/* JADX INFO: loaded from: classes5.dex */
public interface ExceptionMapper<E extends Throwable> {
    Response toResponse(E e);
}
