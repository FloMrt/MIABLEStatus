package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentContactsBinding implements ViewBinding {
    public final IncludeContactsItemBinding contactsItemCallUs;
    public final IncludeContactsItemBinding contactsItemRoadAssistance;
    public final IncludeContactsItemBinding contactsItemWriteUs;
    public final LinearLayout mainContainer;
    private final NestedScrollView rootView;

    private FragmentContactsBinding(NestedScrollView rootView, IncludeContactsItemBinding contactsItemCallUs, IncludeContactsItemBinding contactsItemRoadAssistance, IncludeContactsItemBinding contactsItemWriteUs, LinearLayout mainContainer) {
        this.rootView = rootView;
        this.contactsItemCallUs = contactsItemCallUs;
        this.contactsItemRoadAssistance = contactsItemRoadAssistance;
        this.contactsItemWriteUs = contactsItemWriteUs;
        this.mainContainer = mainContainer;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentContactsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentContactsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_contacts, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentContactsBinding bind(View rootView) {
        int i = R.id.contactsItemCallUs;
        View viewFindChildViewById = ViewBindings.findChildViewById(rootView, i);
        if (viewFindChildViewById != null) {
            IncludeContactsItemBinding includeContactsItemBindingBind = IncludeContactsItemBinding.bind(viewFindChildViewById);
            i = R.id.contactsItemRoadAssistance;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, i);
            if (viewFindChildViewById2 != null) {
                IncludeContactsItemBinding includeContactsItemBindingBind2 = IncludeContactsItemBinding.bind(viewFindChildViewById2);
                i = R.id.contactsItemWriteUs;
                View viewFindChildViewById3 = ViewBindings.findChildViewById(rootView, i);
                if (viewFindChildViewById3 != null) {
                    IncludeContactsItemBinding includeContactsItemBindingBind3 = IncludeContactsItemBinding.bind(viewFindChildViewById3);
                    i = R.id.mainContainer;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        return new FragmentContactsBinding((NestedScrollView) rootView, includeContactsItemBindingBind, includeContactsItemBindingBind2, includeContactsItemBindingBind3, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
