package org.apache.olingo.odata2.core.servicedocument;

import java.util.List;
import org.apache.olingo.odata2.api.servicedocument.Collection;
import org.apache.olingo.odata2.api.servicedocument.CommonAttributes;
import org.apache.olingo.odata2.api.servicedocument.ExtensionElement;
import org.apache.olingo.odata2.api.servicedocument.Title;
import org.apache.olingo.odata2.api.servicedocument.Workspace;

/* JADX INFO: loaded from: classes5.dex */
public class WorkspaceImpl implements Workspace {
    private CommonAttributes attributes;
    private List<Collection> collections;
    private List<ExtensionElement> extensionElements;
    private Title title;

    @Override // org.apache.olingo.odata2.api.servicedocument.Workspace
    public Title getTitle() {
        return this.title;
    }

    @Override // org.apache.olingo.odata2.api.servicedocument.Workspace
    public List<Collection> getCollections() {
        return this.collections;
    }

    @Override // org.apache.olingo.odata2.api.servicedocument.Workspace
    public CommonAttributes getCommonAttributes() {
        return this.attributes;
    }

    @Override // org.apache.olingo.odata2.api.servicedocument.Workspace
    public List<ExtensionElement> getExtesionElements() {
        return this.extensionElements;
    }

    public WorkspaceImpl setTitle(Title title) {
        this.title = title;
        return this;
    }

    public WorkspaceImpl setCollections(List<Collection> list) {
        this.collections = list;
        return this;
    }

    public WorkspaceImpl setAttributes(CommonAttributes commonAttributes) {
        this.attributes = commonAttributes;
        return this;
    }

    public WorkspaceImpl setExtesionElements(List<ExtensionElement> list) {
        this.extensionElements = list;
        return this;
    }
}
