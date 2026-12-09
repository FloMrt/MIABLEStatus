package javax.ws.rs.ext;

import java.io.IOException;
import javax.ws.rs.WebApplicationException;

/* JADX INFO: loaded from: classes5.dex */
public interface ReaderInterceptor {
    Object aroundReadFrom(ReaderInterceptorContext readerInterceptorContext) throws WebApplicationException, IOException;
}
