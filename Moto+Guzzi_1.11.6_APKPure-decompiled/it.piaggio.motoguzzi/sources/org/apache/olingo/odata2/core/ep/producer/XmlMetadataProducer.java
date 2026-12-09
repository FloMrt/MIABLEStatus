package org.apache.olingo.odata2.core.ep.producer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.xml.stream.FactoryConfigurationError;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmFacets;
import org.apache.olingo.odata2.api.edm.provider.AnnotationAttribute;
import org.apache.olingo.odata2.api.edm.provider.AnnotationElement;
import org.apache.olingo.odata2.api.edm.provider.Association;
import org.apache.olingo.odata2.api.edm.provider.AssociationEnd;
import org.apache.olingo.odata2.api.edm.provider.AssociationSet;
import org.apache.olingo.odata2.api.edm.provider.AssociationSetEnd;
import org.apache.olingo.odata2.api.edm.provider.ComplexProperty;
import org.apache.olingo.odata2.api.edm.provider.ComplexType;
import org.apache.olingo.odata2.api.edm.provider.CustomizableFeedMappings;
import org.apache.olingo.odata2.api.edm.provider.DataServices;
import org.apache.olingo.odata2.api.edm.provider.Documentation;
import org.apache.olingo.odata2.api.edm.provider.EntityContainer;
import org.apache.olingo.odata2.api.edm.provider.EntitySet;
import org.apache.olingo.odata2.api.edm.provider.EntityType;
import org.apache.olingo.odata2.api.edm.provider.FunctionImport;
import org.apache.olingo.odata2.api.edm.provider.FunctionImportParameter;
import org.apache.olingo.odata2.api.edm.provider.Key;
import org.apache.olingo.odata2.api.edm.provider.NavigationProperty;
import org.apache.olingo.odata2.api.edm.provider.OnDelete;
import org.apache.olingo.odata2.api.edm.provider.Property;
import org.apache.olingo.odata2.api.edm.provider.PropertyRef;
import org.apache.olingo.odata2.api.edm.provider.ReferentialConstraint;
import org.apache.olingo.odata2.api.edm.provider.ReferentialConstraintRole;
import org.apache.olingo.odata2.api.edm.provider.Schema;
import org.apache.olingo.odata2.api.edm.provider.SimpleProperty;
import org.apache.olingo.odata2.api.edm.provider.Using;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.core.ep.EntityProviderProducerException;
import org.apache.olingo.odata2.core.ep.util.XmlMetadataConstants;
import org.apache.olingo.odata2.core.exception.ODataRuntimeException;

/* JADX INFO: loaded from: classes5.dex */
public class XmlMetadataProducer {
    public static void writeMetadata(DataServices dataServices, XMLStreamWriter xMLStreamWriter, Map<String, String> map) throws EntityProviderException {
        Map<String, String> map2 = map;
        String str = XmlMetadataConstants.EDM_ROLE;
        String str2 = XmlMetadataConstants.EDM_SCHEMA_NAMESPACE;
        String str3 = Edm.NAMESPACE_EDMX_2007_06;
        String str4 = Edm.NAMESPACE_EDM_2008_09;
        ArrayList arrayList = null;
        try {
            if (map2 == null) {
                map2 = new HashMap<>();
            } else {
                String str5 = map2.get(Edm.PREFIX_EDMX);
                if (str5 != null) {
                    map2.remove(Edm.PREFIX_EDMX);
                    str3 = str5;
                }
                String str6 = map2.get(null);
                if (str6 != null) {
                    map2.remove(null);
                    str4 = str6;
                }
            }
            xMLStreamWriter.writeStartDocument();
            xMLStreamWriter.setPrefix(Edm.PREFIX_EDMX, str3);
            xMLStreamWriter.setPrefix(Edm.PREFIX_M, Edm.NAMESPACE_M_2007_08);
            xMLStreamWriter.writeStartElement(str3, XmlMetadataConstants.EDMX_TAG);
            xMLStreamWriter.writeNamespace(Edm.PREFIX_EDMX, str3);
            if (dataServices.getCustomEdmxVersion() == null) {
                xMLStreamWriter.writeAttribute("Version", "1.0");
            } else {
                xMLStreamWriter.writeAttribute("Version", dataServices.getCustomEdmxVersion());
            }
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                xMLStreamWriter.writeNamespace(entry.getKey(), entry.getValue());
            }
            writeAnnotationElements(dataServices.getAnnotationElements(), map2, xMLStreamWriter);
            xMLStreamWriter.writeStartElement(str3, XmlMetadataConstants.EDM_DATA_SERVICES);
            xMLStreamWriter.setDefaultNamespace(str4);
            xMLStreamWriter.writeAttribute(Edm.PREFIX_M, Edm.NAMESPACE_M_2007_08, "DataServiceVersion", dataServices.getDataServiceVersion());
            xMLStreamWriter.writeNamespace(Edm.PREFIX_M, Edm.NAMESPACE_M_2007_08);
            List<Schema> schemas = dataServices.getSchemas();
            if (schemas != null) {
                Iterator<Schema> it2 = schemas.iterator();
                while (it2.hasNext()) {
                    Schema next = it2.next();
                    xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_SCHEMA);
                    if (next.getAlias() != null) {
                        xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_SCHEMA_ALIAS, next.getAlias());
                    }
                    xMLStreamWriter.writeAttribute(str2, next.getNamespace());
                    xMLStreamWriter.writeDefaultNamespace(str4);
                    writeAnnotationAttributes(next.getAnnotationAttributes(), map2, arrayList, xMLStreamWriter);
                    List<Using> usings = next.getUsings();
                    if (usings != null) {
                        for (Using using : usings) {
                            xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_USING);
                            xMLStreamWriter.writeAttribute(str2, using.getNamespace());
                            xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_SCHEMA_ALIAS, using.getAlias());
                            writeAnnotationAttributes(using.getAnnotationAttributes(), map2, arrayList, xMLStreamWriter);
                            writeDocumentation(using.getDocumentation(), map2, xMLStreamWriter);
                            writeAnnotationElements(using.getAnnotationElements(), map2, xMLStreamWriter);
                            xMLStreamWriter.writeEndElement();
                        }
                    }
                    List<EntityType> entityTypes = next.getEntityTypes();
                    if (entityTypes != null) {
                        for (EntityType entityType : entityTypes) {
                            xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_ENTITY_TYPE);
                            String str7 = str2;
                            xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_NAME, entityType.getName());
                            if (entityType.getBaseType() != null) {
                                xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_BASE_TYPE, entityType.getBaseType().toString());
                            }
                            if (entityType.isAbstract()) {
                                xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_TYPE_ABSTRACT, "true");
                            }
                            if (entityType.isHasStream()) {
                                xMLStreamWriter.writeAttribute(Edm.PREFIX_M, Edm.NAMESPACE_M_2007_08, XmlMetadataConstants.M_ENTITY_TYPE_HAS_STREAM, "true");
                            }
                            writeCustomizableFeedMappings(entityType.getCustomizableFeedMappings(), xMLStreamWriter);
                            Iterator<Schema> it3 = it2;
                            writeAnnotationAttributes(entityType.getAnnotationAttributes(), map2, null, xMLStreamWriter);
                            writeDocumentation(entityType.getDocumentation(), map2, xMLStreamWriter);
                            Key key = entityType.getKey();
                            if (key != null) {
                                xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_ENTITY_TYPE_KEY);
                                writeAnnotationAttributes(key.getAnnotationAttributes(), map2, null, xMLStreamWriter);
                                for (Iterator<PropertyRef> it4 = entityType.getKey().getKeys().iterator(); it4.hasNext(); it4 = it4) {
                                    PropertyRef next2 = it4.next();
                                    xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_PROPERTY_REF);
                                    writeAnnotationAttributes(next2.getAnnotationAttributes(), map2, null, xMLStreamWriter);
                                    xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_NAME, next2.getName());
                                    writeAnnotationElements(next2.getAnnotationElements(), map2, xMLStreamWriter);
                                    xMLStreamWriter.writeEndElement();
                                }
                                writeAnnotationElements(key.getAnnotationElements(), map2, xMLStreamWriter);
                                xMLStreamWriter.writeEndElement();
                            }
                            List<Property> properties = entityType.getProperties();
                            if (properties != null) {
                                writeProperties(properties, map2, xMLStreamWriter);
                            }
                            List<NavigationProperty> navigationProperties = entityType.getNavigationProperties();
                            if (navigationProperties != null) {
                                for (Iterator<NavigationProperty> it5 = navigationProperties.iterator(); it5.hasNext(); it5 = it5) {
                                    NavigationProperty next3 = it5.next();
                                    xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_NAVIGATION_PROPERTY);
                                    xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_NAME, next3.getName());
                                    xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_NAVIGATION_RELATIONSHIP, next3.getRelationship().toString());
                                    xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_NAVIGATION_FROM_ROLE, next3.getFromRole());
                                    xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_NAVIGATION_TO_ROLE, next3.getToRole());
                                    writeAnnotationAttributes(next3.getAnnotationAttributes(), map2, null, xMLStreamWriter);
                                    writeDocumentation(next3.getDocumentation(), map2, xMLStreamWriter);
                                    writeAnnotationElements(next3.getAnnotationElements(), map2, xMLStreamWriter);
                                    xMLStreamWriter.writeEndElement();
                                }
                            }
                            writeAnnotationElements(entityType.getAnnotationElements(), map2, xMLStreamWriter);
                            xMLStreamWriter.writeEndElement();
                            it2 = it3;
                            str2 = str7;
                        }
                    }
                    String str8 = str2;
                    Iterator<Schema> it6 = it2;
                    List<ComplexType> complexTypes = next.getComplexTypes();
                    if (complexTypes != null) {
                        Iterator<ComplexType> it7 = complexTypes.iterator();
                        while (it7.hasNext()) {
                            ComplexType next4 = it7.next();
                            xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_COMPLEX_TYPE);
                            xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_NAME, next4.getName());
                            if (next4.getBaseType() != null) {
                                xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_BASE_TYPE, next4.getBaseType().toString());
                            }
                            if (next4.isAbstract()) {
                                xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_TYPE_ABSTRACT, "true");
                            }
                            Iterator<ComplexType> it8 = it7;
                            writeAnnotationAttributes(next4.getAnnotationAttributes(), map2, null, xMLStreamWriter);
                            writeDocumentation(next4.getDocumentation(), map2, xMLStreamWriter);
                            List<Property> properties2 = next4.getProperties();
                            if (properties2 != null) {
                                writeProperties(properties2, map2, xMLStreamWriter);
                            }
                            writeAnnotationElements(next4.getAnnotationElements(), map2, xMLStreamWriter);
                            xMLStreamWriter.writeEndElement();
                            it7 = it8;
                        }
                    }
                    List<Association> associations = next.getAssociations();
                    if (associations != null) {
                        Iterator<Association> it9 = associations.iterator();
                        while (it9.hasNext()) {
                            Association next5 = it9.next();
                            xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_ASSOCIATION);
                            xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_NAME, next5.getName());
                            writeAnnotationAttributes(next5.getAnnotationAttributes(), map2, null, xMLStreamWriter);
                            writeDocumentation(next5.getDocumentation(), map2, xMLStreamWriter);
                            writeAssociationEnd(next5.getEnd1(), map2, xMLStreamWriter);
                            writeAssociationEnd(next5.getEnd2(), map2, xMLStreamWriter);
                            ReferentialConstraint referentialConstraint = next5.getReferentialConstraint();
                            if (referentialConstraint != null) {
                                xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_ASSOCIATION_CONSTRAINT);
                                writeAnnotationAttributes(referentialConstraint.getAnnotationAttributes(), map2, null, xMLStreamWriter);
                                writeDocumentation(referentialConstraint.getDocumentation(), map2, xMLStreamWriter);
                                ReferentialConstraintRole principal = referentialConstraint.getPrincipal();
                                xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_ASSOCIATION_PRINCIPAL);
                                xMLStreamWriter.writeAttribute(str, principal.getRole());
                                writeAnnotationAttributes(principal.getAnnotationAttributes(), map2, null, xMLStreamWriter);
                                for (PropertyRef propertyRef : principal.getPropertyRefs()) {
                                    xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_PROPERTY_REF);
                                    xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_NAME, propertyRef.getName());
                                    xMLStreamWriter.writeEndElement();
                                }
                                writeAnnotationElements(principal.getAnnotationElements(), map2, xMLStreamWriter);
                                xMLStreamWriter.writeEndElement();
                                ReferentialConstraintRole dependent = referentialConstraint.getDependent();
                                xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_ASSOCIATION_DEPENDENT);
                                xMLStreamWriter.writeAttribute(str, dependent.getRole());
                                writeAnnotationAttributes(dependent.getAnnotationAttributes(), map2, null, xMLStreamWriter);
                                for (PropertyRef propertyRef2 : dependent.getPropertyRefs()) {
                                    xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_PROPERTY_REF);
                                    xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_NAME, propertyRef2.getName());
                                    xMLStreamWriter.writeEndElement();
                                }
                                writeAnnotationElements(dependent.getAnnotationElements(), map2, xMLStreamWriter);
                                xMLStreamWriter.writeEndElement();
                                writeAnnotationElements(referentialConstraint.getAnnotationElements(), map2, xMLStreamWriter);
                                xMLStreamWriter.writeEndElement();
                            }
                            writeAnnotationElements(next5.getAnnotationElements(), map2, xMLStreamWriter);
                            xMLStreamWriter.writeEndElement();
                            it9 = it9;
                            str = str;
                        }
                    }
                    String str9 = str;
                    List<EntityContainer> entityContainers = next.getEntityContainers();
                    if (entityContainers != null) {
                        Iterator<EntityContainer> it10 = entityContainers.iterator();
                        while (it10.hasNext()) {
                            EntityContainer next6 = it10.next();
                            xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_ENTITY_CONTAINER);
                            xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_NAME, next6.getName());
                            if (next6.getExtendz() != null) {
                                xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_CONTAINER_EXTENDZ, next6.getExtendz());
                            }
                            if (next6.isDefaultEntityContainer()) {
                                xMLStreamWriter.writeAttribute(Edm.PREFIX_M, Edm.NAMESPACE_M_2007_08, XmlMetadataConstants.EDM_CONTAINER_IS_DEFAULT, "true");
                            }
                            writeAnnotationAttributes(next6.getAnnotationAttributes(), map2, null, xMLStreamWriter);
                            writeDocumentation(next6.getDocumentation(), map2, xMLStreamWriter);
                            List<EntitySet> entitySets = next6.getEntitySets();
                            if (entitySets != null) {
                                for (EntitySet entitySet : entitySets) {
                                    xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_ENTITY_SET);
                                    xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_NAME, entitySet.getName());
                                    xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_ENTITY_TYPE, entitySet.getEntityType().toString());
                                    writeAnnotationAttributes(entitySet.getAnnotationAttributes(), map2, null, xMLStreamWriter);
                                    writeDocumentation(entitySet.getDocumentation(), map2, xMLStreamWriter);
                                    writeAnnotationElements(entitySet.getAnnotationElements(), map2, xMLStreamWriter);
                                    xMLStreamWriter.writeEndElement();
                                    it10 = it10;
                                }
                            }
                            Iterator<EntityContainer> it11 = it10;
                            List<AssociationSet> associationSets = next6.getAssociationSets();
                            if (associationSets != null) {
                                for (AssociationSet associationSet : associationSets) {
                                    xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_ASSOCIATION_SET);
                                    xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_NAME, associationSet.getName());
                                    xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_ASSOCIATION, associationSet.getAssociation().toString());
                                    writeAnnotationAttributes(associationSet.getAnnotationAttributes(), map2, null, xMLStreamWriter);
                                    writeDocumentation(associationSet.getDocumentation(), map2, xMLStreamWriter);
                                    writeAssociationSetEnd(associationSet.getEnd1(), map2, xMLStreamWriter);
                                    writeAssociationSetEnd(associationSet.getEnd2(), map2, xMLStreamWriter);
                                    writeAnnotationElements(associationSet.getAnnotationElements(), map2, xMLStreamWriter);
                                    xMLStreamWriter.writeEndElement();
                                }
                            }
                            List<FunctionImport> functionImports = next6.getFunctionImports();
                            if (functionImports != null) {
                                Iterator<FunctionImport> it12 = functionImports.iterator();
                                while (it12.hasNext()) {
                                    FunctionImport next7 = it12.next();
                                    xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_FUNCTION_IMPORT);
                                    xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_NAME, next7.getName());
                                    if (next7.getReturnType() != null) {
                                        xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_FUNCTION_IMPORT_RETURN, next7.getReturnType().toString());
                                    }
                                    if (next7.getEntitySet() != null) {
                                        xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_ENTITY_SET, next7.getEntitySet());
                                    }
                                    if (next7.getHttpMethod() != null) {
                                        xMLStreamWriter.writeAttribute(Edm.PREFIX_M, Edm.NAMESPACE_M_2007_08, XmlMetadataConstants.EDM_FUNCTION_IMPORT_HTTP_METHOD, next7.getHttpMethod());
                                    }
                                    writeAnnotationAttributes(next7.getAnnotationAttributes(), map2, null, xMLStreamWriter);
                                    writeDocumentation(next7.getDocumentation(), map2, xMLStreamWriter);
                                    List<FunctionImportParameter> parameters = next7.getParameters();
                                    if (parameters != null) {
                                        for (FunctionImportParameter functionImportParameter : parameters) {
                                            Iterator<FunctionImport> it13 = it12;
                                            xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_FUNCTION_PARAMETER);
                                            xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_NAME, functionImportParameter.getName());
                                            EntityContainer entityContainer = next6;
                                            xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_TYPE, functionImportParameter.getType().getFullQualifiedName().toString());
                                            if (functionImportParameter.getMode() != null) {
                                                xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_FUNCTION_PARAMETER_MODE, functionImportParameter.getMode());
                                            }
                                            writeFacets(xMLStreamWriter, functionImportParameter.getFacets());
                                            writeAnnotationAttributes(functionImportParameter.getAnnotationAttributes(), map2, null, xMLStreamWriter);
                                            writeDocumentation(functionImportParameter.getDocumentation(), map2, xMLStreamWriter);
                                            writeAnnotationElements(functionImportParameter.getAnnotationElements(), map2, xMLStreamWriter);
                                            xMLStreamWriter.writeEndElement();
                                            it12 = it13;
                                            next6 = entityContainer;
                                        }
                                    }
                                    writeAnnotationElements(next7.getAnnotationElements(), map2, xMLStreamWriter);
                                    xMLStreamWriter.writeEndElement();
                                    it12 = it12;
                                    next6 = next6;
                                }
                            }
                            writeAnnotationElements(next6.getAnnotationElements(), map2, xMLStreamWriter);
                            xMLStreamWriter.writeEndElement();
                            it10 = it11;
                        }
                    }
                    writeAnnotationElements(next.getAnnotationElements(), map2, xMLStreamWriter);
                    xMLStreamWriter.writeEndElement();
                    it2 = it6;
                    arrayList = null;
                    str = str9;
                    str2 = str8;
                }
            }
            xMLStreamWriter.writeEndElement();
            xMLStreamWriter.writeEndElement();
            xMLStreamWriter.writeEndDocument();
            xMLStreamWriter.flush();
        } catch (XMLStreamException e) {
            throw new EntityProviderProducerException(EntityProviderException.COMMON, (Throwable) e);
        } catch (FactoryConfigurationError e2) {
            throw new EntityProviderProducerException(EntityProviderException.COMMON, (Throwable) e2);
        }
    }

    private static void writeCustomizableFeedMappings(CustomizableFeedMappings customizableFeedMappings, XMLStreamWriter xMLStreamWriter) throws XMLStreamException {
        if (customizableFeedMappings != null) {
            if (customizableFeedMappings.getFcKeepInContent() != null) {
                xMLStreamWriter.writeAttribute(Edm.PREFIX_M, Edm.NAMESPACE_M_2007_08, XmlMetadataConstants.M_FC_KEEP_IN_CONTENT, customizableFeedMappings.getFcKeepInContent().toString().toLowerCase(Locale.ROOT));
            }
            if (customizableFeedMappings.getFcContentKind() != null) {
                xMLStreamWriter.writeAttribute(Edm.PREFIX_M, Edm.NAMESPACE_M_2007_08, XmlMetadataConstants.M_FC_CONTENT_KIND, customizableFeedMappings.getFcContentKind().toString());
            }
            if (customizableFeedMappings.getFcNsPrefix() != null) {
                xMLStreamWriter.writeAttribute(Edm.PREFIX_M, Edm.NAMESPACE_M_2007_08, XmlMetadataConstants.M_FC_PREFIX, customizableFeedMappings.getFcNsPrefix());
            }
            if (customizableFeedMappings.getFcNsUri() != null) {
                xMLStreamWriter.writeAttribute(Edm.PREFIX_M, Edm.NAMESPACE_M_2007_08, XmlMetadataConstants.M_FC_NS_URI, customizableFeedMappings.getFcNsUri());
            }
            if (customizableFeedMappings.getFcSourcePath() != null) {
                xMLStreamWriter.writeAttribute(Edm.PREFIX_M, Edm.NAMESPACE_M_2007_08, XmlMetadataConstants.M_FC_SOURCE_PATH, customizableFeedMappings.getFcSourcePath());
            }
            if (customizableFeedMappings.getFcTargetPath() != null) {
                xMLStreamWriter.writeAttribute(Edm.PREFIX_M, Edm.NAMESPACE_M_2007_08, XmlMetadataConstants.M_FC_TARGET_PATH, customizableFeedMappings.getFcTargetPath().toString());
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamException */
    private static void writeProperties(Collection<Property> collection, Map<String, String> map, XMLStreamWriter xMLStreamWriter) throws XMLStreamException {
        for (Property property : collection) {
            xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_PROPERTY);
            xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_NAME, property.getName());
            if (property instanceof SimpleProperty) {
                xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_TYPE, ((SimpleProperty) property).getType().getFullQualifiedName().toString());
            } else if (property instanceof ComplexProperty) {
                xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_TYPE, ((ComplexProperty) property).getType().toString());
            } else {
                throw new ODataRuntimeException();
            }
            writeFacets(xMLStreamWriter, property.getFacets());
            if (property.getMimeType() != null) {
                xMLStreamWriter.writeAttribute(Edm.PREFIX_M, Edm.NAMESPACE_M_2007_08, "MimeType", property.getMimeType());
            }
            writeCustomizableFeedMappings(property.getCustomizableFeedMappings(), xMLStreamWriter);
            writeAnnotationAttributes(property.getAnnotationAttributes(), map, null, xMLStreamWriter);
            writeDocumentation(property.getDocumentation(), map, xMLStreamWriter);
            writeAnnotationElements(property.getAnnotationElements(), map, xMLStreamWriter);
            xMLStreamWriter.writeEndElement();
        }
    }

    private static void writeFacets(XMLStreamWriter xMLStreamWriter, EdmFacets edmFacets) throws XMLStreamException {
        if (edmFacets != null) {
            if (edmFacets.isNullable() != null) {
                xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_PROPERTY_NULLABLE, edmFacets.isNullable().toString().toLowerCase(Locale.ROOT));
            }
            if (edmFacets.getDefaultValue() != null) {
                xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_PROPERTY_DEFAULT_VALUE, edmFacets.getDefaultValue());
            }
            if (edmFacets.getMaxLength() != null) {
                xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_PROPERTY_MAX_LENGTH, edmFacets.getMaxLength().toString());
            }
            if (edmFacets.isFixedLength() != null) {
                xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_PROPERTY_FIXED_LENGTH, edmFacets.isFixedLength().toString().toLowerCase(Locale.ROOT));
            }
            if (edmFacets.getPrecision() != null) {
                xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_PROPERTY_PRECISION, edmFacets.getPrecision().toString());
            }
            if (edmFacets.getScale() != null) {
                xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_PROPERTY_SCALE, edmFacets.getScale().toString());
            }
            if (edmFacets.isUnicode() != null) {
                xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_PROPERTY_UNICODE, edmFacets.isUnicode().toString());
            }
            if (edmFacets.getCollation() != null) {
                xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_PROPERTY_COLLATION, edmFacets.getCollation());
            }
            if (edmFacets.getConcurrencyMode() != null) {
                xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_PROPERTY_CONCURRENCY_MODE, edmFacets.getConcurrencyMode().toString());
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamException */
    private static void writeAssociationEnd(AssociationEnd associationEnd, Map<String, String> map, XMLStreamWriter xMLStreamWriter) throws XMLStreamException {
        xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_ASSOCIATION_END);
        xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_TYPE, associationEnd.getType().toString());
        xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_ASSOCIATION_MULTIPLICITY, associationEnd.getMultiplicity().toString());
        if (associationEnd.getRole() != null) {
            xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_ROLE, associationEnd.getRole());
        }
        writeAnnotationAttributes(associationEnd.getAnnotationAttributes(), map, null, xMLStreamWriter);
        writeDocumentation(associationEnd.getDocumentation(), map, xMLStreamWriter);
        OnDelete onDelete = associationEnd.getOnDelete();
        if (onDelete != null) {
            xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_ASSOCIATION_ONDELETE);
            xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_ONDELETE_ACTION, onDelete.getAction().toString());
            writeAnnotationAttributes(onDelete.getAnnotationAttributes(), map, null, xMLStreamWriter);
            writeDocumentation(onDelete.getDocumentation(), map, xMLStreamWriter);
            writeAnnotationElements(onDelete.getAnnotationElements(), map, xMLStreamWriter);
            xMLStreamWriter.writeEndElement();
        }
        writeAnnotationElements(associationEnd.getAnnotationElements(), map, xMLStreamWriter);
        xMLStreamWriter.writeEndElement();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamException */
    private static void writeAssociationSetEnd(AssociationSetEnd associationSetEnd, Map<String, String> map, XMLStreamWriter xMLStreamWriter) throws XMLStreamException {
        xMLStreamWriter.writeStartElement(XmlMetadataConstants.EDM_ASSOCIATION_END);
        xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_ENTITY_SET, associationSetEnd.getEntitySet().toString());
        if (associationSetEnd.getRole() != null) {
            xMLStreamWriter.writeAttribute(XmlMetadataConstants.EDM_ROLE, associationSetEnd.getRole());
        }
        writeAnnotationAttributes(associationSetEnd.getAnnotationAttributes(), map, null, xMLStreamWriter);
        writeDocumentation(associationSetEnd.getDocumentation(), map, xMLStreamWriter);
        writeAnnotationElements(associationSetEnd.getAnnotationElements(), map, xMLStreamWriter);
        xMLStreamWriter.writeEndElement();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamException */
    private static void writeDocumentation(Documentation documentation, Map<String, String> map, XMLStreamWriter xMLStreamWriter) throws XMLStreamException {
        if (documentation != null) {
            xMLStreamWriter.writeStartElement(XmlMetadataConstants.DOCUMENTATION);
            writeAnnotationAttributes(documentation.getAnnotationAttributes(), map, null, xMLStreamWriter);
            if (documentation.getSummary() != null) {
                xMLStreamWriter.writeStartElement(XmlMetadataConstants.SUMMARY);
                xMLStreamWriter.writeCharacters(documentation.getSummary());
                xMLStreamWriter.writeEndElement();
            }
            if (documentation.getLongDescription() != null) {
                xMLStreamWriter.writeStartElement(XmlMetadataConstants.LONG_DESCRIPTION);
                xMLStreamWriter.writeCharacters(documentation.getLongDescription());
                xMLStreamWriter.writeEndElement();
            }
            writeAnnotationElements(documentation.getAnnotationElements(), map, xMLStreamWriter);
            xMLStreamWriter.writeEndElement();
        }
    }

    private static void writeAnnotationAttributes(Collection<AnnotationAttribute> collection, Map<String, String> map, ArrayList<String> arrayList, XMLStreamWriter xMLStreamWriter) throws XMLStreamException {
        if (collection != null) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            for (AnnotationAttribute annotationAttribute : collection) {
                if (annotationAttribute.getNamespace() != null) {
                    xMLStreamWriter.writeAttribute(annotationAttribute.getPrefix(), annotationAttribute.getNamespace(), annotationAttribute.getName(), annotationAttribute.getText());
                    if (!arrayList.contains(annotationAttribute.getNamespace()) && !map.containsValue(annotationAttribute.getNamespace())) {
                        xMLStreamWriter.writeNamespace(annotationAttribute.getPrefix(), annotationAttribute.getNamespace());
                        arrayList.add(annotationAttribute.getNamespace());
                    }
                } else {
                    xMLStreamWriter.writeAttribute(annotationAttribute.getName(), annotationAttribute.getText());
                }
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamException */
    private static void writeAnnotationElements(Collection<AnnotationElement> collection, Map<String, String> map, XMLStreamWriter xMLStreamWriter) throws XMLStreamException {
        if (collection != null) {
            for (AnnotationElement annotationElement : collection) {
                ArrayList arrayList = new ArrayList();
                if (annotationElement.getNamespace() != null) {
                    if (annotationElement.getPrefix() != null) {
                        xMLStreamWriter.writeStartElement(annotationElement.getPrefix(), annotationElement.getName(), annotationElement.getNamespace());
                        if (!map.containsValue(annotationElement.getNamespace())) {
                            xMLStreamWriter.writeNamespace(annotationElement.getPrefix(), annotationElement.getNamespace());
                            arrayList.add(annotationElement.getNamespace());
                        }
                    } else {
                        xMLStreamWriter.writeStartElement("", annotationElement.getName(), annotationElement.getNamespace());
                        if (!map.containsValue(annotationElement.getNamespace())) {
                            xMLStreamWriter.writeNamespace("", annotationElement.getNamespace());
                            arrayList.add(annotationElement.getNamespace());
                        }
                    }
                } else {
                    xMLStreamWriter.writeStartElement(annotationElement.getName());
                }
                writeAnnotationAttributes(annotationElement.getAttributes(), map, arrayList, xMLStreamWriter);
                if (annotationElement.getChildElements() != null) {
                    writeAnnotationElements(annotationElement.getChildElements(), map, xMLStreamWriter);
                } else if (annotationElement.getText() != null) {
                    xMLStreamWriter.writeCharacters(annotationElement.getText());
                }
                xMLStreamWriter.writeEndElement();
            }
        }
    }
}
