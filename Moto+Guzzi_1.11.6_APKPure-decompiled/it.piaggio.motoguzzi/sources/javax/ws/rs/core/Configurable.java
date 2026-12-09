package javax.ws.rs.core;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public interface Configurable {
    Collection<Feature> getFeatures();

    Map<String, Object> getProperties();

    Object getProperty(String str);

    Set<Class<?>> getProviderClasses();

    Set<Object> getProviderInstances();

    Configurable register(Class<?> cls);

    Configurable register(Class<?> cls, int i);

    <T> Configurable register(Class<T> cls, int i, Class<? super T>... clsArr);

    <T> Configurable register(Class<T> cls, Class<? super T>... clsArr);

    Configurable register(Object obj);

    Configurable register(Object obj, int i);

    <T> Configurable register(Object obj, int i, Class<? super T>... clsArr);

    <T> Configurable register(Object obj, Class<? super T>... clsArr);

    Configurable setProperties(Map<String, ?> map);

    Configurable setProperty(String str, Object obj);
}
