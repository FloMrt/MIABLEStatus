package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentTabStatisticsBinding implements ViewBinding {
    public final LinearLayout graphContainer;
    public final LinearLayout mainContainer;
    private final NestedScrollView rootView;
    public final NestedScrollView scrollview;
    public final LinearLayout statisticsContainer;
    public final MaterialButton statisticsDeleteAllStatistics;
    public final TextView statisticsTitle;

    private FragmentTabStatisticsBinding(NestedScrollView rootView, LinearLayout graphContainer, LinearLayout mainContainer, NestedScrollView scrollview, LinearLayout statisticsContainer, MaterialButton statisticsDeleteAllStatistics, TextView statisticsTitle) {
        this.rootView = rootView;
        this.graphContainer = graphContainer;
        this.mainContainer = mainContainer;
        this.scrollview = scrollview;
        this.statisticsContainer = statisticsContainer;
        this.statisticsDeleteAllStatistics = statisticsDeleteAllStatistics;
        this.statisticsTitle = statisticsTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentTabStatisticsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentTabStatisticsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_tab_statistics, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentTabStatisticsBinding bind(View rootView) {
        int i = R.id.graphContainer;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.mainContainer;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout2 != null) {
                NestedScrollView nestedScrollView = (NestedScrollView) rootView;
                i = R.id.statisticsContainer;
                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout3 != null) {
                    i = R.id.statisticsDeleteAllStatistics;
                    MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                    if (materialButton != null) {
                        i = R.id.statisticsTitle;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            return new FragmentTabStatisticsBinding(nestedScrollView, linearLayout, linearLayout2, nestedScrollView, linearLayout3, materialButton, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
