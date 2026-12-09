package org.apache.commons.jexl2.internal;

import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class MapGetExecutor extends AbstractExecutor.Get {
    private static final Method MAP_GET = initMarker(Map.class, "get", Object.class);
    private final Object property;

    public MapGetExecutor(Introspector introspector, Class<?> cls, Object obj) {
        super(cls, discover(cls));
        this.property = obj;
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor
    public Object getTargetProperty() {
        return this.property;
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor.Get
    public Object execute(Object obj) {
        return ((Map) obj).get(this.property);
    }

    @Override // org.apache.commons.jexl2.internal.AbstractExecutor.Get
    public Object tryExecute(Object obj, Object obj2) {
        if (obj != null && this.method != null && this.objectClass.equals(obj.getClass()) && (obj2 == null || this.property.getClass().equals(obj2.getClass()))) {
            return ((Map) obj).get(obj2);
        }
        return TRY_FAILED;
    }

    static Method discover(Class<?> cls) {
        if (Map.class.isAssignableFrom(cls)) {
            return MAP_GET;
        }
        return null;
    }
}
