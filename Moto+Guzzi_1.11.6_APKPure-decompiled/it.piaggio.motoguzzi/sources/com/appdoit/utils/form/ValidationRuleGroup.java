package com.appdoit.utils.form;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidationRule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0003\"\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0016R\u0018\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006RF\u0010\u0007\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/appdoit/utils/form/ValidationRuleGroup;", "Lcom/appdoit/utils/form/ValidationRule;", "ruleList", "", "<init>", "([Lcom/appdoit/utils/form/ValidationRule;)V", "[Lcom/appdoit/utils/form/ValidationRule;", "validationResult", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "value", "", "valid", "", "getValidationResult", "()Lkotlin/jvm/functions/Function2;", "check", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ValidationRuleGroup implements ValidationRule {
    private final ValidationRule[] ruleList;
    private final Function2<Object, Boolean, Unit> validationResult;

    public ValidationRuleGroup(ValidationRule... ruleList) {
        Intrinsics.checkNotNullParameter(ruleList, "ruleList");
        this.ruleList = ruleList;
    }

    @Override // com.appdoit.utils.form.ValidationRule
    public Function2<Object, Boolean, Unit> getValidationResult() {
        return this.validationResult;
    }

    @Override // com.appdoit.utils.form.ValidationRule
    public boolean check(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        for (ValidationRule validationRule : this.ruleList) {
            if (!validationRule.check(value)) {
                Function2<Object, Boolean, Unit> validationResult = validationRule.getValidationResult();
                if (validationResult != null) {
                    validationResult.invoke(value, false);
                }
                return false;
            }
            Function2<Object, Boolean, Unit> validationResult2 = validationRule.getValidationResult();
            if (validationResult2 != null) {
                validationResult2.invoke(value, true);
            }
        }
        return true;
    }
}
