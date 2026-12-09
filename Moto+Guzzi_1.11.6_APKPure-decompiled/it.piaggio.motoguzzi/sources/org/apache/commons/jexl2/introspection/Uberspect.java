package org.apache.commons.jexl2.introspection;

import java.lang.reflect.Constructor;
import java.util.Iterator;
import org.apache.commons.jexl2.JexlInfo;

/* JADX INFO: loaded from: classes5.dex */
public interface Uberspect {
    @Deprecated
    Constructor<?> getConstructor(Object obj, Object[] objArr, JexlInfo jexlInfo);

    JexlMethod getConstructorMethod(Object obj, Object[] objArr, JexlInfo jexlInfo);

    Iterator<?> getIterator(Object obj, JexlInfo jexlInfo);

    JexlMethod getMethod(Object obj, String str, Object[] objArr, JexlInfo jexlInfo);

    JexlPropertyGet getPropertyGet(Object obj, Object obj2, JexlInfo jexlInfo);

    JexlPropertySet getPropertySet(Object obj, Object obj2, Object obj3, JexlInfo jexlInfo);

    void setClassLoader(ClassLoader classLoader);
}
