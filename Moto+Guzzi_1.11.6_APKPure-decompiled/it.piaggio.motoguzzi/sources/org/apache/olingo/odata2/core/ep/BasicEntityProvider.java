package org.apache.olingo.odata2.core.ep;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.xml.stream.FactoryConfigurationError;
import javax.xml.stream.XMLStreamException;
import org.apache.olingo.odata2.api.ODataServiceVersion;
import org.apache.olingo.odata2.api.commons.HttpStatusCodes;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmLiteralKind;
import org.apache.olingo.odata2.api.edm.EdmProperty;
import org.apache.olingo.odata2.api.edm.EdmSimpleType;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeException;
import org.apache.olingo.odata2.api.edm.EdmSimpleTypeKind;
import org.apache.olingo.odata2.api.edm.provider.DataServices;
import org.apache.olingo.odata2.api.edm.provider.EntityType;
import org.apache.olingo.odata2.api.edm.provider.Property;
import org.apache.olingo.odata2.api.edm.provider.Schema;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.core.commons.XmlHelper;
import org.apache.olingo.odata2.core.ep.producer.XmlMetadataProducer;
import org.apache.olingo.odata2.core.ep.util.CircleStreamBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class BasicEntityProvider {
    private static final String DEFAULT_CHARSET = "utf-8";

    public byte[] readBinary(InputStream inputStream) throws EntityProviderException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[32767];
        while (true) {
            try {
                int i = inputStream.read(bArr);
                if (i > 0) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    inputStream.close();
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
            } catch (IOException e) {
                throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
            }
        }
    }

    public String readText(InputStream inputStream) throws EntityProviderException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charset.forName("utf-8")));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                } else {
                    bufferedReader.close();
                    return sb.toString();
                }
            } catch (IOException e) {
                throw new EntityProviderException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
            }
        }
    }

    public Object readPropertyValue(EdmProperty edmProperty, InputStream inputStream, Class<?> cls) throws EntityProviderException {
        try {
            EdmSimpleType edmSimpleType = (EdmSimpleType) edmProperty.getType();
            if (edmSimpleType == EdmSimpleTypeKind.Binary.getEdmSimpleTypeInstance()) {
                return readBinary(inputStream);
            }
            try {
                if (cls == null) {
                    return edmSimpleType.valueOfString(readText(inputStream), EdmLiteralKind.DEFAULT, edmProperty.getFacets(), edmSimpleType.getDefaultType());
                }
                return edmSimpleType.valueOfString(readText(inputStream), EdmLiteralKind.DEFAULT, edmProperty.getFacets(), cls);
            } catch (EdmException e) {
                throw new EntityProviderException(e.getMessageReference(), e);
            }
        } catch (EdmException e2) {
            throw new EntityProviderException(e2.getMessageReference(), e2);
        }
    }

    public ODataResponse writePropertyValue(EdmProperty edmProperty, Object obj) throws EntityProviderException {
        try {
            EdmSimpleType edmSimpleType = (EdmSimpleType) edmProperty.getType();
            if (edmSimpleType == EdmSimpleTypeKind.Binary.getEdmSimpleTypeInstance()) {
                String mimeType = "application/octet-stream";
                if (edmProperty.getMimeType() != null) {
                    mimeType = edmProperty.getMimeType();
                } else if (edmProperty.getMapping() != null && edmProperty.getMapping().getMediaResourceMimeTypeKey() != null) {
                    String mediaResourceMimeTypeKey = edmProperty.getMapping().getMediaResourceMimeTypeKey();
                    if (obj instanceof Map) {
                        Map map = (Map) obj;
                        Object obj2 = map.get(edmProperty.getName());
                        mimeType = (String) map.get(mediaResourceMimeTypeKey);
                        obj = obj2;
                    } else {
                        throw new EntityProviderException(EntityProviderException.COMMON);
                    }
                }
                return writeBinary(mimeType, (byte[]) obj);
            }
            try {
                return writeText(edmSimpleType.valueToString(obj, EdmLiteralKind.DEFAULT, edmProperty.getFacets()));
            } catch (EdmSimpleTypeException e) {
                throw new EntityProviderProducerException(EdmSimpleTypeException.getMessageReference(e.getMessageReference()).updateContent(e.getMessageReference().getContent(), edmProperty.getName()), e);
            }
        } catch (EdmException e2) {
            throw new EntityProviderProducerException(e2.getMessageReference(), e2);
        }
    }

    public ODataResponse writeText(String str) throws EntityProviderException {
        ODataResponse.ODataResponseBuilder oDataResponseBuilderNewBuilder = ODataResponse.newBuilder();
        if (str != null) {
            try {
                oDataResponseBuilderNewBuilder.entity(new ByteArrayInputStream(str.getBytes("utf-8")));
            } catch (UnsupportedEncodingException e) {
                throw new EntityProviderProducerException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), e);
            }
        }
        return oDataResponseBuilderNewBuilder.build();
    }

    public ODataResponse writeBinary(String str, byte[] bArr) throws EntityProviderException {
        ODataResponse.ODataResponseBuilder oDataResponseBuilderNewBuilder = ODataResponse.newBuilder();
        if (bArr != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            oDataResponseBuilderNewBuilder.contentHeader(str);
            oDataResponseBuilderNewBuilder.entity(byteArrayInputStream);
        } else {
            oDataResponseBuilderNewBuilder.status(HttpStatusCodes.NO_CONTENT);
        }
        return oDataResponseBuilderNewBuilder.build();
    }

    public ODataResponse writeMetadata(List<Schema> list, Map<String, String> map) throws EntityProviderException {
        String strCalculateDataServiceVersion;
        if (list == null) {
            strCalculateDataServiceVersion = "1.0";
        } else {
            strCalculateDataServiceVersion = calculateDataServiceVersion(list);
        }
        return writeMetadataInternal(map, strCalculateDataServiceVersion, new DataServices().setSchemas(list).setDataServiceVersion(strCalculateDataServiceVersion));
    }

    private ODataResponse writeMetadataInternal(Map<String, String> map, String str, DataServices dataServices) throws EntityProviderException {
        ODataResponse.ODataResponseBuilder oDataResponseBuilderNewBuilder = ODataResponse.newBuilder();
        CircleStreamBuffer circleStreamBuffer = new CircleStreamBuffer();
        try {
            XmlMetadataProducer.writeMetadata(dataServices, XmlHelper.getXMLOutputFactory().createXMLStreamWriter(new OutputStreamWriter(circleStreamBuffer.getOutputStream(), "utf-8")), map);
            oDataResponseBuilderNewBuilder.entity(circleStreamBuffer.getInputStream());
            oDataResponseBuilderNewBuilder.header("DataServiceVersion", str);
            return oDataResponseBuilderNewBuilder.build();
        } catch (FactoryConfigurationError e) {
            throw new EntityProviderProducerException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e.getClass().getSimpleName()), (Throwable) e);
        } catch (UnsupportedEncodingException e2) {
            throw new EntityProviderProducerException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e2.getClass().getSimpleName()), e2);
        } catch (XMLStreamException e3) {
            throw new EntityProviderProducerException(EntityProviderException.EXCEPTION_OCCURRED.addContent(e3.getClass().getSimpleName()), (Throwable) e3);
        }
    }

    public ODataResponse writeMetadata(DataServices dataServices, Map<String, String> map) throws EntityProviderException {
        return writeMetadataInternal(map, dataServices.getDataServiceVersion() == null ? ODataServiceVersion.V20 : dataServices.getDataServiceVersion(), dataServices);
    }

    private String calculateDataServiceVersion(List<Schema> list) {
        if (list != null) {
            Iterator<Schema> it2 = list.iterator();
            while (it2.hasNext()) {
                List<EntityType> entityTypes = it2.next().getEntityTypes();
                if (entityTypes != null) {
                    for (EntityType entityType : entityTypes) {
                        List<Property> properties = entityType.getProperties();
                        if (properties != null) {
                            for (Property property : properties) {
                                if (property.getCustomizableFeedMappings() != null && property.getCustomizableFeedMappings().getFcKeepInContent() != null && !property.getCustomizableFeedMappings().getFcKeepInContent().booleanValue()) {
                                    return ODataServiceVersion.V20;
                                }
                            }
                            if (entityType.getCustomizableFeedMappings() != null && entityType.getCustomizableFeedMappings().getFcKeepInContent() != null && entityType.getCustomizableFeedMappings().getFcKeepInContent().booleanValue()) {
                                return ODataServiceVersion.V20;
                            }
                        }
                    }
                }
            }
            return "1.0";
        }
        return "1.0";
    }
}
