package javax.ws.rs.client;

import java.net.URI;
import javax.ws.rs.core.Link;
import javax.ws.rs.core.UriBuilder;

/* JADX INFO: loaded from: classes3.dex */
public interface Client {
    void close();

    Configuration configuration();

    Invocation.Builder invocation(Link link) throws NullPointerException;

    WebTarget target(String str) throws IllegalArgumentException, NullPointerException;

    WebTarget target(URI uri) throws NullPointerException;

    WebTarget target(Link link) throws NullPointerException;

    WebTarget target(UriBuilder uriBuilder) throws NullPointerException;
}
