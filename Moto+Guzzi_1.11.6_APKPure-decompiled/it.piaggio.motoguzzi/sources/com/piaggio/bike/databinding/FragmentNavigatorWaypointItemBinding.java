package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentNavigatorWaypointItemBinding implements ViewBinding {
    public final ImageView addIcon;
    public final ConstraintLayout cardRowView;
    public final ImageView deleteIcon;
    public final ImageView dragIcon;
    public final Guideline guidelineEnd;
    public final Guideline guidelineStart;
    public final ImageView imvIcon;
    public final View imvPath;
    private final RelativeLayout rootView;
    public final ImageView roundTripIcon;
    public final ImageView searchIcon;
    public final TextView waypointLabel;

    private FragmentNavigatorWaypointItemBinding(RelativeLayout rootView, ImageView addIcon, ConstraintLayout cardRowView, ImageView deleteIcon, ImageView dragIcon, Guideline guidelineEnd, Guideline guidelineStart, ImageView imvIcon, View imvPath, ImageView roundTripIcon, ImageView searchIcon, TextView waypointLabel) {
        this.rootView = rootView;
        this.addIcon = addIcon;
        this.cardRowView = cardRowView;
        this.deleteIcon = deleteIcon;
        this.dragIcon = dragIcon;
        this.guidelineEnd = guidelineEnd;
        this.guidelineStart = guidelineStart;
        this.imvIcon = imvIcon;
        this.imvPath = imvPath;
        this.roundTripIcon = roundTripIcon;
        this.searchIcon = searchIcon;
        this.waypointLabel = waypointLabel;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static FragmentNavigatorWaypointItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentNavigatorWaypointItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_navigator_waypoint_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentNavigatorWaypointItemBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R.id.addIcon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.cardRowView;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
            if (constraintLayout != null) {
                i = R.id.deleteIcon;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView2 != null) {
                    i = R.id.dragIcon;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView3 != null) {
                        i = R.id.guideline_end;
                        Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, i);
                        if (guideline != null) {
                            i = R.id.guideline_start;
                            Guideline guideline2 = (Guideline) ViewBindings.findChildViewById(rootView, i);
                            if (guideline2 != null) {
                                i = R.id.imv_icon;
                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                if (imageView4 != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.imv_path))) != null) {
                                    i = R.id.roundTripIcon;
                                    ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                    if (imageView5 != null) {
                                        i = R.id.searchIcon;
                                        ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                                        if (imageView6 != null) {
                                            i = R.id.waypointLabel;
                                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView != null) {
                                                return new FragmentNavigatorWaypointItemBinding((RelativeLayout) rootView, imageView, constraintLayout, imageView2, imageView3, guideline, guideline2, imageView4, viewFindChildViewById, imageView5, imageView6, textView);
                                            }
                                        }
                                    }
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
