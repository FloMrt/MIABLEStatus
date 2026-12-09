package org.apache.olingo.odata2.core.ep.producer;

import java.io.Writer;
import javax.xml.stream.FactoryConfigurationError;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmEntitySetInfo;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmServiceMetadata;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.core.commons.XmlHelper;
import org.apache.olingo.odata2.core.ep.EntityProviderProducerException;
import org.apache.olingo.odata2.core.ep.util.FormatXml;

/* JADX INFO: loaded from: classes5.dex */
public class AtomServiceDocumentProducer {
    private static final String DEFAULT_CHARSET = "utf-8";
    private static final String XML_VERSION = "1.0";
    private final Edm edm;
    private final String serviceRoot;

    public AtomServiceDocumentProducer(Edm edm, String str) {
        this.edm = edm;
        this.serviceRoot = str;
    }

    public void writeServiceDocument(Writer writer) throws EntityProviderException {
        EdmServiceMetadata serviceMetadata = this.edm.getServiceMetadata();
        try {
            XMLStreamWriter xMLStreamWriterCreateXMLStreamWriter = XmlHelper.getXMLOutputFactory().createXMLStreamWriter(writer);
            xMLStreamWriterCreateXMLStreamWriter.writeStartDocument("utf-8", "1.0");
            xMLStreamWriterCreateXMLStreamWriter.setPrefix(Edm.PREFIX_XML, Edm.NAMESPACE_XML_1998);
            xMLStreamWriterCreateXMLStreamWriter.setPrefix(Edm.PREFIX_ATOM, Edm.NAMESPACE_ATOM_2005);
            xMLStreamWriterCreateXMLStreamWriter.setDefaultNamespace(Edm.NAMESPACE_APP_2007);
            xMLStreamWriterCreateXMLStreamWriter.writeStartElement("service");
            xMLStreamWriterCreateXMLStreamWriter.writeAttribute(Edm.PREFIX_XML, Edm.NAMESPACE_XML_1998, FormatXml.XML_BASE, this.serviceRoot);
            xMLStreamWriterCreateXMLStreamWriter.writeDefaultNamespace(Edm.NAMESPACE_APP_2007);
            xMLStreamWriterCreateXMLStreamWriter.writeNamespace(Edm.PREFIX_ATOM, Edm.NAMESPACE_ATOM_2005);
            xMLStreamWriterCreateXMLStreamWriter.writeStartElement(FormatXml.APP_WORKSPACE);
            xMLStreamWriterCreateXMLStreamWriter.writeStartElement(Edm.NAMESPACE_ATOM_2005, "title");
            xMLStreamWriterCreateXMLStreamWriter.writeCharacters(FormatXml.ATOM_TITLE_DEFAULT);
            xMLStreamWriterCreateXMLStreamWriter.writeEndElement();
            for (EdmEntitySetInfo edmEntitySetInfo : serviceMetadata.getEntitySetInfos()) {
                xMLStreamWriterCreateXMLStreamWriter.writeStartElement(FormatXml.APP_COLLECTION);
                xMLStreamWriterCreateXMLStreamWriter.writeAttribute("href", edmEntitySetInfo.getEntitySetUri().toASCIIString());
                xMLStreamWriterCreateXMLStreamWriter.writeStartElement(Edm.NAMESPACE_ATOM_2005, "title");
                xMLStreamWriterCreateXMLStreamWriter.writeCharacters(edmEntitySetInfo.getEntitySetName());
                xMLStreamWriterCreateXMLStreamWriter.writeEndElement();
                xMLStreamWriterCreateXMLStreamWriter.writeEndElement();
            }
            xMLStreamWriterCreateXMLStreamWriter.writeEndElement();
            xMLStreamWriterCreateXMLStreamWriter.writeEndElement();
            xMLStreamWriterCreateXMLStreamWriter.writeEndDocument();
            xMLStreamWriterCreateXMLStreamWriter.flush();
        } catch (EdmException e) {
            throw new EntityProviderProducerException(e.getMessageReference(), e);
        } catch (XMLStreamException e2) {
            throw new EntityProviderProducerException(EntityProviderException.COMMON, (Throwable) e2);
        } catch (FactoryConfigurationError e3) {
            throw new EntityProviderProducerException(EntityProviderException.COMMON, (Throwable) e3);
        } catch (ODataException e4) {
            throw new EntityProviderProducerException(EntityProviderException.COMMON, e4);
        }
    }
}
