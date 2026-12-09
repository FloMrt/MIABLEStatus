package org.apache.commons.jexl2.introspection;

/* JADX INFO: loaded from: classes5.dex */
public interface JexlPropertyGet {
    Object invoke(Object obj) throws Exception;

    boolean isCacheable();

    boolean tryFailed(Object obj);

    Object tryInvoke(Object obj, Object obj2);
}
