package org.apache.olingo.odata2.core.edm.provider;

import org.apache.olingo.odata2.api.edm.EdmAnnotatable;
import org.apache.olingo.odata2.api.edm.EdmAnnotations;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmReferentialConstraint;
import org.apache.olingo.odata2.api.edm.EdmReferentialConstraintRole;
import org.apache.olingo.odata2.api.edm.provider.ReferentialConstraint;

/* JADX INFO: loaded from: classes5.dex */
public class EdmReferentialConstraintImplProv implements EdmReferentialConstraint, EdmAnnotatable {
    private EdmAnnotations annotations;
    private ReferentialConstraint referentialConstraint;

    public EdmReferentialConstraintImplProv(ReferentialConstraint referentialConstraint) throws EdmException {
        this.referentialConstraint = referentialConstraint;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmReferentialConstraint
    public EdmReferentialConstraintRole getPrincipal() throws EdmException {
        return new EdmReferentialConstraintRoleImplProv(this.referentialConstraint.getPrincipal());
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmReferentialConstraint
    public EdmReferentialConstraintRole getDependent() throws EdmException {
        return new EdmReferentialConstraintRoleImplProv(this.referentialConstraint.getDependent());
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotatable
    public EdmAnnotations getAnnotations() throws EdmException {
        if (this.annotations == null) {
            this.annotations = new EdmAnnotationsImplProv(this.referentialConstraint.getAnnotationAttributes(), this.referentialConstraint.getAnnotationElements());
        }
        return this.annotations;
    }
}
