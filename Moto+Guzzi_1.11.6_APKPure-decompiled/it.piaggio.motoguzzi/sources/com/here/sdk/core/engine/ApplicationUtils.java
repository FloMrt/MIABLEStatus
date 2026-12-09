package com.here.sdk.core.engine;

import com.here.NativeBase;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class ApplicationUtils extends NativeBase {
    /* JADX INFO: Access modifiers changed from: private */
    public static native void disposeNativeHandle(long j);

    public static native ApplicationInformation getApplicationInformation();

    public static native void setApplicationInformation(ApplicationInformation applicationInformation);

    public static final class ApplicationInformation {
        public String applicationVersion;

        public ApplicationInformation(String str) {
            this.applicationVersion = str;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof ApplicationInformation) {
                return Objects.equals(this.applicationVersion, ((ApplicationInformation) obj).applicationVersion);
            }
            return false;
        }

        public int hashCode() {
            String str = this.applicationVersion;
            return 217 + (str != null ? str.hashCode() : 0);
        }
    }

    protected ApplicationUtils(long j, Object obj) {
        super(j, new NativeBase.Disposer() { // from class: com.here.sdk.core.engine.ApplicationUtils.1
            @Override // com.here.NativeBase.Disposer
            public void disposeNative(long j2) {
                ApplicationUtils.disposeNativeHandle(j2);
            }
        });
    }
}
