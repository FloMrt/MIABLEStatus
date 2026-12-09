package org.apache.olingo.odata2.api.batch;

import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.processor.ODataRequest;
import org.apache.olingo.odata2.api.processor.ODataResponse;

/* JADX INFO: loaded from: classes5.dex */
public interface BatchHandler {
    BatchResponsePart handleBatchPart(BatchRequestPart batchRequestPart) throws ODataException;

    ODataResponse handleRequest(ODataRequest oDataRequest) throws ODataException;
}
