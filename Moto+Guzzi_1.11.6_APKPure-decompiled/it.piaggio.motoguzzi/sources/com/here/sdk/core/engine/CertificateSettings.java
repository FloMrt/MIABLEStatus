package com.here.sdk.core.engine;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class CertificateSettings {
    public String certFileBlob = null;
    public String clientCertFileBlob;
    public String clientKeyFileBlob;

    public CertificateSettings(String str, String str2) {
        this.clientCertFileBlob = str;
        this.clientKeyFileBlob = str2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CertificateSettings)) {
            return false;
        }
        CertificateSettings certificateSettings = (CertificateSettings) obj;
        return Objects.equals(this.clientCertFileBlob, certificateSettings.clientCertFileBlob) && Objects.equals(this.clientKeyFileBlob, certificateSettings.clientKeyFileBlob) && Objects.equals(this.certFileBlob, certificateSettings.certFileBlob);
    }

    public int hashCode() {
        String str = this.clientCertFileBlob;
        int iHashCode = (217 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.clientKeyFileBlob;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.certFileBlob;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }
}
