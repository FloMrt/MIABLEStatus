package org.apache.olingo.odata2.api.edm.provider;

import java.io.InputStream;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.rt.RuntimeDelegate;

/* JADX INFO: loaded from: classes5.dex */
public class EdmProviderFactory {
    private EdmProviderFactory() {
    }

    public static EdmProvider getEdmProvider(InputStream inputStream, boolean z) throws EntityProviderException {
        return RuntimeDelegate.createEdmProvider(inputStream, z);
    }
}
