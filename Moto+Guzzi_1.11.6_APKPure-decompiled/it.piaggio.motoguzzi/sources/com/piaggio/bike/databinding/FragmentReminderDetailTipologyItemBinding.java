package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentReminderDetailTipologyItemBinding implements ViewBinding {
    public final ImageView icon;
    private final View rootView;
    public final TextView title;

    private FragmentReminderDetailTipologyItemBinding(View rootView, ImageView icon, TextView title) {
        this.rootView = rootView;
        this.icon = icon;
        this.title = title;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static FragmentReminderDetailTipologyItemBinding inflate(LayoutInflater inflater, ViewGroup parent) {
        if (parent == null) {
            throw new NullPointerException("parent");
        }
        inflater.inflate(R.layout.fragment_reminder_detail_tipology_item, parent);
        return bind(parent);
    }

    public static FragmentReminderDetailTipologyItemBinding bind(View rootView) {
        int i = R.id.icon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.title;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                return new FragmentReminderDetailTipologyItemBinding(rootView, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
