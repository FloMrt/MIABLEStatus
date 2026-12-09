package org.apache.olingo.odata2.core.edm.provider;

import org.apache.olingo.odata2.api.edm.EdmAnnotatable;
import org.apache.olingo.odata2.api.edm.EdmAnnotations;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmParameter;
import org.apache.olingo.odata2.api.edm.EdmType;
import org.apache.olingo.odata2.api.edm.provider.FunctionImportParameter;
import org.apache.olingo.odata2.core.edm.EdmSimpleTypeFacadeImpl;

/* JADX INFO: loaded from: classes5.dex */
public class EdmParameterImplProv extends EdmElementImplProv implements EdmParameter, EdmAnnotatable {
    private EdmAnnotations annotations;
    FunctionImportParameter parameter;

    public EdmParameterImplProv(EdmImplProv edmImplProv, FunctionImportParameter functionImportParameter) throws EdmException {
        super(edmImplProv, functionImportParameter.getName(), functionImportParameter.getType().getFullQualifiedName(), functionImportParameter.getFacets(), functionImportParameter.getMapping());
        this.parameter = functionImportParameter;
    }

    @Override // org.apache.olingo.odata2.core.edm.provider.EdmTypedImplProv, org.apache.olingo.odata2.api.edm.EdmTyped
    public EdmType getType() throws EdmException {
        if (this.edmType == null) {
            this.edmType = EdmSimpleTypeFacadeImpl.getEdmSimpleType(this.parameter.getType());
            if (this.edmType == null) {
                throw new EdmException(EdmException.COMMON);
            }
        }
        return this.edmType;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotatable
    public EdmAnnotations getAnnotations() throws EdmException {
        if (this.annotations == null) {
            this.annotations = new EdmAnnotationsImplProv(this.parameter.getAnnotationAttributes(), this.parameter.getAnnotationElements());
        }
        return this.annotations;
    }
}
