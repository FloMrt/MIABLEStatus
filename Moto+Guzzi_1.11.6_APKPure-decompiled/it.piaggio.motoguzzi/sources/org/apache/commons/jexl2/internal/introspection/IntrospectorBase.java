package org.apache.commons.jexl2.internal.introspection;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.olingo.odata2.api.edm.Edm;

/* JADX INFO: loaded from: classes5.dex */
public class IntrospectorBase {
    private static final Constructor<?> CTOR_MISS = CacheMiss.class.getConstructors()[0];
    protected final Log rlog;
    private final Map<Class<?>, ClassMap> classMethodMaps = new HashMap();
    private final Map<MethodKey, Constructor<?>> constructorsMap = new HashMap();
    private final Map<String, Class<?>> constructibleClasses = new HashMap();
    private ClassLoader loader = getClass().getClassLoader();

    private static class CacheMiss {
    }

    public IntrospectorBase(Log log) {
        this.rlog = log;
    }

    public Class<?> getClassByName(String str) {
        try {
            return Class.forName(str, false, this.loader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public Method getMethod(Class<?> cls, MethodKey methodKey) {
        try {
            return getMap(cls).findMethod(methodKey);
        } catch (MethodKey.AmbiguousException e) {
            Log log = this.rlog;
            if (log == null || !log.isInfoEnabled()) {
                return null;
            }
            this.rlog.info("ambiguous method invocation: " + cls.getName() + Edm.DELIMITER + methodKey.debugString(), e);
            return null;
        }
    }

    public Field getField(Class<?> cls, String str) {
        return getMap(cls).findField(cls, str);
    }

    public String[] getFieldNames(Class<?> cls) {
        if (cls == null) {
            return new String[0];
        }
        return getMap(cls).getFieldNames();
    }

    public String[] getMethodNames(Class<?> cls) {
        if (cls == null) {
            return new String[0];
        }
        return getMap(cls).getMethodNames();
    }

    public Method[] getMethods(Class<?> cls, String str) {
        if (cls == null) {
            return null;
        }
        return getMap(cls).get(str);
    }

    public void setLoader(ClassLoader classLoader) {
        ClassLoader classLoader2 = this.loader;
        if (classLoader == null) {
            classLoader = getClass().getClassLoader();
        }
        if (classLoader.equals(this.loader)) {
            return;
        }
        synchronized (this.constructorsMap) {
            Iterator<Map.Entry<MethodKey, Constructor<?>>> it2 = this.constructorsMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<MethodKey, Constructor<?>> next = it2.next();
                if (isLoadedBy(classLoader2, next.getValue().getDeclaringClass())) {
                    it2.remove();
                    this.constructibleClasses.remove(next.getKey().getMethod());
                }
            }
        }
        synchronized (this.classMethodMaps) {
            Iterator<Map.Entry<Class<?>, ClassMap>> it3 = this.classMethodMaps.entrySet().iterator();
            while (it3.hasNext()) {
                if (isLoadedBy(classLoader2, it3.next().getKey())) {
                    it3.remove();
                }
            }
        }
        this.loader = classLoader;
    }

    private static boolean isLoadedBy(ClassLoader classLoader, Class<?> cls) {
        if (classLoader == null) {
            return false;
        }
        for (ClassLoader classLoader2 = cls.getClassLoader(); classLoader2 != null; classLoader2 = classLoader2.getParent()) {
            if (classLoader2.equals(classLoader)) {
                return true;
            }
        }
        return false;
    }

    public Constructor<?> getConstructor(MethodKey methodKey) {
        return getConstructor(null, methodKey);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0037 A[Catch: AmbiguousException -> 0x006d, ClassNotFoundException -> 0x009b, all -> 0x00cc, TryCatch #3 {ClassNotFoundException -> 0x009b, AmbiguousException -> 0x006d, blocks: (B:12:0x0028, B:16:0x003d, B:15:0x0037, B:17:0x0043, B:19:0x0050, B:20:0x0058, B:22:0x005e, B:23:0x0064), top: B:44:0x0028, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0050 A[Catch: AmbiguousException -> 0x006d, ClassNotFoundException -> 0x009b, all -> 0x00cc, LOOP:0: B:18:0x004e->B:19:0x0050, LOOP_END, TryCatch #3 {ClassNotFoundException -> 0x009b, AmbiguousException -> 0x006d, blocks: (B:12:0x0028, B:16:0x003d, B:15:0x0037, B:17:0x0043, B:19:0x0050, B:20:0x0058, B:22:0x005e, B:23:0x0064), top: B:44:0x0028, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x005e A[Catch: AmbiguousException -> 0x006d, ClassNotFoundException -> 0x009b, all -> 0x00cc, TryCatch #3 {ClassNotFoundException -> 0x009b, AmbiguousException -> 0x006d, blocks: (B:12:0x0028, B:16:0x003d, B:15:0x0037, B:17:0x0043, B:19:0x0050, B:20:0x0058, B:22:0x005e, B:23:0x0064), top: B:44:0x0028, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0064 A[Catch: AmbiguousException -> 0x006d, ClassNotFoundException -> 0x009b, all -> 0x00cc, TRY_LEAVE, TryCatch #3 {ClassNotFoundException -> 0x009b, AmbiguousException -> 0x006d, blocks: (B:12:0x0028, B:16:0x003d, B:15:0x0037, B:17:0x0043, B:19:0x0050, B:20:0x0058, B:22:0x005e, B:23:0x0064), top: B:44:0x0028, outer: #1 }] */
    public Constructor<?> getConstructor(Class<?> cls, MethodKey methodKey) {
        LinkedList linkedList;
        int i;
        Constructor<?> mostSpecificConstructor;
        synchronized (this.constructorsMap) {
            Constructor<?> constructor = this.constructorsMap.get(methodKey);
            if (CTOR_MISS.equals(constructor)) {
                return null;
            }
            if (constructor == null) {
                String method = methodKey.getMethod();
                Class<?> cls2 = this.constructibleClasses.get(method);
                if (cls2 == null) {
                    if (cls != null) {
                        try {
                            if (!cls.getName().equals(methodKey.getMethod())) {
                                cls = this.loader.loadClass(method);
                            }
                        } catch (ClassNotFoundException e) {
                            Log log = this.rlog;
                            if (log != null && log.isInfoEnabled()) {
                                this.rlog.info("unable to find class: " + method + Edm.DELIMITER + methodKey.debugString(), e);
                            }
                            constructor = null;
                        } catch (MethodKey.AmbiguousException e2) {
                            Log log2 = this.rlog;
                            if (log2 != null && log2.isInfoEnabled()) {
                                this.rlog.info("ambiguous constructor invocation: " + method + Edm.DELIMITER + methodKey.debugString(), e2);
                            }
                            constructor = null;
                        }
                    } else {
                        cls = this.loader.loadClass(method);
                    }
                    this.constructibleClasses.put(method, cls);
                    cls2 = cls;
                    linkedList = new LinkedList();
                    for (Constructor<?> constructor2 : cls2.getConstructors()) {
                        linkedList.add(constructor2);
                    }
                    mostSpecificConstructor = methodKey.getMostSpecificConstructor(linkedList);
                    if (mostSpecificConstructor != null) {
                        this.constructorsMap.put(methodKey, mostSpecificConstructor);
                    } else {
                        this.constructorsMap.put(methodKey, CTOR_MISS);
                    }
                    constructor = mostSpecificConstructor;
                } else {
                    linkedList = new LinkedList();
                    while (i < r4) {
                        linkedList.add(constructor2);
                    }
                    mostSpecificConstructor = methodKey.getMostSpecificConstructor(linkedList);
                    if (mostSpecificConstructor != null) {
                        this.constructorsMap.put(methodKey, mostSpecificConstructor);
                    } else {
                        this.constructorsMap.put(methodKey, CTOR_MISS);
                    }
                    constructor = mostSpecificConstructor;
                }
            }
            return constructor;
        }
    }

    private ClassMap getMap(Class<?> cls) {
        ClassMap classMap;
        synchronized (this.classMethodMaps) {
            classMap = this.classMethodMaps.get(cls);
            if (classMap == null) {
                classMap = new ClassMap(cls, this.rlog);
                this.classMethodMaps.put(cls, classMap);
            }
        }
        return classMap;
    }
}
