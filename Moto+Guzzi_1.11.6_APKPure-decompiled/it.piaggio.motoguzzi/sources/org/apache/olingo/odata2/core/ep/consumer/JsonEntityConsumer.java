package org.apache.olingo.odata2.core.ep.consumer;

import com.google.gson.stream.JsonReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.edm.EdmEntitySet;
import org.apache.olingo.odata2.api.edm.EdmProperty;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.ep.EntityProviderReadProperties;
import org.apache.olingo.odata2.api.ep.entry.ODataEntry;
import org.apache.olingo.odata2.api.ep.feed.ODataDeltaFeed;
import org.apache.olingo.odata2.api.ep.feed.ODataFeed;
import org.apache.olingo.odata2.core.ep.aggregator.EntityInfoAggregator;
import org.apache.olingo.odata2.core.ep.aggregator.EntityPropertyInfo;

/* JADX INFO: loaded from: classes5.dex */
public class JsonEntityConsumer {
    private static final String DEFAULT_CHARSET = "UTF-8";

    /* JADX WARN: Code duplicated, block: B:41:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public ODataEntry readEntry(EdmEntitySet edmEntitySet, InputStream inputStream, EntityProviderReadProperties entityProviderReadProperties) throws Throwable {
        EntityProviderException entityProviderException;
        JsonReader jsonReaderCreateJsonReader;
        JsonReader jsonReader = null;
        try {
            EntityInfoAggregator entityInfoAggregatorCreate = EntityInfoAggregator.create(edmEntitySet);
            jsonReaderCreateJsonReader = createJsonReader(inputStream);
            try {
                try {
                    ODataEntry singleEntry = new JsonEntryConsumer(jsonReaderCreateJsonReader, entityInfoAggregatorCreate, entityProviderReadProperties).readSingleEntry();
                    if (jsonReaderCreateJsonReader == null) {
                        return singleEntry;
                    }
                    try {
                        jsonReaderCreateJsonReader.close();
                        return singleEntry;
                    } catch (IOException e) {
                        throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
                    }
                } catch (UnsupportedEncodingException e2) {
                    e = e2;
                    entityProviderException = new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
                    try {
                        throw entityProviderException;
                    } catch (Throwable th) {
                        th = th;
                        jsonReader = jsonReaderCreateJsonReader;
                        if (jsonReader != null) {
                            try {
                                jsonReader.close();
                            } catch (IOException e3) {
                                if (entityProviderException != null) {
                                    throw entityProviderException;
                                }
                                throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e3.getClass().getSimpleName()), e3);
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                entityProviderException = null;
                jsonReader = jsonReaderCreateJsonReader;
                if (jsonReader != null) {
                    jsonReader.close();
                }
                throw th;
            }
        } catch (UnsupportedEncodingException e4) {
            e = e4;
            jsonReaderCreateJsonReader = null;
        } catch (Throwable th3) {
            th = th3;
            entityProviderException = null;
            if (jsonReader != null) {
                jsonReader.close();
            }
            throw th;
        }
    }

    public ODataFeed readFeed(EdmEntitySet edmEntitySet, InputStream inputStream, EntityProviderReadProperties entityProviderReadProperties) throws EntityProviderException {
        return readDeltaFeed(edmEntitySet, inputStream, entityProviderReadProperties);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public ODataDeltaFeed readDeltaFeed(EdmEntitySet edmEntitySet, InputStream inputStream, EntityProviderReadProperties entityProviderReadProperties) throws Throwable {
        EntityProviderException entityProviderException;
        JsonReader jsonReaderCreateJsonReader;
        JsonReader jsonReader = null;
        try {
            EntityInfoAggregator entityInfoAggregatorCreate = EntityInfoAggregator.create(edmEntitySet);
            jsonReaderCreateJsonReader = createJsonReader(inputStream);
            try {
                try {
                    ODataDeltaFeed feedStandalone = new JsonFeedConsumer(jsonReaderCreateJsonReader, entityInfoAggregatorCreate, entityProviderReadProperties).readFeedStandalone();
                    if (jsonReaderCreateJsonReader == null) {
                        return feedStandalone;
                    }
                    try {
                        jsonReaderCreateJsonReader.close();
                        return feedStandalone;
                    } catch (IOException e) {
                        throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
                    }
                } catch (UnsupportedEncodingException e2) {
                    e = e2;
                    entityProviderException = new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
                    try {
                        throw entityProviderException;
                    } catch (Throwable th) {
                        th = th;
                        jsonReader = jsonReaderCreateJsonReader;
                        if (jsonReader != null) {
                            try {
                                jsonReader.close();
                            } catch (IOException e3) {
                                if (entityProviderException != null) {
                                    throw entityProviderException;
                                }
                                throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e3.getClass().getSimpleName()), e3);
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                entityProviderException = null;
                jsonReader = jsonReaderCreateJsonReader;
                if (jsonReader != null) {
                    jsonReader.close();
                }
                throw th;
            }
        } catch (UnsupportedEncodingException e4) {
            e = e4;
            jsonReaderCreateJsonReader = null;
        } catch (Throwable th3) {
            th = th3;
            entityProviderException = null;
            if (jsonReader != null) {
                jsonReader.close();
            }
            throw th;
        }
    }

    public Map<String, Object> readProperty(EdmProperty edmProperty, InputStream inputStream, EntityProviderReadProperties entityProviderReadProperties) throws EntityProviderException {
        return readProperty(EntityInfoAggregator.create(edmProperty), inputStream, entityProviderReadProperties);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public Map<String, Object> readProperty(EntityPropertyInfo entityPropertyInfo, InputStream inputStream, EntityProviderReadProperties entityProviderReadProperties) throws Throwable {
        EntityProviderException entityProviderException;
        JsonReader jsonReaderCreateJsonReader;
        JsonReader jsonReader = null;
        try {
            jsonReaderCreateJsonReader = createJsonReader(inputStream);
            try {
                try {
                    Map<String, Object> propertyStandalone = new JsonPropertyConsumer().readPropertyStandalone(jsonReaderCreateJsonReader, entityPropertyInfo, entityProviderReadProperties);
                    if (jsonReaderCreateJsonReader == null) {
                        return propertyStandalone;
                    }
                    try {
                        jsonReaderCreateJsonReader.close();
                        return propertyStandalone;
                    } catch (IOException e) {
                        throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
                    }
                } catch (UnsupportedEncodingException e2) {
                    e = e2;
                    entityProviderException = new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
                    try {
                        throw entityProviderException;
                    } catch (Throwable th) {
                        th = th;
                        jsonReader = jsonReaderCreateJsonReader;
                        if (jsonReader != null) {
                            try {
                                jsonReader.close();
                            } catch (IOException e3) {
                                if (entityProviderException != null) {
                                    throw entityProviderException;
                                }
                                throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e3.getClass().getSimpleName()), e3);
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                entityProviderException = null;
                jsonReader = jsonReaderCreateJsonReader;
                if (jsonReader != null) {
                    jsonReader.close();
                }
                throw th;
            }
        } catch (UnsupportedEncodingException e4) {
            e = e4;
            jsonReaderCreateJsonReader = null;
        } catch (Throwable th3) {
            th = th3;
            entityProviderException = null;
            if (jsonReader != null) {
                jsonReader.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public List<?> readCollection(EntityPropertyInfo entityPropertyInfo, InputStream inputStream, EntityProviderReadProperties entityProviderReadProperties) throws Throwable {
        EntityProviderException entityProviderException;
        JsonReader jsonReaderCreateJsonReader;
        JsonReader jsonReader = null;
        try {
            jsonReaderCreateJsonReader = createJsonReader(inputStream);
            try {
                try {
                    List<?> collection = new JsonPropertyConsumer().readCollection(jsonReaderCreateJsonReader, entityPropertyInfo, entityProviderReadProperties);
                    if (jsonReaderCreateJsonReader == null) {
                        return collection;
                    }
                    try {
                        jsonReaderCreateJsonReader.close();
                        return collection;
                    } catch (IOException e) {
                        throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
                    }
                } catch (UnsupportedEncodingException e2) {
                    e = e2;
                    entityProviderException = new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
                    try {
                        throw entityProviderException;
                    } catch (Throwable th) {
                        th = th;
                        jsonReader = jsonReaderCreateJsonReader;
                        if (jsonReader != null) {
                            try {
                                jsonReader.close();
                            } catch (IOException e3) {
                                if (entityProviderException != null) {
                                    throw entityProviderException;
                                }
                                throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e3.getClass().getSimpleName()), e3);
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                entityProviderException = null;
                jsonReader = jsonReaderCreateJsonReader;
                if (jsonReader != null) {
                    jsonReader.close();
                }
                throw th;
            }
        } catch (UnsupportedEncodingException e4) {
            e = e4;
            jsonReaderCreateJsonReader = null;
        } catch (Throwable th3) {
            th = th3;
            entityProviderException = null;
            if (jsonReader != null) {
                jsonReader.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public String readLink(EdmEntitySet edmEntitySet, Object obj) throws Throwable {
        EntityProviderException entityProviderException;
        JsonReader jsonReaderCreateJsonReader;
        JsonReader jsonReader = null;
        try {
            jsonReaderCreateJsonReader = createJsonReader(obj);
            try {
                try {
                    String link = new JsonLinkConsumer().readLink(jsonReaderCreateJsonReader, edmEntitySet);
                    if (jsonReaderCreateJsonReader == null) {
                        return link;
                    }
                    try {
                        jsonReaderCreateJsonReader.close();
                        return link;
                    } catch (IOException e) {
                        throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
                    }
                } catch (UnsupportedEncodingException e2) {
                    e = e2;
                    entityProviderException = new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
                    try {
                        throw entityProviderException;
                    } catch (Throwable th) {
                        th = th;
                        jsonReader = jsonReaderCreateJsonReader;
                        if (jsonReader != null) {
                            try {
                                jsonReader.close();
                            } catch (IOException e3) {
                                if (entityProviderException != null) {
                                    throw entityProviderException;
                                }
                                throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e3.getClass().getSimpleName()), e3);
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                entityProviderException = null;
                jsonReader = jsonReaderCreateJsonReader;
                if (jsonReader != null) {
                    jsonReader.close();
                }
                throw th;
            }
        } catch (UnsupportedEncodingException e4) {
            e = e4;
            jsonReaderCreateJsonReader = null;
        } catch (Throwable th3) {
            th = th3;
            entityProviderException = null;
            if (jsonReader != null) {
                jsonReader.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public List<String> readLinks(EdmEntitySet edmEntitySet, Object obj) throws Throwable {
        EntityProviderException entityProviderException;
        JsonReader jsonReaderCreateJsonReader;
        JsonReader jsonReader = null;
        try {
            jsonReaderCreateJsonReader = createJsonReader(obj);
            try {
                try {
                    List<String> links = new JsonLinkConsumer().readLinks(jsonReaderCreateJsonReader, edmEntitySet);
                    if (jsonReaderCreateJsonReader == null) {
                        return links;
                    }
                    try {
                        jsonReaderCreateJsonReader.close();
                        return links;
                    } catch (IOException e) {
                        throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
                    }
                } catch (UnsupportedEncodingException e2) {
                    e = e2;
                    entityProviderException = new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
                    try {
                        throw entityProviderException;
                    } catch (Throwable th) {
                        th = th;
                        jsonReader = jsonReaderCreateJsonReader;
                        if (jsonReader != null) {
                            try {
                                jsonReader.close();
                            } catch (IOException e3) {
                                if (entityProviderException != null) {
                                    throw entityProviderException;
                                }
                                throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e3.getClass().getSimpleName()), e3);
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                entityProviderException = null;
                jsonReader = jsonReaderCreateJsonReader;
                if (jsonReader != null) {
                    jsonReader.close();
                }
                throw th;
            }
        } catch (UnsupportedEncodingException e4) {
            e = e4;
            jsonReaderCreateJsonReader = null;
        } catch (Throwable th3) {
            th = th3;
            entityProviderException = null;
            if (jsonReader != null) {
                jsonReader.close();
            }
            throw th;
        }
    }

    private JsonReader createJsonReader(Object obj) throws UnsupportedEncodingException, EntityProviderException {
        if (obj == null) {
            throw new EntityProviderException(EntityProviderException.ILLEGAL_ARGUMENT.addContent("Got not supported NULL object as content to de-serialize."));
        }
        if (obj instanceof InputStream) {
            return new JsonReader(new InputStreamReader((InputStream) obj, "UTF-8"));
        }
        throw new EntityProviderException(EntityProviderException.ILLEGAL_ARGUMENT.addContent("Found not supported content of class '" + obj.getClass() + "' to de-serialize."));
    }
}
