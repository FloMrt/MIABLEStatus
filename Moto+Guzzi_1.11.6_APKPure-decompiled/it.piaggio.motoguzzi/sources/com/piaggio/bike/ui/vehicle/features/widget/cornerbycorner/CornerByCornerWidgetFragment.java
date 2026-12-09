package com.piaggio.bike.ui.vehicle.features.widget.cornerbycorner;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.piaggio.bike.R;
import com.piaggio.bike.core.extension.ViewExt__ViewExtKt;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.entities.Language;
import com.piaggio.bike.data.preferences.PersistentPreferences;
import com.piaggio.bike.databinding.FragmentCornerByCornerWidgetBinding;
import com.piaggio.bike.ui.commons.DialogSettings;
import com.piaggio.bike.ui.commons.WebViewActivity;
import com.piaggio.bike.ui.vehicle.features.cornerbycorner.CornerByCornerActivity;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CornerByCornerWidgetFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/widget/cornerbycorner/CornerByCornerWidgetFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentCornerByCornerWidgetBinding;", "<init>", "()V", "bindView", "", "onResume", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class CornerByCornerWidgetFragment extends Hilt_CornerByCornerWidgetFragment<FragmentCornerByCornerWidgetBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final CornerByCornerWidgetFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.features.widget.cornerbycorner.CornerByCornerWidgetFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: CornerByCornerWidgetFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentCornerByCornerWidgetBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentCornerByCornerWidgetBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentCornerByCornerWidgetBinding;", 0);
        }

        public final FragmentCornerByCornerWidgetBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentCornerByCornerWidgetBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentCornerByCornerWidgetBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public CornerByCornerWidgetFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: CornerByCornerWidgetFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/widget/cornerbycorner/CornerByCornerWidgetFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/vehicle/features/widget/cornerbycorner/CornerByCornerWidgetFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final CornerByCornerWidgetFragment newInstance() {
            return new CornerByCornerWidgetFragment();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        if (DataManager.INSTANCE.hasGPSModule()) {
            ((FragmentCornerByCornerWidgetBinding) getViewBinding()).lockIcon.setVisibility(8);
        } else {
            ((FragmentCornerByCornerWidgetBinding) getViewBinding()).lockIcon.setVisibility(0);
        }
        final DataManager.CbcUIState cbcUIStateCheckCornerByCornerUIState = DataManager.INSTANCE.checkCornerByCornerUIState();
        ImageView ivBackdrop = ((FragmentCornerByCornerWidgetBinding) getViewBinding()).ivBackdrop;
        Intrinsics.checkNotNullExpressionValue(ivBackdrop, "ivBackdrop");
        ViewExt__ViewExtKt.singleClick$default(ivBackdrop, false, new Function1() { // from class: com.piaggio.bike.ui.vehicle.features.widget.cornerbycorner.CornerByCornerWidgetFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CornerByCornerWidgetFragment.bindView$lambda$0(cbcUIStateCheckCornerByCornerUIState, this, (View) obj);
            }
        }, 1, null);
        if (cbcUIStateCheckCornerByCornerUIState.isCornerFeatureEnabled()) {
            ((FragmentCornerByCornerWidgetBinding) getViewBinding()).tvTitle.setText(getString(R.string.cxc_header_title));
        } else {
            ((FragmentCornerByCornerWidgetBinding) getViewBinding()).tvTitle.setText(getString(R.string.cxc_header_title_laptimer));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$0(DataManager.CbcUIState cbcUIState, CornerByCornerWidgetFragment cornerByCornerWidgetFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (cbcUIState.isCornerFeatureEnabled() || cbcUIState.isLapTimerEnabled()) {
            cornerByCornerWidgetFragment.startActivity(CornerByCornerActivity.INSTANCE.newInstance(cornerByCornerWidgetFragment.requireContext()));
            if (!PersistentPreferences.INSTANCE.getCornerByCornerManualShown()) {
                PersistentPreferences.INSTANCE.setCornerByCornerManualShown(true);
                DataManager dataManager = DataManager.INSTANCE;
                String language = Locale.getDefault().getLanguage();
                Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
                Language language2 = dataManager.getLanguage(language);
                String cxcManualUrl = language2 != null ? language2.getCxcManualUrl() : null;
                if (cxcManualUrl == null) {
                    WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
                    Context contextRequireContext = cornerByCornerWidgetFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    Language language3 = DataManager.INSTANCE.getLanguage("en");
                    String cxcManualUrl2 = language3 != null ? language3.getCxcManualUrl() : null;
                    Intrinsics.checkNotNull(cxcManualUrl2);
                    companion.start(contextRequireContext, cxcManualUrl2);
                } else {
                    WebViewActivity.Companion companion2 = WebViewActivity.INSTANCE;
                    Context contextRequireContext2 = cornerByCornerWidgetFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    companion2.start(contextRequireContext2, cxcManualUrl);
                }
            }
        } else {
            DialogSettings dialogSettings = new DialogSettings();
            dialogSettings.setType(DialogSettings.Type.ERROR);
            String string = cornerByCornerWidgetFragment.getString(R.string.cxc_no_gps_present_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            dialogSettings.setTitle(string);
            String string2 = cornerByCornerWidgetFragment.getString(R.string.cxc_no_gps_present);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            dialogSettings.setMessage(string2);
            String string3 = cornerByCornerWidgetFragment.getString(R.string.common_ok);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            dialogSettings.setPositiveButtonLabel(string3);
            dialogSettings.setPositiveButtonCallback(new Function0() { // from class: com.piaggio.bike.ui.vehicle.features.widget.cornerbycorner.CornerByCornerWidgetFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            });
            cornerByCornerWidgetFragment.showCustomDialog(dialogSettings);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ImageView ivBackdrop = ((FragmentCornerByCornerWidgetBinding) getViewBinding()).ivBackdrop;
        Intrinsics.checkNotNullExpressionValue(ivBackdrop, "ivBackdrop");
        ViewExtensionKt.enable(ivBackdrop);
    }
}
