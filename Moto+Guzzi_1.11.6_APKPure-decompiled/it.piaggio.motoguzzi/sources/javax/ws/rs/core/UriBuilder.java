package javax.ws.rs.core;

import java.lang.reflect.Method;
import java.net.URI;
import java.util.Map;
import javax.ws.rs.ext.RuntimeDelegate;

/* JADX INFO: loaded from: classes5.dex */
public abstract class UriBuilder {
    public abstract URI build(Object... objArr) throws UriBuilderException, IllegalArgumentException;

    public abstract URI build(Object[] objArr, boolean z) throws UriBuilderException, IllegalArgumentException;

    public abstract URI buildFromEncoded(Object... objArr) throws UriBuilderException, IllegalArgumentException;

    public abstract URI buildFromEncodedMap(Map<String, ?> map) throws UriBuilderException, IllegalArgumentException;

    public abstract URI buildFromMap(Map<String, ?> map) throws UriBuilderException, IllegalArgumentException;

    public abstract URI buildFromMap(Map<String, ?> map, boolean z) throws UriBuilderException, IllegalArgumentException;

    public abstract UriBuilder clone();

    public abstract UriBuilder fragment(String str);

    public abstract UriBuilder host(String str) throws IllegalArgumentException;

    public abstract UriBuilder matrixParam(String str, Object... objArr) throws IllegalArgumentException;

    public abstract UriBuilder path(Class<?> cls) throws IllegalArgumentException;

    public abstract UriBuilder path(Class<?> cls, String str) throws IllegalArgumentException;

    public abstract UriBuilder path(String str) throws IllegalArgumentException;

    public abstract UriBuilder path(Method method) throws IllegalArgumentException;

    public abstract UriBuilder port(int i) throws IllegalArgumentException;

    public abstract UriBuilder queryParam(String str, Object... objArr) throws IllegalArgumentException;

    public abstract UriBuilder replaceMatrix(String str) throws IllegalArgumentException;

    public abstract UriBuilder replaceMatrixParam(String str, Object... objArr) throws IllegalArgumentException;

    public abstract UriBuilder replacePath(String str);

    public abstract UriBuilder replaceQuery(String str) throws IllegalArgumentException;

    public abstract UriBuilder replaceQueryParam(String str, Object... objArr) throws IllegalArgumentException;

    public abstract UriBuilder scheme(String str) throws IllegalArgumentException;

    public abstract UriBuilder schemeSpecificPart(String str) throws IllegalArgumentException;

    public abstract UriBuilder segment(String... strArr) throws IllegalArgumentException;

    public abstract String toTemplate();

    public abstract UriBuilder uri(String str) throws IllegalArgumentException;

    public abstract UriBuilder uri(URI uri) throws IllegalArgumentException;

    public abstract UriBuilder userInfo(String str);

    protected UriBuilder() {
    }

    protected static UriBuilder newInstance() {
        return RuntimeDelegate.getInstance().createUriBuilder();
    }

    public static UriBuilder fromUri(URI uri) throws IllegalArgumentException {
        return newInstance().uri(uri);
    }

    public static UriBuilder fromUri(String str) throws IllegalArgumentException {
        return newInstance().uri(str);
    }

    public static UriBuilder fromLink(Link link) throws IllegalArgumentException {
        if (link == null) {
            throw new IllegalArgumentException("The provider 'link' parameter value is 'null'.");
        }
        return fromUri(link.getUri());
    }

    public static UriBuilder fromPath(String str) throws IllegalArgumentException {
        return newInstance().path(str);
    }

    public static UriBuilder fromResource(Class<?> cls) throws IllegalArgumentException {
        return newInstance().path(cls);
    }

    public static UriBuilder fromMethod(Class<?> cls, String str) throws IllegalArgumentException {
        return newInstance().path(cls, str);
    }
}
