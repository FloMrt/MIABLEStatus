package org.apache.olingo.odata2.core.batch.v2;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.apache.olingo.odata2.api.batch.BatchException;

/* JADX INFO: loaded from: classes5.dex */
public class BatchBodyPart implements BatchPart {
    private final String boundary;
    private Header headers;
    private boolean isChangeSet;
    private final boolean isStrict;
    final List<Line> remainingMessage;
    private List<BatchQueryOperation> requests;

    public BatchBodyPart(List<Line> list, String str, boolean z) throws BatchException {
        LinkedList linkedList = new LinkedList();
        this.remainingMessage = linkedList;
        this.boundary = str;
        this.isStrict = z;
        linkedList.addAll(list);
    }

    public BatchBodyPart parse() throws BatchException {
        this.headers = BatchParserCommon.consumeHeaders(this.remainingMessage);
        BatchParserCommon.consumeBlankLine(this.remainingMessage, this.isStrict);
        this.isChangeSet = isChangeSet(this.headers);
        this.requests = consumeRequest(this.remainingMessage);
        return this;
    }

    private boolean isChangeSet(Header header) throws BatchException {
        List<String> headers = header.getHeaders("Content-Type");
        if (headers.isEmpty()) {
            throw new BatchException(BatchException.MISSING_CONTENT_TYPE.addContent(Integer.valueOf(header.getLineNumber())));
        }
        Iterator<String> it2 = headers.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            if (isContentTypeMultiPartMixed(it2.next())) {
                z = true;
            }
        }
        return z;
    }

    private boolean isContentTypeMultiPartMixed(String str) {
        return BatchParserCommon.PATTERN_MULTIPART_MIXED.matcher(str).matches();
    }

    private List<BatchQueryOperation> consumeRequest(List<Line> list) throws BatchException {
        if (this.isChangeSet) {
            return consumeChangeSet(list);
        }
        return consumeQueryOperation(list);
    }

    private List<BatchQueryOperation> consumeChangeSet(List<Line> list) throws BatchException {
        List<List<Line>> listSplitChangeSet = splitChangeSet(list);
        LinkedList linkedList = new LinkedList();
        Iterator<List<Line>> it2 = listSplitChangeSet.iterator();
        while (it2.hasNext()) {
            linkedList.add(new BatchChangeSetPart(it2.next(), this.isStrict).parse());
        }
        return linkedList;
    }

    private List<List<Line>> splitChangeSet(List<Line> list) throws BatchException {
        Header.HeaderField headerField = this.headers.getHeaderField("Content-Type");
        String boundary = BatchParserCommon.getBoundary(headerField.getValueNotNull(), headerField.getLineNumber());
        validateChangeSetBoundary(boundary, this.headers);
        return BatchParserCommon.splitMessageByBoundary(list, boundary);
    }

    private List<BatchQueryOperation> consumeQueryOperation(List<Line> list) throws BatchException {
        LinkedList linkedList = new LinkedList();
        linkedList.add(new BatchQueryOperation(list, this.isStrict).parse());
        return linkedList;
    }

    private void validateChangeSetBoundary(String str, Header header) throws BatchException {
        if (str.equals(this.boundary)) {
            throw new BatchException(BatchException.INVALID_BOUNDARY.addContent(Integer.valueOf(header.getHeaderField("Content-Type").getLineNumber())));
        }
    }

    @Override // org.apache.olingo.odata2.core.batch.v2.BatchPart
    public Header getHeaders() {
        return this.headers;
    }

    @Override // org.apache.olingo.odata2.core.batch.v2.BatchPart
    public boolean isStrict() {
        return this.isStrict;
    }

    public boolean isChangeSet() {
        return this.isChangeSet;
    }

    public List<BatchQueryOperation> getRequests() {
        return this.requests;
    }
}
