package com.piaggio.bike.ui.vehicle.livetracking;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseViewBindingActivity;
import com.piaggio.bike.databinding.ActivityVehicleLiveTrackingBinding;
import com.piaggio.bike.utils.extension.ActivityExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: LiveTrackingActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/livetracking/LiveTrackingActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityVehicleLiveTrackingBinding;", "<init>", "()V", "bindView", "", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LiveTrackingActivity extends BaseViewBindingActivity<ActivityVehicleLiveTrackingBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final void start(Context context, boolean z) {
        INSTANCE.start(context, z);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.livetracking.LiveTrackingActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: LiveTrackingActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityVehicleLiveTrackingBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityVehicleLiveTrackingBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityVehicleLiveTrackingBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityVehicleLiveTrackingBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityVehicleLiveTrackingBinding.inflate(p0);
        }
    }

    public LiveTrackingActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: LiveTrackingActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/livetracking/LiveTrackingActivity$Companion;", "", "<init>", "()V", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "smartRangeEnabled", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void start$default(Companion companion, Context context, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            companion.start(context, z);
        }

        @JvmStatic
        public final void start(Context context, boolean smartRangeEnabled) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) LiveTrackingActivity.class);
            intent.putExtra("isSmartRangeEnabled", smartRangeEnabled);
            context.startActivity(intent);
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void bindView() {
        super.bindView();
        LiveTrackingFragment liveTrackingFragmentNewInstance = LiveTrackingFragment.INSTANCE.newInstance();
        liveTrackingFragmentNewInstance.setSmartRangeEnabled(getIntent().getBooleanExtra("isSmartRangeEnabled", false));
        ActivityExtensionKt.replaceFragment$default(this, R.id.container, liveTrackingFragmentNewInstance, null, 0, 0, 0, 0, false, 252, null);
    }
}
