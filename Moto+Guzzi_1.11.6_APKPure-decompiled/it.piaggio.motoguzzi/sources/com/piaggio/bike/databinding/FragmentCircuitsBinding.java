package com.piaggio.bike.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.piaggio.bike.R;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentCircuitsBinding implements ViewBinding {
    public final Spinner countryChooser;
    public final MaterialCardView cvAllRideData;
    public final MaterialCardView cvSuggestionSearch;
    public final TextInputEditText etSearch;
    public final ImageView imageView1;
    public final RecyclerView recyclerView;
    private final ConstraintLayout rootView;
    public final RecyclerView rvSuggestionSearch;
    public final TextView textView1;
    public final TextInputLayout tilSearch;
    public final TextView tvMyLocation;
    public final View viewRound;

    private FragmentCircuitsBinding(ConstraintLayout rootView, Spinner countryChooser, MaterialCardView cvAllRideData, MaterialCardView cvSuggestionSearch, TextInputEditText etSearch, ImageView imageView1, RecyclerView recyclerView, RecyclerView rvSuggestionSearch, TextView textView1, TextInputLayout tilSearch, TextView tvMyLocation, View viewRound) {
        this.rootView = rootView;
        this.countryChooser = countryChooser;
        this.cvAllRideData = cvAllRideData;
        this.cvSuggestionSearch = cvSuggestionSearch;
        this.etSearch = etSearch;
        this.imageView1 = imageView1;
        this.recyclerView = recyclerView;
        this.rvSuggestionSearch = rvSuggestionSearch;
        this.textView1 = textView1;
        this.tilSearch = tilSearch;
        this.tvMyLocation = tvMyLocation;
        this.viewRound = viewRound;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentCircuitsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentCircuitsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_circuits, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FragmentCircuitsBinding bind(View rootView) {
        View viewFindChildViewById;
        int i = R.id.countryChooser;
        Spinner spinner = (Spinner) ViewBindings.findChildViewById(rootView, i);
        if (spinner != null) {
            i = R.id.cvAllRideData;
            MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(rootView, i);
            if (materialCardView != null) {
                i = R.id.cvSuggestionSearch;
                MaterialCardView materialCardView2 = (MaterialCardView) ViewBindings.findChildViewById(rootView, i);
                if (materialCardView2 != null) {
                    i = R.id.etSearch;
                    TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(rootView, i);
                    if (textInputEditText != null) {
                        i = R.id.imageView1;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                        if (imageView != null) {
                            i = R.id.recyclerView;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                            if (recyclerView != null) {
                                i = R.id.rvSuggestionSearch;
                                RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(rootView, i);
                                if (recyclerView2 != null) {
                                    i = R.id.textView1;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                                    if (textView != null) {
                                        i = R.id.tilSearch;
                                        TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(rootView, i);
                                        if (textInputLayout != null) {
                                            i = R.id.tvMyLocation;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R.id.viewRound))) != null) {
                                                return new FragmentCircuitsBinding((ConstraintLayout) rootView, spinner, materialCardView, materialCardView2, textInputEditText, imageView, recyclerView, recyclerView2, textView, textInputLayout, textView2, viewFindChildViewById);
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
