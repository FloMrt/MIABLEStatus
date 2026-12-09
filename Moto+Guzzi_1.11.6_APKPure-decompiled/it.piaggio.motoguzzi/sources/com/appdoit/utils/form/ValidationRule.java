package com.appdoit.utils.form;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ValidationRule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001H&RD\u0010\u0002\u001a4\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/appdoit/utils/form/ValidationRule;", "", "validationResult", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "", "valid", "", "getValidationResult", "()Lkotlin/jvm/functions/Function2;", "check", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ValidationRule {
    boolean check(Object value);

    Function2<Object, Boolean, Unit> getValidationResult();
}
