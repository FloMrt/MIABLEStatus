package com.dquid.sdk.core;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class FormulaV1Utils {
    private static final String inKey = "initialValue";
    private static final String inputKeyDQuidFormula = "in";
    private static final String resultKey = "result";
    HashMap<String, FormulaV1> formulasV1ByResultKey = new HashMap<>();

    FormulaV1Utils(List<FormulaV1> list) {
        for (FormulaV1 formulaV1 : list) {
            this.formulasV1ByResultKey.put(formulaV1.resultKey, formulaV1);
        }
    }

    String getDQuidFormula() {
        return evaluateVariable(resultKey);
    }

    private String evaluateVariable(String str) {
        String formulaAsStringForFormulaV1;
        if (str == null) {
            return null;
        }
        if (str.equalsIgnoreCase(inKey)) {
            return " in ";
        }
        FormulaV1 formulaV1 = this.formulasV1ByResultKey.get(str);
        if (formulaV1 == null || (formulaAsStringForFormulaV1 = getFormulaAsStringForFormulaV1(formulaV1)) == null || formulaAsStringForFormulaV1.equals("")) {
            return null;
        }
        if (formulaV1.firstOperand.operandType == FormulaV1.operandType.variable) {
            String strEvaluateVariable = evaluateVariable(formulaV1.firstOperand.value);
            if (strEvaluateVariable == null) {
                return null;
            }
            formulaAsStringForFormulaV1 = formulaAsStringForFormulaV1.replaceAll(" " + formulaV1.firstOperand.value + " ", strEvaluateVariable);
        }
        if (formulaV1.secondOperand == null || formulaV1.secondOperand.operandType != FormulaV1.operandType.variable) {
            return formulaAsStringForFormulaV1;
        }
        String strEvaluateVariable2 = evaluateVariable(formulaV1.secondOperand.value);
        if (strEvaluateVariable2 == null) {
            return null;
        }
        return formulaAsStringForFormulaV1.replaceAll(" " + formulaV1.secondOperand.value + " ", strEvaluateVariable2);
    }

    /* JADX INFO: renamed from: com.dquid.sdk.core.FormulaV1Utils$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dquid$sdk$core$FormulaV1$operatorType;

        static {
            int[] iArr = new int[FormulaV1.operatorType.values().length];
            $SwitchMap$com$dquid$sdk$core$FormulaV1$operatorType = iArr;
            try {
                iArr[FormulaV1.operatorType.SUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dquid$sdk$core$FormulaV1$operatorType[FormulaV1.operatorType.SUB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dquid$sdk$core$FormulaV1$operatorType[FormulaV1.operatorType.MULTIPLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dquid$sdk$core$FormulaV1$operatorType[FormulaV1.operatorType.DIVIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dquid$sdk$core$FormulaV1$operatorType[FormulaV1.operatorType.POW.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dquid$sdk$core$FormulaV1$operatorType[FormulaV1.operatorType.SQRT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dquid$sdk$core$FormulaV1$operatorType[FormulaV1.operatorType.SHIFT_LEFT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dquid$sdk$core$FormulaV1$operatorType[FormulaV1.operatorType.SHIFT_RIGHT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dquid$sdk$core$FormulaV1$operatorType[FormulaV1.operatorType.AND.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$dquid$sdk$core$FormulaV1$operatorType[FormulaV1.operatorType.OR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$dquid$sdk$core$FormulaV1$operatorType[FormulaV1.operatorType.XOR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$dquid$sdk$core$FormulaV1$operatorType[FormulaV1.operatorType.REVERSE_BITS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private String getFormulaAsStringForFormulaV1(FormulaV1 formulaV1) {
        switch (AnonymousClass1.$SwitchMap$com$dquid$sdk$core$FormulaV1$operatorType[formulaV1.operator.ordinal()]) {
            case 1:
                return " ( " + formulaV1.firstOperand.value + " + " + formulaV1.secondOperand.value + " ) ";
            case 2:
                return " ( " + formulaV1.firstOperand.value + " - " + formulaV1.secondOperand.value + " ) ";
            case 3:
                return " ( " + formulaV1.firstOperand.value + " * " + formulaV1.secondOperand.value + " ) ";
            case 4:
                return " ( " + formulaV1.firstOperand.value + " / " + formulaV1.secondOperand.value + " ) ";
            case 5:
                return " pow ( " + formulaV1.firstOperand.value + " , " + formulaV1.secondOperand.value + " ) ";
            case 6:
                return " sqrt ( " + formulaV1.firstOperand.value + " ) ";
            case 7:
                return " ( " + formulaV1.firstOperand.value + " << " + formulaV1.secondOperand.value + " ) ";
            case 8:
                return " ( " + formulaV1.firstOperand.value + " >> " + formulaV1.secondOperand.value + " ) ";
            case 9:
                return " ( " + formulaV1.firstOperand.value + " & " + formulaV1.secondOperand.value + " ) ";
            case 10:
                return " ( " + formulaV1.firstOperand.value + " | " + formulaV1.secondOperand.value + " ) ";
            case 11:
                return " ( " + formulaV1.firstOperand.value + " ^ " + formulaV1.secondOperand.value + " ) ";
            case 12:
                return " reverse ( " + formulaV1.firstOperand.value + " ) ";
            default:
                return "";
        }
    }
}
