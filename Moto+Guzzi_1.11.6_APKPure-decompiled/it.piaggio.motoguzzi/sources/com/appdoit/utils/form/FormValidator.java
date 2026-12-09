package com.appdoit.utils.form;

import android.util.Log;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FormValidator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006J\u001a\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0002J\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0001J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0006JN\u0010\u0010\u001a\u00020\t2&\u0010\u0011\u001a\"\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005j\u0010\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006`\u00072\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u0015H\u0002J$\u0010\u0010\u001a\u00020\t2\u001c\b\u0002\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u0015R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/appdoit/utils/form/FormValidator;", "", "<init>", "()V", "validatorRules", "Ljava/util/HashMap;", "Lcom/appdoit/utils/form/ValidationRule;", "Lkotlin/collections/HashMap;", "validateInternal", "", "value", "validationRule", "validate", "obj", "addObjectWithRule", "", "validateAll", "map", "errorMessages", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "appdoitUtils_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FormValidator {
    private final HashMap<Object, ValidationRule> validatorRules = new HashMap<>();

    public final boolean validateInternal(Object value, ValidationRule validationRule) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (validationRule == null) {
            throw new IllegalArgumentException("Validation rule for " + value + " cannot be null!");
        }
        boolean zCheck = validationRule.check(value);
        Log.d("[DEBUG]", "Validate Rule is " + validationRule + ", validate value: " + value + ", result is " + zCheck);
        return zCheck;
    }

    private final boolean validate(Object obj, ValidationRule validationRule) {
        if (obj instanceof EditText) {
            obj = ((EditText) obj).getText().toString();
        }
        return validateInternal(obj, validationRule);
    }

    public final boolean validate(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        return validate(obj, this.validatorRules.get(obj));
    }

    public final void addObjectWithRule(Object obj, ValidationRule validationRule) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(validationRule, "validationRule");
        this.validatorRules.put(obj, validationRule);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean validateAll$default(FormValidator formValidator, HashMap map, ArrayList arrayList, int i, Object obj) {
        if ((i & 2) != 0) {
            arrayList = null;
        }
        return formValidator.validateAll(map, arrayList);
    }

    private final boolean validateAll(HashMap<? extends Object, ValidationRule> map, ArrayList<String> errorMessages) {
        int i = 0;
        for (Map.Entry<? extends Object, ValidationRule> entry : map.entrySet()) {
            if (!validate(entry.getKey(), entry.getValue())) {
                i++;
            }
        }
        Log.d("[DEBUG]", "ValidateAll result: " + i + " error");
        return i == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean validateAll$default(FormValidator formValidator, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = null;
        }
        return formValidator.validateAll(arrayList);
    }

    public final boolean validateAll(ArrayList<String> errorMessages) {
        return validateAll(this.validatorRules, errorMessages);
    }
}
