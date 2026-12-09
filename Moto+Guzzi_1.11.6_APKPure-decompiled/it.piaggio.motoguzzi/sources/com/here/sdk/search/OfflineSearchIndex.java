package com.here.sdk.search;

import com.here.NativeBase;

/* JADX INFO: loaded from: classes4.dex */
public final class OfflineSearchIndex extends NativeBase {

    public static final class Options {
        public boolean enabled = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public enum Operation {
        CREATING(0),
        REMOVING(1);

        public final int value;

        Operation(int i) {
            this.value = i;
        }
    }

    public enum Error {
        INVALID_PERSISTENT_PATH(0),
        MAP_ERROR(1),
        DATABASE_ERROR(2),
        OPERATION_CANCELLED(3),
        INTERNAL_ERROR(4);

        public final int value;

        Error(int i) {
            this.value = i;
        }
    }

    protected OfflineSearchIndex(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.search.OfflineSearchIndex.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                OfflineSearchIndex.disposeNativeHandle(j2);
            }
        });
    }
}
