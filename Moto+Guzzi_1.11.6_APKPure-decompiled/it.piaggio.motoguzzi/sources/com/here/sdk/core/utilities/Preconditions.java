package com.here.sdk.core.utilities;

/* JADX INFO: loaded from: classes4.dex */
public final class Preconditions {
    public static <T> T checkNotNull(T t) {
        t.getClass();
        return t;
    }

    public static <T> T checkArgumentNotNull(T t, String str) {
        if (t != null) {
            return t;
        }
        if (str == null) {
            str = "NonNull argument is null.";
        }
        throw new IllegalArgumentException(str);
    }

    private Preconditions() {
    }
}
