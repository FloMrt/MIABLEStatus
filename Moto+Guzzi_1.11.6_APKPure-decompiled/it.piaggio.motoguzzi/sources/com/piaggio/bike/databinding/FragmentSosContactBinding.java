package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;
import com.piaggio.bike.ui.sos.view.SosAddContactView;
import com.piaggio.bike.ui.sos.view.SosContactsView;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentSosContactBinding implements ViewBinding {
    public final SosAddContactView addContactView;
    public final SosContactsView contactView;
    public final LinearLayoutCompat llContainer;
    private final SwipeRefreshLayout rootView;
    public final SwipeRefreshLayout swipeRefreshLayout;
    public final TextView tvContactDisabled;
    public final TextView tvContactMessage;
    public final ViewRs440SosContactMessageBinding viewRs440Message;

    private FragmentSosContactBinding(SwipeRefreshLayout rootView, SosAddContactView addContactView, SosContactsView contactView, LinearLayoutCompat llContainer, SwipeRefreshLayout swipeRefreshLayout, TextView tvContactDisabled, TextView tvContactMessage, ViewRs440SosContactMessageBinding viewRs440Message) {
        this.rootView = rootView;
        this.addContactView = addContactView;
        this.contactView = contactView;
        this.llContainer = llContainer;
        this.swipeRefreshLayout = swipeRefreshLayout;
        this.tvContactDisabled = tvContactDisabled;
        this.tvContactMessage = tvContactMessage;
        this.viewRs440Message = viewRs440Message;
    }

    @Override // androidx.viewbinding.ViewBinding
    public SwipeRefreshLayout getRoot() {
        return this.rootView;
    }

    public static FragmentSosContactBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentSosContactBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_sos_contact, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentSosContactBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R.id.add_contact_view;
        SosAddContactView sosAddContactView = (SosAddContactView) ViewBindings.findChildViewById(rootView, i);
        if (sosAddContactView != null) {
            i = R.id.contact_view;
            SosContactsView sosContactsView = (SosContactsView) ViewBindings.findChildViewById(rootView, i);
            if (sosContactsView != null) {
                i = R.id.llContainer;
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(rootView, i);
                if (linearLayoutCompat != null) {
                    SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) rootView;
                    i = R.id.tvContactDisabled;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.tvContactMessage;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.viewRs440Message))) != null) {
                            return new FragmentSosContactBinding(swipeRefreshLayout, sosAddContactView, sosContactsView, linearLayoutCompat, swipeRefreshLayout, textView, textView2, ViewRs440SosContactMessageBinding.bind(viewFindChildViewById));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
