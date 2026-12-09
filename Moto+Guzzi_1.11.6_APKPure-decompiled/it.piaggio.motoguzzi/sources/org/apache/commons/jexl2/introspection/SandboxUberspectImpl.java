package org.apache.commons.jexl2.introspection;

import org.apache.commons.jexl2.JexlInfo;
import org.apache.commons.logging.Log;

/* JADX INFO: loaded from: classes5.dex */
public class SandboxUberspectImpl extends UberspectImpl {
    protected final Sandbox sandbox;

    public SandboxUberspectImpl(Log log, Sandbox sandbox) {
        super(log);
        if (sandbox == null) {
            throw new NullPointerException("sandbox can not be null");
        }
        this.sandbox = sandbox;
    }

    @Override // org.apache.commons.jexl2.introspection.UberspectImpl
    public void setLoader(ClassLoader classLoader) {
        base().setLoader(classLoader);
    }

    @Override // org.apache.commons.jexl2.introspection.UberspectImpl, org.apache.commons.jexl2.introspection.Uberspect
    public JexlMethod getConstructorMethod(Object obj, Object[] objArr, JexlInfo jexlInfo) {
        String string;
        if (!(obj instanceof Class)) {
            if (obj != null) {
                string = obj.toString();
            }
            return null;
        }
        string = ((Class) obj).getName();
        if (this.sandbox.execute(string, "") != null) {
            return super.getConstructorMethod(string, objArr, jexlInfo);
        }
        return null;
    }

    @Override // org.apache.commons.jexl2.introspection.UberspectImpl, org.apache.commons.jexl2.introspection.Uberspect
    public JexlMethod getMethod(Object obj, String str, Object[] objArr, JexlInfo jexlInfo) {
        String strExecute;
        if (obj == null || str == null || (strExecute = this.sandbox.execute(obj.getClass().getName(), str)) == null) {
            return null;
        }
        return getMethodExecutor(obj, strExecute, objArr);
    }

    @Override // org.apache.commons.jexl2.introspection.UberspectImpl, org.apache.commons.jexl2.introspection.Uberspect
    public JexlPropertyGet getPropertyGet(Object obj, Object obj2, JexlInfo jexlInfo) {
        String str;
        if (obj == null || obj2 == null || (str = this.sandbox.read(obj.getClass().getName(), obj2.toString())) == null) {
            return null;
        }
        return super.getPropertyGet(obj, str, jexlInfo);
    }

    @Override // org.apache.commons.jexl2.introspection.UberspectImpl, org.apache.commons.jexl2.introspection.Uberspect
    public JexlPropertySet getPropertySet(Object obj, Object obj2, Object obj3, JexlInfo jexlInfo) {
        String strWrite;
        if (obj == null || obj2 == null || (strWrite = this.sandbox.write(obj.getClass().getName(), obj2.toString())) == null) {
            return null;
        }
        return super.getPropertySet(obj, strWrite, obj3, jexlInfo);
    }
}
