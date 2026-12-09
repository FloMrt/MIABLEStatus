package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class BottomSheetNavigatorBinding implements ViewBinding {
    public final Barrier barrier;
    public final Barrier barrierConsumption;
    public final Barrier barrierToll;
    public final ConstraintLayout drivingModeButtonContainer;
    public final AppCompatTextView navigationDrivingModeDesc;
    public final MaterialButton navigationDrivingModeEco;
    public final AppCompatTextView navigationDrivingModeLabel;
    public final MaterialButton navigationDrivingModeNormal;
    public final MaterialButton navigationDrivingModeSport;
    public final MaterialButton navigationDrivingModesInfoBtn;
    public final TextView navigationInfoArrivalTimeLabel;
    public final TextView navigationInfoArrivalTimeValue;
    public final AppCompatTextView navigationInfoArrived;
    public final TextView navigationInfoDestinationAddress;
    public final AppCompatTextView navigationInfoEtaConsLabel;
    public final AppCompatTextView navigationInfoEtaConsValue;
    public final TextView navigationInfoMapDownloadStatus;
    public final TextView navigationInfoResidualDistanceLabel;
    public final TextView navigationInfoResidualDistanceValue;
    public final MaterialButton navigationInfoResumeNavigation;
    public final MaterialButton navigationInfoStartNavigation;
    public final MaterialButton navigationInfoStopNavigation;
    public final AppCompatTextView navigationInfoSuggestedConsLabel;
    public final AppCompatTextView navigationInfoSuggestedConsValue;
    public final TextView navigationInfoTollRouteIndicator;
    public final MaterialButton navigationSaveRouteButton;
    public final MaterialButton navigationSkipWaypointButton;
    public final RelativeLayout navigatorButtonContainer;
    private final ScrollView rootView;

    private BottomSheetNavigatorBinding(ScrollView rootView, Barrier barrier, Barrier barrierConsumption, Barrier barrierToll, ConstraintLayout drivingModeButtonContainer, AppCompatTextView navigationDrivingModeDesc, MaterialButton navigationDrivingModeEco, AppCompatTextView navigationDrivingModeLabel, MaterialButton navigationDrivingModeNormal, MaterialButton navigationDrivingModeSport, MaterialButton navigationDrivingModesInfoBtn, TextView navigationInfoArrivalTimeLabel, TextView navigationInfoArrivalTimeValue, AppCompatTextView navigationInfoArrived, TextView navigationInfoDestinationAddress, AppCompatTextView navigationInfoEtaConsLabel, AppCompatTextView navigationInfoEtaConsValue, TextView navigationInfoMapDownloadStatus, TextView navigationInfoResidualDistanceLabel, TextView navigationInfoResidualDistanceValue, MaterialButton navigationInfoResumeNavigation, MaterialButton navigationInfoStartNavigation, MaterialButton navigationInfoStopNavigation, AppCompatTextView navigationInfoSuggestedConsLabel, AppCompatTextView navigationInfoSuggestedConsValue, TextView navigationInfoTollRouteIndicator, MaterialButton navigationSaveRouteButton, MaterialButton navigationSkipWaypointButton, RelativeLayout navigatorButtonContainer) {
        this.rootView = rootView;
        this.barrier = barrier;
        this.barrierConsumption = barrierConsumption;
        this.barrierToll = barrierToll;
        this.drivingModeButtonContainer = drivingModeButtonContainer;
        this.navigationDrivingModeDesc = navigationDrivingModeDesc;
        this.navigationDrivingModeEco = navigationDrivingModeEco;
        this.navigationDrivingModeLabel = navigationDrivingModeLabel;
        this.navigationDrivingModeNormal = navigationDrivingModeNormal;
        this.navigationDrivingModeSport = navigationDrivingModeSport;
        this.navigationDrivingModesInfoBtn = navigationDrivingModesInfoBtn;
        this.navigationInfoArrivalTimeLabel = navigationInfoArrivalTimeLabel;
        this.navigationInfoArrivalTimeValue = navigationInfoArrivalTimeValue;
        this.navigationInfoArrived = navigationInfoArrived;
        this.navigationInfoDestinationAddress = navigationInfoDestinationAddress;
        this.navigationInfoEtaConsLabel = navigationInfoEtaConsLabel;
        this.navigationInfoEtaConsValue = navigationInfoEtaConsValue;
        this.navigationInfoMapDownloadStatus = navigationInfoMapDownloadStatus;
        this.navigationInfoResidualDistanceLabel = navigationInfoResidualDistanceLabel;
        this.navigationInfoResidualDistanceValue = navigationInfoResidualDistanceValue;
        this.navigationInfoResumeNavigation = navigationInfoResumeNavigation;
        this.navigationInfoStartNavigation = navigationInfoStartNavigation;
        this.navigationInfoStopNavigation = navigationInfoStopNavigation;
        this.navigationInfoSuggestedConsLabel = navigationInfoSuggestedConsLabel;
        this.navigationInfoSuggestedConsValue = navigationInfoSuggestedConsValue;
        this.navigationInfoTollRouteIndicator = navigationInfoTollRouteIndicator;
        this.navigationSaveRouteButton = navigationSaveRouteButton;
        this.navigationSkipWaypointButton = navigationSkipWaypointButton;
        this.navigatorButtonContainer = navigatorButtonContainer;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }

    public static BottomSheetNavigatorBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static BottomSheetNavigatorBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.bottom_sheet_navigator, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static BottomSheetNavigatorBinding bind(View rootView) {
        int i = R.id.barrier;
        Barrier barrier = (Barrier) ViewBindings.findChildViewById(rootView, i);
        if (barrier != null) {
            i = R.id.barrier_consumption;
            Barrier barrier2 = (Barrier) ViewBindings.findChildViewById(rootView, i);
            if (barrier2 != null) {
                i = R.id.barrier_toll;
                Barrier barrier3 = (Barrier) ViewBindings.findChildViewById(rootView, i);
                if (barrier3 != null) {
                    i = R.id.drivingModeButtonContainer;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                    if (constraintLayout != null) {
                        i = R.id.navigationDrivingModeDesc;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                        if (appCompatTextView != null) {
                            i = R.id.navigationDrivingModeEco;
                            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                            if (materialButton != null) {
                                i = R.id.navigationDrivingModeLabel;
                                AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                                if (appCompatTextView2 != null) {
                                    i = R.id.navigationDrivingModeNormal;
                                    MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                    if (materialButton2 != null) {
                                        i = R.id.navigationDrivingModeSport;
                                        MaterialButton materialButton3 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                        if (materialButton3 != null) {
                                            i = R.id.navigationDrivingModesInfoBtn;
                                            MaterialButton materialButton4 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                            if (materialButton4 != null) {
                                                i = R.id.navigationInfoArrivalTimeLabel;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView != null) {
                                                    i = R.id.navigationInfoArrivalTimeValue;
                                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView2 != null) {
                                                        i = R.id.navigationInfoArrived;
                                                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (appCompatTextView3 != null) {
                                                            i = R.id.navigationInfoDestinationAddress;
                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                            if (textView3 != null) {
                                                                i = R.id.navigationInfoEtaConsLabel;
                                                                AppCompatTextView appCompatTextView4 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                                                                if (appCompatTextView4 != null) {
                                                                    i = R.id.navigationInfoEtaConsValue;
                                                                    AppCompatTextView appCompatTextView5 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                                                                    if (appCompatTextView5 != null) {
                                                                        i = R.id.navigationInfoMapDownloadStatus;
                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                        if (textView4 != null) {
                                                                            i = R.id.navigationInfoResidualDistanceLabel;
                                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                            if (textView5 != null) {
                                                                                i = R.id.navigationInfoResidualDistanceValue;
                                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                if (textView6 != null) {
                                                                                    i = R.id.navigationInfoResumeNavigation;
                                                                                    MaterialButton materialButton5 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (materialButton5 != null) {
                                                                                        i = R.id.navigationInfoStartNavigation;
                                                                                        MaterialButton materialButton6 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (materialButton6 != null) {
                                                                                            i = R.id.navigationInfoStopNavigation;
                                                                                            MaterialButton materialButton7 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (materialButton7 != null) {
                                                                                                i = R.id.navigationInfoSuggestedConsLabel;
                                                                                                AppCompatTextView appCompatTextView6 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (appCompatTextView6 != null) {
                                                                                                    i = R.id.navigationInfoSuggestedConsValue;
                                                                                                    AppCompatTextView appCompatTextView7 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (appCompatTextView7 != null) {
                                                                                                        i = R.id.navigationInfoTollRouteIndicator;
                                                                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                        if (textView7 != null) {
                                                                                                            i = R.id.navigationSaveRouteButton;
                                                                                                            MaterialButton materialButton8 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                                                                                            if (materialButton8 != null) {
                                                                                                                i = R.id.navigationSkipWaypointButton;
                                                                                                                MaterialButton materialButton9 = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                                                                                                                if (materialButton9 != null) {
                                                                                                                    i = R.id.navigatorButtonContainer;
                                                                                                                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                    if (relativeLayout != null) {
                                                                                                                        return new BottomSheetNavigatorBinding((ScrollView) rootView, barrier, barrier2, barrier3, constraintLayout, appCompatTextView, materialButton, appCompatTextView2, materialButton2, materialButton3, materialButton4, textView, textView2, appCompatTextView3, textView3, appCompatTextView4, appCompatTextView5, textView4, textView5, textView6, materialButton5, materialButton6, materialButton7, appCompatTextView6, appCompatTextView7, textView7, materialButton8, materialButton9, relativeLayout);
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
