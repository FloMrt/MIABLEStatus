package com.piaggio.bike.data.backupdata.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RestoreDataException.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/piaggio/bike/data/backupdata/exception/RestoreDataException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "messageId", "", "<init>", "(I)V", "getMessageId", "()I", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RestoreDataException extends Exception {
    private final int messageId;

    public RestoreDataException() {
        this(0, 1, null);
    }

    public RestoreDataException(int i) {
        this.messageId = i;
    }

    public /* synthetic */ RestoreDataException(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    public final int getMessageId() {
        return this.messageId;
    }
}
