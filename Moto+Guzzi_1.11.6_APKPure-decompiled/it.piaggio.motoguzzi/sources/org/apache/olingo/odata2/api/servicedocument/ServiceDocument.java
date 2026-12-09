package org.apache.olingo.odata2.api.servicedocument;

import java.util.List;
import org.apache.olingo.odata2.api.edm.EdmEntitySetInfo;
import org.apache.olingo.odata2.api.ep.EntityProviderException;

/* JADX INFO: loaded from: classes5.dex */
public interface ServiceDocument {
    AtomInfo getAtomInfo();

    List<EdmEntitySetInfo> getEntitySetsInfo() throws EntityProviderException;
}
