package org.apache.olingo.odata2.core.batch.v2;

import java.util.List;
import org.apache.olingo.odata2.api.batch.BatchException;

/* JADX INFO: loaded from: classes5.dex */
public class BatchChangeSetPart extends BatchQueryOperation {
    private BatchQueryOperation request;

    public BatchChangeSetPart(List<Line> list, boolean z) throws BatchException {
        super(list, z);
    }

    @Override // org.apache.olingo.odata2.core.batch.v2.BatchQueryOperation
    public BatchChangeSetPart parse() throws BatchException {
        this.headers = BatchParserCommon.consumeHeaders(this.message);
        BatchParserCommon.consumeBlankLine(this.message, this.isStrict);
        this.request = new BatchQueryOperation(this.message, this.isStrict).parse();
        return this;
    }

    public BatchQueryOperation getRequest() {
        return this.request;
    }

    @Override // org.apache.olingo.odata2.core.batch.v2.BatchQueryOperation
    public List<Line> getBody() {
        return this.request.getBody();
    }

    @Override // org.apache.olingo.odata2.core.batch.v2.BatchQueryOperation
    public Line getHttpStatusLine() {
        return this.request.getHttpStatusLine();
    }
}
