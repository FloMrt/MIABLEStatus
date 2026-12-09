package org.apache.olingo.odata2.api.edm;

import java.io.InputStream;
import java.util.List;
import org.apache.olingo.odata2.api.exception.ODataException;

/* JADX INFO: loaded from: classes5.dex */
public interface EdmServiceMetadata {
    String getDataServiceVersion() throws ODataException;

    List<EdmEntitySetInfo> getEntitySetInfos() throws ODataException;

    InputStream getMetadata() throws ODataException;
}
