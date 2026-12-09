package org.apache.commons.jexl2.internal;

import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.apache.commons.jexl2.internal.introspection.MethodKey;

/* JADX INFO: loaded from: classes5.dex */
public final class MethodExecutor extends AbstractExecutor.Method {
    private final boolean isVarArgs;

    public MethodExecutor(Introspector introspector, Object obj, String str, Object[] objArr) {
        super(obj.getClass(), discover(introspector, obj, str, objArr));
        this.isVarArgs = this.method != null && isVarArgMethod(this.method);
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor.Method
    public Object execute(Object obj, Object[] objArr) throws IllegalAccessException, InvocationTargetException {
        if (this.isVarArgs) {
            Class<?>[] parameterTypes = this.method.getParameterTypes();
            int length = parameterTypes.length - 1;
            Class<?> componentType = parameterTypes[length].getComponentType();
            if (objArr.length >= length) {
                objArr = handleVarArg(componentType, length, objArr);
            }
        }
        if (this.method.getDeclaringClass() == ArrayListWrapper.class && obj.getClass().isArray()) {
            return this.method.invoke(new ArrayListWrapper(obj), objArr);
        }
        return this.method.invoke(obj, objArr);
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor.Method
    public Object tryExecute(String str, Object obj, Object[] objArr) {
        MethodKey methodKey = new MethodKey(str, objArr);
        if (this.objectClass.equals(obj.getClass()) && methodKey.equals(this.key)) {
            try {
                return execute(obj, objArr);
            } catch (IllegalAccessException unused) {
                return TRY_FAILED;
            } catch (InvocationTargetException unused2) {
                return TRY_FAILED;
            }
        }
        return TRY_FAILED;
    }

    private static AbstractExecutor.Method.Parameter discover(Introspector introspector, Object obj, String str, Object[] objArr) {
        Class<?> cls = obj.getClass();
        MethodKey methodKey = new MethodKey(str, objArr);
        Method method = introspector.getMethod(cls, methodKey);
        if (method == null && cls.isArray()) {
            method = introspector.getMethod(ArrayListWrapper.class, methodKey);
        }
        if (method == null && (obj instanceof Class)) {
            method = introspector.getMethod((Class) obj, methodKey);
        }
        return new AbstractExecutor.Method.Parameter(method, methodKey);
    }

    protected Object[] handleVarArg(Class<?> cls, int i, Object[] objArr) {
        int length = objArr.length - i;
        if (length == 1) {
            Object obj = objArr[i];
            if (obj != null) {
                Class<?> cls2 = obj.getClass();
                if (!cls2.isArray() || !cls2.getComponentType().equals(cls)) {
                    Object objNewInstance = Array.newInstance(cls, 1);
                    Array.set(objNewInstance, 0, objArr[i]);
                    objArr[i] = objNewInstance;
                }
            }
            return objArr;
        }
        Object objNewInstance2 = Array.newInstance(cls, length);
        for (int i2 = 0; i2 < length; i2++) {
            Array.set(objNewInstance2, i2, objArr[i + i2]);
        }
        Object[] objArr2 = new Object[i + 1];
        System.arraycopy(objArr, 0, objArr2, 0, i);
        objArr2[i] = objNewInstance2;
        return objArr2;
    }

    private static boolean isVarArgMethod(Method method) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        if (parameterTypes == null || parameterTypes.length == 0) {
            return false;
        }
        return parameterTypes[parameterTypes.length - 1].isArray();
    }
}
