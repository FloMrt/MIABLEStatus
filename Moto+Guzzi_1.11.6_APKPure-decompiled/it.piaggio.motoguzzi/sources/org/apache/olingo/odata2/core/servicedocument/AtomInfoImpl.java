package org.apache.olingo.odata2.core.servicedocument;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.olingo.odata2.api.edm.EdmEntitySetInfo;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.provider.EntityContainerInfo;
import org.apache.olingo.odata2.api.edm.provider.EntitySet;
import org.apache.olingo.odata2.api.ep.EntityProviderException;
import org.apache.olingo.odata2.api.servicedocument.AtomInfo;
import org.apache.olingo.odata2.api.servicedocument.Collection;
import org.apache.olingo.odata2.api.servicedocument.CommonAttributes;
import org.apache.olingo.odata2.api.servicedocument.ExtensionElement;
import org.apache.olingo.odata2.api.servicedocument.Workspace;
import org.apache.olingo.odata2.core.commons.Decoder;
import org.apache.olingo.odata2.core.edm.provider.EdmEntitySetInfoImplProv;

/* JADX INFO: loaded from: classes5.dex */
public class AtomInfoImpl implements AtomInfo {
    private CommonAttributes attributes;
    private List<ExtensionElement> extensionElements;
    private List<Workspace> workspaces;

    @Override // org.apache.olingo.odata2.api.servicedocument.AtomInfo
    public CommonAttributes getCommonAttributes() {
        return this.attributes;
    }

    @Override // org.apache.olingo.odata2.api.servicedocument.AtomInfo
    public List<Workspace> getWorkspaces() {
        return this.workspaces;
    }

    @Override // org.apache.olingo.odata2.api.servicedocument.AtomInfo
    public List<ExtensionElement> getExtesionElements() {
        return this.extensionElements;
    }

    public AtomInfoImpl setWorkspaces(List<Workspace> list) {
        this.workspaces = list;
        return this;
    }

    public AtomInfoImpl setCommonAttributes(CommonAttributes commonAttributes) {
        this.attributes = commonAttributes;
        return this;
    }

    public AtomInfoImpl setExtesionElements(List<ExtensionElement> list) {
        this.extensionElements = list;
        return this;
    }

    public List<EdmEntitySetInfo> getEntitySetsInfo() throws EntityProviderException {
        ArrayList arrayList = new ArrayList();
        Iterator<Workspace> it2 = this.workspaces.iterator();
        while (it2.hasNext()) {
            Iterator<Collection> it3 = it2.next().getCollections().iterator();
            while (it3.hasNext()) {
                String[] strArrSplit = it3.next().getHref().split("\\.(?=[^.]+$)");
                try {
                    if (strArrSplit.length == 1) {
                        arrayList.add(new EdmEntitySetInfoImplProv(new EntitySet().setName(Decoder.decode(strArrSplit[0])), new EntityContainerInfo().setDefaultEntityContainer(true)));
                    } else if (strArrSplit.length == 2) {
                        arrayList.add(new EdmEntitySetInfoImplProv(new EntitySet().setName(Decoder.decode(strArrSplit[1])), new EntityContainerInfo().setName(Decoder.decode(strArrSplit[0])).setDefaultEntityContainer(false)));
                    }
                } catch (EdmException e) {
                    throw new EntityProviderException(EntityProviderException.COMMON, e);
                }
            }
        }
        return arrayList;
    }
}
