package org.apache.olingo.odata2.core.ep.aggregator;

import org.apache.olingo.odata2.api.edm.EdmCustomizableFeedMappings;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmFacets;
import org.apache.olingo.odata2.api.edm.EdmMapping;
import org.apache.olingo.odata2.api.edm.EdmProperty;
import org.apache.olingo.odata2.api.edm.EdmType;

/* JADX INFO: loaded from: classes5.dex */
public class EntityPropertyInfo {
    private final EdmCustomizableFeedMappings customMapping;
    private final EdmFacets facets;
    private final EdmMapping mapping;
    private final String mimeType;
    private final String name;
    private final EdmType type;

    public boolean isComplex() {
        return false;
    }

    EntityPropertyInfo(String str, EdmType edmType, EdmFacets edmFacets, EdmCustomizableFeedMappings edmCustomizableFeedMappings, String str2, EdmMapping edmMapping) {
        this.name = str;
        this.type = edmType;
        this.facets = edmFacets;
        this.customMapping = edmCustomizableFeedMappings;
        this.mimeType = str2;
        this.mapping = edmMapping;
    }

    static EntityPropertyInfo create(EdmProperty edmProperty) throws EdmException {
        return new EntityPropertyInfo(edmProperty.getName(), edmProperty.getType(), edmProperty.getFacets(), edmProperty.getCustomizableFeedMappings(), edmProperty.getMimeType(), edmProperty.getMapping());
    }

    public boolean isMandatory() {
        EdmFacets edmFacets = this.facets;
        return (edmFacets == null || edmFacets.isNullable() == null || this.facets.isNullable().booleanValue()) ? false : true;
    }

    public String getName() {
        return this.name;
    }

    public EdmType getType() {
        return this.type;
    }

    public EdmFacets getFacets() {
        return this.facets;
    }

    public EdmCustomizableFeedMappings getCustomMapping() {
        return this.customMapping;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public EdmMapping getMapping() {
        return this.mapping;
    }

    public String toString() {
        return this.name;
    }
}
