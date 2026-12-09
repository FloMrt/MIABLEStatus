package org.apache.olingo.odata2.core.ep.producer;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.ODataCallback;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmEntitySet;
import org.apache.olingo.odata2.api.edm.EdmEntityType;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmMapping;
import org.apache.olingo.odata2.api.edm.EdmMultiplicity;
import org.apache.olingo.odata2.api.edm.EdmNavigationProperty;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.ep.EntityProviderWriteProperties;
import org.apache.olingo.odata2.api.ep.callback.OnWriteEntryContent;
import org.apache.olingo.odata2.api.ep.callback.OnWriteFeedContent;
import org.apache.olingo.odata2.api.ep.callback.WriteCallbackContext;
import org.apache.olingo.odata2.api.ep.callback.WriteEntryCallbackContext;
import org.apache.olingo.odata2.api.ep.callback.WriteEntryCallbackResult;
import org.apache.olingo.odata2.api.ep.callback.WriteFeedCallbackContext;
import org.apache.olingo.odata2.api.ep.callback.WriteFeedCallbackResult;
import org.apache.olingo.odata2.api.exception.ODataApplicationException;
import org.apache.olingo.odata2.core.commons.ContentType;
import org.apache.olingo.odata2.core.commons.Encoder;
import org.apache.olingo.odata2.core.ep.EntityProviderProducerException;
import org.apache.olingo.odata2.core.ep.aggregator.EntityInfoAggregator;
import org.apache.olingo.odata2.core.ep.util.FormatJson;
import org.apache.olingo.odata2.core.ep.util.JsonStreamWriter;

/* JADX INFO: loaded from: classes5.dex */
public class JsonEntryEntityProducer {
    private String eTag;
    private JsonStreamWriter jsonStreamWriter;
    private String location;
    private final EntityProviderWriteProperties properties;

    public JsonEntryEntityProducer(EntityProviderWriteProperties entityProviderWriteProperties) throws EntityProviderException {
        this.properties = entityProviderWriteProperties == null ? EntityProviderWriteProperties.serviceRoot(null).build() : entityProviderWriteProperties;
    }

    public void append(Writer writer, EntityInfoAggregator entityInfoAggregator, Map<String, Object> map, boolean z) throws EntityProviderException {
        boolean z2;
        EdmEntityType entityType = entityInfoAggregator.getEntityType();
        try {
            this.jsonStreamWriter = new JsonStreamWriter(writer);
            if (z && !this.properties.isOmitJsonWrapper()) {
                this.jsonStreamWriter.beginObject().name("d");
            }
            this.jsonStreamWriter.beginObject();
            if (!this.properties.isContentOnly() || (this.properties.isContentOnly() && this.properties.isIncludeMetadataInContentOnly())) {
                writeMetadata(entityInfoAggregator, map, entityType);
                z2 = true;
            } else {
                z2 = false;
            }
            writeProperties(entityInfoAggregator, map, entityType, z2);
            if (!this.properties.isContentOnly()) {
                writeNavigationProperties(writer, entityInfoAggregator, map, entityType);
            } else {
                writeAdditonalLinksInContentOnlyCase(entityInfoAggregator);
            }
            this.jsonStreamWriter.endObject();
            if (z && !this.properties.isOmitJsonWrapper()) {
                this.jsonStreamWriter.endObject();
            }
            writer.flush();
        } catch (IOException e) {
            throw new EntityProviderProducerException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
        } catch (EdmException e2) {
            throw new EntityProviderProducerException(e2.getMessageReference(), e2);
        }
    }

    private void writeNavigationProperties(Writer writer, EntityInfoAggregator entityInfoAggregator, Map<String, Object> map, EdmEntityType edmEntityType) throws EdmException, IOException, EntityProviderException {
        JsonEntryEntityProducer jsonEntryEntityProducer;
        Writer writer2;
        EntityInfoAggregator entityInfoAggregator2;
        Map<String, Object> map2;
        EdmEntityType edmEntityType2;
        for (String str : edmEntityType.getNavigationPropertyNames()) {
            if (entityInfoAggregator.getSelectedNavigationPropertyNames().contains(str)) {
                this.jsonStreamWriter.separator();
                this.jsonStreamWriter.name(str);
                if (entityInfoAggregator.getExpandedNavigationPropertyNames().contains(str)) {
                    if (this.properties.getCallbacks() != null && this.properties.getCallbacks().containsKey(str)) {
                        jsonEntryEntityProducer = this;
                        writer2 = writer;
                        entityInfoAggregator2 = entityInfoAggregator;
                        map2 = map;
                        edmEntityType2 = edmEntityType;
                        jsonEntryEntityProducer.writeExpandedNavigationProperty(writer2, entityInfoAggregator2, map2, edmEntityType2, str);
                    } else {
                        jsonEntryEntityProducer = this;
                        writer2 = writer;
                        entityInfoAggregator2 = entityInfoAggregator;
                        map2 = map;
                        edmEntityType2 = edmEntityType;
                        jsonEntryEntityProducer.writeDeferredUri(entityInfoAggregator2, str);
                    }
                } else {
                    jsonEntryEntityProducer = this;
                    writer2 = writer;
                    entityInfoAggregator2 = entityInfoAggregator;
                    map2 = map;
                    edmEntityType2 = edmEntityType;
                    jsonEntryEntityProducer.writeDeferredUri(entityInfoAggregator2, str);
                }
            } else {
                jsonEntryEntityProducer = this;
                writer2 = writer;
                entityInfoAggregator2 = entityInfoAggregator;
                map2 = map;
                edmEntityType2 = edmEntityType;
            }
            this = jsonEntryEntityProducer;
            writer = writer2;
            entityInfoAggregator = entityInfoAggregator2;
            map = map2;
            edmEntityType = edmEntityType2;
        }
    }

    private void writeExpandedNavigationProperty(Writer writer, EntityInfoAggregator entityInfoAggregator, Map<String, Object> map, EdmEntityType edmEntityType, String str) throws EdmException, IOException, EntityProviderException {
        EdmNavigationProperty edmNavigationProperty = (EdmNavigationProperty) edmEntityType.getProperty(str);
        boolean z = edmNavigationProperty.getMultiplicity() == EdmMultiplicity.MANY;
        EdmEntitySet entitySet = entityInfoAggregator.getEntitySet();
        EdmEntitySet relatedEntitySet = entitySet.getRelatedEntitySet(edmNavigationProperty);
        WriteCallbackContext writeFeedCallbackContext = z ? new WriteFeedCallbackContext() : new WriteEntryCallbackContext();
        writeFeedCallbackContext.setSourceEntitySet(entitySet);
        writeFeedCallbackContext.setNavigationProperty(edmNavigationProperty);
        writeFeedCallbackContext.setEntryData(map);
        writeFeedCallbackContext.setCurrentWriteProperties(this.properties);
        writeFeedCallbackContext.setCurrentExpandSelectTreeNode(this.properties.getExpandSelectTree().getLinks().get(str));
        ODataCallback oDataCallback = this.properties.getCallbacks().get(str);
        if (oDataCallback == null) {
            throw new EntityProviderProducerException(EntityProviderException.EXPANDNOTSUPPORTED);
        }
        try {
            if (z) {
                WriteFeedCallbackResult writeFeedCallbackResultRetrieveFeedResult = ((OnWriteFeedContent) oDataCallback).retrieveFeedResult((WriteFeedCallbackContext) writeFeedCallbackContext);
                List<Map<String, Object>> feedData = writeFeedCallbackResultRetrieveFeedResult.getFeedData();
                if (feedData == null) {
                    feedData = new ArrayList<>();
                }
                if (this.properties.isOmitInlineForNullData() && feedData.isEmpty()) {
                    writeDeferredUri(entityInfoAggregator, str);
                    return;
                }
                EntityProviderWriteProperties inlineProperties = writeFeedCallbackResultRetrieveFeedResult.getInlineProperties();
                EntityInfoAggregator entityInfoAggregatorCreate = EntityInfoAggregator.create(relatedEntitySet, inlineProperties.getExpandSelectTree());
                JsonFeedEntityProducer jsonFeedEntityProducer = new JsonFeedEntityProducer(inlineProperties);
                if (this.properties.isResponsePayload()) {
                    jsonFeedEntityProducer.appendAsObject(writer, entityInfoAggregatorCreate, feedData, false);
                    return;
                } else {
                    jsonFeedEntityProducer.appendAsArray(writer, entityInfoAggregatorCreate, feedData);
                    return;
                }
            }
            WriteEntryCallbackResult writeEntryCallbackResultRetrieveEntryResult = ((OnWriteEntryContent) oDataCallback).retrieveEntryResult((WriteEntryCallbackContext) writeFeedCallbackContext);
            Map<String, Object> entryData = writeEntryCallbackResultRetrieveEntryResult.getEntryData();
            if (this.properties.isOmitInlineForNullData() && (entryData == null || entryData.isEmpty())) {
                writeDeferredUri(entityInfoAggregator, str);
            } else if (entryData != null && !entryData.isEmpty()) {
                EntityProviderWriteProperties inlineProperties2 = writeEntryCallbackResultRetrieveEntryResult.getInlineProperties();
                new JsonEntryEntityProducer(inlineProperties2).append(writer, EntityInfoAggregator.create(relatedEntitySet, inlineProperties2.getExpandSelectTree()), entryData, false);
            } else {
                this.jsonStreamWriter.unquotedValue("null");
            }
        } catch (ODataApplicationException e) {
            throw new EntityProviderProducerException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
        }
    }

    private void writeProperties(EntityInfoAggregator entityInfoAggregator, Map<String, Object> map, EdmEntityType edmEntityType, boolean z) throws EdmException, IOException, EntityProviderException {
        boolean zAppendPropertyNameValue = !z;
        for (String str : edmEntityType.getPropertyNames()) {
            if (this.properties.isDataBasedPropertySerialization() && map.containsKey(str)) {
                zAppendPropertyNameValue = appendPropertyNameValue(entityInfoAggregator, map, zAppendPropertyNameValue, str);
            } else if (!this.properties.isDataBasedPropertySerialization() && entityInfoAggregator.getSelectedPropertyNames().contains(str)) {
                zAppendPropertyNameValue = appendPropertyNameValue(entityInfoAggregator, map, zAppendPropertyNameValue, str);
            }
        }
    }

    private boolean appendPropertyNameValue(EntityInfoAggregator entityInfoAggregator, Map<String, Object> map, boolean z, String str) throws EdmException, IOException, EntityProviderException {
        if (z) {
            z = false;
        } else {
            this.jsonStreamWriter.separator();
        }
        this.jsonStreamWriter.name(str);
        JsonPropertyEntityProducer.appendPropertyValue(this.jsonStreamWriter, entityInfoAggregator.getPropertyInfo(str), map.get(str), this.properties.isValidatingFacets(), this.properties.isDataBasedPropertySerialization());
        return z;
    }

    private void writeMetadata(EntityInfoAggregator entityInfoAggregator, Map<String, Object> map, EdmEntityType edmEntityType) throws EdmException, IOException, EntityProviderException {
        String str;
        String string;
        if (this.properties.getServiceRoot() == null) {
            this.location = "";
        } else {
            this.location = this.properties.getServiceRoot().toASCIIString() + AtomEntryEntityProducer.createSelfLink(entityInfoAggregator, map, null);
        }
        this.jsonStreamWriter.name(FormatJson.METADATA);
        this.jsonStreamWriter.beginObject();
        this.jsonStreamWriter.namedStringValue("id", this.location);
        this.jsonStreamWriter.separator();
        this.jsonStreamWriter.namedStringValue("uri", this.location);
        this.jsonStreamWriter.separator();
        this.jsonStreamWriter.namedStringValueRaw("type", edmEntityType.getNamespace() + Edm.DELIMITER + edmEntityType.getName());
        if (!this.properties.isOmitETag()) {
            String strCreateETag = AtomEntryEntityProducer.createETag(entityInfoAggregator, map);
            this.eTag = strCreateETag;
            if (strCreateETag != null) {
                this.jsonStreamWriter.separator();
                this.jsonStreamWriter.namedStringValue("etag", this.eTag);
            }
        }
        if (edmEntityType.hasStream()) {
            this.jsonStreamWriter.separator();
            EdmMapping mapping = entityInfoAggregator.getEntityType().getMapping();
            if (mapping != null) {
                String mediaResourceSourceKey = mapping.getMediaResourceSourceKey();
                str = mediaResourceSourceKey != null ? (String) map.get(mediaResourceSourceKey) : null;
                if (str == null) {
                    str = this.location + "/$value";
                }
                String mediaResourceMimeTypeKey = mapping.getMediaResourceMimeTypeKey();
                string = mediaResourceMimeTypeKey != null ? (String) map.get(mediaResourceMimeTypeKey) : null;
                if (string == null) {
                    string = ContentType.APPLICATION_OCTET_STREAM.toString();
                }
            } else {
                str = this.location + "/$value";
                string = ContentType.APPLICATION_OCTET_STREAM.toString();
            }
            this.jsonStreamWriter.namedStringValueRaw("content_type", string);
            this.jsonStreamWriter.separator();
            this.jsonStreamWriter.namedStringValue(FormatJson.MEDIA_SRC, str);
            this.jsonStreamWriter.separator();
            this.jsonStreamWriter.namedStringValue(FormatJson.EDIT_MEDIA, this.location + "/$value");
        }
        this.jsonStreamWriter.endObject();
    }

    private void writeDeferredUri(EntityInfoAggregator entityInfoAggregator, String str) throws EdmException, IOException, EntityProviderException {
        String strCreateCustomTargetLink;
        this.jsonStreamWriter.beginObject().name(FormatJson.DEFERRED);
        Map<String, Map<String, Object>> additionalLinks = this.properties.getAdditionalLinks();
        Map<String, Object> map = additionalLinks == null ? null : additionalLinks.get(str);
        if (map == null || map.isEmpty()) {
            strCreateCustomTargetLink = this.location + "/" + Encoder.encode(str);
        } else {
            strCreateCustomTargetLink = createCustomTargetLink(entityInfoAggregator, str, map);
        }
        JsonLinkEntityProducer.appendUri(this.jsonStreamWriter, strCreateCustomTargetLink);
        this.jsonStreamWriter.endObject();
    }

    private String createCustomTargetLink(EntityInfoAggregator entityInfoAggregator, String str, Map<String, Object> map) throws EdmException, EntityProviderException {
        EntityInfoAggregator entityInfoAggregatorCreate = EntityInfoAggregator.create(entityInfoAggregator.getEntitySet().getRelatedEntitySet((EdmNavigationProperty) entityInfoAggregator.getEntityType().getProperty(str)));
        StringBuilder sb = new StringBuilder();
        sb.append(this.properties.getServiceRoot() == null ? "" : this.properties.getServiceRoot().toASCIIString());
        sb.append(AtomEntryEntityProducer.createSelfLink(entityInfoAggregatorCreate, map, null));
        return sb.toString();
    }

    private void writeAdditonalLinksInContentOnlyCase(EntityInfoAggregator entityInfoAggregator) throws EdmException, IOException, EntityProviderException {
        Map<String, Map<String, Object>> additionalLinks = this.properties.getAdditionalLinks();
        if (additionalLinks == null || additionalLinks.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Map<String, Object>> entry : additionalLinks.entrySet()) {
            Map<String, Object> value = entry.getValue();
            if (value != null && !value.isEmpty()) {
                String strCreateCustomTargetLink = createCustomTargetLink(entityInfoAggregator, entry.getKey(), value);
                this.jsonStreamWriter.separator();
                this.jsonStreamWriter.name(entry.getKey());
                this.jsonStreamWriter.beginObject().name(FormatJson.DEFERRED);
                JsonLinkEntityProducer.appendUri(this.jsonStreamWriter, strCreateCustomTargetLink);
                this.jsonStreamWriter.endObject();
            }
        }
    }

    public String getETag() {
        return this.eTag;
    }

    public String getLocation() {
        return this.location;
    }
}
