package org.apache.commons.jexl2.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public final class PropertyGetExecutor extends AbstractExecutor.Get {
    private static final Object[] EMPTY_PARAMS = new Object[0];
    private final String property;

    public PropertyGetExecutor(Introspector introspector, Class<?> cls, String str) {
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
        return discoverGet(introspector, "get", cls, str);
    }

    static Method discoverGet(Introspector introspector, String str, Class<?> cls, String str2) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        char cCharAt = sb.charAt(length);
        sb.setCharAt(length, Character.toUpperCase(cCharAt));
        String string = sb.toString();
        Object[] objArr = EMPTY_PARAMS;
        Method method = introspector.getMethod(cls, string, objArr);
        if (method != null) {
            return method;
        }
        sb.setCharAt(length, Character.toLowerCase(cCharAt));
        return introspector.getMethod(cls, sb.toString(), objArr);
    }
}
