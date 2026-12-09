package org.apache.olingo.odata2.api.processor.part;

import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.processor.ODataProcessor;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.api.uri.info.GetServiceDocumentUriInfo;

/* JADX INFO: loaded from: classes5.dex */
public interface ServiceDocumentProcessor extends ODataProcessor {
    ODataResponse readServiceDocument(GetServiceDocumentUriInfo getServiceDocumentUriInfo, String str) throws ODataException;
}
