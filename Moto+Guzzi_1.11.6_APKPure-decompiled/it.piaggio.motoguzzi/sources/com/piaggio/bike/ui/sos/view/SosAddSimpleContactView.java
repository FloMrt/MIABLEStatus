package com.piaggio.bike.ui.sos.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.databinding.LayoutSosAddSimpleContactBinding;
import com.piaggio.bike.utils.extension.LayoutInflateExtensionsKt;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: SosAddSimpleContactView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010\u0014\u001a\u00020\u000fH\u0002J\b\u0010\u0015\u001a\u00020\u000fH\u0002J\u0014\u0010\u0016\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ0\u0010\u0018\u001a\u00020\u000f2(\u0010\u0010\u001a$\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u000f0\u0011J\u0016\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001cR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R2\u0010\u0010\u001a&\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/piaggio/bike/ui/sos/view/SosAddSimpleContactView;", "Landroid/widget/LinearLayout;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "viewBinding", "Lcom/piaggio/bike/databinding/LayoutSosAddSimpleContactBinding;", "onClickAddContactListener", "Lkotlin/Function0;", "", "onClickSendRequestListener", "Lkotlin/Function4;", "", "init", "onRequiredFieldsChanged", "onSubmitInfo", "setOnClickAddContactListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnClickSendRequestListener", "updateView", "contactCount", "isAddingContact", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SosAddSimpleContactView extends LinearLayout {
    private Function0<Unit> onClickAddContactListener;
    private Function4<? super String, ? super String, ? super String, ? super String, Unit> onClickSendRequestListener;
    private LayoutSosAddSimpleContactBinding viewBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SosAddSimpleContactView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SosAddSimpleContactView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SosAddSimpleContactView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SosAddSimpleContactView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    public /* synthetic */ SosAddSimpleContactView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.view.SosAddSimpleContactView$init$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosAddSimpleContactView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<LayoutInflater, ViewGroup, LayoutSosAddSimpleContactBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(2, LayoutSosAddSimpleContactBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lcom/piaggio/bike/databinding/LayoutSosAddSimpleContactBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final LayoutSosAddSimpleContactBinding invoke(LayoutInflater p0, ViewGroup p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            return LayoutSosAddSimpleContactBinding.inflate(p0, p1);
        }
    }

    private final void init(Context context) {
        MaterialButton materialButton;
        TextInputEditText textInputEditText;
        TextInputEditText textInputEditText2;
        ImageButton imageButton;
        this.viewBinding = (LayoutSosAddSimpleContactBinding) LayoutInflateExtensionsKt.customViewInflate(this, AnonymousClass1.INSTANCE);
        setOrientation(1);
        LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding = this.viewBinding;
        if (layoutSosAddSimpleContactBinding != null && (imageButton = layoutSosAddSimpleContactBinding.imbAddContact) != null) {
            ViewExtensionKt.expandClickArea$default(imageButton, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
            imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.view.SosAddSimpleContactView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SosAddSimpleContactView.init$lambda$0$0(this.f$0, view);
                }
            });
        }
        LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding2 = this.viewBinding;
        if (layoutSosAddSimpleContactBinding2 != null && (textInputEditText2 = layoutSosAddSimpleContactBinding2.etFullName) != null) {
            textInputEditText2.addTextChangedListener(new TextWatcher() { // from class: com.piaggio.bike.ui.sos.view.SosAddSimpleContactView$init$$inlined$addTextChangedListener$default$1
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
        LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding3 = this.viewBinding;
        if (layoutSosAddSimpleContactBinding3 != null && (textInputEditText = layoutSosAddSimpleContactBinding3.etEmail) != null) {
            textInputEditText.addTextChangedListener(new TextWatcher() { // from class: com.piaggio.bike.ui.sos.view.SosAddSimpleContactView$init$$inlined$addTextChangedListener$default$2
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
        LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding4 = this.viewBinding;
        if (layoutSosAddSimpleContactBinding4 == null || (materialButton = layoutSosAddSimpleContactBinding4.btnSendRequest) == null) {
            return;
        }
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.view.SosAddSimpleContactView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onSubmitInfo();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0$0(SosAddSimpleContactView sosAddSimpleContactView, View view) {
        Function0<Unit> function0 = sosAddSimpleContactView.onClickAddContactListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRequiredFieldsChanged() {
        MaterialButton materialButton;
        TextInputEditText textInputEditText;
        Editable text;
        TextInputEditText textInputEditText2;
        Editable text2;
        LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding = this.viewBinding;
        CharSequence charSequenceTrim = null;
        String strValueOf = String.valueOf((layoutSosAddSimpleContactBinding == null || (textInputEditText2 = layoutSosAddSimpleContactBinding.etFullName) == null || (text2 = textInputEditText2.getText()) == null) ? null : StringsKt.trim(text2));
        LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding2 = this.viewBinding;
        if (layoutSosAddSimpleContactBinding2 != null && (textInputEditText = layoutSosAddSimpleContactBinding2.etEmail) != null && (text = textInputEditText.getText()) != null) {
            charSequenceTrim = StringsKt.trim(text);
        }
        String strValueOf2 = String.valueOf(charSequenceTrim);
        boolean z = strValueOf.length() > 0;
        String str = strValueOf2;
        boolean z2 = str.length() > 0 && Patterns.EMAIL_ADDRESS.matcher(str).matches();
        LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding3 = this.viewBinding;
        if (layoutSosAddSimpleContactBinding3 == null || (materialButton = layoutSosAddSimpleContactBinding3.btnSendRequest) == null) {
            return;
        }
        materialButton.setEnabled(z && z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSubmitInfo() {
        TextInputEditText textInputEditText;
        Editable text;
        TextInputEditText textInputEditText2;
        Editable text2;
        TextInputEditText textInputEditText3;
        TextInputEditText textInputEditText4;
        LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding = this.viewBinding;
        String string = null;
        String strValueOf = String.valueOf((layoutSosAddSimpleContactBinding == null || (textInputEditText4 = layoutSosAddSimpleContactBinding.etFullName) == null) ? null : textInputEditText4.getText());
        LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding2 = this.viewBinding;
        String strValueOf2 = String.valueOf((layoutSosAddSimpleContactBinding2 == null || (textInputEditText3 = layoutSosAddSimpleContactBinding2.etEmail) == null) ? null : textInputEditText3.getText());
        LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding3 = this.viewBinding;
        String string2 = (layoutSosAddSimpleContactBinding3 == null || (textInputEditText2 = layoutSosAddSimpleContactBinding3.etPhoneNumber) == null || (text2 = textInputEditText2.getText()) == null) ? null : text2.toString();
        LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding4 = this.viewBinding;
        if (layoutSosAddSimpleContactBinding4 != null && (textInputEditText = layoutSosAddSimpleContactBinding4.etRelationship) != null && (text = textInputEditText.getText()) != null) {
            string = text.toString();
        }
        Function4<? super String, ? super String, ? super String, ? super String, Unit> function4 = this.onClickSendRequestListener;
        if (function4 != null) {
            function4.invoke(strValueOf, strValueOf2, string2, string);
        }
    }

    public final void setOnClickAddContactListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onClickAddContactListener = listener;
    }

    public final void setOnClickSendRequestListener(Function4<? super String, ? super String, ? super String, ? super String, Unit> onClickSendRequestListener) {
        Intrinsics.checkNotNullParameter(onClickSendRequestListener, "onClickSendRequestListener");
        this.onClickSendRequestListener = onClickSendRequestListener;
    }

    public final void updateView(int contactCount, boolean isAddingContact) {
        TextView textView;
        MaterialButton materialButton;
        TextInputLayout textInputLayout;
        TextInputLayout textInputLayout2;
        TextInputLayout textInputLayout3;
        TextInputLayout textInputLayout4;
        LinearLayout linearLayout;
        TextView textView2;
        MaterialButton materialButton2;
        TextInputEditText textInputEditText;
        TextInputLayout textInputLayout5;
        TextInputEditText textInputEditText2;
        TextInputLayout textInputLayout6;
        TextInputEditText textInputEditText3;
        TextInputLayout textInputLayout7;
        TextInputEditText textInputEditText4;
        TextInputEditText textInputEditText5;
        TextInputLayout textInputLayout8;
        LinearLayout linearLayout2;
        TextView textView3;
        MaterialButton materialButton3;
        TextInputLayout textInputLayout9;
        TextInputLayout textInputLayout10;
        TextInputLayout textInputLayout11;
        TextInputLayout textInputLayout12;
        LinearLayout linearLayout3;
        TextView textView4;
        MaterialButton materialButton4;
        TextInputLayout textInputLayout13;
        TextInputLayout textInputLayout14;
        TextInputLayout textInputLayout15;
        TextInputLayout textInputLayout16;
        LinearLayout linearLayout4;
        if (contactCount >= 3) {
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding = this.viewBinding;
            if (layoutSosAddSimpleContactBinding != null && (linearLayout4 = layoutSosAddSimpleContactBinding.layoutHeader) != null) {
                ViewExtensionKt.hide(linearLayout4);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding2 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding2 != null && (textInputLayout16 = layoutSosAddSimpleContactBinding2.layoutFullName) != null) {
                ViewExtensionKt.hide(textInputLayout16);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding3 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding3 != null && (textInputLayout15 = layoutSosAddSimpleContactBinding3.layoutEmail) != null) {
                ViewExtensionKt.hide(textInputLayout15);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding4 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding4 != null && (textInputLayout14 = layoutSosAddSimpleContactBinding4.layoutPhoneNumber) != null) {
                ViewExtensionKt.hide(textInputLayout14);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding5 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding5 != null && (textInputLayout13 = layoutSosAddSimpleContactBinding5.layoutRelationship) != null) {
                ViewExtensionKt.hide(textInputLayout13);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding6 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding6 != null && (materialButton4 = layoutSosAddSimpleContactBinding6.btnSendRequest) != null) {
                ViewExtensionKt.hide(materialButton4);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding7 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding7 == null || (textView4 = layoutSosAddSimpleContactBinding7.tvMessage) == null) {
                return;
            }
            textView4.setVisibility(0);
            textView4.setText(R.string.sos_max_contacts);
            return;
        }
        if (contactCount == 0 && !isAddingContact) {
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding8 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding8 != null && (linearLayout3 = layoutSosAddSimpleContactBinding8.layoutHeader) != null) {
                ViewExtensionKt.show(linearLayout3);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding9 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding9 != null && (textInputLayout12 = layoutSosAddSimpleContactBinding9.layoutFullName) != null) {
                ViewExtensionKt.hide(textInputLayout12);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding10 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding10 != null && (textInputLayout11 = layoutSosAddSimpleContactBinding10.layoutEmail) != null) {
                ViewExtensionKt.hide(textInputLayout11);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding11 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding11 != null && (textInputLayout10 = layoutSosAddSimpleContactBinding11.layoutPhoneNumber) != null) {
                ViewExtensionKt.hide(textInputLayout10);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding12 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding12 != null && (textInputLayout9 = layoutSosAddSimpleContactBinding12.layoutRelationship) != null) {
                ViewExtensionKt.hide(textInputLayout9);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding13 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding13 != null && (materialButton3 = layoutSosAddSimpleContactBinding13.btnSendRequest) != null) {
                ViewExtensionKt.hide(materialButton3);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding14 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding14 == null || (textView3 = layoutSosAddSimpleContactBinding14.tvMessage) == null) {
                return;
            }
            ViewExtensionKt.show(textView3);
            textView3.setText(R.string.sos_empty_contacts);
            return;
        }
        if (isAddingContact) {
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding15 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding15 != null && (linearLayout2 = layoutSosAddSimpleContactBinding15.layoutHeader) != null) {
                ViewExtensionKt.show(linearLayout2);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding16 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding16 != null && (textInputLayout8 = layoutSosAddSimpleContactBinding16.layoutFullName) != null) {
                ViewExtensionKt.show(textInputLayout8);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding17 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding17 != null && (textInputEditText5 = layoutSosAddSimpleContactBinding17.etFullName) != null) {
                textInputEditText5.setText("");
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding18 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding18 != null && (textInputEditText4 = layoutSosAddSimpleContactBinding18.etFullName) != null) {
                ViewExtensionKt.showKeyboard(textInputEditText4);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding19 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding19 != null && (textInputLayout7 = layoutSosAddSimpleContactBinding19.layoutEmail) != null) {
                ViewExtensionKt.show(textInputLayout7);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding20 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding20 != null && (textInputEditText3 = layoutSosAddSimpleContactBinding20.etEmail) != null) {
                textInputEditText3.setText("");
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding21 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding21 != null && (textInputLayout6 = layoutSosAddSimpleContactBinding21.layoutPhoneNumber) != null) {
                ViewExtensionKt.show(textInputLayout6);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding22 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding22 != null && (textInputEditText2 = layoutSosAddSimpleContactBinding22.etPhoneNumber) != null) {
                textInputEditText2.setText("");
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding23 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding23 != null && (textInputLayout5 = layoutSosAddSimpleContactBinding23.layoutRelationship) != null) {
                ViewExtensionKt.show(textInputLayout5);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding24 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding24 != null && (textInputEditText = layoutSosAddSimpleContactBinding24.etRelationship) != null) {
                textInputEditText.setText("");
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding25 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding25 != null && (materialButton2 = layoutSosAddSimpleContactBinding25.btnSendRequest) != null) {
                ViewExtensionKt.show(materialButton2);
            }
            LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding26 = this.viewBinding;
            if (layoutSosAddSimpleContactBinding26 == null || (textView2 = layoutSosAddSimpleContactBinding26.tvMessage) == null) {
                return;
            }
            ViewExtensionKt.hide(textView2);
            return;
        }
        LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding27 = this.viewBinding;
        if (layoutSosAddSimpleContactBinding27 != null && (linearLayout = layoutSosAddSimpleContactBinding27.layoutHeader) != null) {
            ViewExtensionKt.show(linearLayout);
        }
        LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding28 = this.viewBinding;
        if (layoutSosAddSimpleContactBinding28 != null && (textInputLayout4 = layoutSosAddSimpleContactBinding28.layoutFullName) != null) {
            ViewExtensionKt.hide(textInputLayout4);
        }
        LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding29 = this.viewBinding;
        if (layoutSosAddSimpleContactBinding29 != null && (textInputLayout3 = layoutSosAddSimpleContactBinding29.layoutEmail) != null) {
            ViewExtensionKt.hide(textInputLayout3);
        }
        LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding30 = this.viewBinding;
        if (layoutSosAddSimpleContactBinding30 != null && (textInputLayout2 = layoutSosAddSimpleContactBinding30.layoutPhoneNumber) != null) {
            ViewExtensionKt.hide(textInputLayout2);
        }
        LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding31 = this.viewBinding;
        if (layoutSosAddSimpleContactBinding31 != null && (textInputLayout = layoutSosAddSimpleContactBinding31.layoutRelationship) != null) {
            ViewExtensionKt.hide(textInputLayout);
        }
        LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding32 = this.viewBinding;
        if (layoutSosAddSimpleContactBinding32 != null && (materialButton = layoutSosAddSimpleContactBinding32.btnSendRequest) != null) {
            ViewExtensionKt.hide(materialButton);
        }
        LayoutSosAddSimpleContactBinding layoutSosAddSimpleContactBinding33 = this.viewBinding;
        if (layoutSosAddSimpleContactBinding33 == null || (textView = layoutSosAddSimpleContactBinding33.tvMessage) == null) {
            return;
        }
        ViewExtensionKt.hide(textView);
    }
}
