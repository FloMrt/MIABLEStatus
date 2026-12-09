package org.apache.olingo.odata2.api.processor.part;

import java.io.InputStream;
import java.util.List;
import org.apache.olingo.odata2.api.batch.BatchHandler;
import org.apache.olingo.odata2.api.batch.BatchResponsePart;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.api.processor.ODataProcessor;
import org.apache.olingo.odata2.api.processor.ODataRequest;
import org.apache.olingo.odata2.api.processor.ODataResponse;

/* JADX INFO: loaded from: classes5.dex */
public interface BatchProcessor extends ODataProcessor {
    ODataResponse executeBatch(BatchHandler batchHandler, String str, InputStream inputStream) throws ODataException;

    BatchResponsePart executeChangeSet(BatchHandler batchHandler, List<ODataRequest> list) throws ODataException;
}
