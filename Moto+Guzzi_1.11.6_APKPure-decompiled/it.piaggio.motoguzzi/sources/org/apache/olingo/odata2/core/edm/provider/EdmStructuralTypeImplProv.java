package org.apache.olingo.odata2.core.edm.provider;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmAnnotatable;
import org.apache.olingo.odata2.api.edm.EdmAnnotations;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmMapping;
import org.apache.olingo.odata2.api.edm.EdmStructuralType;
import org.apache.olingo.odata2.api.edm.EdmTypeKind;
import org.apache.olingo.odata2.api.edm.EdmTyped;
import org.apache.olingo.odata2.api.edm.FullQualifiedName;
import org.apache.olingo.odata2.api.edm.provider.ComplexProperty;
import org.apache.olingo.odata2.api.edm.provider.ComplexType;
import org.apache.olingo.odata2.api.edm.provider.Property;
import org.apache.olingo.odata2.api.edm.provider.SimpleProperty;

/* JADX INFO: loaded from: classes5.dex */
public abstract class EdmStructuralTypeImplProv extends EdmNamedImplProv implements EdmStructuralType, EdmAnnotatable {
    private EdmAnnotations annotations;
    protected EdmStructuralType edmBaseType;
    protected Map<String, EdmTyped> edmProperties;
    private List<String> edmPropertyNames;
    private EdmTypeKind edmTypeKind;
    protected String namespace;
    private Map<String, Property> properties;
    protected ComplexType structuralType;

    public EdmStructuralTypeImplProv(EdmImplProv edmImplProv, ComplexType complexType, EdmTypeKind edmTypeKind, String str) throws EdmException {
        super(edmImplProv, complexType.getName());
        this.structuralType = complexType;
        this.namespace = str;
        this.edmTypeKind = edmTypeKind;
        resolveBaseType();
        buildPropertiesInternal();
        this.edmProperties = new HashMap();
    }

    private void resolveBaseType() throws EdmException {
        FullQualifiedName baseType = this.structuralType.getBaseType();
        if (baseType != null) {
            if (EdmTypeKind.COMPLEX.equals(this.edmTypeKind)) {
                this.edmBaseType = this.edm.getComplexType(baseType.getNamespace(), baseType.getName());
            } else if (EdmTypeKind.ENTITY.equals(this.edmTypeKind)) {
                this.edmBaseType = this.edm.getEntityType(baseType.getNamespace(), baseType.getName());
            }
            if (this.edmBaseType == null) {
                throw new EdmException(EdmException.COMMON);
            }
        }
    }

    private void buildPropertiesInternal() throws EdmException {
        this.properties = new HashMap();
        if (this.structuralType.getProperties() != null) {
            for (Property property : this.structuralType.getProperties()) {
                this.properties.put(property.getName(), property);
            }
        }
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmType
    public String getNamespace() throws EdmException {
        return this.namespace;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmStructuralType
    public EdmTyped getProperty(String str) throws EdmException {
        EdmStructuralType edmStructuralType;
        EdmTyped propertyInternal = this.edmProperties.get(str);
        return (propertyInternal == null && (propertyInternal = getPropertyInternal(str)) == null && (edmStructuralType = this.edmBaseType) != null) ? edmStructuralType.getProperty(str) : propertyInternal;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmStructuralType
    public List<String> getPropertyNames() throws EdmException {
        if (this.edmPropertyNames == null) {
            ArrayList arrayList = new ArrayList();
            EdmStructuralType edmStructuralType = this.edmBaseType;
            if (edmStructuralType != null) {
                arrayList.addAll(edmStructuralType.getPropertyNames());
            }
            if (this.structuralType.getProperties() != null) {
                Iterator<Property> it2 = this.structuralType.getProperties().iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next().getName());
                }
            }
            this.edmPropertyNames = arrayList;
        }
        return this.edmPropertyNames;
    }

    public EdmStructuralType getBaseType() throws EdmException {
        return this.edmBaseType;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmType
    public EdmTypeKind getKind() {
        return this.edmTypeKind;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmMappable
    public EdmMapping getMapping() throws EdmException {
        return this.structuralType.getMapping();
    }

    protected EdmTyped getPropertyInternal(String str) throws EdmException {
        if (this.properties.containsKey(str)) {
            EdmTyped edmTypedCreateProperty = createProperty(this.properties.get(str));
            this.edmProperties.put(str, edmTypedCreateProperty);
            return edmTypedCreateProperty;
        }
        EdmStructuralType edmStructuralType = this.edmBaseType;
        if (edmStructuralType == null) {
            return null;
        }
        EdmTyped property = edmStructuralType.getProperty(str);
        if (property != null) {
            this.edmProperties.put(str, property);
        }
        return property;
    }

    protected EdmTyped createProperty(Property property) throws EdmException {
        if (property instanceof SimpleProperty) {
            return new EdmSimplePropertyImplProv(this.edm, (SimpleProperty) property);
        }
        if (property instanceof ComplexProperty) {
            return new EdmComplexPropertyImplProv(this.edm, (ComplexProperty) property);
        }
        throw new EdmException(EdmException.COMMON);
    }

    public String toString() {
        try {
            return this.namespace + Edm.DELIMITER + getName();
        } catch (EdmException unused) {
            return null;
        }
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotatable
    public EdmAnnotations getAnnotations() throws EdmException {
        if (this.annotations == null) {
            this.annotations = new EdmAnnotationsImplProv(this.structuralType.getAnnotationAttributes(), this.structuralType.getAnnotationElements());
        }
        return this.annotations;
    }
}
