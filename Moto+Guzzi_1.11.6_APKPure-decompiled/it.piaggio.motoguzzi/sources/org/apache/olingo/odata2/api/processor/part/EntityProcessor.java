package org.apache.olingo.odata2.api.processor.part;

import java.io.InputStream;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.processor.ODataProcessor;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.api.uri.info.DeleteUriInfo;
import org.apache.olingo.odata2.api.uri.info.GetEntityCountUriInfo;
import org.apache.olingo.odata2.api.uri.info.GetEntityUriInfo;
import org.apache.olingo.odata2.api.uri.info.PutMergePatchUriInfo;

/* JADX INFO: loaded from: classes5.dex */
public interface EntityProcessor extends ODataProcessor {
    ODataResponse deleteEntity(DeleteUriInfo deleteUriInfo, String str) throws ODataException;

    ODataResponse existsEntity(GetEntityCountUriInfo getEntityCountUriInfo, String str) throws ODataException;

    ODataResponse readEntity(GetEntityUriInfo getEntityUriInfo, String str) throws ODataException;

    ODataResponse updateEntity(PutMergePatchUriInfo putMergePatchUriInfo, InputStream inputStream, String str, boolean z, String str2) throws ODataException;
}
