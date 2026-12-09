package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentReminderListItemBinding implements ViewBinding {
    public final LinearLayout lnAnchor;
    public final ImageView reminderArrowIcon;
    public final TextView reminderDescription;
    public final TextView reminderDueDescription;
    public final ImageView reminderIcon;
    public final ImageView reminderStatusIcon;
    public final TextView reminderTitle;
    private final ConstraintLayout rootView;

    private FragmentReminderListItemBinding(ConstraintLayout rootView, LinearLayout lnAnchor, ImageView reminderArrowIcon, TextView reminderDescription, TextView reminderDueDescription, ImageView reminderIcon, ImageView reminderStatusIcon, TextView reminderTitle) {
        this.rootView = rootView;
        this.lnAnchor = lnAnchor;
        this.reminderArrowIcon = reminderArrowIcon;
        this.reminderDescription = reminderDescription;
        this.reminderDueDescription = reminderDueDescription;
        this.reminderIcon = reminderIcon;
        this.reminderStatusIcon = reminderStatusIcon;
        this.reminderTitle = reminderTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentReminderListItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentReminderListItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_reminder_list_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentReminderListItemBinding bind(View rootView) {
        int i = R.id.lnAnchor;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.reminderArrowIcon;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.reminderDescription;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.reminderDueDescription;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.reminderIcon;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                        if (imageView2 != null) {
                            i = R.id.reminderStatusIcon;
                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                            if (imageView3 != null) {
                                i = R.id.reminderTitle;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    return new FragmentReminderListItemBinding((ConstraintLayout) rootView, linearLayout, imageView, textView, textView2, imageView2, imageView3, textView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
