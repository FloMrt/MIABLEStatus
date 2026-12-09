package com.piaggio.bike.ui.service;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.base.BaseViewBindingActivity;
import com.piaggio.bike.data.entities.ServiceProgram;
import com.piaggio.bike.database.entities.Vehicle;
import com.piaggio.bike.databinding.ActivityServiceBinding;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: ServiceActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/service/ServiceActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityServiceBinding;", "Lcom/piaggio/bike/ui/service/ServiceFragment$Listener;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onServiceClick", "serviceProgram", "Lcom/piaggio/bike/data/entities/ServiceProgram;", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ServiceActivity extends BaseViewBindingActivity<ActivityServiceBinding> implements ServiceFragment.Listener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String KEY_VEHICLE = "vehicle";

    @JvmStatic
    public static final void start(Context context, Vehicle vehicle) {
        INSTANCE.start(context, vehicle);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.service.ServiceActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: ServiceActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityServiceBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityServiceBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityServiceBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityServiceBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityServiceBinding.inflate(p0);
        }
    }

    public ServiceActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: ServiceActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/piaggio/bike/ui/service/ServiceActivity$Companion;", "", "<init>", "()V", "KEY_VEHICLE", "", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "vehicle", "Lcom/piaggio/bike/database/entities/Vehicle;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void start(Context context, Vehicle vehicle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(vehicle, "vehicle");
            Intent intent = new Intent(context, (Class<?>) ServiceActivity.class);
            intent.putExtra("vehicle", vehicle);
            context.startActivity(intent);
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ServiceActivity serviceActivity = this;
        AppBarLayout root = getViewBinding().toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseActivity.spacingWithStatusBar$default(serviceActivity, root, false, 2, null);
        FrameLayout mainContainer = getViewBinding().mainContainer;
        Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
        BaseActivity.spacingWithNavigationBar$default(serviceActivity, mainContainer, false, 2, null);
        setSupportActionBar(getViewBinding().toolbarLayout.toolbar);
        enableHomeAsUpNavigation(true);
        Serializable serializableExtra = getIntent().getSerializableExtra("vehicle");
        Vehicle vehicle = serializableExtra instanceof Vehicle ? (Vehicle) serializableExtra : null;
        if (vehicle == null) {
            throw new IllegalArgumentException("Argument for key vehicle cannot be null");
        }
        ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, ServiceFragment.INSTANCE.newInstance(vehicle), null, 0, 0, 0, 0, false, 252, null);
    }

    @Override // com.piaggio.bike.ui.service.ServiceFragment.Listener
    public void onServiceClick(ServiceProgram serviceProgram, Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(serviceProgram, "serviceProgram");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        ActivityExtensionKt.replaceFragment$default(this, R.id.mainContainer, ServiceDetailFragment.INSTANCE.newInstance(serviceProgram, vehicle), null, 0, 0, 0, 0, true, 124, null);
    }
}
