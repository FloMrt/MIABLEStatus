package org.apache.olingo.odata2.api.processor.part;

import java.io.InputStream;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.processor.ODataProcessor;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksCountUriInfo;
import org.apache.olingo.odata2.api.uri.info.GetEntitySetLinksUriInfo;
import org.apache.olingo.odata2.api.uri.info.PostUriInfo;

/* JADX INFO: loaded from: classes5.dex */
public interface EntityLinksProcessor extends ODataProcessor {
    ODataResponse countEntityLinks(GetEntitySetLinksCountUriInfo getEntitySetLinksCountUriInfo, String str) throws ODataException;

    ODataResponse createEntityLink(PostUriInfo postUriInfo, InputStream inputStream, String str, String str2) throws ODataException;

    ODataResponse readEntityLinks(GetEntitySetLinksUriInfo getEntitySetLinksUriInfo, String str) throws ODataException;
}
