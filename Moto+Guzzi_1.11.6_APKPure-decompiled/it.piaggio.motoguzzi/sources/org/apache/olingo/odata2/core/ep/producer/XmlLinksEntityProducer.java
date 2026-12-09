package org.apache.olingo.odata2.core.ep.producer;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.ep.EntityProviderWriteProperties;
import org.apache.olingo.odata2.core.ep.EntityProviderProducerException;
import org.apache.olingo.odata2.core.ep.aggregator.EntityInfoAggregator;
import org.apache.olingo.odata2.core.ep.util.FormatXml;

/* JADX INFO: loaded from: classes5.dex */
public class XmlLinksEntityProducer {
    private final EntityProviderWriteProperties properties;

    public XmlLinksEntityProducer(EntityProviderWriteProperties entityProviderWriteProperties) throws EntityProviderException {
        this.properties = entityProviderWriteProperties == null ? EntityProviderWriteProperties.serviceRoot(null).build() : entityProviderWriteProperties;
    }

    public void append(XMLStreamWriter xMLStreamWriter, EntityInfoAggregator entityInfoAggregator, List<Map<String, Object>> list) throws EntityProviderException {
        try {
            xMLStreamWriter.writeStartElement(FormatXml.D_LINKS);
            xMLStreamWriter.writeDefaultNamespace(Edm.NAMESPACE_D_2007_08);
            if (this.properties.getInlineCount() != null) {
                xMLStreamWriter.writeStartElement(Edm.PREFIX_M, "count", Edm.NAMESPACE_M_2007_08);
                xMLStreamWriter.writeNamespace(Edm.PREFIX_M, Edm.NAMESPACE_M_2007_08);
                xMLStreamWriter.writeCharacters(this.properties.getInlineCount().toString());
                xMLStreamWriter.writeEndElement();
            }
            XmlLinkEntityProducer xmlLinkEntityProducer = new XmlLinkEntityProducer(this.properties);
            Iterator<Map<String, Object>> it2 = list.iterator();
            while (it2.hasNext()) {
                xmlLinkEntityProducer.append(xMLStreamWriter, entityInfoAggregator, it2.next(), false);
            }
            xMLStreamWriter.writeEndElement();
            xMLStreamWriter.flush();
        } catch (XMLStreamException e) {
            throw new EntityProviderProducerException(EntityProviderException.COMMON, (Throwable) e);
        }
    }
}
