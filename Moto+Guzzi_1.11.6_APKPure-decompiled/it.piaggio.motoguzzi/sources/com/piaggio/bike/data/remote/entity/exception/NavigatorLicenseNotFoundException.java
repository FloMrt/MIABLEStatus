package com.piaggio.bike.data.remote.entity.exception;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NavigatorLicenseNotFoundException.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/data/remote/entity/exception/NavigatorLicenseNotFoundException;", "Ljava/io/IOException;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigatorLicenseNotFoundException extends IOException {
    /* JADX WARN: Multi-variable type inference failed */
    public NavigatorLicenseNotFoundException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public NavigatorLicenseNotFoundException(String str) {
        super(str);
    }

    public /* synthetic */ NavigatorLicenseNotFoundException(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
