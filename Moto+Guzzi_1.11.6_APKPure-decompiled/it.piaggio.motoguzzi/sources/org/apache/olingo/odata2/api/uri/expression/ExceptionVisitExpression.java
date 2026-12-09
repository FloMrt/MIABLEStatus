package org.apache.olingo.odata2.api.uri.expression;

import com.google.android.gms.stats.CodePackage;
import org.apache.olingo.odata2.api.exception.MessageReference;
import org.apache.olingo.odata2.api.exception.ODataMessageException;

/* JADX INFO: loaded from: classes5.dex */
public class ExceptionVisitExpression extends ODataMessageException {
    public static final MessageReference COMMON = createMessageReference(ExceptionVisitExpression.class, CodePackage.COMMON);
    private static final long serialVersionUID = 7701;
    private CommonExpression filterTree;

    public ExceptionVisitExpression() {
        super(COMMON);
    }

    public ExceptionVisitExpression(MessageReference messageReference) {
        super(messageReference);
    }

    public ExceptionVisitExpression(MessageReference messageReference, Throwable th) {
        super(messageReference, th);
    }

    public CommonExpression getFilterTree() {
        return this.filterTree;
    }

    public void setFilterTree(CommonExpression commonExpression) {
        this.filterTree = commonExpression;
    }
}
