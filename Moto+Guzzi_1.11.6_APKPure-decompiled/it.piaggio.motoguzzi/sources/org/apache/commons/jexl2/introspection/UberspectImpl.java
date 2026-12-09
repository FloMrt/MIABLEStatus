package org.apache.commons.jexl2.introspection;

import java.beans.IntrospectionException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;
import org.apache.commons.jexl2.JexlException;
import org.apache.commons.jexl2.JexlInfo;
import org.apache.commons.jexl2.internal.AbstractExecutor;
import org.apache.commons.jexl2.internal.ArrayIterator;
import org.apache.commons.jexl2.internal.EnumerationIterator;
import org.apache.commons.jexl2.internal.Introspector;
import org.apache.commons.jexl2.internal.introspection.MethodKey;
import org.apache.commons.logging.Log;

/* JADX INFO: loaded from: classes5.dex */
public class UberspectImpl extends Introspector implements Uberspect {
    public static final Object TRY_FAILED = AbstractExecutor.TRY_FAILED;

    public UberspectImpl(Log log) {
        super(log);
    }

    public void setLoader(ClassLoader classLoader) {
        base().setLoader(classLoader);
    }

    @Override // org.apache.commons.jexl2.introspection.Uberspect
    public Iterator<?> getIterator(Object obj, JexlInfo jexlInfo) {
        if (obj instanceof Iterator) {
            return (Iterator) obj;
        }
        if (obj.getClass().isArray()) {
            return new ArrayIterator(obj);
        }
        if (obj instanceof Map) {
            return ((Map) obj).values().iterator();
        }
        if (obj instanceof Enumeration) {
            return new EnumerationIterator((Enumeration) obj);
        }
        if (obj instanceof Iterable) {
            return ((Iterable) obj).iterator();
        }
        try {
            AbstractExecutor.Method methodExecutor = getMethodExecutor(obj, "iterator", null);
            if (methodExecutor == null || !Iterator.class.isAssignableFrom(methodExecutor.getReturnType())) {
                return null;
            }
            return (Iterator) methodExecutor.execute(obj, null);
        } catch (Exception e) {
            throw new JexlException(jexlInfo, "unable to generate iterator()", e);
        }
    }

    public JexlMethod getMethod(Object obj, String str, Object[] objArr, JexlInfo jexlInfo) {
        return getMethodExecutor(obj, str, objArr);
    }

    @Override // org.apache.commons.jexl2.introspection.Uberspect
    @Deprecated
    public Constructor<?> getConstructor(Object obj, Object[] objArr, JexlInfo jexlInfo) {
        return getConstructor(obj, objArr);
    }

    public JexlMethod getConstructorMethod(Object obj, Object[] objArr, JexlInfo jexlInfo) {
        Constructor<?> constructor = getConstructor(obj, objArr);
        if (constructor != null) {
            return new ConstructorMethod(constructor);
        }
        return null;
    }

    public JexlPropertyGet getPropertyGet(Object obj, Object obj2, JexlInfo jexlInfo) {
        Field field;
        JexlPropertyGet getExecutor = getGetExecutor(obj, obj2);
        return (getExecutor != null || obj == null || obj2 == null || (getExecutor = getIndexedGet(obj, obj2.toString())) != null || (field = getField(obj, obj2.toString(), jexlInfo)) == null) ? getExecutor : new FieldPropertyGet(field);
    }

    public JexlPropertySet getPropertySet(Object obj, Object obj2, Object obj3, JexlInfo jexlInfo) {
        Field field;
        AbstractExecutor.Set setExecutor = getSetExecutor(obj, obj2, obj3);
        return (setExecutor != null || obj == null || obj2 == null || (field = getField(obj, obj2.toString(), jexlInfo)) == null || Modifier.isFinal(field.getModifiers()) || !(obj3 == null || MethodKey.isInvocationConvertible(field.getType(), obj3.getClass(), false))) ? setExecutor : new FieldPropertySet(field);
    }

    public Field getField(Object obj, String str, JexlInfo jexlInfo) {
        return getField(obj instanceof Class ? (Class) obj : obj.getClass(), str);
    }

    protected JexlPropertyGet getIndexedGet(Object obj, String str) {
        if (obj == null || str == null) {
            return null;
        }
        String str2 = str.substring(0, 1).toUpperCase() + str.substring(1);
        Class<?> cls = obj.getClass();
        Method[] methods = getMethods(obj.getClass(), "get" + str2);
        Method[] methods2 = getMethods(obj.getClass(), "set" + str2);
        if (methods != null) {
            return new IndexedType(str, cls, methods, methods2);
        }
        return null;
    }

    private static final class IndexedType implements JexlPropertyGet {
        private final Class<?> clazz;
        private final String container;
        private final Method[] getters;
        private final Method[] setters;

        @Override // org.apache.commons.jexl2.introspection.JexlPropertyGet
        public boolean isCacheable() {
            return true;
        }

        IndexedType(String str, Class<?> cls, Method[] methodArr, Method[] methodArr2) {
            this.container = str;
            this.clazz = cls;
            this.getters = methodArr;
            this.setters = methodArr2;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
        @Override // org.apache.commons.jexl2.introspection.JexlPropertyGet
        public Object invoke(Object obj) throws Exception {
            if (obj != null && this.clazz.equals(obj.getClass())) {
                return new IndexedContainer(this, obj);
            }
            throw new IntrospectionException("property resolution error");
        }

        @Override // org.apache.commons.jexl2.introspection.JexlPropertyGet
        public Object tryInvoke(Object obj, Object obj2) {
            if (obj != null && obj2 != null && this.clazz.equals(obj.getClass()) && this.container.equals(obj2.toString())) {
                return new IndexedContainer(this, obj);
            }
            return UberspectImpl.TRY_FAILED;
        }

        @Override // org.apache.commons.jexl2.introspection.JexlPropertyGet
        public boolean tryFailed(Object obj) {
            return obj == UberspectImpl.TRY_FAILED;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
        public Object invokeGet(Object obj, Object obj2) throws Exception {
            Method mostSpecificMethod;
            Method[] methodArr = this.getters;
            if (methodArr != null) {
                Object[] objArr = {obj2};
                if (methodArr.length == 1) {
                    mostSpecificMethod = methodArr[0];
                } else {
                    mostSpecificMethod = new MethodKey(this.getters[0].getName(), objArr).getMostSpecificMethod(Arrays.asList(this.getters));
                }
                if (mostSpecificMethod != null) {
                    return mostSpecificMethod.invoke(obj, objArr);
                }
            }
            throw new IntrospectionException("property get error: " + obj.getClass().toString() + "@" + obj2.toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
        public Object invokeSet(Object obj, Object obj2, Object obj3) throws Exception {
            Method mostSpecificMethod;
            Method[] methodArr = this.setters;
            if (methodArr != null) {
                Object[] objArr = {obj2, obj3};
                if (methodArr.length == 1) {
                    mostSpecificMethod = methodArr[0];
                } else {
                    mostSpecificMethod = new MethodKey(this.setters[0].getName(), objArr).getMostSpecificMethod(Arrays.asList(this.setters));
                }
                if (mostSpecificMethod != null) {
                    return mostSpecificMethod.invoke(obj, objArr);
                }
            }
            throw new IntrospectionException("property set error: " + obj.getClass().toString() + "@" + obj2.toString());
        }
    }

    public static final class IndexedContainer {
        private final Object object;
        private final IndexedType type;

        private IndexedContainer(IndexedType indexedType, Object obj) {
            this.type = indexedType;
            this.object = obj;
        }

        public Object get(Object obj) throws Exception {
            return this.type.invokeGet(this.object, obj);
        }

        public Object set(Object obj, Object obj2) throws Exception {
            return this.type.invokeSet(this.object, obj, obj2);
        }
    }

    private final class ConstructorMethod implements JexlMethod {
        private final Constructor<?> ctor;

        @Override // org.apache.commons.jexl2.introspection.JexlMethod
        public boolean isCacheable() {
            return true;
        }

        private ConstructorMethod(Constructor<?> constructor) {
            this.ctor = constructor;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
        @Override // org.apache.commons.jexl2.introspection.JexlMethod
        public Object invoke(Object obj, Object[] objArr) throws Exception {
            Class<?> declaringClass;
            if (obj instanceof Class) {
                declaringClass = (Class) obj;
            } else if (obj != null) {
                declaringClass = UberspectImpl.this.getClassByName(obj.toString());
            } else {
                declaringClass = this.ctor.getDeclaringClass();
            }
            if (declaringClass.equals(this.ctor.getDeclaringClass())) {
                return this.ctor.newInstance(objArr);
            }
            throw new IntrospectionException("constructor resolution error");
        }

        @Override // org.apache.commons.jexl2.introspection.JexlMethod
        public Object tryInvoke(String str, Object obj, Object[] objArr) {
            Class<?> declaringClass;
            if (obj instanceof Class) {
                declaringClass = (Class) obj;
            } else if (obj != null) {
                declaringClass = UberspectImpl.this.getClassByName(obj.toString());
            } else {
                declaringClass = this.ctor.getDeclaringClass();
            }
            if (declaringClass.equals(this.ctor.getDeclaringClass()) && (str == null || str.equals(declaringClass.getName()))) {
                try {
                    return this.ctor.newInstance(objArr);
                } catch (IllegalAccessException unused) {
                    return UberspectImpl.TRY_FAILED;
                } catch (IllegalArgumentException unused2) {
                    return UberspectImpl.TRY_FAILED;
                } catch (InstantiationException unused3) {
                    return UberspectImpl.TRY_FAILED;
                } catch (InvocationTargetException unused4) {
                    return UberspectImpl.TRY_FAILED;
                }
            }
            return UberspectImpl.TRY_FAILED;
        }

        @Override // org.apache.commons.jexl2.introspection.JexlMethod
        public boolean tryFailed(Object obj) {
            return obj == UberspectImpl.TRY_FAILED;
        }

        @Override // org.apache.commons.jexl2.introspection.JexlMethod
        public Class<?> getReturnType() {
            return this.ctor.getDeclaringClass();
        }
    }

    @Deprecated
    public static final class FieldPropertyGet implements JexlPropertyGet {
        private final Field field;

        @Override // org.apache.commons.jexl2.introspection.JexlPropertyGet
        public boolean isCacheable() {
            return true;
        }

        public FieldPropertyGet(Field field) {
            this.field = field;
        }

        @Override // org.apache.commons.jexl2.introspection.JexlPropertyGet
        public Object invoke(Object obj) throws Exception {
            return this.field.get(obj);
        }

        @Override // org.apache.commons.jexl2.introspection.JexlPropertyGet
        public Object tryInvoke(Object obj, Object obj2) {
            if (obj.getClass().equals(this.field.getDeclaringClass()) && obj2.equals(this.field.getName())) {
                try {
                    return this.field.get(obj);
                } catch (IllegalAccessException unused) {
                    return UberspectImpl.TRY_FAILED;
                }
            }
            return UberspectImpl.TRY_FAILED;
        }

        @Override // org.apache.commons.jexl2.introspection.JexlPropertyGet
        public boolean tryFailed(Object obj) {
            return obj == UberspectImpl.TRY_FAILED;
        }
    }

    @Deprecated
    public static final class FieldPropertySet implements JexlPropertySet {
        private final Field field;

        @Override // org.apache.commons.jexl2.introspection.JexlPropertySet
        public boolean isCacheable() {
            return true;
        }

        public FieldPropertySet(Field field) {
            this.field = field;
        }

        @Override // org.apache.commons.jexl2.introspection.JexlPropertySet
        public Object invoke(Object obj, Object obj2) throws Exception {
            this.field.set(obj, obj2);
            return obj2;
        }

        @Override // org.apache.commons.jexl2.introspection.JexlPropertySet
        public Object tryInvoke(Object obj, Object obj2, Object obj3) {
            if (obj.getClass().equals(this.field.getDeclaringClass()) && obj2.equals(this.field.getName()) && (obj3 == null || MethodKey.isInvocationConvertible(this.field.getType(), obj3.getClass(), false))) {
                try {
                    this.field.set(obj, obj3);
                    return obj3;
                } catch (IllegalAccessException unused) {
                    return UberspectImpl.TRY_FAILED;
                }
            }
            return UberspectImpl.TRY_FAILED;
        }

        @Override // org.apache.commons.jexl2.introspection.JexlPropertySet
        public boolean tryFailed(Object obj) {
            return obj == UberspectImpl.TRY_FAILED;
        }
    }
}
