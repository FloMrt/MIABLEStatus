package com.piaggio.bike.ui.splash;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import com.google.android.material.appbar.AppBarLayout;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.base.BaseViewBindingActivity;
import com.piaggio.bike.data.notification.AppNotificationManager;
import com.piaggio.bike.databinding.ActivityPostNotificationPermissionExplainBinding;
import com.piaggio.bike.utils.extension.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostNotificationPermissionExplainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\bH\u0002J\b\u0010\r\u001a\u00020\bH\u0014J\b\u0010\u000e\u001a\u00020\bH\u0002J\b\u0010\u000f\u001a\u00020\bH\u0002J\b\u0010\u0010\u001a\u00020\bH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/piaggio/bike/ui/splash/PostNotificationPermissionExplainActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityPostNotificationPermissionExplainBinding;", "<init>", "()V", "isRequested", "", "onActivityCreated", "", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "requestNotificationPermission", "onResume", "recheckNotificationPermission", "onPermissionGranted", "onPermissionDenied", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PostNotificationPermissionExplainActivity extends BaseViewBindingActivity<ActivityPostNotificationPermissionExplainBinding> {
    private boolean isRequested;

    /* JADX INFO: renamed from: com.piaggio.bike.ui.splash.PostNotificationPermissionExplainActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: PostNotificationPermissionExplainActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityPostNotificationPermissionExplainBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityPostNotificationPermissionExplainBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityPostNotificationPermissionExplainBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityPostNotificationPermissionExplainBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityPostNotificationPermissionExplainBinding.inflate(p0);
        }
    }

    public PostNotificationPermissionExplainActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        AppBarLayout root = getViewBinding().toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseActivity.spacingWithStatusBar$default(this, root, false, 2, null);
        setSupportActionBar(getViewBinding().toolbarLayout.toolbar);
        enableHomeAsUpNavigation(true);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayShowTitleEnabled(false);
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void bindView() {
        super.bindView();
        getViewBinding().btnAccept.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.splash.PostNotificationPermissionExplainActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.requestNotificationPermission();
            }
        });
        getViewBinding().btnDeny.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.splash.PostNotificationPermissionExplainActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onPermissionDenied();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestNotificationPermission() {
        PostNotificationPermissionExplainActivity postNotificationPermissionExplainActivity = this;
        if (ContextExtensionKt.isPermissionGranted(postNotificationPermissionExplainActivity, "android.permission.POST_NOTIFICATIONS")) {
            onPermissionGranted();
            return;
        }
        this.isRequested = true;
        AppNotificationManager.INSTANCE.createNotificationChannels(ContextExtensionKt.getNotificationManager(postNotificationPermissionExplainActivity));
    }

    @Override // com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        recheckNotificationPermission();
    }

    private final void recheckNotificationPermission() {
        if (this.isRequested) {
            if (ContextExtensionKt.isPermissionGranted(this, "android.permission.POST_NOTIFICATIONS")) {
                onPermissionGranted();
            } else {
                onPermissionDenied();
            }
        }
    }

    private final void onPermissionGranted() {
        setResult(-1);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPermissionDenied() {
        setResult(0);
        finish();
    }
}
