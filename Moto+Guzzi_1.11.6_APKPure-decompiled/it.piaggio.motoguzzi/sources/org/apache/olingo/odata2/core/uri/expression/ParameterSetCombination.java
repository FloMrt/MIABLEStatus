package org.apache.olingo.odata2.core.uri.expression;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.olingo.odata2.api.edm.EdmType;

/* JADX INFO: loaded from: classes5.dex */
public interface ParameterSetCombination {
    void add(ParameterSet parameterSet);

    void addFirst(ParameterSet parameterSet);

    EdmType getReturnType();

    ParameterSet validate(List<EdmType> list) throws ExpressionParserInternalError;

    public static class PSCflex implements ParameterSetCombination {
        public List<ParameterSet> combinations = new ArrayList();

        @Override // org.apache.olingo.odata2.core.uri.expression.ParameterSetCombination
        public void add(ParameterSet parameterSet) {
            this.combinations.add(parameterSet);
        }

        @Override // org.apache.olingo.odata2.core.uri.expression.ParameterSetCombination
        public EdmType getReturnType() {
            int size = this.combinations.size();
            if (size == 0) {
                return null;
            }
            if (size == 1) {
                return this.combinations.get(0).getReturnType();
            }
            EdmType returnType = this.combinations.get(0).getReturnType();
            for (int i = 1; i < size; i++) {
                if (returnType != this.combinations.get(i)) {
                    return null;
                }
            }
            return returnType;
        }

        @Override // org.apache.olingo.odata2.core.uri.expression.ParameterSetCombination
        public void addFirst(ParameterSet parameterSet) {
            List<ParameterSet> list = this.combinations;
            ArrayList arrayList = new ArrayList();
            this.combinations = arrayList;
            arrayList.add(parameterSet);
            Iterator<ParameterSet> it2 = list.iterator();
            while (it2.hasNext()) {
                this.combinations.add(it2.next());
            }
        }

        @Override // org.apache.olingo.odata2.core.uri.expression.ParameterSetCombination
        public ParameterSet validate(List<EdmType> list) throws ExpressionParserInternalError {
            if (this.combinations.isEmpty()) {
                return new ParameterSet(null, null);
            }
            for (ParameterSet parameterSet : this.combinations) {
                if (parameterSet.equals(list, false)) {
                    return parameterSet;
                }
            }
            for (ParameterSet parameterSet2 : this.combinations) {
                if (parameterSet2.equals(list, true)) {
                    return parameterSet2;
                }
            }
            return null;
        }
    }

    public static class PSCReturnTypeEqLastParameter implements ParameterSetCombination {
        @Override // org.apache.olingo.odata2.core.uri.expression.ParameterSetCombination
        public EdmType getReturnType() {
            return null;
        }

        @Override // org.apache.olingo.odata2.core.uri.expression.ParameterSetCombination
        public void add(ParameterSet parameterSet) {
            throw new IllegalStateException();
        }

        @Override // org.apache.olingo.odata2.core.uri.expression.ParameterSetCombination
        public void addFirst(ParameterSet parameterSet) {
            throw new IllegalStateException();
        }

        @Override // org.apache.olingo.odata2.core.uri.expression.ParameterSetCombination
        public ParameterSet validate(List<EdmType> list) throws ExpressionParserInternalError {
            return new ParameterSet(list.get(list.size() - 1), null);
        }
    }
}
