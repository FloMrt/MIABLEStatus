package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class PreferenceCategoryVespaBinding implements ViewBinding {
    private final TextView rootView;
    public final TextView title;

    private PreferenceCategoryVespaBinding(TextView rootView, TextView title) {
        this.rootView = rootView;
        this.title = title;
    }

    @Override // androidx.viewbinding.ViewBinding
    public TextView getRoot() {
        return this.rootView;
    }

    public static PreferenceCategoryVespaBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static PreferenceCategoryVespaBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.preference_category_vespa, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static PreferenceCategoryVespaBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) rootView;
        return new PreferenceCategoryVespaBinding(textView, textView);
    }
}
