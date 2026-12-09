package xyz.kumaraswamy.autostart;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import me.weishu.reflection.Reflection;

/* JADX INFO: loaded from: classes5.dex */
public class Autostart {
    private static final String MIUI_CLAZZ = "android.miui.AppOpsUtils";
    private static final String POLICY_CLAZZ = "miui.content.pm.PreloadedAppPolicy";
    private static final int STATE_DISABLED = 1;
    private static final int STATE_ENABLED = 0;
    private static final String TAG = "Autostart";
    private static final String XIAOMI_NAME = "xiaomi";
    private static boolean isReflectionEnabled = false;
    private final Context context;

    public enum State {
        ENABLED,
        DISABLED,
        NO_INFO,
        UNEXPECTED_RESULT
    }

    public static boolean isXiaomi() {
        return Build.MANUFACTURER.equalsIgnoreCase(XIAOMI_NAME);
    }

    public Autostart(Context context) throws Exception {
        if (!isXiaomi()) {
            throw new Exception("Not a Xiaomi device");
        }
        this.context = context;
        if (isReflectionEnabled) {
            return;
        }
        Reflection.unseal(context);
        isReflectionEnabled = true;
    }

    public boolean isAutoStartEnabled() throws Exception {
        return getAutoStartState() == State.ENABLED;
    }

    public State getAutoStartState() throws Exception {
        Class<?> clazz = getClazz(MIUI_CLAZZ);
        if (clazz == null) {
            return State.NO_INFO;
        }
        Method methodFindMethod = findMethod(clazz);
        if (methodFindMethod == null) {
            return State.NO_INFO;
        }
        Context context = this.context;
        Object objInvoke = methodFindMethod.invoke(null, context, context.getPackageName());
        if (!(objInvoke instanceof Integer)) {
            return State.UNEXPECTED_RESULT;
        }
        int iIntValue = ((Integer) objInvoke).intValue();
        if (iIntValue == 0) {
            return State.ENABLED;
        }
        if (iIntValue == 1) {
            return State.DISABLED;
        }
        return State.UNEXPECTED_RESULT;
    }

    public String[] defaultWhiteListedPackages() throws IllegalAccessException, NoSuchFieldException {
        Class<?> clazz = getClazz(POLICY_CLAZZ);
        if (clazz == null) {
            return new String[0];
        }
        Field declaredField = clazz.getDeclaredField("sProtectedDataApps");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(null);
        if (obj instanceof ArrayList) {
            return (String[]) ((ArrayList) obj).toArray(new String[0]);
        }
        if (obj == null) {
            return new String[0];
        }
        Log.e(TAG, "defaultWhiteListedPackages() unexpected result type " + obj.getClass());
        return new String[0];
    }

    private Class<?> getClazz(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    private Method findMethod(Class<?> cls) {
        try {
            Method declaredMethod = cls.getDeclaredMethod("getApplicationAutoStart", Context.class, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            for (Method method : cls.getDeclaredMethods()) {
                if (method.getName().equals("getApplicationAutoStart")) {
                    Log.i(TAG, "Found a new method matching method name");
                }
            }
            return null;
        }
    }
}
