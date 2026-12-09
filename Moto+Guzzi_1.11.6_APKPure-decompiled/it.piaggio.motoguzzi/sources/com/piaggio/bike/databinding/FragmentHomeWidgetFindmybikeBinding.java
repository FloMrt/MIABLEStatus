package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentHomeWidgetFindmybikeBinding implements ViewBinding {
    public final MaterialCardView cardView;
    private final ConstraintLayout rootView;
    public final Button widgetFindMyBikeAction;

    private FragmentHomeWidgetFindmybikeBinding(ConstraintLayout rootView, MaterialCardView cardView, Button widgetFindMyBikeAction) {
        this.rootView = rootView;
        this.cardView = cardView;
        this.widgetFindMyBikeAction = widgetFindMyBikeAction;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentHomeWidgetFindmybikeBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentHomeWidgetFindmybikeBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_home_widget_findmybike, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentHomeWidgetFindmybikeBinding bind(View rootView) {
        int i = R.id.cardView;
        MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(rootView, i);
        if (materialCardView != null) {
            i = R.id.widgetFindMyBikeAction;
            Button button = (Button) ViewBindings.findChildViewById(rootView, i);
            if (button != null) {
                return new FragmentHomeWidgetFindmybikeBinding((ConstraintLayout) rootView, materialCardView, button);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
