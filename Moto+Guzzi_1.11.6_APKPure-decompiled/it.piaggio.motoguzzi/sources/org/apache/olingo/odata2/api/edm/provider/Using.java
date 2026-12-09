package org.apache.olingo.odata2.api.edm.provider;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class Using {
    private String alias;
    private List<AnnotationAttribute> annotationAttributes;
    private List<AnnotationElement> annotationElements;
    private Documentation documentation;
    private String namespace;

    public Using setNamespace(String str) {
        this.namespace = str;
        return this;
    }

    public Using setAlias(String str) {
        this.alias = str;
        return this;
    }

    public Using setDocumentation(Documentation documentation) {
        this.documentation = documentation;
        return this;
    }

    public Using setAnnotationAttributes(List<AnnotationAttribute> list) {
        this.annotationAttributes = list;
        return this;
    }

    public Using setAnnotationElements(List<AnnotationElement> list) {
        this.annotationElements = list;
        return this;
    }

    public String getNamespace() {
        return this.namespace;
    }

    public String getAlias() {
        return this.alias;
    }

    public Documentation getDocumentation() {
        return this.documentation;
    }

    public Collection<AnnotationAttribute> getAnnotationAttributes() {
        return this.annotationAttributes;
    }

    public Collection<AnnotationElement> getAnnotationElements() {
        return this.annotationElements;
    }
}
