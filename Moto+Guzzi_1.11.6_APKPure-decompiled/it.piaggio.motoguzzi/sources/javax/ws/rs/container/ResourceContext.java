package javax.ws.rs.container;

import java.net.URI;
import javax.ws.rs.core.UriInfo;

/* JADX INFO: loaded from: classes3.dex */
public interface ResourceContext {
    <T> T getResource(Class<T> cls);

    Object matchResource(URI uri) throws IllegalArgumentException, NullPointerException;

    <T> T matchResource(URI uri, Class<T> cls) throws IllegalArgumentException, ClassCastException, NullPointerException;

    UriInfo matchUriInfo(URI uri) throws IllegalArgumentException, NullPointerException;
}
