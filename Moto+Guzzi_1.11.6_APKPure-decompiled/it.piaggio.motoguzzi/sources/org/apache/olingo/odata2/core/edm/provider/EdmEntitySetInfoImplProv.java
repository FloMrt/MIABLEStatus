package org.apache.olingo.odata2.core.edm.provider;

import java.net.URI;
import java.net.URISyntaxException;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmEntitySetInfo;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.provider.EntityContainerInfo;
import org.apache.olingo.odata2.api.edm.provider.EntitySet;
import org.apache.olingo.odata2.core.commons.Encoder;

/* JADX INFO: loaded from: classes5.dex */
public class EdmEntitySetInfoImplProv implements EdmEntitySetInfo {
    private final String entityContainerName;
    private final String entitySetName;
    private final URI entitySetUri;
    private final boolean isDefaultEntityContainer;

    public EdmEntitySetInfoImplProv(EntitySet entitySet, EntityContainerInfo entityContainerInfo) throws EdmException {
        String name = entityContainerInfo.getName();
        this.entityContainerName = name;
        boolean zIsDefaultEntityContainer = entityContainerInfo.isDefaultEntityContainer();
        this.isDefaultEntityContainer = zIsDefaultEntityContainer;
        String name2 = entitySet.getName();
        this.entitySetName = name2;
        try {
            if (zIsDefaultEntityContainer) {
                this.entitySetUri = new URI(Encoder.encode(name2));
                return;
            }
            this.entitySetUri = new URI(Encoder.encode(name + Edm.DELIMITER + name2));
        } catch (URISyntaxException e) {
            throw new EdmException(EdmException.COMMON, e);
        }
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmEntitySetInfo
    public String getEntityContainerName() {
        return this.entityContainerName;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmEntitySetInfo
    public String getEntitySetName() {
        return this.entitySetName;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmEntitySetInfo
    public boolean isDefaultEntityContainer() {
        return this.isDefaultEntityContainer;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmEntitySetInfo
    public URI getEntitySetUri() {
        return this.entitySetUri;
    }
}
