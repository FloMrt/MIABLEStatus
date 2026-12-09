package org.apache.commons.jexl2;

/* JADX INFO: loaded from: classes5.dex */
public class ObjectContext<T> implements JexlContext {
    private final JexlEngine jexl;
    private final T object;

    public ObjectContext(JexlEngine jexlEngine, T t) {
        this.jexl = jexlEngine;
        this.object = t;
    }

    @Override // org.apache.commons.jexl2.JexlContext
    public Object get(String str) {
        return this.jexl.getProperty(this.object, str);
    }

    @Override // org.apache.commons.jexl2.JexlContext
    public void set(String str, Object obj) {
        this.jexl.setProperty(this.object, str, obj);
    }

    @Override // org.apache.commons.jexl2.JexlContext
    public boolean has(String str) {
        return this.jexl.getUberspect().getPropertyGet(this.object, str, null) != null;
    }
}
