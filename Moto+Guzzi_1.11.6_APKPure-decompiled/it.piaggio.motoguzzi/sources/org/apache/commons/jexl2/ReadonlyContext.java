package org.apache.commons.jexl2;

/* JADX INFO: loaded from: classes5.dex */
public final class ReadonlyContext implements JexlContext {
    private final JexlContext wrapped;

    public ReadonlyContext(JexlContext jexlContext) {
        this.wrapped = jexlContext;
    }

    @Override // org.apache.commons.jexl2.JexlContext
    public Object get(String str) {
        return this.wrapped.get(str);
    }

    @Override // org.apache.commons.jexl2.JexlContext
    public void set(String str, Object obj) {
        throw new UnsupportedOperationException("Not supported.");
    }

    @Override // org.apache.commons.jexl2.JexlContext
    public boolean has(String str) {
        return this.wrapped.has(str);
    }
}
