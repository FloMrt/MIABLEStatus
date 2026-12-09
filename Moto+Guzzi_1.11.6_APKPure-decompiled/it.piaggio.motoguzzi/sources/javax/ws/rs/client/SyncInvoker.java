package javax.ws.rs.client;

import javax.ws.rs.WebApplicationException;
import javax.ws.rs.core.GenericType;
import javax.ws.rs.core.Response;

/* JADX INFO: loaded from: classes3.dex */
public interface SyncInvoker {
    <T> T delete(Class<T> cls) throws WebApplicationException, ClientException;

    <T> T delete(GenericType<T> genericType) throws WebApplicationException, ClientException;

    Response delete() throws ClientException;

    <T> T get(Class<T> cls) throws WebApplicationException, ClientException;

    <T> T get(GenericType<T> genericType) throws WebApplicationException, ClientException;

    Response get() throws ClientException;

    Response head() throws ClientException;

    <T> T method(String str, Class<T> cls) throws WebApplicationException, ClientException;

    <T> T method(String str, Entity<?> entity, Class<T> cls) throws WebApplicationException, ClientException;

    <T> T method(String str, Entity<?> entity, GenericType<T> genericType) throws WebApplicationException, ClientException;

    <T> T method(String str, GenericType<T> genericType) throws WebApplicationException, ClientException;

    Response method(String str) throws ClientException;

    Response method(String str, Entity<?> entity) throws ClientException;

    <T> T options(Class<T> cls) throws WebApplicationException, ClientException;

    <T> T options(GenericType<T> genericType) throws WebApplicationException, ClientException;

    Response options() throws ClientException;

    <T> T post(Entity<?> entity, Class<T> cls) throws WebApplicationException, ClientException;

    <T> T post(Entity<?> entity, GenericType<T> genericType) throws WebApplicationException, ClientException;

    Response post(Entity<?> entity) throws ClientException;

    <T> T put(Entity<?> entity, Class<T> cls) throws WebApplicationException, ClientException;

    <T> T put(Entity<?> entity, GenericType<T> genericType) throws WebApplicationException, ClientException;

    Response put(Entity<?> entity) throws ClientException;

    <T> T trace(Class<T> cls) throws WebApplicationException, ClientException;

    <T> T trace(GenericType<T> genericType) throws WebApplicationException, ClientException;

    Response trace() throws ClientException;
}
