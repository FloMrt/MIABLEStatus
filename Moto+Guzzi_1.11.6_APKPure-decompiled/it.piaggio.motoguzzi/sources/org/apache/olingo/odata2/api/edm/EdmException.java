package org.apache.olingo.odata2.api.edm;

import com.google.android.gms.stats.CodePackage;
import org.apache.olingo.odata2.api.exception.MessageReference;
import org.apache.olingo.odata2.api.exception.ODataMessageException;

/* JADX INFO: loaded from: classes5.dex */
public class EdmException extends ODataMessageException {
    private static final long serialVersionUID = 1;
    public static final MessageReference COMMON = createMessageReference(EdmException.class, CodePackage.COMMON);
    public static final MessageReference PROVIDERPROBLEM = createMessageReference(EdmException.class, "PROVIDERPROBLEM");
    public static final MessageReference PROPERTYNOTFOUND = createMessageReference(EdmException.class, "PROPERTYNOTFOUND");
    public static final MessageReference NAVIGATIONPROPERTYNOTFOUND = createMessageReference(EdmException.class, "NAVIGATIONPROPERTYNOTFOUND");
    public static final MessageReference MUSTBENAVIGATIONPROPERTY = createMessageReference(EdmException.class, "MUSTBENAVIGATIONPROPERTY");
    public static final MessageReference MUSTBEPROPERTY = createMessageReference(EdmException.class, "MUSTBEPROPERTY");
    public static final MessageReference NAMINGERROR = createMessageReference(EdmException.class, "NAMINGERROR");

    public EdmException(MessageReference messageReference) {
        super(messageReference);
    }

    public EdmException(MessageReference messageReference, Throwable th) {
        super(messageReference, th);
    }

    public EdmException(MessageReference messageReference, String str) {
        super(messageReference, str);
    }

    public EdmException(MessageReference messageReference, Throwable th, String str) {
        super(messageReference, th, str);
    }
}
