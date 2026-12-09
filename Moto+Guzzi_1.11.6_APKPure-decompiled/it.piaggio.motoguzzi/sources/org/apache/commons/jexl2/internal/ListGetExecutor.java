package org.apache.commons.jexl2.internal;

import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class ListGetExecutor extends AbstractExecutor.Get {
    private static final Method ARRAY_GET = initMarker(Array.class, "get", Object.class, Integer.TYPE);
    private static final Method LIST_GET = initMarker(List.class, "get", Integer.TYPE);
    private final Integer property;

    public ListGetExecutor(Introspector introspector, Class<?> cls, Integer num) {
        super(cls, discover(cls));
        this.property = num;
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor
    public Object getTargetProperty() {
        return this.property;
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor.Get
    public Object execute(Object obj) {
        if (this.method == ARRAY_GET) {
            return Array.get(obj, this.property.intValue());
        }
        return ((List) obj).get(this.property.intValue());
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor.Get
    public Object tryExecute(Object obj, Object obj2) {
        if (obj != null && this.method != null && this.objectClass.equals(obj.getClass()) && (obj2 instanceof Integer)) {
            if (this.method == ARRAY_GET) {
                return Array.get(obj, ((Integer) obj2).intValue());
            }
            return ((List) obj).get(((Integer) obj2).intValue());
        }
        return TRY_FAILED;
    }

    static Method discover(Class<?> cls) {
        if (cls.isArray()) {
            return ARRAY_GET;
        }
        if (List.class.isAssignableFrom(cls)) {
            return LIST_GET;
        }
        return null;
    }
}
