package com.dquid.sdk.utils;

/* JADX INFO: loaded from: classes.dex */
class FormattingTuple {
    public static FormattingTuple NULL = new FormattingTuple(null);
    private Object[] argArray;
    private String message;
    private Throwable throwable;

    FormattingTuple(String str) {
        this(str, null, null);
    }

    FormattingTuple(String str, Object[] objArr, Throwable th) {
        this.message = str;
        this.throwable = th;
        if (th == null) {
            this.argArray = objArr;
        } else {
            this.argArray = trimmedCopy(objArr);
        }
    }

    static Object[] trimmedCopy(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            throw new IllegalStateException("non-sensical empty or null argument array");
        }
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        return objArr2;
    }

    String getMessage() {
        return this.message;
    }

    Object[] getArgArray() {
        return this.argArray;
    }

    Throwable getThrowable() {
        return this.throwable;
    }
}
