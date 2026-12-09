package javax.ws.rs.ext;

import java.lang.reflect.ReflectPermission;
import javax.ws.rs.core.Application;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriBuilder;
import javax.ws.rs.core.Variant;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RuntimeDelegate {
    private static final String JAXRS_DEFAULT_RUNTIME_DELEGATE = "org.glassfish.jersey.internal.RuntimeDelegateImpl";
    public static final String JAXRS_RUNTIME_DELEGATE_PROPERTY = "javax.ws.rs.ext.RuntimeDelegate";
    private static volatile RuntimeDelegate cachedDelegate;
    private static final Object RD_LOCK = new Object();
    private static ReflectPermission suppressAccessChecksPermission = new ReflectPermission("suppressAccessChecks");

    public interface HeaderDelegate<T> {
        T fromString(String str) throws IllegalArgumentException;

        String toString(T t) throws IllegalArgumentException;
    }

    public abstract <T> T createEndpoint(Application application, Class<T> cls) throws UnsupportedOperationException, IllegalArgumentException;

    public abstract <T> HeaderDelegate<T> createHeaderDelegate(Class<T> cls) throws IllegalArgumentException;

    public abstract Response.ResponseBuilder createResponseBuilder();

    public abstract UriBuilder createUriBuilder();

    public abstract Variant.VariantListBuilder createVariantListBuilder();

    protected RuntimeDelegate() {
    }

    public static RuntimeDelegate getInstance() {
        RuntimeDelegate runtimeDelegateFindDelegate;
        RuntimeDelegate runtimeDelegate = cachedDelegate;
        if (runtimeDelegate != null) {
            return runtimeDelegate;
        }
        synchronized (RD_LOCK) {
            runtimeDelegateFindDelegate = cachedDelegate;
            if (runtimeDelegateFindDelegate == null) {
                runtimeDelegateFindDelegate = findDelegate();
                cachedDelegate = runtimeDelegateFindDelegate;
            }
        }
        return runtimeDelegateFindDelegate;
    }

    private static RuntimeDelegate findDelegate() {
        try {
            Object objFind = FactoryFinder.find(JAXRS_RUNTIME_DELEGATE_PROPERTY, JAXRS_DEFAULT_RUNTIME_DELEGATE);
            if (!(objFind instanceof RuntimeDelegate)) {
                String str = RuntimeDelegate.class.getName().replace('.', IOUtils.DIR_SEPARATOR_UNIX) + ".class";
                ClassLoader classLoader = RuntimeDelegate.class.getClassLoader();
                if (classLoader == null) {
                    classLoader = ClassLoader.getSystemClassLoader();
                }
                throw new LinkageError("ClassCastException: attempting to cast" + objFind.getClass().getClassLoader().getResource(str) + " to " + classLoader.getResource(str));
            }
            return (RuntimeDelegate) objFind;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void setInstance(RuntimeDelegate runtimeDelegate) throws SecurityException {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(suppressAccessChecksPermission);
        }
        synchronized (RD_LOCK) {
            cachedDelegate = runtimeDelegate;
        }
    }
}
