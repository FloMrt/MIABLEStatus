package com.piaggio.bike.ui.sos.tutorial;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.facebook.internal.ServerProtocol;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseActivity;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.entities.TutorialItem;
import com.piaggio.bike.data.permissions.AppPermissionManager;
import com.piaggio.bike.databinding.ActivitySosTutorialBinding;
import com.piaggio.bike.ui.sos.SosContactActivity;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: SosTutorialActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u0018\u0019B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J \u0010\u0013\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0010H\u0016J\b\u0010\u0017\u001a\u00020\rH\u0014R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/piaggio/bike/ui/sos/tutorial/SosTutorialActivity;", "Lcom/piaggio/bike/base/BaseViewBindingActivity;", "Lcom/piaggio/bike/databinding/ActivitySosTutorialBinding;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "<init>", "()V", "appPermissionManager", "Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "getAppPermissionManager", "()Lcom/piaggio/bike/data/permissions/AppPermissionManager;", "setAppPermissionManager", "(Lcom/piaggio/bike/data/permissions/AppPermissionManager;)V", "bindView", "", "onPageSelected", "position", "", "onPageScrollStateChanged", ServerProtocol.DIALOG_PARAM_STATE, "onPageScrolled", "positionOffset", "", "positionOffsetPixels", "onDestroy", "Companion", "TutorialPagerAdapter", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@AndroidEntryPoint
public final class SosTutorialActivity extends Hilt_SosTutorialActivity<ActivitySosTutorialBinding> implements ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public AppPermissionManager appPermissionManager;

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

    /* JADX INFO: renamed from: com.piaggio.bike.ui.sos.tutorial.SosTutorialActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: SosTutorialActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<LayoutInflater, ActivitySosTutorialBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, ActivitySosTutorialBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/piaggio/bike/databinding/ActivitySosTutorialBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final ActivitySosTutorialBinding invoke(LayoutInflater p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ActivitySosTutorialBinding.inflate(p0);
        }
    }

    public SosTutorialActivity() {
        super(AnonymousClass1.INSTANCE);
    }

    public final AppPermissionManager getAppPermissionManager() {
        AppPermissionManager appPermissionManager = this.appPermissionManager;
        if (appPermissionManager != null) {
            return appPermissionManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appPermissionManager");
        return null;
    }

    public final void setAppPermissionManager(AppPermissionManager appPermissionManager) {
        Intrinsics.checkNotNullParameter(appPermissionManager, "<set-?>");
        this.appPermissionManager = appPermissionManager;
    }

    /* JADX INFO: compiled from: SosTutorialActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/piaggio/bike/ui/sos/tutorial/SosTutorialActivity$Companion;", "", "<init>", "()V", "start", "", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final void start(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) SosTutorialActivity.class));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseViewBindingActivity
    public void bindView() {
        super.bindView();
        ConstraintLayout root = ((ActivitySosTutorialBinding) getViewBinding()).getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseActivity.spacingWithNavigationBar$default(this, root, false, 2, null);
        ViewPager viewPager = ((ActivitySosTutorialBinding) getViewBinding()).tutorialViewPager;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        viewPager.setAdapter(new TutorialPagerAdapter(supportFragmentManager));
        viewPager.addOnPageChangeListener(this);
        ((ActivitySosTutorialBinding) getViewBinding()).tutorialPagerIndicator.setupWithViewPager(viewPager);
        ((ActivitySosTutorialBinding) getViewBinding()).tutorialNextButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.tutorial.SosTutorialActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SosTutorialActivity.bindView$lambda$1(this.f$0, view);
            }
        });
        ((ActivitySosTutorialBinding) getViewBinding()).tutorialSkipButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.sos.tutorial.SosTutorialActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SosTutorialActivity.bindView$lambda$2(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void bindView$lambda$1(SosTutorialActivity sosTutorialActivity, View view) {
        PagerAdapter adapter = ((ActivitySosTutorialBinding) sosTutorialActivity.getViewBinding()).tutorialViewPager.getAdapter();
        if (adapter != null) {
            if (((ActivitySosTutorialBinding) sosTutorialActivity.getViewBinding()).tutorialViewPager.getCurrentItem() == adapter.getCount() - 1) {
                SosContactActivity.INSTANCE.start(sosTutorialActivity);
                sosTutorialActivity.finish();
            } else {
                ((ActivitySosTutorialBinding) sosTutorialActivity.getViewBinding()).tutorialViewPager.setCurrentItem(((ActivitySosTutorialBinding) sosTutorialActivity.getViewBinding()).tutorialViewPager.getCurrentItem() + 1, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void bindView$lambda$2(SosTutorialActivity sosTutorialActivity, View view) {
        PagerAdapter adapter = ((ActivitySosTutorialBinding) sosTutorialActivity.getViewBinding()).tutorialViewPager.getAdapter();
        if (adapter != null) {
            if (((ActivitySosTutorialBinding) sosTutorialActivity.getViewBinding()).tutorialViewPager.getCurrentItem() == adapter.getCount() - 1) {
                sosTutorialActivity.finish();
            } else {
                ((ActivitySosTutorialBinding) sosTutorialActivity.getViewBinding()).tutorialViewPager.setCurrentItem(((ActivitySosTutorialBinding) sosTutorialActivity.getViewBinding()).tutorialViewPager.getCurrentItem() - 1, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        PagerAdapter adapter = ((ActivitySosTutorialBinding) getViewBinding()).tutorialViewPager.getAdapter();
        if (adapter != null) {
            ((ActivitySosTutorialBinding) getViewBinding()).tutorialNextButton.setText(position == adapter.getCount() + (-1) ? getString(R.string.sos_tutorial_set_up_now) : getString(R.string.add_vehicle_tutorial_next_button));
            ((ActivitySosTutorialBinding) getViewBinding()).tutorialSkipButton.setText(position == adapter.getCount() + (-1) ? getString(R.string.sos_tutorial_do_it_later) : getString(R.string.add_vehicle_tutorial_previous_button));
            ((ActivitySosTutorialBinding) getViewBinding()).tutorialSkipButton.setVisibility(position == 0 ? 4 : 0);
        }
    }

    /* JADX INFO: compiled from: SosTutorialActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\nH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/sos/tutorial/SosTutorialActivity$TutorialPagerAdapter;", "Landroidx/fragment/app/FragmentPagerAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "<init>", "(Landroidx/fragment/app/FragmentManager;)V", "tutorialPages", "", "Lcom/piaggio/bike/data/entities/TutorialItem;", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "getPageTitle", "", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class TutorialPagerAdapter extends FragmentPagerAdapter {
        private final List<TutorialItem> tutorialPages;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TutorialPagerAdapter(FragmentManager fragmentManager) {
            super(fragmentManager);
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            this.tutorialPages = DataManager.INSTANCE.getSosTutorialItemList();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.tutorialPages.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int position) {
            return SosTutorialFragment.INSTANCE.newInstance(this.tutorialPages.get(position), position);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public CharSequence getPageTitle(int position) {
            return "";
        }
    }

    @Override // com.piaggio.bike.ui.sos.tutorial.Hilt_SosTutorialActivity, com.piaggio.bike.base.BaseViewBindingActivity, com.piaggio.bike.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        getAppPermissionManager().setNeedRequestPermissionAfterBikeRegister(true);
        super.onDestroy();
    }
}
