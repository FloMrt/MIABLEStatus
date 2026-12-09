package javax.ws.rs.container;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface ContainerResponseFilter {
    void filter(ContainerRequestContext containerRequestContext, ContainerResponseContext containerResponseContext) throws IOException;
}
