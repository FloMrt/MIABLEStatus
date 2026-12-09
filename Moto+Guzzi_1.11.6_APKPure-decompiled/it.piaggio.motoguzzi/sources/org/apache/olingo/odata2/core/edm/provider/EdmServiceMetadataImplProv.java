package org.apache.olingo.odata2.core.edm.provider;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.xml.stream.XMLStreamException;
import org.apache.olingo.odata2.api.ODataServiceVersion;
import org.apache.olingo.odata2.api.edm.EdmEntitySetInfo;
import org.apache.olingo.odata2.api.edm.EdmServiceMetadata;
import org.apache.olingo.odata2.api.edm.provider.DataServices;
import org.apache.olingo.odata2.api.edm.provider.EdmProvider;
import org.apache.olingo.odata2.api.edm.provider.EntityContainer;
import org.apache.olingo.odata2.api.edm.provider.EntitySet;
import org.apache.olingo.odata2.api.edm.provider.EntityType;
import org.apache.olingo.odata2.api.edm.provider.Property;
import org.apache.olingo.odata2.api.edm.provider.Schema;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.core.commons.XmlHelper;
import org.apache.olingo.odata2.core.ep.producer.XmlMetadataProducer;
import org.apache.olingo.odata2.core.ep.util.CircleStreamBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class EdmServiceMetadataImplProv implements EdmServiceMetadata {
    private String dataServiceVersion;
    private EdmProvider edmProvider;
    private List<EdmEntitySetInfo> entitySetInfos;
    private List<Schema> schemas;

    public EdmServiceMetadataImplProv(EdmProvider edmProvider) {
        this.edmProvider = edmProvider;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.OutputStreamWriter] */
    /* JADX WARN: Type inference failed for: r1v5 */
    @Override // org.apache.olingo.odata2.api.edm.EdmServiceMetadata
    public InputStream getMetadata() throws Throwable {
        ?? r0;
        if (this.schemas == null) {
            this.schemas = this.edmProvider.getSchemas();
        }
        CircleStreamBuffer circleStreamBuffer = new CircleStreamBuffer();
        DataServices dataServices = new DataServices();
        List<Schema> list = this.schemas;
        DataServices dataServiceVersion = dataServices.setSchemas(list).setDataServiceVersion(getDataServiceVersion());
        ?? r1 = 0;
        try {
            try {
                try {
                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(circleStreamBuffer.getOutputStream(), "UTF-8");
                    try {
                        XmlMetadataProducer.writeMetadata(dataServiceVersion, XmlHelper.getXMLOutputFactory().createXMLStreamWriter(outputStreamWriter), null);
                        InputStream inputStream = circleStreamBuffer.getInputStream();
                        try {
                            outputStreamWriter.close();
                            return inputStream;
                        } catch (IOException e) {
                            throw new EntityProviderException(EntityProviderException.COMMON, e);
                        }
                    } catch (UnsupportedEncodingException e2) {
                        e = e2;
                        throw new EntityProviderException(EntityProviderException.COMMON, e);
                    } catch (XMLStreamException e3) {
                        e = e3;
                        throw new EntityProviderException(EntityProviderException.COMMON, (Throwable) e);
                    }
                } catch (Throwable th) {
                    th = th;
                    r1 = list;
                    r0 = circleStreamBuffer;
                    if (r1 != 0) {
                        try {
                            r1.close();
                        } catch (IOException e4) {
                            if (r0 != 0) {
                                throw r0;
                            }
                            throw new EntityProviderException(EntityProviderException.COMMON, e4);
                        }
                    }
                    throw th;
                }
            } catch (XMLStreamException e5) {
                e = e5;
            } catch (UnsupportedEncodingException e6) {
                e = e6;
            } catch (Throwable th2) {
                th = th2;
                r0 = 0;
                if (r1 != 0) {
                    r1.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            circleStreamBuffer = null;
        }
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmServiceMetadata
    public String getDataServiceVersion() throws ODataException {
        if (this.schemas == null) {
            this.schemas = this.edmProvider.getSchemas();
        }
        if (this.dataServiceVersion == null) {
            this.dataServiceVersion = "1.0";
            Iterator it2 = listOrEmptyList(this.schemas).iterator();
            while (it2.hasNext()) {
                for (EntityType entityType : listOrEmptyList(((Schema) it2.next()).getEntityTypes())) {
                    for (Property property : listOrEmptyList(entityType.getProperties())) {
                        if (property.getCustomizableFeedMappings() != null) {
                            if (property.getCustomizableFeedMappings().getFcKeepInContent() != null && !property.getCustomizableFeedMappings().getFcKeepInContent().booleanValue()) {
                                this.dataServiceVersion = ODataServiceVersion.V20;
                                return ODataServiceVersion.V20;
                            }
                            if (entityType.getCustomizableFeedMappings() != null && entityType.getCustomizableFeedMappings().getFcKeepInContent() != null && entityType.getCustomizableFeedMappings().getFcKeepInContent().booleanValue()) {
                                this.dataServiceVersion = ODataServiceVersion.V20;
                                return ODataServiceVersion.V20;
                            }
                        }
                    }
                }
            }
        }
        return this.dataServiceVersion;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmServiceMetadata
    public List<EdmEntitySetInfo> getEntitySetInfos() throws ODataException {
        if (this.entitySetInfos == null) {
            this.entitySetInfos = new ArrayList();
            if (this.schemas == null) {
                this.schemas = this.edmProvider.getSchemas();
            }
            Iterator<Schema> it2 = this.schemas.iterator();
            while (it2.hasNext()) {
                for (EntityContainer entityContainer : listOrEmptyList(it2.next().getEntityContainers())) {
                    Iterator it3 = listOrEmptyList(entityContainer.getEntitySets()).iterator();
                    while (it3.hasNext()) {
                        this.entitySetInfos.add(new EdmEntitySetInfoImplProv((EntitySet) it3.next(), entityContainer));
                    }
                }
            }
        }
        return this.entitySetInfos;
    }

    private <T> List<T> listOrEmptyList(List<T> list) {
        return list == null ? Collections.EMPTY_LIST : list;
    }
}
