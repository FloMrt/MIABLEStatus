package org.apache.olingo.odata2.core.ep.consumer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmFacets;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmProperty;
import org.apache.olingo.odata2.api.edm.EdmSimpleType;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeException;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.ep.EntityProviderReadProperties;
import org.apache.olingo.odata2.core.ep.aggregator.EntityComplexPropertyInfo;
import org.apache.olingo.odata2.core.ep.aggregator.EntityInfoAggregator;
import org.apache.olingo.odata2.core.ep.aggregator.EntityPropertyInfo;
import org.apache.olingo.odata2.core.ep.aggregator.EntityTypeMapping;
import org.apache.olingo.odata2.core.ep.util.FormatXml;

/* JADX INFO: loaded from: classes5.dex */
public class XmlPropertyConsumer {
    protected static final String FALSE = "false";
    protected static final String TRUE = "true";

    public Map<String, Object> readProperty(XMLStreamReader xMLStreamReader, EdmProperty edmProperty, EntityProviderReadProperties entityProviderReadProperties) throws EntityProviderException {
        return readProperty(xMLStreamReader, EntityInfoAggregator.create(edmProperty), entityProviderReadProperties);
    }

    public Map<String, Object> readProperty(XMLStreamReader xMLStreamReader, EntityPropertyInfo entityPropertyInfo, EntityProviderReadProperties entityProviderReadProperties) throws EntityProviderException {
        Map<String, Object> typeMappings;
        if (entityProviderReadProperties == null) {
            typeMappings = Collections.EMPTY_MAP;
        } else {
            typeMappings = entityProviderReadProperties.getTypeMappings();
        }
        EntityTypeMapping entityTypeMappingCreate = EntityTypeMapping.create(typeMappings);
        boolean z = entityProviderReadProperties != null && entityProviderReadProperties.getMergeSemantic();
        try {
            xMLStreamReader.next();
            Object startedElement = readStartedElement(xMLStreamReader, entityPropertyInfo.getName(), entityPropertyInfo, entityTypeMappingCreate, entityProviderReadProperties);
            if (entityPropertyInfo.isComplex() && z) {
                mergeWithDefaultValues(startedElement, entityPropertyInfo);
            }
            HashMap map = new HashMap();
            map.put(entityPropertyInfo.getName(), startedElement);
            return map;
        } catch (XMLStreamException e) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), (Throwable) e);
        } catch (EdmException e2) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e2.getClass().getSimpleName()), e2);
        }
    }

    private void mergeWithDefaultValues(Object obj, EntityPropertyInfo entityPropertyInfo) throws EntityProviderException {
        if (!(obj instanceof Map)) {
            throw new EntityProviderException(EntityProviderException.COMMON);
        }
        if (!entityPropertyInfo.isComplex()) {
            throw new EntityProviderException(EntityProviderException.COMMON);
        }
        mergeComplexWithDefaultValues((Map) obj, (EntityComplexPropertyInfo) entityPropertyInfo);
    }

    private void mergeComplexWithDefaultValues(Map<String, Object> map, EntityComplexPropertyInfo entityComplexPropertyInfo) {
        for (EntityPropertyInfo entityPropertyInfo : entityComplexPropertyInfo.getPropertyInfos()) {
            if (map.get(entityPropertyInfo.getName()) == null) {
                if (entityPropertyInfo.isComplex()) {
                    HashMap map2 = new HashMap();
                    mergeComplexWithDefaultValues(map2, entityComplexPropertyInfo);
                    map.put(entityPropertyInfo.getName(), map2);
                } else {
                    EdmFacets facets = entityPropertyInfo.getFacets();
                    if (facets != null) {
                        map.put(entityPropertyInfo.getName(), facets.getDefaultValue());
                    }
                }
            }
        }
    }

    public List<?> readCollection(XMLStreamReader xMLStreamReader, EntityPropertyInfo entityPropertyInfo, EntityProviderReadProperties entityProviderReadProperties) throws EntityProviderException {
        Map mapSingletonMap;
        String name = entityPropertyInfo.getName();
        if (entityProviderReadProperties == null || !entityProviderReadProperties.getTypeMappings().containsKey(name)) {
            mapSingletonMap = Collections.EMPTY_MAP;
        } else {
            mapSingletonMap = Collections.singletonMap(FormatXml.D_ELEMENT, entityProviderReadProperties.getTypeMappings().get(name));
        }
        EntityTypeMapping entityTypeMappingCreate = EntityTypeMapping.create(mapSingletonMap);
        ArrayList arrayList = new ArrayList();
        try {
            xMLStreamReader.nextTag();
            xMLStreamReader.require(1, Edm.NAMESPACE_D_2007_08, name);
            xMLStreamReader.nextTag();
            while (xMLStreamReader.isStartElement()) {
                XmlPropertyConsumer xmlPropertyConsumer = this;
                XMLStreamReader xMLStreamReader2 = xMLStreamReader;
                EntityPropertyInfo entityPropertyInfo2 = entityPropertyInfo;
                EntityProviderReadProperties entityProviderReadProperties2 = entityProviderReadProperties;
                arrayList.add(xmlPropertyConsumer.readStartedElement(xMLStreamReader2, FormatXml.D_ELEMENT, entityPropertyInfo2, entityTypeMappingCreate, entityProviderReadProperties2));
                xMLStreamReader2.nextTag();
                this = xmlPropertyConsumer;
                xMLStreamReader = xMLStreamReader2;
                entityPropertyInfo = entityPropertyInfo2;
                entityProviderReadProperties = entityProviderReadProperties2;
            }
            XMLStreamReader xMLStreamReader3 = xMLStreamReader;
            xMLStreamReader3.require(2, Edm.NAMESPACE_D_2007_08, name);
            xMLStreamReader3.next();
            xMLStreamReader3.require(8, (String) null, (String) null);
            return arrayList;
        } catch (XMLStreamException e) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), (Throwable) e);
        } catch (EdmException e2) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e2.getClass().getSimpleName()), e2);
        }
    }

    protected Object readStartedElement(XMLStreamReader xMLStreamReader, String str, EntityPropertyInfo entityPropertyInfo, EntityTypeMapping entityTypeMapping, EntityProviderReadProperties entityProviderReadProperties) throws EdmException, EntityProviderException {
        XMLStreamReader xMLStreamReader2;
        Object objConvert;
        try {
            xMLStreamReader.require(1, Edm.NAMESPACE_D_2007_08, str);
            String attributeValue = xMLStreamReader.getAttributeValue(Edm.NAMESPACE_M_2007_08, "null");
            if (attributeValue != null && !"true".equals(attributeValue) && !"false".equals(attributeValue)) {
                throw new EntityProviderException(EntityProviderException.COMMON);
            }
            if ("true".equals(attributeValue)) {
                if ((entityProviderReadProperties == null || entityProviderReadProperties.isValidatingFacets()) && entityPropertyInfo.isMandatory()) {
                    throw new EntityProviderException(EntityProviderException.INVALID_PROPERTY_VALUE.addContent(str));
                }
                xMLStreamReader.nextTag();
                objConvert = null;
                xMLStreamReader2 = xMLStreamReader;
            } else if (entityPropertyInfo.isComplex()) {
                String attributeValue2 = xMLStreamReader.getAttributeValue(Edm.NAMESPACE_M_2007_08, "type");
                if (attributeValue2 != null) {
                    String str2 = entityPropertyInfo.getType().getNamespace() + Edm.DELIMITER + entityPropertyInfo.getType().getName();
                    if (!str2.equals(attributeValue2)) {
                        throw new EntityProviderException(EntityProviderException.INVALID_COMPLEX_TYPE.addContent(str2).addContent(attributeValue2));
                    }
                }
                xMLStreamReader.nextTag();
                HashMap map = new HashMap();
                while (xMLStreamReader.hasNext() && !xMLStreamReader.isEndElement()) {
                    String localName = xMLStreamReader.getLocalName();
                    EntityPropertyInfo propertyInfo = ((EntityComplexPropertyInfo) entityPropertyInfo).getPropertyInfo(localName);
                    if (propertyInfo == null) {
                        throw new EntityProviderException(EntityProviderException.INVALID_PROPERTY.addContent(localName));
                    }
                    XmlPropertyConsumer xmlPropertyConsumer = this;
                    XMLStreamReader xMLStreamReader3 = xMLStreamReader;
                    EntityProviderReadProperties entityProviderReadProperties2 = entityProviderReadProperties;
                    map.put(localName, xmlPropertyConsumer.readStartedElement(xMLStreamReader3, localName, propertyInfo, entityTypeMapping.getEntityTypeMapping(str), entityProviderReadProperties2));
                    xMLStreamReader3.nextTag();
                    this = xmlPropertyConsumer;
                    xMLStreamReader = xMLStreamReader3;
                    entityProviderReadProperties = entityProviderReadProperties2;
                }
                xMLStreamReader2 = xMLStreamReader;
                objConvert = map;
            } else {
                xMLStreamReader2 = xMLStreamReader;
                objConvert = convert(entityPropertyInfo, xMLStreamReader2.getElementText(), entityTypeMapping.getMappingClass(str), entityProviderReadProperties);
            }
            xMLStreamReader2.require(2, Edm.NAMESPACE_D_2007_08, str);
            return objConvert;
        } catch (XMLStreamException e) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), (Throwable) e);
        }
    }

    private Object convert(EntityPropertyInfo entityPropertyInfo, String str, Class<?> cls, EntityProviderReadProperties entityProviderReadProperties) throws EdmSimpleTypeException {
        EdmSimpleType edmSimpleType = (EdmSimpleType) entityPropertyInfo.getType();
        EdmLiteralKind edmLiteralKind = EdmLiteralKind.DEFAULT;
        EdmFacets facets = (entityProviderReadProperties == null || entityProviderReadProperties.isValidatingFacets()) ? entityPropertyInfo.getFacets() : null;
        if (cls == null) {
            cls = edmSimpleType.getDefaultType();
        }
        return edmSimpleType.valueOfString(str, edmLiteralKind, facets, cls);
    }
}
