package org.apache.commons.jexl2.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public final class PropertySetExecutor extends AbstractExecutor.Set {
    private static final int SET_START_INDEX = 3;
    private final String property;

    public PropertySetExecutor(Introspector introspector, Class<?> cls, String str, Object obj) {
        super(cls, discover(introspector, cls, str, obj));
        this.property = str;
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor
    public Object getTargetProperty() {
        return this.property;
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor.Set
    public Object execute(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        Object[] objArr = {obj2};
        if (this.method != null) {
            this.method.invoke(obj, objArr);
        }
        return obj2;
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor.Set
    public Object tryExecute(Object obj, Object obj2, Object obj3) {
        if (obj != null && this.method != null && this.property.equals(obj2) && this.objectClass.equals(obj.getClass()) && (obj3 == null || this.method.getParameterTypes()[0].equals(obj3.getClass()))) {
            try {
                return execute(obj, obj3);
            } catch (IllegalAccessException unused) {
                return TRY_FAILED;
            } catch (InvocationTargetException unused2) {
                return TRY_FAILED;
            }
        }
        return TRY_FAILED;
    }

    private static Method discover(Introspector introspector, Class<?> cls, String str, Object obj) {
        Object[] objArr = {obj};
        StringBuilder sb = new StringBuilder("set");
        sb.append(str);
        char cCharAt = sb.charAt(3);
        sb.setCharAt(3, Character.toUpperCase(cCharAt));
        Method method = introspector.getMethod(cls, sb.toString(), objArr);
        if (method != null) {
            return method;
        }
        sb.setCharAt(3, Character.toLowerCase(cCharAt));
        return introspector.getMethod(cls, sb.toString(), objArr);
    }
}
