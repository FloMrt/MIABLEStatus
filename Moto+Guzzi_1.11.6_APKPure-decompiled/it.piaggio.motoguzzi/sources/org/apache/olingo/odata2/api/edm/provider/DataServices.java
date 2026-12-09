package org.apache.olingo.odata2.api.edm.provider;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class DataServices {
    private List<AnnotationElement> annotationElements;
    private String customEdmxVersion;
    private String dataServiceVersion;
    private List<Schema> schemas;

    public DataServices setSchemas(List<Schema> list) {
        this.schemas = list;
        return this;
    }

    public DataServices setDataServiceVersion(String str) {
        this.dataServiceVersion = str;
        return this;
    }

    public DataServices setAnnotationElements(List<AnnotationElement> list) {
        this.annotationElements = list;
        return this;
    }

    public DataServices setCustomEdmxVersion(String str) {
        this.customEdmxVersion = str;
        return this;
    }

    public List<AnnotationElement> getAnnotationElements() {
        return this.annotationElements;
    }

    public List<Schema> getSchemas() {
        return this.schemas;
    }

    public String getDataServiceVersion() {
        return this.dataServiceVersion;
    }

    public String getCustomEdmxVersion() {
        return this.customEdmxVersion;
    }
}
