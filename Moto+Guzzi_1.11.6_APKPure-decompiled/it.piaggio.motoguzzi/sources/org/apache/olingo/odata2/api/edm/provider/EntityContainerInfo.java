package org.apache.olingo.odata2.api.edm.provider;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class EntityContainerInfo {
    private List<AnnotationAttribute> annotationAttributes;
    private List<AnnotationElement> annotationElements;
    private String extendz;
    private boolean isDefaultEntityContainer;
    private String name;

    public String getName() {
        return this.name;
    }

    public String getExtendz() {
        return this.extendz;
    }

    public boolean isDefaultEntityContainer() {
        return this.isDefaultEntityContainer;
    }

    public EntityContainerInfo setName(String str) {
        this.name = str;
        return this;
    }

    public EntityContainerInfo setExtendz(String str) {
        this.extendz = str;
        return this;
    }

    public EntityContainerInfo setDefaultEntityContainer(boolean z) {
        this.isDefaultEntityContainer = z;
        return this;
    }

    public List<AnnotationAttribute> getAnnotationAttributes() {
        return this.annotationAttributes;
    }

    public EntityContainerInfo setAnnotationAttributes(List<AnnotationAttribute> list) {
        this.annotationAttributes = list;
        return this;
    }

    public List<AnnotationElement> getAnnotationElements() {
        return this.annotationElements;
    }

    public EntityContainerInfo setAnnotationElements(List<AnnotationElement> list) {
        this.annotationElements = list;
        return this;
    }
}
