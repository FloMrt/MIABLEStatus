package org.apache.olingo.odata2.core.ep.producer;

import com.sap.cec.marketing.ymkt.mobile.util.Constants;
import java.io.IOException;
import java.io.Writer;
import java.util.List;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.core.ep.EntityProviderProducerException;
import org.apache.olingo.odata2.core.ep.aggregator.EntityPropertyInfo;
import org.apache.olingo.odata2.core.ep.util.FormatJson;
import org.apache.olingo.odata2.core.ep.util.JsonStreamWriter;

/* JADX INFO: loaded from: classes5.dex */
public class JsonCollectionEntityProducer {
    public void append(Writer writer, EntityPropertyInfo entityPropertyInfo, List<?> list) throws EntityProviderException {
        JsonStreamWriter jsonStreamWriter = new JsonStreamWriter(writer);
        try {
            jsonStreamWriter.beginObject().name("d").beginObject();
            jsonStreamWriter.name(FormatJson.METADATA).beginObject().namedStringValueRaw("type", "Collection(" + entityPropertyInfo.getType().getNamespace() + Edm.DELIMITER + entityPropertyInfo.getType().getName() + Constants.CLOSER).endObject().separator();
            jsonStreamWriter.name(FormatJson.RESULTS).beginArray();
            boolean z = true;
            for (Object obj : list) {
                if (z) {
                    z = false;
                } else {
                    jsonStreamWriter.separator();
                }
                JsonPropertyEntityProducer.appendPropertyValue(jsonStreamWriter, entityPropertyInfo, obj, true, false);
            }
            jsonStreamWriter.endArray();
            jsonStreamWriter.endObject().endObject();
        } catch (IOException e) {
            throw new EntityProviderProducerException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
        } catch (EdmException e2) {
            throw new EntityProviderProducerException(e2.getMessageReference(), e2);
        }
    }
}
