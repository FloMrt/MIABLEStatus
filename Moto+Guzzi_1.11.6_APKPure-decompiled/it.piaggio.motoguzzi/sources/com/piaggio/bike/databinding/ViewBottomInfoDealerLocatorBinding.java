package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewBottomInfoDealerLocatorBinding implements ViewBinding {
    private final LinearLayout rootView;

    private ViewBottomInfoDealerLocatorBinding(LinearLayout rootView) {
        this.rootView = rootView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewBottomInfoDealerLocatorBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewBottomInfoDealerLocatorBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.view_bottom_info_dealer_locator, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ViewBottomInfoDealerLocatorBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        return new ViewBottomInfoDealerLocatorBinding((LinearLayout) rootView);
    }
}
