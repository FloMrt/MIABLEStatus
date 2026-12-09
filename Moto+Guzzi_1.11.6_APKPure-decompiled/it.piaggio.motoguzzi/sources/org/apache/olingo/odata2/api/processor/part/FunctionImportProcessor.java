package org.apache.olingo.odata2.api.processor.part;

import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.processor.ODataProcessor;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.api.uri.info.GetFunctionImportUriInfo;

/* JADX INFO: loaded from: classes5.dex */
public interface FunctionImportProcessor extends ODataProcessor {
    ODataResponse executeFunctionImport(GetFunctionImportUriInfo getFunctionImportUriInfo, String str) throws ODataException;
}
