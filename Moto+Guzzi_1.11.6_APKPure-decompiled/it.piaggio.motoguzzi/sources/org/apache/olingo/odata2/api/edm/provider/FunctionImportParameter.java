package org.apache.olingo.odata2.api.edm.provider;

import java.util.List;
import org.apache.olingo.odata2.api.edm.EdmFacets;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeKind;

/* JADX INFO: loaded from: classes5.dex */
public class FunctionImportParameter {
    private List<AnnotationAttribute> annotationAttributes;
    private List<AnnotationElement> annotationElements;
    private Documentation documentation;
    private EdmFacets facets;
    private Mapping mapping;
    private String mode;
    private String name;
    private EdmSimpleTypeKind type;

    public String getName() {
        return this.name;
    }

    public String getMode() {
        return this.mode;
    }

    public EdmSimpleTypeKind getType() {
        return this.type;
    }

    public EdmFacets getFacets() {
        return this.facets;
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

    public FunctionImportParameter setName(String str) {
        this.name = str;
        return this;
    }

    public FunctionImportParameter setMode(String str) {
        this.mode = str;
        return this;
    }

    public FunctionImportParameter setType(EdmSimpleTypeKind edmSimpleTypeKind) {
        this.type = edmSimpleTypeKind;
        return this;
    }

    public FunctionImportParameter setFacets(EdmFacets edmFacets) {
        this.facets = edmFacets;
        return this;
    }

    public FunctionImportParameter setMapping(Mapping mapping) {
        this.mapping = mapping;
        return this;
    }

    public FunctionImportParameter setDocumentation(Documentation documentation) {
        this.documentation = documentation;
        return this;
    }

    public FunctionImportParameter setAnnotationAttributes(List<AnnotationAttribute> list) {
        this.annotationAttributes = list;
        return this;
    }

    public FunctionImportParameter setAnnotationElements(List<AnnotationElement> list) {
        this.annotationElements = list;
        return this;
    }
}
