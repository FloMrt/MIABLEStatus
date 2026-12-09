package com.piaggio.bike.ui.commons.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.os.BundleKt;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.piaggio.bike.databinding.DialogWaitBinding;
import com.piaggio.bike.utils.extension.AutoClearedValue;
import com.piaggio.bike.utils.extension.AutoClearedValueKt;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import timber.log.Timber;

/* JADX INFO: compiled from: ProgressDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 +2\u00020\u0001:\u0002+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J$\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u001a\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010%\u001a\u00020\u000eH\u0016J\b\u0010&\u001a\u00020\u000eH\u0002J\u000e\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020)J\b\u0010*\u001a\u00020\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006-"}, d2 = {"Lcom/piaggio/bike/ui/commons/dialog/ProgressDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "orientation", "", "isTransparent", "", "message", "", "isCancellable", "onCancelListener", "Lkotlin/Function1;", "Landroid/content/DialogInterface;", "", "<set-?>", "Lcom/piaggio/bike/databinding/DialogWaitBinding;", "viewBinding", "getViewBinding", "()Lcom/piaggio/bike/databinding/DialogWaitBinding;", "setViewBinding", "(Lcom/piaggio/bike/databinding/DialogWaitBinding;)V", "viewBinding$delegate", "Lcom/piaggio/bike/utils/extension/AutoClearedValue;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "onResume", "setupDialog", "show", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "dismiss", "Companion", "Builder", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProgressDialog extends DialogFragment {
    private static final String ARG_IS_CANCELLABLE = "ARG_IS_CANCELLABLE";
    private static final String ARG_IS_TRANSPARENT = "ARG_IS_TRANSPARENT";
    private static final String ARG_MESSAGE = "ARG_MESSAGE";
    private static final String ARG_ORIENTATION = "ARG_ORIENTATION";
    private static final String TAG = "ProgressDialog";
    private boolean isCancellable;
    private String message;
    private Function1<? super DialogInterface, Unit> onCancelListener;
    private int orientation;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(ProgressDialog.class, "viewBinding", "getViewBinding()Lcom/piaggio/bike/databinding/DialogWaitBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean isTransparent = true;

    /* JADX INFO: renamed from: viewBinding$delegate, reason: from kotlin metadata */
    private final AutoClearedValue viewBinding = AutoClearedValueKt.autoCleared(this);

    @JvmStatic
    private static final ProgressDialog newInstance(int i, boolean z, String str, boolean z2, Function1<? super DialogInterface, Unit> function1) {
        return INSTANCE.newInstance(i, z, str, z2, function1);
    }

    /* JADX INFO: compiled from: ProgressDialog.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u000f2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0013H\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/ui/commons/dialog/ProgressDialog$Companion;", "", "<init>", "()V", "TAG", "", ProgressDialog.ARG_ORIENTATION, ProgressDialog.ARG_IS_TRANSPARENT, ProgressDialog.ARG_MESSAGE, ProgressDialog.ARG_IS_CANCELLABLE, "newInstance", "Lcom/piaggio/bike/ui/commons/dialog/ProgressDialog;", "orientation", "", "isTransparent", "", "message", "isCancellable", "onCancelListener", "Lkotlin/Function1;", "Landroid/content/DialogInterface;", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final ProgressDialog newInstance(int orientation, boolean isTransparent, String message, boolean isCancellable, Function1<? super DialogInterface, Unit> onCancelListener) {
            ProgressDialog progressDialog = new ProgressDialog();
            progressDialog.setArguments(BundleKt.bundleOf(TuplesKt.to(ProgressDialog.ARG_ORIENTATION, Integer.valueOf(orientation)), TuplesKt.to(ProgressDialog.ARG_IS_TRANSPARENT, Boolean.valueOf(isTransparent)), TuplesKt.to(ProgressDialog.ARG_MESSAGE, message), TuplesKt.to(ProgressDialog.ARG_IS_CANCELLABLE, Boolean.valueOf(isCancellable))));
            return progressDialog;
        }
    }

    private final DialogWaitBinding getViewBinding() {
        return (DialogWaitBinding) this.viewBinding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    private final void setViewBinding(DialogWaitBinding dialogWaitBinding) {
        this.viewBinding.setValue2((Fragment) this, $$delegatedProperties[0], dialogWaitBinding);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.orientation = arguments != null ? arguments.getInt(ARG_ORIENTATION) : this.orientation;
        Bundle arguments2 = getArguments();
        this.isTransparent = arguments2 != null ? arguments2.getBoolean(ARG_IS_TRANSPARENT) : this.isTransparent;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string = arguments3.getString(ARG_MESSAGE)) == null) {
            string = this.message;
        }
        this.message = string;
        Bundle arguments4 = getArguments();
        this.isCancellable = arguments4 != null ? arguments4.getBoolean(ARG_IS_CANCELLABLE) : this.isCancellable;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DialogWaitBinding dialogWaitBindingInflate = DialogWaitBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(dialogWaitBindingInflate, "inflate(...)");
        setViewBinding(dialogWaitBindingInflate);
        LinearLayout root = getViewBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getViewBinding().getRoot().setOrientation(this.orientation);
        setCancelable(this.isCancellable);
        if (this.message != null) {
            TextView textView = getViewBinding().dialogWaitMessage;
            textView.setText(this.message);
            textView.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        setupDialog();
    }

    private final void setupDialog() {
        Window window;
        if (this.isTransparent) {
            TextView dialogWaitMessage = getViewBinding().dialogWaitMessage;
            Intrinsics.checkNotNullExpressionValue(dialogWaitMessage, "dialogWaitMessage");
            ViewExtensionKt.hide(dialogWaitMessage);
            ColorDrawable colorDrawable = new ColorDrawable(-1);
            colorDrawable.setAlpha(180);
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setLayout(-1, -1);
                window.clearFlags(2);
                window.setBackgroundDrawable(colorDrawable);
            }
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.piaggio.bike.ui.commons.dialog.ProgressDialog$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    ProgressDialog.setupDialog$lambda$2(this.f$0, dialogInterface);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupDialog$lambda$2(ProgressDialog progressDialog, DialogInterface dialogInterface) {
        Function1<? super DialogInterface, Unit> function1 = progressDialog.onCancelListener;
        if (function1 != null) {
            Intrinsics.checkNotNull(dialogInterface);
            function1.invoke(dialogInterface);
        }
    }

    public final void show(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        try {
            show(fragmentManager, TAG);
        } catch (Exception e) {
            Timber.INSTANCE.e(e);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            Timber.INSTANCE.e(e);
        }
    }

    /* JADX INFO: compiled from: ProgressDialog.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0007J\u001a\u0010\u0013\u001a\u00020\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fJ\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/ui/commons/dialog/ProgressDialog$Builder;", "", "<init>", "()V", "orientation", "", "isTransparent", "", "message", "", "isCancellable", "onCancelListener", "Lkotlin/Function1;", "Landroid/content/DialogInterface;", "", "setOrientation", "setIsTransparent", "setMessage", "setIsCancellable", "setOnCancelListener", "build", "Lcom/piaggio/bike/ui/commons/dialog/ProgressDialog;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Builder {
        private boolean isCancellable;
        private boolean isTransparent = true;
        private String message;
        private Function1<? super DialogInterface, Unit> onCancelListener;
        private int orientation;

        public final Builder setOrientation(int orientation) {
            this.orientation = orientation;
            return this;
        }

        public final Builder setIsTransparent(boolean isTransparent) {
            this.isTransparent = isTransparent;
            return this;
        }

        public final Builder setMessage(String message) {
            this.message = message;
            return this;
        }

        public final Builder setIsCancellable(boolean isCancellable) {
            this.isCancellable = isCancellable;
            return this;
        }

        public final Builder setOnCancelListener(Function1<? super DialogInterface, Unit> onCancelListener) {
            Intrinsics.checkNotNullParameter(onCancelListener, "onCancelListener");
            this.onCancelListener = onCancelListener;
            return this;
        }

        public final ProgressDialog build() {
            return ProgressDialog.INSTANCE.newInstance(this.orientation, this.isTransparent, this.message, this.isCancellable, this.onCancelListener);
        }
    }
}
