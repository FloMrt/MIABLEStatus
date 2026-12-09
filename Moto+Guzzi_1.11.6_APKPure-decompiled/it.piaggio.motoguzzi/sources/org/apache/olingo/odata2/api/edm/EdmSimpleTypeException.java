package org.apache.olingo.odata2.api.edm;

import com.google.android.gms.stats.CodePackage;
import org.apache.olingo.odata2.api.exception.MessageReference;

/* JADX INFO: loaded from: classes5.dex */
public class EdmSimpleTypeException extends EdmException {
    private static final long serialVersionUID = 1;
    public static final MessageReference COMMON = createMessageReference(EdmSimpleTypeException.class, CodePackage.COMMON);
    public static final MessageReference LITERAL_KIND_MISSING = createMessageReference(EdmSimpleTypeException.class, "LITERAL_KIND_MISSING");
    public static final MessageReference LITERAL_KIND_NOT_SUPPORTED = createMessageReference(EdmSimpleTypeException.class, "LITERAL_KIND_NOT_SUPPORTED");
    public static final MessageReference LITERAL_NULL_NOT_ALLOWED = createMessageReference(EdmSimpleTypeException.class, "LITERAL_NULL_NOT_ALLOWED");
    public static final MessageReference LITERAL_ILLEGAL_CONTENT = createMessageReference(EdmSimpleTypeException.class, "LITERAL_ILLEGAL_CONTENT");
    public static final MessageReference LITERAL_FACETS_NOT_MATCHED = createMessageReference(EdmSimpleTypeException.class, "LITERAL_FACETS_NOT_MATCHED");
    public static final MessageReference LITERAL_UNCONVERTIBLE_TO_VALUE_TYPE = createMessageReference(EdmSimpleTypeException.class, "LITERAL_UNCONVERTIBLE_TO_VALUE_TYPE");
    public static final MessageReference VALUE_TYPE_NOT_SUPPORTED = createMessageReference(EdmSimpleTypeException.class, "VALUE_TYPE_NOT_SUPPORTED");
    public static final MessageReference VALUE_NULL_NOT_ALLOWED = createMessageReference(EdmSimpleTypeException.class, "VALUE_NULL_NOT_ALLOWED");
    public static final MessageReference VALUE_ILLEGAL_CONTENT = createMessageReference(EdmSimpleTypeException.class, "VALUE_ILLEGAL_CONTENT");
    public static final MessageReference VALUE_FACETS_NOT_MATCHED = createMessageReference(EdmSimpleTypeException.class, "VALUE_FACETS_NOT_MATCHED");
    public static final MessageReference PROPERTY_VALUE_NULL_NOT_ALLOWED = createMessageReference(EdmSimpleTypeException.class, "PROPERTY_VALUE_NULL_NOT_ALLOWED");
    public static final MessageReference PROPERTY_VALUE_FACETS_NOT_MATCHED = createMessageReference(EdmSimpleTypeException.class, "PROPERTY_VALUE_FACETS_NOT_MATCHED");

    public EdmSimpleTypeException(MessageReference messageReference) {
        super(messageReference);
    }

    public EdmSimpleTypeException(MessageReference messageReference, Throwable th) {
        super(messageReference, th);
    }

    public EdmSimpleTypeException(MessageReference messageReference, String str) {
        super(messageReference, str);
    }

    public EdmSimpleTypeException(MessageReference messageReference, Throwable th, String str) {
        super(messageReference, th, str);
    }

    public static MessageReference getMessageReference(MessageReference messageReference) {
        if (VALUE_NULL_NOT_ALLOWED.equals(messageReference)) {
            return PROPERTY_VALUE_NULL_NOT_ALLOWED;
        }
        return VALUE_FACETS_NOT_MATCHED.equals(messageReference) ? PROPERTY_VALUE_FACETS_NOT_MATCHED : messageReference;
    }
}
