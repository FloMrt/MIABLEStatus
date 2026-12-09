package com.dquid.sdk.core;

/* JADX INFO: loaded from: classes.dex */
class FormulaV1Operand {
    FormulaV1.operandType operandType;
    String value;

    FormulaV1Operand(FormulaV1.operandType operandtype, String str) {
        this.operandType = operandtype;
        this.value = str;
    }

    FormulaV1Operand(int i, String str) {
        this.operandType = FormulaV1.operandType.values()[i];
        this.value = str;
    }
}
