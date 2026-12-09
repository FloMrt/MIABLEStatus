package javax.ws.rs.client;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface ClientResponseFilter {
    void filter(ClientRequestContext clientRequestContext, ClientResponseContext clientResponseContext) throws IOException;
}
