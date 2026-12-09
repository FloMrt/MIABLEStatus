package org.apache.olingo.odata2.core.ep.consumer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.xml.namespace.NamespaceContext;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmFacets;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmMultiplicity;
import org.apache.olingo.odata2.api.edm.EdmNavigationProperty;
import org.apache.olingo.odata2.api.edm.EdmSimpleType;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.ep.EntityProviderReadProperties;
import org.apache.olingo.odata2.api.ep.callback.OnReadInlineContent;
import org.apache.olingo.odata2.api.ep.callback.ReadEntryResult;
import org.apache.olingo.odata2.api.ep.callback.ReadFeedResult;
import org.apache.olingo.odata2.api.ep.entry.ODataEntry;
import org.apache.olingo.odata2.api.ep.feed.ODataFeed;
import org.apache.olingo.odata2.api.exception.ODataApplicationException;
import org.apache.olingo.odata2.api.uri.ExpandSelectTreeNode;
import org.apache.olingo.odata2.core.commons.ContentType;
import org.apache.olingo.odata2.core.ep.aggregator.EntityInfoAggregator;
import org.apache.olingo.odata2.core.ep.aggregator.EntityPropertyInfo;
import org.apache.olingo.odata2.core.ep.aggregator.EntityTypeMapping;
import org.apache.olingo.odata2.core.ep.entry.EntryMetadataImpl;
import org.apache.olingo.odata2.core.ep.entry.MediaMetadataImpl;
import org.apache.olingo.odata2.core.ep.entry.ODataEntryImpl;
import org.apache.olingo.odata2.core.ep.feed.FeedMetadataImpl;
import org.apache.olingo.odata2.core.ep.feed.ODataDeltaFeedImpl;
import org.apache.olingo.odata2.core.ep.util.FormatXml;
import org.apache.olingo.odata2.core.uri.ExpandSelectTreeNodeImpl;

/* JADX INFO: loaded from: classes5.dex */
public class XmlEntryConsumer {
    private String currentHandledStartTagName;
    private EntryMetadataImpl entryMetadata;
    private ExpandSelectTreeNodeImpl expandSelectTree;
    private MediaMetadataImpl mediaMetadata;
    private Map<String, Object> properties;
    private ODataEntryImpl readEntryResult;
    private EntityTypeMapping typeMappings;

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamException */
    public ODataEntry readEntry(XMLStreamReader xMLStreamReader, EntityInfoAggregator entityInfoAggregator, EntityProviderReadProperties entityProviderReadProperties, boolean z) throws EntityProviderException {
        try {
            initialize(entityProviderReadProperties);
            if (z) {
                setETag(xMLStreamReader);
            }
            while (xMLStreamReader.hasNext() && !isEntryEndTag(xMLStreamReader)) {
                xMLStreamReader.nextTag();
                if (xMLStreamReader.isStartElement()) {
                    handleStartedTag(xMLStreamReader, entityInfoAggregator, entityProviderReadProperties);
                }
            }
            return this.readEntryResult;
        } catch (EdmException e) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
        } catch (XMLStreamException e2) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e2.getClass().getSimpleName()), (Throwable) e2);
        }
    }

    private boolean isEntryEndTag(XMLStreamReader xMLStreamReader) {
        return xMLStreamReader.isEndElement() && Edm.NAMESPACE_ATOM_2005.equals(xMLStreamReader.getNamespaceURI()) && FormatXml.ATOM_ENTRY.equals(xMLStreamReader.getLocalName());
    }

    private void initialize(EntityProviderReadProperties entityProviderReadProperties) throws EntityProviderException {
        this.properties = new HashMap();
        this.mediaMetadata = new MediaMetadataImpl();
        this.entryMetadata = new EntryMetadataImpl();
        this.expandSelectTree = new ExpandSelectTreeNodeImpl();
        this.readEntryResult = new ODataEntryImpl(this.properties, this.mediaMetadata, this.entryMetadata, this.expandSelectTree);
        this.typeMappings = EntityTypeMapping.create(entityProviderReadProperties.getTypeMappings());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamException */
    private void handleStartedTag(XMLStreamReader xMLStreamReader, EntityInfoAggregator entityInfoAggregator, EntityProviderReadProperties entityProviderReadProperties) throws XMLStreamException, EdmException, EntityProviderException {
        String localName = xMLStreamReader.getLocalName();
        this.currentHandledStartTagName = localName;
        if ("id".equals(localName)) {
            readId(xMLStreamReader);
            return;
        }
        if (FormatXml.ATOM_ENTRY.equals(this.currentHandledStartTagName)) {
            readEntry(xMLStreamReader);
            return;
        }
        if ("link".equals(this.currentHandledStartTagName)) {
            readLink(xMLStreamReader, entityInfoAggregator, entityProviderReadProperties);
            return;
        }
        if ("content".equals(this.currentHandledStartTagName)) {
            readContent(xMLStreamReader, entityInfoAggregator, entityProviderReadProperties);
            return;
        }
        if ("properties".equals(this.currentHandledStartTagName)) {
            readProperties(xMLStreamReader, entityInfoAggregator, entityProviderReadProperties);
        } else if (!entityProviderReadProperties.getMergeSemantic()) {
            readCustomElement(xMLStreamReader, this.currentHandledStartTagName, entityInfoAggregator, entityProviderReadProperties);
        } else {
            skipStartedTag(xMLStreamReader);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamException */
    private void readCustomElement(XMLStreamReader xMLStreamReader, String str, EntityInfoAggregator entityInfoAggregator, EntityProviderReadProperties entityProviderReadProperties) throws XMLStreamException, EdmException, EntityProviderException {
        EntityPropertyInfo targetPathInfo = entityInfoAggregator.getTargetPathInfo(str);
        NamespaceContext namespaceContext = xMLStreamReader.getNamespaceContext();
        if (!Edm.NAMESPACE_ATOM_2005.equals(xMLStreamReader.getName().getNamespaceURI())) {
            if (targetPathInfo != null) {
                String fcNsPrefix = targetPathInfo.getCustomMapping().getFcNsPrefix();
                String fcNsUri = targetPathInfo.getCustomMapping().getFcNsUri();
                if (fcNsPrefix != null && fcNsUri != null) {
                    String prefix = namespaceContext.getPrefix(fcNsUri);
                    if (fcNsUri.equals(xMLStreamReader.getNamespaceURI(fcNsPrefix)) && fcNsPrefix.equals(prefix)) {
                        xMLStreamReader.require(1, fcNsUri, str);
                        String elementText = xMLStreamReader.getElementText();
                        xMLStreamReader.require(2, fcNsUri, str);
                        EntityPropertyInfo validatedPropertyInfo = getValidatedPropertyInfo(entityInfoAggregator, str);
                        Class<?> mappingClass = this.typeMappings.getMappingClass(validatedPropertyInfo.getName());
                        EdmSimpleType edmSimpleType = (EdmSimpleType) validatedPropertyInfo.getType();
                        EdmLiteralKind edmLiteralKind = EdmLiteralKind.DEFAULT;
                        EdmFacets facets = (entityProviderReadProperties == null || entityProviderReadProperties.isValidatingFacets()) ? validatedPropertyInfo.getFacets() : null;
                        if (mappingClass == null) {
                            mappingClass = edmSimpleType.getDefaultType();
                        }
                        this.properties.put(str, edmSimpleType.valueOfString(elementText, edmLiteralKind, facets, mappingClass));
                        return;
                    }
                }
            } else {
                throw new EntityProviderException(EntityProviderException.INVALID_PROPERTY.addContent(str));
            }
        }
        skipStartedTag(xMLStreamReader);
    }

    private void skipStartedTag(XMLStreamReader xMLStreamReader) throws XMLStreamException {
        String localName = xMLStreamReader.getLocalName();
        int i = 1;
        while (i > 0 && xMLStreamReader.hasNext()) {
            xMLStreamReader.next();
            if (xMLStreamReader.hasName() && localName.equals(xMLStreamReader.getLocalName())) {
                if (xMLStreamReader.isEndElement()) {
                    i--;
                } else if (xMLStreamReader.isStartElement()) {
                    i++;
                }
            }
        }
    }

    private void readEntry(XMLStreamReader xMLStreamReader) throws XMLStreamException, EntityProviderException {
        xMLStreamReader.require(1, Edm.NAMESPACE_ATOM_2005, FormatXml.ATOM_ENTRY);
        setETag(xMLStreamReader);
    }

    private void setETag(XMLStreamReader xMLStreamReader) {
        this.entryMetadata.setEtag(xMLStreamReader.getAttributeValue(Edm.NAMESPACE_M_2007_08, "etag"));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamException */
    private void readLink(XMLStreamReader xMLStreamReader, EntityInfoAggregator entityInfoAggregator, EntityProviderReadProperties entityProviderReadProperties) throws XMLStreamException, EdmException, EntityProviderException {
        xMLStreamReader.require(1, Edm.NAMESPACE_ATOM_2005, "link");
        String attributeValue = xMLStreamReader.getAttributeValue((String) null, "rel");
        String attributeValue2 = xMLStreamReader.getAttributeValue((String) null, "href");
        String attributeValue3 = xMLStreamReader.getAttributeValue((String) null, "type");
        String attributeValue4 = xMLStreamReader.getAttributeValue(Edm.NAMESPACE_M_2007_08, "etag");
        xMLStreamReader.require(1, Edm.NAMESPACE_ATOM_2005, "link");
        xMLStreamReader.nextTag();
        if (attributeValue == null || attributeValue2 == null) {
            throw new EntityProviderException(EntityProviderException.MISSING_ATTRIBUTE.addContent("href' and/or 'rel").addContent("link"));
        }
        if (attributeValue.startsWith(Edm.NAMESPACE_REL_2007_08)) {
            this.entryMetadata.putAssociationUri(attributeValue.substring(62), attributeValue2);
        } else if (attributeValue.equals(Edm.LINK_REL_EDIT_MEDIA)) {
            this.mediaMetadata.setEditLink(attributeValue2);
            this.mediaMetadata.setEtag(attributeValue4);
        }
        if (xMLStreamReader.isEndElement() || attributeValue == null || !attributeValue.startsWith(Edm.NAMESPACE_REL_2007_08)) {
            return;
        }
        readInlineContent(xMLStreamReader, entityInfoAggregator, entityProviderReadProperties, attributeValue3, attributeValue);
    }

    private void readInlineContent(XMLStreamReader xMLStreamReader, EntityInfoAggregator entityInfoAggregator, EntityProviderReadProperties entityProviderReadProperties, String str, String str2) throws XMLStreamException, EdmException, EntityProviderException {
        String strSubstring = str2.substring(62);
        EdmNavigationProperty edmNavigationProperty = (EdmNavigationProperty) entityInfoAggregator.getEntityType().getProperty(strSubstring);
        EntityInfoAggregator entityInfoAggregatorCreate = EntityInfoAggregator.create(entityInfoAggregator.getEntitySet().getRelatedEntitySet(edmNavigationProperty));
        EntityProviderReadProperties entityProviderReadPropertiesCreateInlineProperties = createInlineProperties(entityProviderReadProperties, edmNavigationProperty);
        boolean zIsInlineFeedValidated = isInlineFeedValidated(xMLStreamReader, entityInfoAggregator, str, edmNavigationProperty);
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (!xMLStreamReader.isEndElement() || !Edm.NAMESPACE_M_2007_08.equals(xMLStreamReader.getNamespaceURI()) || !FormatXml.M_INLINE.equals(xMLStreamReader.getLocalName())) {
                XmlEntryConsumer xmlEntryConsumer = this;
                EntityProviderReadProperties entityProviderReadProperties2 = entityProviderReadProperties;
                if (xMLStreamReader.isStartElement() && Edm.NAMESPACE_ATOM_2005.equals(xMLStreamReader.getNamespaceURI()) && FormatXml.ATOM_ENTRY.equals(xMLStreamReader.getLocalName())) {
                    arrayList.add(new XmlEntryConsumer().readEntry(xMLStreamReader, entityInfoAggregatorCreate, entityProviderReadPropertiesCreateInlineProperties, true));
                }
                xMLStreamReader.next();
                this = xmlEntryConsumer;
                entityProviderReadProperties = entityProviderReadProperties2;
            } else {
                this.updateExpandSelectTree(strSubstring, arrayList);
                this.updateReadProperties(entityProviderReadProperties, strSubstring, edmNavigationProperty, zIsInlineFeedValidated, arrayList);
                xMLStreamReader.require(2, Edm.NAMESPACE_M_2007_08, FormatXml.M_INLINE);
                return;
            }
        }
    }

    private void updateReadProperties(EntityProviderReadProperties entityProviderReadProperties, String str, EdmNavigationProperty edmNavigationProperty, boolean z, List<ODataEntry> list) throws EntityProviderException {
        Object objExtractODataEntity = extractODataEntity(z, list);
        OnReadInlineContent callback = entityProviderReadProperties.getCallback();
        if (callback == null) {
            this.readEntryResult.setContainsInlineEntry(true);
            this.properties.put(str, objExtractODataEntity);
        } else {
            doCallback(entityProviderReadProperties, edmNavigationProperty, callback, z, objExtractODataEntity);
        }
    }

    private void updateExpandSelectTree(String str, List<ODataEntry> list) throws EntityProviderException {
        this.expandSelectTree.setExpanded();
        this.expandSelectTree.putLink(str, getExpandSelectTreeNode(list));
    }

    private ExpandSelectTreeNodeImpl getExpandSelectTreeNode(List<ODataEntry> list) throws EntityProviderException {
        if (list.isEmpty()) {
            return new ExpandSelectTreeNodeImpl();
        }
        ExpandSelectTreeNode expandSelectTree = list.get(0).getExpandSelectTree();
        if (expandSelectTree instanceof ExpandSelectTreeNodeImpl) {
            return (ExpandSelectTreeNodeImpl) expandSelectTree;
        }
        throw new EntityProviderException(EntityProviderException.ILLEGAL_ARGUMENT.addContent("Unsupported implementation for " + ExpandSelectTreeNode.class + " found."));
    }

    private Object extractODataEntity(boolean z, List<ODataEntry> list) {
        if (z) {
            return new ODataDeltaFeedImpl(list, new FeedMetadataImpl());
        }
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    private void doCallback(EntityProviderReadProperties entityProviderReadProperties, EdmNavigationProperty edmNavigationProperty, OnReadInlineContent onReadInlineContent, boolean z, Object obj) throws EntityProviderException {
        try {
            if (z) {
                onReadInlineContent.handleReadFeed(new ReadFeedResult(entityProviderReadProperties, edmNavigationProperty, (ODataFeed) obj, this.entryMetadata.getId()));
            } else {
                onReadInlineContent.handleReadEntry(new ReadEntryResult(entityProviderReadProperties, edmNavigationProperty, (ODataEntry) obj, this.entryMetadata.getId()));
            }
        } catch (ODataApplicationException e) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
        }
    }

    private EntityProviderReadProperties createInlineProperties(EntityProviderReadProperties entityProviderReadProperties, EdmNavigationProperty edmNavigationProperty) throws EntityProviderException {
        OnReadInlineContent callback = entityProviderReadProperties.getCallback();
        EntityProviderReadProperties entityProviderReadPropertiesBuild = EntityProviderReadProperties.initFrom(entityProviderReadProperties).build();
        if (callback == null) {
            return entityProviderReadPropertiesBuild;
        }
        try {
            return callback.receiveReadProperties(entityProviderReadPropertiesBuild, edmNavigationProperty);
        } catch (ODataApplicationException e) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamException */
    private boolean isInlineFeedValidated(XMLStreamReader xMLStreamReader, EntityInfoAggregator entityInfoAggregator, String str, EdmNavigationProperty edmNavigationProperty) throws EdmException, EntityProviderException {
        try {
            xMLStreamReader.require(1, Edm.NAMESPACE_M_2007_08, FormatXml.M_INLINE);
            ContentType contentType = ContentType.parse(str);
            if (contentType == null) {
                throw new EntityProviderException(EntityProviderException.INVALID_INLINE_CONTENT.addContent("xml data"));
            }
            int i = AnonymousClass1.$SwitchMap$org$apache$olingo$odata2$api$edm$EdmMultiplicity[edmNavigationProperty.getMultiplicity().ordinal()];
            if (i == 1) {
                validateFeedTags(xMLStreamReader, contentType);
                return true;
            }
            if (i != 2 && i != 3) {
                return false;
            }
            validateEntryTags(xMLStreamReader, contentType);
            return false;
        } catch (XMLStreamException e) {
            throw new EntityProviderException(EntityProviderException.INVALID_INLINE_CONTENT.addContent("xml data"), (Throwable) e);
        }
    }

    /* JADX INFO: renamed from: org.apache.olingo.odata2.core.ep.consumer.XmlEntryConsumer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$olingo$odata2$api$edm$EdmMultiplicity;

        static {
            int[] iArr = new int[EdmMultiplicity.values().length];
            $SwitchMap$org$apache$olingo$odata2$api$edm$EdmMultiplicity = iArr;
            try {
                iArr[EdmMultiplicity.MANY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmMultiplicity[EdmMultiplicity.ONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$olingo$odata2$api$edm$EdmMultiplicity[EdmMultiplicity.ZERO_TO_ONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void validateEntryTags(XMLStreamReader xMLStreamReader, ContentType contentType) throws XMLStreamException, EntityProviderException {
        if (FormatXml.ATOM_ENTRY.equals(contentType.getParameters().get("type"))) {
            if (1 == xMLStreamReader.nextTag()) {
                xMLStreamReader.require(1, Edm.NAMESPACE_ATOM_2005, FormatXml.ATOM_ENTRY);
                return;
            } else {
                xMLStreamReader.require(2, Edm.NAMESPACE_M_2007_08, FormatXml.M_INLINE);
                return;
            }
        }
        throw new EntityProviderException(EntityProviderException.INVALID_INLINE_CONTENT.addContent(FormatXml.ATOM_ENTRY));
    }

    private void validateFeedTags(XMLStreamReader xMLStreamReader, ContentType contentType) throws XMLStreamException, EntityProviderException {
        if (FormatXml.ATOM_FEED.equals(contentType.getParameters().get("type"))) {
            if (1 == xMLStreamReader.nextTag()) {
                xMLStreamReader.require(1, Edm.NAMESPACE_ATOM_2005, FormatXml.ATOM_FEED);
                return;
            } else {
                xMLStreamReader.require(2, Edm.NAMESPACE_M_2007_08, FormatXml.M_INLINE);
                return;
            }
        }
        throw new EntityProviderException(EntityProviderException.INVALID_INLINE_CONTENT.addContent(FormatXml.ATOM_FEED));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamException */
    private void readContent(XMLStreamReader xMLStreamReader, EntityInfoAggregator entityInfoAggregator, EntityProviderReadProperties entityProviderReadProperties) throws XMLStreamException, EdmException, EntityProviderException {
        xMLStreamReader.require(1, Edm.NAMESPACE_ATOM_2005, "content");
        String attributeValue = xMLStreamReader.getAttributeValue((String) null, "type");
        String attributeValue2 = xMLStreamReader.getAttributeValue((String) null, FormatXml.ATOM_SRC);
        xMLStreamReader.nextTag();
        if (xMLStreamReader.isStartElement() && xMLStreamReader.getLocalName().equals("properties")) {
            readProperties(xMLStreamReader, entityInfoAggregator, entityProviderReadProperties);
        } else if (xMLStreamReader.isEndElement()) {
            xMLStreamReader.require(2, Edm.NAMESPACE_ATOM_2005, "content");
        } else {
            throw new EntityProviderException(EntityProviderException.INVALID_STATE.addContent("Expected closing 'content' or starting 'properties' but found '" + xMLStreamReader.getLocalName() + "'."));
        }
        this.mediaMetadata.setContentType(attributeValue);
        this.mediaMetadata.setSourceLink(attributeValue2);
    }

    private void readId(XMLStreamReader xMLStreamReader) throws XMLStreamException, EntityProviderException {
        xMLStreamReader.require(1, Edm.NAMESPACE_ATOM_2005, "id");
        this.entryMetadata.setId(xMLStreamReader.getElementText());
        xMLStreamReader.require(2, Edm.NAMESPACE_ATOM_2005, "id");
    }

    private void readProperties(XMLStreamReader xMLStreamReader, EntityInfoAggregator entityInfoAggregator, EntityProviderReadProperties entityProviderReadProperties) throws XMLStreamException, EdmException, EntityProviderException {
        EntityProviderReadProperties entityProviderReadProperties2;
        XMLStreamReader xMLStreamReader2;
        boolean z = true;
        xMLStreamReader.require(1, Edm.NAMESPACE_M_2007_08, "properties");
        if (entityInfoAggregator.getEntityType().hasStream()) {
            checkCurrentHandledStartTag("properties");
        } else {
            checkCurrentHandledStartTag("content");
        }
        XmlPropertyConsumer xmlPropertyConsumer = new XmlPropertyConsumer();
        xMLStreamReader.next();
        String str = null;
        while (z) {
            if (xMLStreamReader.isStartElement() && str == null) {
                String localName = xMLStreamReader.getLocalName();
                if (!isEdmNamespaceProperty(xMLStreamReader)) {
                    entityProviderReadProperties2 = entityProviderReadProperties;
                    xMLStreamReader2 = xMLStreamReader;
                    str = localName;
                } else {
                    if (this.properties.containsKey(localName)) {
                        throw new EntityProviderException(EntityProviderException.DOUBLE_PROPERTY.addContent(localName));
                    }
                    XMLStreamReader xMLStreamReader3 = xMLStreamReader;
                    entityProviderReadProperties2 = entityProviderReadProperties;
                    xMLStreamReader2 = xMLStreamReader3;
                    this.properties.put(localName, xmlPropertyConsumer.readStartedElement(xMLStreamReader3, localName, getValidatedPropertyInfo(entityInfoAggregator, localName), this.typeMappings, entityProviderReadProperties2));
                    str = null;
                }
            } else {
                entityProviderReadProperties2 = entityProviderReadProperties;
                xMLStreamReader2 = xMLStreamReader;
                if (xMLStreamReader2.isEndElement()) {
                    if (xMLStreamReader2.getLocalName().equals(str)) {
                        str = null;
                    } else if (Edm.NAMESPACE_M_2007_08.equals(xMLStreamReader2.getNamespaceURI()) && "properties".equals(xMLStreamReader2.getLocalName())) {
                        z = false;
                    }
                }
            }
            xMLStreamReader2.next();
            xMLStreamReader = xMLStreamReader2;
            entityProviderReadProperties = entityProviderReadProperties2;
        }
    }

    private void checkCurrentHandledStartTag(String str) throws EntityProviderException {
        String str2 = this.currentHandledStartTagName;
        if (str2 == null) {
            throw new EntityProviderException(EntityProviderException.INVALID_STATE.addContent("No current handled start tag name set."));
        }
        if (!str2.equals(str)) {
            throw new EntityProviderException(EntityProviderException.INVALID_PARENT_TAG.addContent(str).addContent(this.currentHandledStartTagName));
        }
    }

    private boolean isEdmNamespaceProperty(XMLStreamReader xMLStreamReader) throws EntityProviderException {
        String namespaceURI = xMLStreamReader.getNamespaceURI();
        if (namespaceURI == null) {
            throw new EntityProviderException(EntityProviderException.INVALID_NAMESPACE.addContent(xMLStreamReader.getLocalName()));
        }
        return Edm.NAMESPACE_D_2007_08.equals(namespaceURI);
    }

    private EntityPropertyInfo getValidatedPropertyInfo(EntityInfoAggregator entityInfoAggregator, String str) throws EntityProviderException {
        EntityPropertyInfo propertyInfo = entityInfoAggregator.getPropertyInfo(str);
        if (propertyInfo != null) {
            return propertyInfo;
        }
        throw new EntityProviderException(EntityProviderException.INVALID_PROPERTY.addContent(str));
    }
}
