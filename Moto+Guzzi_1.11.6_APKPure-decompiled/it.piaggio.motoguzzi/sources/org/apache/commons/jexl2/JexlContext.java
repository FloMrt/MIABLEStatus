package org.apache.commons.jexl2;

/* JADX INFO: loaded from: classes5.dex */
public interface JexlContext {
    Object get(String str);

    boolean has(String str);

    void set(String str, Object obj);
}
