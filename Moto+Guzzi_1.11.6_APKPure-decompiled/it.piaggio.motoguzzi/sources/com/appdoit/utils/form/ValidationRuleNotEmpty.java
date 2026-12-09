package com.appdoit.utils.form;

import android.util.Log;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidationRule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001BC\u0012:\b\u0002\u0010\u0002\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016RF\u0010\u0002\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/appdoit/utils/form/ValidationRuleNotEmpty;", "Lcom/appdoit/utils/form/ValidationRule;", "validationResult", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "value", "", "valid", "", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "getValidationResult", "()Lkotlin/jvm/functions/Function2;", "check", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ValidationRuleNotEmpty implements ValidationRule {
    private final Function2<Object, Boolean, Unit> validationResult;

    /* JADX WARN: Multi-variable type inference failed */
    public ValidationRuleNotEmpty() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ValidationRuleNotEmpty(Function2<Object, ? super Boolean, Unit> function2) {
        this.validationResult = function2;
    }

    public /* synthetic */ ValidationRuleNotEmpty(Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function2);
    }

    @Override // com.appdoit.utils.form.ValidationRule
    public Function2<Object, Boolean, Unit> getValidationResult() {
        return this.validationResult;
    }

    @Override // com.appdoit.utils.form.ValidationRule
    public boolean check(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Log.d("[DEBUG]", " Check if value " + value + " is empty");
        return value.toString().length() != 0;
    }
}
