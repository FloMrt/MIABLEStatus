package com.piaggio.bike.ui.navigator.settings.mapDownload;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.databinding.ActivityNavigatorMapDownloadBinding;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigatorMapDownloadActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\b\u0010\f\u001a\u00020\tH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/ui/navigator/settings/mapDownload/NavigatorMapDownloadActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityNavigatorMapDownloadBinding;", "Lcom/piaggio/bike/ui/navigator/settings/mapDownload/NavigatorMapDownloaderFragment$Listener;", "<init>", "()V", "TAG", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "launchDownloadMaps", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class NavigatorMapDownloadActivity extends Hilt_NavigatorMapDownloadActivity<ActivityNavigatorMapDownloadBinding> implements NavigatorMapDownloaderFragment.Listener {
    private final String TAG;

    /* JADX INFO: renamed from: com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloadActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: NavigatorMapDownloadActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityNavigatorMapDownloadBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityNavigatorMapDownloadBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityNavigatorMapDownloadBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityNavigatorMapDownloadBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityNavigatorMapDownloadBinding.inflate(p0);
        }
    }

    public NavigatorMapDownloadActivity() {
        super(AnonymousClass1.INSTANCE);
        this.TAG = "[DEBUG NMDA]";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.ui.navigator.settings.mapDownload.Hilt_NavigatorMapDownloadActivity, com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        NavigatorMapDownloadActivity navigatorMapDownloadActivity = this;
        AppBarLayout root = ((ActivityNavigatorMapDownloadBinding) getViewBinding()).toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseActivity.spacingWithStatusBar$default(navigatorMapDownloadActivity, root, false, 2, null);
        FrameLayout container = ((ActivityNavigatorMapDownloadBinding) getViewBinding()).container;
        Intrinsics.checkNotNullExpressionValue(container, "container");
        BaseActivity.spacingWithNavigationBar$default(navigatorMapDownloadActivity, container, false, 2, null);
        setSupportActionBar(((ActivityNavigatorMapDownloadBinding) getViewBinding()).toolbarLayout.toolbar);
        enableHomeAsUpNavigation(true);
        Log.d(this.TAG, "dowloader fragment");
        setShouldOverrideOnBackPressed(true);
        ActivityExtensionKt.replaceFragment$default(this, R.id.container, new NavigatorMapDownloaderFragment(), null, 0, 0, 0, 0, false, 252, null);
    }

    @Override // com.piaggio.bike.ui.navigator.settings.mapDownload.NavigatorMapDownloaderFragment.Listener
    public void launchDownloadMaps() {
        Log.d(this.TAG, "launch download maps");
        setShouldOverrideOnBackPressed(false);
        ActivityExtensionKt.replaceFragment$default(this, R.id.container, new NavigatorMapDownloaderListFragment(), null, 0, 0, 0, 0, true, 124, null);
    }
}
