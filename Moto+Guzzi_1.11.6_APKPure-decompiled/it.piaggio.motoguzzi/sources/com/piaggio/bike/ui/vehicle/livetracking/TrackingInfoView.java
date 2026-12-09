package com.piaggio.bike.ui.vehicle.livetracking;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.piaggio.bike.databinding.ViewVehicleLiveTrackingInfoItemBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.jexl2.scripting.JexlScriptEngine;

/* JADX INFO: compiled from: TrackingInfoView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/piaggio/bike/ui/vehicle/livetracking/TrackingInfoView;", "Landroid/widget/LinearLayout;", JexlScriptEngine.CONTEXT_KEY, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/piaggio/bike/databinding/ViewVehicleLiveTrackingInfoItemBinding;", "mIcon", "Landroid/widget/ImageView;", "getMIcon", "()Landroid/widget/ImageView;", "mLabel", "Landroid/widget/TextView;", "getMLabel", "()Landroid/widget/TextView;", "mValue", "getMValue", "mLabelUnit", "getMLabelUnit", "app_motoguzziRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TrackingInfoView extends LinearLayout {
    private final ViewVehicleLiveTrackingInfoItemBinding binding;
    private final ImageView mIcon;
    private final TextView mLabel;
    private final TextView mLabelUnit;
    private final TextView mValue;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TrackingInfoView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TrackingInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackingInfoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewVehicleLiveTrackingInfoItemBinding viewVehicleLiveTrackingInfoItemBindingInflate = ViewVehicleLiveTrackingInfoItemBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewVehicleLiveTrackingInfoItemBindingInflate, "inflate(...)");
        this.binding = viewVehicleLiveTrackingInfoItemBindingInflate;
        ImageView infoIcon = viewVehicleLiveTrackingInfoItemBindingInflate.infoIcon;
        Intrinsics.checkNotNullExpressionValue(infoIcon, "infoIcon");
        this.mIcon = infoIcon;
        TextView infoLabel = viewVehicleLiveTrackingInfoItemBindingInflate.infoLabel;
        Intrinsics.checkNotNullExpressionValue(infoLabel, "infoLabel");
        this.mLabel = infoLabel;
        TextView infoValue = viewVehicleLiveTrackingInfoItemBindingInflate.infoValue;
        Intrinsics.checkNotNullExpressionValue(infoValue, "infoValue");
        this.mValue = infoValue;
        TextView infoUnitLabel = viewVehicleLiveTrackingInfoItemBindingInflate.infoUnitLabel;
        Intrinsics.checkNotNullExpressionValue(infoUnitLabel, "infoUnitLabel");
        this.mLabelUnit = infoUnitLabel;
    }

    public /* synthetic */ TrackingInfoView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final ImageView getMIcon() {
        return this.mIcon;
    }

    public final TextView getMLabel() {
        return this.mLabel;
    }

    public final TextView getMValue() {
        return this.mValue;
    }

    public final TextView getMLabelUnit() {
        return this.mLabelUnit;
    }
}
