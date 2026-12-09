package org.apache.olingo.odata2.core.ep.consumer;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.processor.ODataErrorContext;
import org.apache.olingo.odata2.core.commons.ContentType;
import org.apache.olingo.odata2.core.commons.XmlHelper;

/* JADX INFO: loaded from: classes5.dex */
public class XmlErrorDocumentConsumer {
    private static final Map<String, Locale> AVAILABLE_LOCALES = new HashMap();

    static {
        for (Locale locale : Locale.getAvailableLocales()) {
            AVAILABLE_LOCALES.put(locale.getLanguage() + "-" + locale.getCountry(), locale);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public ODataErrorContext readError(InputStream inputStream) throws Throwable {
        EntityProviderException entityProviderException;
        InputStream inputStream2 = null;
        try {
            try {
                inputStream = XmlHelper.createStreamReader(inputStream);
                try {
                    ODataErrorContext oDataErrorContext = parserError(inputStream);
                    if (inputStream == null) {
                        return oDataErrorContext;
                    }
                    try {
                        inputStream.close();
                        return oDataErrorContext;
                    } catch (XMLStreamException e) {
                        throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), (Throwable) e);
                    }
                } catch (XMLStreamException e2) {
                    e = e2;
                    entityProviderException = new EntityProviderException(EntityProviderException.INVALID_STATE.addContent(e.getMessage()), (Throwable) e);
                    try {
                        throw entityProviderException;
                    } catch (Throwable th) {
                        th = th;
                        inputStream2 = inputStream;
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (XMLStreamException e3) {
                                if (entityProviderException != null) {
                                    throw entityProviderException;
                                }
                                throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e3.getClass().getSimpleName()), (Throwable) e3);
                            }
                        }
                        throw th;
                    }
                } catch (EntityProviderException e4) {
                    e = e4;
                    throw e;
                }
            } catch (Throwable th2) {
                th = th2;
                entityProviderException = null;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                throw th;
            }
        } catch (XMLStreamException e5) {
            e = e5;
            inputStream = null;
        } catch (EntityProviderException e6) {
            e = e6;
        } catch (Throwable th3) {
            th = th3;
            entityProviderException = null;
            if (inputStream2 != null) {
                inputStream2.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamException */
    private ODataErrorContext parserError(XMLStreamReader xMLStreamReader) throws XMLStreamException, EntityProviderException {
        xMLStreamReader.require(7, (String) null, (String) null);
        xMLStreamReader.nextTag();
        xMLStreamReader.require(1, Edm.NAMESPACE_M_2007_08, "error");
        ODataErrorContext oDataErrorContext = new ODataErrorContext();
        boolean z = false;
        boolean z2 = false;
        while (notFinished(xMLStreamReader)) {
            xMLStreamReader.nextTag();
            if (xMLStreamReader.isStartElement()) {
                String localName = xMLStreamReader.getLocalName();
                if ("code".equals(localName)) {
                    handleCode(xMLStreamReader, oDataErrorContext);
                    z = true;
                } else if ("message".equals(localName)) {
                    handleMessage(xMLStreamReader, oDataErrorContext);
                    z2 = true;
                } else if ("innererror".equals(localName)) {
                    handleInnerError(xMLStreamReader, oDataErrorContext);
                } else {
                    throw new EntityProviderException(EntityProviderException.INVALID_CONTENT.addContent(localName, "error"));
                }
            }
        }
        validate(z, z2);
        oDataErrorContext.setContentType(ContentType.APPLICATION_XML.toContentTypeString());
        return oDataErrorContext;
    }

    private void validate(boolean z, boolean z2) throws EntityProviderException {
        if (!z) {
            throw new EntityProviderException(EntityProviderException.MISSING_PROPERTY.addContent("Mandatory 'code' property not found.'"));
        }
        if (!z2) {
            throw new EntityProviderException(EntityProviderException.MISSING_PROPERTY.addContent("Mandatory 'message' property not found.'"));
        }
    }

    private boolean notFinished(XMLStreamReader xMLStreamReader) throws XMLStreamException {
        return notFinished(xMLStreamReader, "error");
    }

    private boolean notFinished(XMLStreamReader xMLStreamReader, String str) throws XMLStreamException {
        return !(xMLStreamReader.isEndElement() && str.equals(xMLStreamReader.getLocalName())) && xMLStreamReader.hasNext();
    }

    private void handleInnerError(XMLStreamReader xMLStreamReader, ODataErrorContext oDataErrorContext) throws XMLStreamException {
        StringBuilder sb = new StringBuilder();
        while (notFinished(xMLStreamReader, "innererror")) {
            if (xMLStreamReader.hasName() && !"innererror".equals(xMLStreamReader.getLocalName())) {
                sb.append("<");
                if (xMLStreamReader.isEndElement()) {
                    sb.append("/");
                }
                sb.append(xMLStreamReader.getLocalName());
                sb.append(">");
            } else if (xMLStreamReader.isCharacters()) {
                sb.append(xMLStreamReader.getText());
            }
            xMLStreamReader.next();
        }
        oDataErrorContext.setInnerError(sb.toString());
    }

    private void handleMessage(XMLStreamReader xMLStreamReader, ODataErrorContext oDataErrorContext) throws XMLStreamException {
        oDataErrorContext.setLocale(getLocale(xMLStreamReader.getAttributeValue(Edm.NAMESPACE_XML_1998, "lang")));
        oDataErrorContext.setMessage(xMLStreamReader.getElementText());
    }

    private void handleCode(XMLStreamReader xMLStreamReader, ODataErrorContext oDataErrorContext) throws XMLStreamException {
        oDataErrorContext.setErrorCode(xMLStreamReader.getElementText());
    }

    private Locale getLocale(String str) {
        return AVAILABLE_LOCALES.get(str);
    }
}
