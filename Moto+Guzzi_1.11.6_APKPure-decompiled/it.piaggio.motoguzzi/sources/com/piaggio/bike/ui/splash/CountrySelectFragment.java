package com.piaggio.bike.ui.splash;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseFragment;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.data.DataManager;
import com.piaggio.bike.data.analytics.PiaggioAnalyticsKt;
import com.piaggio.bike.data.entities.Country;
import com.piaggio.bike.databinding.FragmentCountrySelectBinding;
import com.piaggio.bike.databinding.FragmentCountrySelectItemBinding;
import com.piaggio.bike.ui.commons.WebViewActivity;
import com.piaggio.bike.utils.extension.ViewExtensionKt;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: CountrySelectFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0013\u0014\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/ui/splash/CountrySelectFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentCountrySelectBinding;", "<init>", "()V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/piaggio/bike/ui/splash/CountrySelectFragment$Delegate;", "mCurrentSelectedCountry", "Lcom/piaggio/bike/data/entities/Country;", "onViewCreated", "", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onAttach", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "onDetach", "Delegate", "Companion", "CountrySelectRecyclerViewAdapter", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CountrySelectFragment extends BaseViewBindingFragment<FragmentCountrySelectBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Delegate listener;
    private Country mCurrentSelectedCountry;

    /* JADX INFO: compiled from: CountrySelectFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/piaggio/bike/ui/splash/CountrySelectFragment$Delegate;", "", "onCountrySelected", "", "item", "Lcom/piaggio/bike/data/entities/Country;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onCountrySelected(Country item);
    }

    @JvmStatic
    public static final CountrySelectFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.splash.CountrySelectFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: CountrySelectFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentCountrySelectBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentCountrySelectBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentCountrySelectBinding;", 0);
        }

        public final FragmentCountrySelectBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentCountrySelectBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentCountrySelectBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public CountrySelectFragment() {
        super(AnonymousClass1.INSTANCE);
    }

    /* JADX INFO: compiled from: CountrySelectFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/splash/CountrySelectFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/splash/CountrySelectFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final CountrySelectFragment newInstance() {
            return new CountrySelectFragment();
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        CountrySelectFragment countrySelectFragment = this;
        AppBarLayout root = getViewBinding().toolbarLayout.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        BaseFragment.spacingWithStatusBar$default(countrySelectFragment, root, false, 0, 6, null);
        RecyclerView selectCountryRecyclerView = getViewBinding().selectCountryRecyclerView;
        Intrinsics.checkNotNullExpressionValue(selectCountryRecyclerView, "selectCountryRecyclerView");
        BaseFragment.spacingWithNavigationBar$default(countrySelectFragment, selectCountryRecyclerView, false, 2, null);
        LinearLayout selectCountryButtonContainer = getViewBinding().selectCountryButtonContainer;
        Intrinsics.checkNotNullExpressionValue(selectCountryButtonContainer, "selectCountryButtonContainer");
        BaseFragment.spacingWithNavigationBar$default(countrySelectFragment, selectCountryButtonContainer, false, 2, null);
        RecyclerView recyclerView = getViewBinding().selectCountryRecyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.addItemDecoration(new DividerItemDecoration(recyclerView.getContext(), 1));
        recyclerView.setAdapter(new CountrySelectRecyclerViewAdapter(DataManager.INSTANCE.getSplashCountryList(), new Function2() { // from class: com.piaggio.bike.ui.splash.CountrySelectFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CountrySelectFragment.onViewCreated$lambda$0$0(this.f$0, (Country) obj, ((Integer) obj2).intValue());
            }
        }));
        if (DataManager.INSTANCE.getCurrentUser() == null || DataManager.INSTANCE.isChineseUser()) {
            DataManager.INSTANCE.setFirebaseTrackLater(true);
        } else {
            FirebaseAnalytics firebaseAnalytics = getFirebaseAnalytics();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            PiaggioAnalyticsKt.setScreen(firebaseAnalytics, fragmentActivityRequireActivity, "country_selection");
        }
        getViewBinding().viewFlipper.setInAnimation(getContext(), R.anim.slide_in_from_bottom_with_fade);
        MaterialButton selectCountryButton = getViewBinding().selectCountryButton;
        Intrinsics.checkNotNullExpressionValue(selectCountryButton, "selectCountryButton");
        ViewExtensionKt.setOnSafeClickListener(selectCountryButton, new Function1() { // from class: com.piaggio.bike.ui.splash.CountrySelectFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CountrySelectFragment.onViewCreated$lambda$1(this.f$0, (View) obj);
            }
        });
        getViewBinding().selectCountryOkButton.setEnabled(false);
        getViewBinding().selectCountryOkButton.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.splash.CountrySelectFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CountrySelectFragment.onViewCreated$lambda$2(this.f$0, view2);
            }
        });
        getViewBinding().selectCountryTermsConditionsSwitch.formSwitchSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.piaggio.bike.ui.splash.CountrySelectFragment$$ExternalSyntheticLambda3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                CountrySelectFragment.onViewCreated$lambda$3(this.f$0, compoundButton, z);
            }
        });
        TextView textView = getViewBinding().selectCountryTermsConditionsSwitch.formSwitchLabel;
        String string = getString(R.string.select_country_term_conditions);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{getString(R.string.brand)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        getViewBinding().selectCountryTermsConditionsSwitch.formSwitchLabel.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.splash.CountrySelectFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CountrySelectFragment.onViewCreated$lambda$4(this.f$0, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$0(CountrySelectFragment countrySelectFragment, Country item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        countrySelectFragment.mCurrentSelectedCountry = item;
        countrySelectFragment.getViewBinding().selectCountryButtonContainer.setVisibility(0);
        countrySelectFragment.getViewBinding().selectCountryTermsConditionsSwitch.formSwitchSwitch.setChecked(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(CountrySelectFragment countrySelectFragment, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        countrySelectFragment.getViewBinding().viewFlipper.showNext();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(CountrySelectFragment countrySelectFragment, View view) {
        Delegate delegate;
        RecyclerView.Adapter adapter = countrySelectFragment.getViewBinding().selectCountryRecyclerView.getAdapter();
        CountrySelectRecyclerViewAdapter countrySelectRecyclerViewAdapter = adapter instanceof CountrySelectRecyclerViewAdapter ? (CountrySelectRecyclerViewAdapter) adapter : null;
        if (countrySelectRecyclerViewAdapter == null || (delegate = countrySelectFragment.listener) == null) {
            return;
        }
        delegate.onCountrySelected(countrySelectRecyclerViewAdapter.getSelectedItem());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(CountrySelectFragment countrySelectFragment, CompoundButton buttonView, boolean z) {
        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
        countrySelectFragment.getViewBinding().selectCountryOkButton.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(CountrySelectFragment countrySelectFragment, View view) {
        String legalUrl;
        Country country = countrySelectFragment.mCurrentSelectedCountry;
        if (country == null || (legalUrl = country.getLegalUrl()) == null) {
            return;
        }
        WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
        Context contextRequireContext = countrySelectFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext, legalUrl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.piaggio.bike.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof Delegate) {
            this.listener = (Delegate) context;
            return;
        }
        throw new RuntimeException(context + " must implement " + Delegate.class.getSimpleName());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.listener = null;
    }

    /* JADX INFO: compiled from: CountrySelectFragment.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001aB3\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\bH\u0016J\u001c\u0010\u0013\u001a\u00020\t2\n\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\bH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/piaggio/bike/ui/splash/CountrySelectFragment$CountrySelectRecyclerViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/piaggio/bike/ui/splash/CountrySelectFragment$CountrySelectRecyclerViewAdapter$ViewHolder;", "mValues", "", "Lcom/piaggio/bike/data/entities/Country;", "mListener", "Lkotlin/Function2;", "", "", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;)V", "mOnClickListener", "Landroid/view/View$OnClickListener;", "mSelectedItemPosition", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "getItemCount", "getSelectedItem", "getItemId", "", "ViewHolder", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CountrySelectRecyclerViewAdapter extends RecyclerView.Adapter<ViewHolder> {
        private final Function2<Country, Integer, Unit> mListener;
        private final View.OnClickListener mOnClickListener;
        private int mSelectedItemPosition;
        private final List<Country> mValues;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int position) {
            return position;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CountrySelectRecyclerViewAdapter(List<Country> mValues, Function2<? super Country, ? super Integer, Unit> function2) {
            Intrinsics.checkNotNullParameter(mValues, "mValues");
            this.mValues = mValues;
            this.mListener = function2;
            this.mSelectedItemPosition = -1;
            setHasStableIds(true);
            this.mOnClickListener = new View.OnClickListener() { // from class: com.piaggio.bike.ui.splash.CountrySelectFragment$CountrySelectRecyclerViewAdapter$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CountrySelectFragment.CountrySelectRecyclerViewAdapter._init_$lambda$0(this.f$0, view);
                }
            };
        }

        public /* synthetic */ CountrySelectRecyclerViewAdapter(List list, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i & 2) != 0 ? null : function2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(CountrySelectRecyclerViewAdapter countrySelectRecyclerViewAdapter, View view) {
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
            Integer num = (Integer) tag;
            int iIntValue = num.intValue();
            int i = countrySelectRecyclerViewAdapter.mSelectedItemPosition;
            if (i != -1) {
                countrySelectRecyclerViewAdapter.notifyItemChanged(i);
            }
            countrySelectRecyclerViewAdapter.mSelectedItemPosition = iIntValue;
            countrySelectRecyclerViewAdapter.notifyItemChanged(iIntValue);
            Function2<Country, Integer, Unit> function2 = countrySelectRecyclerViewAdapter.mListener;
            if (function2 != null) {
                function2.invoke(countrySelectRecyclerViewAdapter.mValues.get(iIntValue), num);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            FragmentCountrySelectItemBinding fragmentCountrySelectItemBindingInflate = FragmentCountrySelectItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(fragmentCountrySelectItemBindingInflate, "inflate(...)");
            return new ViewHolder(this, fragmentCountrySelectItemBindingInflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.getMTitleView().setText(this.mValues.get(position).getName());
            if (this.mSelectedItemPosition == position) {
                holder.getMSelectedIcon().setVisibility(0);
            } else {
                holder.getMSelectedIcon().setVisibility(8);
            }
            View view = holder.itemView;
            view.setTag(Integer.valueOf(position));
            view.setOnClickListener(this.mOnClickListener);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.mValues.size();
        }

        public final Country getSelectedItem() {
            return (Country) CollectionsKt.getOrNull(this.mValues, this.mSelectedItemPosition);
        }

        /* JADX INFO: compiled from: CountrySelectFragment.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/piaggio/bike/ui/splash/CountrySelectFragment$CountrySelectRecyclerViewAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemBinding", "Lcom/piaggio/bike/databinding/FragmentCountrySelectItemBinding;", "<init>", "(Lcom/piaggio/bike/ui/splash/CountrySelectFragment$CountrySelectRecyclerViewAdapter;Lcom/piaggio/bike/databinding/FragmentCountrySelectItemBinding;)V", "getItemBinding", "()Lcom/piaggio/bike/databinding/FragmentCountrySelectItemBinding;", "mTitleView", "Landroid/widget/TextView;", "getMTitleView", "()Landroid/widget/TextView;", "mSelectedIcon", "Landroid/view/View;", "getMSelectedIcon", "()Landroid/view/View;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public final class ViewHolder extends RecyclerView.ViewHolder {
            private final FragmentCountrySelectItemBinding itemBinding;
            private final View mSelectedIcon;
            private final TextView mTitleView;
            final /* synthetic */ CountrySelectRecyclerViewAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolder(CountrySelectRecyclerViewAdapter countrySelectRecyclerViewAdapter, FragmentCountrySelectItemBinding itemBinding) {
                super(itemBinding.getRoot());
                Intrinsics.checkNotNullParameter(itemBinding, "itemBinding");
                this.this$0 = countrySelectRecyclerViewAdapter;
                this.itemBinding = itemBinding;
                TextView title = itemBinding.title;
                Intrinsics.checkNotNullExpressionValue(title, "title");
                this.mTitleView = title;
                ImageView selectedIcon = itemBinding.selectedIcon;
                Intrinsics.checkNotNullExpressionValue(selectedIcon, "selectedIcon");
                this.mSelectedIcon = selectedIcon;
            }

            public final FragmentCountrySelectItemBinding getItemBinding() {
                return this.itemBinding;
            }

            public final TextView getMTitleView() {
                return this.mTitleView;
            }

            public final View getMSelectedIcon() {
                return this.mSelectedIcon;
            }
        }
    }
}
