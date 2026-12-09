package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.here.sdk.mapview.MapView;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentImportRouteBinding implements ViewBinding {
    public final MaterialButton btnAction;
    public final EditText etName;
    public final ImageButton imbEdit;
    public final LinearLayout layoutMetadata;
    public final MapView mapView;
    private final LinearLayout rootView;
    public final RecyclerView rvWaypoint;
    public final TextView tvTotalDistance;
    public final TextView tvTotalTime;

    private FragmentImportRouteBinding(LinearLayout rootView, MaterialButton btnAction, EditText etName, ImageButton imbEdit, LinearLayout layoutMetadata, MapView mapView, RecyclerView rvWaypoint, TextView tvTotalDistance, TextView tvTotalTime) {
        this.rootView = rootView;
        this.btnAction = btnAction;
        this.etName = etName;
        this.imbEdit = imbEdit;
        this.layoutMetadata = layoutMetadata;
        this.mapView = mapView;
        this.rvWaypoint = rvWaypoint;
        this.tvTotalDistance = tvTotalDistance;
        this.tvTotalTime = tvTotalTime;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentImportRouteBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentImportRouteBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_import_route, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentImportRouteBinding bind(View rootView) {
        int i = R.id.btn_action;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.et_name;
            EditText editText = (EditText) ViewBindings.findChildViewById(rootView, i);
            if (editText != null) {
                i = R.id.imb_edit;
                ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(rootView, i);
                if (imageButton != null) {
                    i = R.id.layout_metadata;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        i = R.id.mapView;
                        MapView mapView = (MapView) ViewBindings.findChildViewById(rootView, i);
                        if (mapView != null) {
                            i = R.id.rv_waypoint;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                            if (recyclerView != null) {
                                i = R.id.tv_total_distance;
                                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView != null) {
                                    i = R.id.tv_total_time;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView2 != null) {
                                        return new FragmentImportRouteBinding((LinearLayout) rootView, materialButton, editText, imageButton, linearLayout, mapView, recyclerView, textView, textView2);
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
