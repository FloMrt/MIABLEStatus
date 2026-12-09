package org.apache.commons.jexl2.internal.introspection;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.logging.Log;

/* JADX INFO: loaded from: classes5.dex */
final class ClassMap {
    private final Map<String, Field> fieldCache;
    private final MethodCache methodCache;

    ClassMap(Class<?> cls, Log log) {
        this.methodCache = createMethodCache(cls, log);
        this.fieldCache = createFieldCache(cls);
    }

    Field findField(Class<?> cls, String str) {
        return this.fieldCache.get(str);
    }

    String[] getFieldNames() {
        return (String[]) this.fieldCache.keySet().toArray(new String[this.fieldCache.size()]);
    }

    private static Map<String, Field> createFieldCache(Class<?> cls) {
        Field[] fields = cls.getFields();
        if (fields.length > 0) {
            HashMap map = new HashMap();
            for (Field field : fields) {
                map.put(field.getName(), field);
            }
            return map;
        }
        return Collections.EMPTY_MAP;
    }

    String[] getMethodNames() {
        return this.methodCache.names();
    }

    Method[] get(String str) {
        return this.methodCache.get(str);
    }

    Method findMethod(MethodKey methodKey) throws MethodKey.AmbiguousException {
        return this.methodCache.get(methodKey);
    }

    private static MethodCache createMethodCache(Class<?> cls, Log log) {
        MethodCache methodCache = new MethodCache();
        while (cls != null) {
            if (Modifier.isPublic(cls.getModifiers())) {
                populateMethodCacheWith(methodCache, cls, log);
            }
            for (Class<?> cls2 : cls.getInterfaces()) {
                populateMethodCacheWithInterface(methodCache, cls2, log);
            }
            cls = cls.getSuperclass();
        }
        return methodCache;
    }

    private static void populateMethodCacheWithInterface(MethodCache methodCache, Class<?> cls, Log log) {
        if (Modifier.isPublic(cls.getModifiers())) {
            populateMethodCacheWith(methodCache, cls, log);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            populateMethodCacheWithInterface(methodCache, cls2, log);
        }
    }

    private static void populateMethodCacheWith(MethodCache methodCache, Class<?> cls, Log log) {
        try {
            Method[] declaredMethods = cls.getDeclaredMethods();
            for (int i = 0; i < declaredMethods.length; i++) {
                if (Modifier.isPublic(declaredMethods[i].getModifiers())) {
                    methodCache.put(declaredMethods[i]);
                }
            }
        } catch (SecurityException e) {
            if (log.isDebugEnabled()) {
                log.debug("While accessing methods of " + cls + ": ", e);
            }
        }
    }

    static final class MethodCache {
        private static final Method CACHE_MISS = cacheMiss();
        private static final int PRIMITIVE_SIZE = 13;
        private static final Map<Class<?>, Class<?>> PRIMITIVE_TYPES;
        private final Map<MethodKey, Method> methods = new HashMap();
        private final MethodMap methodMap = new MethodMap();

        MethodCache() {
        }

        public static Method cacheMiss() {
            try {
                return MethodCache.class.getMethod("cacheMiss", null);
            } catch (Exception unused) {
                return null;
            }
        }

        static {
            HashMap map = new HashMap(13);
            PRIMITIVE_TYPES = map;
            map.put(Boolean.TYPE, Boolean.class);
            map.put(Byte.TYPE, Byte.class);
            map.put(Character.TYPE, Character.class);
            map.put(Double.TYPE, Double.class);
            map.put(Float.TYPE, Float.class);
            map.put(Integer.TYPE, Integer.class);
            map.put(Long.TYPE, Long.class);
            map.put(Short.TYPE, Short.class);
        }

        static Class<?> primitiveClass(Class<?> cls) {
            Class<?> cls2 = PRIMITIVE_TYPES.get(cls);
            return cls2 == null ? cls : cls2;
        }

        Method get(MethodKey methodKey) throws MethodKey.AmbiguousException {
            synchronized (this.methodMap) {
                Method methodFind = this.methods.get(methodKey);
                Method method = CACHE_MISS;
                if (methodFind == method) {
                    return null;
                }
                if (methodFind == null) {
                    try {
                        methodFind = this.methodMap.find(methodKey);
                        if (methodFind != null) {
                            this.methods.put(methodKey, methodFind);
                        } else {
                            this.methods.put(methodKey, method);
                        }
                    } catch (MethodKey.AmbiguousException e) {
                        this.methods.put(methodKey, CACHE_MISS);
                        throw e;
                    }
                }
                return methodFind;
            }
        }

        void put(Method method) {
            synchronized (this.methodMap) {
                MethodKey methodKey = new MethodKey(method);
                if (this.methods.get(methodKey) == null) {
                    this.methods.put(methodKey, method);
                    this.methodMap.add(method);
                }
            }
        }

        String[] names() {
            String[] strArrNames;
            synchronized (this.methodMap) {
                strArrNames = this.methodMap.names();
            }
            return strArrNames;
        }

        Method[] get(String str) {
            synchronized (this.methodMap) {
                List<Method> list = this.methodMap.get(str);
                if (list == null || list.isEmpty()) {
                    return null;
                }
                return (Method[]) list.toArray(new Method[list.size()]);
            }
        }
    }
}
