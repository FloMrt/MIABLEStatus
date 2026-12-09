package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ToggleButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.otaliastudios.cameraview.CameraView;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentCommunityCameraBinding implements ViewBinding {
    public final CameraView camera;
    public final ToggleButton cameraFlashButton;
    public final MaterialButton cameraImportFromGallery;
    public final FloatingActionButton cameraTakePhoto;
    public final ToggleButton cameraTypeButton;
    private final ConstraintLayout rootView;

    private FragmentCommunityCameraBinding(ConstraintLayout rootView, CameraView camera, ToggleButton cameraFlashButton, MaterialButton cameraImportFromGallery, FloatingActionButton cameraTakePhoto, ToggleButton cameraTypeButton) {
        this.rootView = rootView;
        this.camera = camera;
        this.cameraFlashButton = cameraFlashButton;
        this.cameraImportFromGallery = cameraImportFromGallery;
        this.cameraTakePhoto = cameraTakePhoto;
        this.cameraTypeButton = cameraTypeButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentCommunityCameraBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentCommunityCameraBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_community_camera, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentCommunityCameraBinding bind(View rootView) {
        int i = R.id.camera;
        CameraView cameraView = (CameraView) ViewBindings.findChildViewById(rootView, i);
        if (cameraView != null) {
            i = R.id.cameraFlashButton;
            ToggleButton toggleButton = (ToggleButton) ViewBindings.findChildViewById(rootView, i);
            if (toggleButton != null) {
                i = R.id.cameraImportFromGallery;
                MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
                if (materialButton != null) {
                    i = R.id.cameraTakePhoto;
                    FloatingActionButton floatingActionButton = (FloatingActionButton) ViewBindings.findChildViewById(rootView, i);
                    if (floatingActionButton != null) {
                        i = R.id.cameraTypeButton;
                        ToggleButton toggleButton2 = (ToggleButton) ViewBindings.findChildViewById(rootView, i);
                        if (toggleButton2 != null) {
                            return new FragmentCommunityCameraBinding((ConstraintLayout) rootView, cameraView, toggleButton, materialButton, floatingActionButton, toggleButton2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
