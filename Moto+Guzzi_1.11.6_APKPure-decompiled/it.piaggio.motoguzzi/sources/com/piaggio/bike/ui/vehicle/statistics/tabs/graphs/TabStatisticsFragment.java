package com.piaggio.bike.ui.vehicle.statistics.tabs.graphs;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.google.android.material.button.MaterialButton;
import com.piaggio.bike.R;
import com.piaggio.bike.base.BaseViewBindingFragment;
import com.piaggio.bike.databinding.FragmentTabStatisticsBinding;
import com.piaggio.bike.databinding.IncludeTabStatisticsChartBinding;
import com.piaggio.bike.databinding.IncludeTabStatisticsStatisticItemBinding;
import com.piaggio.bike.ui.commons.dialog.MessageDialogKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabStatisticsFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015J/\u0010\u0016\u001a\u00020\u000e2\u001e\u0010\u0017\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u0018\"\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJK\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001a2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0000¢\u0006\u0002\b)R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\f0\bj\b\u0012\u0004\u0012\u00020\f`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/graphs/TabStatisticsFragment;", "Lcom/piaggio/bike/base/BaseViewBindingFragment;", "Lcom/piaggio/bike/databinding/FragmentTabStatisticsBinding;", "<init>", "()V", "presenter", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/graphs/TabStatisticsPresenter;", "graphArray", "Ljava/util/ArrayList;", "Lcom/piaggio/bike/databinding/IncludeTabStatisticsChartBinding;", "Lkotlin/collections/ArrayList;", "statisticsViewArray", "Lcom/piaggio/bike/databinding/IncludeTabStatisticsStatisticItemBinding;", "bindView", "", "onDestroyView", "onStart", "onStop", "setDeleteActivitiesEnabled", "enabled", "", "setDeleteActivitiesEnabled$app_motoguzziRelease", "setStatistics", "statistics", "", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/graphs/TabStatisticsPresenter$Statistic;", "", "setStatistics$app_motoguzziRelease", "([Lcom/piaggio/bike/ui/vehicle/statistics/tabs/graphs/TabStatisticsPresenter$Statistic;)V", "setupChart", "chartPosition", "", "title", "subtitle", "legend", "entryList", "", "Lcom/github/mikephil/charting/data/Entry;", "minYValue", "", "maxYValue", "setupChart$app_motoguzziRelease", "Companion", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TabStatisticsFragment extends BaseViewBindingFragment<FragmentTabStatisticsBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ArrayList<IncludeTabStatisticsChartBinding> graphArray;
    private TabStatisticsPresenter presenter;
    private final ArrayList<IncludeTabStatisticsStatisticItemBinding> statisticsViewArray;

    @JvmStatic
    public static final TabStatisticsFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: renamed from: com.piaggio.bike.ui.vehicle.statistics.tabs.graphs.TabStatisticsFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: TabStatisticsFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, FragmentTabStatisticsBinding> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(3, FragmentTabStatisticsBinding.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/piaggio/bike/databinding/FragmentTabStatisticsBinding;", 0);
        }

        public final FragmentTabStatisticsBinding invoke(LayoutInflater p0, ViewGroup viewGroup, boolean z) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return FragmentTabStatisticsBinding.inflate(p0, viewGroup, z);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ FragmentTabStatisticsBinding invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return invoke(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    public TabStatisticsFragment() {
        super(AnonymousClass1.INSTANCE);
        this.graphArray = new ArrayList<>();
        this.statisticsViewArray = new ArrayList<>();
    }

    /* JADX INFO: compiled from: TabStatisticsFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/statistics/tabs/graphs/TabStatisticsFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/piaggio/bike/ui/vehicle/statistics/tabs/graphs/TabStatisticsFragment;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final TabStatisticsFragment newInstance() {
            return new TabStatisticsFragment();
        }
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment
    public void bindView() {
        super.bindView();
        TabStatisticsPresenter tabStatisticsPresenter = new TabStatisticsPresenter(this);
        this.presenter = tabStatisticsPresenter;
        int chartBackgroundResId = tabStatisticsPresenter.getChartBackgroundResId();
        TabStatisticsPresenter tabStatisticsPresenter2 = this.presenter;
        TabStatisticsPresenter tabStatisticsPresenter3 = null;
        if (tabStatisticsPresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            tabStatisticsPresenter2 = null;
        }
        int graphCount = tabStatisticsPresenter2.getGraphCount();
        for (int i = 0; i < graphCount; i++) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            View view = getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            IncludeTabStatisticsChartBinding includeTabStatisticsChartBindingInflate = IncludeTabStatisticsChartBinding.inflate(layoutInflaterFrom, (ViewGroup) view, false);
            Intrinsics.checkNotNullExpressionValue(includeTabStatisticsChartBindingInflate, "inflate(...)");
            if (chartBackgroundResId != 0) {
                includeTabStatisticsChartBindingInflate.getRoot().setBackgroundResource(chartBackgroundResId);
            }
            includeTabStatisticsChartBindingInflate.chart.setNoDataText(getString(R.string.statistics_no_chart_data_available));
            Paint paint = includeTabStatisticsChartBindingInflate.chart.getPaint(7);
            if (paint != null) {
                paint.setColor(-1);
            }
            this.graphArray.add(includeTabStatisticsChartBindingInflate);
            getViewBinding().graphContainer.addView(includeTabStatisticsChartBindingInflate.getRoot());
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        TabStatisticsPresenter tabStatisticsPresenter4 = this.presenter;
        if (tabStatisticsPresenter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            tabStatisticsPresenter4 = null;
        }
        int statisticItemsCount = tabStatisticsPresenter4.getStatisticItemsCount();
        TabStatisticsPresenter tabStatisticsPresenter5 = this.presenter;
        if (tabStatisticsPresenter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            tabStatisticsPresenter5 = null;
        }
        int mainColor = tabStatisticsPresenter5.getMainColor();
        getViewBinding().statisticsContainer.setWeightSum(statisticItemsCount);
        for (int i2 = 0; i2 < statisticItemsCount; i2++) {
            LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(getContext());
            View view2 = getView();
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
            IncludeTabStatisticsStatisticItemBinding includeTabStatisticsStatisticItemBindingInflate = IncludeTabStatisticsStatisticItemBinding.inflate(layoutInflaterFrom2, (ViewGroup) view2, false);
            Intrinsics.checkNotNullExpressionValue(includeTabStatisticsStatisticItemBindingInflate, "inflate(...)");
            includeTabStatisticsStatisticItemBindingInflate.getRoot().setLayoutParams(layoutParams);
            if (mainColor != 0) {
                includeTabStatisticsStatisticItemBindingInflate.statValue.setTextColor(mainColor);
            }
            this.statisticsViewArray.add(includeTabStatisticsStatisticItemBindingInflate);
            getViewBinding().statisticsContainer.addView(includeTabStatisticsStatisticItemBindingInflate.getRoot());
        }
        getViewBinding().statisticsDeleteAllStatistics.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.graphs.TabStatisticsFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                TabStatisticsFragment.bindView$lambda$0(this.f$0, view3);
            }
        });
        TabStatisticsPresenter tabStatisticsPresenter6 = this.presenter;
        if (tabStatisticsPresenter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        } else {
            tabStatisticsPresenter3 = tabStatisticsPresenter6;
        }
        tabStatisticsPresenter3.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindView$lambda$0(final TabStatisticsFragment tabStatisticsFragment, View view) {
        Context contextRequireContext = tabStatisticsFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MessageDialogKt.createMessageDialog(contextRequireContext, tabStatisticsFragment.getString(R.string.dialog_title_warning), tabStatisticsFragment.getString(R.string.statistics_statistics_delete_statistics_message), (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.graphs.TabStatisticsFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TabStatisticsFragment.bindView$lambda$0$0(this.f$0);
            }
        }, (Function0<Unit>) new Function0() { // from class: com.piaggio.bike.ui.vehicle.statistics.tabs.graphs.TabStatisticsFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindView$lambda$0$0(TabStatisticsFragment tabStatisticsFragment) {
        TabStatisticsPresenter tabStatisticsPresenter = tabStatisticsFragment.presenter;
        if (tabStatisticsPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            tabStatisticsPresenter = null;
        }
        tabStatisticsPresenter.deleteAllStatistics();
        return Unit.INSTANCE;
    }

    @Override // com.piaggio.bike.base.BaseViewBindingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.statisticsViewArray.clear();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        TabStatisticsPresenter tabStatisticsPresenter = this.presenter;
        if (tabStatisticsPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            tabStatisticsPresenter = null;
        }
        tabStatisticsPresenter.registerEvents();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        TabStatisticsPresenter tabStatisticsPresenter = this.presenter;
        if (tabStatisticsPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            tabStatisticsPresenter = null;
        }
        tabStatisticsPresenter.unregisterEvents();
        super.onStop();
    }

    public final void setDeleteActivitiesEnabled$app_motoguzziRelease(boolean enabled) {
        MaterialButton statisticsDeleteAllStatistics = getViewBinding().statisticsDeleteAllStatistics;
        Intrinsics.checkNotNullExpressionValue(statisticsDeleteAllStatistics, "statisticsDeleteAllStatistics");
        statisticsDeleteAllStatistics.setVisibility(enabled ? 0 : 8);
    }

    public final void setStatistics$app_motoguzziRelease(TabStatisticsPresenter.Statistic<String>... statistics) {
        Intrinsics.checkNotNullParameter(statistics, "statistics");
        int length = statistics.length;
        for (int i = 0; i < length; i++) {
            TabStatisticsPresenter.Statistic<String> statistic = statistics[i];
            IncludeTabStatisticsStatisticItemBinding includeTabStatisticsStatisticItemBinding = (IncludeTabStatisticsStatisticItemBinding) CollectionsKt.getOrNull(this.statisticsViewArray, i);
            if (includeTabStatisticsStatisticItemBinding != null) {
                includeTabStatisticsStatisticItemBinding.statLabel.setText(statistic.getLabel());
                includeTabStatisticsStatisticItemBinding.statValue.setText(statistic.getValue());
                includeTabStatisticsStatisticItemBinding.statUnit.setText(statistic.getUnit());
            }
        }
    }

    public final void setupChart$app_motoguzziRelease(int chartPosition, String title, String subtitle, String legend, List<? extends Entry> entryList, float minYValue, float maxYValue) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(legend, "legend");
        Intrinsics.checkNotNullParameter(entryList, "entryList");
        IncludeTabStatisticsChartBinding includeTabStatisticsChartBinding = this.graphArray.get(chartPosition);
        Intrinsics.checkNotNullExpressionValue(includeTabStatisticsChartBinding, "get(...)");
        IncludeTabStatisticsChartBinding includeTabStatisticsChartBinding2 = includeTabStatisticsChartBinding;
        includeTabStatisticsChartBinding2.title.setText(title);
        includeTabStatisticsChartBinding2.subtitle.setText(subtitle);
        includeTabStatisticsChartBinding2.legend.setText(legend);
        if (!entryList.isEmpty()) {
            includeTabStatisticsChartBinding2.legend.setVisibility(0);
            LineDataSet lineDataSet = new LineDataSet(entryList, null);
            lineDataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
            lineDataSet.setColors(ContextCompat.getColor(requireContext(), R.color.chart_line));
            lineDataSet.setMode(LineDataSet.Mode.HORIZONTAL_BEZIER);
            lineDataSet.setDrawFilled(true);
            lineDataSet.setFillAlpha(50);
            lineDataSet.setLineWidth(2.0f);
            lineDataSet.setHighlightEnabled(false);
            lineDataSet.setDrawValues(false);
            lineDataSet.setCircleColor(ContextCompat.getColor(requireContext(), android.R.color.white));
            lineDataSet.setFillColor(ContextCompat.getColor(requireContext(), R.color.chart_fill));
            LineChart lineChart = includeTabStatisticsChartBinding2.chart;
            lineChart.setData(new LineData(lineDataSet));
            lineChart.getAxisLeft().setEnabled(false);
            lineChart.getAxisRight().setEnabled(true);
            lineChart.getAxisRight().setTextColor(ContextCompat.getColor(requireContext(), R.color.chart_grid));
            lineChart.getAxisRight().setDrawAxisLine(false);
            lineChart.getAxisRight().setDrawGridLines(true);
            lineChart.getAxisRight().setGridColor(ContextCompat.getColor(requireContext(), R.color.chart_grid));
            lineChart.getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);
            lineChart.getXAxis().setDrawGridLines(false);
            lineChart.getXAxis().setDrawAxisLine(false);
            lineChart.getXAxis().setTextColor(ContextCompat.getColor(requireContext(), R.color.chart_grid));
            lineChart.getDescription().setEnabled(false);
            lineChart.setAutoScaleMinMaxEnabled(false);
            lineChart.setVisibleXRange(0.0f, 31.0f);
            lineChart.getAxisRight().setAxisMinimum(minYValue);
            lineChart.getAxisRight().setAxisMaximum(maxYValue);
            lineChart.getLegend().setEnabled(false);
            lineChart.notifyDataSetChanged();
            lineChart.invalidate();
            return;
        }
        includeTabStatisticsChartBinding2.legend.setVisibility(4);
        includeTabStatisticsChartBinding2.chart.setNoDataText(getString(R.string.statistics_no_chart_data_available));
        Paint paint = includeTabStatisticsChartBinding2.chart.getPaint(7);
        if (paint != null) {
            paint.setColor(-1);
        }
        if (paint != null) {
            paint.setTextSize(requireContext().getResources().getDimension(com.appdoit.utils.R.dimen.text_size_sp_m));
        }
        includeTabStatisticsChartBinding2.chart.clear();
    }
}
