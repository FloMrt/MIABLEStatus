package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentHomeWidgetRemindersBinding implements ViewBinding {
    public final ImageView reminderAllArrow;
    public final LinearLayout remindersContainer;
    public final TextView remindersContainerTitle;
    private final MaterialCardView rootView;
    public final TextView tvEmptyReminder;

    private FragmentHomeWidgetRemindersBinding(MaterialCardView rootView, ImageView reminderAllArrow, LinearLayout remindersContainer, TextView remindersContainerTitle, TextView tvEmptyReminder) {
        this.rootView = rootView;
        this.reminderAllArrow = reminderAllArrow;
        this.remindersContainer = remindersContainer;
        this.remindersContainerTitle = remindersContainerTitle;
        this.tvEmptyReminder = tvEmptyReminder;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static FragmentHomeWidgetRemindersBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentHomeWidgetRemindersBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_home_widget_reminders, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentHomeWidgetRemindersBinding bind(View rootView) {
        int i = R.id.reminderAllArrow;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.remindersContainer;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.remindersContainerTitle;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tvEmptyReminder;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        return new FragmentHomeWidgetRemindersBinding((MaterialCardView) rootView, imageView, linearLayout, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
