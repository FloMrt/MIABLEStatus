package org.apache.commons.jexl2.internal;

import java.lang.ref.SoftReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.apache.commons.jexl2.internal.introspection.IntrospectorBase;
import org.apache.commons.jexl2.internal.introspection.MethodKey;
import org.apache.commons.logging.Log;

/* JADX INFO: loaded from: classes5.dex */
public class Introspector {
    private volatile SoftReference<IntrospectorBase> ref = new SoftReference<>(null);
    protected final Log rlog;

    protected Introspector(Log log) {
        this.rlog = log;
    }

    protected Integer toInteger(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        try {
            return Integer.valueOf(obj.toString());
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    protected String toString(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    protected final IntrospectorBase base() {
        IntrospectorBase introspectorBase;
        IntrospectorBase introspectorBase2 = this.ref.get();
        if (introspectorBase2 != null) {
            return introspectorBase2;
        }
        synchronized (this) {
            introspectorBase = this.ref.get();
            if (introspectorBase == null) {
                introspectorBase = new IntrospectorBase(this.rlog);
                this.ref = new SoftReference<>(introspectorBase);
            }
        }
        return introspectorBase;
    }

    public void setClassLoader(ClassLoader classLoader) {
        base().setLoader(classLoader);
    }

    public Class<?> getClassByName(String str) {
        return base().getClassByName(str);
    }

    public final Field getField(Class<?> cls, String str) {
        return base().getField(cls, str);
    }

    public final String[] getFieldNames(Class<?> cls) {
        return base().getFieldNames(cls);
    }

    public final Method getMethod(Class<?> cls, String str, Object[] objArr) {
        return base().getMethod(cls, new MethodKey(str, objArr));
    }

    public final Method getMethod(Class<?> cls, MethodKey methodKey) {
        return base().getMethod(cls, methodKey);
    }

    public final String[] getMethodNames(Class<?> cls) {
        return base().getMethodNames(cls);
    }

    public final Method[] getMethods(Class<?> cls, String str) {
        return base().getMethods(cls, str);
    }

    public final Constructor<?> getConstructor(Object obj, Object[] objArr) {
        String string;
        Class<?> cls;
        if (obj instanceof Class) {
            cls = (Class) obj;
            string = cls.getName();
        } else {
            if (obj == null) {
                return null;
            }
            string = obj.toString();
            cls = null;
        }
        return base().getConstructor(cls, new MethodKey(string, objArr));
    }

    public final AbstractExecutor.Method getMethodExecutor(Object obj, String str, Object[] objArr) {
        MethodExecutor methodExecutor = new MethodExecutor(this, obj, str, objArr);
        if (methodExecutor.isAlive()) {
            return methodExecutor;
        }
        return null;
    }

    public final AbstractExecutor.Get getGetExecutor(Object obj, Object obj2) {
        Class<?> cls = obj.getClass();
        String string = toString(obj2);
        if (string != null) {
            PropertyGetExecutor propertyGetExecutor = new PropertyGetExecutor(this, cls, string);
            if (propertyGetExecutor.isAlive()) {
                return propertyGetExecutor;
            }
            BooleanGetExecutor booleanGetExecutor = new BooleanGetExecutor(this, cls, string);
            if (booleanGetExecutor.isAlive()) {
                return booleanGetExecutor;
            }
        }
        MapGetExecutor mapGetExecutor = new MapGetExecutor(this, cls, obj2);
        if (mapGetExecutor.isAlive()) {
            return mapGetExecutor;
        }
        Integer integer = toInteger(obj2);
        if (integer != null) {
            ListGetExecutor listGetExecutor = new ListGetExecutor(this, cls, integer);
            if (listGetExecutor.isAlive()) {
                return listGetExecutor;
            }
        }
        DuckGetExecutor duckGetExecutor = new DuckGetExecutor(this, cls, obj2);
        if (duckGetExecutor.isAlive()) {
            return duckGetExecutor;
        }
        DuckGetExecutor duckGetExecutor2 = new DuckGetExecutor(this, cls, string);
        if (duckGetExecutor2.isAlive()) {
            return duckGetExecutor2;
        }
        return null;
    }

    public final AbstractExecutor.Set getSetExecutor(Object obj, Object obj2, Object obj3) {
        Class<?> cls = obj.getClass();
        String string = toString(obj2);
        if (string != null) {
            PropertySetExecutor propertySetExecutor = new PropertySetExecutor(this, cls, string, obj3);
            if (propertySetExecutor.isAlive()) {
                return propertySetExecutor;
            }
        }
        MapSetExecutor mapSetExecutor = new MapSetExecutor(this, cls, obj2, obj3);
        if (mapSetExecutor.isAlive()) {
            return mapSetExecutor;
        }
        Integer integer = toInteger(obj2);
        if (integer != null) {
            ListSetExecutor listSetExecutor = new ListSetExecutor(this, cls, integer, obj3);
            if (listSetExecutor.isAlive()) {
                return listSetExecutor;
            }
        }
        DuckSetExecutor duckSetExecutor = new DuckSetExecutor(this, cls, obj2, obj3);
        if (duckSetExecutor.isAlive()) {
            return duckSetExecutor;
        }
        DuckSetExecutor duckSetExecutor2 = new DuckSetExecutor(this, cls, string, obj3);
        if (duckSetExecutor2.isAlive()) {
            return duckSetExecutor2;
        }
        return null;
    }
}
