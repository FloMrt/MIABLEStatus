package org.apache.commons.jexl2.internal;

import java.util.Enumeration;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class EnumerationIterator<T> implements Iterator<T> {
    private final Enumeration<T> enumeration;

    @Override // java.util.Iterator
    public void remove() {
    }

    public EnumerationIterator(Enumeration<T> enumeration) {
        this.enumeration = enumeration;
    }

    @Override // java.util.Iterator
    public T next() {
        return this.enumeration.nextElement();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.enumeration.hasMoreElements();
    }
}
