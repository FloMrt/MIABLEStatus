package com.piaggio.bike.ui.sos.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.appdoit.utils.string.StringExtensionsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.vehicle.VehicleModel;
import com.piaggio.bike.databinding.LayoutSosAddContactBinding;
import com.piaggio.bike.utils.extension.LayoutInflateExtensionsKt;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: SosAddContactView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010\u0016\u001a\u00020\u000fH\u0002J\b\u0010\u0017\u001a\u00020\u000fH\u0002J\b\u0010\u0018\u001a\u00020\u000fH\u0002J\b\u0010\u0019\u001a\u00020\u000fH\u0002J\b\u0010\u001a\u001a\u00020\u000fH\u0002J\u0014\u0010\u001b\u001a\u00020\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ8\u0010\u001d\u001a\u00020\u000f20\u0010\u0010\u001a,\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u000f0\u0011J\u001e\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0013J\b\u0010\"\u001a\u00020\u000fH\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R:\u0010\u0010\u001a.\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/piaggio/bike/ui/sos/view/SosAddContactView;", "Landroid/widget/LinearLayout;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "viewBinding", "Lcom/piaggio/bike/databinding/LayoutSosAddContactBinding;", "onClickAddContactListener", "Lkotlin/Function0;", "", "onClickSendRequestListener", "Lkotlin/Function5;", "", "", "isPrimaryContact", "init", "validateFullName", "validateEmail", "validatePhone", "onRequiredFieldsChanged", "onSubmitInfo", "setOnClickAddContactListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnClickSendRequestListener", "updateView", "contactCount", "isAddingContact", "isExistPrimaryContact", "updatePrimaryContactView", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosAddContactView extends LinearLayout {
    private boolean isPrimaryContact;
    private Function0<Unit> onClickAddContactListener;
    private Function5<? super String, ? super String, ? super String, ? super String, ? super Boolean, Unit> onClickSendRequestListener;
    private LayoutSosAddContactBinding viewBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SosAddContactView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SosAddContactView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SosAddContactView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SosAddContactView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    public /* synthetic */ SosAddContactView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.view.SosAddContactView$init$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosAddContactView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, LayoutSosAddContactBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(2, LayoutSosAddContactBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/piaggio/bike/databinding/LayoutSosAddContactBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final LayoutSosAddContactBinding invoke(LayoutInflater p0, ViewGroup p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            return LayoutSosAddContactBinding.inflate(p0, p1);
        }
    }

    private final void init(Context context) {
        LinearLayout linearLayout;
        MaterialButton materialButton;
        View root;
        TextInputEditText textInputEditText;
        ImageButton imageButton;
        this.viewBinding = (LayoutSosAddContactBinding) LayoutInflateExtensionsKt.customViewInflate(this, AnonymousClass1.INSTANCE);
        setOrientation(1);
        LayoutSosAddContactBinding layoutSosAddContactBinding = this.viewBinding;
        if (layoutSosAddContactBinding != null && (imageButton = layoutSosAddContactBinding.imbAddContact) != null) {
            ViewExtensionKt.expandClickArea$default(imageButton, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
            imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.view.SosAddContactView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SosAddContactView.init$lambda$0$0(this.f$0, view);
                }
            });
        }
        LayoutSosAddContactBinding layoutSosAddContactBinding2 = this.viewBinding;
        if (layoutSosAddContactBinding2 != null && (textInputEditText = layoutSosAddContactBinding2.etFullName) != null) {
            textInputEditText.addTextChangedListener(new TextWatcher() { // from class: com.piaggio.bike.ui.sos.view.SosAddContactView$init$$inlined$addTextChangedListener$default$1
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence text, int start, int before, int count) {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                    this.this$0.onRequiredFieldsChanged();
                }
            });
        }
        LayoutSosAddContactBinding layoutSosAddContactBinding3 = this.viewBinding;
        if (layoutSosAddContactBinding3 != null && (root = layoutSosAddContactBinding3.getRoot()) != null) {
            root.post(new Runnable() { // from class: com.piaggio.bike.ui.sos.view.SosAddContactView$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    SosAddContactView.init$lambda$2(this.f$0);
                }
            });
        }
        LayoutSosAddContactBinding layoutSosAddContactBinding4 = this.viewBinding;
        if (layoutSosAddContactBinding4 != null && (materialButton = layoutSosAddContactBinding4.btnSendRequest) != null) {
            materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.view.SosAddContactView$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.onSubmitInfo();
                }
            });
        }
        LayoutSosAddContactBinding layoutSosAddContactBinding5 = this.viewBinding;
        if (layoutSosAddContactBinding5 == null || (linearLayout = layoutSosAddContactBinding5.llSetPrimary) == null) {
            return;
        }
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.view.SosAddContactView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SosAddContactView.init$lambda$4(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0$0(SosAddContactView sosAddContactView, View view) {
        Function0<Unit> function0 = sosAddContactView.onClickAddContactListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$2(SosAddContactView sosAddContactView) {
        sosAddContactView.validateFullName();
        sosAddContactView.validateEmail();
        sosAddContactView.validatePhone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$4(SosAddContactView sosAddContactView, View view) {
        sosAddContactView.isPrimaryContact = !sosAddContactView.isPrimaryContact;
        sosAddContactView.updatePrimaryContactView();
    }

    private final void validateFullName() {
        TextInputEditText textInputEditText;
        LayoutSosAddContactBinding layoutSosAddContactBinding = this.viewBinding;
        if (layoutSosAddContactBinding == null || (textInputEditText = layoutSosAddContactBinding.etFullName) == null) {
            return;
        }
        textInputEditText.addTextChangedListener(new TextWatcher() { // from class: com.piaggio.bike.ui.sos.view.SosAddContactView$validateFullName$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                TextInputLayout textInputLayout;
                TextInputLayout textInputLayout2;
                TextInputEditText textInputEditText2;
                LayoutSosAddContactBinding layoutSosAddContactBinding2 = this.this$0.viewBinding;
                boolean zHasFocus = (layoutSosAddContactBinding2 == null || (textInputEditText2 = layoutSosAddContactBinding2.etFullName) == null) ? false : textInputEditText2.hasFocus();
                if (StringExtensionsKt.isFullNameValid(String.valueOf(text)) || !zHasFocus) {
                    LayoutSosAddContactBinding layoutSosAddContactBinding3 = this.this$0.viewBinding;
                    if (layoutSosAddContactBinding3 != null && (textInputLayout = layoutSosAddContactBinding3.layoutFullName) != null) {
                        textInputLayout.setError(null);
                    }
                } else {
                    LayoutSosAddContactBinding layoutSosAddContactBinding4 = this.this$0.viewBinding;
                    if (layoutSosAddContactBinding4 != null && (textInputLayout2 = layoutSosAddContactBinding4.layoutFullName) != null) {
                        textInputLayout2.setError(this.this$0.getContext().getString(R.string.sos_add_contact_error_empty_full_name));
                    }
                }
                this.this$0.onRequiredFieldsChanged();
            }
        });
    }

    private final void validateEmail() {
        TextInputEditText textInputEditText;
        LayoutSosAddContactBinding layoutSosAddContactBinding = this.viewBinding;
        if (layoutSosAddContactBinding == null || (textInputEditText = layoutSosAddContactBinding.etEmail) == null) {
            return;
        }
        textInputEditText.addTextChangedListener(new TextWatcher() { // from class: com.piaggio.bike.ui.sos.view.SosAddContactView$validateEmail$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                TextInputLayout textInputLayout;
                TextInputLayout textInputLayout2;
                TextInputEditText textInputEditText2;
                LayoutSosAddContactBinding layoutSosAddContactBinding2 = this.this$0.viewBinding;
                boolean zHasFocus = (layoutSosAddContactBinding2 == null || (textInputEditText2 = layoutSosAddContactBinding2.etEmail) == null) ? false : textInputEditText2.hasFocus();
                if (StringExtensionsKt.isEmailValid(String.valueOf(text)) || !zHasFocus) {
                    LayoutSosAddContactBinding layoutSosAddContactBinding3 = this.this$0.viewBinding;
                    if (layoutSosAddContactBinding3 != null && (textInputLayout = layoutSosAddContactBinding3.layoutEmail) != null) {
                        textInputLayout.setError(null);
                    }
                } else {
                    LayoutSosAddContactBinding layoutSosAddContactBinding4 = this.this$0.viewBinding;
                    if (layoutSosAddContactBinding4 != null && (textInputLayout2 = layoutSosAddContactBinding4.layoutEmail) != null) {
                        textInputLayout2.setError(this.this$0.getContext().getString(R.string.sos_add_contact_error_invalid_email));
                    }
                }
                this.this$0.onRequiredFieldsChanged();
            }
        });
    }

    private final void validatePhone() {
        TextInputEditText textInputEditText;
        LayoutSosAddContactBinding layoutSosAddContactBinding = this.viewBinding;
        if (layoutSosAddContactBinding == null || (textInputEditText = layoutSosAddContactBinding.etPhoneNumber) == null) {
            return;
        }
        textInputEditText.addTextChangedListener(new TextWatcher() { // from class: com.piaggio.bike.ui.sos.view.SosAddContactView$validatePhone$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                TextInputLayout textInputLayout;
                TextInputLayout textInputLayout2;
                if (!StringExtensionsKt.isPhoneNumberValid(String.valueOf(text))) {
                    LayoutSosAddContactBinding layoutSosAddContactBinding2 = this.this$0.viewBinding;
                    if (layoutSosAddContactBinding2 != null && (textInputLayout2 = layoutSosAddContactBinding2.layoutPhoneNumber) != null) {
                        textInputLayout2.setError(this.this$0.getContext().getString(R.string.sos_add_contact_error_invalid_phone));
                    }
                } else {
                    LayoutSosAddContactBinding layoutSosAddContactBinding3 = this.this$0.viewBinding;
                    if (layoutSosAddContactBinding3 != null && (textInputLayout = layoutSosAddContactBinding3.layoutPhoneNumber) != null) {
                        textInputLayout.setError(null);
                    }
                }
                this.this$0.onRequiredFieldsChanged();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRequiredFieldsChanged() {
        MaterialButton materialButton;
        TextInputEditText textInputEditText;
        Editable text;
        TextInputEditText textInputEditText2;
        Editable text2;
        TextInputEditText textInputEditText3;
        Editable text3;
        LayoutSosAddContactBinding layoutSosAddContactBinding = this.viewBinding;
        String string = null;
        String string2 = (layoutSosAddContactBinding == null || (textInputEditText3 = layoutSosAddContactBinding.etFullName) == null || (text3 = textInputEditText3.getText()) == null) ? null : text3.toString();
        LayoutSosAddContactBinding layoutSosAddContactBinding2 = this.viewBinding;
        String string3 = (layoutSosAddContactBinding2 == null || (textInputEditText2 = layoutSosAddContactBinding2.etEmail) == null || (text2 = textInputEditText2.getText()) == null) ? null : text2.toString();
        LayoutSosAddContactBinding layoutSosAddContactBinding3 = this.viewBinding;
        if (layoutSosAddContactBinding3 != null && (textInputEditText = layoutSosAddContactBinding3.etPhoneNumber) != null && (text = textInputEditText.getText()) != null) {
            string = text.toString();
        }
        boolean zIsFullNameValid = StringExtensionsKt.isFullNameValid(string2);
        boolean zIsEmailValid = StringExtensionsKt.isEmailValid(string3);
        boolean zIsPhoneNumberValid = this.isPrimaryContact ? StringExtensionsKt.isPhoneNumberValid(string) : true;
        LayoutSosAddContactBinding layoutSosAddContactBinding4 = this.viewBinding;
        if (layoutSosAddContactBinding4 == null || (materialButton = layoutSosAddContactBinding4.btnSendRequest) == null) {
            return;
        }
        materialButton.setEnabled(zIsFullNameValid && zIsEmailValid && zIsPhoneNumberValid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSubmitInfo() {
        CheckBox checkBox;
        TextInputEditText textInputEditText;
        Editable text;
        TextInputEditText textInputEditText2;
        Editable text2;
        String string;
        TextInputEditText textInputEditText3;
        TextInputEditText textInputEditText4;
        LayoutSosAddContactBinding layoutSosAddContactBinding = this.viewBinding;
        Boolean boolValueOf = null;
        String string2 = StringsKt.trim((CharSequence) String.valueOf((layoutSosAddContactBinding == null || (textInputEditText4 = layoutSosAddContactBinding.etFullName) == null) ? null : textInputEditText4.getText())).toString();
        LayoutSosAddContactBinding layoutSosAddContactBinding2 = this.viewBinding;
        String string3 = StringsKt.trim((CharSequence) String.valueOf((layoutSosAddContactBinding2 == null || (textInputEditText3 = layoutSosAddContactBinding2.etEmail) == null) ? null : textInputEditText3.getText())).toString();
        LayoutSosAddContactBinding layoutSosAddContactBinding3 = this.viewBinding;
        String string4 = (layoutSosAddContactBinding3 == null || (textInputEditText2 = layoutSosAddContactBinding3.etPhoneNumber) == null || (text2 = textInputEditText2.getText()) == null || (string = text2.toString()) == null) ? null : StringsKt.trim((CharSequence) string).toString();
        LayoutSosAddContactBinding layoutSosAddContactBinding4 = this.viewBinding;
        String string5 = (layoutSosAddContactBinding4 == null || (textInputEditText = layoutSosAddContactBinding4.etRelationship) == null || (text = textInputEditText.getText()) == null) ? null : text.toString();
        LayoutSosAddContactBinding layoutSosAddContactBinding5 = this.viewBinding;
        if (layoutSosAddContactBinding5 != null && (checkBox = layoutSosAddContactBinding5.cbSetAsPrimary) != null) {
            boolValueOf = Boolean.valueOf(checkBox.isChecked());
        }
        Boolean bool = boolValueOf;
        Function5<? super String, ? super String, ? super String, ? super String, ? super Boolean, Unit> function5 = this.onClickSendRequestListener;
        if (function5 != null) {
            function5.invoke(string2, string3, string4, string5, bool);
        }
    }

    public final void setOnClickAddContactListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onClickAddContactListener = listener;
    }

    public final void setOnClickSendRequestListener(Function5<? super String, ? super String, ? super String, ? super String, ? super Boolean, Unit> onClickSendRequestListener) {
        Intrinsics.checkNotNullParameter(onClickSendRequestListener, "onClickSendRequestListener");
        this.onClickSendRequestListener = onClickSendRequestListener;
    }

    public final void updateView(int contactCount, boolean isAddingContact, boolean isExistPrimaryContact) {
        TextView textView;
        MaterialButton materialButton;
        LinearLayout linearLayout;
        TextInputLayout textInputLayout;
        TextInputLayout textInputLayout2;
        TextInputLayout textInputLayout3;
        TextInputLayout textInputLayout4;
        LinearLayout linearLayout2;
        TextView textView2;
        MaterialButton materialButton2;
        TextInputEditText textInputEditText;
        LayoutSosAddContactBinding layoutSosAddContactBinding;
        LinearLayout linearLayout3;
        CheckBox checkBox;
        TextInputEditText textInputEditText2;
        TextInputEditText textInputEditText3;
        TextInputLayout textInputLayout5;
        TextInputEditText textInputEditText4;
        TextInputEditText textInputEditText5;
        TextInputLayout textInputLayout6;
        LinearLayout linearLayout4;
        TextView textView3;
        MaterialButton materialButton3;
        LinearLayout linearLayout5;
        TextInputLayout textInputLayout7;
        TextInputLayout textInputLayout8;
        TextInputLayout textInputLayout9;
        TextInputLayout textInputLayout10;
        LinearLayout linearLayout6;
        TextView textView4;
        MaterialButton materialButton4;
        LinearLayout linearLayout7;
        TextInputLayout textInputLayout11;
        TextInputLayout textInputLayout12;
        TextInputLayout textInputLayout13;
        TextInputLayout textInputLayout14;
        LinearLayout linearLayout8;
        if (contactCount >= 3) {
            LayoutSosAddContactBinding layoutSosAddContactBinding2 = this.viewBinding;
            if (layoutSosAddContactBinding2 != null && (linearLayout8 = layoutSosAddContactBinding2.layoutHeader) != null) {
                ViewExtensionKt.hide(linearLayout8);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding3 = this.viewBinding;
            if (layoutSosAddContactBinding3 != null && (textInputLayout14 = layoutSosAddContactBinding3.layoutFullName) != null) {
                ViewExtensionKt.hide(textInputLayout14);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding4 = this.viewBinding;
            if (layoutSosAddContactBinding4 != null && (textInputLayout13 = layoutSosAddContactBinding4.layoutEmail) != null) {
                ViewExtensionKt.hide(textInputLayout13);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding5 = this.viewBinding;
            if (layoutSosAddContactBinding5 != null && (textInputLayout12 = layoutSosAddContactBinding5.layoutPhoneNumber) != null) {
                ViewExtensionKt.hide(textInputLayout12);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding6 = this.viewBinding;
            if (layoutSosAddContactBinding6 != null && (textInputLayout11 = layoutSosAddContactBinding6.layoutRelationship) != null) {
                ViewExtensionKt.hide(textInputLayout11);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding7 = this.viewBinding;
            if (layoutSosAddContactBinding7 != null && (linearLayout7 = layoutSosAddContactBinding7.llSetPrimary) != null) {
                ViewExtensionKt.hide(linearLayout7);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding8 = this.viewBinding;
            if (layoutSosAddContactBinding8 != null && (materialButton4 = layoutSosAddContactBinding8.btnSendRequest) != null) {
                ViewExtensionKt.hide(materialButton4);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding9 = this.viewBinding;
            if (layoutSosAddContactBinding9 == null || (textView4 = layoutSosAddContactBinding9.tvMessage) == null) {
                return;
            }
            textView4.setVisibility(0);
            textView4.setText(R.string.sos_max_contacts);
            return;
        }
        if (contactCount == 0 && !isAddingContact) {
            LayoutSosAddContactBinding layoutSosAddContactBinding10 = this.viewBinding;
            if (layoutSosAddContactBinding10 != null && (linearLayout6 = layoutSosAddContactBinding10.layoutHeader) != null) {
                ViewExtensionKt.show(linearLayout6);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding11 = this.viewBinding;
            if (layoutSosAddContactBinding11 != null && (textInputLayout10 = layoutSosAddContactBinding11.layoutFullName) != null) {
                ViewExtensionKt.hide(textInputLayout10);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding12 = this.viewBinding;
            if (layoutSosAddContactBinding12 != null && (textInputLayout9 = layoutSosAddContactBinding12.layoutEmail) != null) {
                ViewExtensionKt.hide(textInputLayout9);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding13 = this.viewBinding;
            if (layoutSosAddContactBinding13 != null && (textInputLayout8 = layoutSosAddContactBinding13.layoutPhoneNumber) != null) {
                ViewExtensionKt.hide(textInputLayout8);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding14 = this.viewBinding;
            if (layoutSosAddContactBinding14 != null && (textInputLayout7 = layoutSosAddContactBinding14.layoutRelationship) != null) {
                ViewExtensionKt.hide(textInputLayout7);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding15 = this.viewBinding;
            if (layoutSosAddContactBinding15 != null && (linearLayout5 = layoutSosAddContactBinding15.llSetPrimary) != null) {
                ViewExtensionKt.hide(linearLayout5);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding16 = this.viewBinding;
            if (layoutSosAddContactBinding16 != null && (materialButton3 = layoutSosAddContactBinding16.btnSendRequest) != null) {
                ViewExtensionKt.hide(materialButton3);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding17 = this.viewBinding;
            if (layoutSosAddContactBinding17 == null || (textView3 = layoutSosAddContactBinding17.tvMessage) == null) {
                return;
            }
            ViewExtensionKt.show(textView3);
            textView3.setText(R.string.sos_empty_contacts);
            return;
        }
        if (isAddingContact) {
            LayoutSosAddContactBinding layoutSosAddContactBinding18 = this.viewBinding;
            if (layoutSosAddContactBinding18 != null && (linearLayout4 = layoutSosAddContactBinding18.layoutHeader) != null) {
                ViewExtensionKt.show(linearLayout4);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding19 = this.viewBinding;
            if (layoutSosAddContactBinding19 != null && (textInputLayout6 = layoutSosAddContactBinding19.layoutFullName) != null) {
                ViewExtensionKt.show(textInputLayout6);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding20 = this.viewBinding;
            if (layoutSosAddContactBinding20 != null && (textInputEditText5 = layoutSosAddContactBinding20.etFullName) != null) {
                textInputEditText5.setText("");
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding21 = this.viewBinding;
            if (layoutSosAddContactBinding21 != null && (textInputEditText4 = layoutSosAddContactBinding21.etFullName) != null) {
                ViewExtensionKt.showKeyboard(textInputEditText4);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding22 = this.viewBinding;
            if (layoutSosAddContactBinding22 != null && (textInputLayout5 = layoutSosAddContactBinding22.layoutEmail) != null) {
                ViewExtensionKt.show(textInputLayout5);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding23 = this.viewBinding;
            if (layoutSosAddContactBinding23 != null && (textInputEditText3 = layoutSosAddContactBinding23.etEmail) != null) {
                textInputEditText3.setText("");
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding24 = this.viewBinding;
            if (layoutSosAddContactBinding24 != null && (textInputEditText2 = layoutSosAddContactBinding24.etPhoneNumber) != null) {
                textInputEditText2.setText("");
            }
            this.isPrimaryContact = false;
            LayoutSosAddContactBinding layoutSosAddContactBinding25 = this.viewBinding;
            if (layoutSosAddContactBinding25 != null && (checkBox = layoutSosAddContactBinding25.cbSetAsPrimary) != null) {
                checkBox.setChecked(false);
            }
            if (!isExistPrimaryContact) {
                VehicleModel associatedVehicleModel = DataManager.INSTANCE.getAssociatedVehicleModel();
                if ((associatedVehicleModel != null ? Intrinsics.areEqual((Object) associatedVehicleModel.getHasPrimaryContact(), (Object) true) : false) && (layoutSosAddContactBinding = this.viewBinding) != null && (linearLayout3 = layoutSosAddContactBinding.llSetPrimary) != null) {
                    ViewExtensionKt.show(linearLayout3);
                }
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding26 = this.viewBinding;
            if (layoutSosAddContactBinding26 != null && (textInputEditText = layoutSosAddContactBinding26.etRelationship) != null) {
                textInputEditText.setText("");
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding27 = this.viewBinding;
            if (layoutSosAddContactBinding27 != null && (materialButton2 = layoutSosAddContactBinding27.btnSendRequest) != null) {
                ViewExtensionKt.show(materialButton2);
            }
            LayoutSosAddContactBinding layoutSosAddContactBinding28 = this.viewBinding;
            if (layoutSosAddContactBinding28 == null || (textView2 = layoutSosAddContactBinding28.tvMessage) == null) {
                return;
            }
            ViewExtensionKt.hide(textView2);
            return;
        }
        LayoutSosAddContactBinding layoutSosAddContactBinding29 = this.viewBinding;
        if (layoutSosAddContactBinding29 != null && (linearLayout2 = layoutSosAddContactBinding29.layoutHeader) != null) {
            ViewExtensionKt.show(linearLayout2);
        }
        LayoutSosAddContactBinding layoutSosAddContactBinding30 = this.viewBinding;
        if (layoutSosAddContactBinding30 != null && (textInputLayout4 = layoutSosAddContactBinding30.layoutFullName) != null) {
            ViewExtensionKt.hide(textInputLayout4);
        }
        LayoutSosAddContactBinding layoutSosAddContactBinding31 = this.viewBinding;
        if (layoutSosAddContactBinding31 != null && (textInputLayout3 = layoutSosAddContactBinding31.layoutEmail) != null) {
            ViewExtensionKt.hide(textInputLayout3);
        }
        LayoutSosAddContactBinding layoutSosAddContactBinding32 = this.viewBinding;
        if (layoutSosAddContactBinding32 != null && (textInputLayout2 = layoutSosAddContactBinding32.layoutPhoneNumber) != null) {
            ViewExtensionKt.hide(textInputLayout2);
        }
        LayoutSosAddContactBinding layoutSosAddContactBinding33 = this.viewBinding;
        if (layoutSosAddContactBinding33 != null && (textInputLayout = layoutSosAddContactBinding33.layoutRelationship) != null) {
            ViewExtensionKt.hide(textInputLayout);
        }
        LayoutSosAddContactBinding layoutSosAddContactBinding34 = this.viewBinding;
        if (layoutSosAddContactBinding34 != null && (linearLayout = layoutSosAddContactBinding34.llSetPrimary) != null) {
            ViewExtensionKt.hide(linearLayout);
        }
        LayoutSosAddContactBinding layoutSosAddContactBinding35 = this.viewBinding;
        if (layoutSosAddContactBinding35 != null && (materialButton = layoutSosAddContactBinding35.btnSendRequest) != null) {
            ViewExtensionKt.hide(materialButton);
        }
        LayoutSosAddContactBinding layoutSosAddContactBinding36 = this.viewBinding;
        if (layoutSosAddContactBinding36 != null && (textView = layoutSosAddContactBinding36.tvMessage) != null) {
            ViewExtensionKt.hide(textView);
        }
        ViewExtensionKt.hideKeyboard(this);
    }

    private final void updatePrimaryContactView() {
        TextInputLayout textInputLayout;
        CheckBox checkBox;
        LayoutSosAddContactBinding layoutSosAddContactBinding = this.viewBinding;
        if (layoutSosAddContactBinding != null && (checkBox = layoutSosAddContactBinding.cbSetAsPrimary) != null) {
            checkBox.setChecked(this.isPrimaryContact);
        }
        LayoutSosAddContactBinding layoutSosAddContactBinding2 = this.viewBinding;
        if (layoutSosAddContactBinding2 != null && (textInputLayout = layoutSosAddContactBinding2.layoutPhoneNumber) != null) {
            textInputLayout.setVisibility(this.isPrimaryContact ? 0 : 8);
        }
        onRequiredFieldsChanged();
    }
}
