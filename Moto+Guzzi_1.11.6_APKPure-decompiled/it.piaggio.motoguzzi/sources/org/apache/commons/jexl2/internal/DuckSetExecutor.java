package org.apache.commons.jexl2.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public final class DuckSetExecutor extends AbstractExecutor.Set {
    private final Object property;

    public DuckSetExecutor(Introspector introspector, Class<?> cls, Object obj, Object obj2) {
        super(cls, discover(introspector, cls, obj, obj2));
        this.property = obj;
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor
    public Object getTargetProperty() {
        return this.property;
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor.Set
    public Object execute(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        Object[] objArr = {this.property, obj2};
        if (this.method != null) {
            this.method.invoke(obj, objArr);
        }
        return obj2;
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor.Set
    public Object tryExecute(Object obj, Object obj2, Object obj3) {
        if (obj != null && this.method != null && this.property.equals(obj2) && this.objectClass.equals(obj.getClass())) {
            try {
                this.method.invoke(obj, this.property, obj3);
                return obj3;
            } catch (IllegalAccessException unused) {
                return TRY_FAILED;
            } catch (InvocationTargetException unused2) {
                return TRY_FAILED;
            }
        }
        return TRY_FAILED;
    }

    private static Method discover(Introspector introspector, Class<?> cls, Object obj, Object obj2) {
        return introspector.getMethod(cls, "set", makeArgs(obj, obj2));
    }
}
