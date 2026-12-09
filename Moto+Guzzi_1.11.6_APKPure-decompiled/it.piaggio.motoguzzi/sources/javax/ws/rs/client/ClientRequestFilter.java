package javax.ws.rs.client;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface ClientRequestFilter {
    void filter(ClientRequestContext clientRequestContext) throws IOException;
}
