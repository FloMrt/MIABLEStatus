package org.apache.olingo.odata2.api.processor.part;

import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.processor.ODataProcessor;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.api.uri.info.GetMetadataUriInfo;

/* JADX INFO: loaded from: classes5.dex */
public interface MetadataProcessor extends ODataProcessor {
    ODataResponse readMetadata(GetMetadataUriInfo getMetadataUriInfo, String str) throws ODataException;
}
