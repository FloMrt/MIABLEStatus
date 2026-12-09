package com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.SpinnerAdapter;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.piaggio.bike.databinding.ItemSectionOptionsSettingBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: ItemSectionOptionsSetting.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ$\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012J\u001a\u0010\u0013\u001a\u00020\r2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\u0015R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/features/cornerbycorner/setting/section/ItemSectionOptionsSetting;", "Landroidx/constraintlayout/widget/ConstraintLayout;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "itemBinding", "Lcom/piaggio/bike/databinding/ItemSectionOptionsSettingBinding;", "initData", "", "title", "", "initOption", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "", "initListeners", "onOptionSelected", "Lkotlin/Function1;", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItemSectionOptionsSetting extends ConstraintLayout {
    private final ItemSectionOptionsSettingBinding itemBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ItemSectionOptionsSetting(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ItemSectionOptionsSetting(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemSectionOptionsSetting(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ItemSectionOptionsSettingBinding itemSectionOptionsSettingBindingInflate = ItemSectionOptionsSettingBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(itemSectionOptionsSettingBindingInflate, "inflate(...)");
        this.itemBinding = itemSectionOptionsSettingBindingInflate;
    }

    public /* synthetic */ ItemSectionOptionsSetting(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void initData(String title, String initOption, List<String> options) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(initOption, "initOption");
        Intrinsics.checkNotNullParameter(options, "options");
        this.itemBinding.tvName.setText(title);
        ArrayAdapter arrayAdapter = new ArrayAdapter(getContext(), R.layout.simple_spinner_item, options);
        arrayAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        this.itemBinding.spOptions.setAdapter((SpinnerAdapter) arrayAdapter);
        this.itemBinding.spOptions.setSelection(options.indexOf(initOption));
    }

    public final void initListeners(final Function1<? super String, Unit> onOptionSelected) {
        Intrinsics.checkNotNullParameter(onOptionSelected, "onOptionSelected");
        this.itemBinding.spOptions.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.piaggio.bike.ui.vehicle.features.cornerbycorner.setting.section.ItemSectionOptionsSetting.initListeners.1
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Object itemAtPosition = parent.getItemAtPosition(position);
                Function1<String, Unit> function1 = onOptionSelected;
                Intrinsics.checkNotNull(itemAtPosition, "null cannot be cast to non-null type kotlin.String");
                function1.invoke((String) itemAtPosition);
            }
        });
    }
}
