package org.apache.olingo.odata2.api.servicedocument;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface AtomInfo {
    CommonAttributes getCommonAttributes();

    List<ExtensionElement> getExtesionElements();

    List<Workspace> getWorkspaces();
}
