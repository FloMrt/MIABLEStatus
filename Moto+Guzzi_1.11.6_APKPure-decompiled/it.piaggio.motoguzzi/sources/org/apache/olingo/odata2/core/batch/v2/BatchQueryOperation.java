package org.apache.olingo.odata2.core.batch.v2;

import java.util.List;
import org.apache.olingo.odata2.api.batch.BatchException;

/* JADX INFO: loaded from: classes5.dex */
public class BatchQueryOperation implements BatchPart {
    protected List<Line> body;
    protected int bodySize;
    protected Header headers;
    protected Line httpStatusLine;
    protected final boolean isStrict;
    protected List<Line> message;

    public BatchQueryOperation(List<Line> list, boolean z) {
        this.isStrict = z;
        this.message = list;
    }

    public BatchQueryOperation parse() throws BatchException {
        this.httpStatusLine = consumeHttpStatusLine(this.message);
        this.headers = BatchParserCommon.consumeHeaders(this.message);
        BatchParserCommon.consumeBlankLine(this.message, this.isStrict);
        this.body = this.message;
        return this;
    }

    protected Line consumeHttpStatusLine(List<Line> list) throws BatchException {
        if (!list.isEmpty() && !"".equals(list.get(0).toString().trim())) {
            Line line = list.get(0);
            list.remove(0);
            return line;
        }
        throw new BatchException(BatchException.MISSING_METHOD.addContent(Integer.valueOf(list.isEmpty() ? 0 : list.get(0).getLineNumber())));
    }

    public Line getHttpStatusLine() {
        return this.httpStatusLine;
    }

    public List<Line> getBody() {
        return this.body;
    }

    public int getBodySize() {
        return this.bodySize;
    }

    @Override // org.apache.olingo.odata2.core.batch.v2.BatchPart
    public Header getHeaders() {
        return this.headers;
    }

    @Override // org.apache.olingo.odata2.core.batch.v2.BatchPart
    public boolean isStrict() {
        return this.isStrict;
    }
}
