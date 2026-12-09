package org.apache.olingo.odata2.core.ep.producer;

import java.util.Iterator;
import java.util.List;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.core.ep.EntityProviderProducerException;
import org.apache.olingo.odata2.core.ep.aggregator.EntityPropertyInfo;
import org.apache.olingo.odata2.core.ep.util.FormatXml;

/* JADX INFO: loaded from: classes5.dex */
public class XmlCollectionEntityProducer {
    public static void append(XMLStreamWriter xMLStreamWriter, EntityPropertyInfo entityPropertyInfo, List<?> list) throws EntityProviderException {
        try {
            xMLStreamWriter.writeStartElement(entityPropertyInfo.getName());
            xMLStreamWriter.writeDefaultNamespace(Edm.NAMESPACE_D_2007_08);
            if (entityPropertyInfo.isComplex()) {
                xMLStreamWriter.writeNamespace(Edm.PREFIX_M, Edm.NAMESPACE_M_2007_08);
            }
            XmlPropertyEntityProducer xmlPropertyEntityProducer = new XmlPropertyEntityProducer(false, true);
            Iterator<?> it2 = list.iterator();
            while (it2.hasNext()) {
                xmlPropertyEntityProducer.append(xMLStreamWriter, FormatXml.D_ELEMENT, entityPropertyInfo, it2.next());
            }
            xMLStreamWriter.writeEndElement();
            xMLStreamWriter.flush();
        } catch (XMLStreamException e) {
            throw new EntityProviderProducerException(EntityProviderException.COMMON, (Throwable) e);
        }
    }
}
