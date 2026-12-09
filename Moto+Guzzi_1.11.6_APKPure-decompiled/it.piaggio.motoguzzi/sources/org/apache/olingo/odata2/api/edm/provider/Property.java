package org.apache.olingo.odata2.api.edm.provider;

import java.util.List;
import org.apache.olingo.odata2.api.edm.EdmFacets;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Property {
    private List<AnnotationAttribute> annotationAttributes;
    private List<AnnotationElement> annotationElements;
    private CustomizableFeedMappings customizableFeedMappings;
    private Documentation documentation;
    private EdmFacets facets;
    private Mapping mapping;
    private String mimeType;
    private String name;

    public String getName() {
        return this.name;
    }

    public EdmFacets getFacets() {
        return this.facets;
    }

    public CustomizableFeedMappings getCustomizableFeedMappings() {
        return this.customizableFeedMappings;
    }

    public String getMimeType() {
        return this.mimeType;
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

    public Property setName(String str) {
        this.name = str;
        return this;
    }

    public Property setFacets(EdmFacets edmFacets) {
        this.facets = edmFacets;
        return this;
    }

    public Property setCustomizableFeedMappings(CustomizableFeedMappings customizableFeedMappings) {
        this.customizableFeedMappings = customizableFeedMappings;
        return this;
    }

    public Property setMimeType(String str) {
        this.mimeType = str;
        return this;
    }

    public Property setMapping(Mapping mapping) {
        this.mapping = mapping;
        return this;
    }

    public Property setDocumentation(Documentation documentation) {
        this.documentation = documentation;
        return this;
    }

    public Property setAnnotationAttributes(List<AnnotationAttribute> list) {
        this.annotationAttributes = list;
        return this;
    }

    public Property setAnnotationElements(List<AnnotationElement> list) {
        this.annotationElements = list;
        return this;
    }
}
