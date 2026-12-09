package com.appdoit.utils.logger;

import android.content.Context;
import android.util.Log;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.apache.olingo.odata2.api.edm.Edm;

/* JADX INFO: compiled from: XRLog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\bJ\u0010\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J-\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u0018\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0019\"\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u001aJ-\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u0018\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0019\"\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u001aJ-\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u0018\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0019\"\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u001aJ-\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u0018\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0019\"\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u001aJ-\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u0018\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0019\"\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/appdoit/utils/logger/XRLog;", "", "<init>", "()V", "DEFAULT_TAG_FORMAT", "", "mTagFormat", "mIsDebugMode", "", "mIsGloballyDisabled", "setLoggerFormat", "", "format", "init", "applicationContext", "Landroid/content/Context;", "setGloballyDisabled", "forceDisable", "v", "msg", "d", "i", "w", "e", "msgParams", "", "(Ljava/lang/String;[Ljava/lang/Object;)V", "buildTag", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class XRLog {
    private static boolean mIsDebugMode;
    private static boolean mIsGloballyDisabled;
    public static final XRLog INSTANCE = new XRLog();
    private static final String DEFAULT_TAG_FORMAT = "[%s.%s() : %d]";
    private static String mTagFormat = DEFAULT_TAG_FORMAT;

    private XRLog() {
    }

    public final void setLoggerFormat(String format) {
        Intrinsics.checkNotNullParameter(format, "format");
        mTagFormat = format;
    }

    public final void init(Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        mIsDebugMode = (applicationContext.getApplicationInfo().flags & 2) != 0;
    }

    public final void setGloballyDisabled(boolean forceDisable) {
        mIsGloballyDisabled = forceDisable;
    }

    public final void v(String msg) {
        if (!mIsDebugMode || mIsGloballyDisabled) {
            return;
        }
        String strBuildTag = buildTag();
        Intrinsics.checkNotNull(msg);
        Log.v(strBuildTag, msg);
    }

    public final void d(String msg) {
        if (!mIsDebugMode || mIsGloballyDisabled) {
            return;
        }
        String strBuildTag = buildTag();
        Intrinsics.checkNotNull(msg);
        Log.d(strBuildTag, msg);
    }

    public final void i(String msg) {
        if (!mIsDebugMode || mIsGloballyDisabled) {
            return;
        }
        String strBuildTag = buildTag();
        Intrinsics.checkNotNull(msg);
        Log.i(strBuildTag, msg);
    }

    public final void w(String msg) {
        if (!mIsDebugMode || mIsGloballyDisabled) {
            return;
        }
        String strBuildTag = buildTag();
        Intrinsics.checkNotNull(msg);
        Log.w(strBuildTag, msg);
    }

    public final void e(String msg) {
        if (!mIsDebugMode || mIsGloballyDisabled) {
            return;
        }
        String strBuildTag = buildTag();
        Intrinsics.checkNotNull(msg);
        Log.e(strBuildTag, msg);
    }

    public final void v(String msg, Object... msgParams) {
        Intrinsics.checkNotNullParameter(msgParams, "msgParams");
        if (!mIsDebugMode || mIsGloballyDisabled) {
            return;
        }
        String strBuildTag = buildTag();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Intrinsics.checkNotNull(msg);
        Object[] objArrCopyOf = Arrays.copyOf(msgParams, msgParams.length);
        String str = String.format(msg, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Log.v(strBuildTag, str);
    }

    public final void d(String msg, Object... msgParams) {
        Intrinsics.checkNotNullParameter(msgParams, "msgParams");
        if (!mIsDebugMode || mIsGloballyDisabled) {
            return;
        }
        String strBuildTag = buildTag();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Intrinsics.checkNotNull(msg);
        Object[] objArrCopyOf = Arrays.copyOf(msgParams, msgParams.length);
        String str = String.format(msg, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Log.d(strBuildTag, str);
    }

    public final void i(String msg, Object... msgParams) {
        Intrinsics.checkNotNullParameter(msgParams, "msgParams");
        if (!mIsDebugMode || mIsGloballyDisabled) {
            return;
        }
        String strBuildTag = buildTag();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Intrinsics.checkNotNull(msg);
        Object[] objArrCopyOf = Arrays.copyOf(msgParams, msgParams.length);
        String str = String.format(msg, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Log.i(strBuildTag, str);
    }

    public final void w(String msg, Object... msgParams) {
        Intrinsics.checkNotNullParameter(msgParams, "msgParams");
        if (!mIsDebugMode || mIsGloballyDisabled) {
            return;
        }
        String strBuildTag = buildTag();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Intrinsics.checkNotNull(msg);
        Object[] objArrCopyOf = Arrays.copyOf(msgParams, msgParams.length);
        String str = String.format(msg, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Log.w(strBuildTag, str);
    }

    public final void e(String msg, Object... msgParams) {
        Intrinsics.checkNotNullParameter(msgParams, "msgParams");
        if (!mIsDebugMode || mIsGloballyDisabled) {
            return;
        }
        String strBuildTag = buildTag();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Intrinsics.checkNotNull(msg);
        Object[] objArrCopyOf = Arrays.copyOf(msgParams, msgParams.length);
        String str = String.format(msg, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Log.e(strBuildTag, str);
    }

    private final String buildTag() {
        try {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[4];
            String className = stackTraceElement.getClassName();
            Intrinsics.checkNotNull(className);
            String strSubstring = className.substring(StringsKt.lastIndexOf$default((CharSequence) className, Edm.DELIMITER, 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String methodName = stackTraceElement.getMethodName();
            int lineNumber = stackTraceElement.getLineNumber();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(mTagFormat, Arrays.copyOf(new Object[]{strSubstring, methodName, Integer.valueOf(lineNumber)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (Exception e) {
            Log.e("SYSTEM", e.getLocalizedMessage(), e);
            return "";
        }
    }
}
