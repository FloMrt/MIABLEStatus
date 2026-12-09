package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.divider.MaterialDivider;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewCircuitDetailSettingsBinding implements ViewBinding {
    public final Group customSettingsView;
    public final MaterialDivider divider;
    public final ImageView ivAdd;
    public final Button pushDefaultSettings;
    public final TextView pushDefaultSettingsNote;
    private final NestedScrollView rootView;
    public final RecyclerView rvSetting;
    public final TextView textView1;
    public final TextView textView2;

    private ViewCircuitDetailSettingsBinding(NestedScrollView rootView, Group customSettingsView, MaterialDivider divider, ImageView ivAdd, Button pushDefaultSettings, TextView pushDefaultSettingsNote, RecyclerView rvSetting, TextView textView1, TextView textView2) {
        this.rootView = rootView;
        this.customSettingsView = customSettingsView;
        this.divider = divider;
        this.ivAdd = ivAdd;
        this.pushDefaultSettings = pushDefaultSettings;
        this.pushDefaultSettingsNote = pushDefaultSettingsNote;
        this.rvSetting = rvSetting;
        this.textView1 = textView1;
        this.textView2 = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static ViewCircuitDetailSettingsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewCircuitDetailSettingsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.view_circuit_detail_settings, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ViewCircuitDetailSettingsBinding bind(View rootView) {
        int i = R.id.customSettingsView;
        Group group = (Group) ViewBindings.findChildViewById(rootView, i);
        if (group != null) {
            i = R.id.divider;
            MaterialDivider materialDivider = (MaterialDivider) ViewBindings.findChildViewById(rootView, i);
            if (materialDivider != null) {
                i = R.id.ivAdd;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.pushDefaultSettings;
                    Button button = (Button) ViewBindings.findChildViewById(rootView, i);
                    if (button != null) {
                        i = R.id.pushDefaultSettingsNote;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.rvSetting;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                            if (recyclerView != null) {
                                i = R.id.textView1;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView2 != null) {
                                    i = R.id.textView2;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView3 != null) {
                                        return new ViewCircuitDetailSettingsBinding((NestedScrollView) rootView, group, materialDivider, imageView, button, textView, recyclerView, textView2, textView3);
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
