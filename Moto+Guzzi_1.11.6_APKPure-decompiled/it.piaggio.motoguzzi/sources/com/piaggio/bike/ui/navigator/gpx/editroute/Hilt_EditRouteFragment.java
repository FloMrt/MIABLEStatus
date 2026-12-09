package com.piaggio.bike.ui.navigator.gpx.editroute;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import com.piaggio.bike.ui.navigator.gpx.importroute.ImportRouteFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.managers.FragmentComponentManager;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import dagger.hilt.internal.Preconditions;
import dagger.hilt.internal.UnsafeCasts;

/* JADX INFO: loaded from: classes4.dex */
public abstract class Hilt_EditRouteFragment extends ImportRouteFragment {
    private ContextWrapper componentContext;
    private boolean disableGetContextFix = false;
    private boolean injected = false;

    @Override // com.piaggio.bike.ui.navigator.gpx.importroute.Hilt_ImportRouteFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        initializeComponentContext();
        inject();
    }

    @Override // com.piaggio.bike.ui.navigator.gpx.importroute.Hilt_ImportRouteFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.componentContext;
        Preconditions.checkState(contextWrapper == null || FragmentComponentManager.findActivity(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        initializeComponentContext();
        inject();
    }

    private void initializeComponentContext() {
        if (this.componentContext == null) {
            this.componentContext = FragmentComponentManager.createContextWrapper(super.getContext(), this);
            this.disableGetContextFix = FragmentGetContextFix.isFragmentGetContextFixDisabled(super.getContext());
        }
    }

    @Override // com.piaggio.bike.ui.navigator.gpx.importroute.Hilt_ImportRouteFragment, androidx.fragment.app.Fragment
    public Context getContext() {
        if (super.getContext() == null && !this.disableGetContextFix) {
            return null;
        }
        initializeComponentContext();
        return this.componentContext;
    }

    @Override // com.piaggio.bike.ui.navigator.gpx.importroute.Hilt_ImportRouteFragment, androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle savedInstanceState) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(savedInstanceState);
        return layoutInflaterOnGetLayoutInflater.cloneInContext(FragmentComponentManager.createContextWrapper(layoutInflaterOnGetLayoutInflater, this));
    }

    @Override // com.piaggio.bike.ui.navigator.gpx.importroute.Hilt_ImportRouteFragment
    protected void inject() {
        if (this.injected) {
            return;
        }
        this.injected = true;
        ((EditRouteFragment_GeneratedInjector) ((GeneratedComponentManagerHolder) UnsafeCasts.unsafeCast(this)).generatedComponent()).injectEditRouteFragment((EditRouteFragment) UnsafeCasts.unsafeCast(this));
    }
}
