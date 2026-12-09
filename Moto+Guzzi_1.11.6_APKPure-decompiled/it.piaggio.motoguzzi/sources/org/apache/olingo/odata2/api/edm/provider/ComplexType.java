package org.apache.olingo.odata2.api.edm.provider;

import java.util.List;
import org.apache.olingo.odata2.api.edm.FullQualifiedName;

/* JADX INFO: loaded from: classes5.dex */
public class ComplexType {
    private List<AnnotationAttribute> annotationAttributes;
    private List<AnnotationElement> annotationElements;
    private FullQualifiedName baseType;
    private Documentation documentation;
    private boolean isAbstract;
    private Mapping mapping;
    private String name;
    private List<Property> properties;

    public String getName() {
        return this.name;
    }

    public FullQualifiedName getBaseType() {
        return this.baseType;
    }

    public boolean isAbstract() {
        return this.isAbstract;
    }

    public List<Property> getProperties() {
        return this.properties;
    }

    public Mapping getMapping() {
        return this.mapping;
    }

    public Documentation getDocumentation() {
        return this.documentation;
    }

    public List<AnnotationAttribute> getAnnotationAttributes() {
        return this.annotationAttributes;
    }

    public List<AnnotationElement> getAnnotationElements() {
        return this.annotationElements;
    }

    public ComplexType setName(String str) {
        this.name = str;
        return this;
    }

    public ComplexType setBaseType(FullQualifiedName fullQualifiedName) {
        this.baseType = fullQualifiedName;
        return this;
    }

    public ComplexType setAbstract(boolean z) {
        this.isAbstract = z;
        return this;
    }

    public ComplexType setProperties(List<Property> list) {
        this.properties = list;
        return this;
    }

    public ComplexType setMapping(Mapping mapping) {
        this.mapping = mapping;
        return this;
    }

    public ComplexType setDocumentation(Documentation documentation) {
        this.documentation = documentation;
        return this;
    }

    public ComplexType setAnnotationAttributes(List<AnnotationAttribute> list) {
        this.annotationAttributes = list;
        return this;
    }

    public ComplexType setAnnotationElements(List<AnnotationElement> list) {
        this.annotationElements = list;
        return this;
    }
}
