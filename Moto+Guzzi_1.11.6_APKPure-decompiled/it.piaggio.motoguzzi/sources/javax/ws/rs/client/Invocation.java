package javax.ws.rs.client;

import java.util.Locale;
import java.util.concurrent.Future;
import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.CacheControl;
import javax.ws.rs.core.Cookie;
import javax.ws.rs.core.GenericType;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.Response;

/* JADX INFO: loaded from: classes3.dex */
public interface Invocation {

    public interface Builder extends SyncInvoker {
        Builder acceptLanguage(String... strArr);

        Builder acceptLanguage(Locale... localeArr);

        AsyncInvoker async();

        Invocation build(String str);

        Invocation build(String str, Entity<?> entity);

        Invocation buildDelete();

        Invocation buildGet();

        Invocation buildPost(Entity<?> entity);

        Invocation buildPut(Entity<?> entity);

        Builder cacheControl(CacheControl cacheControl);

        Configuration configuration();

        Builder cookie(String str, String str2);

        Builder cookie(Cookie cookie);

        Builder header(String str, Object obj);

        Builder headers(MultivaluedMap<String, Object> multivaluedMap);
    }

    Configuration configuration();

    <T> T invoke(Class<T> cls) throws WebApplicationException, ClientException;

    <T> T invoke(GenericType<T> genericType) throws WebApplicationException, ClientException;

    Response invoke() throws ClientException;

    Future<Response> submit();

    <T> Future<T> submit(Class<T> cls);

    <T> Future<T> submit(InvocationCallback<T> invocationCallback);

    <T> Future<T> submit(GenericType<T> genericType);
}
