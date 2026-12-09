package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentTabMaintenanceBinding implements ViewBinding {
    public final LinearLayout mainContainer;
    private final NestedScrollView rootView;
    public final NestedScrollView scrollview;

    private FragmentTabMaintenanceBinding(NestedScrollView rootView, LinearLayout mainContainer, NestedScrollView scrollview) {
        this.rootView = rootView;
        this.mainContainer = mainContainer;
        this.scrollview = scrollview;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentTabMaintenanceBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentTabMaintenanceBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_tab_maintenance, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentTabMaintenanceBinding bind(View rootView) {
        int i = R.id.mainContainer;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            NestedScrollView nestedScrollView = (NestedScrollView) rootView;
            return new FragmentTabMaintenanceBinding(nestedScrollView, linearLayout, nestedScrollView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
