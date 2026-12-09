package org.apache.olingo.odata2.core.batch.v2;

import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.apache.olingo.odata2.api.batch.BatchException;
import org.apache.olingo.odata2.api.batch.BatchParserResult;
import org.apache.olingo.odata2.api.batch.BatchRequestPart;
import org.apache.olingo.odata2.api.client.batch.BatchSingleResponse;
import org.apache.olingo.odata2.api.ep.EntityProviderBatchProperties;
import org.apache.olingo.odata2.api.uri.PathInfo;
import org.apache.olingo.odata2.core.exception.ODataRuntimeException;

/* JADX INFO: loaded from: classes5.dex */
public class BatchParser {
    private final PathInfo batchRequestPathInfo;
    private final String contentTypeMime;
    private final boolean isStrict;

    public BatchParser(String str, boolean z) {
        this(str, null, z);
    }

    public BatchParser(String str, EntityProviderBatchProperties entityProviderBatchProperties, boolean z) {
        this.contentTypeMime = str;
        this.batchRequestPathInfo = entityProviderBatchProperties != null ? entityProviderBatchProperties.getPathInfo() : null;
        this.isStrict = z;
    }

    public List<BatchSingleResponse> parseBatchResponse(InputStream inputStream) throws BatchException {
        return parse(inputStream, new BatchResponseTransformator());
    }

    public List<BatchRequestPart> parseBatchRequest(InputStream inputStream) throws BatchException {
        return parse(inputStream, new BatchRequestTransformator());
    }

    private List<? extends BatchParserResult> parse(InputStream inputStream, BatchTransformator batchTransformator) throws BatchException {
        try {
            try {
                List<BatchParserResult> batch = parseBatch(inputStream, batchTransformator);
                try {
                    inputStream.close();
                    return batch;
                } catch (IOException e) {
                    throw new ODataRuntimeException(e);
                }
            } catch (IOException e2) {
                throw new ODataRuntimeException(e2);
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
                throw th;
            } catch (IOException e3) {
                throw new ODataRuntimeException(e3);
            }
        }
    }

    private List<BatchParserResult> parseBatch(InputStream inputStream, BatchTransformator batchTransformator) throws BatchException, IOException {
        String baseUri = getBaseUri();
        String boundary = BatchParserCommon.getBoundary(this.contentTypeMime, 1);
        LinkedList linkedList = new LinkedList();
        Iterator<List<Line>> it2 = splitBodyParts(inputStream, boundary).iterator();
        while (it2.hasNext()) {
            linkedList.addAll(batchTransformator.transform(new BatchBodyPart(it2.next(), boundary, this.isStrict).parse(), this.batchRequestPathInfo, baseUri));
        }
        return linkedList;
    }

    private List<List<Line>> splitBodyParts(InputStream inputStream, String str) throws BatchException, IOException {
        BatchLineReader batchLineReader = new BatchLineReader(inputStream);
        List<Line> lineList = batchLineReader.toLineList();
        batchLineReader.close();
        return BatchParserCommon.splitMessageByBoundary(lineList, str);
    }

    private String getBaseUri() throws BatchException {
        PathInfo pathInfo = this.batchRequestPathInfo;
        if (pathInfo != null && pathInfo.getServiceRoot() != null) {
            return removeLastSlash(this.batchRequestPathInfo.getServiceRoot().toASCIIString());
        }
        return "";
    }

    private String removeLastSlash(String str) {
        return str.lastIndexOf(47) == str.length() + (-1) ? str.substring(0, str.length() - 1) : str;
    }
}
