package javax.ws.rs.ext;

/* JADX INFO: loaded from: classes5.dex */
public interface ContextResolver<T> {
    T getContext(Class<?> cls);
}
