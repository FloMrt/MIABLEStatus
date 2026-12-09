package org.apache.olingo.odata2.core.edm.provider;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.edm.EdmAssociation;
import org.apache.olingo.odata2.api.edm.EdmComplexType;
import org.apache.olingo.odata2.api.edm.EdmEntityContainer;
import org.apache.olingo.odata2.api.edm.EdmEntitySet;
import org.apache.olingo.odata2.api.edm.EdmEntityType;
import org.apache.olingo.odata2.api.edm.EdmFunctionImport;
import org.apache.olingo.odata2.api.edm.FullQualifiedName;
import org.apache.olingo.odata2.api.edm.provider.AliasInfo;
import org.apache.olingo.odata2.api.edm.provider.Association;
import org.apache.olingo.odata2.api.edm.provider.ComplexType;
import org.apache.olingo.odata2.api.edm.provider.EdmProvider;
import org.apache.olingo.odata2.api.edm.provider.EdmProviderAccessor;
import org.apache.olingo.odata2.api.edm.provider.EntityContainer;
import org.apache.olingo.odata2.api.edm.provider.EntityContainerInfo;
import org.apache.olingo.odata2.api.edm.provider.EntitySet;
import org.apache.olingo.odata2.api.edm.provider.EntityType;
import org.apache.olingo.odata2.api.edm.provider.FunctionImport;
import org.apache.olingo.odata2.api.edm.provider.Schema;
import org.apache.olingo.odata2.api.exception.ODataException;
import org.apache.olingo.odata2.core.edm.EdmImpl;

/* JADX INFO: loaded from: classes5.dex */
public class EdmImplProv extends EdmImpl implements EdmProviderAccessor {
    protected EdmProvider edmProvider;
    private List<Schema> schemas;

    public EdmImplProv(EdmProvider edmProvider) {
        super(new EdmServiceMetadataImplProv(edmProvider));
        this.edmProvider = edmProvider;
    }

    @Override // org.apache.olingo.odata2.core.edm.EdmImpl
    protected EdmEntityContainer createEntityContainer(String str) throws ODataException {
        EntityContainerInfo entityContainerInfo = this.edmProvider.getEntityContainerInfo(str);
        if (entityContainerInfo == null) {
            return null;
        }
        return new EdmEntityContainerImplProv(this, entityContainerInfo);
    }

    @Override // org.apache.olingo.odata2.core.edm.EdmImpl
    protected EdmEntityType createEntityType(FullQualifiedName fullQualifiedName) throws ODataException {
        EntityType entityType = this.edmProvider.getEntityType(fullQualifiedName);
        if (entityType == null) {
            return null;
        }
        return new EdmEntityTypeImplProv(this, entityType, fullQualifiedName.getNamespace());
    }

    @Override // org.apache.olingo.odata2.core.edm.EdmImpl
    protected EdmComplexType createComplexType(FullQualifiedName fullQualifiedName) throws ODataException {
        ComplexType complexType = this.edmProvider.getComplexType(fullQualifiedName);
        if (complexType == null) {
            return null;
        }
        return new EdmComplexTypeImplProv(this, complexType, fullQualifiedName.getNamespace());
    }

    @Override // org.apache.olingo.odata2.core.edm.EdmImpl
    protected EdmAssociation createAssociation(FullQualifiedName fullQualifiedName) throws ODataException {
        Association association = this.edmProvider.getAssociation(fullQualifiedName);
        if (association == null) {
            return null;
        }
        return new EdmAssociationImplProv(this, association, fullQualifiedName.getNamespace());
    }

    @Override // org.apache.olingo.odata2.api.edm.provider.EdmProviderAccessor
    public EdmProvider getEdmProvider() {
        return this.edmProvider;
    }

    @Override // org.apache.olingo.odata2.core.edm.EdmImpl
    protected List<EdmEntitySet> createEntitySets() throws ODataException {
        ArrayList arrayList = new ArrayList();
        if (this.schemas == null) {
            this.schemas = this.edmProvider.getSchemas();
        }
        Iterator<Schema> it2 = this.schemas.iterator();
        while (it2.hasNext()) {
            for (EntityContainer entityContainer : it2.next().getEntityContainers()) {
                Iterator<EntitySet> it3 = entityContainer.getEntitySets().iterator();
                while (it3.hasNext()) {
                    arrayList.add(new EdmEntitySetImplProv(this, it3.next(), createEntityContainer(entityContainer.getName())));
                }
            }
        }
        return arrayList;
    }

    @Override // org.apache.olingo.odata2.core.edm.EdmImpl
    protected List<EdmFunctionImport> createFunctionImports() throws ODataException {
        ArrayList arrayList = new ArrayList();
        if (this.schemas == null) {
            this.schemas = this.edmProvider.getSchemas();
        }
        Iterator<Schema> it2 = this.schemas.iterator();
        while (it2.hasNext()) {
            for (EntityContainer entityContainer : it2.next().getEntityContainers()) {
                Iterator<FunctionImport> it3 = entityContainer.getFunctionImports().iterator();
                while (it3.hasNext()) {
                    arrayList.add(new EdmFunctionImportImplProv(this, it3.next(), createEntityContainer(entityContainer.getName())));
                }
            }
        }
        return arrayList;
    }

    @Override // org.apache.olingo.odata2.core.edm.EdmImpl
    protected Map<String, String> createAliasToNamespaceInfo() throws ODataException {
        List<AliasInfo> aliasInfos = this.edmProvider.getAliasInfos();
        HashMap map = new HashMap();
        if (aliasInfos != null) {
            for (AliasInfo aliasInfo : aliasInfos) {
                map.put(aliasInfo.getAlias(), aliasInfo.getNamespace());
            }
        }
        return map;
    }
}
