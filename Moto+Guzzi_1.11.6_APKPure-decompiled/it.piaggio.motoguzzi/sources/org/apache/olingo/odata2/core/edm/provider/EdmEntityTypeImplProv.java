package org.apache.olingo.odata2.core.edm.provider;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.edm.EdmCustomizableFeedMappings;
import org.apache.olingo.odata2.api.edm.EdmEntityType;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmProperty;
import org.apache.olingo.odata2.api.edm.EdmTypeKind;
import org.apache.olingo.odata2.api.edm.EdmTyped;
import org.apache.olingo.odata2.api.edm.provider.EntityType;
import org.apache.olingo.odata2.api.edm.provider.NavigationProperty;
import org.apache.olingo.odata2.api.edm.provider.PropertyRef;

/* JADX INFO: loaded from: classes5.dex */
public class EdmEntityTypeImplProv extends EdmStructuralTypeImplProv implements EdmEntityType {
    private List<EdmProperty> edmKeyProperties;
    private List<String> edmKeyPropertyNames;
    private List<String> edmNavigationPropertyNames;
    private EntityType entityType;
    private Map<String, EdmProperty> keyProperties;
    private Map<String, NavigationProperty> navigationProperties;

    public EdmEntityTypeImplProv(EdmImplProv edmImplProv, EntityType entityType, String str) throws EdmException {
        super(edmImplProv, entityType, EdmTypeKind.ENTITY, str);
        this.entityType = entityType;
        buildNavigationPropertiesInternal();
    }

    private void buildNavigationPropertiesInternal() throws EdmException {
        this.navigationProperties = new HashMap();
        if (this.entityType.getNavigationProperties() != null) {
            for (NavigationProperty navigationProperty : this.entityType.getNavigationProperties()) {
                this.navigationProperties.put(navigationProperty.getName(), navigationProperty);
            }
        }
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmEntityType
    public List<String> getKeyPropertyNames() throws EdmException {
        if (this.edmKeyPropertyNames == null) {
            if (this.edmBaseType != null) {
                return ((EdmEntityType) this.edmBaseType).getKeyPropertyNames();
            }
            this.edmKeyPropertyNames = new ArrayList();
            if (this.entityType.getKey() != null) {
                Iterator<PropertyRef> it2 = this.entityType.getKey().getKeys().iterator();
                while (it2.hasNext()) {
                    this.edmKeyPropertyNames.add(it2.next().getName());
                }
            } else {
                throw new EdmException(EdmException.COMMON);
            }
        }
        return this.edmKeyPropertyNames;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmEntityType
    public List<EdmProperty> getKeyProperties() throws EdmException {
        if (this.edmKeyProperties == null) {
            if (this.edmBaseType != null) {
                return ((EdmEntityType) this.edmBaseType).getKeyProperties();
            }
            if (this.keyProperties == null) {
                this.keyProperties = new HashMap();
                this.edmKeyProperties = new ArrayList();
                for (String str : getKeyPropertyNames()) {
                    EdmTyped property = getProperty(str);
                    if (property != null && (property instanceof EdmProperty)) {
                        EdmProperty edmProperty = (EdmProperty) property;
                        this.keyProperties.put(str, edmProperty);
                        this.edmKeyProperties.add(edmProperty);
                    } else {
                        throw new EdmException(EdmException.COMMON);
                    }
                }
            }
        }
        return this.edmKeyProperties;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmEntityType
    public boolean hasStream() throws EdmException {
        return this.entityType.isHasStream();
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmEntityType
    public EdmCustomizableFeedMappings getCustomizableFeedMappings() throws EdmException {
        return this.entityType.getCustomizableFeedMappings();
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmEntityType
    public List<String> getNavigationPropertyNames() throws EdmException {
        if (this.edmNavigationPropertyNames == null) {
            this.edmNavigationPropertyNames = new ArrayList();
            if (this.edmBaseType != null) {
                this.edmNavigationPropertyNames.addAll(((EdmEntityType) this.edmBaseType).getNavigationPropertyNames());
            }
            if (this.entityType.getNavigationProperties() != null) {
                Iterator<NavigationProperty> it2 = this.entityType.getNavigationProperties().iterator();
                while (it2.hasNext()) {
                    this.edmNavigationPropertyNames.add(it2.next().getName());
                }
            }
        }
        return this.edmNavigationPropertyNames;
    }

    @Override // org.apache.olingo.odata2.core.edm.provider.EdmStructuralTypeImplProv, org.apache.olingo.odata2.api.edm.EdmStructuralType
    public EdmEntityType getBaseType() throws EdmException {
        return (EdmEntityType) this.edmBaseType;
    }

    @Override // org.apache.olingo.odata2.core.edm.provider.EdmStructuralTypeImplProv
    protected EdmTyped getPropertyInternal(String str) throws EdmException {
        EdmTyped propertyInternal = super.getPropertyInternal(str);
        if (propertyInternal == null) {
            if (this.navigationProperties.containsKey(str)) {
                EdmTyped edmTypedCreateNavigationProperty = createNavigationProperty(this.navigationProperties.get(str));
                this.edmProperties.put(str, edmTypedCreateNavigationProperty);
                return edmTypedCreateNavigationProperty;
            }
            if (this.edmBaseType != null && (propertyInternal = this.edmBaseType.getProperty(str)) != null) {
                this.edmProperties.put(str, propertyInternal);
            }
        }
        return propertyInternal;
    }

    protected EdmTyped createNavigationProperty(NavigationProperty navigationProperty) throws EdmException {
        return new EdmNavigationPropertyImplProv(this.edm, navigationProperty);
    }
}
