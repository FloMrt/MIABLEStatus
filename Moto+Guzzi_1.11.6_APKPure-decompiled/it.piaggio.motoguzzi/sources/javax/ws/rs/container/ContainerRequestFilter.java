package javax.ws.rs.container;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface ContainerRequestFilter {
    void filter(ContainerRequestContext containerRequestContext) throws IOException;
}
