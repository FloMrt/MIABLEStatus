package com.piaggio.bike.ui.tutorial;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import com.appdoit.utils.UtilsKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.data.entities.TutorialItem;
import com.piaggio.bike.databinding.FragmentTutorialPagerBinding;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TutorialFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/ui/tutorial/TutorialFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentTutorialPagerBinding;", "<init>", "()V", TutorialFragment.KEY_TUTORIAL_ITEM, "Lcom/piaggio/bike/data/entities/TutorialItem;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TutorialFragment extends BaseViewBindingFragment<FragmentTutorialPagerBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_TUTORIAL_ITEM = "tutorialItem";
    private TutorialItem tutorialItem;

    @JvmStatic
    public static final TutorialFragment newInstance(TutorialItem tutorialItem) {
        return INSTANCE.newInstance(tutorialItem);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.tutorial.TutorialFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: TutorialFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentTutorialPagerBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentTutorialPagerBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentTutorialPagerBinding;", 0);
        }

        public final FragmentTutorialPagerBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentTutorialPagerBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentTutorialPagerBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public TutorialFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: TutorialFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/piaggio/bike/ui/tutorial/TutorialFragment$Companion;", "", "<init>", "()V", "KEY_TUTORIAL_ITEM", "", "newInstance", "Lcom/piaggio/bike/ui/tutorial/TutorialFragment;", TutorialFragment.KEY_TUTORIAL_ITEM, "Lcom/piaggio/bike/data/entities/TutorialItem;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final TutorialFragment newInstance(TutorialItem tutorialItem) {
            Intrinsics.checkNotNullParameter(tutorialItem, "tutorialItem");
            TutorialFragment tutorialFragment = new TutorialFragment();
            tutorialFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(TutorialFragment.KEY_TUTORIAL_ITEM, tutorialItem)));
            return tutorialFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(KEY_TUTORIAL_ITEM) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.piaggio.bike.data.entities.TutorialItem");
        this.tutorialItem = (TutorialItem) serializable;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        ImageView imageView = getViewBinding().tutorialImageItem;
        Context context = getContext();
        TutorialItem tutorialItem = this.tutorialItem;
        TutorialItem tutorialItem2 = null;
        if (tutorialItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KEY_TUTORIAL_ITEM);
            tutorialItem = null;
        }
        imageView.setImageResource(UtilsKt.getDrawableIdForName(context, tutorialItem.getImageAssetKey()));
        TextView textView = getViewBinding().tutorialTitleItem;
        Context context2 = getContext();
        TutorialItem tutorialItem3 = this.tutorialItem;
        if (tutorialItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KEY_TUTORIAL_ITEM);
            tutorialItem3 = null;
        }
        textView.setText(UtilsKt.getStringForId(context2, tutorialItem3.getTitleKey()));
        TextView textView2 = getViewBinding().tutorialDescriptionItem;
        Context context3 = getContext();
        TutorialItem tutorialItem4 = this.tutorialItem;
        if (tutorialItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KEY_TUTORIAL_ITEM);
        } else {
            tutorialItem2 = tutorialItem4;
        }
        textView2.setText(UtilsKt.getStringForId(context3, tutorialItem2.getContentKey()));
        if (DataManager.INSTANCE.getCurrentUser() == null || DataManager.INSTANCE.isChineseUser()) {
            DataManager.INSTANCE.setFirebaseTrackLater(true);
            return;
        }
        FirebaseAnalytics firebaseAnalytics = getFirebaseAnalytics();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        PiaggioAnalyticsKt.setScreen(firebaseAnalytics, fragmentActivityRequireActivity, "tutorial");
    }
}
