package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentReminderListBinding implements ViewBinding {
    public final ViewReminderNoContentBinding containerNoContent;
    public final ProgressBar reminderListProgress;
    public final RecyclerView reminderRecyclerView;
    private final ConstraintLayout rootView;

    private FragmentReminderListBinding(ConstraintLayout rootView, ViewReminderNoContentBinding containerNoContent, ProgressBar reminderListProgress, RecyclerView reminderRecyclerView) {
        this.rootView = rootView;
        this.containerNoContent = containerNoContent;
        this.reminderListProgress = reminderListProgress;
        this.reminderRecyclerView = reminderRecyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentReminderListBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentReminderListBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_reminder_list, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentReminderListBinding bind(View rootView) {
        int i = R.id.containerNoContent;
        View viewFindChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (viewFindChildViewById != null) {
            ViewReminderNoContentBinding viewReminderNoContentBindingBind = ViewReminderNoContentBinding.bind(viewFindChildViewById);
            int i2 = R.id.reminderListProgress;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i2);
            if (progressBar != null) {
                i2 = R.id.reminderRecyclerView;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i2);
                if (recyclerView != null) {
                    return new FragmentReminderListBinding((ConstraintLayout) rootView, viewReminderNoContentBindingBind, progressBar, recyclerView);
                }
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
