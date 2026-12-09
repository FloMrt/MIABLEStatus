package com.appdoit.utils.form;

import android.util.Log;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValidationRule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012:\b\u0002\u0010\u0004\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RF\u0010\u0004\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/appdoit/utils/form/ValidationRuleRegex;", "Lcom/appdoit/utils/form/ValidationRule;", "regex", "", "validationResult", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "value", "", "valid", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "getValidationResult", "()Lkotlin/jvm/functions/Function2;", "pattern", "Ljava/util/regex/Pattern;", "getPattern", "()Ljava/util/regex/Pattern;", "pattern$delegate", "Lkotlin/Lazy;", "check", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ValidationRuleRegex implements ValidationRule {

    /* JADX INFO: renamed from: pattern$delegate, reason: from kotlin metadata */
    private final Lazy pattern;
    private final String regex;
    private final Function2<Object, Boolean, Unit> validationResult;

    /* JADX WARN: Multi-variable type inference failed */
    public ValidationRuleRegex(String regex, Function2<Object, ? super Boolean, Unit> function2) {
        Intrinsics.checkNotNullParameter(regex, "regex");
        this.regex = regex;
        this.validationResult = function2;
        this.pattern = LazyKt.lazy(new Function0() { // from class: com.appdoit.utils.form.ValidationRuleRegex$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ValidationRuleRegex.pattern_delegate$lambda$0(this.f$0);
            }
        });
    }

    public /* synthetic */ ValidationRuleRegex(String str, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : function2);
    }

    @Override // com.appdoit.utils.form.ValidationRule
    public Function2<Object, Boolean, Unit> getValidationResult() {
        return this.validationResult;
    }

    private final Pattern getPattern() {
        Object value = this.pattern.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Pattern) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pattern pattern_delegate$lambda$0(ValidationRuleRegex validationRuleRegex) {
        return Pattern.compile(validationRuleRegex.regex);
    }

    @Override // com.appdoit.utils.form.ValidationRule
    public boolean check(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Log.d("[DEBUG]", "Check if " + value + " is matching pattern " + this.regex);
        if (getPattern().matcher(value.toString()).matches()) {
            Log.d("[DEBUG]", "Matching.");
            return true;
        }
        Log.d("[DEBUG]", "Not Matching.");
        return false;
    }
}
