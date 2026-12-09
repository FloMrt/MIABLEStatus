package org.apache.olingo.odata2.api.servicedocument;

import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public interface ServiceDocumentParser {
    ServiceDocument parseXml(InputStream inputStream) throws ServiceDocumentParserException;
}
