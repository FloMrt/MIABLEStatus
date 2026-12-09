package javax.ws.rs.container;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public interface ResourceInfo {
    Class<?> getResourceClass();

    Method getResourceMethod();
}
