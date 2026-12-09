package org.apache.commons.jexl2.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public final class DuckGetExecutor extends AbstractExecutor.Get {
    private final Object property;

    public DuckGetExecutor(Introspector introspector, Class<?> cls, Object obj) {
        super(cls, discover(introspector, cls, obj));
        this.property = obj;
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor
    public Object getTargetProperty() {
        return this.property;
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor.Get
    public Object execute(Object obj) throws IllegalAccessException, InvocationTargetException {
        Object[] objArr = {this.property};
        if (this.method == null) {
            return null;
        }
        return this.method.invoke(obj, objArr);
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor.Get
    public Object tryExecute(Object obj, Object obj2) {
        if (obj != null && this.method != null && this.property.equals(obj2) && this.objectClass.equals(obj.getClass())) {
            try {
                return this.method.invoke(obj, this.property);
            } catch (IllegalAccessException unused) {
                return TRY_FAILED;
            } catch (InvocationTargetException unused2) {
                return TRY_FAILED;
            }
        }
        return TRY_FAILED;
    }

    private static Method discover(Introspector introspector, Class<?> cls, Object obj) {
        return introspector.getMethod(cls, "get", makeArgs(obj));
    }
}
