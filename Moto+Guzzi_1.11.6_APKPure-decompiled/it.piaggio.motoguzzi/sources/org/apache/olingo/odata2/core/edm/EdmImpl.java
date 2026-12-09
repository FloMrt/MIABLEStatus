package org.apache.olingo.odata2.core.edm;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmAssociation;
import org.apache.olingo.odata2.api.edm.EdmComplexType;
import org.apache.olingo.odata2.api.edm.EdmEntityContainer;
import org.apache.olingo.odata2.api.edm.EdmEntitySet;
import org.apache.olingo.odata2.api.edm.EdmEntityType;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmFunctionImport;
import org.apache.olingo.odata2.api.edm.EdmServiceMetadata;
import org.apache.olingo.odata2.api.edm.FullQualifiedName;
import org.apache.olingo.odata2.api.exception.ODataException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class EdmImpl implements Edm {
    private Map<String, String> aliasToNamespaceInfo;
    private List<EdmEntitySet> edmEntitySets;
    private List<EdmFunctionImport> edmFunctionImports;
    protected EdmServiceMetadata edmServiceMetadata;
    private Map<String, EdmEntityContainer> edmEntityContainers = new HashMap();
    private Map<FullQualifiedName, EdmEntityType> edmEntityTypes = new HashMap();
    private Map<FullQualifiedName, EdmComplexType> edmComplexTypes = new HashMap();
    private Map<FullQualifiedName, EdmAssociation> edmAssociations = new HashMap();

    protected abstract Map<String, String> createAliasToNamespaceInfo() throws ODataException;

    protected abstract EdmAssociation createAssociation(FullQualifiedName fullQualifiedName) throws ODataException;

    protected abstract EdmComplexType createComplexType(FullQualifiedName fullQualifiedName) throws ODataException;

    protected abstract EdmEntityContainer createEntityContainer(String str) throws ODataException;

    protected abstract List<EdmEntitySet> createEntitySets() throws ODataException;

    protected abstract EdmEntityType createEntityType(FullQualifiedName fullQualifiedName) throws ODataException;

    protected abstract List<EdmFunctionImport> createFunctionImports() throws ODataException;

    public EdmImpl(EdmServiceMetadata edmServiceMetadata) {
        this.edmServiceMetadata = edmServiceMetadata;
    }

    @Override // org.apache.olingo.odata2.api.edm.Edm
    public EdmEntityContainer getEntityContainer(String str) throws EdmException {
        if (this.edmEntityContainers.containsKey(str)) {
            return this.edmEntityContainers.get(str);
        }
        try {
            EdmEntityContainer edmEntityContainerCreateEntityContainer = createEntityContainer(str);
            if (edmEntityContainerCreateEntityContainer != null) {
                if (str == null && this.edmEntityContainers.containsKey(edmEntityContainerCreateEntityContainer.getName())) {
                    EdmEntityContainer edmEntityContainer = this.edmEntityContainers.get(edmEntityContainerCreateEntityContainer.getName());
                    this.edmEntityContainers.put(str, edmEntityContainer);
                    return edmEntityContainer;
                }
                if (this.edmEntityContainers.containsKey(null) && this.edmEntityContainers.get(null) != null && str != null && str.equals(this.edmEntityContainers.get(null).getName())) {
                    EdmEntityContainer edmEntityContainer2 = this.edmEntityContainers.get(null);
                    this.edmEntityContainers.put(str, edmEntityContainer2);
                    return edmEntityContainer2;
                }
                this.edmEntityContainers.put(str, edmEntityContainerCreateEntityContainer);
            }
            return edmEntityContainerCreateEntityContainer;
        } catch (EdmException e) {
            throw e;
        } catch (ODataException e2) {
            throw new EdmException(EdmException.COMMON, e2);
        }
    }

    @Override // org.apache.olingo.odata2.api.edm.Edm
    public EdmEntityType getEntityType(String str, String str2) throws EdmException {
        FullQualifiedName fullQualifiedName = new FullQualifiedName(getNamespaceForAlias(str), str2);
        if (this.edmEntityTypes.containsKey(fullQualifiedName)) {
            return this.edmEntityTypes.get(fullQualifiedName);
        }
        try {
            EdmEntityType edmEntityTypeCreateEntityType = createEntityType(fullQualifiedName);
            if (edmEntityTypeCreateEntityType != null) {
                this.edmEntityTypes.put(fullQualifiedName, edmEntityTypeCreateEntityType);
            }
            return edmEntityTypeCreateEntityType;
        } catch (EdmException e) {
            throw e;
        } catch (ODataException e2) {
            throw new EdmException(EdmException.COMMON, e2);
        }
    }

    private String getNamespaceForAlias(String str) throws EdmException {
        if (this.aliasToNamespaceInfo == null) {
            try {
                Map<String, String> mapCreateAliasToNamespaceInfo = createAliasToNamespaceInfo();
                this.aliasToNamespaceInfo = mapCreateAliasToNamespaceInfo;
                if (mapCreateAliasToNamespaceInfo == null) {
                    this.aliasToNamespaceInfo = new HashMap();
                }
            } catch (EdmException e) {
                throw e;
            } catch (ODataException e2) {
                throw new EdmException(EdmException.COMMON, e2);
            }
        }
        String str2 = this.aliasToNamespaceInfo.get(str);
        return str2 == null ? str : str2;
    }

    @Override // org.apache.olingo.odata2.api.edm.Edm
    public EdmComplexType getComplexType(String str, String str2) throws EdmException {
        FullQualifiedName fullQualifiedName = new FullQualifiedName(getNamespaceForAlias(str), str2);
        if (this.edmComplexTypes.containsKey(fullQualifiedName)) {
            return this.edmComplexTypes.get(fullQualifiedName);
        }
        try {
            EdmComplexType edmComplexTypeCreateComplexType = createComplexType(fullQualifiedName);
            if (edmComplexTypeCreateComplexType != null) {
                this.edmComplexTypes.put(fullQualifiedName, edmComplexTypeCreateComplexType);
            }
            return edmComplexTypeCreateComplexType;
        } catch (EdmException e) {
            throw e;
        } catch (ODataException e2) {
            throw new EdmException(EdmException.COMMON, e2);
        }
    }

    @Override // org.apache.olingo.odata2.api.edm.Edm
    public EdmAssociation getAssociation(String str, String str2) throws EdmException {
        FullQualifiedName fullQualifiedName = new FullQualifiedName(getNamespaceForAlias(str), str2);
        if (this.edmAssociations.containsKey(fullQualifiedName)) {
            return this.edmAssociations.get(fullQualifiedName);
        }
        try {
            EdmAssociation edmAssociationCreateAssociation = createAssociation(fullQualifiedName);
            if (edmAssociationCreateAssociation != null) {
                this.edmAssociations.put(fullQualifiedName, edmAssociationCreateAssociation);
            }
            return edmAssociationCreateAssociation;
        } catch (EdmException e) {
            throw e;
        } catch (ODataException e2) {
            throw new EdmException(EdmException.COMMON, e2);
        }
    }

    @Override // org.apache.olingo.odata2.api.edm.Edm
    public EdmServiceMetadata getServiceMetadata() {
        return this.edmServiceMetadata;
    }

    @Override // org.apache.olingo.odata2.api.edm.Edm
    public EdmEntityContainer getDefaultEntityContainer() throws EdmException {
        return getEntityContainer(null);
    }

    @Override // org.apache.olingo.odata2.api.edm.Edm
    public List<EdmEntitySet> getEntitySets() throws EdmException {
        try {
            if (this.edmEntitySets == null) {
                this.edmEntitySets = createEntitySets();
            }
            return this.edmEntitySets;
        } catch (EdmException e) {
            throw e;
        } catch (ODataException e2) {
            throw new EdmException(EdmException.COMMON, e2);
        }
    }

    @Override // org.apache.olingo.odata2.api.edm.Edm
    public List<EdmFunctionImport> getFunctionImports() throws EdmException {
        try {
            if (this.edmFunctionImports == null) {
                this.edmFunctionImports = createFunctionImports();
            }
            return this.edmFunctionImports;
        } catch (EdmException e) {
            throw e;
        } catch (ODataException e2) {
            throw new EdmException(EdmException.COMMON, e2);
        }
    }
}
