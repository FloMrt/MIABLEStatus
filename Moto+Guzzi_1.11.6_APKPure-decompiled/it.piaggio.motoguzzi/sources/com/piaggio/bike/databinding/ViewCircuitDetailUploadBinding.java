package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewCircuitDetailUploadBinding implements ViewBinding {
    public final ConstraintLayout clFileActions;
    public final ImageView ivDelete;
    public final ImageView ivExport;
    private final ConstraintLayout rootView;
    public final RecyclerView rvTelemetryFiles;
    public final TextView textView1;

    private ViewCircuitDetailUploadBinding(ConstraintLayout rootView, ConstraintLayout clFileActions, ImageView ivDelete, ImageView ivExport, RecyclerView rvTelemetryFiles, TextView textView1) {
        this.rootView = rootView;
        this.clFileActions = clFileActions;
        this.ivDelete = ivDelete;
        this.ivExport = ivExport;
        this.rvTelemetryFiles = rvTelemetryFiles;
        this.textView1 = textView1;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ViewCircuitDetailUploadBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewCircuitDetailUploadBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.view_circuit_detail_upload, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ViewCircuitDetailUploadBinding bind(View rootView) {
        int i = R.id.clFileActions;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null) {
            i = R.id.ivDelete;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.ivExport;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, i);
                if (imageView2 != null) {
                    i = R.id.rvTelemetryFiles;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                    if (recyclerView != null) {
                        i = R.id.textView1;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            return new ViewCircuitDetailUploadBinding((ConstraintLayout) rootView, constraintLayout, imageView, imageView2, recyclerView, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
