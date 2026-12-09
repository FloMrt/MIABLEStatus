package com.gigya.android.sdk.reporting;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface IReportingService {
    boolean isActive();

    void sendErrorReport(String str, String str2, Map<String, Object> map);

    void setErrorReporting(boolean z);
}
