package org.apache.commons.jexl2.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public final class BooleanGetExecutor extends AbstractExecutor.Get {
    private final String property;

    public BooleanGetExecutor(Introspector introspector, Class<?> cls, String str) {
        super(cls, discover(introspector, cls, str));
        this.property = str;
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor
    public Object getTargetProperty() {
        return this.property;
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor.Get
    public Object execute(Object obj) throws IllegalAccessException, InvocationTargetException {
        if (this.method == null) {
            return null;
        }
        return this.method.invoke(obj, null);
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor.Get
    public Object tryExecute(Object obj, Object obj2) {
        if (obj != null && this.method != null && this.property.equals(obj2) && this.objectClass.equals(obj.getClass())) {
            try {
                return this.method.invoke(obj, null);
            } catch (IllegalAccessException unused) {
                return TRY_FAILED;
            } catch (InvocationTargetException unused2) {
                return TRY_FAILED;
            }
        }
        return TRY_FAILED;
    }

    static Method discover(Introspector introspector, Class<?> cls, String str) {
        Method methodDiscoverGet = PropertyGetExecutor.discoverGet(introspector, "is", cls, str);
        if (methodDiscoverGet == null || methodDiscoverGet.getReturnType() != Boolean.TYPE) {
            return null;
        }
        return methodDiscoverGet;
    }
}
