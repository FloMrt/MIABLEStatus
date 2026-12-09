package org.apache.olingo.odata2.core.ep.producer;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import org.apache.olingo.odata2.api.ODataCallback;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmCustomizableFeedMappings;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmFacets;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmMapping;
import org.apache.olingo.odata2.api.edm.EdmMultiplicity;
import org.apache.olingo.odata2.api.edm.EdmNavigationProperty;
import org.apache.olingo.odata2.api.edm.EdmSimpleType;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeException;
import org.apache.olingo.odata2.api.edm.EdmTargetPath;
import org.apache.olingo.odata2.api.edm.EdmType;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.ep.EntityProviderWriteProperties;
import org.apache.olingo.odata2.api.ep.callback.OnWriteEntryContent;
import org.apache.olingo.odata2.api.ep.callback.OnWriteFeedContent;
import org.apache.olingo.odata2.api.ep.callback.WriteEntryCallbackContext;
import org.apache.olingo.odata2.api.ep.callback.WriteEntryCallbackResult;
import org.apache.olingo.odata2.api.ep.callback.WriteFeedCallbackContext;
import org.apache.olingo.odata2.api.ep.callback.WriteFeedCallbackResult;
import org.apache.olingo.odata2.api.exception.ODataApplicationException;
import org.apache.olingo.odata2.core.commons.ContentType;
import org.apache.olingo.odata2.core.commons.Encoder;
import org.apache.olingo.odata2.core.edm.EdmDateTimeOffset;
import org.apache.olingo.odata2.core.ep.EntityProviderProducerException;
import org.apache.olingo.odata2.core.ep.aggregator.EntityInfoAggregator;
import org.apache.olingo.odata2.core.ep.aggregator.EntityPropertyInfo;
import org.apache.olingo.odata2.core.ep.util.FormatXml;

/* JADX INFO: loaded from: classes5.dex */
public class AtomEntryEntityProducer {
    private String etag;
    private String location;
    private final EntityProviderWriteProperties properties;

    public AtomEntryEntityProducer(EntityProviderWriteProperties entityProviderWriteProperties) throws EntityProviderException {
        this.properties = entityProviderWriteProperties == null ? EntityProviderWriteProperties.serviceRoot(null).build() : entityProviderWriteProperties;
    }

    public void append(XMLStreamWriter xMLStreamWriter, EntityInfoAggregator entityInfoAggregator, Map<String, Object> map, boolean z, boolean z2) throws EntityProviderException {
        try {
            xMLStreamWriter.writeStartElement(FormatXml.ATOM_ENTRY);
            if (z) {
                xMLStreamWriter.writeDefaultNamespace(Edm.NAMESPACE_ATOM_2005);
                xMLStreamWriter.writeNamespace(Edm.PREFIX_M, Edm.NAMESPACE_M_2007_08);
                xMLStreamWriter.writeNamespace("d", Edm.NAMESPACE_D_2007_08);
            }
            if (!z2) {
                xMLStreamWriter.writeAttribute(Edm.PREFIX_XML, Edm.NAMESPACE_XML_1998, FormatXml.XML_BASE, this.properties.getServiceRoot().toASCIIString());
            }
            if (!this.properties.isContentOnly() && !this.properties.isOmitETag()) {
                String strCreateETag = createETag(entityInfoAggregator, map);
                this.etag = strCreateETag;
                if (strCreateETag != null) {
                    xMLStreamWriter.writeAttribute(Edm.NAMESPACE_M_2007_08, "etag", strCreateETag);
                }
            }
            String strCreateSelfLink = null;
            if (!this.properties.isContentOnly()) {
                strCreateSelfLink = createSelfLink(entityInfoAggregator, map, null);
                appendAtomMandatoryParts(xMLStreamWriter, entityInfoAggregator, map, strCreateSelfLink);
                appendAtomOptionalParts(xMLStreamWriter, entityInfoAggregator, map);
            }
            if (entityInfoAggregator.getEntityType().hasStream()) {
                if (!this.properties.isContentOnly()) {
                    appendAtomEditLink(xMLStreamWriter, entityInfoAggregator, strCreateSelfLink);
                    appendAtomContentLink(xMLStreamWriter, entityInfoAggregator, map, strCreateSelfLink);
                    appendAtomNavigationLinks(xMLStreamWriter, entityInfoAggregator, map);
                } else {
                    appendAdditinalLinks(xMLStreamWriter, entityInfoAggregator, map);
                }
                appendCustomProperties(xMLStreamWriter, entityInfoAggregator, map);
                if (!this.properties.isContentOnly()) {
                    appendAtomContentPart(xMLStreamWriter, entityInfoAggregator, map, strCreateSelfLink);
                }
                appendProperties(xMLStreamWriter, entityInfoAggregator, map);
            } else {
                if (!this.properties.isContentOnly()) {
                    appendAtomEditLink(xMLStreamWriter, entityInfoAggregator, strCreateSelfLink);
                    appendAtomNavigationLinks(xMLStreamWriter, entityInfoAggregator, map);
                } else {
                    appendAdditinalLinks(xMLStreamWriter, entityInfoAggregator, map);
                }
                appendCustomProperties(xMLStreamWriter, entityInfoAggregator, map);
                xMLStreamWriter.writeStartElement("content");
                xMLStreamWriter.writeAttribute("type", ContentType.APPLICATION_XML.toString());
                appendProperties(xMLStreamWriter, entityInfoAggregator, map);
                xMLStreamWriter.writeEndElement();
            }
            xMLStreamWriter.writeEndElement();
            xMLStreamWriter.flush();
        } catch (URISyntaxException e) {
            throw new EntityProviderProducerException(EntityProviderException.COMMON, e);
        } catch (EdmException e2) {
            throw new EntityProviderProducerException(e2.getMessageReference(), e2);
        } catch (XMLStreamException e3) {
            throw new EntityProviderProducerException(EntityProviderException.COMMON, (Throwable) e3);
        }
    }

    private void appendAdditinalLinks(XMLStreamWriter xMLStreamWriter, EntityInfoAggregator entityInfoAggregator, Map<String, Object> map) throws URISyntaxException, EdmException, EntityProviderException {
        AtomEntryEntityProducer atomEntryEntityProducer;
        XMLStreamWriter xMLStreamWriter2;
        EntityInfoAggregator entityInfoAggregator2;
        Map<String, Object> map2;
        Map<String, Map<String, Object>> additionalLinks = this.properties.getAdditionalLinks();
        if (additionalLinks == null || additionalLinks.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Map<String, Object>> entry : additionalLinks.entrySet()) {
            Map<String, Object> value = entry.getValue();
            boolean z = entityInfoAggregator.getNavigationPropertyInfo(entry.getKey()).getMultiplicity() == EdmMultiplicity.MANY;
            if (value == null || value.isEmpty()) {
                atomEntryEntityProducer = this;
                xMLStreamWriter2 = xMLStreamWriter;
                entityInfoAggregator2 = entityInfoAggregator;
                map2 = map;
            } else {
                atomEntryEntityProducer = this;
                xMLStreamWriter2 = xMLStreamWriter;
                entityInfoAggregator2 = entityInfoAggregator;
                map2 = map;
                atomEntryEntityProducer.appendAtomNavigationLink(xMLStreamWriter2, createSelfLink(EntityInfoAggregator.create(entityInfoAggregator.getEntitySet().getRelatedEntitySet((EdmNavigationProperty) entityInfoAggregator.getEntityType().getProperty(entry.getKey()))), value, null), entry.getKey(), z, entityInfoAggregator2, map2);
            }
            this = atomEntryEntityProducer;
            xMLStreamWriter = xMLStreamWriter2;
            entityInfoAggregator = entityInfoAggregator2;
            map = map2;
        }
    }

    private void appendCustomProperties(XMLStreamWriter xMLStreamWriter, EntityInfoAggregator entityInfoAggregator, Map<String, Object> map) throws EntityProviderException {
        Iterator<String> it2 = entityInfoAggregator.getNoneSyndicationTargetPathNames().iterator();
        while (it2.hasNext()) {
            EntityPropertyInfo targetPathInfo = entityInfoAggregator.getTargetPathInfo(it2.next());
            String name = targetPathInfo.getName();
            new XmlPropertyEntityProducer(this.properties).appendCustomProperty(xMLStreamWriter, name, targetPathInfo, map.get(name));
        }
    }

    protected static String createETag(EntityInfoAggregator entityInfoAggregator, Map<String, Object> map) throws EntityProviderException {
        String name = "";
        try {
            String strValueToString = null;
            for (EntityPropertyInfo entityPropertyInfo : entityInfoAggregator.getETagPropertyInfos()) {
                name = entityPropertyInfo.getName();
                EdmType type = entityPropertyInfo.getType();
                if (type instanceof EdmSimpleType) {
                    EdmSimpleType edmSimpleType = (EdmSimpleType) type;
                    strValueToString = strValueToString == null ? edmSimpleType.valueToString(map.get(entityPropertyInfo.getName()), EdmLiteralKind.DEFAULT, entityPropertyInfo.getFacets()) : strValueToString + Edm.DELIMITER + edmSimpleType.valueToString(map.get(entityPropertyInfo.getName()), EdmLiteralKind.DEFAULT, entityPropertyInfo.getFacets());
                }
            }
            if (strValueToString == null) {
                return strValueToString;
            }
            return "W/\"" + strValueToString + "\"";
        } catch (EdmSimpleTypeException e) {
            throw new EntityProviderProducerException(EdmSimpleTypeException.getMessageReference(e.getMessageReference()).updateContent(e.getMessageReference().getContent(), name), e);
        }
    }

    private void appendAtomNavigationLinks(XMLStreamWriter xMLStreamWriter, EntityInfoAggregator entityInfoAggregator, Map<String, Object> map) throws URISyntaxException, EdmException, EntityProviderException {
        AtomEntryEntityProducer atomEntryEntityProducer;
        XMLStreamWriter xMLStreamWriter2;
        EntityInfoAggregator entityInfoAggregator2;
        Map<String, Object> map2;
        for (String str : entityInfoAggregator.getSelectedNavigationPropertyNames()) {
            boolean z = entityInfoAggregator.getNavigationPropertyInfo(str).getMultiplicity() == EdmMultiplicity.MANY;
            Map<String, Map<String, Object>> additionalLinks = this.properties.getAdditionalLinks();
            Map<String, Object> map3 = additionalLinks == null ? null : additionalLinks.get(str);
            if (map3 == null || map3.isEmpty()) {
                atomEntryEntityProducer = this;
                xMLStreamWriter2 = xMLStreamWriter;
                entityInfoAggregator2 = entityInfoAggregator;
                map2 = map;
                atomEntryEntityProducer.appendAtomNavigationLink(xMLStreamWriter2, createSelfLink(entityInfoAggregator2, map2, str), str, z, entityInfoAggregator2, map2);
            } else {
                atomEntryEntityProducer = this;
                xMLStreamWriter2 = xMLStreamWriter;
                entityInfoAggregator2 = entityInfoAggregator;
                map2 = map;
                atomEntryEntityProducer.appendAtomNavigationLink(xMLStreamWriter2, createSelfLink(EntityInfoAggregator.create(entityInfoAggregator.getEntitySet().getRelatedEntitySet((EdmNavigationProperty) entityInfoAggregator.getEntityType().getProperty(str))), map3, null), str, z, entityInfoAggregator2, map2);
            }
            this = atomEntryEntityProducer;
            xMLStreamWriter = xMLStreamWriter2;
            entityInfoAggregator = entityInfoAggregator2;
            map = map2;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamException */
    private void appendAtomNavigationLink(XMLStreamWriter xMLStreamWriter, String str, String str2, boolean z, EntityInfoAggregator entityInfoAggregator, Map<String, Object> map) throws URISyntaxException, EdmException, EntityProviderException {
        XMLStreamWriter xMLStreamWriter2;
        try {
            xMLStreamWriter.writeStartElement("link");
            xMLStreamWriter.writeAttribute("href", str);
            xMLStreamWriter.writeAttribute("rel", Edm.NAMESPACE_REL_2007_08 + str2);
            xMLStreamWriter.writeAttribute("title", str2);
            if (z) {
                xMLStreamWriter.writeAttribute("type", ContentType.APPLICATION_ATOM_XML_FEED.toString());
                xMLStreamWriter2 = xMLStreamWriter;
                appendInlineFeed(xMLStreamWriter2, str2, entityInfoAggregator, map, str);
            } else {
                xMLStreamWriter2 = xMLStreamWriter;
                xMLStreamWriter2.writeAttribute("type", ContentType.APPLICATION_ATOM_XML_ENTRY.toString());
                appendInlineEntry(xMLStreamWriter2, str2, entityInfoAggregator, map);
            }
            xMLStreamWriter2.writeEndElement();
        } catch (XMLStreamException e) {
            throw new EntityProviderProducerException(EntityProviderException.COMMON, (Throwable) e);
        }
    }

    private void appendInlineFeed(XMLStreamWriter xMLStreamWriter, String str, EntityInfoAggregator entityInfoAggregator, Map<String, Object> map, String str2) throws XMLStreamException, URISyntaxException, EdmException, EntityProviderException {
        if (entityInfoAggregator.getExpandedNavigationPropertyNames().contains(str) && this.properties.getCallbacks() != null && this.properties.getCallbacks().containsKey(str)) {
            EdmNavigationProperty edmNavigationProperty = (EdmNavigationProperty) entityInfoAggregator.getEntityType().getProperty(str);
            WriteFeedCallbackContext writeFeedCallbackContext = new WriteFeedCallbackContext();
            writeFeedCallbackContext.setSourceEntitySet(entityInfoAggregator.getEntitySet());
            writeFeedCallbackContext.setNavigationProperty(edmNavigationProperty);
            writeFeedCallbackContext.setEntryData(map);
            writeFeedCallbackContext.setCurrentWriteProperties(this.properties);
            writeFeedCallbackContext.setCurrentExpandSelectTreeNode(this.properties.getExpandSelectTree().getLinks().get(str));
            writeFeedCallbackContext.setSelfLink(new URI(str2));
            ODataCallback oDataCallback = this.properties.getCallbacks().get(str);
            if (oDataCallback == null) {
                throw new EntityProviderProducerException(EntityProviderException.EXPANDNOTSUPPORTED);
            }
            try {
                WriteFeedCallbackResult writeFeedCallbackResultRetrieveFeedResult = ((OnWriteFeedContent) oDataCallback).retrieveFeedResult(writeFeedCallbackContext);
                List<Map<String, Object>> feedData = writeFeedCallbackResultRetrieveFeedResult.getFeedData();
                if (feedData == null) {
                    feedData = new ArrayList<>();
                }
                if (this.properties.isOmitInlineForNullData() && feedData.isEmpty()) {
                    return;
                }
                xMLStreamWriter.writeStartElement(Edm.NAMESPACE_M_2007_08, FormatXml.M_INLINE);
                EntityProviderWriteProperties inlineProperties = writeFeedCallbackResultRetrieveFeedResult.getInlineProperties();
                new AtomFeedProducer(inlineProperties).append(xMLStreamWriter, EntityInfoAggregator.create(entityInfoAggregator.getEntitySet().getRelatedEntitySet(edmNavigationProperty), inlineProperties.getExpandSelectTree()), feedData, true);
                xMLStreamWriter.writeEndElement();
            } catch (ODataApplicationException e) {
                throw new EntityProviderProducerException(EntityProviderException.COMMON, e);
            }
        }
    }

    private void appendInlineEntry(XMLStreamWriter xMLStreamWriter, String str, EntityInfoAggregator entityInfoAggregator, Map<String, Object> map) throws XMLStreamException, EdmException, EntityProviderException {
        XMLStreamWriter xMLStreamWriter2;
        if (entityInfoAggregator.getExpandedNavigationPropertyNames().contains(str) && this.properties.getCallbacks() != null && this.properties.getCallbacks().containsKey(str)) {
            EdmNavigationProperty edmNavigationProperty = (EdmNavigationProperty) entityInfoAggregator.getEntityType().getProperty(str);
            WriteEntryCallbackContext writeEntryCallbackContext = new WriteEntryCallbackContext();
            writeEntryCallbackContext.setSourceEntitySet(entityInfoAggregator.getEntitySet());
            writeEntryCallbackContext.setCurrentWriteProperties(this.properties);
            writeEntryCallbackContext.setNavigationProperty(edmNavigationProperty);
            writeEntryCallbackContext.setEntryData(map);
            writeEntryCallbackContext.setCurrentExpandSelectTreeNode(this.properties.getExpandSelectTree().getLinks().get(str));
            ODataCallback oDataCallback = this.properties.getCallbacks().get(str);
            if (oDataCallback == null) {
                throw new EntityProviderProducerException(EntityProviderException.EXPANDNOTSUPPORTED);
            }
            try {
                WriteEntryCallbackResult writeEntryCallbackResultRetrieveEntryResult = ((OnWriteEntryContent) oDataCallback).retrieveEntryResult(writeEntryCallbackContext);
                Map<String, Object> entryData = writeEntryCallbackResultRetrieveEntryResult.getEntryData();
                if (this.properties.isOmitInlineForNullData() && (entryData == null || entryData.isEmpty())) {
                    return;
                }
                xMLStreamWriter.writeStartElement(Edm.NAMESPACE_M_2007_08, FormatXml.M_INLINE);
                if (entryData == null || entryData.isEmpty()) {
                    xMLStreamWriter2 = xMLStreamWriter;
                } else {
                    EntityProviderWriteProperties inlineProperties = writeEntryCallbackResultRetrieveEntryResult.getInlineProperties();
                    xMLStreamWriter2 = xMLStreamWriter;
                    new AtomEntryEntityProducer(inlineProperties).append(xMLStreamWriter2, EntityInfoAggregator.create(entityInfoAggregator.getEntitySet().getRelatedEntitySet(edmNavigationProperty), inlineProperties.getExpandSelectTree()), entryData, false, false);
                }
                xMLStreamWriter2.writeEndElement();
            } catch (ODataApplicationException e) {
                throw new EntityProviderProducerException(EntityProviderException.COMMON, e);
            }
        }
    }

    private void appendAtomEditLink(XMLStreamWriter xMLStreamWriter, EntityInfoAggregator entityInfoAggregator, String str) throws EntityProviderException {
        try {
            xMLStreamWriter.writeStartElement("link");
            xMLStreamWriter.writeAttribute("href", str);
            xMLStreamWriter.writeAttribute("rel", Edm.LINK_REL_EDIT);
            xMLStreamWriter.writeAttribute("title", entityInfoAggregator.getEntityType().getName());
            xMLStreamWriter.writeEndElement();
        } catch (EdmException e) {
            throw new EntityProviderProducerException(e.getMessageReference(), e);
        } catch (XMLStreamException e2) {
            throw new EntityProviderProducerException(EntityProviderException.COMMON, (Throwable) e2);
        }
    }

    private void appendAtomContentLink(XMLStreamWriter xMLStreamWriter, EntityInfoAggregator entityInfoAggregator, Map<String, Object> map, String str) throws EdmException, EntityProviderException {
        String mediaResourceMimeTypeKey;
        try {
            EdmMapping mapping = entityInfoAggregator.getEntityType().getMapping();
            String string = (mapping == null || (mediaResourceMimeTypeKey = mapping.getMediaResourceMimeTypeKey()) == null) ? null : (String) map.get(mediaResourceMimeTypeKey);
            if (string == null) {
                string = ContentType.APPLICATION_OCTET_STREAM.toString();
            }
            xMLStreamWriter.writeStartElement("link");
            xMLStreamWriter.writeAttribute("href", str + "/$value");
            xMLStreamWriter.writeAttribute("rel", Edm.LINK_REL_EDIT_MEDIA);
            xMLStreamWriter.writeAttribute("type", string);
            xMLStreamWriter.writeEndElement();
        } catch (XMLStreamException e) {
            throw new EntityProviderProducerException(EntityProviderException.COMMON, (Throwable) e);
        }
    }

    private void appendAtomContentPart(XMLStreamWriter xMLStreamWriter, EntityInfoAggregator entityInfoAggregator, Map<String, Object> map, String str) throws EdmException, EntityProviderException {
        String str2;
        String string;
        try {
            EdmMapping mapping = entityInfoAggregator.getEntityType().getMapping();
            if (mapping != null) {
                String mediaResourceSourceKey = mapping.getMediaResourceSourceKey();
                str2 = mediaResourceSourceKey != null ? (String) map.get(mediaResourceSourceKey) : null;
                if (str2 == null) {
                    str2 = str + "/$value";
                }
                String mediaResourceMimeTypeKey = mapping.getMediaResourceMimeTypeKey();
                string = mediaResourceMimeTypeKey != null ? (String) map.get(mediaResourceMimeTypeKey) : null;
                if (string == null) {
                    string = ContentType.APPLICATION_OCTET_STREAM.toString();
                }
            } else {
                str2 = str + "/$value";
                string = ContentType.APPLICATION_OCTET_STREAM.toString();
            }
            xMLStreamWriter.writeEmptyElement("content");
            xMLStreamWriter.writeAttribute("type", string);
            xMLStreamWriter.writeAttribute(FormatXml.ATOM_SRC, str2);
        } catch (XMLStreamException e) {
            throw new EntityProviderProducerException(EntityProviderException.COMMON, (Throwable) e);
        }
    }

    private void appendAtomMandatoryParts(XMLStreamWriter xMLStreamWriter, EntityInfoAggregator entityInfoAggregator, Map<String, Object> map, String str) throws EntityProviderException {
        try {
            try {
                xMLStreamWriter.writeStartElement("id");
                String str2 = this.properties.getServiceRoot().toASCIIString() + str;
                this.location = str2;
                xMLStreamWriter.writeCharacters(str2);
                xMLStreamWriter.writeEndElement();
                xMLStreamWriter.writeStartElement("title");
                xMLStreamWriter.writeAttribute("type", "text");
                EntityPropertyInfo targetPathInfo = entityInfoAggregator.getTargetPathInfo(EdmTargetPath.SYNDICATION_TITLE);
                if (targetPathInfo != null) {
                    try {
                        String strValueToString = ((EdmSimpleType) targetPathInfo.getType()).valueToString(map.get(targetPathInfo.getName()), EdmLiteralKind.DEFAULT, targetPathInfo.getFacets());
                        if (strValueToString != null) {
                            xMLStreamWriter.writeCharacters(strValueToString);
                        }
                    } catch (EdmSimpleTypeException e) {
                        throw new EntityProviderProducerException(EdmSimpleTypeException.getMessageReference(e.getMessageReference()).updateContent(e.getMessageReference().getContent(), targetPathInfo.getName()), e);
                    }
                } else {
                    xMLStreamWriter.writeCharacters(entityInfoAggregator.getEntitySetName());
                }
                xMLStreamWriter.writeEndElement();
                xMLStreamWriter.writeStartElement(FormatXml.ATOM_UPDATED);
                xMLStreamWriter.writeCharacters(getUpdatedString(entityInfoAggregator, map));
                xMLStreamWriter.writeEndElement();
            } catch (EdmSimpleTypeException e2) {
                throw new EntityProviderProducerException(e2.getMessageReference(), e2);
            }
        } catch (XMLStreamException e3) {
            throw new EntityProviderProducerException(EntityProviderException.COMMON, (Throwable) e3);
        }
    }

    String getUpdatedString(EntityInfoAggregator entityInfoAggregator, Map<String, Object> map) throws EntityProviderProducerException, EdmSimpleTypeException {
        Object date;
        EdmFacets facets;
        EntityPropertyInfo targetPathInfo = entityInfoAggregator.getTargetPathInfo(EdmTargetPath.SYNDICATION_UPDATED);
        if (targetPathInfo != null) {
            date = map.get(targetPathInfo.getName());
            facets = date != null ? targetPathInfo.getFacets() : null;
        } else {
            date = null;
            facets = null;
        }
        if (date == null) {
            date = new Date();
        }
        try {
            return EdmDateTimeOffset.getInstance().valueToString(date, EdmLiteralKind.DEFAULT, facets);
        } catch (EdmSimpleTypeException e) {
            throw new EntityProviderProducerException(EdmSimpleTypeException.getMessageReference(e.getMessageReference()).updateContent(e.getMessageReference().getContent(), targetPathInfo != null ? targetPathInfo.getName() : null), e);
        }
    }

    private String getTargetPathValue(EntityInfoAggregator entityInfoAggregator, String str, Map<String, Object> map) throws EntityProviderException {
        EntityPropertyInfo targetPathInfo;
        EdmSimpleTypeException e;
        try {
            targetPathInfo = entityInfoAggregator.getTargetPathInfo(str);
            if (targetPathInfo == null) {
                return null;
            }
            try {
                return ((EdmSimpleType) targetPathInfo.getType()).valueToString(map.get(targetPathInfo.getName()), EdmLiteralKind.DEFAULT, targetPathInfo.getFacets());
            } catch (EdmSimpleTypeException e2) {
                e = e2;
                throw new EntityProviderProducerException(EdmSimpleTypeException.getMessageReference(e.getMessageReference()).updateContent(e.getMessageReference().getContent(), targetPathInfo.getName()), e);
            }
        } catch (EdmSimpleTypeException e3) {
            targetPathInfo = null;
            e = e3;
        }
    }

    private void appendAtomOptionalParts(XMLStreamWriter xMLStreamWriter, EntityInfoAggregator entityInfoAggregator, Map<String, Object> map) throws EntityProviderException {
        try {
            String targetPathValue = getTargetPathValue(entityInfoAggregator, EdmTargetPath.SYNDICATION_AUTHOREMAIL, map);
            String targetPathValue2 = getTargetPathValue(entityInfoAggregator, EdmTargetPath.SYNDICATION_AUTHORNAME, map);
            String targetPathValue3 = getTargetPathValue(entityInfoAggregator, EdmTargetPath.SYNDICATION_AUTHORURI, map);
            if (targetPathValue != null || targetPathValue2 != null || targetPathValue3 != null) {
                xMLStreamWriter.writeStartElement(FormatXml.ATOM_AUTHOR);
                appendAtomOptionalPart(xMLStreamWriter, "name", targetPathValue2, false);
                appendAtomOptionalPart(xMLStreamWriter, "email", targetPathValue, false);
                appendAtomOptionalPart(xMLStreamWriter, "uri", targetPathValue3, false);
                xMLStreamWriter.writeEndElement();
            }
            appendAtomOptionalPart(xMLStreamWriter, FormatXml.ATOM_SUMMARY, getTargetPathValue(entityInfoAggregator, EdmTargetPath.SYNDICATION_SUMMARY, map), true);
            String targetPathValue4 = getTargetPathValue(entityInfoAggregator, EdmTargetPath.SYNDICATION_CONTRIBUTORNAME, map);
            String targetPathValue5 = getTargetPathValue(entityInfoAggregator, EdmTargetPath.SYNDICATION_CONTRIBUTOREMAIL, map);
            String targetPathValue6 = getTargetPathValue(entityInfoAggregator, EdmTargetPath.SYNDICATION_CONTRIBUTORURI, map);
            if (targetPathValue5 != null || targetPathValue4 != null || targetPathValue6 != null) {
                xMLStreamWriter.writeStartElement(FormatXml.ATOM_CONTRIBUTOR);
                appendAtomOptionalPart(xMLStreamWriter, "name", targetPathValue4, false);
                appendAtomOptionalPart(xMLStreamWriter, "email", targetPathValue5, false);
                appendAtomOptionalPart(xMLStreamWriter, "uri", targetPathValue6, false);
                xMLStreamWriter.writeEndElement();
            }
            appendAtomOptionalPart(xMLStreamWriter, FormatXml.ATOM_RIGHTS, getTargetPathValue(entityInfoAggregator, EdmTargetPath.SYNDICATION_RIGHTS, map), true);
            appendAtomOptionalPart(xMLStreamWriter, FormatXml.ATOM_PUBLISHED, getTargetPathValue(entityInfoAggregator, EdmTargetPath.SYNDICATION_PUBLISHED, map), false);
            String str = entityInfoAggregator.getEntityType().getNamespace() + Edm.DELIMITER + entityInfoAggregator.getEntityType().getName();
            xMLStreamWriter.writeStartElement(FormatXml.ATOM_CATEGORY);
            xMLStreamWriter.writeAttribute("term", str);
            xMLStreamWriter.writeAttribute("scheme", Edm.NAMESPACE_SCHEME_2007_08);
            xMLStreamWriter.writeEndElement();
        } catch (EdmException e) {
            throw new EntityProviderProducerException(e.getMessageReference(), e);
        } catch (XMLStreamException e2) {
            throw new EntityProviderProducerException(EntityProviderException.COMMON, (Throwable) e2);
        }
    }

    private void appendAtomOptionalPart(XMLStreamWriter xMLStreamWriter, String str, String str2, boolean z) throws EntityProviderException {
        if (str2 != null) {
            try {
                xMLStreamWriter.writeStartElement(str);
                if (z) {
                    xMLStreamWriter.writeAttribute("type", "text");
                }
                xMLStreamWriter.writeCharacters(str2);
                xMLStreamWriter.writeEndElement();
            } catch (XMLStreamException e) {
                throw new EntityProviderProducerException(EntityProviderException.COMMON, (Throwable) e);
            }
        }
    }

    static String createSelfLink(EntityInfoAggregator entityInfoAggregator, Map<String, Object> map, String str) throws EntityProviderException {
        String str2;
        StringBuilder sb = new StringBuilder();
        if (!entityInfoAggregator.isDefaultEntityContainer()) {
            sb.append(Encoder.encode(entityInfoAggregator.getEntityContainerName()));
            sb.append(Edm.DELIMITER);
        }
        sb.append(Encoder.encode(entityInfoAggregator.getEntitySetName()));
        sb.append(Constants.INITIALIZER);
        sb.append(createEntryKey(entityInfoAggregator, map));
        sb.append(Constants.CLOSER);
        if (str == null) {
            str2 = "";
        } else {
            str2 = "/" + str;
        }
        sb.append(str2);
        return sb.toString();
    }

    private static String createEntryKey(EntityInfoAggregator entityInfoAggregator, Map<String, Object> map) throws EntityProviderException {
        List<EntityPropertyInfo> keyPropertyInfos = entityInfoAggregator.getKeyPropertyInfos();
        StringBuilder sb = new StringBuilder();
        for (EntityPropertyInfo entityPropertyInfo : keyPropertyInfos) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            String name = entityPropertyInfo.getName();
            if (keyPropertyInfos.size() > 1) {
                sb.append(Encoder.encode(name));
                sb.append('=');
            }
            try {
                sb.append(Encoder.encode(((EdmSimpleType) entityPropertyInfo.getType()).valueToString(map.get(name), EdmLiteralKind.URI, entityPropertyInfo.getFacets())));
            } catch (EdmSimpleTypeException e) {
                throw new EntityProviderProducerException(EdmSimpleTypeException.getMessageReference(e.getMessageReference()).updateContent(e.getMessageReference().getContent(), name), e);
            }
        }
        return sb.toString();
    }

    private void appendProperties(XMLStreamWriter xMLStreamWriter, EntityInfoAggregator entityInfoAggregator, Map<String, Object> map) throws EntityProviderException {
        try {
            if (this.properties.isDataBasedPropertySerialization()) {
                if (map.isEmpty()) {
                    return;
                }
                xMLStreamWriter.writeStartElement(Edm.NAMESPACE_M_2007_08, "properties");
                for (String str : entityInfoAggregator.getPropertyNames()) {
                    if (map.containsKey(str)) {
                        appendPropertyNameValue(xMLStreamWriter, entityInfoAggregator, map, str);
                    }
                }
                xMLStreamWriter.writeEndElement();
                return;
            }
            List<String> selectedPropertyNames = entityInfoAggregator.getSelectedPropertyNames();
            if (selectedPropertyNames.isEmpty()) {
                return;
            }
            xMLStreamWriter.writeStartElement(Edm.NAMESPACE_M_2007_08, "properties");
            Iterator<String> it2 = selectedPropertyNames.iterator();
            while (it2.hasNext()) {
                appendPropertyNameValue(xMLStreamWriter, entityInfoAggregator, map, it2.next());
            }
            xMLStreamWriter.writeEndElement();
        } catch (XMLStreamException e) {
            throw new EntityProviderProducerException(EntityProviderException.COMMON, (Throwable) e);
        }
    }

    private void appendPropertyNameValue(XMLStreamWriter xMLStreamWriter, EntityInfoAggregator entityInfoAggregator, Map<String, Object> map, String str) throws EntityProviderException {
        EntityPropertyInfo propertyInfo = entityInfoAggregator.getPropertyInfo(str);
        if (isNotMappedViaCustomMapping(propertyInfo)) {
            new XmlPropertyEntityProducer(this.properties).append(xMLStreamWriter, propertyInfo.getName(), propertyInfo, map.get(str));
        }
    }

    private boolean isNotMappedViaCustomMapping(EntityPropertyInfo entityPropertyInfo) {
        EdmCustomizableFeedMappings customMapping = entityPropertyInfo.getCustomMapping();
        if (customMapping == null || customMapping.isFcKeepInContent() == null) {
            return true;
        }
        return customMapping.isFcKeepInContent().booleanValue();
    }

    public String getETag() {
        return this.etag;
    }

    public String getLocation() {
        return this.location;
    }
}
