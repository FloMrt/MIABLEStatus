package org.apache.olingo.odata2.api.processor.part;

import java.io.InputStream;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.processor.ODataProcessor;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.api.uri.info.GetComplexPropertyUriInfo;
import org.apache.olingo.odata2.api.uri.info.PutMergePatchUriInfo;

/* JADX INFO: loaded from: classes5.dex */
public interface EntityComplexPropertyProcessor extends ODataProcessor {
    ODataResponse readEntityComplexProperty(GetComplexPropertyUriInfo getComplexPropertyUriInfo, String str) throws ODataException;

    ODataResponse updateEntityComplexProperty(PutMergePatchUriInfo putMergePatchUriInfo, InputStream inputStream, String str, boolean z, String str2) throws ODataException;
}
