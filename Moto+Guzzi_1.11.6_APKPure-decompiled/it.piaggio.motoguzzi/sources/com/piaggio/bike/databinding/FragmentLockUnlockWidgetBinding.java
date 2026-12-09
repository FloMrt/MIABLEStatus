package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentLockUnlockWidgetBinding implements ViewBinding {
    public final MaterialButton btnDismiss;
    public final MaterialButton btnLetsGo;
    public final MaterialCardView cvContainer;
    private final MaterialCardView rootView;
    public final TextView tvTitle;

    private FragmentLockUnlockWidgetBinding(MaterialCardView rootView, MaterialButton btnDismiss, MaterialButton btnLetsGo, MaterialCardView cvContainer, TextView tvTitle) {
        this.rootView = rootView;
        this.btnDismiss = btnDismiss;
        this.btnLetsGo = btnLetsGo;
        this.cvContainer = cvContainer;
        this.tvTitle = tvTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static FragmentLockUnlockWidgetBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentLockUnlockWidgetBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_lock_unlock_widget, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentLockUnlockWidgetBinding bind(View rootView) {
        int i = R.id.btnDismiss;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.btnLetsGo;
            MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
            if (materialButton2 != null) {
                MaterialCardView materialCardView = (MaterialCardView) rootView;
                i = R.id.tvTitle;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    return new FragmentLockUnlockWidgetBinding(materialCardView, materialButton, materialButton2, materialCardView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
