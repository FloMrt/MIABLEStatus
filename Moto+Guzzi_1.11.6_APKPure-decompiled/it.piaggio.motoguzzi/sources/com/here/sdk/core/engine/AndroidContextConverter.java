package com.here.sdk.core.engine;

import android.content.Context;
import com.here.sdk.engine.InitProvider;

/* JADX INFO: loaded from: classes4.dex */
final class AndroidContextConverter {
    AndroidContextConverter() {
    }

    private static class AndroidContextHolderImpl implements AndroidContextHolder {
        private final Context mContext;

        AndroidContextHolderImpl(Context context) {
            this.mContext = context;
        }

        Context context() {
            return this.mContext;
        }
    }

    static Context convertFromInternal(AndroidContext androidContext) {
        return ((AndroidContextHolderImpl) androidContext.contextHolder).context();
    }

    static AndroidContext convertToInternal(Context context) {
        InitProvider.initialize(context);
        return new AndroidContext(new AndroidContextHolderImpl(context));
    }
}
