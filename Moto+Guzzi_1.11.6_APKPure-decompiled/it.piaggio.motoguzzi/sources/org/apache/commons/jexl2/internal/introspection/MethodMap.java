package org.apache.commons.jexl2.internal.introspection;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
final class MethodMap {
    private final Map<String, List<Method>> methodByNameMap = new HashMap();

    MethodMap() {
    }

    public synchronized void add(Method method) {
        String name = method.getName();
        List<Method> arrayList = this.methodByNameMap.get(name);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.methodByNameMap.put(name, arrayList);
        }
        arrayList.add(method);
    }

    public synchronized List<Method> get(String str) {
        return this.methodByNameMap.get(str);
    }

    public synchronized String[] names() {
        Set<String> setKeySet;
        setKeySet = this.methodByNameMap.keySet();
        return (String[]) setKeySet.toArray(new String[setKeySet.size()]);
    }

    public Method find(String str, Object[] objArr) throws MethodKey.AmbiguousException {
        return find(new MethodKey(str, objArr));
    }

    Method find(MethodKey methodKey) throws MethodKey.AmbiguousException {
        List<Method> list = get(methodKey.getMethod());
        if (list == null) {
            return null;
        }
        return methodKey.getMostSpecificMethod(list);
    }
}
