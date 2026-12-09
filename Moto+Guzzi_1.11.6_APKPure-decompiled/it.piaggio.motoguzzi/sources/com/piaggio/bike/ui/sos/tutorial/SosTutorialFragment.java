package com.piaggio.bike.ui.sos.tutorial;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import com.appdoit.utils.UtilsKt;
import com.piaggio.bike.data.entities.TutorialItem;
import com.piaggio.bike.databinding.FragmentSosTutorialPagerBinding;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SosTutorialFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001a\u00020\nH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/piaggio/bike/ui/sos/tutorial/SosTutorialFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentSosTutorialPagerBinding;", "<init>", "()V", SosTutorialFragment.KEY_TUTORIAL_ITEM, "Lcom/piaggio/bike/data/entities/TutorialItem;", SosTutorialFragment.KEY_TUTORIAL_POSITION, "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "bindView", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class SosTutorialFragment extends Hilt_SosTutorialFragment<FragmentSosTutorialPagerBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String KEY_TUTORIAL_ITEM = "tutorialItem";
    private static final String KEY_TUTORIAL_POSITION = "tutorialPosition";
    private TutorialItem tutorialItem;
    private int tutorialPosition;

    @JvmStatic
    public static final SosTutorialFragment newInstance(TutorialItem tutorialItem, int i) {
        return INSTANCE.newInstance(tutorialItem, i);
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.tutorial.SosTutorialFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosTutorialFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentSosTutorialPagerBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentSosTutorialPagerBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentSosTutorialPagerBinding;", 0);
        }

        public final FragmentSosTutorialPagerBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentSosTutorialPagerBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentSosTutorialPagerBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public SosTutorialFragment() {
        super(AnonymousClass1.INSTANCE);
        this.tutorialPosition = -1;
    }

    /* JADX INFO: compiled from: SosTutorialFragment.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/piaggio/bike/ui/sos/tutorial/SosTutorialFragment$Companion;", "", "<init>", "()V", "KEY_TUTORIAL_ITEM", "", "KEY_TUTORIAL_POSITION", "newInstance", "Lcom/piaggio/bike/ui/sos/tutorial/SosTutorialFragment;", SosTutorialFragment.KEY_TUTORIAL_ITEM, "Lcom/piaggio/bike/data/entities/TutorialItem;", SosTutorialFragment.KEY_TUTORIAL_POSITION, "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final SosTutorialFragment newInstance(TutorialItem tutorialItem, int tutorialPosition) {
            Intrinsics.checkNotNullParameter(tutorialItem, "tutorialItem");
            SosTutorialFragment sosTutorialFragment = new SosTutorialFragment();
            sosTutorialFragment.setArguments(BundleKt.bundleOf(TuplesKt.to(SosTutorialFragment.KEY_TUTORIAL_ITEM, tutorialItem), TuplesKt.to(SosTutorialFragment.KEY_TUTORIAL_POSITION, Integer.valueOf(tutorialPosition))));
            return sosTutorialFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(KEY_TUTORIAL_ITEM) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.piaggio.bike.data.entities.TutorialItem");
        this.tutorialItem = (TutorialItem) serializable;
        Bundle arguments2 = getArguments();
        this.tutorialPosition = arguments2 != null ? arguments2.getInt(KEY_TUTORIAL_POSITION) : -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        float f;
        super.bindView();
        ImageView imageView = ((FragmentSosTutorialPagerBinding) getViewBinding()).ivTutorial;
        Context context = getContext();
        TutorialItem tutorialItem = this.tutorialItem;
        TutorialItem tutorialItem2 = null;
        if (tutorialItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KEY_TUTORIAL_ITEM);
            tutorialItem = null;
        }
        imageView.setImageResource(UtilsKt.getDrawableIdForName(context, tutorialItem.getImageAssetKey()));
        TextView textView = ((FragmentSosTutorialPagerBinding) getViewBinding()).tvTutorialTitle;
        Context context2 = getContext();
        TutorialItem tutorialItem3 = this.tutorialItem;
        if (tutorialItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KEY_TUTORIAL_ITEM);
            tutorialItem3 = null;
        }
        textView.setText(UtilsKt.getStringForId(context2, tutorialItem3.getTitleKey()));
        TextView textView2 = ((FragmentSosTutorialPagerBinding) getViewBinding()).tvTutorialDescription;
        Context context3 = getContext();
        TutorialItem tutorialItem4 = this.tutorialItem;
        if (tutorialItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(KEY_TUTORIAL_ITEM);
        } else {
            tutorialItem2 = tutorialItem4;
        }
        textView2.setText(UtilsKt.getStringForId(context3, tutorialItem2.getContentKey()));
        TextView tvTutorialIntro = ((FragmentSosTutorialPagerBinding) getViewBinding()).tvTutorialIntro;
        Intrinsics.checkNotNullExpressionValue(tvTutorialIntro, "tvTutorialIntro");
        tvTutorialIntro.setVisibility(this.tutorialPosition == 0 ? 0 : 8);
        TextView tvTutorialNotice = ((FragmentSosTutorialPagerBinding) getViewBinding()).tvTutorialNotice;
        Intrinsics.checkNotNullExpressionValue(tvTutorialNotice, "tvTutorialNotice");
        tvTutorialNotice.setVisibility(this.tutorialPosition == 0 ? 0 : 8);
        ImageView ivTutorial = ((FragmentSosTutorialPagerBinding) getViewBinding()).ivTutorial;
        Intrinsics.checkNotNullExpressionValue(ivTutorial, "ivTutorial");
        ImageView imageView2 = ivTutorial;
        ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ConstraintLayout.LayoutParams layoutParams3 = layoutParams2;
        int i = this.tutorialPosition;
        if (i != 0) {
            f = i != 2 ? 0.5f : 0.66f;
        } else {
            f = 0.76f;
        }
        layoutParams3.horizontalBias = f;
        imageView2.setLayoutParams(layoutParams2);
    }
}
