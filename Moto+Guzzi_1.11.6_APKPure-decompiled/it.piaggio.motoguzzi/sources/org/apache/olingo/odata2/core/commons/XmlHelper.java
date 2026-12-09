package org.apache.olingo.odata2.core.commons;

import java.io.InputStream;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import javax.xml.transform.TransformerFactory;
import org.apache.olingo.odata2.api.ep.EntityProviderException;

/* JADX INFO: loaded from: classes5.dex */
public class XmlHelper {
    private static final String DEFAULT_CHARSET = "UTF-8";

    static class XmlInputFactoryHolder {
        private static final XMLInputFactory INSTANCE = XMLInputFactory.newInstance();

        XmlInputFactoryHolder() {
        }
    }

    static class XmlOutputFactoryHolder {
        private static final XMLOutputFactory INSTANCE = XMLOutputFactory.newInstance();

        XmlOutputFactoryHolder() {
        }
    }

    static class TransformerFactoryHolder {
        private static final TransformerFactory INSTANCE = TransformerFactory.newInstance();

        TransformerFactoryHolder() {
        }
    }

    public static XMLInputFactory getXMLInputFactory() {
        return XmlInputFactoryHolder.INSTANCE;
    }

    public static XMLOutputFactory getXMLOutputFactory() {
        return XmlOutputFactoryHolder.INSTANCE;
    }

    public static TransformerFactory getTransformerFactory() {
        return TransformerFactoryHolder.INSTANCE;
    }

    public static XMLStreamReader createStreamReader(Object obj) throws EntityProviderException {
        if (obj == null) {
            throw new EntityProviderException(EntityProviderException.ILLEGAL_ARGUMENT.addContent("Got not allowed NULL parameter for creation of XMLStreamReader."));
        }
        try {
            XMLInputFactory xMLInputFactory = getXMLInputFactory();
            xMLInputFactory.setProperty("javax.xml.stream.isValidating", false);
            xMLInputFactory.setProperty("javax.xml.stream.isNamespaceAware", true);
            xMLInputFactory.setProperty("javax.xml.stream.isSupportingExternalEntities", false);
            xMLInputFactory.setProperty("javax.xml.stream.supportDTD", false);
            if (!(obj instanceof InputStream)) {
                throw new EntityProviderException(EntityProviderException.ILLEGAL_ARGUMENT.addContent("Found not supported content of class '" + obj.getClass() + "' to de-serialize."));
            }
            XMLStreamReader xMLStreamReaderCreateXMLStreamReader = xMLInputFactory.createXMLStreamReader((InputStream) obj, "UTF-8");
            String characterEncodingScheme = xMLStreamReaderCreateXMLStreamReader.getCharacterEncodingScheme();
            if (characterEncodingScheme != null && !"UTF-8".equalsIgnoreCase(characterEncodingScheme)) {
                throw new EntityProviderException(EntityProviderException.UNSUPPORTED_CHARACTER_ENCODING.addContent(characterEncodingScheme));
            }
            return xMLStreamReaderCreateXMLStreamReader;
        } catch (XMLStreamException e) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), (Throwable) e);
        }
    }
}
