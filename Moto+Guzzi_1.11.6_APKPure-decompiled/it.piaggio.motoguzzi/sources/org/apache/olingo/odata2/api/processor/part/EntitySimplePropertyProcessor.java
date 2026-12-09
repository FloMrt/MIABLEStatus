package org.apache.olingo.odata2.api.processor.part;

import java.io.InputStream;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.processor.ODataProcessor;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.api.uri.info.GetSimplePropertyUriInfo;
import org.apache.olingo.odata2.api.uri.info.PutMergePatchUriInfo;

/* JADX INFO: loaded from: classes5.dex */
public interface EntitySimplePropertyProcessor extends ODataProcessor {
    ODataResponse readEntitySimpleProperty(GetSimplePropertyUriInfo getSimplePropertyUriInfo, String str) throws ODataException;

    ODataResponse updateEntitySimpleProperty(PutMergePatchUriInfo putMergePatchUriInfo, InputStream inputStream, String str, String str2) throws ODataException;
}
