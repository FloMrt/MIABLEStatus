package org.apache.olingo.odata2.core.uri.expression;

import java.util.ArrayList;
import java.util.List;
import org.apache.olingo.odata2.api.edm.EdmSimpleType;
import org.apache.olingo.odata2.api.edm.EdmType;
import org.apache.olingo.odata2.api.edm.EdmTypeKind;

/* JADX INFO: loaded from: classes5.dex */
public class ParameterSet {
    private EdmSimpleType furtherType;
    private EdmType returnType;
    public ArrayList<EdmSimpleType> types;

    public ParameterSet(EdmType edmType, EdmSimpleType edmSimpleType) {
        this.returnType = null;
        ArrayList<EdmSimpleType> arrayList = new ArrayList<>();
        this.types = arrayList;
        this.furtherType = null;
        this.returnType = edmType;
        arrayList.add(edmSimpleType);
    }

    public ParameterSet(EdmSimpleType edmSimpleType, EdmSimpleType edmSimpleType2, EdmSimpleType edmSimpleType3) {
        this.returnType = null;
        ArrayList<EdmSimpleType> arrayList = new ArrayList<>();
        this.types = arrayList;
        this.furtherType = null;
        this.returnType = edmSimpleType;
        arrayList.add(edmSimpleType2);
        this.types.add(edmSimpleType3);
    }

    public ParameterSet(EdmSimpleType edmSimpleType, EdmSimpleType edmSimpleType2, EdmSimpleType edmSimpleType3, EdmSimpleType edmSimpleType4) {
        this.returnType = null;
        ArrayList<EdmSimpleType> arrayList = new ArrayList<>();
        this.types = arrayList;
        this.furtherType = null;
        this.returnType = edmSimpleType;
        arrayList.add(edmSimpleType2);
        this.types.add(edmSimpleType3);
        this.types.add(edmSimpleType4);
    }

    public EdmType getReturnType() {
        return this.returnType;
    }

    public EdmSimpleType getFurtherType() {
        return this.furtherType;
    }

    public ParameterSet setFurtherType(EdmSimpleType edmSimpleType) {
        this.furtherType = edmSimpleType;
        return this;
    }

    public boolean equals(List<EdmType> list, boolean z) throws ExpressionParserInternalError {
        EdmSimpleType edmSimpleType;
        int size = list.size();
        int size2 = this.types.size();
        if (size < size2) {
            return false;
        }
        if (size > size2 && this.furtherType == null) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            EdmType edmType = list.get(i);
            if (edmType == null) {
                return false;
            }
            if (i < size2) {
                edmSimpleType = this.types.get(i);
            } else {
                edmSimpleType = this.furtherType;
            }
            if (!edmType.equals(edmSimpleType) && (!z || edmType.getKind() != EdmTypeKind.SIMPLE || !edmSimpleType.isCompatible((EdmSimpleType) edmType))) {
                return false;
            }
        }
        return true;
    }
}
