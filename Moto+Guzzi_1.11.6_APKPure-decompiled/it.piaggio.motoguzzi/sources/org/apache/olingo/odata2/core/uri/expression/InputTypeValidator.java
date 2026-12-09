package org.apache.olingo.odata2.core.uri.expression;

import java.util.List;
import org.apache.olingo.odata2.api.edm.EdmType;

/* JADX INFO: loaded from: classes5.dex */
public interface InputTypeValidator {
    EdmType validateParameterSet(List<ParameterSet> list, List<EdmType> list2) throws ExpressionParserInternalError;

    public static class TypePromotionValidator implements InputTypeValidator {
        @Override // org.apache.olingo.odata2.core.uri.expression.InputTypeValidator
        public EdmType validateParameterSet(List<ParameterSet> list, List<EdmType> list2) throws ExpressionParserInternalError {
            for (ParameterSet parameterSet : list) {
                if (parameterSet.equals(list2, false)) {
                    return parameterSet.getReturnType();
                }
            }
            for (ParameterSet parameterSet2 : list) {
                if (parameterSet2.equals(list2, true)) {
                    return parameterSet2.getReturnType();
                }
            }
            return null;
        }
    }
}
