package com.dquid.dquidpmp2.core;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class SharedUtils {
    private Context mContext;

    public static SharedUtils getInstance() {
        return SharedUtilsHelper.INSTANCE;
    }

    public Context getContext() {
        return this.mContext;
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public String getStringFromResource(int i) {
        Context context = this.mContext;
        if (context == null) {
            return null;
        }
        return context.getString(i);
    }

    private static class SharedUtilsHelper {
        private static final SharedUtils INSTANCE = new SharedUtils();

        private SharedUtilsHelper() {
        }
    }
}
