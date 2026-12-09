package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class IncludeContactsItemBinding implements ViewBinding {
    public final ImageView contactsItemIcon;
    public final TextView contactsItemSubitle;
    public final TextView contactsItemTitle;
    private final CardView rootView;

    private IncludeContactsItemBinding(CardView rootView, ImageView contactsItemIcon, TextView contactsItemSubitle, TextView contactsItemTitle) {
        this.rootView = rootView;
        this.contactsItemIcon = contactsItemIcon;
        this.contactsItemSubitle = contactsItemSubitle;
        this.contactsItemTitle = contactsItemTitle;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static IncludeContactsItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static IncludeContactsItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.include_contacts_item, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static IncludeContactsItemBinding bind(View rootView) {
        int i = R.id.contactsItemIcon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.contactsItemSubitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.contactsItemTitle;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    return new IncludeContactsItemBinding((CardView) rootView, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
