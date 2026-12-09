package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class IncludeTabStatisticsStatisticItemBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final TextView statLabel;
    public final TextView statUnit;
    public final TextView statValue;

    private IncludeTabStatisticsStatisticItemBinding(LinearLayout rootView, TextView statLabel, TextView statUnit, TextView statValue) {
        this.rootView = rootView;
        this.statLabel = statLabel;
        this.statUnit = statUnit;
        this.statValue = statValue;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static IncludeTabStatisticsStatisticItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static IncludeTabStatisticsStatisticItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.include_tab_statistics_statistic_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static IncludeTabStatisticsStatisticItemBinding bind(View rootView) {
        int i = R.id.statLabel;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.statUnit;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.statValue;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView3 != null) {
                    return new IncludeTabStatisticsStatisticItemBinding((LinearLayout) rootView, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
