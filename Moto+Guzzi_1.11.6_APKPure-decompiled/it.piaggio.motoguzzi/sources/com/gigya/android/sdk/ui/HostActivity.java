package com.gigya.android.sdk.ui;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import com.gigya.android.sdk.Config;
import com.gigya.android.sdk.Gigya;
import com.gigya.android.sdk.utils.UiUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class HostActivity extends AppCompatActivity {
    public static final String EXTRA_LIFECYCLE_CALLBACKS_ID = "lifecycleCallbacks_id";
    private HostActivityLifecycleCallbacks _lifecycleCallbacks;
    private FrameLayout _mainFrame;
    private ProgressBar _progressBar;
    private int _lifecycleCallbacksId = -1;
    private final List<OnBackPressListener> backPressHandlerList = new ArrayList();

    public static abstract class HostActivityLifecycleCallbacks {
        public void onActivityResult(AppCompatActivity appCompatActivity, int i, int i2, Intent intent) {
        }

        public abstract void onCreate(AppCompatActivity appCompatActivity, Bundle bundle);

        public void onNewIntent(AppCompatActivity appCompatActivity, Intent intent) {
        }

        public void onResume(AppCompatActivity appCompatActivity) {
        }

        public void onStart(AppCompatActivity appCompatActivity) {
        }
    }

    public interface OnBackPressListener {
        boolean onBackPressed();
    }

    public static void present(Context context, HostActivityLifecycleCallbacks hostActivityLifecycleCallbacks) {
        Intent intent = new Intent(context, (Class<?>) HostActivity.class);
        intent.putExtra(EXTRA_LIFECYCLE_CALLBACKS_ID, Presenter.addLifecycleCallbacks(hostActivityLifecycleCallbacks));
        intent.setFlags(268500992);
        context.startActivity(intent);
    }

    public HostActivityLifecycleCallbacks getLifecycleCallbacks() {
        return this._lifecycleCallbacks;
    }

    private void secureIfNeeded() {
        try {
            if (((Config) Gigya.getContainer().get(Config.class)).isSecureActivities()) {
                UiUtils.secureActivity(getWindow());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        secureIfNeeded();
        this._mainFrame = new FrameLayout(this);
        addProgressBar();
        setContentView(this._mainFrame);
        if (getIntent() != null && getIntent().getExtras() != null) {
            int intExtra = getIntent().getIntExtra(EXTRA_LIFECYCLE_CALLBACKS_ID, -1);
            this._lifecycleCallbacksId = intExtra;
            if (intExtra == -1) {
                finish();
                return;
            }
            this._lifecycleCallbacks = Presenter.getCallbacks(intExtra);
        }
        HostActivityLifecycleCallbacks hostActivityLifecycleCallbacks = this._lifecycleCallbacks;
        if (hostActivityLifecycleCallbacks != null) {
            hostActivityLifecycleCallbacks.onCreate(this, bundle);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        HostActivityLifecycleCallbacks hostActivityLifecycleCallbacks = this._lifecycleCallbacks;
        if (hostActivityLifecycleCallbacks != null) {
            hostActivityLifecycleCallbacks.onStart(this);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        HostActivityLifecycleCallbacks hostActivityLifecycleCallbacks = this._lifecycleCallbacks;
        if (hostActivityLifecycleCallbacks != null) {
            hostActivityLifecycleCallbacks.onResume(this);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        HostActivityLifecycleCallbacks hostActivityLifecycleCallbacks = this._lifecycleCallbacks;
        if (hostActivityLifecycleCallbacks != null) {
            hostActivityLifecycleCallbacks.onActivityResult(this, i, i2, intent);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        HostActivityLifecycleCallbacks hostActivityLifecycleCallbacks = this._lifecycleCallbacks;
        if (hostActivityLifecycleCallbacks != null) {
            hostActivityLifecycleCallbacks.onNewIntent(this, intent);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        Presenter.flushLifecycleCallbacks(this._lifecycleCallbacksId);
        super.finish();
        overridePendingTransition(0, 0);
    }

    private void addProgressBar() {
        ProgressBar progressBar = new ProgressBar(this, null, R.attr.progressBarStyleSmall);
        this._progressBar = progressBar;
        progressBar.setIndeterminate(true);
        this._progressBar.setVisibility(8);
        this._mainFrame.addView(this._progressBar, new FrameLayout.LayoutParams(-2, -2));
    }

    public void addBackPressListener(OnBackPressListener onBackPressListener) {
        this.backPressHandlerList.add(onBackPressListener);
    }

    public void removeBackPressListener(OnBackPressListener onBackPressListener) {
        this.backPressHandlerList.remove(onBackPressListener);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.backPressHandlerList.size() == 0) {
            super.onBackPressed();
        }
        Iterator<OnBackPressListener> it2 = this.backPressHandlerList.iterator();
        while (it2.hasNext()) {
            it2.next().onBackPressed();
        }
        super.onBackPressed();
    }

    public void showProgress() {
        if (this._progressBar.getVisibility() == 8) {
            this._progressBar.setVisibility(0);
        }
    }

    public void dismissProgress() {
        if (this._progressBar.getVisibility() == 0) {
            this._progressBar.setVisibility(8);
        }
    }
}
