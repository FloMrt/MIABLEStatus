package org.apache.commons.jexl2.internal;

import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public class ArrayIterator implements Iterator<Object> {
    private final Object array;
    private int pos;
    private final int size;

    public ArrayIterator(Object obj) {
        if (obj == null) {
            this.array = null;
            this.pos = 0;
            this.size = 0;
        } else {
            if (!obj.getClass().isArray()) {
                throw new IllegalArgumentException(obj.getClass() + " is not an array");
            }
            this.array = obj;
            this.pos = 0;
            this.size = Array.getLength(obj);
        }
    }

    @Override // java.util.Iterator
    public Object next() {
        int i = this.pos;
        if (i < this.size) {
            Object obj = this.array;
            this.pos = i + 1;
            return Array.get(obj, i);
        }
        throw new NoSuchElementException("No more elements: " + this.pos + " / " + this.size);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.pos < this.size;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
