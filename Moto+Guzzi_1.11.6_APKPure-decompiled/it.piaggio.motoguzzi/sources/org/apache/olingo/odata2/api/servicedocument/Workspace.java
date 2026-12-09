package org.apache.olingo.odata2.api.servicedocument;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface Workspace {
    List<Collection> getCollections();

    CommonAttributes getCommonAttributes();

    List<ExtensionElement> getExtesionElements();

    Title getTitle();
}
