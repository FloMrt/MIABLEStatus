package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentNavigatorSettingsSelectedLanguageIndicatorBinding implements ViewBinding {
    private final ImageView rootView;

    private FragmentNavigatorSettingsSelectedLanguageIndicatorBinding(ImageView rootView) {
        this.rootView = rootView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ImageView getRoot() {
        return this.rootView;
    }

    public static FragmentNavigatorSettingsSelectedLanguageIndicatorBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentNavigatorSettingsSelectedLanguageIndicatorBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_navigator_settings_selected_language_indicator, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentNavigatorSettingsSelectedLanguageIndicatorBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        return new FragmentNavigatorSettingsSelectedLanguageIndicatorBinding((ImageView) rootView);
    }
}
