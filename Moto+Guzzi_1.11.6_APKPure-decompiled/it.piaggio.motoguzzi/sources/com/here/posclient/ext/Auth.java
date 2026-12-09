package com.here.posclient.ext;

import com.here.posclient.auth.AuthData;
import com.here.posclient.auth.AuthListener;

/* JADX INFO: loaded from: classes4.dex */
public class Auth {
    public static native int setAuthData(AuthData authData);

    public static native int subscribe(AuthListener authListener);

    public static native int unsubscribe();

    private Auth() {
    }
}
