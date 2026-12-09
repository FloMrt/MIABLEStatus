package javax.ws.rs.ext;

import java.io.IOException;
import java.io.InputStream;
import javax.ws.rs.core.MultivaluedMap;

/* JADX INFO: loaded from: classes5.dex */
public interface ReaderInterceptorContext extends InterceptorContext {
    MultivaluedMap<String, String> getHeaders();

    InputStream getInputStream();

    Object proceed() throws IOException;

    void setInputStream(InputStream inputStream);
}
