package org.apache.olingo.odata2.api.edm;

import java.net.URI;

/* JADX INFO: loaded from: classes5.dex */
public interface EdmEntitySetInfo {
    String getEntityContainerName();

    String getEntitySetName();

    URI getEntitySetUri();

    boolean isDefaultEntityContainer();
}
