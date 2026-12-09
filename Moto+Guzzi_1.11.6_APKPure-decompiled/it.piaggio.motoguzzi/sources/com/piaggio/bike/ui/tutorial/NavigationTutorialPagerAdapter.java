package com.piaggio.bike.ui.tutorial;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.appdoit.utils.UtilsKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.internal.ServerProtocol;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.entities.TutorialItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;
import org.apache.olingo.odata2.core.ep.util.FormatXml;

/* JADX INFO: compiled from: NavigationTutorialPagerAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000fH\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u000fH\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0013H\u0016J \u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0013H\u0016J\u0010\u0010#\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/piaggio/bike/ui/tutorial/NavigationTutorialPagerAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", JexlScriptEngine.CONTEXT_KEY, "Landroid/app/Activity;", "tutorialView", "Landroid/view/View;", "<init>", "(Landroid/app/Activity;Landroid/view/View;)V", "tutorialItems", "", "Lcom/piaggio/bike/data/entities/TutorialItem;", "layoutInflater", "Landroid/view/LayoutInflater;", "instantiateItem", "", FormatXml.APP_COLLECTION, "Landroid/view/ViewGroup;", "position", "", "destroyItem", "", ViewHierarchyConstants.VIEW_KEY, "getCount", "isViewFromObject", "", "object", "getPageTitle", "", "onPageScrollStateChanged", ServerProtocol.DIALOG_PARAM_STATE, "onPageScrolled", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationTutorialPagerAdapter extends PagerAdapter implements ViewPager.OnPageChangeListener {
    private final Activity context;
    private final LayoutInflater layoutInflater;
    private final List<TutorialItem> tutorialItems;
    private final View tutorialView;

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return view == object;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
    }

    public NavigationTutorialPagerAdapter(Activity context, View tutorialView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tutorialView, "tutorialView");
        this.tutorialItems = DataManager.INSTANCE.getNavigationTutorialItemList();
        LayoutInflater layoutInflater = context.getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
        this.layoutInflater = layoutInflater;
        this.context = context;
        this.tutorialView = tutorialView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup collection, int position) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        TutorialItem tutorialItem = this.tutorialItems.get(position);
        View viewInflate = this.layoutInflater.inflate(R.layout.layout_navigation_tutorial_item, (ViewGroup) null);
        ((ImageView) viewInflate.findViewById(R.id.introImage)).setImageResource(UtilsKt.getDrawableIdForName(this.context, tutorialItem.getImageAssetKey()));
        ((TextView) viewInflate.findViewById(R.id.introLabel)).setText(UtilsKt.getStringForId(this.context, tutorialItem.getTitleKey()));
        ((TextView) viewInflate.findViewById(R.id.introText)).setText(UtilsKt.getStringForId(this.context, tutorialItem.getContentKey()));
        collection.addView(viewInflate);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup collection, int position, Object view) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(view, "view");
        collection.removeView((View) view);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.tutorialItems.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int position) {
        return UtilsKt.getStringForId(null, this.tutorialItems.get(position).getTitleKey());
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        if (position == this.tutorialItems.size() - 1) {
            ((MaterialButton) this.tutorialView.findViewById(R.id.navigationTutorialNextButton)).setVisibility(8);
            ((MaterialButton) this.tutorialView.findViewById(R.id.navigationTutorialCloseButton2)).setVisibility(0);
        } else {
            ((MaterialButton) this.tutorialView.findViewById(R.id.navigationTutorialNextButton)).setVisibility(0);
            ((MaterialButton) this.tutorialView.findViewById(R.id.navigationTutorialCloseButton2)).setVisibility(8);
        }
    }
}
