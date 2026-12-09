package com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.piaggio.bike.databinding.ItemSectionIncreaseDecreaseSettingBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: ItemSectionIncreaseDecreaseSetting.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ.\u0010\u0014\u001a\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u0016J\b\u0010\u0018\u001a\u00020\u0010H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/ItemSectionIncreaseDecreaseSetting;", "Landroidx/constraintlayout/widget/ConstraintLayout;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "itemBinding", "Lcom/piaggio/bike/databinding/ItemSectionIncreaseDecreaseSettingBinding;", "value", "valueRange", "Lkotlin/ranges/IntRange;", "initData", "", "title", "", "initValue", "initListeners", "onIncrease", "Lkotlin/Function1;", "onDecrease", "toggleButtons", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItemSectionIncreaseDecreaseSetting extends ConstraintLayout {
    private final ItemSectionIncreaseDecreaseSettingBinding itemBinding;
    private int value;
    private IntRange valueRange;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ItemSectionIncreaseDecreaseSetting(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ItemSectionIncreaseDecreaseSetting(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemSectionIncreaseDecreaseSetting(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ItemSectionIncreaseDecreaseSettingBinding itemSectionIncreaseDecreaseSettingBindingInflate = ItemSectionIncreaseDecreaseSettingBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(itemSectionIncreaseDecreaseSettingBindingInflate, "inflate(...)");
        this.itemBinding = itemSectionIncreaseDecreaseSettingBindingInflate;
        this.valueRange = new IntRange(0, 0);
    }

    public /* synthetic */ ItemSectionIncreaseDecreaseSetting(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void initData(String title, int initValue, IntRange valueRange) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(valueRange, "valueRange");
        this.value = RangesKt.coerceIn(initValue, (ClosedRange<Integer>) valueRange);
        this.valueRange = valueRange;
        this.itemBinding.tvName.setText(title);
        this.itemBinding.tvValue.setText(String.valueOf(initValue));
        toggleButtons();
    }

    public final void initListeners(final Function1<? super Integer, Unit> onIncrease, final Function1<? super Integer, Unit> onDecrease) {
        Intrinsics.checkNotNullParameter(onIncrease, "onIncrease");
        Intrinsics.checkNotNullParameter(onDecrease, "onDecrease");
        this.itemBinding.ivIncrease.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.ItemSectionIncreaseDecreaseSetting$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItemSectionIncreaseDecreaseSetting.initListeners$lambda$0(this.f$0, onIncrease, view);
            }
        });
        this.itemBinding.ivDecrease.setOnClickListener(new View.OnClickListener() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.ItemSectionIncreaseDecreaseSetting$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ItemSectionIncreaseDecreaseSetting.initListeners$lambda$1(this.f$0, onDecrease, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$0(ItemSectionIncreaseDecreaseSetting itemSectionIncreaseDecreaseSetting, Function1 function1, View view) {
        if (itemSectionIncreaseDecreaseSetting.value < ((Number) CollectionsKt.maxOrThrow((Iterable<Double>) itemSectionIncreaseDecreaseSetting.valueRange)).intValue()) {
            itemSectionIncreaseDecreaseSetting.value++;
            itemSectionIncreaseDecreaseSetting.itemBinding.tvValue.setText(String.valueOf(itemSectionIncreaseDecreaseSetting.value));
            itemSectionIncreaseDecreaseSetting.toggleButtons();
        }
        function1.invoke(Integer.valueOf(itemSectionIncreaseDecreaseSetting.value));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$1(ItemSectionIncreaseDecreaseSetting itemSectionIncreaseDecreaseSetting, Function1 function1, View view) {
        if (itemSectionIncreaseDecreaseSetting.value > ((Number) CollectionsKt.minOrThrow((Iterable<Double>) itemSectionIncreaseDecreaseSetting.valueRange)).intValue()) {
            itemSectionIncreaseDecreaseSetting.value--;
            itemSectionIncreaseDecreaseSetting.itemBinding.tvValue.setText(String.valueOf(itemSectionIncreaseDecreaseSetting.value));
            itemSectionIncreaseDecreaseSetting.toggleButtons();
        }
        function1.invoke(Integer.valueOf(itemSectionIncreaseDecreaseSetting.value));
    }

    private final void toggleButtons() {
        this.itemBinding.ivIncrease.setEnabled(this.value < ((Number) CollectionsKt.maxOrThrow((Iterable<Double>) this.valueRange)).intValue());
        this.itemBinding.ivIncrease.setAlpha(this.itemBinding.ivIncrease.isEnabled() ? 1.0f : 0.3f);
        this.itemBinding.ivDecrease.setEnabled(this.value > ((Number) CollectionsKt.minOrThrow((Iterable<Double>) this.valueRange)).intValue());
        this.itemBinding.ivDecrease.setAlpha(this.itemBinding.ivDecrease.isEnabled() ? 1.0f : 0.3f);
    }
}
