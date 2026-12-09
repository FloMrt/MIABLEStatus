package org.apache.olingo.odata2.core.batch;

import java.util.List;
import org.apache.olingo.odata2.api.batch.BatchException;
import org.apache.olingo.odata2.api.batch.BatchResponsePart;
import org.apache.olingo.odata2.api.commons.HttpContentType;
import org.apache.olingo.odata2.api.commons.HttpStatusCodes;
import org.apache.olingo.odata2.api.processor.ODataResponse;
import org.apache.olingo.odata2.core.batch.v2.BatchLineReader;

/* JADX INFO: loaded from: classes5.dex */
public class BatchResponseWriter {
    private static final String COLON = ":";
    private static final String CRLF = "\r\n";
    private static final String SP = " ";
    private final boolean writeEntityAsInputStream;
    private BatchHelper.BodyBuilder writer;

    public BatchResponseWriter() {
        this(false);
    }

    public BatchResponseWriter(boolean z) {
        this.writer = new BatchHelper.BodyBuilder();
        this.writeEntityAsInputStream = z;
    }

    public ODataResponse writeResponse(List<BatchResponsePart> list) throws BatchException {
        Object contentAsString;
        int iCalculateLength;
        String strGenerateBoundary = BatchHelper.generateBoundary("batch");
        appendResponsePart(list, strGenerateBoundary);
        if (this.writeEntityAsInputStream) {
            contentAsString = this.writer.getContentAsStream();
            iCalculateLength = this.writer.calculateLength(contentAsString);
        } else {
            contentAsString = this.writer.getContentAsString(BatchHelper.DEFAULT_CHARSET);
            iCalculateLength = this.writer.calculateLength(contentAsString);
        }
        return ODataResponse.entity(contentAsString).status(HttpStatusCodes.ACCEPTED).header("Content-Type", "multipart/mixed; boundary=" + strGenerateBoundary).header("Content-Length", String.valueOf(iCalculateLength)).build();
    }

    private void appendChangeSet(BatchResponsePart batchResponsePart) throws BatchException {
        String strGenerateBoundary = BatchHelper.generateBoundary(BatchRequestWriter.BOUNDARY_PREAMBLE);
        this.writer.append("Content-Type").append(":").append(" ").append("multipart/mixed; boundary=" + strGenerateBoundary).append("\r\n").append("\r\n");
        for (ODataResponse oDataResponse : batchResponsePart.getResponses()) {
            this.writer.append(BatchLineReader.DOUBLE_DASH).append(strGenerateBoundary).append("\r\n");
            appendResponsePartBody(oDataResponse);
        }
        this.writer.append(BatchLineReader.DOUBLE_DASH).append(strGenerateBoundary).append(BatchLineReader.DOUBLE_DASH).append("\r\n");
    }

    private void appendResponsePart(List<BatchResponsePart> list, String str) throws BatchException {
        for (BatchResponsePart batchResponsePart : list) {
            this.writer.append(BatchLineReader.DOUBLE_DASH).append(str).append("\r\n");
            if (batchResponsePart.isChangeSet()) {
                appendChangeSet(batchResponsePart);
            } else {
                appendResponsePartBody(batchResponsePart.getResponses().get(0));
            }
        }
        this.writer.append(BatchLineReader.DOUBLE_DASH).append(str).append(BatchLineReader.DOUBLE_DASH);
    }

    private void appendResponsePartBody(ODataResponse oDataResponse) throws BatchException {
        this.writer.append("Content-Type").append(":").append(" ").append(HttpContentType.APPLICATION_HTTP).append("\r\n");
        this.writer.append(BatchHelper.HTTP_CONTENT_TRANSFER_ENCODING).append(":").append(" ").append(BatchHelper.BINARY_ENCODING).append("\r\n");
        if (oDataResponse.getHeader(BatchHelper.MIME_HEADER_CONTENT_ID) != null) {
            this.writer.append(BatchHelper.HTTP_CONTENT_ID).append(":").append(" ").append(oDataResponse.getHeader(BatchHelper.MIME_HEADER_CONTENT_ID)).append("\r\n");
        }
        this.writer.append("\r\n");
        this.writer.append(BatchRequestWriter.HTTP_1_1).append(" ").append(String.valueOf(oDataResponse.getStatus().getStatusCode())).append(" ").append(oDataResponse.getStatus().getInfo()).append("\r\n");
        appendHeader(oDataResponse);
        if (!HttpStatusCodes.NO_CONTENT.equals(oDataResponse.getStatus())) {
            BatchHelper.Body body = new BatchHelper.Body(oDataResponse);
            this.writer.append("Content-Length").append(":").append(" ").append(String.valueOf(body.getLength())).append("\r\n").append("\r\n");
            this.writer.append(body);
        } else {
            this.writer.append("\r\n");
        }
        this.writer.append("\r\n");
    }

    private void appendHeader(ODataResponse oDataResponse) {
        for (String str : oDataResponse.getHeaderNames()) {
            if (!BatchHelper.MIME_HEADER_CONTENT_ID.equalsIgnoreCase(str) && !BatchHelper.REQUEST_HEADER_CONTENT_ID.equalsIgnoreCase(str)) {
                this.writer.append(str).append(":").append(" ").append(oDataResponse.getHeader(str)).append("\r\n");
            } else if (BatchHelper.REQUEST_HEADER_CONTENT_ID.equalsIgnoreCase(str)) {
                this.writer.append(BatchHelper.HTTP_CONTENT_ID).append(":").append(" ").append(oDataResponse.getHeader(str)).append("\r\n");
            }
        }
    }
}
