package org.apache.olingo.odata2.core.ep.producer;

import java.io.IOException;
import java.io.Writer;
import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.commons.InlineCount;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.ep.EntityProviderWriteProperties;
import org.apache.olingo.odata2.core.ep.EntityProviderProducerException;
import org.apache.olingo.odata2.core.ep.aggregator.EntityInfoAggregator;
import org.apache.olingo.odata2.core.ep.util.FormatJson;
import org.apache.olingo.odata2.core.ep.util.JsonStreamWriter;

/* JADX INFO: loaded from: classes5.dex */
public class JsonLinksEntityProducer {
    private final EntityProviderWriteProperties properties;

    public JsonLinksEntityProducer(EntityProviderWriteProperties entityProviderWriteProperties) throws EntityProviderException {
        this.properties = entityProviderWriteProperties == null ? EntityProviderWriteProperties.serviceRoot(null).build() : entityProviderWriteProperties;
    }

    public void append(Writer writer, EntityInfoAggregator entityInfoAggregator, List<Map<String, Object>> list) throws EntityProviderException {
        JsonStreamWriter jsonStreamWriter = new JsonStreamWriter(writer);
        try {
            if (!this.properties.isOmitJsonWrapper()) {
                jsonStreamWriter.beginObject().name("d");
            }
            if (this.properties.getInlineCountType() == InlineCount.ALLPAGES) {
                jsonStreamWriter.beginObject().namedStringValueRaw(FormatJson.COUNT, String.valueOf(this.properties.getInlineCount() == null ? 0 : this.properties.getInlineCount().intValue())).separator().name(FormatJson.RESULTS);
            }
            jsonStreamWriter.beginArray();
            String aSCIIString = this.properties.getServiceRoot().toASCIIString();
            boolean z = true;
            for (Map<String, Object> map : list) {
                if (z) {
                    z = false;
                } else {
                    jsonStreamWriter.separator();
                }
                StringBuilder sb = new StringBuilder();
                sb.append(aSCIIString == null ? "" : aSCIIString);
                sb.append(AtomEntryEntityProducer.createSelfLink(entityInfoAggregator, map, null));
                JsonLinkEntityProducer.appendUri(jsonStreamWriter, sb.toString());
            }
            jsonStreamWriter.endArray();
            if (this.properties.getInlineCountType() == InlineCount.ALLPAGES) {
                jsonStreamWriter.endObject();
            }
            if (this.properties.isOmitJsonWrapper()) {
                return;
            }
            jsonStreamWriter.endObject();
        } catch (IOException e) {
            throw new EntityProviderProducerException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
        }
    }
}
