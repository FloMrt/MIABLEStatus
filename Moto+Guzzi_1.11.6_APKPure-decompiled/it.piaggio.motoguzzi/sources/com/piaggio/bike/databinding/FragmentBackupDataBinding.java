package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentBackupDataBinding implements ViewBinding {
    public final ImageView imvAllChecked;
    public final ImageView imvCxcLaptimeChecked;
    public final ImageView imvCxcSettingsChecked;
    public final ImageView imvGarageChecked;
    public final ImageView imvHistoryTripsChecked;
    public final LinearLayout layoutAll;
    public final LinearLayout layoutCxcLaptime;
    public final LinearLayout layoutCxcSettings;
    public final LinearLayout layoutGarage;
    public final LinearLayout layoutHistoryTrips;
    private final NestedScrollView rootView;
    public final TextView tvBackup;

    private FragmentBackupDataBinding(NestedScrollView rootView, ImageView imvAllChecked, ImageView imvCxcLaptimeChecked, ImageView imvCxcSettingsChecked, ImageView imvGarageChecked, ImageView imvHistoryTripsChecked, LinearLayout layoutAll, LinearLayout layoutCxcLaptime, LinearLayout layoutCxcSettings, LinearLayout layoutGarage, LinearLayout layoutHistoryTrips, TextView tvBackup) {
        this.rootView = rootView;
        this.imvAllChecked = imvAllChecked;
        this.imvCxcLaptimeChecked = imvCxcLaptimeChecked;
        this.imvCxcSettingsChecked = imvCxcSettingsChecked;
        this.imvGarageChecked = imvGarageChecked;
        this.imvHistoryTripsChecked = imvHistoryTripsChecked;
        this.layoutAll = layoutAll;
        this.layoutCxcLaptime = layoutCxcLaptime;
        this.layoutCxcSettings = layoutCxcSettings;
        this.layoutGarage = layoutGarage;
        this.layoutHistoryTrips = layoutHistoryTrips;
        this.tvBackup = tvBackup;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentBackupDataBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentBackupDataBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_backup_data, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentBackupDataBinding bind(View rootView) {
        int i = R.id.imv_all_checked;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.imv_cxc_laptime_checked;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.imv_cxc_settings_checked;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView3 != null) {
                    i = R.id.imv_garage_checked;
                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView4 != null) {
                        i = R.id.imv_history_trips_checked;
                        ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                        if (imageView5 != null) {
                            i = R.id.layout_all;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                            if (linearLayout != null) {
                                i = R.id.layout_cxc_laptime;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                if (linearLayout2 != null) {
                                    i = R.id.layout_cxc_settings;
                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (linearLayout3 != null) {
                                        i = R.id.layout_garage;
                                        LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                        if (linearLayout4 != null) {
                                            i = R.id.layout_history_trips;
                                            LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                                            if (linearLayout5 != null) {
                                                i = R.id.tvBackup;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView != null) {
                                                    return new FragmentBackupDataBinding((NestedScrollView) rootView, imageView, imageView2, imageView3, imageView4, imageView5, linearLayout, linearLayout2, linearLayout3, linearLayout4, linearLayout5, textView);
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
