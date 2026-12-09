package org.apache.olingo.odata2.core.ep.producer;

import java.io.IOException;
import java.io.Writer;
import java.util.Map;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.ep.EntityProviderWriteProperties;
import org.apache.olingo.odata2.core.ep.EntityProviderProducerException;
import org.apache.olingo.odata2.core.ep.aggregator.EntityInfoAggregator;
import org.apache.olingo.odata2.core.ep.util.JsonStreamWriter;

/* JADX INFO: loaded from: classes5.dex */
public class JsonLinkEntityProducer {
    private final EntityProviderWriteProperties properties;

    public JsonLinkEntityProducer(EntityProviderWriteProperties entityProviderWriteProperties) throws EntityProviderException {
        this.properties = entityProviderWriteProperties == null ? EntityProviderWriteProperties.serviceRoot(null).build() : entityProviderWriteProperties;
    }

    public void append(Writer writer, EntityInfoAggregator entityInfoAggregator, Map<String, Object> map) throws EntityProviderException {
        JsonStreamWriter jsonStreamWriter = new JsonStreamWriter(writer);
        StringBuilder sb = new StringBuilder();
        sb.append(this.properties.getServiceRoot() == null ? "" : this.properties.getServiceRoot().toASCIIString());
        sb.append(AtomEntryEntityProducer.createSelfLink(entityInfoAggregator, map, null));
        String string = sb.toString();
        try {
            if (!this.properties.isOmitJsonWrapper()) {
                jsonStreamWriter.beginObject().name("d");
            }
            appendUri(jsonStreamWriter, string);
            if (this.properties.isOmitJsonWrapper()) {
                return;
            }
            jsonStreamWriter.endObject();
        } catch (IOException e) {
            throw new EntityProviderProducerException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
        }
    }

    protected static void appendUri(JsonStreamWriter jsonStreamWriter, String str) throws IOException {
        jsonStreamWriter.beginObject().namedStringValue("uri", str).endObject();
    }
}
