package com.gigya.android.sdk.reporting;

import com.gigya.android.sdk.Gigya;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.logging.LogFactory;

/* JADX INFO: loaded from: classes3.dex */
public class ReportingManager implements IReportingManager {
    private static final String PRIORITY_ERROR = "ERROR";
    private static final String PRIORITY_INFO = "INFO";
    private final IReportingService service;

    public static IReportingManager get() {
        try {
            return (IReportingManager) Gigya.getContainer().get(IReportingManager.class);
        } catch (Exception e) {
            e.printStackTrace();
            return new ReportingManager(null);
        }
    }

    public ReportingManager(IReportingService iReportingService) {
        this.service = iReportingService;
    }

    private boolean serviceAvailable() {
        IReportingService iReportingService = this.service;
        if (iReportingService == null) {
            return false;
        }
        return iReportingService.isActive();
    }

    @Override // com.gigya.android.sdk.reporting.IReportingManager
    public void error(String str, String str2, String str3) {
        if (serviceAvailable()) {
            HashMap map = new HashMap();
            map.put("source", str2);
            map.put(LogFactory.PRIORITY_KEY, PRIORITY_ERROR);
            this.service.sendErrorReport(str3, str, map);
        }
    }

    @Override // com.gigya.android.sdk.reporting.IReportingManager
    public void info(String str, String str2, Map<String, Object> map) {
        if (serviceAvailable()) {
            HashMap map2 = new HashMap();
            map2.put("source", str2);
            map2.put(LogFactory.PRIORITY_KEY, PRIORITY_INFO);
            this.service.sendErrorReport("info reporting", str, map2);
        }
    }
}
