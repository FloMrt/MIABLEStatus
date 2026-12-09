package org.apache.olingo.odata2.core.edm.provider;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.olingo.odata2.api.edm.Edm;
import org.apache.olingo.odata2.api.edm.EdmAnnotatable;
import org.apache.olingo.odata2.api.edm.EdmAnnotations;
import org.apache.olingo.odata2.api.edm.EdmAssociation;
import org.apache.olingo.odata2.api.edm.EdmAssociationSet;
import org.apache.olingo.odata2.api.edm.EdmEntityContainer;
import org.apache.olingo.odata2.api.edm.EdmEntitySet;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmFunctionImport;
import org.apache.olingo.odata2.api.edm.EdmNavigationProperty;
import org.apache.olingo.odata2.api.edm.FullQualifiedName;
import org.apache.olingo.odata2.api.edm.provider.AssociationSet;
import org.apache.olingo.odata2.api.edm.provider.EntityContainer;
import org.apache.olingo.odata2.api.edm.provider.EntityContainerInfo;
import org.apache.olingo.odata2.api.edm.provider.EntitySet;
import org.apache.olingo.odata2.api.edm.provider.FunctionImport;
import org.apache.olingo.odata2.api.edm.provider.Schema;
import org.apache.olingo.odata2.api.exception.ODataException;

/* JADX INFO: loaded from: classes5.dex */
public class EdmEntityContainerImplProv implements EdmEntityContainer, EdmAnnotatable {
    private EdmAnnotations annotations;
    private EdmImplProv edm;
    private EdmEntityContainer edmExtendedEntityContainer;
    private List<EntityContainer> entityContainerHierachy;
    private EntityContainerInfo entityContainerInfo;
    private boolean isDefaultContainer;
    private Map<String, EdmEntitySet> edmEntitySets = new HashMap();
    private Map<String, EdmAssociationSet> edmAssociationSets = new HashMap();
    private Map<String, EdmFunctionImport> edmFunctionImports = new HashMap();

    public EdmEntityContainerImplProv(EdmImplProv edmImplProv, EntityContainerInfo entityContainerInfo) throws EdmException {
        this.edm = edmImplProv;
        this.entityContainerInfo = entityContainerInfo;
        this.isDefaultContainer = entityContainerInfo.isDefaultEntityContainer();
        if (entityContainerInfo.getExtendz() != null) {
            EdmEntityContainer entityContainer = edmImplProv.getEntityContainer(entityContainerInfo.getExtendz());
            this.edmExtendedEntityContainer = entityContainer;
            if (entityContainer == null) {
                throw new EdmException(EdmException.COMMON);
            }
        }
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmNamed
    public String getName() throws EdmException {
        return this.entityContainerInfo.getName();
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmEntityContainer
    public EdmEntitySet getEntitySet(String str) throws EdmException {
        EdmEntitySet entitySet = this.edmEntitySets.get(str);
        if (entitySet == null) {
            try {
                EntitySet entitySet2 = this.edm.edmProvider.getEntitySet(this.entityContainerInfo.getName(), str);
                if (entitySet2 != null) {
                    return createEntitySet(entitySet2);
                }
                EdmEntityContainer edmEntityContainer = this.edmExtendedEntityContainer;
                if (edmEntityContainer != null && (entitySet = edmEntityContainer.getEntitySet(str)) != null) {
                    this.edmEntitySets.put(str, entitySet);
                }
            } catch (ODataException e) {
                throw new EdmException(EdmException.PROVIDERPROBLEM, e);
            }
        }
        return entitySet;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmEntityContainer
    public EdmFunctionImport getFunctionImport(String str) throws EdmException {
        EdmFunctionImport functionImport = this.edmFunctionImports.get(str);
        if (functionImport == null) {
            try {
                FunctionImport functionImport2 = this.edm.edmProvider.getFunctionImport(this.entityContainerInfo.getName(), str);
                if (functionImport2 != null) {
                    EdmFunctionImport edmFunctionImportCreateFunctionImport = createFunctionImport(functionImport2);
                    this.edmFunctionImports.put(str, edmFunctionImportCreateFunctionImport);
                    return edmFunctionImportCreateFunctionImport;
                }
                EdmEntityContainer edmEntityContainer = this.edmExtendedEntityContainer;
                if (edmEntityContainer != null && (functionImport = edmEntityContainer.getFunctionImport(str)) != null) {
                    this.edmFunctionImports.put(str, functionImport);
                }
            } catch (ODataException e) {
                throw new EdmException(EdmException.PROVIDERPROBLEM, e);
            }
        }
        return functionImport;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmEntityContainer
    public EdmAssociationSet getAssociationSet(EdmEntitySet edmEntitySet, EdmNavigationProperty edmNavigationProperty) throws EdmException {
        EdmAssociation relationship = edmNavigationProperty.getRelationship();
        String str = relationship.getNamespace() + Edm.DELIMITER + relationship.getName();
        String name = edmEntitySet.getName();
        String fromRole = edmNavigationProperty.getFromRole();
        String str2 = name + ">>" + str + ">>" + fromRole;
        EdmAssociationSet edmAssociationSet = this.edmAssociationSets.get(str2);
        if (edmAssociationSet != null) {
            return edmAssociationSet;
        }
        try {
            AssociationSet associationSet = this.edm.edmProvider.getAssociationSet(this.entityContainerInfo.getName(), new FullQualifiedName(relationship.getNamespace(), relationship.getName()), name, fromRole);
            if (associationSet != null) {
                EdmAssociationSet edmAssociationSetCreateAssociationSet = createAssociationSet(associationSet);
                this.edmAssociationSets.put(str2, edmAssociationSetCreateAssociationSet);
                return edmAssociationSetCreateAssociationSet;
            }
            EdmEntityContainer edmEntityContainer = this.edmExtendedEntityContainer;
            if (edmEntityContainer != null) {
                EdmAssociationSet associationSet2 = edmEntityContainer.getAssociationSet(edmEntitySet, edmNavigationProperty);
                this.edmAssociationSets.put(str2, associationSet2);
                return associationSet2;
            }
            throw new EdmException(EdmException.COMMON);
        } catch (ODataException e) {
            throw new EdmException(EdmException.PROVIDERPROBLEM, e);
        }
    }

    private EdmEntitySet createEntitySet(EntitySet entitySet) throws EdmException {
        EdmEntitySetImplProv edmEntitySetImplProv = new EdmEntitySetImplProv(this.edm, entitySet, this);
        this.edmEntitySets.put(entitySet.getName(), edmEntitySetImplProv);
        return edmEntitySetImplProv;
    }

    private EdmFunctionImport createFunctionImport(FunctionImport functionImport) throws EdmException {
        return new EdmFunctionImportImplProv(this.edm, functionImport, this);
    }

    private EdmAssociationSet createAssociationSet(AssociationSet associationSet) throws EdmException {
        return new EdmAssociationSetImplProv(this.edm, associationSet, this);
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmEntityContainer
    public boolean isDefaultEntityContainer() {
        return this.isDefaultContainer;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotatable
    public EdmAnnotations getAnnotations() throws EdmException {
        if (this.annotations == null) {
            this.annotations = new EdmAnnotationsImplProv(this.entityContainerInfo.getAnnotationAttributes(), this.entityContainerInfo.getAnnotationElements());
        }
        return this.annotations;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmEntityContainer
    public List<EdmEntitySet> getEntitySets() throws EdmException {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<EntityContainer> it2 = getEntityContainerHierachy().iterator();
            while (it2.hasNext()) {
                Iterator<EntitySet> it3 = it2.next().getEntitySets().iterator();
                while (it3.hasNext()) {
                    arrayList.add(createEntitySet(it3.next()));
                }
            }
            return arrayList;
        } catch (ODataException e) {
            throw new EdmException(EdmException.PROVIDERPROBLEM, e);
        }
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmEntityContainer
    public List<EdmAssociationSet> getAssociationSets() throws EdmException {
        try {
            List<EntityContainer> entityContainerHierachy = getEntityContainerHierachy();
            ArrayList arrayList = new ArrayList();
            Iterator<EntityContainer> it2 = entityContainerHierachy.iterator();
            while (it2.hasNext()) {
                Iterator<AssociationSet> it3 = it2.next().getAssociationSets().iterator();
                while (it3.hasNext()) {
                    arrayList.add(createAssociationSet(it3.next()));
                }
            }
            return arrayList;
        } catch (ODataException e) {
            throw new EdmException(EdmException.PROVIDERPROBLEM, e);
        }
    }

    private Map<String, EntityContainer> getEntityContainerMap() throws ODataException {
        HashMap map = new HashMap();
        Iterator<Schema> it2 = this.edm.edmProvider.getSchemas().iterator();
        while (it2.hasNext()) {
            for (EntityContainer entityContainer : it2.next().getEntityContainers()) {
                map.put(entityContainer.getName(), entityContainer);
            }
        }
        return map;
    }

    private List<EntityContainer> getEntityContainerHierachy() throws ODataException {
        List<EntityContainer> list = this.entityContainerHierachy;
        if (list != null) {
            return list;
        }
        this.entityContainerHierachy = new ArrayList();
        Map<String, EntityContainer> entityContainerMap = getEntityContainerMap();
        String name = getName();
        while (name != null) {
            EntityContainer entityContainer = entityContainerMap.get(name);
            this.entityContainerHierachy.add(entityContainer);
            name = entityContainer.getExtendz();
        }
        if (this.entityContainerHierachy.isEmpty()) {
            throw new EdmException(EdmException.PROVIDERPROBLEM, "No container at all found.");
        }
        return this.entityContainerHierachy;
    }
}
