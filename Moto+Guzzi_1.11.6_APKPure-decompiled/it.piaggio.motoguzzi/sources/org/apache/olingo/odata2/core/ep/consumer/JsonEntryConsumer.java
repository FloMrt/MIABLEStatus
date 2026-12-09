package org.apache.olingo.odata2.core.ep.consumer;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmMultiplicity;
import org.apache.olingo.odata2.api.edm.EdmNavigationProperty;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeException;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.ep.EntityProviderReadProperties;
import org.apache.olingo.odata2.api.ep.callback.OnReadInlineContent;
import org.apache.olingo.odata2.api.ep.callback.ReadEntryResult;
import org.apache.olingo.odata2.api.ep.callback.ReadFeedResult;
import org.apache.olingo.odata2.api.ep.entry.ODataEntry;
import org.apache.olingo.odata2.api.ep.feed.ODataFeed;
import org.apache.olingo.odata2.api.exception.ODataApplicationException;
import org.apache.olingo.odata2.core.edm.EdmDateTimeOffset;
import org.apache.olingo.odata2.core.ep.aggregator.EntityInfoAggregator;
import org.apache.olingo.odata2.core.ep.aggregator.EntityPropertyInfo;
import org.apache.olingo.odata2.core.ep.aggregator.NavigationPropertyInfo;
import org.apache.olingo.odata2.core.ep.entry.DeletedEntryMetadataImpl;
import org.apache.olingo.odata2.core.ep.entry.EntryMetadataImpl;
import org.apache.olingo.odata2.core.ep.entry.MediaMetadataImpl;
import org.apache.olingo.odata2.core.ep.entry.ODataEntryImpl;
import org.apache.olingo.odata2.core.ep.feed.JsonFeedEntry;
import org.apache.olingo.odata2.core.ep.util.FormatJson;
import org.apache.olingo.odata2.core.uri.ExpandSelectTreeNodeImpl;

/* JADX INFO: loaded from: classes5.dex */
public class JsonEntryConsumer {
    private final EntityInfoAggregator eia;
    private EntryMetadataImpl entryMetadata;
    private ExpandSelectTreeNodeImpl expandSelectTree;
    private MediaMetadataImpl mediaMetadata;
    private Map<String, Object> properties;
    private final EntityProviderReadProperties readProperties;
    private final JsonReader reader;
    private DeletedEntryMetadataImpl resultDeletedEntry;
    private ODataEntryImpl resultEntry;
    private final Map<String, Object> typeMappings;

    public JsonEntryConsumer(JsonReader jsonReader, EntityInfoAggregator entityInfoAggregator, EntityProviderReadProperties entityProviderReadProperties) {
        this.typeMappings = entityProviderReadProperties.getTypeMappings();
        this.eia = entityInfoAggregator;
        this.readProperties = entityProviderReadProperties;
        this.reader = jsonReader;
    }

    public ODataEntry readSingleEntry() throws EntityProviderException {
        try {
            this.reader.beginObject();
            String strNextName = this.reader.nextName();
            if ("d".equals(strNextName)) {
                this.reader.beginObject();
                readEntryContent();
                this.reader.endObject();
            } else {
                handleName(strNextName);
                readEntryContent();
            }
            this.reader.endObject();
            if (this.reader.peek() != JsonToken.END_DOCUMENT) {
                throw new EntityProviderException(EntityProviderException.END_DOCUMENT_EXPECTED.addContent(this.reader.peek().toString()));
            }
            return this.resultEntry;
        } catch (IOException e) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
        } catch (IllegalStateException e2) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e2.getClass().getSimpleName()), e2);
        } catch (EdmException e3) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e3.getClass().getSimpleName()), e3);
        }
    }

    public JsonFeedEntry readFeedEntry() throws EdmException, IOException, EntityProviderException {
        this.reader.beginObject();
        readEntryContent();
        this.reader.endObject();
        if (this.resultDeletedEntry == null) {
            return new JsonFeedEntry(this.resultEntry);
        }
        return new JsonFeedEntry(this.resultDeletedEntry);
    }

    private void readEntryContent() throws EdmException, IOException, EntityProviderException {
        while (this.reader.hasNext()) {
            handleName(this.reader.nextName());
        }
    }

    private void ensureODataEntryExists() {
        if (this.resultEntry == null) {
            this.properties = new HashMap();
            this.mediaMetadata = new MediaMetadataImpl();
            this.entryMetadata = new EntryMetadataImpl();
            this.expandSelectTree = new ExpandSelectTreeNodeImpl();
            this.resultEntry = new ODataEntryImpl(this.properties, this.mediaMetadata, this.entryMetadata, this.expandSelectTree);
        }
    }

    private void ensureDeletedEntryMetadataExists() {
        if (this.resultDeletedEntry == null) {
            this.resultDeletedEntry = new DeletedEntryMetadataImpl();
        }
    }

    private void handleName(String str) throws EdmException, IOException, EntityProviderException {
        if (FormatJson.METADATA.equals(str)) {
            ensureODataEntryExists();
            readMetadata();
            validateMetadata();
        } else {
            if (FormatJson.ODATA_CONTEXT.equals(str)) {
                readODataContext();
                return;
            }
            ensureODataEntryExists();
            EntityPropertyInfo propertyInfo = this.eia.getPropertyInfo(str);
            if (propertyInfo != null) {
                Object propertyValue = new JsonPropertyConsumer().readPropertyValue(this.reader, propertyInfo, this.typeMappings.get(str), this.readProperties);
                if (this.properties.containsKey(str)) {
                    throw new EntityProviderException(EntityProviderException.DOUBLE_PROPERTY.addContent(str));
                }
                this.properties.put(str, propertyValue);
                return;
            }
            readNavigationProperty(str);
        }
    }

    private void readODataContext() throws IOException, EntityProviderException {
        String strNextString = this.reader.nextString();
        if (strNextString == null) {
            throw new EntityProviderException(EntityProviderException.MISSING_ATTRIBUTE.addContent(FormatJson.ODATA_CONTEXT).addContent(FormatJson.RESULTS));
        }
        if (strNextString.startsWith(FormatJson.DELTA_CONTEXT_PREFIX) && strNextString.endsWith(FormatJson.DELTA_CONTEXT_POSTFIX)) {
            while (this.reader.hasNext()) {
                ensureDeletedEntryMetadataExists();
                String strNextName = this.reader.nextName();
                String strNextString2 = this.reader.nextString();
                if ("id".equals(strNextName)) {
                    this.resultDeletedEntry.setUri(strNextString2);
                } else if ("when".equals(strNextName)) {
                    this.resultDeletedEntry.setWhen(parseWhen(strNextString2));
                }
            }
        }
    }

    private Date parseWhen(String str) throws EntityProviderException {
        try {
            return (Date) EdmDateTimeOffset.getInstance().valueOfString(str, EdmLiteralKind.JSON, null, Date.class);
        } catch (EdmSimpleTypeException unused) {
            throw new EntityProviderException(EntityProviderException.INVALID_DELETED_ENTRY_METADATA.addContent("Unparsable format for when field value."));
        }
    }

    private void readMetadata() throws EdmException, IOException, EntityProviderException {
        this.reader.beginObject();
        while (this.reader.hasNext()) {
            String strNextName = this.reader.nextName();
            if ("properties".equals(strNextName)) {
                this.reader.skipValue();
            } else {
                String strNextString = this.reader.nextString();
                if ("id".equals(strNextName)) {
                    this.entryMetadata.setId(strNextString);
                } else if ("uri".equals(strNextName)) {
                    this.entryMetadata.setUri(strNextString);
                } else if ("type".equals(strNextName)) {
                    String str = this.eia.getEntityType().getNamespace() + Edm.DELIMITER + this.eia.getEntityType().getName();
                    if (!str.equals(strNextString)) {
                        throw new EntityProviderException(EntityProviderException.INVALID_ENTITYTYPE.addContent(str).addContent(strNextString));
                    }
                } else if ("etag".equals(strNextName)) {
                    this.entryMetadata.setEtag(strNextString);
                } else if (FormatJson.EDIT_MEDIA.equals(strNextName)) {
                    this.mediaMetadata.setEditLink(strNextString);
                } else if (FormatJson.MEDIA_SRC.equals(strNextName)) {
                    this.mediaMetadata.setSourceLink(strNextString);
                } else if (FormatJson.MEDIA_ETAG.equals(strNextName)) {
                    this.mediaMetadata.setEtag(strNextString);
                } else if ("content_type".equals(strNextName)) {
                    this.mediaMetadata.setContentType(strNextString);
                } else {
                    throw new EntityProviderException(EntityProviderException.INVALID_CONTENT.addContent(strNextName).addContent(FormatJson.METADATA));
                }
            }
        }
        this.reader.endObject();
    }

    private void validateMetadata() throws EdmException, EntityProviderException {
        if (this.eia.getEntityType().hasStream()) {
            if (this.mediaMetadata.getSourceLink() == null) {
                throw new EntityProviderException(EntityProviderException.MISSING_ATTRIBUTE.addContent(FormatJson.MEDIA_SRC).addContent(FormatJson.METADATA));
            }
            if (this.mediaMetadata.getContentType() == null) {
                throw new EntityProviderException(EntityProviderException.MISSING_ATTRIBUTE.addContent("content_type").addContent(FormatJson.METADATA));
            }
            return;
        }
        if (this.mediaMetadata.getContentType() != null || this.mediaMetadata.getEditLink() != null || this.mediaMetadata.getEtag() != null || this.mediaMetadata.getSourceLink() != null) {
            throw new EntityProviderException(EntityProviderException.MEDIA_DATA_NOT_INITIAL);
        }
    }

    private void readNavigationProperty(String str) throws EdmException, IOException, EntityProviderException {
        EntityProviderReadProperties entityProviderReadPropertiesReceiveReadProperties;
        EntityProviderReadProperties entityProviderReadPropertiesReceiveReadProperties2;
        NavigationPropertyInfo navigationPropertyInfo = this.eia.getNavigationPropertyInfo(str);
        if (navigationPropertyInfo == null) {
            throw new EntityProviderException(EntityProviderException.ILLEGAL_ARGUMENT.addContent(str));
        }
        JsonToken jsonTokenPeek = this.reader.peek();
        if (jsonTokenPeek == JsonToken.BEGIN_OBJECT) {
            this.reader.beginObject();
            String strNextName = this.reader.nextName();
            if (FormatJson.DEFERRED.equals(strNextName)) {
                this.reader.beginObject();
                String strNextName2 = this.reader.nextName();
                if ("uri".equals(strNextName2)) {
                    this.entryMetadata.putAssociationUri(navigationPropertyInfo.getName(), this.reader.nextString());
                    this.reader.endObject();
                } else {
                    throw new EntityProviderException(EntityProviderException.ILLEGAL_ARGUMENT.addContent(strNextName2));
                }
            } else {
                EdmNavigationProperty edmNavigationProperty = (EdmNavigationProperty) this.eia.getEntityType().getProperty(str);
                EntityInfoAggregator entityInfoAggregatorCreate = EntityInfoAggregator.create(this.eia.getEntitySet().getRelatedEntitySet(edmNavigationProperty));
                OnReadInlineContent callback = this.readProperties.getCallback();
                try {
                    if (callback == null) {
                        entityProviderReadPropertiesReceiveReadProperties2 = EntityProviderReadProperties.init().mergeSemantic(this.readProperties.getMergeSemantic()).isValidatingFacets(this.readProperties.isValidatingFacets()).build();
                    } else {
                        entityProviderReadPropertiesReceiveReadProperties2 = callback.receiveReadProperties(this.readProperties, edmNavigationProperty);
                    }
                    if (edmNavigationProperty.getMultiplicity() == EdmMultiplicity.MANY) {
                        ODataFeed startedInlineFeed = new JsonFeedConsumer(this.reader, entityInfoAggregatorCreate, entityProviderReadPropertiesReceiveReadProperties2).readStartedInlineFeed(strNextName);
                        updateExpandSelectTree(str, startedInlineFeed);
                        if (callback == null) {
                            this.properties.put(str, startedInlineFeed);
                            this.resultEntry.setContainsInlineEntry(true);
                        } else {
                            callback.handleReadFeed(new ReadFeedResult(entityProviderReadPropertiesReceiveReadProperties2, edmNavigationProperty, startedInlineFeed, this.entryMetadata.getId()));
                        }
                    } else {
                        ODataEntry inlineEntry = new JsonEntryConsumer(this.reader, entityInfoAggregatorCreate, entityProviderReadPropertiesReceiveReadProperties2).readInlineEntry(strNextName);
                        updateExpandSelectTree(str, inlineEntry);
                        if (callback == null) {
                            this.properties.put(str, inlineEntry);
                            this.resultEntry.setContainsInlineEntry(true);
                        } else {
                            callback.handleReadEntry(new ReadEntryResult(entityProviderReadPropertiesReceiveReadProperties2, edmNavigationProperty, inlineEntry, this.entryMetadata.getId()));
                        }
                    }
                } catch (ODataApplicationException e) {
                    throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
                }
            }
            this.reader.endObject();
            return;
        }
        if (jsonTokenPeek == JsonToken.NULL) {
            this.reader.nextNull();
            return;
        }
        EdmNavigationProperty edmNavigationProperty2 = (EdmNavigationProperty) this.eia.getEntityType().getProperty(str);
        EntityInfoAggregator entityInfoAggregatorCreate2 = EntityInfoAggregator.create(this.eia.getEntitySet().getRelatedEntitySet(edmNavigationProperty2));
        OnReadInlineContent callback2 = this.readProperties.getCallback();
        if (callback2 == null) {
            entityProviderReadPropertiesReceiveReadProperties = EntityProviderReadProperties.init().mergeSemantic(this.readProperties.getMergeSemantic()).isValidatingFacets(this.readProperties.isValidatingFacets()).build();
        } else {
            try {
                entityProviderReadPropertiesReceiveReadProperties = callback2.receiveReadProperties(this.readProperties, edmNavigationProperty2);
            } catch (ODataApplicationException e2) {
                throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e2.getClass().getSimpleName()), e2);
            }
        }
        ODataFeed inlineFeedStandalone = new JsonFeedConsumer(this.reader, entityInfoAggregatorCreate2, entityProviderReadPropertiesReceiveReadProperties).readInlineFeedStandalone();
        updateExpandSelectTree(str, inlineFeedStandalone);
        if (callback2 == null) {
            this.properties.put(str, inlineFeedStandalone);
            this.resultEntry.setContainsInlineEntry(true);
        } else {
            try {
                callback2.handleReadFeed(new ReadFeedResult(entityProviderReadPropertiesReceiveReadProperties, edmNavigationProperty2, inlineFeedStandalone, this.entryMetadata.getId()));
            } catch (ODataApplicationException e3) {
                throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e3.getClass().getSimpleName()), e3);
            }
        }
    }

    private void updateExpandSelectTree(String str, ODataFeed oDataFeed) {
        List<ODataEntry> entries = oDataFeed.getEntries();
        if (!entries.isEmpty()) {
            updateExpandSelectTree(str, entries.get(0));
            return;
        }
        this.expandSelectTree.setExpanded();
        this.expandSelectTree.setExplicitlySelected();
        this.expandSelectTree.putLink(str, new ExpandSelectTreeNodeImpl());
    }

    private void updateExpandSelectTree(String str, ODataEntry oDataEntry) {
        this.expandSelectTree.setExpanded();
        this.expandSelectTree.setExplicitlySelected();
        this.expandSelectTree.putLink(str, (ExpandSelectTreeNodeImpl) oDataEntry.getExpandSelectTree());
    }

    private ODataEntry readInlineEntry(String str) throws EdmException, IOException, EntityProviderException {
        handleName(str);
        readEntryContent();
        return this.resultEntry;
    }
}
