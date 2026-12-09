package org.apache.olingo.odata2.core.ep;

import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.exception.MessageReference;

/* JADX INFO: loaded from: classes5.dex */
public class EntityProviderProducerException extends EntityProviderException {
    private static final long serialVersionUID = 1;

    public EntityProviderProducerException(MessageReference messageReference) {
        super(messageReference);
    }

    public EntityProviderProducerException(MessageReference messageReference, Throwable th) {
        super(messageReference, th);
    }

    public EntityProviderProducerException(MessageReference messageReference, String str) {
        super(messageReference, str);
    }

    public EntityProviderProducerException(MessageReference messageReference, Throwable th, String str) {
        super(messageReference, th, str);
    }
}
