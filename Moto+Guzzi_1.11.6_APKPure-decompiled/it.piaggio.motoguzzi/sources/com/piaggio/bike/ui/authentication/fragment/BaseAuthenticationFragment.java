package com.piaggio.bike.ui.authentication.fragment;

import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.base.BaseFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseAuthenticationFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JH\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/authentication/fragment/BaseAuthenticationFragment;", "Lcom/piaggio/bike/base/BaseFragment;", "<init>", "()V", "createOnValidationFn", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "value", "", "isValid", "", "editText", "Lcom/google/android/material/textfield/TextInputLayout;", "errorMessage", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BaseAuthenticationFragment extends BaseFragment {
    @Override // com.piaggio.bike.base.BaseFragment
    public Function2<Object, Boolean, Unit> createOnValidationFn(final TextInputLayout editText, final String errorMessage) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return new Function2() { // from class: com.piaggio.bike.ui.authentication.fragment.BaseAuthenticationFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BaseAuthenticationFragment.createOnValidationFn$lambda$0(errorMessage, editText, obj, ((Boolean) obj2).booleanValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createOnValidationFn$lambda$0(String str, TextInputLayout textInputLayout, Object value, boolean z) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!z) {
            if (!str.equals(textInputLayout.getError())) {
                textInputLayout.setError(str);
            }
        } else {
            textInputLayout.setError(null);
        }
        return Unit.INSTANCE;
    }
}
