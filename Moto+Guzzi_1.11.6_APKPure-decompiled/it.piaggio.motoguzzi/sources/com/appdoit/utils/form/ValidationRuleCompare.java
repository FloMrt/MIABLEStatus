package com.appdoit.utils.form;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidationRule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00126\u0010\u0005\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006\u0012:\b\u0002\u0010\f\u001a4\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\rH\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013RA\u0010\u0005\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015RF\u0010\f\u001a4\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/appdoit/utils/form/ValidationRuleCompare;", "Lcom/appdoit/utils/form/ValidationRule;", "getValueToCompare", "Lkotlin/Function0;", "", "comparator", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "valueToCompare", "", "validationResult", "", "valid", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "getGetValueToCompare", "()Lkotlin/jvm/functions/Function0;", "getComparator", "()Lkotlin/jvm/functions/Function2;", "getValidationResult", "check", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ValidationRuleCompare implements ValidationRule {
    private final Function2<String, String, Boolean> comparator;
    private final Function0<String> getValueToCompare;
    private final Function2<Object, Boolean, Unit> validationResult;

    /* JADX WARN: Multi-variable type inference failed */
    public ValidationRuleCompare(Function0<String> getValueToCompare, Function2<? super String, ? super String, Boolean> comparator, Function2<Object, ? super Boolean, Unit> function2) {
        Intrinsics.checkNotNullParameter(getValueToCompare, "getValueToCompare");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        this.getValueToCompare = getValueToCompare;
        this.comparator = comparator;
        this.validationResult = function2;
    }

    public /* synthetic */ ValidationRuleCompare(Function0 function0, Function2 function2, Function2 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, function2, (i & 4) != 0 ? null : function3);
    }

    public final Function0<String> getGetValueToCompare() {
        return this.getValueToCompare;
    }

    public final Function2<String, String, Boolean> getComparator() {
        return this.comparator;
    }

    @Override // com.appdoit.utils.form.ValidationRule
    public Function2<Object, Boolean, Unit> getValidationResult() {
        return this.validationResult;
    }

    @Override // com.appdoit.utils.form.ValidationRule
    public boolean check(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return this.comparator.invoke(value.toString(), this.getValueToCompare.invoke()).booleanValue();
    }
}
