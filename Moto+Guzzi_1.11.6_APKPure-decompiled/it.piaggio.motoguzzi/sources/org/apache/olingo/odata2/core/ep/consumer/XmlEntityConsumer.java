package org.apache.olingo.odata2.core.ep.consumer;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import org.apache.olingo.odata2.api.edm.EdmEntitySet;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmProperty;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.ep.EntityProviderReadProperties;
import org.apache.olingo.odata2.api.ep.entry.ODataEntry;
import org.apache.olingo.odata2.api.ep.feed.ODataDeltaFeed;
import org.apache.olingo.odata2.core.commons.XmlHelper;
import org.apache.olingo.odata2.core.ep.aggregator.EntityInfoAggregator;
import org.apache.olingo.odata2.core.ep.aggregator.EntityPropertyInfo;

/* JADX INFO: loaded from: classes5.dex */
public class XmlEntityConsumer {
    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public ODataDeltaFeed readFeed(EdmEntitySet edmEntitySet, InputStream inputStream, EntityProviderReadProperties entityProviderReadProperties) throws Throwable {
        Throwable th;
        InputStream inputStream2 = null;
        try {
            try {
                XMLStreamReader xMLStreamReaderCreateStreamReader = XmlHelper.createStreamReader(inputStream);
                try {
                    ODataDeltaFeed feed = new XmlFeedConsumer().readFeed(xMLStreamReaderCreateStreamReader, EntityInfoAggregator.create(edmEntitySet), entityProviderReadProperties);
                    if (xMLStreamReaderCreateStreamReader == null) {
                        return feed;
                    }
                    try {
                        xMLStreamReaderCreateStreamReader.close();
                        return feed;
                    } catch (XMLStreamException e) {
                        throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), (Throwable) e);
                    }
                } catch (EntityProviderException e2) {
                    throw e2;
                }
            } catch (Throwable th2) {
                inputStream2 = inputStream;
                th = th2;
                if (inputStream2 != null) {
                    throw th;
                }
                try {
                    inputStream2.close();
                    throw th;
                } catch (XMLStreamException e3) {
                    if (inputStream2 != 0) {
                        throw 0;
                    }
                    throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e3.getClass().getSimpleName()), (Throwable) e3);
                }
            }
        } catch (EntityProviderException e4) {
            throw e4;
        } catch (Throwable th3) {
            th = th3;
            if (inputStream2 != null) {
                throw th;
            }
            inputStream2.close();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Code duplicated, block: B:30:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public ODataEntry readEntry(EdmEntitySet edmEntitySet, InputStream inputStream, EntityProviderReadProperties entityProviderReadProperties) throws Throwable {
        Throwable th;
        InputStream inputStream2 = null;
        try {
            try {
                XMLStreamReader xMLStreamReaderCreateStreamReader = XmlHelper.createStreamReader(inputStream);
                try {
                    ODataEntry entry = new XmlEntryConsumer().readEntry(xMLStreamReaderCreateStreamReader, EntityInfoAggregator.create(edmEntitySet), entityProviderReadProperties, false);
                    if (xMLStreamReaderCreateStreamReader == null) {
                        return entry;
                    }
                    try {
                        xMLStreamReaderCreateStreamReader.close();
                        return entry;
                    } catch (XMLStreamException e) {
                        throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), (Throwable) e);
                    }
                } catch (EntityProviderException e2) {
                    throw e2;
                }
            } catch (Throwable th2) {
                inputStream2 = inputStream;
                th = th2;
                if (inputStream2 != null) {
                    throw th;
                }
                try {
                    inputStream2.close();
                    throw th;
                } catch (XMLStreamException e3) {
                    if (inputStream2 != 0) {
                        throw 0;
                    }
                    throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e3.getClass().getSimpleName()), (Throwable) e3);
                }
            }
        } catch (EntityProviderException e4) {
            throw e4;
        } catch (Throwable th3) {
            th = th3;
            if (inputStream2 != null) {
                throw th;
            }
            inputStream2.close();
            throw th;
        }
    }

    public Map<String, Object> readProperty(EdmProperty edmProperty, InputStream inputStream, EntityProviderReadProperties entityProviderReadProperties) throws EntityProviderException {
        return readProperty(EntityInfoAggregator.create(edmProperty), inputStream, entityProviderReadProperties);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamReader */
    /* JADX WARN: Code duplicated, block: B:29:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public Map<String, Object> readProperty(EntityPropertyInfo entityPropertyInfo, InputStream inputStream, EntityProviderReadProperties entityProviderReadProperties) throws Throwable {
        Throwable th;
        XMLStreamReader xMLStreamReader;
        XMLStreamReader xMLStreamReaderCreateStreamReader;
        XMLStreamReader xMLStreamReader2 = null;
        try {
            xMLStreamReaderCreateStreamReader = XmlHelper.createStreamReader(inputStream);
            try {
                try {
                    Map<String, Object> property = new XmlPropertyConsumer().readProperty(xMLStreamReaderCreateStreamReader, entityPropertyInfo, entityProviderReadProperties);
                    if (xMLStreamReaderCreateStreamReader == null) {
                        return property;
                    }
                    try {
                        xMLStreamReaderCreateStreamReader.close();
                        return property;
                    } catch (XMLStreamException e) {
                        throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), (Throwable) e);
                    }
                } catch (EntityProviderException e2) {
                    throw e2;
                }
            } catch (Throwable th2) {
                xMLStreamReader = xMLStreamReader2;
                xMLStreamReader2 = xMLStreamReaderCreateStreamReader;
                th = th2;
                if (xMLStreamReader2 != null) {
                    throw th;
                }
                try {
                    xMLStreamReader2.close();
                    throw th;
                } catch (XMLStreamException e3) {
                    if (xMLStreamReader != null) {
                        throw xMLStreamReader;
                    }
                    throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e3.getClass().getSimpleName()), (Throwable) e3);
                }
            }
        } catch (EntityProviderException e4) {
            xMLStreamReaderCreateStreamReader = null;
            xMLStreamReader2 = e4;
            throw xMLStreamReader2;
        } catch (Throwable th3) {
            th = th3;
            xMLStreamReader = null;
            if (xMLStreamReader2 != null) {
                throw th;
            }
            xMLStreamReader2.close();
            throw th;
        }
    }

    public Object readPropertyValue(EdmProperty edmProperty, InputStream inputStream) throws EntityProviderException {
        return readPropertyValue(edmProperty, inputStream, null);
    }

    public Object readPropertyValue(EdmProperty edmProperty, InputStream inputStream, Class<?> cls) throws EntityProviderException {
        Map<String, Object> property;
        try {
            EntityProviderReadProperties.EntityProviderReadPropertiesBuilder entityProviderReadPropertiesBuilderMergeSemantic = EntityProviderReadProperties.init().mergeSemantic(false);
            if (cls == null) {
                property = readProperty(edmProperty, inputStream, entityProviderReadPropertiesBuilderMergeSemantic.build());
            } else {
                HashMap map = new HashMap();
                map.put(edmProperty.getName(), cls);
                property = readProperty(edmProperty, inputStream, entityProviderReadPropertiesBuilderMergeSemantic.addTypeMappings(map).build());
            }
            return property.get(edmProperty.getName());
        } catch (EdmException e) {
            throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: javax.xml.stream.XMLStreamReader */
    /* JADX WARN: Code duplicated, block: B:29:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public Object readCollection(EntityPropertyInfo entityPropertyInfo, InputStream inputStream, EntityProviderReadProperties entityProviderReadProperties) throws Throwable {
        Throwable th;
        XMLStreamReader xMLStreamReader;
        XMLStreamReader xMLStreamReaderCreateStreamReader;
        XMLStreamReader xMLStreamReader2 = null;
        try {
            xMLStreamReaderCreateStreamReader = XmlHelper.createStreamReader(inputStream);
            try {
                try {
                    List<?> collection = new XmlPropertyConsumer().readCollection(xMLStreamReaderCreateStreamReader, entityPropertyInfo, entityProviderReadProperties);
                    if (xMLStreamReaderCreateStreamReader == null) {
                        return collection;
                    }
                    try {
                        xMLStreamReaderCreateStreamReader.close();
                        return collection;
                    } catch (XMLStreamException e) {
                        throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), (Throwable) e);
                    }
                } catch (EntityProviderException e2) {
                    throw e2;
                }
            } catch (Throwable th2) {
                xMLStreamReader = xMLStreamReader2;
                xMLStreamReader2 = xMLStreamReaderCreateStreamReader;
                th = th2;
                if (xMLStreamReader2 != null) {
                    throw th;
                }
                try {
                    xMLStreamReader2.close();
                    throw th;
                } catch (XMLStreamException e3) {
                    if (xMLStreamReader != null) {
                        throw xMLStreamReader;
                    }
                    throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e3.getClass().getSimpleName()), (Throwable) e3);
                }
            }
        } catch (EntityProviderException e4) {
            xMLStreamReaderCreateStreamReader = null;
            xMLStreamReader2 = e4;
            throw xMLStreamReader2;
        } catch (Throwable th3) {
            th = th3;
            xMLStreamReader = null;
            if (xMLStreamReader2 != null) {
                throw th;
            }
            xMLStreamReader2.close();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x003d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public String readLink(EdmEntitySet edmEntitySet, Object obj) throws Throwable {
        EntityProviderException entityProviderException;
        EntityProviderException entityProviderExceptionCreateStreamReader;
        XmlLinkConsumer xmlLinkConsumer = new XmlLinkConsumer();
        EntityProviderException entityProviderException2 = null;
        try {
            entityProviderExceptionCreateStreamReader = XmlHelper.createStreamReader(obj);
            try {
                try {
                    String link = xmlLinkConsumer.readLink(entityProviderExceptionCreateStreamReader, edmEntitySet);
                    if (entityProviderExceptionCreateStreamReader == null) {
                        return link;
                    }
                    try {
                        entityProviderExceptionCreateStreamReader.close();
                        return link;
                    } catch (XMLStreamException e) {
                        throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), (Throwable) e);
                    }
                } catch (EntityProviderException e2) {
                    e = e2;
                    entityProviderException2 = e;
                    throw entityProviderException2;
                }
            } catch (Throwable th) {
                th = th;
                entityProviderException = entityProviderException2;
                entityProviderException2 = entityProviderExceptionCreateStreamReader;
                if (entityProviderException2 != null) {
                    try {
                        entityProviderException2.close();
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
            entityProviderExceptionCreateStreamReader = null;
        } catch (Throwable th2) {
            th = th2;
            entityProviderException = null;
            if (entityProviderException2 != null) {
                entityProviderException2.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x003d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public List<String> readLinks(EdmEntitySet edmEntitySet, Object obj) throws Throwable {
        EntityProviderException entityProviderException;
        EntityProviderException entityProviderExceptionCreateStreamReader;
        XmlLinkConsumer xmlLinkConsumer = new XmlLinkConsumer();
        EntityProviderException entityProviderException2 = null;
        try {
            entityProviderExceptionCreateStreamReader = XmlHelper.createStreamReader(obj);
            try {
                try {
                    List<String> links = xmlLinkConsumer.readLinks(entityProviderExceptionCreateStreamReader, edmEntitySet);
                    if (entityProviderExceptionCreateStreamReader == null) {
                        return links;
                    }
                    try {
                        entityProviderExceptionCreateStreamReader.close();
                        return links;
                    } catch (XMLStreamException e) {
                        throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), (Throwable) e);
                    }
                } catch (EntityProviderException e2) {
                    e = e2;
                    entityProviderException2 = e;
                    throw entityProviderException2;
                }
            } catch (Throwable th) {
                th = th;
                entityProviderException = entityProviderException2;
                entityProviderException2 = entityProviderExceptionCreateStreamReader;
                if (entityProviderException2 != null) {
                    try {
                        entityProviderException2.close();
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
            entityProviderExceptionCreateStreamReader = null;
        } catch (Throwable th2) {
            th = th2;
            entityProviderException = null;
            if (entityProviderException2 != null) {
                entityProviderException2.close();
            }
            throw th;
        }
    }
}
