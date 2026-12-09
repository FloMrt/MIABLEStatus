package javax.ws.rs.client;

import java.net.URI;
import java.util.Map;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.UriBuilder;

/* JADX INFO: loaded from: classes3.dex */
public interface WebTarget {
    Configuration configuration();

    URI getUri();

    UriBuilder getUriBuilder();

    WebTarget matrixParam(String str, Object... objArr) throws NullPointerException;

    WebTarget path(String str) throws NullPointerException;

    WebTarget pathParam(String str, Object obj) throws NullPointerException;

    WebTarget pathParams(Map<String, Object> map) throws NullPointerException;

    WebTarget queryParam(String str, Object... objArr) throws NullPointerException;

    WebTarget queryParams(MultivaluedMap<String, Object> multivaluedMap) throws NullPointerException;

    Invocation.Builder request();

    Invocation.Builder request(String... strArr);

    Invocation.Builder request(MediaType... mediaTypeArr);
}
