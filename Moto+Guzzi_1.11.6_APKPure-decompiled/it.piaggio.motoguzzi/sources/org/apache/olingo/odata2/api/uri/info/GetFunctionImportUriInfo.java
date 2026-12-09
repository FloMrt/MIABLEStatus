package org.apache.olingo.odata2.api.uri.info;

import java.util.Map;
import org.apache.olingo.odata2.api.edm.EdmFunctionImport;
import org.apache.olingo.odata2.api.edm.EdmLiteral;

/* JADX INFO: loaded from: classes5.dex */
public interface GetFunctionImportUriInfo {
    Map<String, String> getCustomQueryOptions();

    String getFormat();

    EdmFunctionImport getFunctionImport();

    Map<String, EdmLiteral> getFunctionImportParameters();
}
