package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;
import com.piaggio.bike.ui.sos.view.SosAcceptedRequestView;
import com.piaggio.bike.ui.sos.view.SosPendingRequestView;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentSosRequestBinding implements ViewBinding {
    public final SosAcceptedRequestView acceptedRequestView;
    public final SosPendingRequestView pendingRequestView;
    private final NestedScrollView rootView;

    private FragmentSosRequestBinding(NestedScrollView rootView, SosAcceptedRequestView acceptedRequestView, SosPendingRequestView pendingRequestView) {
        this.rootView = rootView;
        this.acceptedRequestView = acceptedRequestView;
        this.pendingRequestView = pendingRequestView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentSosRequestBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentSosRequestBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_sos_request, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentSosRequestBinding bind(View rootView) {
        int i = R.id.accepted_request_view;
        SosAcceptedRequestView sosAcceptedRequestView = (SosAcceptedRequestView) ViewBindings.findChildViewById(rootView, i);
        if (sosAcceptedRequestView != null) {
            i = R.id.pending_request_view;
            SosPendingRequestView sosPendingRequestView = (SosPendingRequestView) ViewBindings.findChildViewById(rootView, i);
            if (sosPendingRequestView != null) {
                return new FragmentSosRequestBinding((NestedScrollView) rootView, sosAcceptedRequestView, sosPendingRequestView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
