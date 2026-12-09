package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.here.sdk.mapview.MapView;
import com.piaggio.bike.R;
import com.piaggio.bike.ui.navigator.main.searchview.NavigatorSearchResultView;
import com.piaggio.bike.ui.navigator.main.searchview.NavigatorSearchView;
import com.piaggio.bike.ui.navigator.main.waypoints.WaypointView;

/* JADX INFO: loaded from: classes4.dex */
public final class ActivityNavigatorBinding implements ViewBinding {
    public final BottomSheetNavigatorBinding bottomSheetNavigator;
    public final MaterialButton btnImportGpx;
    public final MaterialButton btnResumeTrip;
    public final ConstraintLayout clMapsActionContainer;
    public final Guideline guidelineHorizontal;
    public final ImageButton imbBackNavigation;
    public final MaterialButton imbLiveTracking;
    public final MaterialButton imbNavigationVolume;
    public final ImageButton imbStopNavigation;
    public final MaterialButton imbUserLocation;
    public final LinearLayout llGpxActions;
    public final MapView mapView;
    public final MaterialButton navigatorDrivingMode;
    private final ConstraintLayout rootView;
    public final NavigatorSearchResultView searchResultView;
    public final NavigatorSearchView searchView;
    public final ActionBarNavigatorBinding toolbarLayout;
    public final RelativeLayout toolbarNavigation;
    public final TextView tvToolbarNavigationTitle;
    public final ViewMenuSettingsBinding viewMenuSettings;
    public final ConstraintLayout waypointsContainer;
    public final WaypointView waypointsRecyclerView;

    private ActivityNavigatorBinding(ConstraintLayout rootView, BottomSheetNavigatorBinding bottomSheetNavigator, MaterialButton btnImportGpx, MaterialButton btnResumeTrip, ConstraintLayout clMapsActionContainer, Guideline guidelineHorizontal, ImageButton imbBackNavigation, MaterialButton imbLiveTracking, MaterialButton imbNavigationVolume, ImageButton imbStopNavigation, MaterialButton imbUserLocation, LinearLayout llGpxActions, MapView mapView, MaterialButton navigatorDrivingMode, NavigatorSearchResultView searchResultView, NavigatorSearchView searchView, ActionBarNavigatorBinding toolbarLayout, RelativeLayout toolbarNavigation, TextView tvToolbarNavigationTitle, ViewMenuSettingsBinding viewMenuSettings, ConstraintLayout waypointsContainer, WaypointView waypointsRecyclerView) {
        this.rootView = rootView;
        this.bottomSheetNavigator = bottomSheetNavigator;
        this.btnImportGpx = btnImportGpx;
        this.btnResumeTrip = btnResumeTrip;
        this.clMapsActionContainer = clMapsActionContainer;
        this.guidelineHorizontal = guidelineHorizontal;
        this.imbBackNavigation = imbBackNavigation;
        this.imbLiveTracking = imbLiveTracking;
        this.imbNavigationVolume = imbNavigationVolume;
        this.imbStopNavigation = imbStopNavigation;
        this.imbUserLocation = imbUserLocation;
        this.llGpxActions = llGpxActions;
        this.mapView = mapView;
        this.navigatorDrivingMode = navigatorDrivingMode;
        this.searchResultView = searchResultView;
        this.searchView = searchView;
        this.toolbarLayout = toolbarLayout;
        this.toolbarNavigation = toolbarNavigation;
        this.tvToolbarNavigationTitle = tvToolbarNavigationTitle;
        this.viewMenuSettings = viewMenuSettings;
        this.waypointsContainer = waypointsContainer;
        this.waypointsRecyclerView = waypointsRecyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityNavigatorBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityNavigatorBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_navigator, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityNavigatorBinding bind(View rootView) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.bottomSheetNavigator;
        View viewFindChildViewById3 = ViewBindings.findChildViewById(rootView, i);
        if (viewFindChildViewById3 != null) {
            BottomSheetNavigatorBinding bottomSheetNavigatorBindingBind = BottomSheetNavigatorBinding.bind(viewFindChildViewById3);
            i = R.id.btnImportGpx;
            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
            if (materialButton != null) {
                i = R.id.btnResumeTrip;
                MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                if (materialButton2 != null) {
                    i = R.id.clMapsActionContainer;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                    if (constraintLayout != null) {
                        i = R.id.guidelineHorizontal;
                        Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, i);
                        if (guideline != null) {
                            i = R.id.imb_back_navigation;
                            ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
                            if (imageButton != null) {
                                i = R.id.imb_live_tracking;
                                MaterialButton materialButton3 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                if (materialButton3 != null) {
                                    i = R.id.imb_navigation_volume;
                                    MaterialButton materialButton4 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                    if (materialButton4 != null) {
                                        i = R.id.imb_stop_navigation;
                                        ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(rootView, i);
                                        if (imageButton2 != null) {
                                            i = R.id.imb_user_location;
                                            MaterialButton materialButton5 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                            if (materialButton5 != null) {
                                                i = R.id.llGpxActions;
                                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                                if (linearLayout != null) {
                                                    i = R.id.mapView;
                                                    MapView mapView = (MapView) ViewBindings.findChildViewById(rootView, i);
                                                    if (mapView != null) {
                                                        i = R.id.navigatorDrivingMode;
                                                        MaterialButton materialButton6 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                                        if (materialButton6 != null) {
                                                            i = R.id.search_result_view;
                                                            NavigatorSearchResultView navigatorSearchResultView = (NavigatorSearchResultView) ViewBindings.findChildViewById(rootView, i);
                                                            if (navigatorSearchResultView != null) {
                                                                i = R.id.searchView;
                                                                NavigatorSearchView navigatorSearchView = (NavigatorSearchView) ViewBindings.findChildViewById(rootView, i);
                                                                if (navigatorSearchView != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.toolbar_layout))) != null) {
                                                                    ActionBarNavigatorBinding actionBarNavigatorBindingBind = ActionBarNavigatorBinding.bind(viewFindChildViewById);
                                                                    i = R.id.toolbar_navigation;
                                                                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                                                                    if (relativeLayout != null) {
                                                                        i = R.id.tv_toolbar_navigation_title;
                                                                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R.id.view_menu_settings))) != null) {
                                                                            ViewMenuSettingsBinding viewMenuSettingsBindingBind = ViewMenuSettingsBinding.bind(viewFindChildViewById2);
                                                                            i = R.id.waypointsContainer;
                                                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                            if (constraintLayout2 != null) {
                                                                                i = R.id.waypointsRecyclerView;
                                                                                WaypointView waypointView = (WaypointView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (waypointView != null) {
                                                                                    return new ActivityNavigatorBinding((ConstraintLayout) rootView, bottomSheetNavigatorBindingBind, materialButton, materialButton2, constraintLayout, guideline, imageButton, materialButton3, materialButton4, imageButton2, materialButton5, linearLayout, mapView, materialButton6, navigatorSearchResultView, navigatorSearchView, actionBarNavigatorBindingBind, relativeLayout, textView, viewMenuSettingsBindingBind, constraintLayout2, waypointView);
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
