package org.apache.olingo.odata2.api.edm.provider;

import java.util.List;
import org.apache.olingo.odata2.api.edm.FullQualifiedName;

/* JADX INFO: loaded from: classes5.dex */
public class EntityType extends ComplexType {
    private CustomizableFeedMappings customizableFeedMappings;
    private boolean hasStream;
    private Key key;
    private List<NavigationProperty> navigationProperties;

    @Override // org.apache.olingo.odata2.api.edm.provider.ComplexType
    public /* bridge */ /* synthetic */ ComplexType setAnnotationAttributes(List list) {
        return setAnnotationAttributes((List<AnnotationAttribute>) list);
    }

    @Override // org.apache.olingo.odata2.api.edm.provider.ComplexType
    public /* bridge */ /* synthetic */ ComplexType setAnnotationElements(List list) {
        return setAnnotationElements((List<AnnotationElement>) list);
    }

    @Override // org.apache.olingo.odata2.api.edm.provider.ComplexType
    public /* bridge */ /* synthetic */ ComplexType setProperties(List list) {
        return setProperties((List<Property>) list);
    }

    public boolean isHasStream() {
        return this.hasStream;
    }

    public CustomizableFeedMappings getCustomizableFeedMappings() {
        return this.customizableFeedMappings;
    }

    public Key getKey() {
        return this.key;
    }

    public List<NavigationProperty> getNavigationProperties() {
        return this.navigationProperties;
    }

    public EntityType setHasStream(boolean z) {
        this.hasStream = z;
        return this;
    }

    public EntityType setCustomizableFeedMappings(CustomizableFeedMappings customizableFeedMappings) {
        this.customizableFeedMappings = customizableFeedMappings;
        return this;
    }

    public EntityType setKey(Key key) {
        this.key = key;
        return this;
    }

    public EntityType setNavigationProperties(List<NavigationProperty> list) {
        this.navigationProperties = list;
        return this;
    }

    @Override // org.apache.olingo.odata2.api.edm.provider.ComplexType
    public EntityType setName(String str) {
        super.setName(str);
        return this;
    }

    @Override // org.apache.olingo.odata2.api.edm.provider.ComplexType
    public EntityType setBaseType(FullQualifiedName fullQualifiedName) {
        super.setBaseType(fullQualifiedName);
        return this;
    }

    @Override // org.apache.olingo.odata2.api.edm.provider.ComplexType
    public EntityType setAbstract(boolean z) {
        super.setAbstract(z);
        return this;
    }

    @Override // org.apache.olingo.odata2.api.edm.provider.ComplexType
    public EntityType setProperties(List<Property> list) {
        super.setProperties(list);
        return this;
    }

    @Override // org.apache.olingo.odata2.api.edm.provider.ComplexType
    public EntityType setMapping(Mapping mapping) {
        super.setMapping(mapping);
        return this;
    }

    @Override // org.apache.olingo.odata2.api.edm.provider.ComplexType
    public EntityType setDocumentation(Documentation documentation) {
        super.setDocumentation(documentation);
        return this;
    }

    @Override // org.apache.olingo.odata2.api.edm.provider.ComplexType
    public EntityType setAnnotationAttributes(List<AnnotationAttribute> list) {
        super.setAnnotationAttributes(list);
        return this;
    }

    @Override // org.apache.olingo.odata2.api.edm.provider.ComplexType
    public EntityType setAnnotationElements(List<AnnotationElement> list) {
        super.setAnnotationElements(list);
        return this;
    }
}
