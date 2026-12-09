package com.piaggio.bike.ui.tutorial;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.appdoit.utils.view.viewpager.ViewPagerIndicator;
import com.facebook.internal.ServerProtocol;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseViewBindingActivity;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.entities.TutorialItem;
import com.piaggio.bike.databinding.ActivityTutorialBinding;
import com.piaggio.bike.ui.splash.CountrySelectActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: TutorialActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u0012\u0013B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000bH\u0016J \u0010\u000e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¨\u0006\u0014"}, d2 = {"Lcom/piaggio/bike/ui/tutorial/TutorialActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivityTutorialBinding;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "<init>", "()V", "bindView", "", "gotoNextActivity", "onPageSelected", "position", "", "onPageScrollStateChanged", ServerProtocol.DIALOG_PARAM_STATE, "onPageScrolled", "positionOffset", "", "positionOffsetPixels", "Companion", "TutorialPagerAdapter", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TutorialActivity extends BaseViewBindingActivity<ActivityTutorialBinding> implements ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final void start(Context context) {
        INSTANCE.start(context);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.tutorial.TutorialActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: TutorialActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivityTutorialBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivityTutorialBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivityTutorialBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivityTutorialBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivityTutorialBinding.inflate(p0);
        }
    }

    public TutorialActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: TutorialActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/tutorial/TutorialActivity$Companion;", "", "<init>", "()V", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void start(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) TutorialActivity.class));
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void bindView() {
        super.bindView();
        ViewPagerIndicator tutorialPagerIndicator = getViewBinding().tutorialPagerIndicator;
        Intrinsics.checkNotNullExpressionValue(tutorialPagerIndicator, "tutorialPagerIndicator");
        spacingWithNavigationBar(tutorialPagerIndicator, true);
        ViewPager viewPager = getViewBinding().tutorialViewPager;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        viewPager.setAdapter(new TutorialPagerAdapter(supportFragmentManager));
        getViewBinding().tutorialPagerIndicator.setupWithViewPager(viewPager);
        getViewBinding().tutorialNextButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.tutorial.TutorialActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TutorialActivity.bindView$lambda$1(this.f$0, view);
            }
        });
        getViewBinding().tutorialSkipButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.tutorial.TutorialActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.gotoNextActivity();
            }
        });
        getViewBinding().tutorialViewPager.addOnPageChangeListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$1(TutorialActivity tutorialActivity, View view) {
        PagerAdapter adapter = tutorialActivity.getViewBinding().tutorialViewPager.getAdapter();
        if (adapter != null) {
            if (tutorialActivity.getViewBinding().tutorialViewPager.getCurrentItem() == adapter.getCount() - 1) {
                tutorialActivity.gotoNextActivity();
            } else {
                tutorialActivity.getViewBinding().tutorialViewPager.setCurrentItem(tutorialActivity.getViewBinding().tutorialViewPager.getCurrentItem() + 1, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void gotoNextActivity() {
        CountrySelectActivity.INSTANCE.start(this);
        finish();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        PagerAdapter adapter = getViewBinding().tutorialViewPager.getAdapter();
        if (adapter != null) {
            if (position == adapter.getCount() - 1) {
                getViewBinding().tutorialNextButton.setText(getString(R.string.tutorial_close_button));
            } else {
                getViewBinding().tutorialNextButton.setText(getString(R.string.tutorial_next_button));
            }
        }
    }

    /* JADX INFO: compiled from: TutorialActivity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\fH\u0016R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/piaggio/bike/ui/tutorial/TutorialActivity$TutorialPagerAdapter;", "Landroidx/fragment/app/FragmentPagerAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "<init>", "(Landroidx/fragment/app/FragmentManager;)V", "tutorialPages", "", "Lcom/piaggio/bike/data/entities/TutorialItem;", "getTutorialPages", "()Ljava/util/List;", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "getPageTitle", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class TutorialPagerAdapter extends FragmentPagerAdapter {
        private final List<TutorialItem> tutorialPages;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TutorialPagerAdapter(FragmentManager fragmentManager) {
            super(fragmentManager);
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            this.tutorialPages = DataManager.INSTANCE.getTutorialItemList();
        }

        public final List<TutorialItem> getTutorialPages() {
            return this.tutorialPages;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.tutorialPages.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int position) {
            return TutorialFragment.INSTANCE.newInstance(this.tutorialPages.get(position));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int position) {
            return "";
        }
    }
}
