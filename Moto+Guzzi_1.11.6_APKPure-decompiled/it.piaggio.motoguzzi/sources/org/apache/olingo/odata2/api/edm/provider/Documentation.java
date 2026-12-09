package org.apache.olingo.odata2.api.edm.provider;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class Documentation {
    private List<AnnotationAttribute> annotationAttributes;
    private List<AnnotationElement> annotationElements;
    private String longDescription;
    private String summary;

    public String getSummary() {
        return this.summary;
    }

    public String getLongDescription() {
        return this.longDescription;
    }

    public List<AnnotationAttribute> getAnnotationAttributes() {
        return this.annotationAttributes;
    }

    public List<AnnotationElement> getAnnotationElements() {
        return this.annotationElements;
    }

    public Documentation setSummary(String str) {
        this.summary = str;
        return this;
    }

    public Documentation setLongDescription(String str) {
        this.longDescription = str;
        return this;
    }

    public Documentation setAnnotationAttributes(List<AnnotationAttribute> list) {
        this.annotationAttributes = list;
        return this;
    }

    public Documentation setAnnotationElements(List<AnnotationElement> list) {
        this.annotationElements = list;
        return this;
    }
}
