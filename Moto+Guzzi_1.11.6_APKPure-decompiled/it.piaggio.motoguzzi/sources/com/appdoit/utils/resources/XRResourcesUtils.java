package com.appdoit.utils.resources;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: XRResourcesUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u0016\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u0016\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J \u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0005R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/appdoit/utils/resources/XRResourcesUtils;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getDrawableResourceIdFromName", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "name", "getRawResourceIdFromName", "getStringResourceIdFromName", "getStringResourceByName", "defaultValue", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class XRResourcesUtils {
    public static final XRResourcesUtils INSTANCE = new XRResourcesUtils();
    private static final String TAG = XRResourcesUtils.class.getName();

    private XRResourcesUtils() {
    }

    public final int getDrawableResourceIdFromName(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        return context.getResources().getIdentifier(name, "drawable", context.getPackageName());
    }

    public final int getRawResourceIdFromName(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        return context.getResources().getIdentifier(name, "raw", context.getPackageName());
    }

    public final int getStringResourceIdFromName(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        return context.getResources().getIdentifier(name, TypedValues.Custom.S_STRING, context.getPackageName());
    }

    public final String getStringResourceByName(Context context, String name, String defaultValue) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        if (name == null) {
            return defaultValue;
        }
        try {
            String string = context.getString(context.getResources().getIdentifier(name, TypedValues.Custom.S_STRING, context.getPackageName()), defaultValue);
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Resources.NotFoundException unused) {
            Log.w(TAG, "String resource with name " + name + " not found! Return default value " + defaultValue);
            return defaultValue;
        }
    }
}
