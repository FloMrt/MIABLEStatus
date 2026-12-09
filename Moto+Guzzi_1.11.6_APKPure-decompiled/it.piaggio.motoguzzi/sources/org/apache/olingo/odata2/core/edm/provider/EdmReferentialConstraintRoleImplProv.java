package org.apache.olingo.odata2.core.edm.provider;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.olingo.odata2.api.edm.EdmAnnotatable;
import org.apache.olingo.odata2.api.edm.EdmAnnotations;
import org.apache.olingo.odata2.api.edm.EdmException;
import org.apache.olingo.odata2.api.edm.EdmReferentialConstraintRole;
import org.apache.olingo.odata2.api.edm.provider.PropertyRef;
import org.apache.olingo.odata2.api.edm.provider.ReferentialConstraintRole;

/* JADX INFO: loaded from: classes5.dex */
public class EdmReferentialConstraintRoleImplProv implements EdmReferentialConstraintRole, EdmAnnotatable {
    private EdmAnnotations annotations;
    private List<String> refNames;
    private ReferentialConstraintRole role;

    public EdmReferentialConstraintRoleImplProv(ReferentialConstraintRole referentialConstraintRole) throws EdmException {
        this.role = referentialConstraintRole;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmReferentialConstraintRole
    public String getRole() {
        return this.role.getRole();
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmReferentialConstraintRole
    public List<String> getPropertyRefNames() {
        if (this.refNames == null) {
            this.refNames = new ArrayList();
            Iterator<PropertyRef> it2 = this.role.getPropertyRefs().iterator();
            while (it2.hasNext()) {
                this.refNames.add(it2.next().getName());
            }
        }
        return this.refNames;
    }

    @Override // org.apache.olingo.odata2.api.edm.EdmAnnotatable
    public EdmAnnotations getAnnotations() throws EdmException {
        if (this.annotations == null) {
            this.annotations = new EdmAnnotationsImplProv(this.role.getAnnotationAttributes(), this.role.getAnnotationElements());
        }
        return this.annotations;
    }
}
