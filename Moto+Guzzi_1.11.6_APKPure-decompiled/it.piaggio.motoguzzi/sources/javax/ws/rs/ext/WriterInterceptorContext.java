package javax.ws.rs.ext;

import java.io.IOException;
import java.io.OutputStream;
import javax.ws.rs.core.MultivaluedMap;

/* JADX INFO: loaded from: classes5.dex */
public interface WriterInterceptorContext extends InterceptorContext {
    Object getEntity();

    MultivaluedMap<String, Object> getHeaders();

    OutputStream getOutputStream();

    void proceed() throws IOException;

    void setEntity(Object obj);

    void setOutputStream(OutputStream outputStream);
}
