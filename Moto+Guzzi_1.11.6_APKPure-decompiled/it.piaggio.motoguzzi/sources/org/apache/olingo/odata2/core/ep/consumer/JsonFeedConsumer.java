package org.apache.olingo.odata2.core.ep.consumer;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.ep.EntityProviderReadProperties;
import org.apache.olingo.odata2.api.ep.entry.DeletedEntryMetadata;
import org.apache.olingo.odata2.api.ep.entry.ODataEntry;
import org.apache.olingo.odata2.api.ep.feed.ODataDeltaFeed;
import org.apache.olingo.odata2.api.ep.feed.ODataFeed;
import org.apache.olingo.odata2.core.ep.aggregator.EntityInfoAggregator;
import org.apache.olingo.odata2.core.ep.feed.FeedMetadataImpl;
import org.apache.olingo.odata2.core.ep.feed.JsonFeedEntry;
import org.apache.olingo.odata2.core.ep.feed.ODataDeltaFeedImpl;
import org.apache.olingo.odata2.core.ep.util.FormatJson;

/* JADX INFO: loaded from: classes5.dex */
public class JsonFeedConsumer {
    private EntityInfoAggregator eia;
    private EntityProviderReadProperties readProperties;
    private JsonReader reader;
    private List<DeletedEntryMetadata> deletedEntries = new ArrayList();
    private List<ODataEntry> entries = new ArrayList();
    private FeedMetadataImpl feedMetadata = new FeedMetadataImpl();
    private boolean resultsArrayPresent = false;

    public JsonFeedConsumer(JsonReader jsonReader, EntityInfoAggregator entityInfoAggregator, EntityProviderReadProperties entityProviderReadProperties) {
        this.reader = jsonReader;
        this.eia = entityInfoAggregator;
        this.readProperties = entityProviderReadProperties;
    }

    public ODataDeltaFeed readFeedStandalone() throws EntityProviderException {
        try {
            readFeed();
            if (this.reader.peek() != JsonToken.END_DOCUMENT) {
                throw new EntityProviderException(EntityProviderException.END_DOCUMENT_EXPECTED.addContent(this.reader.peek().toString()));
            }
            return new ODataDeltaFeedImpl(this.entries, this.feedMetadata, this.deletedEntries);
        } catch (IOException e) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
        } catch (IllegalStateException e2) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e2.getClass().getSimpleName()), e2);
        } catch (EdmException e3) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e3.getClass().getSimpleName()), e3);
        }
    }

    private void readFeed() throws EdmException, IOException, EntityProviderException {
        if (this.reader.peek() == JsonToken.BEGIN_ARRAY) {
            readArrayContent();
            return;
        }
        this.reader.beginObject();
        String strNextName = this.reader.nextName();
        if ("d".equals(strNextName)) {
            if (this.reader.peek() == JsonToken.BEGIN_ARRAY) {
                readArrayContent();
            } else {
                this.reader.beginObject();
                readFeedContent();
                this.reader.endObject();
            }
        } else {
            handleName(strNextName);
            readFeedContent();
        }
        this.reader.endObject();
    }

    private void readFeedContent() throws EdmException, IOException, EntityProviderException {
        while (this.reader.hasNext()) {
            handleName(this.reader.nextName());
        }
        if (!this.resultsArrayPresent) {
            throw new EntityProviderException(EntityProviderException.MISSING_RESULTS_ARRAY);
        }
    }

    private void handleName(String str) throws EdmException, IOException, EntityProviderException {
        if (FormatJson.RESULTS.equals(str)) {
            this.resultsArrayPresent = true;
            readArrayContent();
            return;
        }
        if (FormatJson.COUNT.equals(str)) {
            readInlineCount(this.reader, this.feedMetadata);
            return;
        }
        if (FormatJson.NEXT.equals(str)) {
            if (this.reader.peek() == JsonToken.STRING && this.feedMetadata.getNextLink() == null) {
                this.feedMetadata.setNextLink(this.reader.nextString());
                return;
            }
            throw new EntityProviderException(EntityProviderException.INVALID_CONTENT.addContent(str).addContent("JsonFeed"));
        }
        if (FormatJson.DELTA.equals(str)) {
            if (this.reader.peek() == JsonToken.STRING && this.feedMetadata.getDeltaLink() == null) {
                this.feedMetadata.setDeltaLink(this.reader.nextString());
                return;
            }
            throw new EntityProviderException(EntityProviderException.INVALID_CONTENT.addContent(str).addContent("JsonFeed"));
        }
        throw new EntityProviderException(EntityProviderException.INVALID_CONTENT.addContent(str).addContent("JsonFeed"));
    }

    private void readArrayContent() throws EdmException, IOException, EntityProviderException {
        this.reader.beginArray();
        while (this.reader.hasNext()) {
            JsonFeedEntry feedEntry = new JsonEntryConsumer(this.reader, this.eia, this.readProperties).readFeedEntry();
            if (feedEntry.isODataEntry()) {
                this.entries.add(feedEntry.getODataEntry());
            } else {
                this.deletedEntries.add(feedEntry.getDeletedEntryMetadata());
            }
        }
        this.reader.endArray();
    }

    protected static void readInlineCount(JsonReader jsonReader, FeedMetadataImpl feedMetadataImpl) throws IOException, EntityProviderException {
        if (jsonReader.peek() == JsonToken.STRING && feedMetadataImpl.getInlineCount() == null) {
            try {
                int iNextInt = jsonReader.nextInt();
                if (iNextInt >= 0) {
                    feedMetadataImpl.setInlineCount(iNextInt);
                    return;
                }
                throw new EntityProviderException(EntityProviderException.INLINECOUNT_INVALID.addContent(Integer.valueOf(iNextInt)));
            } catch (NumberFormatException e) {
                throw new EntityProviderException(EntityProviderException.INLINECOUNT_INVALID.addContent(""), e);
            }
        }
        throw new EntityProviderException(EntityProviderException.INLINECOUNT_INVALID.addContent(jsonReader.peek()));
    }

    protected ODataFeed readStartedInlineFeed(String str) throws EdmException, IOException, EntityProviderException {
        handleName(str);
        readFeedContent();
        return new ODataDeltaFeedImpl(this.entries, this.feedMetadata);
    }

    protected ODataFeed readInlineFeedStandalone() throws EdmException, IOException, EntityProviderException {
        readFeed();
        return new ODataDeltaFeedImpl(this.entries, this.feedMetadata);
    }
}
