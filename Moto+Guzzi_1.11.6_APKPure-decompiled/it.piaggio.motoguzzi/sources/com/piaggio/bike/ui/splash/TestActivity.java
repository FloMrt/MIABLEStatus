package com.piaggio.bike.ui.splash;

import android.os.Bundle;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: TestActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/piaggio/bike/ui/splash/TestActivity;", "Lcom/piaggio/bike/base/BaseActivity;", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TestActivity extends BaseActivity {
    private final String TAG = TestActivity.class.getName();

    @Override // com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        String action;
        super.onCreate(savedInstanceState);
        if (!isTaskRoot() && getIntent().hasCategory("android.intent.category.LAUNCHER") && (action = getIntent().getAction()) != null && action.equals("android.intent.action.MAIN")) {
            finish();
        } else {
            setContentView(R.layout.activity_test);
        }
    }
}
