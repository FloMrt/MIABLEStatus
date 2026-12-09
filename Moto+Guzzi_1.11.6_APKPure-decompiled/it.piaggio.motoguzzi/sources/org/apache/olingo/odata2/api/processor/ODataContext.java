package org.apache.olingo.odata2.api.processor;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.olingo.odata2.api.ODataService;
import org.apache.olingo.odata2.api.ODataServiceFactory;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.uri.PathInfo;

/* JADX INFO: loaded from: classes5.dex */
public interface ODataContext {
    public static final String HTTP_SERVLET_REQUEST_OBJECT = "~httpRequestObject";

    public interface RuntimeMeasurement {
        String getClassName();

        long getMemoryStarted();

        long getMemoryStopped();

        String getMethodName();

        long getTimeStarted();

        long getTimeStopped();

        void setClassName(String str);

        void setMemoryStarted(long j);

        void setMemoryStopped(long j);

        void setMethodName(String str);

        void setTimeStarted(long j);

        void setTimeStopped(long j);
    }

    List<Locale> getAcceptableLanguages();

    ODataContext getBatchParentContext();

    String getHttpMethod();

    Object getParameter(String str);

    PathInfo getPathInfo() throws ODataException;

    String getRequestHeader(String str);

    Map<String, List<String>> getRequestHeaders();

    List<RuntimeMeasurement> getRuntimeMeasurements();

    ODataService getService() throws ODataException;

    ODataServiceFactory getServiceFactory();

    boolean isInBatchMode();

    boolean isInDebugMode();

    void removeParameter(String str);

    void setDebugMode(boolean z);

    void setParameter(String str, Object obj);

    int startRuntimeMeasurement(String str, String str2);

    void stopRuntimeMeasurement(int i);
}
